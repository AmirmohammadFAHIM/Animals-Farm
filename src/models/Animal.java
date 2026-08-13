package models;

import enums.AnimalType;
import enums.Commands.GameCommands;
import enums.PoliticalSystem;
import enums.Role;
import enums.Rumor;
import helper.Result;

import java.lang.management.PlatformLoggingMXBean;
import java.util.*;
import java.util.regex.Matcher;

public class Animal{


    private String name;
    private int ID;
    private AnimalType type;
    private Role role;
    private double fullness = 100;
    private double popularity = 0;

    public int getVotes() {
        return votes;
    }

    private int votes = 0;
    public void setVotes(int votes){ this.votes = votes;}
    public boolean isdead = false;
    private int Governorships = 0;


    public int getGovernorships() {
        return Governorships;
    }

    public void setGovernorships(int governorships) {
        Governorships = governorships;
    }

    /// ═════════════booleans═════════════

    private boolean hasbeenrebellious = false;
    private boolean hasbeenembezzler = false;
    private boolean isimmune;
    private boolean lazy = true;
    private boolean corrupt = false;
    private boolean liar = false;
    private boolean rebellious = false;

    /// ═════════════ABOUT OTHERS════════════

    private double dictatorshipopinion = 50.0;
    private double democrayopinion = 50.0;
    private double communsimopinion = 50.0;
    private HashMap<AnimalType , Double> opinions = new HashMap<>();
    private Deque<Integer> last3daysworkhours = new LinkedList<>();


    /// ═════════════════════════

