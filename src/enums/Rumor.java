package enums;

public enum Rumor {

    LAZY(6),

    CORRUPT(10),

    LIAR(7),

    REBELLIOUS(8);


    int base_effect;

    Rumor(int base_effect) {
        this.base_effect = base_effect;
    }

    public int getBase_effect() {
        return base_effect;
    }

    public static Rumor get_rumor(String rumor){
        switch (rumor){
            case "lazy":
                return LAZY;
            case "liar":
                return LIAR;
            case "corrupt":
                return CORRUPT;
            case "rebellious":
                return REBELLIOUS;
            default:
                return null;
        }
    }
}
