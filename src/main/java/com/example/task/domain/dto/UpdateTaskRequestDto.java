package com.example.task.domain.dto;

import com.example.task.domain.entity.TaskPriority;
import com.example.task.domain.entity.TaskStatus;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

public record UpdateTaskRequestDto(

        @NotBlank(message = ERROR_MESSAGE_FOR_TITLE )
        @Length(max=255, message = ERROR_MESSAGE_FOR_TITLE )
        String title,

        @Length(max=1000, message = ERROR_MESSAGE_FOR_DESCRIPTION )
        @Nullable
        String description,

        @FutureOrPresent(message = ERROR_MESSAGE_FOR_DUE_DATE )
        @Nullable
        LocalDate deuDate,

        @NotNull(message = ERROR_MESSAGE_FOR_PRIORITY )
        TaskPriority priority,

        @NotNull(message = ERROR_MESSAGE_FOR_STATUS )
        TaskStatus status
) {

    private static final String ERROR_MESSAGE_FOR_TITLE = "Title must be between 1 and 255 characters";

    private static final String ERROR_MESSAGE_FOR_DESCRIPTION = "Description must be under 1000 characters";

    private static final String ERROR_MESSAGE_FOR_DUE_DATE = "Date must be in future";

    private static final String ERROR_MESSAGE_FOR_PRIORITY = "Task must have a priority";

    private static final String ERROR_MESSAGE_FOR_STATUS = "Task must have a status";
}
