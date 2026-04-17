package com.example.app.models

import kotlinx.coroutines.time.withTimeoutOrNull

data class CloudinaryResponse(
    val url: String?=null,
    val secure_url:String?=null,
    val public_id:String?= null,
)