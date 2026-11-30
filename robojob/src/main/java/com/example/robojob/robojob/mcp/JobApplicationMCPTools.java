package com.example.robojob.robojob.mcp;

import com.example.robojob.robojob.model.ApplicationStatus;
import com.example.robojob.robojob.model.JobApplication;
import com.example.robojob.robojob.service.JobApplicationService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobApplicationMCPTools {

    private final JobApplicationService service;

    public JobApplicationMCPTools(JobApplicationService jobApplicationService) {
        this.service = jobApplicationService;
    }

    @McpTool(
            name = "get_all_applications",
            description = "Return all the job applications"
    )
    public List<JobApplication> getJobApplications() {
        return service.getAllJobApplications();
    }

    @McpTool(
            name = "get_rejected_applications",
            description = "Returns all job applications that have been rejected"
    )
    public List<JobApplication> getRejectedApplications() {
        return service.getApplicationsByStatus(ApplicationStatus.REJECTED);
    }

    @McpTool(
            name = "get_pending_applications",
            description = "Returns all job applications that are still pending"
    )
    public List<JobApplication> getPendingApplications() {
        return service.getApplicationsByStatus(ApplicationStatus.ONGOING);
    }

    @McpTool(
            name = "get_applications_by_company",
            description = "Returns job applications for a specific company"
    )
    public List<JobApplication> getApplicationsByCompany(String company) {
        return service.getApplicationsByCompany(company);
    }

    @McpTool(
            name = "create_application",
            description = "Creates a new job application and returns the saved record with its generated id"
    )
    public JobApplication createApplication(
            @McpToolParam(description = "The job application to create. Do not set the id.", required = true)
            JobApplication application) {
        application.setId(null); // make sure this is an insert, never an overwrite
        return service.addJobApplication(application);
    }

    @McpTool(
            name = "update_application",
            description = "Updates an existing job application by id. Replaces all fields, so send the complete application."
    )
    public JobApplication updateApplication(
            @McpToolParam(description = "Id of the application to update", required = true) Long id,
            @McpToolParam(description = "The full updated application", required = true) JobApplication application) {
        return service.updateJobApplication(id, application);
    }

    @McpTool(
            name = "delete_application",
            description = "Permanently deletes a job application by id. This cannot be undone."
    )
    public String deleteApplication(
            @McpToolParam(description = "Id of the application to delete", required = true) Long id) {
        service.deleteJobApplication(id);
        return "Deleted job application with id " + id;
    }
}
