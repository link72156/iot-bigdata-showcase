package spark.toods

import org.apache.spark.sql.SparkSession
import spark.utils.ConfUtils

/**
 * ODS 层数据抽取
 *
 * 职责：通过 Spark JDBC 将 MySQL 源库中的工业设备数据全量抽取到 Hive ODS 层，
 *       按 etldate（T-1）分区写入，为下游 DWD 清洗提供原始数据。
 *
 * 涉及表：ChangeRecord / BaseMachine / MachineData / ProduceRecord / EnvironmentData
 *
 * 提交命令：
 *   spark-submit --master yarn --driver-cores 4 --num-executors 2
 *     --executor-memory 3g --executor-cores 4
 *     --files /opt/module/hive-3.1.2/conf/hive-site.xml
 *     --class spark.toods.MysqlToHiveODS <jar> onyarn
 */
object MysqlToHiveODS {

  def main(args: Array[String]): Unit = {

    val spark = buildSparkSession(args)
    val datestr = getPreviousDayStr

    // 依次抽取 5 张源表，写入对应 ODS 分区
    extractTable(spark, "ChangeRecord",     "ods.ChangeRecord",     datestr)
    extractTable(spark, "BaseMachine",      "ods.basemachine",      datestr)
    extractTable(spark, "MachineData",      "ods.machinedata",      datestr)
    extractTable(spark, "ProduceRecord",    "ods.producerecord",    datestr)
    extractTable(spark, "EnvironmentData",  "ods.environmentdata",  datestr)

    spark.stop()
  }

  /**
   * 通用 JDBC 抽取方法
   * 读取源表 → 注册临时视图 → INSERT OVERWRITE 写入 Hive ODS 分区
   */
  private def extractTable(spark: SparkSession, srcTable: String,
                            hiveTable: String, datestr: String): Unit = {
    // 实现略（JDBC read → createTempView → spark.sql INSERT OVERWRITE）
  }

  private def buildSparkSession(args: Array[String]): SparkSession = ???
  private def getPreviousDayStr: String = ???
}
