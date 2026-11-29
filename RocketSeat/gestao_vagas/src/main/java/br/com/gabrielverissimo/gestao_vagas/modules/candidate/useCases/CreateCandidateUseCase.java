package br.com.gabrielverissimo.gestao_vagas.modules.candidate.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gabrielverissimo.gestao_vagas.exceptions.UserFoundException;
import br.com.gabrielverissimo.gestao_vagas.modules.candidate.CandidateEntity;
import br.com.gabrielverissimo.gestao_vagas.modules.candidate.CandidateRepository;

@Service 
public class CreateCandidateUseCase {

    @Autowired 
    private CandidateRepository candidateRepository;

    public CandidateEntity execute(CandidateEntity candidateEntity) {
        this.candidateRepository
        .FindByUsernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail())
        .ifPresent((user) -> {
            throw new UserFoundException();
        });

        return this.candidateRepository.save(candidateEntity);
    }
    
}
