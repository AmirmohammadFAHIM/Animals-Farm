package view;

import controller.Game;
import models.App;

public class GameView {


    public void run(){
        Game game = App.game;
        String input;
        while (App.menu == 2){
            System.out.println(game.turn());
            input = App.scanner.nextLine().trim();
            System.out.println(game.run(input));
        }
    }

}
