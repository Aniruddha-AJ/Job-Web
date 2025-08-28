package com.telusko.Spring_Boot_Rest.service;

import com.telusko.Spring_Boot_Rest.Repository.JobRepo;
import com.telusko.Spring_Boot_Rest.model.JobPost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.batch.BatchProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {



    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobpost){
        repo.save(jobpost);
    }
    public List<JobPost> getAllJobs(){
        return repo.findAll();
    }


    public JobPost getJob(int postId) {
        return repo.findById(postId).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int postId) {
        repo.deleteById(postId);
    }

    public void load() {
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(
                new JobPost(null, "Java Developer",
                        "Must have good experience in core Java and advanced Java",
                        2, List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),

                new JobPost(null, "Frontend Developer",
                        "Experience in building responsive web applications using React",
                        3, List.of("HTML", "CSS", "JavaScript", "React")),

                new JobPost(null, "Data Scientist",
                        "Strong background in machine learning and data analysis",
                        4, List.of("Python", "Machine Learning", "Data Analysis")),

                new JobPost(null, "Network Engineer",
                        "Design and implement computer networks for efficient data communication",
                        5, List.of("Networking", "Cisco", "Routing", "Switching")),

                new JobPost(null, "Mobile App Developer",
                        "Experience in mobile app development for iOS and Android",
                        3, List.of("iOS Development", "Android Development", "Mobile App"))
        ));

        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(keyword, keyword);
    }
}
