package jokar.ahmadreza.shahidshamsiporuniversity.model

import androidx.annotation.Keep
import com.squareup.moshi.Json


@Keep
data class InfoAccountModel(
    @Json(name = "id") val id: Long = 0,
    @Json(name = "password") val password: String? = "",
    @Json(name = "last_login") val last_login: String? = "",
    @Json(name = "is_superuser") val is_superuser: Boolean = false,
    @Json(name = "username") val username: String? = "",
    @Json(name = "email") val email: String? = "",
    @Json(name = "is_staff") val is_staff: Boolean = true,
    @Json(name = "is_active") val is_active: Boolean = true,
    @Json(name = "data_joined") val data_joined: String? = "",
    @Json(name = "user_type") val user_type: String? = "",
    @Json(name = "first_name") val first_name: String? = "",
    @Json(name = "last_name") val last_name: String? = "",
    @Json(name = "field_study") val field_study: String? = "",
    @Json(name = "national_number") val national_number: String? = "",
    @Json(name = "phone_number") val phone_number: String? = "",
    @Json(name = "profile_picture") val profile_picture: String? = "",
)