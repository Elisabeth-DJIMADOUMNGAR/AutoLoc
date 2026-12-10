package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

@Mapper(componentModel = "spring")
public interface EmployeMapperAuto {

    @Mapping(source = "agence.idAgence", target = "agenceId")
    @Mapping(source = "agence.nom", target = "agenceNom")
    EmployeDTO toDto(Employe employe);

    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO dto);
}