package enums.Commands;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum MainCommands {

    ADD("^add\\s+-n\\s+(?<name>.+?)\\s+-t\\s+(?<type>.+?)\\s+-r\\s+(?<role>.+)$"),

    STATGAME("^start\\s+game$"),

    EXIT("^exit$"),

    NANEMCHECK("^[A-Za-z]{3,}$");

    public Matcher getmatcher(String input){
        Pattern pattern = Pattern.compile(this.regex);
        return pattern.matcher(input);
    }


    String regex;

    MainCommands(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }
}
