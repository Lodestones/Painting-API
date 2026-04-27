package gg.lode.paintingapi.api.event;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface PackPreSendEvent {
    @NotNull UUID getPlayerId();
    @NotNull String getServerName();
    @NotNull String getPackName();
    @NotNull String getPackUrl();
    @NotNull String getPackHash();

    boolean isCancelled();
    void setCancelled(boolean cancelled);
}
