package com.odk.Service.Interface.Service;

import com.odk.Entity.Activite;
import com.odk.Entity.Entite;
import com.odk.Entity.Participant;
import com.odk.Repository.ActiviteRepository;
import com.odk.Repository.EntiteOdcRepository;
import com.odk.Repository.ParticipantRepository;
import com.odk.dto.ReportingDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportingService {

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private EntiteOdcRepository entiteOdcRepository;

    @Autowired
    private ActiviteRepository activiteRepository;

    /** Liste des activités */
    public List<Activite> getAllActivites() {
        return activiteRepository.findAll();
    }

    /** Liste des entités */
    public List<Entite> getAllEntites() {
        return entiteOdcRepository.findAll();
    }

    /** Reporting par activité */
    public List<ReportingDTO> getReportingByActivite(Long activiteId) {
        List<Participant> participants = participantRepository.findByActiviteId(activiteId);

        return participants.stream()
                .map(p -> new ReportingDTO(
                        p.getNom(),
                        p.getPrenom(),
                        p.getEmail(),
                        p.getPhone(),
                        null,
                        p.getActivite() != null ? p.getActivite().getNom() : null,
                        null
                )).collect(Collectors.toList());
    }

    /** Reporting par entité ID */
    public List<ReportingDTO> getReportingByEntiteId(Long entiteId) {
        Entite e = entiteOdcRepository.findById(entiteId).orElse(null);
        if (e == null) return List.of();

        return List.of(new ReportingDTO(
                null, null, null, null,
                null,
                null,
                e.getNom()
        ));
    }

    /** Reporting par entité avec date */
    public List<ReportingDTO> getReportingByEntiteDate(LocalDate start, LocalDate end) {
        List<Entite> entites;
        if (start != null && end != null) {
            entites = entiteOdcRepository.findByDateCreationBetween(start, end);
        } else {
            entites = entiteOdcRepository.findAll();
        }

        return entites.stream()
                .map(e -> new ReportingDTO(null, null, null, null, null, null, e.getNom()))
                .collect(Collectors.toList());
    }
}
