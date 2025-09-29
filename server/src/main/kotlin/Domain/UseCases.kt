package com.kotlin.grpc.Domain

import Domain.Location
import Domain.LocationRequest
import kotlin.random.Random

suspend fun getLocationForUser(req: LocationRequest): Location {
    val coordinates = List(2) { Random.nextDouble(0.0, 100.0) }
    return Location(coordinates.component1().toString(), coordinates.component2().toString())
}