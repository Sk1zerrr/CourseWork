package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ua.opnu.labwork2.domain.Hall;
import ua.opnu.labwork2.service.HallService;

import java.util.List;

@RestController
@RequestMapping("/halls")
@Tag(
        name = "Конференц-зали",
        description = "Операції для створення, перегляду, оновлення та видалення конференц-залів"
)
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @PostMapping
    @Operation(
            summary = "Створити зал",
            description = "Створює новий конференц-зал. Дані залу передаються у тілі HTTP-запиту. Після створення зал зберігається у системі."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Зал успішно створено"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некоректні дані запиту"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Зал з такими даними вже існує"
            )
    })
    public ResponseEntity<Hall> createHall(
            @RequestBody Hall hall) {

        return ResponseEntity.ok(
                hallService.saveHall(hall)
        );
    }

    @GetMapping
    @Operation(
            summary = "Отримати список залів",
            description = "Повертає список усіх конференц-залів, які збережені у системі."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Список конференц-залів успішно отримано"
            )
    })
    public ResponseEntity<List<Hall>> getAllHalls() {

        return ResponseEntity.ok(
                hallService.getAllHalls()
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати зал за ID",
            description = "Повертає інформацію про конференц-зал за його унікальним ідентифікатором. Якщо зал не знайдено, сервер повертає помилку."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Зал успішно знайдено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Зал з указаним ID не знайдено"
            )
    })
    public ResponseEntity<Hall> getHallById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                hallService.getHallById(id)
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити зал",
            description = "Оновлює дані конференц-залу за його ID. Ідентифікатор береться з URL, після чого дані залу зберігаються у системі."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Дані залу успішно оновлено"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некоректні дані запиту"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Зал з указаним ID не знайдено"
            )
    })
    public ResponseEntity<Hall> updateHall(
            @PathVariable Long id,
            @RequestBody Hall hall) {

        hall.setId(id);

        return ResponseEntity.ok(
                hallService.saveHall(hall)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити зал",
            description = "Видаляє конференц-зал за його унікальним ідентифікатором. Якщо зал не існує, сервер повертає помилку."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Зал успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Зал з указаним ID не знайдено"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Зал неможливо видалити, оскільки він використовується в інших записах"
            )
    })
    public ResponseEntity<String> deleteHall(
            @PathVariable Long id) {

        hallService.deleteHall(id);

        return ResponseEntity.ok("Hall deleted");
    }
}