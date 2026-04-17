package com.example.app.networks

import com.example.app.models.CloudinaryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part


interface CloudinaryAPI{
    @Multipart
    @POST("v1_1/dfaj4ld0u/image/upload")
    suspend fun uploadImage(
        @Part file: MultipartBody.Part,
        @Part("upload preset")uploadPreset: RequestBody
    ): Response<CloudinaryResponse>
}