    public Animal(String name, int ID, AnimalType type, Role role) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.role = role;
        //last3daysworkhours.addFirst(0);
        setopinions(type);
    }

    public double getFullness() {
        return fullness;
    }

    /// ════════════════════════════════════════════════════════════════════
    public void setFullness(double fullness) {
        if(fullness < 0) fullness = 0;
        if(fullness > 100) fullness = 100;
           this.fullness = fullness;
    }
        /// ══════════════════════════════════════════════════════════════════════════════════════════════════════
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AnimalType getType() {
        return type;
    }

    public void setType(AnimalType type) {
        this.type = type;
    }



    public double getPoliticalOpinion(PoliticalSystem politicalSystem){
        switch (politicalSystem){
            case COMMUNISM :
                return communsimopinion;
            case DEMOCRACY:
                return democrayopinion;
            default:
                return dictatorshipopinion;
        }
    }



    public void setPoliticalOpinion(double opinion , PoliticalSystem politicalSystem){
        if(opinion > 100) opinion = 100;
        if(opinion < 0) opinion = 0;
        switch (politicalSystem){
            case COMMUNISM :
                communsimopinion = opinion;
                break;
            case DEMOCRACY:
                democrayopinion = opinion;
                break;
            default:
                dictatorshipopinion = opinion;
                break;
        }
    }
    public double getDictatorshipopinion() {
        return dictatorshipopinion;
    }

    public void setDictatorshipopinion(float dictatorshipopinion) {
        this.dictatorshipopinion = dictatorshipopinion;
    }

    public double getDemocrayopinion() {
        return democrayopinion;
    }

    public void setDemocrayopinion(float democrayopinion) {
        this.democrayopinion = democrayopinion;
    }

    public double getCommunsimopinion() {
        return communsimopinion;
    }

    public void setCommunsimopinion(float communsimopinion) {
        this.communsimopinion = communsimopinion;
    }

    public HashMap<AnimalType, Double> getOpinions() {
        return opinions;
    }

    public void setOpinions(HashMap<AnimalType, Double> opinions) {
        this.opinions = opinions;
    }

    public Deque<Integer> getLast3daysworkhours() {
        return last3daysworkhours;
    }

    /// ════════════════════════════════════════════════════════════════════
    public void setLast3daysworkhours(int hours) {
        last3daysworkhours.addFirst(hours);
        if(last3daysworkhours.size() >= 4) last3daysworkhours.pollLast();
    }

    /// ════════════════════════════════════════════════════════════════════

    public boolean Hasbeenrebellious() {
        return hasbeenrebellious;
    }

    public void setHasbeenrebellious(boolean hasbeenrebellious) {
        this.hasbeenrebellious = hasbeenrebellious;
    }

    public boolean Hasbeenembezzler() {
        return hasbeenembezzler;
    }

    public void setHasbeenembezzler(boolean hasbeenembezzler) {
        this.hasbeenembezzler = hasbeenembezzler;
    }

    public boolean Isimmune() {
        return isimmune;
    }

    public void setIsimmune(boolean isimmune) {
        this.isimmune = isimmune;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public boolean isHasbeenrebellious() {
        return hasbeenrebellious;
    }

    public boolean isHasbeenembezzler() {
        return hasbeenembezzler;
    }

    public boolean isIsimmune() {
        return isimmune;
    }

    public boolean isLazy() {
        return lazy;
    }

    public void setLazy(boolean lazy) {
        this.lazy = lazy;
    }

    public boolean isCorrupt() {
        return corrupt;
    }

    public void setCorrupt(boolean corrupt) {
        this.corrupt = corrupt;
    }

    public boolean isLiar() {
        return liar;
    }

    public void setLiar(boolean liar) {
        this.liar = liar;
    }

    public boolean isRebellious() {
        return rebellious;
    }

    public void setRebellious(boolean rebellious) {
        this.rebellious = rebellious;
    }

    public void setDictatorshipopinion(double dictatorshipopinion) {
        this.dictatorshipopinion = dictatorshipopinion;
    }

    public void setDemocrayopinion(double democrayopinion) {
        this.democrayopinion = democrayopinion;
    }

    public void setCommunsimopinion(double communsimopinion) {
        this.communsimopinion = communsimopinion;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role , PoliticalSystem system) {
        if(role == Role.WORKER && system == PoliticalSystem.COMMUNISM) isimmune = true;
        else if(role == Role.GOVERNOR && system == PoliticalSystem.DICTATORSHIP) isimmune = true;
        else isimmune = false;
        this.role = role;
    }

    /// ══════════════════════════════════════════════════════════════════════════════════════════════════════

    private void setopinions(AnimalType type) {
            if(this.type == AnimalType.PIG || this.type == AnimalType.DOG){
                this.opinions.put(AnimalType.DOG , 70.0);
                this.opinions.put(AnimalType.PIG , 70.0);
                this.opinions.put(AnimalType.HORSE , 30.0);
                this.opinions.put(AnimalType.SHEEP , 30.0);
                this.opinions.put(AnimalType.COW , 30.0);
            }
            else{
                this.opinions.put(AnimalType.DOG , 30.0);
                this.opinions.put(AnimalType.PIG , 30.0);
                this.opinions.put(AnimalType.HORSE , 70.0);
                this.opinions.put(AnimalType.SHEEP , 70.0);
                this.opinions.put(AnimalType.COW , 70.0);
            }

    }


    private double Typepopularity;



/// ════════════════════════════════════════════════════════════════════

    public String work(String input , Animal sheriff , PoliticalSystem system){
        Matcher matcher = GameCommands.WORK.getMatcher(input);
        matcher.find();
        StringBuilder output = new StringBuilder();
       int hours;
        try {
           hours  = Integer.parseInt(matcher.group("hour").trim());
            //System.out.println(hours);
        } catch (NumberFormatException e) {
            return "Invalid working hours.";
        }

        setLast3daysworkhours(hours); ///set the last 3 days


        setFullness(fullness - hours * AnimalType.fullness_multiplier(type));
        //System.out.println(fullness);
        if(fullness <= 0){
            isdead = true;
            App.animals.remove(ID);

            if(role != Role.GOVERNOR){
                output.append("You have died.\n" +
                        "Farewell, "+name+".\n" +
                        "ID: "+ID);
            }
            else{
                sheriff.setRole(Role.GOVERNOR , system);
                output.append("The farm bids you farewell "+name+", "+ID+"\n" +
                        "Your rule has ended.\n" +
                        "All animals are equal...\n" +
                        "But "+sheriff.name+" (ID: "+sheriff.getID()+") is now more equal than others.");
            }
        }
       if(!isdead) output.append("The future will be held on your shoulders!\n");

        if(!isdead) setPop(hours);
        todaywork = hours;
        return output.toString();
    }


    /// ══════════════════════════════════════════════════════════════════════════════════════════════════════
    public double getPopularity() {
        return popularity;
    }

    public void setPopularity(double popularity) {
       this.popularity = popularity;
    }

    public double getTypepopularity() {
        return Typepopularity;
    }

    /// ══════════════════════════════════════════════════════════════════════════════════════════════════════
    public void setTypepopularity(Collection<Animal> animals) {
        for (Animal x : animals){
            Typepopularity += x.getOpinions().get(this.type);
        }
    }


    /// ════════════════════════════════════════════════════════════════════


    public void setPop(int hour){
        //System.out.println(App.animals.size());
        for (Animal x : App.animals.values()){
            double y = x.getOpinions().get(type);
            y += hour * AnimalType.popularity_multiplier(type);
            if(y > 100) y = 100;
            x.getOpinions().replace(type , y);
        }
    }

    /// ══════════════════════════════════════════════════════════════════════════════════════════════════════

    public void islazy(){
        int sum = 0;
        for (int x : last3daysworkhours){
            //System.out.println(x);
            sum += x;
        }

        lazy = sum < 10;
    }

    public int todaywork = 0;


    public boolean isAngry(PoliticalSystem system){
        double opinion = getPoliticalOpinion(system);
        return opinion < 40 && fullness < 30 && role == Role.WORKER;
    }

    public boolean isArebbelionSupporter(PoliticalSystem system){
        double opinion = getPoliticalOpinion(system);
        return opinion < 30 && fullness < 50 && role == Role.WORKER;
    }

    public boolean CanBeCandidate(Animal rebellious , PoliticalSystem system){
        return this.getPoliticalOpinion(system) >= 50 && rebellious.getOpinions().get(this.type) >= 50;
    }

    public Result CanStartRebellious(String candidate , String system , PoliticalSystem farmsystem){
        Result result = new Result(null , true);
        if(this.role != Role.WORKER){
            return new Result("Only workers can start a rebellion" , false);
        }
        ArrayList<Animal> candidates = result.getCandidatesByName(candidate);
        if(candidates.isEmpty()){
            return new Result("There is no animal with the suggested name." , false);
        }
        try {
            PoliticalSystem politicalSystem = PoliticalSystem.valueOf(system.toUpperCase());
        } catch (IllegalArgumentException e) {
            return new Result("The suggested tong doesn't exist." , false);
        }
        if(!this.isAngry(farmsystem)){
            return new Result("Rebellion cannot be started now." , false);
        }


        return result;
    }

}
