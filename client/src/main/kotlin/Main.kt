package com.kotlin.grpc


import LocationServiceGrpcKt.LocationServiceCoroutineStub
import LocationServiceOuterClass
import LocationServiceOuterClass.GetLocationRequest
import io.grpc.ManagedChannel
import io.grpc.netty.NettyChannelBuilder
import jdk.internal.net.http.common.Log.channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.runBlocking
import java.util.UUID

data class LocationServiceClient(private val channel: ManagedChannel) {
    val locationClient = LocationServiceCoroutineStub(channel)
     fun getLocation(ownerId: UUID) : Flow<LocationServiceOuterClass.Location> {
        val id = ownerId.toString()
        val locationRequest = GetLocationRequest.newBuilder()
            .setUserID(id)
            .build()
        return locationClient.getLocation(locationRequest)
    }
}

fun main() = runBlocking {
    val channel = NettyChannelBuilder
        .forAddress("localhost",50051)
        .usePlaintext()
        .build()

    val client = LocationServiceClient(channel)

    client.getLocation(UUID.randomUUID())
        .collect { location ->
            println("Processing: $location")
        }
}