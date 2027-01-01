package mxmou.prpo.unlock.service;

public interface UnlockService {
    boolean setRoomLocked(int room, boolean locked, String userId);
}
