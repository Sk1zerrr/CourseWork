package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.domain.Event;

public interface EventRepository
        extends JpaRepository<Event, Long> {
}