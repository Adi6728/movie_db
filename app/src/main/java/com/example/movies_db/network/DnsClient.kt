package com.example.movies_db.network

import okhttp3.OkHttpClient
import okhttp3.dnsoverhttps.DnsOverHttps
import okhttp3.HttpUrl.Companion.toHttpUrl

object DnsClient {

    fun createOkHttpClient(): OkHttpClient {


        val bootstrapClient = OkHttpClient.Builder()
            .build()


        val dnsOverHttps = DnsOverHttps.Builder()
            .client(bootstrapClient)
            .url("https://dns.google/dns-query".toHttpUrl())
            .build()


        return OkHttpClient.Builder()
            .dns(dnsOverHttps)
            .build()
    }
}
