package jokar.ahmadreza.shahidshamsiporuniversity.utils

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import androidx.activity.result.ActivityResultLauncher

open class SharedPref ( context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences("uniShamPour", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = preferences.edit()


    fun fetchLogin(boolean: Boolean) {
        editor.putBoolean("login", boolean)
        editor.apply()
    }

    fun fetchHeader(token: String) {
        editor.putString("token", token)
        editor.apply()
    }

    fun saveInformationAccount(
        first_name: String,
        last_name: String,
        phone_number: String?,
        last_login: String,
        username: String,
        email: String,
        user_type: String,
        field_study: String,
        national_number: String,
        profile_picture: String,
    ) {
        editor.putString("first_name", first_name)
        editor.putString("last_name", last_name)
        editor.putString("phone_number",phone_number)
        editor.putString("last_login", last_login)
        editor.putString("username", username)
        editor.putString("email", email)
        editor.putString("user_type", user_type)
        editor.putString("field_study", field_study)
        editor.putString("national_number", national_number)
        editor.putString("profile_picture", profile_picture)
        editor.apply()
    }

    fun findFirstName() = preferences.getString("first_name", "first_name")
    fun findLastName() = preferences.getString("last_name", "last_name")
    fun findPhoneNumber() = preferences.getString("phone_number", "phone_number")
    fun findLastLogin() = preferences.getString("last_login", "last_login")
    fun findUserName() = preferences.getString("username", "username")
    fun findEmail() = preferences.getString("email", "email")
    fun findUserType() = preferences.getString("user_type", "user_type")
    fun findFieldStudy() = preferences.getString("field_study", "field_study")
    fun findNationalNumber() = preferences.getString("national_number", "national_number")
    fun findProfilePicture() = preferences.getString("profile_picture", "profile_picture")
    fun findLogin() = preferences.getBoolean("login", false)
    fun findHeader() = preferences.getString("token", "")

    fun clearAllData() {
        editor.clear()
        editor.apply()
    }
}

