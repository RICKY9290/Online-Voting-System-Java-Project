package com.vote.indian_voting_sim;

public class Voter {
    private String name;
    private String voterId;
    private String password;

    public Voter(String name, String voterId, String password) {
        this.name = name;
        this.voterId = voterId;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getVoterId() {
        return voterId;
    }

    public String getPassword() {
        return password;
    }
}