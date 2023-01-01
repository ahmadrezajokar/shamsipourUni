package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class MessageModel(
    @Json(name = "title") val title: String?,
    @Json(name = "msg") val description: String?,
    @Json(name = "user") val user: Long?
)