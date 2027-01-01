package mxmou.prpo.unlock.api;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.ForbiddenException;
import mxmou.prpo.unlock.api.model.SetRoomLocked200Response;
import mxmou.prpo.unlock.api.model.SetRoomLockedRequest;
import mxmou.prpo.unlock.service.NoReservationException;
import mxmou.prpo.unlock.service.UnlockService;

public class RoomResource implements RoomApi {
    @Inject
    UnlockService service;

    public SetRoomLocked200Response setRoomLocked(
            Integer room, @Valid @NotNull SetRoomLockedRequest request) {
        try {
            boolean locked = service.setRoomLocked(room, request.getLocked(), request.getUserId());
            return new SetRoomLocked200Response().locked(locked);
        } catch (NoReservationException e) {
            throw new ForbiddenException(e);
        }
    }
}
