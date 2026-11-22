package spring.jpa.pkg.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.jpa.pkg.entity.Candidate;
import spring.jpa.pkg.entity.Job;
import spring.jpa.pkg.repository.CandidateRepository;
import spring.jpa.pkg.repository.JobRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final CandidateRepository candidateRepository;

    // 1. Create job with and without candidates
    @Transactional
    public Job create(Job job) {
        if (job.getCandidates() != null) {
            for (Candidate candidate : job.getCandidates()) {
                candidate.getJobs().add(job);
            }
        }
        return jobRepository.save(job);
    }

    // 2. Create job with new candidates

    // 3. Get all jobs
    public List<Job> getAll() {
        return jobRepository.findAll();
    }
    // 4. Get job by ID

    // 5. Get all candidates of a job

    // 6. Delete job
}
