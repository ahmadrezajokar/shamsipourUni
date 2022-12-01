package jokar.ahmadreza.shahidshamsiporuniversity.network

import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import retrofit2.http.Body
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) : BaseDataSource() {

    suspend fun findCheckLogin(loginModel:LoginModel) = api.findCheckLogin(loginModel)
    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) = api.fetchUpdateInfo(uInfoAccountModel)
    suspend fun findInfoAccount() = api.findInfoAccount()
    suspend fun fetchChangePassword(changePasswordModel: ChangePasswordModel) = api.fetchChangePassword(changePasswordModel)
}