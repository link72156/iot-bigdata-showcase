package spark.toads

import org.apache.spark.sql.SparkSession
import spark.utils.ConfUtils

/**
 * ADS 指标 1：设备每日平均湿度对比
 *
 * 逻辑：
 *   1. 按 BaseID + 月份分组，计算各设备平均湿度 (avgByID)
 *   2. 按月份分组，计算全厂所有设备平均湿度 (allAVG)
 *   3. 两者 LEFT JOIN，输出对比结果（高/低/相同）
 *   4. 结果覆盖写入 MySQL.machine_humidityAVG_compare
 *
 * 提交：--class spark.toads.Humidity
 */
object Humidity {
  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr
    // CTE: avgByID → avgByAll → JOIN → CASE WHEN 高/低/相同
    // result.write.mode("overwrite").jdbc(MySQLURL, "machine_humidityAVG_compare", prop)
    spark.stop()
  }
  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
