package flink.caseclass

case class SinkMinOutLast3minMaxWarningBean(
                                           window_time:Long,
                                           change_machine_id:Int,
                                           Warning:Long
                                           )