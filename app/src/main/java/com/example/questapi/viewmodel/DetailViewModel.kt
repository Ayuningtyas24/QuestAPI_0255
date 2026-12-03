@file:OptIn(InternalSerializationApi::class)

package com.example.questapi.viewmodel

import com.example.questapi.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi


sealed interface StatusDetail{
    data class Success(val detailSiswa: DataSiswa) : StatusDetail
    object Error : StatusDetail
    object Loading : StatusDetail
}