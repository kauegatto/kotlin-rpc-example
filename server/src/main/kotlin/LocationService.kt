package com.kotlin.grpc

import Presentation.rpc.GrpcServer
import Presentation.rpc.LocationGrpcService

data class App(
    val service: LocationGrpcService
) {
    private val grpcServer = GrpcServer(SERVER_PORT, service)

    fun start() {
        println("Starting location service...")
        grpcServer.start()
        println("[HTTP] HTTP server started, listening on 8080")
        grpcServer.blockUntilShutdown()
    }

    companion object {
        const val SERVER_PORT: Int = 50051
    }
}

fun main() {
    val app = App(LocationGrpcService())

    app.start()
}