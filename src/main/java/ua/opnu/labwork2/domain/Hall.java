package ua.opnu.labwork2.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Table(name = "halls")
@Schema(description = "Модель конференц-залу")
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Унікальний ідентифікатор конференц-залу",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Назва конференц-залу",
            example = "Grand Hall",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @Schema(
            description = "Місткість конференц-залу",
            example = "120",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer capacity;

    @Schema(
            description = "Поверх, на якому знаходиться конференц-зал",
            example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer floor;

    public Hall() {
    }

    public Hall(Long id,
                String name,
                Integer capacity,
                Integer floor) {

        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.floor = floor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getFloor() {
        return floor;
    }
}