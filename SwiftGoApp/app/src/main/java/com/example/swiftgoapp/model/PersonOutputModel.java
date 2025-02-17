package com.example.swiftgoapp.model;

public class PersonOutputModel {

    private String message;
    private boolean status;
    private PersonModel person;

    public PersonOutputModel(String message, boolean status, PersonModel person) {
        this.message = message;
        this.status = status;
        this.person = person;
    }

    public String getMessage() {
        return message;
    }

    public boolean isStatus() {
        return status;
    }

    public PersonModel getPerson() {
        return person;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setPerson(PersonModel person) {
        this.person = person;
    }
}
