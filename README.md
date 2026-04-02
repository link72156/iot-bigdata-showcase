# iot-bigdata-showcase

工业 IoT 场景大数据平台 —— 架构与运维展示版

本项目为工业场景大数据全链路处理平台，完整覆盖离线数仓、实时计算、设备预警预测三条核心链路，用于验证大数据技术在工业设备监控场景的落地实现。

本仓库为项目技术架构、集群运维方案的展示，仅保留核心配置模板与实现思路，用于说明项目涉及的技术栈、数据链路与运维流程。

---

## 整体架构

![架构图](docs/architecture.svg)

```
数据源（MySQL 工业设备数据）
        │
        ├── 离线链路
        │     Spark JDBC → Hive ODS → DWD（清洗/去重）→ DWS（聚合）→ ADS（4个指标）→ MySQL
        │
        ├── 实时链路
        │     日志文件 → Flume → Kafka → Flink 实时计算 → MySQL / Redis
        │
        └── 数据挖掘
              Hive DWD → SparkML（LinearSVC）→ 设备报警预测 → MySQL
```

---

## 集群环境

| 节点 | 主机名 | 角色 |
|------|--------|------|
| 主节点 | \<NODE1\> | NameNode / ResourceManager / HiveMetaStore / Kafka Broker / Flink JobManager |
| 从节点 | \<NODE2\> | DataNode / NodeManager / Flink TaskManager |
| 从节点 | \<NODE3\> | DataNode / NodeManager / Flink TaskManager |

| 组件 | 版本 |
|------|------|
| Hadoop | 3.1.3 |
| Hive | 3.1.2 |
| Spark | 3.1.1 |
| Flink | 1.14.0 |
| Kafka | 2.4.1 |
| Flume | 1.9.0 |
| Redis | 6.x |
| MySQL | 8.x |

---

## 目录结构

```
├── docs/
│   ├── architecture.svg            # 数据流架构图（三条链路全览）
│   └── 运维踩坑记录.md             # 集群搭建与任务运维实操记录
├── pom.xml
├── src/main/resources/
│   ├── hive-site.xml               # Hive 配置模板（占位符版）
│   ├── hive_create_tables          # Hive ODS/DWD/DWS 建表 DDL
│   ├── createMySQLtables           # MySQL ADS 结果表 DDL
│   └── flink_result_mysql          # Flink 结果表 DDL
└── src/main/scala/
    ├── conf/BaseConf.scala         # 全局配置（环境变量注入）
    ├── spark/
    │   ├── toods/   MysqlToHiveODS.scala     # ODS 抽取
    │   ├── todwd/   ToHiveDWD.scala          # DWD 清洗
    │   ├── todws/   ToDWSTask1.scala         # DWS 聚合
    │   ├── toads/   Humidity / PM10 / RunAvg / TimeTop2  # ADS 指标
    │   └── utils/   ConfUtils / TimeTransform
    ├── flink/
    │   ├── ads/     ChangeStateOtherToRunAgg / EnvTemperatureMonitor / EveryMinOutLast3minMaxWarningMachine
    │   ├── caseclass/  数据结构定义
    │   └── flume/   Flume 采集配置文件
    └── sparkml/
        ├── TransformData.scala     # 特征工程（XML 解析 UDF）
        └── PredicAlrm.scala        # SVM 模型训练与预测
```

---

## 离线数仓分层说明

| 层级 | 内容 |
|------|------|
| ODS | Spark JDBC 全量抽取 MySQL 5 张表，按日期分区写入 Hive |
| DWD | 去重（DISTINCT / ROW_NUMBER 窗口函数），补审计字段，事实表+维表建模 |
| DWS | 各设备生产耗时聚合预计算，供 ADS Top2 指标使用 |
| ADS | 4 个指标：湿度对比 / PM10 对比 / 运行时长对比 / 生产耗时 Top2 |

---

## 实时链路说明

| 任务 | 技术要点 | 输出 |
|------|----------|------|
| 设备状态转换计数 | KeyedProcessFunction + ValueState 状态机 | MySQL |
| 温度超阈值预警 | KeyedProcessFunction + Processing Time Timer | Redis HSET |
| 近三分钟预警 TopN | 滑动窗口(3min/1min) + AggregateFunction + 二次排序 | Redis HSET |

---

## 数据挖掘说明

- 特征工程：自定义 UDF（dom4j 解析 XML），提取主轴转速、负载、进给速度等 14 个数值特征
- 模型：SparkML LinearSVC（SVM 二分类），标签：报警=1 / 正常=0
- 评估：准确率（Accuracy）+ F1-score，8:2 切分

---

## 使用前配置

替换以下占位符：

| 占位符 | 说明 |
|--------|------|
| `<MYSQL_HOST>` | MySQL 所在节点 IP |
| `<MYSQL_USER>` | MySQL 用户名 |
| `<MYSQL_PASSWORD>` | MySQL 密码 |
| `<HIVE_HOST>` | Hive MetaStore 节点 |
| `<KAFKA_BOOTSTRAP>` | Kafka broker 地址（如 node1:9092）|
| `<REDIS_HOST>` | Redis 节点地址 |
| `<NAMENODE_HOST>` | HDFS NameNode 地址 |

推荐通过环境变量注入，`ConfUtils.scala` 已支持 `sys.env.getOrElse` 读取。
