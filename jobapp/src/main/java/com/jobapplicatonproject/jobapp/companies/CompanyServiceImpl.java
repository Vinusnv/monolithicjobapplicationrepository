package com.jobapplicatonproject.jobapp.companies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CompanyServiceImpl implements CompanyService{

    @Autowired
    private CompanyRepo companyRepo;

    @Override
    public List<Company> getAllCompanies() {
        return companyRepo.findAll();
    }

    @Override
    public String updateCompany(Long id,Company company) {

        Optional<Company> companyOptional = companyRepo.findById(id);

        if (companyOptional.isPresent()) {
            Company updatecompany = companyOptional.get();
            updatecompany.setDescription(company.getDescription());
            updatecompany.setName(company.getName());
            updatecompany.setJobs(company.getJobs());
            companyRepo.save(updatecompany);
            return "Company details updated successfully: " + updatecompany;
        }
        return "No Company Found";
    }

    @Override
    public void createCompany(Company company) {

        companyRepo.save(company);

    }

    @Override
    public String deleteCompany(Long id) {

        if (!companyRepo.existsById(id)) {
            return "Company not found";
        }

        try {
            companyRepo.deleteById(id);
            return "Company deleted successfully";
        } catch (DataIntegrityViolationException ex) {
            return "Cannot delete company because it has associated jobs";
        } catch (Exception ex) {
            return "Error deleting company";
        }
    }

    @Override
    public Company getCompanyById(Long id) {
       return companyRepo.findById(id).orElse(null);
    }


}
