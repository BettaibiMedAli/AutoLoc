package tn.epsrit.autoloc.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.epsrit.autoloc.domain.enums.Agence;

public interface IAgenceRepository extends JpaRepository<Agence,Long> {

    Optional<Agence> findByVille(String ville);

    Optional<Agence> findByNomContaining(String nom);
}
