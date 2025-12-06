package com.telusuko.spring_boot_rest;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusuko.spring_boot_rest.model.JobPost;
import com.telusuko.spring_boot_rest.service.JobService;

@RestController
public class JobRestController {
	@Autowired
	private JobService service;
	
	@GetMapping("jobPosts")
    public List<JobPost> getAllJobs() {
    	return service.getAllJobs();
    }
	@GetMapping("jobPost/{post_Id}")
	public JobPost getJob(@PathVariable("post_Id") int post_Id) {
    	return service.getJob(post_Id);
    }
	
	@PostMapping("jobPost")
	public void addJob(@RequestBody JobPost jobPost)
	{
		service.addJob(jobPost);
	}
	@PutMapping("jobPost")
	public JobPost updateJob(@RequestBody JobPost jobPost)
	{
		service.updateJob(jobPost);
		return service.getJob(jobPost.getPostId());
	} 
	
	@DeleteMapping("jobPost/{post_Id}")
	public void deletJob(@PathVariable("post_Id") int post_Id)
	{
	    service.deleteJob(post_Id);
	}
}
