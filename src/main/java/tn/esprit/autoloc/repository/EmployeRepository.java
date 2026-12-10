package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeRepository extends JpaRepository<Employe, Long> {

    // Pour manuel et MapStruct : charge l'agence avec l'employé
    @Query("SELECT e FROM Employe e LEFT JOIN FETCH e.agence")
    List<Employe> findAllWithAgence();

    @Query("SELECT e FROM Employe e LEFT JOIN FETCH e.agence WHERE e.idEmploye = :id")
    Optional<Employe> findByIdWithAgence(@Param("id") Long id);

    // Pour JPQL : projection directe dans le DTO
    @Query("""
            SELECT new tn.esprit.autoloc.dto.EmployeDTO(
                e.idEmploye, e.nom, e.prenom, e.role, a.idAgence, a.nom)
            FROM Employe e
            LEFT JOIN e.agence a
            """)
    List<EmployeDTO> findAllDto();
}