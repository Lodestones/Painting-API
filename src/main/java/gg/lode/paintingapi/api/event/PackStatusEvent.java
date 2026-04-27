package gg.lode.paintingapi.api.event;

import gg.lode.paintingapi.api.model.PackStatus;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface PackStatusEvent {
    @NotNull UUID getPlayerId();
    @NotNull String getServerName();
    @NotNull PackStatus getStatus();
    boolean isRequiredForServer();
}
