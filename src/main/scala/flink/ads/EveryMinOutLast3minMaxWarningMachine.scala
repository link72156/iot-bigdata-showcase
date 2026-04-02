package flink.ads

import flink.caseclass.{MinOutLast3minMaxWarningBean, SinkMinOutLast3minMaxWarningBean}
import org.apache.flink.api.common.state.{ListState, ValueState}
import org.apache.flink.streaming.api.functions.KeyedProcessFunction
import org.apache.flink.streaming.api.scala._
import org.apache.flink.streaming.api.windowing.assigners.SlidingProcessingTimeWindows
import org.apache.flink.streaming.api.windowing.time.Time
import org.apache.flink.util.Collector

import scala.collection.mutable.ListBuffer

/**
 * 实时任务 3：每分钟输出近三分钟预警次数最多的设备
 *
 * 数据链路：Flume → Kafka(ChangeRecord) → Flink → Redis
 *
 * 核心实现：滑动窗口 + TopN 排序
 *   - 过滤 state="预警" 的记录
 *   - SlidingProcessingTimeWindows(3min, 1min)
 *   - AggregateFunction 统计各设备预警次数
 *   - ProcessWindowFunction 附加窗口结束时间
 *   - 二次 keyBy(window_time) + KeyedProcessFunction + ListState
 *     → 等窗口内所有 key 到齐后，按预警次数降序排序，取第一条输出
 *   - 结果写入 Redis Hash（key: warning_last3min_everymin_out）
 *
 * Flink 提交：
 *   flink run -m yarn-cluster -p 4 -yjm 3G -ytm 2G
 *     -c flink.ads.EveryMinOutLast3minMaxWarningMachine <jar> yarn
 */
object EveryMinOutLast3minMaxWarningMachine {
  def main(args: Array[String]): Unit = {
    val env = buildEnv(args)
    // KafkaSource → filter("预警") → keyBy(machine_id)
    //   → SlidingWindow(3min,1min) → aggregate + processWindow
    //   → keyBy(window_time) → process(TopN排序) → RedisSink
    env.execute("EveryMin_Out_Last3min_Max_WarningMachine")
  }
  private def buildEnv(args: Array[String]) = ???
}
