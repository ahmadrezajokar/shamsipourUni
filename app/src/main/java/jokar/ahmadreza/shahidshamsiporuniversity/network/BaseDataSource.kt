package jokar.ahmadreza.shahidshamsiporuniversity.network

import retrofit2.Response


abstract class BaseDataSource {
    protected suspend fun <T> safeApiCall(call: suspend () -> Response<T>): NetworkResult<T>? {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) return NetworkResult.Success<T>(body)
            }
            return formateError(" ${response.code()} ${response.message()}")
        } catch (exception: Exception) {
            return exception.message?.let { formateError(it) }
        }
    }

    private fun <T> formateError(errorMessage: String): NetworkResult<T> {
        return NetworkResult.Error<T>("Network call has failed for a following reason: $errorMessage")
    }

}