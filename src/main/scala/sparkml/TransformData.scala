package sparkml

import org.apache.spark.sql.SparkSession

/**
 * 数据挖掘 - 特征工程
 *
 * 职责：从 DWD.fact_machine_data 读取设备运行记录，
 *       解析 XML 格式的 machine_record_data 字段，提取 14 个数值特征，
 *       写入 DWD.fact_machine_learning_data 供 SVM 模型使用。
 *
 * 核心技术点：
 *   - 自定义 UDF（get_xmldata）：使用 dom4j 解析 XML，提取主轴转速、负载、
 *     进给速度、内存使用等 14 个字段，返回 Double Array
 *   - 标签处理：machine_record_state = '报警' → 1，其他 → 0（二分类标签）
 *   - 读取最大分区：show partitions → 排序取最新
 *
 * 提交：
 *   spark-submit --master yarn --driver-cores 2 --num-executors 2
 *     --executor-memory 4g --executor-cores 4
 *     --files /opt/module/hive-3.1.2/conf/hive-site.xml
 *     --class sparkml.TransformData <jar> onyarn
 */
object TransformData {
  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    // 1. 注册 UDF get_xmldata：dom4j 解析 XML → Array[Double](14个特征)
    // 2. 读取最新分区的 fact_machine_data
    // 3. INSERT OVERWRITE fact_machine_learning_data
    spark.stop()
  }
  private def buildSparkSession(args: Array[String]): SparkSession = ???
}
