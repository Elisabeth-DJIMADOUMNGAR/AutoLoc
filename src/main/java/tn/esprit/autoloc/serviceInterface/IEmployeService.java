package tn.esprit.autoloc.serviceInterface;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

import java.util.List;

public interface IEmployeService {
    List<Employe> findAll();
    Employe findById(Long id);
    Employe ajouter(Employe employe, Long agenceId);
    List<EmployeDTO> findAllDto();
}