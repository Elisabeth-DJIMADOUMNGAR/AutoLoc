package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.mapper.EmployeMapperAuto;
import tn.esprit.autoloc.serviceInterface.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
@Tag(name = "Employés", description = "Gestion des employés des agences")
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;          // manuel
    private final EmployeMapperAuto employeMapperAuto;  // MapStruct

    // 1) Conversion manuelle
    @Operation(summary = "Liste des employés (conversion manuelle)",
            description = "Convertit les entités en DTO avec EmployeMapper")
    @GetMapping("/manuel")
    public List<EmployeDTO> getAllManuel() {
        return employeService.findAll().stream().map(employeMapper::toDto).toList();
    }

    @Operation(summary = "Détail d'un employé (conversion manuelle)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé")
    })
    @GetMapping("/manuel/{id}")
    public EmployeDTO getByIdManuel(
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long id) {
        return employeMapper.toDto(employeService.findById(id));
    }

    @Operation(summary = "Ajouter un employé",
            description = "agenceId doit référencer une agence existante")
    @PostMapping
    public EmployeDTO ajouter(@RequestBody EmployeDTO dto) {
        return employeMapper.toDto(
                employeService.ajouter(employeMapper.toEntity(dto), dto.getAgenceId()));
    }

    // 2) Conversion automatique (MapStruct)
    @Operation(summary = "Liste des employés (MapStruct)",
            description = "Convertit les entités en DTO avec EmployeMapperAuto")
    @GetMapping("/auto")
    public List<EmployeDTO> getAllAuto() {
        return employeService.findAll().stream().map(employeMapperAuto::toDto).toList();
    }

    // 3) JPQL : DTO construit directement par la requête
    @Operation(summary = "Liste des employés (JPQL)",
            description = "Le DTO est construit directement par la requête, sans mapper")
    @GetMapping("/jpql")
    public List<EmployeDTO> getAllJpql() {
        return employeService.findAllDto();
    }
}