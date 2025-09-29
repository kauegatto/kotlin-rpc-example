package Domain

import java.util.UUID

data class Location(
    val lat: String,
    val long: String
)

typealias IP = String
typealias ownerId = UUID

data class Device(
    val deviceName: String,
    val ip: IP,
    val ownerId: ownerId
)
