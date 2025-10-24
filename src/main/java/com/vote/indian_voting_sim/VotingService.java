package com.vote.indian_voting_sim;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class VotingService {

    private final List<Candidate> candidates;
    private final Set<String> votedIds = new HashSet<>();
    private final Map<String, String> registeredVoters = new HashMap<>(); // voterId → name
    private final Map<String, String> registeredPasswords = new HashMap<>(); // name → password

    public VotingService() {
        this.candidates = new ArrayList<>();
        candidates.add(new Candidate(
                "Narendra Modi",
                "Bharatiya Janata Party (BJP)",
                "Lotus",
                "/images/symbols/bjp.png",
                "/images/photos/modi.jpg",
                "Varanasi, Uttar Pradesh",
                "Prime Minister of India..."));
        candidates.add(new Candidate(
                "Rahul Gandhi",
                "Indian National Congress (INC)",
                "Hand",
                "/images/symbols/inc.png",
                "/images/photos/rahul.jpg",
                "Rae Bareli, Uttar Pradesh",
                "Member of Parliament..."));
        candidates.add(new Candidate(
                "Mamata Banerjee",
                "All India Trinamool Congress (AITC)",
                "Flower & Grass",
                "/images/symbols/tmc.png",
                "/images/photos/mamata.jpg",
                "Bhabanipur, West Bengal",
                "Chief Minister of West Bengal."));
        candidates.add(new Candidate(
                "Arvind Kejriwal",
                "Aam Aadmi Party (AAP)",
                "Broom",
                "/images/symbols/aap.png",
                "/images/photos/kejriwal.jpg",
                "New Delhi, Delhi",
                "Chief Minister of Delhi, anti-corruption activist."));
        candidates.add(new Candidate(
                "Akhilesh Yadav",
                "Samajwadi Party (SP)",
                "Cycle",
                "/images/symbols/sp.png",
                "/images/photos/akhilesh.jpg",
                "Kannauj, Uttar Pradesh",
                "Former Chief Minister of Uttar Pradesh."));
        // Add more candidates as needed
    }

    public List<Candidate> getCandidates() {
        return new ArrayList<>(candidates);
    }

    public boolean castVote(String candidateName, String voterId) {
        if (votedIds.contains(voterId))
            return false;
        for (Candidate c : candidates) {
            if (c.getName().equals(candidateName)) {
                c.addVote();
                votedIds.add(voterId);
                return true;
            }
        }
        return false;
    }

    public void addCandidate(Candidate candidate) {
        candidates.add(candidate);
    }

    public void deleteCandidate(String name) {
        candidates.removeIf(c -> c.getName().equals(name));
    }

    // Name uniqueness
    public boolean isNameRegistered(String name) {
        return registeredPasswords.containsKey(name.toLowerCase().trim());
    }

    // Store full voter record
    public void registerVoter(String name, String voterId, String password) {
        String cleanName = name.toLowerCase().trim();
        registeredVoters.put(voterId, cleanName);
        registeredPasswords.put(cleanName, password);
    }

    // Validate exact name + voterId pair
    public boolean isVoterValid(String voterId, String name) {
        String registeredName = registeredVoters.get(voterId);
        return registeredName != null &&
                registeredName.equals(name.toLowerCase().trim());
    }

    // Validate password
    public boolean validatePassword(String name, String password) {
        String storedPassword = registeredPasswords.get(name.toLowerCase().trim());
        return storedPassword != null && storedPassword.equals(password);
    }
}