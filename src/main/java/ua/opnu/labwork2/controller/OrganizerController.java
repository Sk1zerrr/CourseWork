package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ua.opnu.labwork2.domain.Organizer;
import ua.opnu.labwork2.dto.OrganizerRequestDto;
import ua.opnu.labwork2.dto.OrganizerResponseDto;
import ua.opnu.labwork2.service.OrganizerService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/organizers")
@Tag(
        name = "Організатори",
        description = "Операції для створення, перегляду списку та пошуку організаторів заходів"
)
public class OrganizerController {

    private final OrganizerService organizerService;

    public OrganizerController(OrganizerService organizerService) {
        this.organizerService = organizerService;
    }

    @PostMapping
    @Operation(
            summary = "Створити організатора",
            description = "Створює нового організатора заходу. Дані організатора передаються у тілі HTTP-запиту. Перед збереженням дані проходять валідацію через OrganizerRequestDto."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Організатора успішно створено"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некоректні дані запиту або помилка валідації"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Організатор з таким email вже існує"
            )
    })
    public ResponseEntity<OrganizerResponseDto> createOrganizer(
            @Valid @RequestBody OrganizerRequestDto dto) {

        Organizer organizer = new Organizer(
                null,
                dto.getFirstName(),
                dto.getLastName(),
                dto.getEmail(),
                dto.getPhone()
        );

        Organizer savedOrganizer = organizerService.saveOrganizer(organizer);

        OrganizerResponseDto response = new OrganizerResponseDto(
                savedOrganizer.getId(),
                savedOrganizer.getFirstName(),
                savedOrganizer.getLastName(),
                savedOrganizer.getEmail(),
                savedOrganizer.getPhone()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список організаторів",
            description = "Повертає список усіх організаторів заходів, які збережені у системі."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Список організаторів успішно отримано"
            )
    })
    public ResponseEntity<List<OrganizerResponseDto>> getAllOrganizers() {

        List<OrganizerResponseDto> organizers = organizerService
                .getAllOrganizers()
                .stream()
                .map(o -> new OrganizerResponseDto(
                        o.getId(),
                        o.getFirstName(),
                        o.getLastName(),
                        o.getEmail(),
                        o.getPhone()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(organizers);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати організатора за ID",
            description = "Повертає інформацію про організатора за його унікальним ідентифікатором. Якщо організатора з таким ID не існує, повертається помилка."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Організатора успішно знайдено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Організатора з указаним ID не знайдено"
            )
    })
    public ResponseEntity<OrganizerResponseDto> getOrganizerById(
            @PathVariable Long id) {

        Organizer organizer = organizerService.getOrganizerById(id);

        OrganizerResponseDto response = new OrganizerResponseDto(
                organizer.getId(),
                organizer.getFirstName(),
                organizer.getLastName(),
                organizer.getEmail(),
                organizer.getPhone()
        );

        return ResponseEntity.ok(response);
    }
}