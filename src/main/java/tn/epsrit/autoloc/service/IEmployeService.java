
package tn.epsrit.autoloc.service;

import tn.epsrit.autoloc.domain.enums.RoleEmploye;

import java.util.List;
import tn.epsrit.autoloc.domain.enums.Employe;

public interface IEmployeService {
    Employe findById(Long id);
    List<Employe> findAll();
    Employe create(Employe employe);
    Employe update(Employe employe);
    void delete(Long id);

    List<Employe> findByAgenceNom(String nomAgence);
    List<Employe> findByAgenceAndRole(Long agenceId, RoleEmploye role);
    List<Employe> findByNomContaining(String nom);
}
