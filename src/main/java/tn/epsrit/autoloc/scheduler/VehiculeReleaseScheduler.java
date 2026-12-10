package tn.epsrit.autoloc.scheduler;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.epsrit.autoloc.domain.enums.Reservation;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.StatutVehicule;
import tn.epsrit.autoloc.domain.enums.Vehicule;
import tn.epsrit.autoloc.repository.IReservationRepository;
import tn.epsrit.autoloc.repository.IVehiculeRepository;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehiculeReleaseScheduler {

    private final IVehiculeRepository vehiculeRepository;
    private final IReservationRepository reservationRepository;

    // chaque jour à 01h00  (test : "0 * * * * *" = toutes les minutes)
    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void libererVehicules() {

        LocalDate aujourdhui = LocalDate.now();

        List<Vehicule> vehicules =
                vehiculeRepository.trouverVehiculesAReleaser(aujourdhui);

        int liberes = 0;

        for (Vehicule vehicule : vehicules) {

            List<Reservation> reservations =
                    reservationRepository.findByVehicule_IdVehiculeAndStatutNot(
                            vehicule.getIdVehicule(), StatutReservation.ANNULEE
                    );

            boolean autreReservationEnCours = false;

            for (Reservation r : reservations) {
                if (r.getStatut() != StatutReservation.CONFIRMEE) {
                    continue;
                }
                if (r.getDateFin().isBefore(aujourdhui)) {
                    r.setStatut(StatutReservation.TERMINEE);
                    reservationRepository.save(r);
                } else if (!r.getDateDebut().isAfter(aujourdhui)) {
                    // CONFIRMEE et en cours aujourd'hui : le vehicule est toujours utilise
                    autreReservationEnCours = true;
                }
            }

            if (autreReservationEnCours) {
                log.info("[SCHEDULER] Vehicule {} conserve : autre reservation en cours",
                        vehicule.getImmatriculation());
                continue;
            }
            if (vehicule.getStatut() == StatutVehicule.MAINTENANCE) {
                log.info("[SCHEDULER] Vehicule {} non libere : en maintenance",
                        vehicule.getImmatriculation());
                continue;
            }

            vehicule.setStatut(StatutVehicule.DISPONIBLE);
            vehiculeRepository.save(vehicule);
            liberes++;

            log.info("[SCHEDULER] Vehicule {} libere", vehicule.getImmatriculation());
        }

        log.info("[SCHEDULER] {} vehicule(s) traite(s), {} libere(s)", vehicules.size(), liberes);
    }
}
