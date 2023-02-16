package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class NoBatModel(
    @Json(name = "day") val day: String? = "",
    @Json(name = "month") val month: String? = "",
    @Json(name = "hour") val hour: String? = "",
    @Json(name = "minute") val minute: String? = "",
    @Json(name = "msg") val msg: String? = "",
    @Json(name = "status") val status: String? = ""
)
