package com.workflow;

public class WorkflowStep {
    private int id;
    private int workflowId;
    private String stepName;
    private String action;

    public WorkflowStep() {}

    public WorkflowStep(int workflowId, String stepName, String action) {
        this.workflowId = workflowId;
        this.stepName = stepName;
        this.action = action;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(int workflowId) {
        this.workflowId = workflowId;
    }

    public String getStepName() {
        return stepName;
    }

    public void setStepName(String stepName) {
        this.stepName = stepName;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
