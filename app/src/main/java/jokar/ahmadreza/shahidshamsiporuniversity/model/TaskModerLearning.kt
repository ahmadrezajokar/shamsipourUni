package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class TaskModerModel(
    @Json(name = "id") val id: Int? = 0,
    @Json(name = "start_date_time") val start_date_time: String?,
    @Json(name = "end_date_time") val end_date_time: String?,
    @Json(name = "student") val infoAccountModel: InfoAccountModel = InfoAccountModel(),
)
