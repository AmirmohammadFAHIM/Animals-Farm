package controller;

import enums.Commands.GameCommands;
import enums.Commands.MainCommands;
import enums.Commands.SpecialCommands;
import enums.FarmState;
import enums.PoliticalSystem;
import enums.Role;
import helper.Governor;
import helper.Result;
import models.Animal;
import models.App;
import models.Farm;

import java.util.LinkedHashMap;

public class Game {
    private Farm farm = new Farm() ;

    public Farm getFarm() {
        return farm;
    }

    public void setFarm(Farm farm) {
        this.farm = farm;
    }

    public String turn(){

        return farm.getCurrentAnimal().getName() + " [" + farm.getCurrentAnimal().getID() + "]" + " >";
    }

    public String run(String input){
        StringBuilder output = new StringBuilder();

        /// ══════════════RESULT OF THE COMMAND══════════════
            Result result = passer(input);
            if(!result.success){
                return result.message + "\n" ;
            }

            output.append(result.message);
        /// ═════════════════CHECK THE NUMBER OF ANIMALS═══════════
            if(App.animals.size() < 4){
                App.menu = 1;
                App.id= 1;
                App.animals = new LinkedHashMap<>();
                App.game = null;
                output.append("\nNot enough animals to continue the game.\n" +
                        "Game over.");
                return output.toString();
            }

            ///  /// ═══════════════WHO IS PLAYING?═════════════
            farm.handleturn();

        /// ════════════════════CHECK IF THE STATE NEEDS TO BE CHANGED════════
           if(farm.getState() == FarmState.NORMAL) {
               result = farm.handleday();
               if(result.message != null) output.append("\n").append(result.message);
           }


           String a = farm.farm_state();
           if(a != null) output.append("\n").append(a);
           if(farm.getState() == FarmState.NORMAL && farm.getDay() == 2
                   && farm.getCurrentAnimal().getID() == farm.getLeastindx()){
               farm.food_distribution();
               farm.setToday_workhours(0);
               for (Animal x : App.animals.values()) x.todaywork = 0;
               //System.out.println("governor" + farm.governor.getName() +" fullness =" + farm.governor.getFullness());
           }

        /// ════════════════════════════════════════════════════════

           //output.append(turn());
           return output.toString();

    }



    public Result passer(String input){

        StringBuilder output = new StringBuilder();



        if(farm.getState() == FarmState.POLITICALSYSTEMREFRANDOM){
            if(!input.matches(SpecialCommands.POLITICAL_VOTING.getRegex())){
                return new Result("Only vote command is allowed during political system voting." , false);
            }
            else{
                return farm.voting(input , farm.getCurrentAnimal());
            }
        }
        else if(farm.getState() == FarmState.GOVERNOR_SELECTION && farm.getPoliticalSystem() == PoliticalSystem.DEMOCRACY){
            if(!input.matches(SpecialCommands.GOVERNOR_SELECTION.getRegex())){
                return new Result("Only governor vote command is allowed during governor selection." , false);
            }
            else{
               return farm.getVoting().voting(input );
            }
        }
        else {/// ════════════════════════NORMAL STATE════════════════════════


          if(input.matches(MainCommands.EXIT.getRegex())){
                App.menu = 0;
                return new Result("" , false);
            }
          else if(input.matches(GameCommands.BACK_TO_MAIN.getRegex())){
              App.menu = 1;
              App.id= 1;
              App.animals = new LinkedHashMap<>();
              App.game = null;
              return new Result("" , false);
          }

       else if(farm.getSheriff() == null && farm.getCurrentAnimal() == farm.getGovernor()
        && !input.matches(GameCommands.SHERIFF_SELECTION.getRegex())){
            return new Result("You have to choose a sheriff today.",false);
        }




            else if(input.matches(GameCommands.WORK.getRegex())){///═════work═════
                output.append(farm.getCurrentAnimal().work(input , farm.getSheriff(), farm.getPoliticalSystem()));

                if(farm.getCurrentAnimal().isdead &&
                farm.getCurrentAnimal().getID() == farm.getLeastindx()) {
                    farm.setLeastindx(farm.getLeastindx() + 1);
                }
                if(farm.getGovernor() != null && farm.getGovernor().isdead){
                    farm.setGovernor(farm.getSheriff());
                    farm.getGovernor().setGovernorships(farm.getGovernor().getGovernorships() + 1);
                    farm.getGovernor().setRole(Role.GOVERNOR , farm.getPoliticalSystem());
                    farm.getGovernors().add(new Governor(farm.getGovernor(), farm.getDay(), farm.getPoliticalSystem()));
                    farm.setSheriff(null);
                }
                if(farm.getSheriff() != null && farm.getSheriff().isdead) farm.setSheriff(null);
                farm.setToday_workhours(farm.getToday_workhours()+ farm.getCurrentAnimal().getLast3daysworkhours().getFirst());
            //System.out.println(App.animals.size());
                return new Result(output.toString() , true);

            }


           else if(input.matches(GameCommands.SPREAD_RUMOR.getRegex())){
               return new Result(farm.spread_rumor(input) , true);
            }
           else if(input.matches(GameCommands.SET_TRADE_RATE.getRegex())){
               return new Result(farm.set_trade_rate(input) , true);
            }
           else if(input.matches(GameCommands.SHERIFF_SELECTION_2.getRegex())){
              return farm.sheriff_choosing(input);
            }
           else if(input.matches(GameCommands.SHOW_GOVERNORS_HISTORY.getRegex())){
               return new Result(farm.show_history() , false);
            }
           else if(input.matches(GameCommands.RULECHANGE.getRegex())){
               return new Result(farm.ruleChange(input) , true);
            }
           else if(input.matches(GameCommands.REBELLION.getRegex())){
               return new Result(farm.rebellion(input) , true);
            }
           else if(input.matches(GameCommands.SHOW_DETAILS.getRegex())){
               return farm.showdetails();
        }
           else if(input.matches(GameCommands.SHOW_RULES.getRegex())){
               return new Result(farm.show_rules() , false);
          }

           else return new Result("Invalid command" ,false);///═════invalid command═════

        }
    }
}
