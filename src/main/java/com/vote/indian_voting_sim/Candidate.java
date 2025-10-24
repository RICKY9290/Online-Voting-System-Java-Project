// src/main/java/com/vote/indian_voting_sim/Candidate.java
package com.vote.indian_voting_sim;

public class Candidate {
    private String name;
    private String party;
    private String symbol;
    private String symbolUrl;
    private String photoUrl;
    private String constituency;
    private String bio;
    private int votes;

    public Candidate(String name, String party, String symbol, String symbolUrl, String photoUrl, String constituency,
            String bio) {
        this.name = name;
        this.party = party;
        this.symbol = symbol;
        this.symbolUrl = symbolUrl;
        this.photoUrl = photoUrl;
        this.constituency = constituency;
        this.bio = bio;
        this.votes = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getSymbolUrl() {
        return symbolUrl;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public String getConstituency() {
        return constituency;
    }

    public String getBio() {
        return bio;
    }

    public int getVotes() {
        return votes;
    }

    public void addVote() {
        this.votes++;
    }
}