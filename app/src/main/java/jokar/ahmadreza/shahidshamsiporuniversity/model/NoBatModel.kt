package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class NoBatModel(
    @Json(name = "admin") val admin: Int? = 0,
    @Json(name = "start_data_time") val start_data_time: String? = "",
    @Json(name = "end_data_time") val end_data_time: String? = "",
)
