package Presentation.rpc

import Domain.Location
import Domain.LocationRequest
import LocationServiceGrpcKt.LocationServiceCoroutineImplBase
import com.kotlin.grpc.Domain.getLocationForUser
import LocationServiceOuterClass.Location as RpcLocation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.lang.Thread.sleep

class LocationGrpcService : LocationServiceCoroutineImplBase( ) {
    override fun getLocation(request: LocationServiceOuterClass.GetLocationRequest): Flow<RpcLocation> {
        val locationRequest = LocationRequest(request.userID)
        return flow {
            while(true){
                emit(getLocationForUser(locationRequest).toRPCLocation())
                sleep(500)
            }
        }
    }
}

fun Location.toRPCLocation(): RpcLocation {
    return RpcLocation.newBuilder().setLat(this.lat).setLong(this.long).build();
}