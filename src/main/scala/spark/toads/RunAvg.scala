package spark.toads

import org.apache.spark.sql.SparkSession

/**
 * ADS 指标 3：各车间设备月均运行时长 vs 全公司均值
 *
 * 逻辑：
 *   1. 关联 fact_change_record（state='运行'）和 dim_machine，计算每条记录运行时长
 *      duration = unix_timestamp(end_time) - unix_timestamp(start_time)
 *   2. 按 machine_id + machine_factory + 月份聚合，得到各设备月总时长
 *   3. 窗口函数：AVG OVER (PARTITION BY machine_factory) → 车间均值
 *   4. 全局 AVG → 全公司均值
 *   5. CASE WHEN 高/低/相同，追加写入 MySQL.machine_running_compare
 *
 * 提交：--class spark.toads.RunAvg
 */
object RunAvg {
  def main(args: Array[String]): Unit = {
    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr
    // 多层 CTE: aa(duration) → bb(sum) → cc(factoryAVG窗口) → dd(allAVG) → 输出
    spark.stop()
  }
  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
