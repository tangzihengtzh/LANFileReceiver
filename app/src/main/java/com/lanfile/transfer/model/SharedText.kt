package com.lanfile.transfer.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/** 每次启动服务独享一份，旧连接即使延迟写入也不会影响新会话。 */
class SharedText {
    private val current = MutableStateFlow("")
    val text = current.asStateFlow()

    fun publish(value: String): Boolean {
        if (value.toByteArray(Charsets.UTF_8).size > MAX_BYTES) return false
        current.value = value
        return true
    }

    companion object {
        const val MAX_BYTES = 64 * 1024
    }
}
