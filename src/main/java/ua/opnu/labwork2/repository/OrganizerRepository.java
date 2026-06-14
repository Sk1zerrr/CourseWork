package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.domain.Organizer;

public interface OrganizerRepository
        extends JpaRepository<Organizer, Long> {
}