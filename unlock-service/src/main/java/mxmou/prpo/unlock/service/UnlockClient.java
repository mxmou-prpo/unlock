package mxmou.prpo.unlock.service;

public interface UnlockClient {
    boolean setRoomLocked(int room, boolean locked);
}
