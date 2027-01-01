package mxmou.prpo.unlock.service;

public class NoReservationException extends RuntimeException {
    public NoReservationException() {
        super("Cannot lock or unlock a room without a valid reservation");
    }
}
