package flink.ads

import flink.caseclass.{EnvTemperatureMonitoeBean, EnvTemperatureMonitorOutBean}
import org.apache.flink.streaming.api.functions.KeyedProcessFunction
import org.apache.flink.streaming.api.scala._
import org.apache.flink.util.Collector

/**
 * 实时任务 2：温度持续超阈值预警
 *
 * 数据链路：Flume → Kafka(EnvironmentData) → Flink → Redis
 *
 * 核心实现：KeyedProcessFunction + Processing Time Timer
 *   - 按 BaseID 分组
 *   - 温度持续上升时注册定时器（阈值时长后触发）
 *   - 触发前温度下降 → 取消定时器，重置计时
 *   - 定时器触发 → 输出预警记录，写入 Redis Hash（key: env_temperature_monitor）
 *
 * Flink 提交：
 *   flink run -m yarn-cluster -p 4 -yjm 2G -ytm 2G
 *     -c flink.ads.EnvTemperatureMonitor <jar> yarn
 */
object EnvTemperatureMonitor {
  def main(args: Array[String]): Unit = {
    val env = buildEnv(args)
    // Kafka source → map → keyBy(BaseID) → process(温度监控逻辑) → RedisSink
    env.execute("Env_Temperature_Monitor")
  }
  private def buildEnv(args: Array[String]) = ???
}

/**
 * Redis Sink Mapper
 * HSET env_temperature_monitor  field: "BaseID-time"  value: 预警描述
 */
