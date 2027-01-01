package mxmou.prpo.unlock.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UnlockServiceTest {
    @InjectMocks
    UnlockServiceImpl service;

    @Mock
    ReservationClient reservationClient;

    @Mock
    UnlockClient unlockClient;

    @Test
    void setRoomLocked() {
        int room = 1;
        String userId = "user1";
        Reservation reservation = new Reservation();
        reservation.id = "reservation1";
        reservation.userId = userId;
        reservation.room = room;
        reservation.dateFrom = OffsetDateTime.now().minusHours(1);
        reservation.dateTo = OffsetDateTime.now().plusHours(1);
        when(reservationClient.getReservations(room)).thenReturn(List.of(reservation));
        when(unlockClient.setRoomLocked(room, true)).thenReturn(true);

        boolean locked = service.setRoomLocked(room, true, userId);
        verify(unlockClient).setRoomLocked(room, true);
        assertTrue(locked);
    }
}
