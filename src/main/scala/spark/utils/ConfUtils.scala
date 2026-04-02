package spark.utils

object ConfUtils {

  val MYSQL_HOST = sys.env.getOrElse("MYSQL_HOST", "<MYSQL_HOST>")
  val ToMysqlDatabase = sys.env.getOrElse("MYSQL_DATABASE", "s_industry")
  val FromMysqlDatabases = sys.env.getOrElse("MYSQL_DATABASE", "s_industry")
  var flinkDatabas = sys.env.getOrElse("MYSQL_DATABASE", "s_industry")
  var BIDatabase = "s_show"

  val MySQLURL = "jdbc:mysql://" + MYSQL_HOST + ":3306/" + ToMysqlDatabase + "?characterEncoding=UTF-8&autoReconnect=true&failOverReadOnly=false"
  val MysqlExtractURL = "jdbc:mysql://" + MYSQL_HOST + ":3306/" + FromMysqlDatabases + "?characterEncoding=UTF-8&autoReconnect=true&failOverReadOnly=false"
  val MysqlBIURL = "jdbc:mysql://" + MYSQL_HOST + ":3306/" + BIDatabase + "?characterEncoding=UTF-8&autoReconnect=true&failOverReadOnly=false"
  val MySQFlinkLURL = "jdbc:mysql://" + MYSQL_HOST + ":3306/" + flinkDatabas + "?characterEncoding=UTF-8&autoReconnect=true&failOverReadOnly=false"

  val MySQLDriver = "com.mysql.jdbc.Driver"
  val MySQLUser = sys.env.getOrElse("MYSQL_USER", "<MYSQL_USER>")
  val MySQLPassword = sys.env.getOrElse("MYSQL_PASSWORD", "<MYSQL_PASSWORD>")


  val BOOTSTRAPSERVERS = sys.env.getOrElse("KAFKA_BOOTSTRAP", "<KAFKA_BOOTSTRAP>")
  val GroupID = "s"
  val ProduceRecordTopic = "ProduceRecord"
  val ChangeRecordTopic = "ChangeRecord"
  val environmentdataTopic = "EnvironmentData"
  val EARLIESTOffset = "earliest"


  val REDISHOST = sys.env.getOrElse("REDIS_HOST", "<REDIS_HOST>")
  val REDISPORT = 6379
  val REDISMaxTotal = 100
  val REDISTimeout = 1000 * 10




}