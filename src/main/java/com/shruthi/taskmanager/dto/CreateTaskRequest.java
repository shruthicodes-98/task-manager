package com.shruthi.taskmanager.dto;

public class CreateTaskRequest {

        private String title;
        private String description;
        private Boolean completed;
        private String category;

        public CreateTaskRequest() {
        }

        public CreateTaskRequest(String title, String description, Boolean completed, String category) {
            this.title = title;
            this.description = description;
            this.completed = completed;
            this.category = category;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Boolean getCompleted() {
            return completed;
        }

        public void setCompleted(Boolean completed) {
            this.completed = completed;
        }

        public String getCategory() {
        return category;}

        public void setCategory(String category) {
        this.category = category;}
    }
