package br.com.gabrielverissimo.gestao_vagas.modules.candidate;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<CandidateEntity, UUID>{
    Optional <CandidateEntity> FindByUsernameOrEmail(String username, String email);
}
