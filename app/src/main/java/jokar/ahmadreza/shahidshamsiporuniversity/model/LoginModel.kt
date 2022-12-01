package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class LoginModel(
    @Json(name = "username")
    val username: String = "",
    @Json(name = "password")
    val password: String = "",
    @Json(name = "token") val token: String = ""
)
