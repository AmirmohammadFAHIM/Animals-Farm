package models;

import enums.*;
import enums.Commands.GameCommands;
import enums.Commands.SpecialCommands;
import helper.Governor;
import helper.Result;
import helper.Rule;
import helper.Voting;

import java.util.*;
import java.util.regex.Matcher;

public class Farm {
    /// ---------------════════════════════════----------------------════════════════════════--------------------
    private Deque<Animal> animalDeque = new LinkedList<>();
    private LinkedHashMap<String , Rule> rules = new LinkedHashMap<>();
    private Animal currentAnimal;
    private Animal governor;
    private Animal sheriff;
    private int traderate = 0;
    private int today_workhours = 0;
    private FarmState state = FarmState.NORMAL;
    private PoliticalSystem politicalSystem;
    private int day = 1;
    private int leastindx = 1;
    private Voting voting;
    private ArrayList<Governor> governors = new ArrayList<>();
    private int turn = 0;


    public Animal getCurrentAnimal() {
        return currentAnimal;
    }

    public void setCurrentAnimal(Animal currentAnimal) {
        this.currentAnimal = currentAnimal;
    }


    public Animal getSheriff() {
        return sheriff;
    }

    public void setSheriff(Animal sheriff) {
        this.sheriff = sheriff;
    }

    public Deque<Animal> getAnimalDeque() {
        return animalDeque;
    }

    public void setAnimalDeque(Deque<Animal> animalDeque) {
        this.animalDeque = animalDeque;
    }

    public LinkedHashMap<String, Rule> getRules() {
        return rules;
    }

    public void setRules(LinkedHashMap<String, Rule> rules) {
        this.rules = rules;
    }

    public Animal getGovernor() {
        return governor;
    }

    public void setGovernor(Animal governor) {
        this.governor = governor;
    }

    public int getTraderate() {
        return traderate;
    }

    public void setTraderate(int traderate) {
        this.traderate = traderate;
    }

    public FarmState getState() {
        return state;
    }

    public void setState(FarmState state) {
        this.state = state;
    }

    public PoliticalSystem getPoliticalSystem() {
        return politicalSystem;
    }

