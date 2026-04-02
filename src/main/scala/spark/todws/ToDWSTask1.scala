package spark.todws

import org.apache.spark.sql.SparkSession

/**
 * DWS 层聚合预计算
 *
 * 职责：从 DWD.fact_produce_record 计算每条生产记录的耗时，
 *       并通过窗口函数计算各设备的平均生产耗时，结果写入 DWS 层供 ADS 层 Top2 指标使用。
 *
 * 核心逻辑：
 *   producetime = unix_timestamp(end_time) - unix_timestamp(start_time)
 *   machineAvgtime = AVG(producetime) OVER (PARTITION BY produce_machine_id)
 *
 * 提交命令：
 *   spark-submit --master yarn --driver-cores 2 --num-executors 3
 *     --executor-memory 2g --executor-cores 2
 *     --files /opt/module/hive-3.1.2/conf/hive-site.xml
 *     --class spark.todws.ToDWSTask1 <jar> onyarn
 */
object ToDWSTask1 {

  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr

    // 过滤异常记录（produce_code_end_time = '1900-01-01 00:00:00'），计算耗时并聚合
    computeProduceAvgTime(spark, datestr)

    spark.stop()
  }

  private def computeProduceAvgTime(spark: SparkSession, datestr: String): Unit = ???
  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
