package school.sorokin.hibernatecore.springboottest.dto;

import java.time.LocalDateTime;

public record ServerErrorDTO(
        String message,
        String detailedMessage,
        LocalDateTime dateTime
)
{
}
