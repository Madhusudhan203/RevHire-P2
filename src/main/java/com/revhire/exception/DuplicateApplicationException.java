package com.revhire.exception;

/**
 * Thrown when a user attempts to apply for a job that they have already applied for.
 * This extends BusinessException to ensure it is handled correctly by the UI layer.
 */
public class DuplicateApplicationException extends BusinessException {

    public DuplicateApplicationException(int jobId) {
        super(
                "DUPLICATE_APPLICATION",
                "Duplicate application attempt for job ID: " + jobId,
                "You have already applied for this job. You can check the status in 'My Applications'."
        );
    }
}