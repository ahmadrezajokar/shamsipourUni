package jokar.ahmadreza.shahidshamsiporuniversity.network

import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.InfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*


interface Api {

    @POST(DataUrl.login)
    suspend fun findCheckLogin(@Body loginModel: LoginModel?): Response<LoginModel>

    @PUT(DataUrl.infoAccount)
    suspend fun fetchUpdateInfo(@Body uInfoAccountModel: UInfoAccountModel?): Response<UInfoAccountModel>

    @GET(DataUrl.infoAccount)
    suspend fun findInfoAccount(): Response<InfoAccountModel>

    @PUT(DataUrl.change_password)
    suspend fun fetchChangePassword(@Body changePasswordModel: ChangePasswordModel): Response<ChangePasswordModel>

}