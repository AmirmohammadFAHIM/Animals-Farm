package enums;

public enum PoliticalSystem {

    DICTATORSHIP,

    DEMOCRACY,

    COMMUNISM;

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
