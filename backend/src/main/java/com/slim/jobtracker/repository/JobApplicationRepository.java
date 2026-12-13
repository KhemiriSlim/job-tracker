package com.slim.jobtracker.repository;
import java.util.List;
import com.slim.jobtracker.model.ApplicationStatus;
import com.slim.jobtracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByStatus(ApplicationStatus status);
}
