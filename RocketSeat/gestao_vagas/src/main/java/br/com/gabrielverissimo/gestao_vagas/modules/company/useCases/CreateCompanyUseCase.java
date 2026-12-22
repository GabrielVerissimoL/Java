package br.com.gabrielverissimo.gestao_vagas.modules.company.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gabrielverissimo.gestao_vagas.exceptions.UserFoundException;
import br.com.gabrielverissimo.gestao_vagas.modules.company.entities.CompanyEntity;
import br.com.gabrielverissimo.gestao_vagas.modules.company.repositories.CompanyRepository;


@Service
public class CreateCompanyUseCase {
    
    @Autowired
    private CompanyRepository companyRepository;

    private void execute(CompanyEntity companyEntity) {

        this.companyRepository
        .FindByUsernameOrEmail(companyEntity.getUsername(), companyEntity.getEmail())
        .ifPresent((user)) -> {
            throw new UserFoundException();
        }

        this.companyRepository.save(companyEntity);
    }

}
