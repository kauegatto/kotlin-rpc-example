package Presentation.rpc

import Domain.Location
import Domain.LocationRequest
import LocationServiceGrpcKt.LocationServiceCoroutineImplBase
import com.kotlin.grpc.Domain.getLocationForUser
import LocationServiceOuterClass.Location as RpcLocation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

 class LocationGrpcService : LocationServiceCoroutineImplBase( ) {
    override fun getLocation(request: LocationServiceOuterClass.GetLocationRequest): Flow<RpcLocation> {
        var locationRequest = LocationRequest(request.userID)
        return flow {
            emit(getLocationForUser(locationRequest).toRPCLocation())
        }
    }
}

fun Location.toRPCLocation(): RpcLocation {
    return RpcLocation.newBuilder().setLat(this.lat).setLong(this.long).build();
}