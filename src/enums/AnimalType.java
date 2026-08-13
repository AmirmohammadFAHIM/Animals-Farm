package enums;

public enum AnimalType {

    PIG,

    DOG,

    HORSE,

    SHEEP,

    COW;

    public static AnimalType gettype(String type){
        switch (type){
            case "pig":
                return PIG;
            case "dog":
                return DOG;
            case "horse":
                return HORSE;
            case "sheep":
                return SHEEP;
            case "cow":
                return COW;
            default: return null;
        }
    }

    public static double fullness_multiplier(AnimalType type){
        switch (type){
            case PIG:
                return 0.8;
            case DOG:
                return 1.5;
            case COW:
                return 2.5;
            case HORSE:
                return 1.8;
            case SHEEP:
                return 3.0;
            default:
                return 0.0;
        }
    }

    public static double popularity_multiplier(AnimalType type){
        switch (type){
            case PIG:
                return 2.0;
            case DOG:
                return 1.8;
            case COW:
                return 1.2;
            case HORSE:
                return 1.5;
            case SHEEP:
                return 1.0;
            default:
                return 0.0;
        }
    }

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
