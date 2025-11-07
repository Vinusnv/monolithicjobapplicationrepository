package com.jobapplicatonproject.jobapp.companies;


import java.util.List;

public interface CompanyService {

    public List<Company> getAllCompanies();

    public String updateCompany(Long id,Company company);

    public void createCompany(Company company);

    public String deleteCompany(Long id);

    public Company getCompanyById(Long id);
}
