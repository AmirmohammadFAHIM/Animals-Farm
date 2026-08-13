package helper;

import enums.PoliticalSystem;
import enums.Role;
import models.Animal;
import models.App;

import java.util.ArrayList;

public class Result {

    public String message;
    public boolean success;
    private PoliticalSystem system;
    private ArrayList<Animal> candidates;
    private Animal winner;

    public Animal getWinner() {
        return winner;
    }

    public void setWinner(Animal winner) {
        this.winner = winner;
    }

    public Result(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public PoliticalSystem getSystem() {
        return system;
    }

    public void setSystem(PoliticalSystem system) {
        this.system = system;
    }

    public ArrayList<Animal> getCandidates() {
        return candidates;
    }

    public void setCandidates(ArrayList<Animal> candidates) {
        this.candidates = candidates;
    }

    public ArrayList<Animal> getCandidatesByName(String name ){
        this.candidates = new ArrayList<>();
        for (Animal x : App.animals.values()){
            if(x.getName().equals(name)){
                    candidates.add(x);
            }
        }
        return candidates;
    }

}
