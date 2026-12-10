
package tn.epsrit.autoloc.service.impl;

import org.springframework.data.domain.Pageable;
import tn.epsrit.autoloc.web.dto.TopClientDTO;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.epsrit.autoloc.domain.enums.Client;
import tn.epsrit.autoloc.domain.enums.Contrat;
import tn.epsrit.autoloc.domain.enums.Reservation;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.Vehicule;
import tn.epsrit.autoloc.exception.ResourceNotFoundException;
import tn.epsrit.autoloc.repository.IClientRepository;
import tn.epsrit.autoloc.repository.IContratRepository;
import tn.epsrit.autoloc.repository.IReservationRepository;
import tn.epsrit.autoloc.repository.IVehiculeRepository;
import tn.epsrit.autoloc.service.IReservationService;

@Service
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IContratRepository contratRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    public ReservationServiceImpl(IReservationRepository reservationRepository,
                                  IContratRepository contratRepository,
                                  IClientRepository clientRepository,
                                  IVehiculeRepository vehiculeRepository) {
        this.reservationRepository = reservationRepository;
        this.contratRepository = contratRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    private Client resolveClient(Client client) {
        if (client == null || client.getIdClient() == null) {
            return null;
        }
        return clientRepository.findById(client.getIdClient())
                .orElseThrow(() -> new ResourceNotFoundException("Client", client.getIdClient()));
    }

    private Vehicule resolveVehicule(Vehicule vehicule) {
        if (vehicule == null || vehicule.getIdVehicule() == null) {
            return null;
        }
        return vehiculeRepository.findById(vehicule.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehicule.getIdVehicule()));
    }

    private void attachManagedContrat(Reservation reservation) {
        if (reservation.getContrat() == null) {
            return;
        }

        if (reservation.getContrat().getIdContrat() == null) {
            Contrat savedContrat = contratRepository.save(reservation.getContrat());
            reservation.setContrat(savedContrat);
            return;
        }

        Contrat managedContrat = contratRepository.findById(reservation.getContrat().getIdContrat())
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", reservation.getContrat().getIdContrat()));
        reservation.setContrat(managedContrat);
    }

    @Override
    public Reservation create(Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("Une nouvelle reservation ne doit pas avoir d'identifiant");
        }
        reservation.setClient(resolveClient(reservation.getClient()));
        reservation.setVehicule(resolveVehicule(reservation.getVehicule()));
        attachManagedContrat(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Reservation reservation) {
        Reservation existing = findById(reservation.getIdReservation());
        existing.setDateDebut(reservation.getDateDebut());
        existing.setDateFin(reservation.getDateFin());
        existing.setStatut(reservation.getStatut());
        existing.setClient(resolveClient(reservation.getClient()));
        existing.setVehicule(resolveVehicule(reservation.getVehicule()));
        attachManagedContrat(reservation);
        existing.setContrat(reservation.getContrat());
        return reservationRepository.save(existing);
    }

    @Override
    public Reservation delete(Long id) {
        Reservation existing = findById(id);
        reservationRepository.delete(existing);
        return existing;
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public java.util.List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    // ---------- requêtes JPQL / dérivées ----------

    @Override
    public List<Reservation> findByClient(Long clientId) {
        return reservationRepository.findByClient_IdClient(clientId);
    }

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }

    @Override
    public List<Reservation> findByVehicule(Long vehiculeId) {
        return reservationRepository.findByVehicule_IdVehicule(vehiculeId);
    }

    @Override
    public List<Reservation> findByStatut(StatutReservation statut) {
        return reservationRepository.findByStatut(statut);
    }

    @Override
    public List<Reservation> findByDateDebutAfter(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> findByDateFinBefore(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    @Override
    @Transactional
    public Reservation changerStatut(Long reservationId, StatutReservation nouveauStatut) {
        Reservation reservation = findById(reservationId);
        StatutReservation statutActuel = reservation.getStatut();
        if (!statutActuel.autoriseTransitionVers(nouveauStatut)) {
            throw new IllegalStateException(
                    "Transition de statut interdite : " + statutActuel + " vers " + nouveauStatut);
        }
        reservation.setStatut(nouveauStatut);
        return reservationRepository.save(reservation);
    }

    @Override
    public boolean existsChevauchement(Long vehiculeId, LocalDate debut, LocalDate fin,
                                       Collection<StatutReservation> statuts) {
        return reservationRepository.existsChevauchement(vehiculeId, debut, fin, statuts);
    }

    // ---------- Atelier 8 ----------

    @Override
    public List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin) {
        return reservationRepository.findByDateDebutBetween(debut, fin);
    }

    @Override
    public List<Reservation> findByDateFinAfter(LocalDate date) {
        return reservationRepository.findByDateFinAfter(date);
    }

    @Override
    public List<Reservation> findByStatutAndAgence(StatutReservation statut, Long agenceId) {
        return reservationRepository.findByStatutAndVehicule_Agence_IdAgence(statut, agenceId);
    }

    @Override
    public boolean existsByVehiculeAndStatut(Long vehiculeId, StatutReservation statut) {
        return reservationRepository.existsByVehicule_IdVehiculeAndStatut(vehiculeId, statut);
    }

    @Override
    public List<TopClientDTO> topClients(Pageable pageable) {
        return reservationRepository.topClients(pageable);
    }
}
