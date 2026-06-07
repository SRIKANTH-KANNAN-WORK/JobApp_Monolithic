package com.JobApp.firstJobApp.job.impl;

import java.util.*;

import org.springframework.stereotype.Service;

import com.JobApp.firstJobApp.job.Job;
import com.JobApp.firstJobApp.job.JobRepository;
import com.JobApp.firstJobApp.job.jobService;

@Service
public class jobServiceImple implements jobService{
	// private List<Job> jobs= new ArrayList<>();
	
	JobRepository jrp;
	
	public jobServiceImple(JobRepository jrp) {
		
		this.jrp = jrp;
	}	
	@Override
	public List<Job> findAll() {
		// TODO Auto-generated method stub
		return jrp.findAll();
	}

	@Override
	public void createJob(Job job) {
		// TODO Auto-generated method stub
		jrp.save(job);
		
	}

	@Override
	public Job getJobById(Long id) {
		// TODO Auto-generated method stub
//		for(Job job : jobs) {
//			if(job.getId().equals(id)) {
//				return job;
//			}
//		}
//		return null;
		
		return jrp.findById(id).orElse(null);
	}

	@Override
	public boolean deleteJobById(Long id) {
		// TODO Auto-generated method stub
//		Iterator<Job> i =jobs.iterator();
//		while(i.hasNext()) {
//			Job job=i.next();
//			if(job.getId().equals(id)) {
//				i.remove();
//				return true;
//			}
//		}
//		return false;
		try {
			jrp.deleteById(id);
			return true;
		}catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean updateJob(Long id, Job job) {
		// TODO Auto-generated method stub
		Optional<Job> jOp= jrp.findById(id);
		if(jOp.isPresent()) {
			Job j= jOp.get();
			j.setDescription(job.getDescription());
			j.setLocation(job.getLocation());
			j.setTitle(job.getTitle());
			j.setMaxSalary(job.getMaxSalary());
			j.setMinSalary(job.getMinSalary());
			jrp.save(j);
			return true;
		}
		return false;
	}
		
}