    public void setPoliticalSystem(PoliticalSystem politicalSystem) {
        this.politicalSystem = politicalSystem;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getLeastindx() {
        return leastindx;
    }

    public void setLeastindx(int leastindx) {
        this.leastindx = leastindx;
    }

    public Voting getVoting() {
        return voting;
    }

    public void setVoting(Voting voting) {
        this.voting = voting;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public int getToday_workhours() {
        return today_workhours;
    }

    public void setToday_workhours(int today_workhours) {
        this.today_workhours = today_workhours;
    }


    /// ════════════════════════════════════════════════════════RULES════════════════════════════════════════════════════════════════





    public Farm(){
        animalDeque.addAll(App.animals.values());
        currentAnimal = animalDeque.pop();
        //System.out.println(App.animals.size());

        Rule rule1 = new Rule("Whatever goes upon two legs is an enemy." , PoliticalSystem.DICTATORSHIP , 1);
        rule1.initialize_rules(this.rules);
    }


    /// ════════════════════════REGULAR COMMANDS════════════1_SHOW DETAILS════════════2_SPREAD_RUMOR══════════3_SHERIFF_SELECTION
    /// ═════4_SHOW_RULES═════════5_CHANGE_RULE═══════6_REBELL═══════7_GOVERNORS_HISTORY══════════════

    //═══════════════════════════════════════SHOW DETAILS═════════════════════════════════════════════════════════
    public Result showdetails(){
        StringBuilder output = new StringBuilder();
            for (Animal x : App.animals.values()){
                output.append(buildstring(x)).append("\n");
            }

            return new Result(output.toString() , false);
    }

    private String buildstring(Animal x){
        return String.format("------------------\n" +
                "ID = %d\n" +
                "Name = %s\n" +
                "Type = %s\n" +
                "Role = %s\n" +
                "\n" +
                "Fullness = %.1f\n" +
                "\n" +
                "Rebellious = %s\n" +
                "Liar = %s\n" +
                "Corrupt = %s\n" +
                "Lazy = %s\n" +
                "\n" +
                "Political Opinions:\n" +
                "democracy = %.1f\n" +
                "communism = %.1f\n" +
                "dictatorship = %.1f\n" +
                "\n" +
                "Type Opinions:\n" +
                "dog = %.1f\n" +
                "horse = %.1f\n" +
                "pig = %.1f\n" +
                "sheep = %.1f\n" +
                "cow = %.1f" , x.getID() , x.getName() , x.getType() , x.getRole() , x.getFullness() , x.isHasbeenrebellious() ,
        x.isLiar() , x.isHasbeenembezzler() , x.isLazy() , x.getDemocrayopinion() , x.getCommunsimopinion() , x.getDictatorshipopinion() ,
              x.getOpinions().get(AnimalType.DOG) , x.getOpinions().get(AnimalType.HORSE) ,
                x.getOpinions().get(AnimalType.PIG) , x.getOpinions().get(AnimalType.SHEEP) ,
                x.getOpinions().get(AnimalType.COW));
    }
    //════════════════════════════════════════════════════════════════════════════════════════════════



    /// ════════════════════════VOTING FOR POLITICAL SYSTEM═══════════════


    public Result voting(String input , Animal voter){
        Matcher matcher = SpecialCommands.POLITICAL_VOTING.getmatcher(input);
        matcher.find();
        String tong = matcher.group("tong");
        boolean a = voting.handletong(tong , voter);
        if(!a){
            return new Result("Invalid political system.", false);
        }

        return new Result("Your vote registered successfully", true);
    }

    public boolean isPoliticalVoting(){
        //System.out.println(currentAnimal.getID() + " " + day);

        if (currentAnimal.getID() == leastindx && day == 2 && politicalSystem == null
        && state == FarmState.NORMAL){
            voting = new Voting();
            return true;
        }
        return false;
    }

    private String final_politicalsystem(){

        if(voting.getDemocray() >= voting.getDictatorship() && voting.getDemocray() >= voting.getCommunism()){
            politicalSystem = PoliticalSystem.DEMOCRACY;
        }
        else if(voting.getCommunism() > voting.getDemocray() && voting.getCommunism() >= voting.getDictatorship()){
            politicalSystem = PoliticalSystem.COMMUNISM;
        }
        else  politicalSystem = PoliticalSystem.DICTATORSHIP;

        return "\nPolitical system selected: "+politicalSystem.toString().toLowerCase();

    }

    /// ═══════════════════════════════════════GOVERNOR SELECTION═══════════════════════════════════════
    ///
    ///
    public Animal governor_selection(){
        popularity();
        Animal[] candidates = App.animals.values().toArray(new Animal[0]);

        if(politicalSystem == PoliticalSystem.DICTATORSHIP){
            Animal[] dictators = voting.dictatorshipcandidates.values().toArray(new Animal[0]);
            Arrays.sort(dictators , Comparator.comparing((Animal i) -> i.getTypepopularity()).reversed());
            governor = dictators[0];
            //governor.setGovernorships(governor.getGovernorships() + 1);
            //governors.add(new Governor(governor , day , politicalSystem));
            return dictators[0];
        }
        else if(politicalSystem == PoliticalSystem.COMMUNISM){
            Arrays.sort(candidates , Comparator.comparing(  (Animal i) -> i.getTypepopularity()).reversed()
                    .thenComparingInt(i -> i.getLast3daysworkhours().poll())
                    .thenComparingInt(i -> i.getID()));
            for (Animal x : candidates){
                if(x.getRole() == Role.WORKER){
                    governor = x;
                    //governor.setGovernorships(governor.getGovernorships() + 1);
                    return x;}
            }
        }
        else{
            Arrays.sort(candidates , Comparator.comparing((Animal i) -> i.getVotes()).reversed()
                    .thenComparingInt(i -> i.getID()));
            governor = candidates[0];
           // governor.setGovernorships(governor.getGovernorships() + 1);
            return candidates[0];
        }
        return null;
    }

    /// ═══════════════════════════════════════SPREAD RUMOR═══════════════════════════════════════
    public String spread_rumor(String input){
        Matcher matcher = GameCommands.SPREAD_RUMOR.getMatcher(input);
        matcher.find();
        Integer id = Integer.parseInt(matcher.group("target").trim());
        Animal target = App.animals.get(id);
        String type = matcher.group("rumortype").trim();
        Rumor rumor = Rumor.get_rumor(type);

        if(!check_rumor(target , rumor).success){
            return check_rumor(target , rumor).message;
        }

        boolean istrue = is_rumor_true(rumor , target);

        if(!istrue) currentAnimal.setLiar(true);

        rumor_effect(istrue , target.getType() , target.isIsimmune() , rumor);

        return "The rumor spread successfully. Result: "+ istrue;



    }

    private Result check_rumor(Animal target , Rumor rumor){
        if(currentAnimal.getRole() != Role.PROPAGANDA){
            return new Result("Only propaganda can spread rumors." , false);
        }
        else if(target == null){
            return new Result("Target not found." , false);
        }
        else if(rumor == null){
            return new Result("Invalid rumor type." ,false);
        }
        else if(rumor == Rumor.CORRUPT && target.getRole() != Role.SHERIFF){
            return new Result("Corrupt rumor just can be spread for Sheriff." , false);
        }
        else if(rumor == Rumor.LIAR && target.getRole() != Role.PROPAGANDA){
            return new Result("Liar rumor just can be spread for Propaganda." , false);
        }
        else return new Result(null , true);
    }

    private boolean is_rumor_true(Rumor rumor , Animal target){
        if(rumor == Rumor.LIAR){
            return target.isLiar();
        }
        else if(rumor == Rumor.LAZY){
            return target.isLazy();
        }
        else if(rumor == Rumor.REBELLIOUS){
            return target.isHasbeenrebellious();

        }
        else{
            return target.isHasbeenembezzler();
        }
    }



    private void rumor_effect(boolean result , AnimalType animalType , boolean isimmune , Rumor rumor){

        for (Animal x : App.animals.values()){
            opinion(x , result , rumor , animalType , isimmune );
          if(result && governor != null){
              double newopinion = x.getOpinions().get(governor.getType());
              double immunity = 1.0;
              if(governor.isIsimmune()) immunity = 1.5;
              newopinion += rumor.getBase_effect() * immunity;
              if(newopinion > 100) newopinion = 100;
              x.getOpinions().replace(governor.getType() , newopinion);
          }
         if(politicalSystem != null) political_opinion(result , rumor , x);
        }
    }

    private void opinion(Animal x , boolean result , Rumor rumor , AnimalType type , boolean isimmune){

        double immunity_multiplier = 1.0;


        double newopinion;
       if(result) {
           if(isimmune) immunity_multiplier = 0.5;
           newopinion = x.getOpinions().get(type);
           newopinion -= rumor.getBase_effect() * immunity_multiplier ;
           if(newopinion < 0) newopinion = 0;
           x.getOpinions().replace(type , newopinion);
       }
       else{
           if(currentAnimal.isIsimmune()) immunity_multiplier = 0.5;
           newopinion = x.getOpinions().get(currentAnimal.getType());
           newopinion -= rumor.getBase_effect() * immunity_multiplier;
           if(newopinion < 0) newopinion = 0;
           //if(currentAnimal == App.animals.get(7)) System.out.println(newopinion);
           x.getOpinions().replace(currentAnimal.getType() , newopinion);
       }



    }

    private void political_opinion(boolean result , Rumor rumor , Animal x){
        double newopinion = x.getPoliticalOpinion(politicalSystem);
        if(result){
            newopinion += rumor.getBase_effect() * 0.5;
            if(newopinion > 100) newopinion = 100;
        }
        else {
            newopinion -= rumor.getBase_effect();
            if(newopinion < 0) newopinion = 0;
        }
        x.setPoliticalOpinion(newopinion , politicalSystem);
    }

    /// ════════════════════════════════════SHERIFF SELECTION════════════════════════════════════
    public Result sheriff_choosing(String input){
        Matcher matcher = GameCommands.SHERIFF_SELECTION.getMatcher(input);
        matcher.find();
        int id;
        if(currentAnimal.getRole() != Role.GOVERNOR){
            return new Result("Only the governor can appoint a sheriff." ,true);
        }
        try{
            id = Integer.parseInt(matcher.group("id").trim());
        } catch (NumberFormatException e) {
            return new Result("Animal not found." , false);
        }


        Animal tochoose = App.animals.get(id);
        if(tochoose == null){
            return new Result("Animal not found." , false);
        }
        if(sheriff != null) sheriff.setRole(Role.WORKER , politicalSystem);
        sheriff = tochoose;
        sheriff.setRole(Role.SHERIFF , politicalSystem);

        return new Result("Sheriff chosen: ID="+id+", Name="+tochoose.getName() , true);
    }

    /// ══════════════════════════════SET TRADE RATE═══════════════════════════════════
        public String set_trade_rate(String input){

            Matcher matcher = GameCommands.SET_TRADE_RATE.getMatcher(input);
            matcher.find();
            String percent = matcher.group("percent").trim();
            Result check = check_trade(percent);
            if(!check.success){
                return check.message;
            }

            traderate = Integer.parseInt(percent)  ;
            if(Integer.parseInt(percent) > 50) sheriff.setHasbeenembezzler(true);
            return "Trade rate set by sheriff: " + percent +"%";
        }

        private Result check_trade(String percent){
            if(!percent.matches("-?\\d+")){
                return new Result("Rate number must be integer.", false);
            }
            else if(Integer.parseInt(percent) < 0 || Integer.parseInt(percent) > 100){
                return new Result("Invalid percent value." ,false);
            }
            else if(currentAnimal.getRole() != Role.SHERIFF){
                return new Result("Only sheriff can set trade rate." ,false);
            }
            return new Result(null , true);
        }

        /// ═════════════════════FOOD DISTRIBUTION═════════════════════
        public void food_distribution(){
            if(today_workhours == 0) return;

            int rawfood = (int) (today_workhours * 0.2);
            //System.out.println("rawwwwwwwwwww foooooooood::"+rawfood);
            int distributable_food = rawfood * (100 - traderate) / 100;
            if(politicalSystem == PoliticalSystem.DICTATORSHIP){
                governor.setFullness(governor.getFullness() + distributable_food / 4);
            }
            for (Animal x : App.animals.values()){
                x.setFullness(x.getFullness() + food(x , distributable_food));
                //System.out.println(politicalSystem);
                //System.out.println(x.getName() +" got food :" + food(x, distributable_food));
            }
            sheriff_bonus(rawfood - distributable_food);

        }

        private void sheriff_bonus(int lost_food){
          //if(sheriff != null)  System.out.println(lost_food +" sheriff : " + sheriff.getName());
            if(traderate > 50 && sheriff != null){
                int sherif_bonus = (int) (0.5 * lost_food);
                sheriff.setFullness(sheriff.getFullness() + sherif_bonus );
            }

        }
        private int food(Animal animal , int distributable_food){
            if(politicalSystem == PoliticalSystem.COMMUNISM) return distributable_food / App.animals.size();
            else if(politicalSystem == PoliticalSystem.DEMOCRACY) return distributable_food * animal.todaywork / today_workhours;
            else return (int) (distributable_food * 0.75 / App.animals.size());
        }

        /// ══════════════════════════════════════SHOW RULES══════════════════════════════════════
        public String show_rules(){
            StringBuilder output = new StringBuilder();
            for (Rule x : rules.values()){
                output.append(x.getId() + ". " + x.getText() +"\n");
            }
            return output.toString();
        }

        /// ══════════════════════════════════════RULE CHANGE══════════════════════════════════════
        ///
        public String ruleChange(String input){
            if(currentAnimal.getRole() != Role.GOVERNOR){
                return "Only governor can change rules.";
            }
            Matcher matcher = GameCommands.RULECHANGE.getMatcher(input);
            matcher.find();
            Rule rule = rules.get(matcher.group("from"));
            if (rule == null) {
                return "There is no such rule!";
            }



            Result result = isChangable(rule);
            if(!result.success){
                return "Rule didn't change. Just " + result.message + " people voted for that.";
            }
            Rule newrule = new Rule(matcher.group("to") , politicalSystem , rule.getId() );
            replacing_rule(newrule , rule);
            rulechangeEffect();
            return "Rule successfully changed to: " + newrule.getText();


        }

        private void replacing_rule(Rule newrule , Rule oldrule){
            LinkedHashMap<String , Rule> newrules = new LinkedHashMap<>();
            for (Map.Entry<String , Rule> entry : rules.entrySet()){
                if(entry.getKey().equalsIgnoreCase(oldrule.getText())){
                    newrules.put(newrule.getText() , newrule);
                    continue;
                }
                newrules.put(entry.getKey() , entry.getValue());
            }

            rules = newrules;
        }

        private Result isChangable(Rule rule){
            int votes = 0;
            if(politicalSystem == PoliticalSystem.DICTATORSHIP) return new Result(null , true);
            else if(politicalSystem == PoliticalSystem.DEMOCRACY){
                for (Animal x : App.animals.values()){
                    votes += vote(x , rule.getSystem());
                }
                if(votes > App.animals.size() / 2) return new Result(String.valueOf(votes) , true);
            }
            else{
                int i = 0;
                for (Animal x : App.animals.values()){
                    if(x.getRole() == Role.WORKER){
                        votes += vote(x , rule.getSystem());
                        i++;
                    }
                }
                if(votes > i / 2) return new Result(String.valueOf(votes) , true);
            }
            return new Result(String.valueOf(votes) , false);
        }

        private int vote(Animal animal , PoliticalSystem system){
            if(animal.getPoliticalOpinion(politicalSystem) >= animal.getPoliticalOpinion(system)) return 1;
            return 0;
        }

        private void rulechangeEffect(){
            for (Animal x : App.animals.values()){
                 double opinion = x.getPoliticalOpinion(politicalSystem);
                if( opinion > 30){
                    x.setPoliticalOpinion(opinion * 1.4 , politicalSystem);
                }
                else x.setPoliticalOpinion(opinion * 0.8 , politicalSystem);
            }
        }

    public ArrayList<Governor> getGovernors() {
        return governors;
    }

    public void setGovernors(ArrayList<Governor> governors) {
        this.governors = governors;
    }

    /// ════════════════════════════════REBELLION═════════════════════════════════════

        public String rebellion(String input){
            currentAnimal.setHasbeenrebellious(true);
            Matcher matcher = GameCommands.REBELLION.getMatcher(input);
            matcher.find();
            String CandidateName = matcher.group("candidate");
            String SystemName = matcher.group("tong");
            Result check = currentAnimal.CanStartRebellious(CandidateName , SystemName , politicalSystem);
            if(!check.success) return check.message;//cannot start rebellion

            PoliticalSystem tong = PoliticalSystem.valueOf(SystemName.toUpperCase());
            ArrayList<Animal> candidates = check.getCandidates();
            if(candidates.size() == 1){
                if(candidates.contains(governor)) return "You cannot rebel in favor of the current governor.";
            }

            filter(candidates , tong);
            if(candidates.isEmpty()) return "No valid candidate found for rebellion.";

            Result result = supporters(); //rebellion failed
            if(!result.success) return result.message;


            Voting rebbelionvoting = new Voting();
           result = rebbelionvoting.rebellionVoting(candidates , result.getCandidates() , tong);
           /// ------FIXING ROLES & SYSTEM-----
           governor.setRole(Role.WORKER , politicalSystem);
          if(sheriff != null) sheriff.setRole(Role.WORKER , politicalSystem);
           governor = result.getWinner();
           governor.setRole(Role.GOVERNOR , politicalSystem);
           governor.setGovernorships(governor.getGovernorships() + 1);
           politicalSystem = tong;
            governors.add(new Governor(governor , day , politicalSystem));
           sheriff = null;
            //governor.setGovernorships(governor.getGovernorships() + 1);
           /// __________________________

            set_immunity(politicalSystem);
            return result.message;
        }

        /*private void filter(ArrayList<Animal> candidates , PoliticalSystem tong){
            for (Animal x : candidates){
                if(x.CanBeCandidate(currentAnimal , tong)) continue;
                candidates.remove(x);
            }
        }*/

    private void filter(ArrayList<Animal> candidates, PoliticalSystem tong) {
        Iterator<Animal> it = candidates.iterator();
        while (it.hasNext()) {
            Animal x = it.next();
            if (!x.CanBeCandidate(currentAnimal, tong)) {
                it.remove();
            }
        }
    }

        private Result supporters(){
            ArrayList<Animal> supporters = new ArrayList<>();
            int i = 0;
            for (Animal x : App.animals.values()){
                if(x.isArebbelionSupporter(politicalSystem)) supporters.add(x);
                if(x.getRole() == Role.WORKER) i++;
            }
            Result result = new Result(null , true);
            if(supporters.size() <= i / 2){
                result.message = "[ REBELLION FAILED ]\n" +
                        "Not enough workers to support the rebellion.";
                result.success = false;
                return result;
            }

            result.setCandidates(supporters);
            return result;

        }

        /// ═════════════════════════════════SHOW GOVERNORS HISTORY═════════════════════════════════

        public String show_history(){

            if(governors.isEmpty()) return "No governors found.";

            StringBuilder output = new StringBuilder("------------------\n" +
                    "Governments History\n" +
                    "------------------\n");


            for (Governor x : governors){
                output.append("ID="+x.getAnimal().getID()+", Name="+x.getAnimal().getName()+", Party="+x.getParty()
                        +", Started Day="+x.getStartedDay()+"\n");
            }

            return output.toString();
        }

   // ═══════════════════════════════════════HELPER FUNCTIONS═══════════════════════════════════════


    public void handleturn(){
       if(!currentAnimal.isdead) animalDeque.add(currentAnimal);
       if(state == FarmState.NORMAL){
           currentAnimal.islazy(); ///check the working hour of last three days(should be checked every day);
        if(currentAnimal.todaywork == 0) currentAnimal.setLast3daysworkhours(0);
       }
        currentAnimal = animalDeque.pop();
       if(state == FarmState.NORMAL) turn += 1;
    }

    public Result handleday(){
        //System.out.println(turn);
        if(currentAnimal.getID() == leastindx && turn >= App.animals.size()) {
            turn = 0;
            Result result = new Result("=== Day "+day+" has ended ===" , true);
            day += 1;
           if(day != 2){
               food_distribution();
             for (Animal x : App.animals.values()){
                 x.todaywork = 0;
             }
           today_workhours = 0;
           }
            return result;
        }


        return new Result(null , false);
    }


    public String farm_state(){
        if(isPoliticalVoting()) {
            //System.out.println("here");
            state = FarmState.POLITICALSYSTEMREFRANDOM;
            return "\nVoting for the Political System Begins";
        }


        if(state == FarmState.POLITICALSYSTEMREFRANDOM && voting.isfinished(App.animals.size())){
            StringBuilder output = new StringBuilder(final_politicalsystem());
            state = FarmState.GOVERNOR_SELECTION;
            if(politicalSystem == PoliticalSystem.DEMOCRACY){
            voting = new Voting();
            return output.toString();
            }

           state = FarmState.NORMAL;
             output.append("\n").append("The first governor is: " + governor_selection().getName()).toString();
            int x = day;
            if(x == 2) x = 1;
            governors.add(new Governor(governor , x , politicalSystem));
            governor.setGovernorships(governor.getGovernorships() + 1);
            governor.setRole(Role.GOVERNOR , politicalSystem);
             set_immunity(politicalSystem);
             return output.toString();
        }



        if(state == FarmState.GOVERNOR_SELECTION && voting.isfinished(App.animals.size())){
            state = FarmState.NORMAL;


            String a ="The first governor is: " + governor_selection().getName();
            governor.setGovernorships(governor.getGovernorships() + 1);
            int x = day;
            if(x == 2) x = 1;
            governors.add(new Governor(governor , x , politicalSystem));
            governor.setRole(Role.GOVERNOR , politicalSystem);
            return a;
        }

        return null;

    }

    private void set_immunity(PoliticalSystem system) {
       for (Animal x : App.animals.values()){
           if(politicalSystem == PoliticalSystem.DICTATORSHIP && x == governor) x.setIsimmune(true);
           else if(politicalSystem == PoliticalSystem.COMMUNISM && x.getRole() == Role.WORKER) x.setIsimmune(true);
           else x.setIsimmune(false);
       }

    }

    private void popularity(){
        for (Animal x : App.animals.values()){
            x.setTypepopularity(App.animals.values());
        }
    }



}
