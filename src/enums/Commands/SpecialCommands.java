package enums.Commands;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum SpecialCommands {

    GOVERNOR_SELECTION("^vote\\s+governor\\s+-id\\s+(?<animalid>.+)$"),

    POLITICAL_VOTING("^vote\\s+-t\\s+(?<tong>.+)$");

    String regex;

    SpecialCommands(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }

    public Matcher getmatcher(String input){
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(input);
    }
}
