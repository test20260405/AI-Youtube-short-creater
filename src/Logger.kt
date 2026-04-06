package singleton.chocolate

import java.io.File
import java.util.Date

//class Logger {
//}

object Logger {
    fun getInstance() : Logger = this

    fun logEvent(event_str: String) {
        val message = "[Ev] [${Date().toString()}] event_str"
        writeLog("[Err} [${Date().toString()}] event_str\n")
    }

    fun logError(error_str: String) {

    }
    fun writeLog(log_msg: String) {
        File("log.dat").appendText(log_msg)
    }
}