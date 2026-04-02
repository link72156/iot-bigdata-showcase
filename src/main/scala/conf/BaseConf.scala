package conf

/**
 * 全局配置对象
 * 数据库连接、集群地址等敏感配置通过环境变量注入，避免硬编码
 */
object BaseConf {
  val MYSQL_HOST: String     = sys.env.getOrElse("MYSQL_HOST", "<MYSQL_HOST>")
  val DATABASE: String       = sys.env.getOrElse("MYSQL_DATABASE", "s_industry")
  val MYSQLDBURL: String     = s"jdbc:mysql://$MYSQL_HOST:3306/$DATABASE?characterEncoding=UTF-8"
  val MYSQLDRIVER: String    = "com.mysql.jdbc.Driver"
  val MYSQLUSER: String      = sys.env.getOrElse("MYSQL_USER", "<MYSQL_USER>")
  val MYSQLPASSWORD: String  = sys.env.getOrElse("MYSQL_PASSWORD", "<MYSQL_PASSWORD>")
}
