package spring.jpa.pkg.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import spring.jpa.pkg.entity.Candidate;
import spring.jpa.pkg.entity.Job;
import spring.jpa.pkg.service.CandidateService;
import spring.jpa.pkg.service.JobService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/job")
public class JobController {
    private final JobService jobService;

    @PostMapping("/create")
    public Job create(@RequestBody Job job) {
        return jobService.create(job);
    }

    @GetMapping("/find-all")
    public List<Job> findAll(){
        return jobService.getAll();
    }

}
