package com.example.registration_demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Registration") // This is your "Table" name

public class RegistrationModel {
 
    
    @Id
    private String id; // MongoDB will auto-generate this ID
    private String first_name;
    private String last_name;
    private String gender;
    private String state;
    private String mobile;
    @Indexed
    private String email_id;

    // Constructors
    public RegistrationModel() {}

    public RegistrationModel(String first_name, String last_name, String gender, String state,String mobile,String email_id) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.gender=gender;
        this.state=state;
        this.mobile=mobile;
        this.email_id=email_id;
    }

    // Getters and Setters (Important for Spring to read the data)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFirst_name() { return first_name; }
    public void setFirst_name(String first_name) { this.first_name = first_name; }
    public String getLast_name() { return last_name; }
    public void setLast_name(String last_name) { this.last_name = last_name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getEmail_id() { return email_id; }
    public void setEmail_id(String email_id) { this.email_id = email_id; }
}

