package flink.caseclass

case class SinkHbaseMinOutLast3minMaxWarningBean(
                                                  window_time: String,
                                                  change_machine_id: String,
                                                  Warning: String
                                                )