package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class DoneNoBatModel(
    @Json(name = "id") val id: String?
)