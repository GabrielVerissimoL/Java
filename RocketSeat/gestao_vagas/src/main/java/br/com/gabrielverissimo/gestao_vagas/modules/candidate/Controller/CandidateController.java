package br.com.gabrielverissimo.gestao_vagas.modules.candidate.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.gabrielverissimo.gestao_vagas.exceptions.UserFoundException;
import br.com.gabrielverissimo.gestao_vagas.modules.candidate.CandidateEntity;
import br.com.gabrielverissimo.gestao_vagas.modules.candidate.CandidateRepository;
import jakarta.validation.Valid;


@RestController 
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired 
    private CandidateRepository candidateRepository;
    
    @PostMapping("/")
    public CandidateEntity create(@Valid @RequestBody CandidateEntity candidateEntity) {
        this.candidateRepository.FindByUsernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail())
        .ifPresent((user) -> {
            throw new UserFoundException();
        });
        return this.candidateRepository.save(candidateEntity);
    }

}
