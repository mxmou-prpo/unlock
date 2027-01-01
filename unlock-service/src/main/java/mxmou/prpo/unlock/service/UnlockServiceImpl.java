package mxmou.prpo.unlock.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.OffsetDateTime;
import java.util.List;

@ApplicationScoped
public class UnlockServiceImpl implements UnlockService {
    @RestClient
    ReservationClient reservationClient;

    @Inject
    UnlockClient unlockClient;

    @Override
    public boolean setRoomLocked(int room, boolean locked, String userId) {
        OffsetDateTime now = OffsetDateTime.now();
        List<Reservation> reservations = reservationClient.getReservations(room);
        for (Reservation reservation : reservations) {
            // Proper authentication will be implemented later
            if (userId.equals(reservation.userId) &&
                    room == reservation.room &&
                    now.isAfter(reservation.dateFrom) &&
                    now.isBefore(reservation.dateTo)) {
                return unlockClient.setRoomLocked(room, locked);
            }
        }
        throw new NoReservationException();
    }
}
