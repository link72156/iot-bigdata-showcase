package spark.toads

import org.apache.spark.sql.SparkSession

/**
 * ADS 指标 2：设备每月 PM10 平均浓度对比
 *
 * 逻辑与 Humidity 相同，字段换为 PM10，结果写入 MySQL.machine_runningAVG_compare
 *
 * 提交：--class spark.toads.PM10
 */
object PM10 {
  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr
    // CTE: avgByID(PM10) → avgByAll(PM10) → JOIN → CASE WHEN 高/低/相同
    spark.stop()
  }
  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
