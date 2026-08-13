package view;

import controller.Game;
import models.App;

public class AppView {
    private MainView mainView = new MainView();
    private GameView gameView = new GameView();
    public void run(){
        while (App.menu != 0){
            if(App.menu == 1){
                mainView.run();
            }
            else if(App.menu == 2){
                gameView.run();
            }
        }
    }
}
