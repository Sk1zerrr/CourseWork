package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Стандартна відповідь сервера у випадку помилки")
public class ApiErrorResponse {

    @Schema(
            description = "Дата та час виникнення помилки",
            example = "2026-05-29T14:30:00"
    )
    private LocalDateTime timestamp;

    @Schema(
            description = "HTTP-статус помилки",
            example = "400"
    )
    private int status;

    @Schema(
            description = "Коротка назва помилки",
            example = "Bad Request"
    )
    private String error;

    @Schema(
            description = "Детальний опис помилки",
            example = "Некоректні дані запиту"
    )
    private String message;

    @Schema(
            description = "Шлях запиту, під час якого виникла помилка",
            example = "/halls/1"
    )
    private String path;

    @Schema(
            description = "Мапа помилок валідації"
    )
    private Map<String, String> validationErrors;

    public ApiErrorResponse() {
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public Map<String, String> getValidationErrors() {
        return validationErrors;
    }
}