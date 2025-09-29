package Presentation.rpc

import io.grpc.Server
import io.grpc.ServerBuilder


data class GrpcServer(
    val port: Int,
    val locationGrpcServer: LocationGrpcService
) {
    private val server: Server = ServerBuilder
        .forPort(port)
        .addService(locationGrpcServer)
        .build()

    fun start() {
        server.start()
        println("[GRPC] gRPC Server started, listening on $port")
        Runtime.getRuntime()
            .addShutdownHook(
                Thread {
                    println("*** shutting down gRPC server since JVM is shutting down")
                    this@GrpcServer.stop()
                    println("*** server shut down")
                },
            )
    }

    fun stop() {
        server.shutdown()
    }

    fun blockUntilShutdown() {
        server.awaitTermination()
    }
}