package com.jobapplicatonproject.jobapp.companies;


import com.jobapplicatonproject.jobapp.job.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;


    @GetMapping("/getAll")
    public ResponseEntity<List<Company>> getAllCompanies() {

        return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCompany(@PathVariable Long id, @RequestBody Company company) {

        companyService.updateCompany(id, company);
        return new ResponseEntity<>("Company updated successfully", HttpStatus.OK);

    }

    @PostMapping("/create")
    public ResponseEntity<String> createCompany(@RequestBody Company company) {
        companyService.createCompany(company);
        return new ResponseEntity<>("Company added successfully", HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {
        String result = companyService.deleteCompany(id);
        if (result.contains("not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        return ResponseEntity.ok(result);

    }

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<Company> getCompaniesById(@PathVariable Long id) {

        Company company=companyService.getCompanyById(id);

        if(company!=null) {
            return new ResponseEntity<>(company, HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
