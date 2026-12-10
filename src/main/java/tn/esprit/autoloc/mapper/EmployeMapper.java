package tn.esprit.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

@Component
public class EmployeMapper {

    public EmployeDTO toDto(Employe employe) {
        if (employe == null) return null;
        EmployeDTO dto = new EmployeDTO();
        dto.setIdEmploye(employe.getIdEmploye());
        dto.setNom(employe.getNom());
        dto.setPrenom(employe.getPrenom());
        dto.setRole(employe.getRole());
        if (employe.getAgence() != null) {
            dto.setAgenceId(employe.getAgence().getIdAgence());
            dto.setAgenceNom(employe.getAgence().getNom());
        }
        return dto;
    }

    // L'agence n'est pas reconstruite ici : le service la retrouve via agenceId
    public Employe toEntity(EmployeDTO dto) {
        if (dto == null) return null;
        Employe employe = new Employe();
        employe.setIdEmploye(dto.getIdEmploye());
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        return employe;
    }
}