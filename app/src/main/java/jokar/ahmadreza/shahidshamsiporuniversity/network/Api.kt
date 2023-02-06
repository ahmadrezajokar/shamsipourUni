package jokar.ahmadreza.shahidshamsiporuniversity.network

import jokar.ahmadreza.shahidshamsiporuniversity.model.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*


interface Api {

    @POST(DataUrl.login)
    suspend fun fetchCheckLogin(@Body loginModel: LoginModel?): Response<LoginModel>

    @PUT(DataUrl.infoAccount)
    suspend fun fetchUpdateInfo(@Body uInfoAccountModel: UInfoAccountModel?): Response<UInfoAccountModel>

    @POST(DataUrl.noBat)
    suspend fun fetchNoBat(@Body noBatModel: NoBatModel ): Response<NoBatModel>

    @GET(DataUrl.infoAccount)
    suspend fun findInfoAccount(): Response<InfoAccountModel>

    @GET(DataUrl.message)
    suspend fun findMessage(): Response<List<MessageModel>>

    @POST(DataUrl.message)
    suspend fun fetchMessage(@Body messageModel: MessageModel): Response<MessageModel>

    @POST(DataUrl.doneNoBatReserved)
    suspend fun fetchDoneNoBatReserved(@Body doneNoBatModel: DoneNoBatModel): Response<DoneNoBatModel>

    @GET(DataUrl.noBatReserved)
    suspend fun findNoBatReserved(): Response<List<TaskModerModel>>

    @PUT(DataUrl.change_password)
    suspend fun fetchChangePassword(@Body changePasswordModel: ChangePasswordModel): Response<ChangePasswordModel>

    @Multipart
    @POST(DataUrl.photoUpdate)
    suspend fun fetchPhotoUpdate(@Part profileAvatar: MultipartBody.Part): ResponseBody
}