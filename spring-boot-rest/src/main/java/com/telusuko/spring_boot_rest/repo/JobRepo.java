package com.telusuko.spring_boot_rest.repo;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telusuko.spring_boot_rest.model.JobPost;
@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer>{
	
	
	
	
	 /*List<JobPost> jobs=new ArrayList<>();
    public List<JobPost> getAllJobs()
    {
    	return jobs;
    }
    
    public void addJob(JobPost job)
    {
    	jobs.add(job);
    	System.out.println(jobs);
    }

	public JobPost getJob(int postId) {
		// TODO Auto-generated method stub
		for(JobPost job:jobs)
		{
			if(job.getPostId()==postId)
			{
				return job;
			}
		}
		
		return null;
	}

	public void updateJob(JobPost jobPost) {
		// TODO Auto-generated method stub
		for(JobPost jobPost1:jobs)
		{
			if(jobPost1.getPostId()==jobPost.getPostId())
			{
				jobPost1.setPostProfile(jobPost.getPostProfile());;
				jobPost1.setReqExperience(jobPost.getReqExperience());
			}
		}
	}

	public void deleteJob(int post_Id) {
		// TODO Auto-generated method stub
		for(JobPost job:jobs)
		{
			if(job.getPostId()==post_Id)
			{
				jobs.remove(job);
			}
		}
	}*/
    
}
