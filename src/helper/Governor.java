package helper;

import enums.PoliticalSystem;
import models.Animal;

public class Governor {
    private Animal animal;
    private int StartedDay;
    private PoliticalSystem Party;

    public Governor(Animal animal, int startedDay, PoliticalSystem party) {
        this.animal = animal;
        StartedDay = startedDay;
        Party = party;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public int getStartedDay() {
        return StartedDay;
    }

    public void setStartedDay(int startedDay) {
        StartedDay = startedDay;
    }

    public PoliticalSystem getParty() {
        return Party;
    }

    public void setParty(PoliticalSystem party) {
        Party = party;
    }
}
