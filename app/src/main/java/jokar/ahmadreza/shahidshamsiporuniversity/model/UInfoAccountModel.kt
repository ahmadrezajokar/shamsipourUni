package jokar.ahmadreza.shahidshamsiporuniversity.model

import android.graphics.Bitmap
import androidx.annotation.Keep
import com.squareup.moshi.Json


@Keep
data class UInfoAccountModel(
    @Json(name = "first_name") val first_name :String?,
    @Json(name = "last_name") val last_name :String?,
    @Json(name = "phone_number") val phone_number :Long?,
    @Json(name = "email") val email :String?,
)