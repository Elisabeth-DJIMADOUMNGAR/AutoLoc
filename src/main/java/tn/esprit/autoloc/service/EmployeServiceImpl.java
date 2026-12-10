package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.serviceInterface.IEmployeService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findAll() {
        return employeRepository.findAllWithAgence();
    }

    @Override
    @Transactional(readOnly = true)
    public Employe findById(Long id) {
        return employeRepository.findByIdWithAgence(id)
                .orElseThrow(() -> new IllegalArgumentException("Employé introuvable : " + id));
    }

    @Override
    @Transactional
    public Employe ajouter(Employe employe, Long agenceId) {
        if (agenceId != null) {
            Agence agence = agenceRepository.findById(agenceId)
                    .orElseThrow(() -> new IllegalArgumentException("Agence introuvable : " + agenceId));
            employe.setAgence(agence);
        }
        return employeRepository.save(employe);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> findAllDto() {
        return employeRepository.findAllDto();
    }
}