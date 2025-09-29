plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.protobuf)
}

group = "com.kotlin.grpc"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    protobuf(project(":protos"))

    api(libs.kotlinx.coroutines.core)

    api(libs.grpc.stub)
    api(libs.grpc.protobuf)
    api(libs.protobuf.java. util)
    api(libs.protobuf.kotlin)
    api(libs.grpc.kotlin.stub)
}


tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(24)
}


protobuf {
    protoc { artifact = libs.protoc.asProvider().get().toString() }
    plugins {
        create("grpc") { artifact = libs.protoc.gen.grpc.java.get().toString() }
        create("grpckt") { artifact = libs.protoc.gen.grpc.kotlin.get().toString() + ":jdk8@jar" }
    }
    generateProtoTasks {
        all().forEach {
            it.plugins {
                create("grpc")
                create("grpckt")
            }
            it.builtins { create("kotlin") }
        }
    }
}