package com.JobApp.firstJobApp.company.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.JobApp.firstJobApp.company.Company;
import com.JobApp.firstJobApp.company.CompanyRepository;
import com.JobApp.firstJobApp.company.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {

	private CompanyRepository crp;
	
	public CompanyServiceImpl(CompanyRepository crp) {
		this.crp = crp;
	}

	@Override
	public List<Company> getAllCompanies() {
		// TODO Auto-generated method stub
		return crp.findAll();
	}

	@Override
	public boolean updateCompany(Company company, Long id) {
		// TODO Auto-generated method stub
		Optional<Company> cOp= crp.findById(id);
		if(cOp.isPresent()) {
			Company c= cOp.get();
			c.setId(id);
			c.setName(company.getName());
			c.setDescription(company.getDescription());
			c.setJobs(company.getJobs());
			crp.save(c);
			return true;
		}
		return false;
	}

	@Override
	public void createCompany(Company company) {
		// TODO Auto-generated method stub
		crp.save(company);
	}

	@Override
	public boolean deleteCompany(Long id) {
		if(crp.existsById(id)) {
			crp.deleteById(id);
			return true;
		}
		return false;
	}
	
	@Override
	public Company getCompanyById(Long id) {
		return crp.findById(id).orElse(null);
	}

	

}
