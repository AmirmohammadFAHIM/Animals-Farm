package enums;

public enum Role {

    GOVERNOR,

    SHERIFF,

    WORKER,

    PROPAGANDA;


    public static Role parserule(String rulename){
        switch (rulename){
            case "governor":
                return GOVERNOR;
            case "sheriff":
                return SHERIFF;
            case "worker":
                return WORKER;
            case "propaganda":
                return PROPAGANDA;
            default:
                return null;
        }
    }

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
