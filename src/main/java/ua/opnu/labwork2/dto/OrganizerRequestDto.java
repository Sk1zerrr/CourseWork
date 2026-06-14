package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Запит на створення або оновлення організатора заходу")
public class OrganizerRequestDto {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    @Schema(
            description = "Ім'я організатора заходу. Має містити від 2 до 50 символів",
            example = "Іван",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50)
    @Schema(
            description = "Прізвище організатора заходу. Має містити від 2 до 50 символів",
            example = "Петренко",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String lastName;

    @Email(message = "Email is invalid")
    @Schema(
            description = "Електронна пошта організатора. Має відповідати формату email",
            example = "ivan.petrenko@gmail.com"
    )
    private String email;

    @NotBlank(message = "Phone is required")
    @Schema(
            description = "Контактний номер телефону організатора",
            example = "+380671112233",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String phone;

    public OrganizerRequestDto() {
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}