package dev.flee1son.eventmanager.exceptions;

import java.time.LocalDateTime;

public record ErrorMessageDto(
        String message,
        String detailedMessage,
        LocalDateTime dateTime
) {
}
