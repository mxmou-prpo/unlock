package mxmou.prpo.unlock.service;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MockUnlockClient implements UnlockClient {
    @Override
    public boolean setRoomLocked(int room, boolean locked) {
        return locked;
    }
}
