package mxmou.prpo.unlock.service;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/reservations")
@RegisterRestClient
public interface ReservationClient {
    @GET
    List<Reservation> getReservations(@QueryParam("room") Integer room);
}
