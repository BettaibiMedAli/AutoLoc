package tn.epsrit.autoloc.scheduler;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tn.epsrit.autoloc.config.AgenceGlobalConfig;
import tn.epsrit.autoloc.domain.enums.Contrat;
import tn.epsrit.autoloc.repository.IContratRepository;

@Component
@RequiredArgsConstructor
@Slf4j
public class ContratEcheanceScheduler {

    private final IContratRepository contratRepository;

    // chaque jour à 07h00  (test : "0 * * * * *" = toutes les minutes)
    @Scheduled(cron = "0 0 7 * * *")
    public void alerterContratsAEcheance() {

        int seuilHeures = AgenceGlobalConfig.getInstance().getSeuilAlerteEcheanceHeures();

        LocalDate aujourdhui = LocalDate.now();
        LocalDate dateLimite = aujourdhui.plusDays(Math.max(seuilHeures / 24, 1));

        List<Contrat> contrats =
                contratRepository.trouverContratsAEcheanceProche(aujourdhui, dateLimite);

        contrats.forEach(c -> log.warn(
                "[ALERTE ECHEANCE] Contrat #{} - reservation #{} - seuil {}h",
                c.getIdContrat(), c.getReservation().getIdReservation(), seuilHeures
        ));

        log.info("[SCHEDULER] {} contrat(s) detecte(s)", contrats.size());
    }
}
