package view;

import controller.Mainmenu;
import models.App;

public class MainView {
    private Mainmenu mainmenu = App.mainmenu;
    public void run(){
        String input;
        while (App.menu == 1){
            input = App.scanner.nextLine().trim();
            System.out.println(mainmenu.passer(input));
        }
    }
}
