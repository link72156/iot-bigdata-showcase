package flink.ads

import flink.caseclass.ChangeStateOtherToRunAggBean
import org.apache.flink.api.common.state.{ValueState, ValueStateDescriptor}
import org.apache.flink.configuration.Configuration
import org.apache.flink.streaming.api.functions.KeyedProcessFunction
import org.apache.flink.streaming.api.scala._
import org.apache.flink.util.Collector
import spark.utils.ConfUtils

/**
 * 实时任务 1：统计各设备从其他状态切换为"运行"状态的累计次数
 *
 * 数据链路：Flume → Kafka(ChangeRecord) → Flink → MySQL
 *
 * 核心实现：KeyedProcessFunction + ValueState
 *   - 按 change_machine_id 分组
 *   - machinelastState: ValueState[String]  记录上一次状态
 *   - totalChangeTimes: ValueState[Int]     累计切换次数
 *   - 逻辑：当前状态="运行" 且 上次状态≠"运行" → 计数+1，输出结果
 *
 * Flink 提交：
 *   flink run -m yarn-cluster -p 2 -yjm 3G -ytm 2G
 *     -c flink.ads.ChangeStateOtherToRunAgg <jar> yarn
 */
object ChangeStateOtherToRunAgg {
  def main(args: Array[String]): Unit = {
    val env = buildEnv(args)
    // Kafka source → map → keyBy(machine_id) → process(ChangeStateToRunningProcess) → MySQL sink
    env.execute("Change_State_Other_To_Run_Agg")
  }
  private def buildEnv(args: Array[String]) = ???
}

/**
 * 状态转换检测处理器
 * 使用 Flink Keyed State 跟踪每台设备的历史状态，检测「其他→运行」跳变
 */
class ChangeStateToRunningProcess
    extends KeyedProcessFunction[Int, ChangeStateOtherToRunAggBean, (Int, String, Int, String)] {

  private var machinelastState: ValueState[String] = _
  private var totalChangeTimes: ValueState[Int]    = _

  override def open(parameters: Configuration): Unit = {
    machinelastState = getRuntimeContext.getState(
      new ValueStateDescriptor[String]("Change_State", classOf[String]))
    totalChangeTimes = getRuntimeContext.getState(
      new ValueStateDescriptor[Int]("totalTimes", classOf[Int]))
  }

  override def processElement(
      value: ChangeStateOtherToRunAggBean,
      ctx: KeyedProcessFunction[Int, ChangeStateOtherToRunAggBean, (Int, String, Int, String)]#Context,
      out: Collector[(Int, String, Int, String)]): Unit = {
    // 状态机逻辑：lastState != null && currentState == "运行" && lastState != "运行" → 触发输出
  }
}
