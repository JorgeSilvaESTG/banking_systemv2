package com.banking.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "users")
public class User {
    @Id
    @Email
    private String email;
    @NotNull
    private String password;
    @NotNull
    private String first_name;
    @NotNull
    private String last_name;

    public User(){}

    public User(@NotNull String email, @NotNull String password, @NotNull String first_name, @NotNull String last_name) {
        this.email = email;
        this.password = password;
        this.first_name = first_name;
        this.last_name = last_name;
    }

    public @Email @NotNull String getEmail() {
        return email;
    }

    public void setEmail(@NotNull String email) {
        this.email = email;
    }

    public @NotNull String getPassword() {
        return password;
    }

    public void setPassword(@NotNull String password) {
        this.password = password;
    }

    public @NotNull String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(@NotNull String first_name) {
        this.first_name = first_name;
    }

    public @NotNull String getLast_name() {
        return last_name;
    }

    public void setLast_name(@NotNull String last_name) {
        this.last_name = last_name;
    }
}
