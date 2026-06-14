package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.domain.Building;

public interface BuildingRepository
        extends JpaRepository<Building, Long> {
}