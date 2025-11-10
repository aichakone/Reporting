package com.odk.Controller;

import com.odk.Service.Interface.Service.ReportingService;
import com.odk.dto.ReportingDTO;
import com.odk.Entity.Activite;
import com.odk.Entity.Entite;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reporting")
@CrossOrigin(origins = "*")
public class ReportingController {

    @Autowired
    private ReportingService reportingService;

    /** Liste des activités pour le filtre */
    @GetMapping("/activites")
    public ResponseEntity<List<Activite>> getAllActivites() {
        return ResponseEntity.ok(reportingService.getAllActivites());
    }

    /** Liste des entités pour le filtre */
    @GetMapping("/entites")
    public ResponseEntity<List<Entite>> getAllEntites() {
        return ResponseEntity.ok(reportingService.getAllEntites());
    }

    /** Reporting par activité */
    @GetMapping("/activite")
    public ResponseEntity<List<ReportingDTO>> getReportingByActivite(@RequestParam Long activiteId) {
        return ResponseEntity.ok(reportingService.getReportingByActivite(activiteId));
    }

    /** Reporting par entité avec filtre optionnel de date */
    @GetMapping("/entite")
    public ResponseEntity<List<ReportingDTO>> getReportingByEntite(
            @RequestParam(required = false) Long entiteId,
            @RequestParam(required = false) String dateDebut,
            @RequestParam(required = false) String dateFin
    ) {
        LocalDate start = (dateDebut != null && !dateDebut.isEmpty()) ? LocalDate.parse(dateDebut) : null;
        LocalDate end = (dateFin != null && !dateFin.isEmpty()) ? LocalDate.parse(dateFin) : null;

        if (entiteId != null) {
            return ResponseEntity.ok(reportingService.getReportingByEntiteId(entiteId));
        } else {
            return ResponseEntity.ok(reportingService.getReportingByEntiteDate(start, end));
        }
    }
}
