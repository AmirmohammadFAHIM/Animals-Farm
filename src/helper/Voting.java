package helper;

import enums.AnimalType;
import enums.Commands.SpecialCommands;
import enums.PoliticalSystem;
import enums.Role;
import models.Animal;
import models.App;

import java.util.*;
import java.util.regex.Matcher;

public class Voting {
    private int democray = 0;
    private int dictatorship = 0;
    private int communism = 0;
    public int votes = 0;
    public LinkedHashMap<Integer, Animal> dictatorshipcandidates = new LinkedHashMap<>();
    LinkedHashMap<Integer, Animal> candidates = App.animals;

    public Voting() {

    }

    public Result voting(String input) {
        Matcher matcher = SpecialCommands.GOVERNOR_SELECTION.getmatcher(input);
        matcher.find();
        try {
            Animal x = candidates.get(Integer.parseInt(matcher.group("animalid").trim()));
            x.setVotes(x.getVotes() + 1);
            votes++;
            return new Result("Your vote registered successfully", true);
        } catch (Exception e) {
            return new Result("Animal not found.", false);
        }
    }

    public boolean handletong(String tong, Animal voter) {
        if (tong.equalsIgnoreCase("democracy")) {
            democray++;
            votes++;
            return true;
        } else if (tong.equalsIgnoreCase("dictatorship")) {
            dictatorshipcandidates.put(voter.getID(), voter);
            //if(dictatorship == 0) voter.setFirst_to_dictator(true);
            dictatorship++;
            votes++;
            return true;
        } else if (tong.equalsIgnoreCase("communism")) {
            communism++;
            votes++;
            return true;
        } else return false;
    }


    public int getDemocray() {
        return democray;
    }

    public void setDemocray(int democray) {
        this.democray = democray;
    }

    public int getDictatorship() {
        return dictatorship;
    }

    public void setDictatorship(int dictatorship) {
        this.dictatorship = dictatorship;
    }

    public int getCommunism() {
        return communism;
    }

    public void setCommunism(int communism) {
        this.communism = communism;
    }

    public int getVotes() {
        return votes;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    public boolean isfinished(int animals_number) {
        return votes == animals_number;
    }


    public Result rebellionVoting(ArrayList<Animal> candidates, ArrayList<Animal> supporters,
                                PoliticalSystem tong) {
        clean(candidates);
        for (Animal voter : supporters) {
            vote(voter, candidates, tong);
        }

        Animal[] copy = candidates.toArray(new Animal[0]);
        Arrays.sort(copy ,Comparator.comparingInt((Animal i) -> i.getVotes()).reversed());
        Animal winner = copy[0];
        StringBuilder list = buildList(candidates);
        list.append("================================\n" +
                "   REBELLION SUCCEEDED!\n" +
                "================================\n" +
                "  New Governor: "+winner.getName()+" (ID: "+winner.getID()+")\n" +
                "  New Political System: "+tong.toString().toLowerCase()+"\n" +
                "================================");

        Result result =  new Result(list.toString() , true);
        result.setWinner(winner);
        return result;

    }

    private void clean(ArrayList<Animal> candidates) {
        for (Animal x : candidates) {
            x.setVotes(0);
            x.setPopularity(0);
        }
    }

    private void vote(Animal supporter, ArrayList<Animal> candidates, PoliticalSystem tong) {
        for (Animal x : candidates) {
            x.setPopularity(supporter.getPoliticalOpinion(tong) *
                    supporter.getOpinions().get(x.getType()));
        }

        Comparator comparator = Comparator.comparing((Animal i) -> i.getPopularity()).reversed()
                .thenComparing(i -> i.isHasbeenrebellious())
                .thenComparingInt(i -> i.getID());


        Animal[] tosort = (Animal[]) candidates.toArray(new Animal[0]);
        Arrays.sort(tosort , comparator);
        Animal tovote = tosort[0];
        tovote.setVotes(tovote.getVotes() + 1);

    }




    private StringBuilder buildList(ArrayList<Animal> candidates) {
        StringBuilder list = new StringBuilder("================================\n" +
                "    REBELLION IN PROGRESS\n" +
                "================================\nCandidates:\n");

        for (Animal x : candidates) {
            list.append("  • ID: " + x.getID() + "  | " + x.getName() +
                    "          | Governorships: "+x.getGovernorships()+"\n");
        }

        list.append("--------------------------------\n" +
                "         VOTING RESULTS\n" +
                "--------------------------------\n");
        for (Animal x : candidates) {
            list.append("  "+ x.getName() + " (ID: " + x.getID() + ") ......... " + x.getVotes() + " votes\n");
        }

        return list;
    }
}
