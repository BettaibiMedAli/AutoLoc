package tn.epsrit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.epsrit.autoloc.scheduler.ContratEcheanceScheduler;
import tn.epsrit.autoloc.scheduler.VehiculeReleaseScheduler;

/** Contrôleur TEMPORAIRE pour déclencher les schedulers à la main (désactivé avec le profil "prod"). */
@Profile("!prod")
@RestController
@RequestMapping("/api/test/scheduler")
@RequiredArgsConstructor
public class SchedulerTestController {

    private final ContratEcheanceScheduler contratScheduler;
    private final VehiculeReleaseScheduler vehiculeScheduler;

    @PostMapping("/contrats-echeance")
    public ResponseEntity<String> testerEcheances() {
        contratScheduler.alerterContratsAEcheance();
        return ResponseEntity.ok("Traitement execute. Verifier les logs.");
    }

    @PostMapping("/liberation-vehicules")
    public ResponseEntity<String> testerLiberation() {
        vehiculeScheduler.libererVehicules();
        return ResponseEntity.ok("Traitement execute. Verifier les logs.");
    }
}
