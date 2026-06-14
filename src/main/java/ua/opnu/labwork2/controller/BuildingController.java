package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.domain.Building;
import ua.opnu.labwork2.service.BuildingService;

import java.util.List;

@RestController
@RequestMapping("/buildings")
public class BuildingController {

    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @PostMapping
    public ResponseEntity<Building> createBuilding(
            @RequestBody Building building) {

        return ResponseEntity.ok(
                buildingService.saveBuilding(building)
        );
    }

    @GetMapping
    public ResponseEntity<List<Building>> getAllBuildings() {

        return ResponseEntity.ok(
                buildingService.getAllBuildings()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Building> getBuildingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                buildingService.getBuildingById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Building> updateBuilding(
            @PathVariable Long id,
            @RequestBody Building building) {

        building.setId(id);

        return ResponseEntity.ok(
                buildingService.saveBuilding(building)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBuilding(
            @PathVariable Long id) {

        buildingService.deleteBuilding(id);

        return ResponseEntity.ok("Building deleted");
    }
}