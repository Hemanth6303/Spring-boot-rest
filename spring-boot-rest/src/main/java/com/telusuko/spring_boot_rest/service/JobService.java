package com.telusuko.spring_boot_rest.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusuko.spring_boot_rest.model.JobPost;
import com.telusuko.spring_boot_rest.repo.JobRepo;
@Service
public class JobService {
	@Autowired
	private JobRepo repo;
	public void addJob(JobPost jobPost) {
		repo.save(jobPost);
	}
    public List<JobPost> getAllJobs()
    {
		return repo.findAll();
    
    }
	public JobPost getJob(int post_Id) {
		// TODO Auto-generated method stub
		return repo.findById(post_Id).orElse(new JobPost());
	}
	
	public void updateJob(JobPost jobPost) {
		// TODO Auto-generated method stub
		repo.save(jobPost);
	}
	
	public void deleteJob(int post_Id) {
		// TODO Auto-generated method stub
		repo.deleteById(post_Id);
	}
	
}
