package controller;

import enums.AnimalType;
import enums.Commands.MainCommands;
import enums.Role;
import helper.Result;
import models.Animal;
import models.App;

import java.util.LinkedHashMap;
import java.util.regex.Matcher;

public class Mainmenu {

    public Result add(String input){
        Matcher matcher = MainCommands.ADD.getmatcher(input);
        matcher.find();
        String name = matcher.group("name");
        String rulename = matcher.group("role").trim().toLowerCase();
        String typename = matcher.group("type").trim().toLowerCase();
        Role role = Role.parserule(rulename);
        AnimalType type = AnimalType.gettype(typename);

        Result result = checkadd(name , role , type);
        if(!result.success){
            return result;
        }

        Animal animal = new Animal(name , App.id , type , role);

        App.animals.put(App.id , animal);
        App.id += 1;
        return new Result("Animal added: ID="+animal.getID()+", Name="+name+", Type="+type.toString().toLowerCase()
                +", Role="+role.toString().toLowerCase() , true);


    }

    private Result checkadd(String name , Role role , AnimalType type){

        if(!name.matches(MainCommands.NANEMCHECK.getRegex())){
            return new Result("Invalid name format." , false);
        }
        else if(type == null){
            return new Result("Invalid animal type." , false);
        }
        else if(role == null){
            return new Result("Invalid role." , false);
        }
        else if(role == Role.SHERIFF || role == Role.GOVERNOR){
            return new Result("There is no governor or sheriff yet!" , false);
        }

        return new Result(null , true);

    }


    public Result exit(){
        App.menu = 0;
        return new Result("", true);
    }

    public Result startgame(){
        if(!startbale()){
            return new Result("Not enough animals to start the game. Current players: "+App.animals.size()
                    +". Add more animals." , false);
        }


        //Farm farm = new Farm();
        App.game = new Game();
        App.menu = 2;
        return new Result("Bazi Shoro shod." , true);
    }

    private boolean startbale(){
        if(App.animals.size() < 4){
            return false;
        }

        return true;
    }

    public String passer(String input){
        if(input.matches(MainCommands.ADD.getRegex())){
           return add(input).message;
        }
        else if(input.matches(MainCommands.STATGAME.getRegex())){
            return startgame().message;
        }
        else if(input.matches(MainCommands.EXIT.getRegex())){
            return exit().message;
        }
        else return "Invalid command";
    }

}
