package spark.toads

import org.apache.spark.sql.SparkSession

/**
 * ADS 指标 4：各设备生产耗时最长 Top2 产品
 *
 * 逻辑：
 *   1. 从 DWS.machine_produce_per_avgtime 读取各记录耗时
 *   2. DENSE_RANK() OVER (PARTITION BY produce_machine_id ORDER BY producetime DESC)
 *   3. 取 rank=1 和 rank=2 分别 LEFT JOIN，输出 (machine_id, first_time, second_time)
 *   4. 结果追加写入 MySQL.machine_produce_timetop2
 *
 * 提交：--class spark.toads.TimeTop2
 */
object TimeTop2 {
  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr
    // CTE: topt(dense_rank) → top1(rank=1) → top2(rank=2) → LEFT JOIN → INSERT
    spark.stop()
  }
  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
