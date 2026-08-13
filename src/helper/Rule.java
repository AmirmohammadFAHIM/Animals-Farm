package helper;

import enums.PoliticalSystem;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Rule {
    private String text;
    private PoliticalSystem system;
    private int id;

    public Rule(String text, PoliticalSystem system, int id) {
        this.text = text;
        this.system = system;
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public PoliticalSystem getSystem() {
        return system;
    }

    public void setSystem(PoliticalSystem system) {
        this.system = system;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public void initialize_rules(LinkedHashMap<String , Rule> rules){
        Rule rule2 = new Rule("Whatever goes upon four legs, or has wings, is a friend." , PoliticalSystem.DEMOCRACY , 2);
        Rule rule3 = new Rule("No animal shall wear clothes." , PoliticalSystem.COMMUNISM , 3);
        Rule rule4 = new Rule("No animal shall sleep in a bed." , PoliticalSystem.COMMUNISM , 4);
        Rule rule5 = new Rule("No animal shall drink alcohol." , PoliticalSystem.COMMUNISM , 5);
        Rule rule6 = new Rule("No animal shall kill any other animal." , PoliticalSystem.DEMOCRACY , 6);
        Rule rule7 = new Rule("All animals are equal." , PoliticalSystem.COMMUNISM , 7);
        rules.put(this.text , this);
        rules.put(rule2.text , rule2);
        rules.put(rule3.text , rule3);
        rules.put(rule4.text , rule4);
        rules.put(rule5.text , rule5);
        rules.put(rule6.text , rule6);
        rules.put(rule7.text, rule7);
    }
}
