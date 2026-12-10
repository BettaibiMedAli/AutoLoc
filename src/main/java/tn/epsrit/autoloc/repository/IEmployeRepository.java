package tn.epsrit.autoloc.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.epsrit.autoloc.domain.enums.Employe;
import tn.epsrit.autoloc.domain.enums.RoleEmploye;

public interface IEmployeRepository extends JpaRepository<Employe,Long> {

    List<Employe> findByAgenceNom(String nomAgence);

    List<Employe> findByAgence_IdAgenceAndRoleEmploye(Long agenceId, RoleEmploye role);

    List<Employe> findByNomContaining(String nom);
}
