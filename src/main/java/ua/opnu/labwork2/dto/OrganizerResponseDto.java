package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Відповідь з інформацією про організатора заходу")
public class OrganizerResponseDto {

    @Schema(
            description = "Унікальний ідентифікатор організатора",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Ім'я організатора",
            example = "Іван"
    )
    private String firstName;

    @Schema(
            description = "Прізвище організатора",
            example = "Петренко"
    )
    private String lastName;

    @Schema(
            description = "Електронна пошта організатора",
            example = "ivan.petrenko@gmail.com"
    )
    private String email;

    @Schema(
            description = "Контактний номер телефону організатора",
            example = "+380671112233"
    )
    private String phone;

    public OrganizerResponseDto(
            Long id,
            String firstName,
            String lastName,
            String email,
            String phone) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() {
        return id;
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