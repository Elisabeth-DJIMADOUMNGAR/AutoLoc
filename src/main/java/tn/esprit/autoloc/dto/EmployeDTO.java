package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.RoleEmploye;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Données d'un employé")
public class EmployeDTO {

    @Schema(description = "Identifiant généré", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long idEmploye;

    @Schema(description = "Nom de famille", example = "Ben Ali")
    private String nom;

    @Schema(description = "Prénom", example = "Sana")
    private String prenom;

    @Schema(description = "Rôle de l'employé", example = "AGENT")
    private RoleEmploye role;

    @Schema(description = "Id de l'agence de rattachement", example = "1")
    private Long agenceId;

    @Schema(description = "Nom de l'agence (lecture seule)", example = "Agence Tunis Centre",
            accessMode = Schema.AccessMode.READ_ONLY)
    private String agenceNom;
}