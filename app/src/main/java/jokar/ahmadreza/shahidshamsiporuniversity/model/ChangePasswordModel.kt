package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json

@Keep
data class ChangePasswordModel(
    @Json(name = "old_password") val oldPassword: String? = "",
    @Json(name = "new_password") val newPassword: String? = ""
)