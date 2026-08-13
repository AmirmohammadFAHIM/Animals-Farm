package enums.Commands;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public enum GameCommands {

    SHOW_RULES("^show\\s+rules$"),

    BACK_TO_MAIN("^Back\\s+to\\s+main\\s+menu$"),

    SHOW_DETAILS("^show\\s+animals\\s+details$"),

    SHOW_GOVERNORS_HISTORY("^show\\s+governors\\s+history$"),

    REBELLION("^rebel\\s+-n\\s+(?<candidate>.+?)\\s+-t\\s+(?<tong>.+)$"),

    RULECHANGE("^change\\s+rule\\s+-from\\s+\"(?<from>.*)\"\\s+-to\\s+\"(?<to>.*)\"$"),

    SET_TRADE_RATE("^set\\s+trade\\s+rate\\s+-p\\s+(?<percent>.+)$"),

    SHERIFF_SELECTION("^choose\\s+a\\s+new\\s+sheriff\\s+-id\\s+(?<id>\\d+)$"),

    SHERIFF_SELECTION_2("^choose\\s+a\\s+new\\s+sheriff\\s+-id\\s+(?<id>.+)$"),

    SPREAD_RUMOR("^spread\\s+rumor\\s+-t\\s(?<target>\\S+)\\s+-r\\s+(?<rumortype>.+)$"),

    WORK("^work\\s+-h\\s+(?<hour>.+)$");

    String regex;

    GameCommands(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }

    public Matcher getMatcher(String input){
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(input);
    }
}
