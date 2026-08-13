package models;

import controller.Game;
import controller.Mainmenu;

import java.util.*;

public class App {
    public static LinkedHashMap<Integer , Animal> animals = new LinkedHashMap<Integer, Animal>();
    public static Deque<Animal> animalQueue = new LinkedList<>();
    public static Integer id = 1;
    public static Animal currentanimal;
    public static Mainmenu mainmenu = new Mainmenu();
    public static Game game ;
    public static int menu = 1;
    public static Scanner scanner = new Scanner(System.in);

}
