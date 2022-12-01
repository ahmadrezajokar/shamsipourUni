package jokar.ahmadreza.shahidshamsiporuniversity.rv

import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.InfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.BaseDataSource
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import jokar.ahmadreza.shahidshamsiporuniversity.network.RemoteData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject


class RepositoryBD @Inject constructor(
    private val remoteData: RemoteData
) : BaseDataSource() {


    suspend fun fetchLogin(loginModel: LoginModel) = remoteData.findCheckLogin(loginModel)

    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) = remoteData.fetchUpdateInfo(uInfoAccountModel)

    suspend fun findInfoAccount(): Flow<NetworkResult<InfoAccountModel>?> {
        return flow<NetworkResult<InfoAccountModel>> {
            safeApiCall { remoteData.findInfoAccount() }?.let { emit(it) }
        }.flowOn(Dispatchers.IO)
    }

    suspend fun fetchChangePassword(changePasswordModel: ChangePasswordModel) = remoteData.fetchChangePassword(changePasswordModel)


}