package com.cascadia.game.views;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.cascadia.game.GameViewClassesRelated.Animal;
import com.cascadia.game.GameViewClassesRelated.Board;
import com.cascadia.game.GameViewClassesRelated.Player;
import com.cascadia.game.GameViewClassesRelated.WildCard;

public class GameView extends View{
    Board mainBoard;
    Board[] boards=new Board[3];
    Player[] players=new Player[4];
    int rounds;
    WildCard[] wildCards=new WildCard[4];
    Animal[] animals=new Animal[4];
    int spike;
    //rules:Rule[5]

    GameView(){

    }
    @Override
    public Stage createView() {
        this.view=new Stage();
        return null;
    }
    private Player getPlayers(){
        return null;
    }
    //getMode():mode
    private boolean checkPop(){
        return true;
    }
    private void changeAnimals(Animal[] a)
    {
        a=new Animal[4];
    }
    private void setupTiles(){

    }
    public Player getCurrentPlayer()
    {
        return null;
    }
    private void switchBoards(){}
}
