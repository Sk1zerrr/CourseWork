package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.domain.Organizer;
import ua.opnu.labwork2.exception.OrganizerNotFoundException;
import ua.opnu.labwork2.repository.OrganizerRepository;

import java.util.List;

@Service
public class OrganizerService {

    private final OrganizerRepository organizerRepository;

    public OrganizerService(
            OrganizerRepository organizerRepository) {

        this.organizerRepository =
                organizerRepository;
    }

    public List<Organizer> getAllOrganizers() {

        return organizerRepository.findAll();
    }

    public Organizer getOrganizerById(Long id) {

        return organizerRepository.findById(id)
                .orElseThrow(() ->
                        new OrganizerNotFoundException(id));
    }

    public Organizer saveOrganizer(
            Organizer organizer) {

        return organizerRepository.save(organizer);
    }

    public void deleteOrganizer(Long id) {

        organizerRepository.deleteById(id);
    }
}