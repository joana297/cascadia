package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Views.GameScreen;

public class MapTable extends Table {
    private MainGame mainGame;
    private Player player;
    private GameScreen gameScreen;
    private Stack[][] mapTiles;
    private boolean[][] wildcardOn;
    private boolean[][] animalOn;
    public int wildcardIndex = -1;
    public int animalIndex = wildcardIndex;
    private int[] lastPosition;


    public MapTable(MainGame mainGame, GameScreen gameScreen, Player player) {
        this.mainGame = mainGame;
        this.gameScreen = gameScreen;
        this.player = player;

        this.setClip(true);

        mapTiles = new Stack[30][30];
        wildcardOn = new boolean[30][30];
        animalOn = new boolean[30][30];

        this.setClip(true);

        int i = 0;
        while (i < 30) {
            this.add(createGroup(i, 30));
            this.row();
            this.add(createGroup(i+1, 29).padTop(-15).padBottom(-15));
            this.row();
            i += 2;
        }
        setStartcard(player.getBoard().getStartcard());

    }
    private HorizontalGroup createGroup(int row, int column) {
        HorizontalGroup group = new HorizontalGroup();
        for (int i = 0; i < column; i++) {
            mapTiles[row][i] = createTile();
            group.addActor(mapTiles[row][i]);
        }
        return group;
    }
    private Stack createTile() {
        Stack stack = new Stack();
        stack.setWidth(54);
        stack.setHeight(62);
        stack.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                int posX = getTilePosition(stack)[0];
                int posY = getTilePosition(stack)[1];
                //if position is allowed than ...
                System.out.println("Tile clicked " + posX + " " + posY);

                if (wildcardIndex >= 0 && wildcardOn[posX][posY]==false ) {
                    setWildcard(wildcardIndex, posX, posY);
                } else if (animalIndex >= 0 && wildcardOn[posX][posY]==true && animalOn[posX][posY]==false) {
                    setAnimal(animalIndex, posX, posY);
                } else if (wildcardIndex == -1 || animalIndex == -1) {
                    System.out.println("Nothing selected");
                }

            }
        });

        Image tile = new Image(new Texture("mapTile.png"));
        stack.add(tile);
        return stack;
    }
    private void setStartcard(Startcard startcard) {
        int x = 14;
        int y = 15;

        mapTiles[x][y].add(new Image(startcard.getWildcard(0).getImage()));
        wildcardOn[x][y] = true;
        mapTiles[x+1][y-1].add(new Image(startcard.getWildcard(1).getImage()));
        wildcardOn[x+1][y-1] = true;
        mapTiles[x+1][y].add(new Image(startcard.getWildcard(2).getImage()));
        wildcardOn[x+1][y] = true;
    }



    private void setWildcard(int index, int posX, int posY) {
        mapTiles[posX][posY].add(gameScreen.combinationTable.getWildcardImg(index));
        lastPosition = new int[]{posX, posY};
        gameScreen.combinationTable.setWildcardIsDisabled(true);
        gameScreen.boardTable.rotateButton.setDisabled(false);
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
    }

    public void setWildcardOnBoard() {
        int x = lastPosition[0];
        int y = lastPosition[1];
        player.getBoard().setWildcard(mainGame.getCombination().getWildcard(wildcardIndex), x, x);
        wildcardOn[x][y] = true;
    }

    public void rotate() {
        mainGame.getCombination().wildcards[wildcardIndex].rotate();
        int x = lastPosition[0];
        int y = lastPosition[1];
        mapTiles[x][y].getChild(1).setOrigin(27,31);
        mapTiles[x][y].getChild(1).rotateBy(-60);

        for (int i = 0; i < 6; i++) {
            System.out.println(mainGame.getCombination().wildcards[wildcardIndex].getAreas()[i]);
        }
    }
    private void setAnimal(int index, int posX, int posY) {
        mapTiles[posX][posY].add(gameScreen.combinationTable.getAnimalImg(index));
        lastPosition = new int[]{posX, posY};
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
    }

    public void setAnimalOnBoard() {
        int x = lastPosition[0];
        int y = lastPosition[1];
        player.getBoard().setAnimal(mainGame.getCombination().getAnimal(animalIndex), x, x);
        animalOn[x][y] = true;
    }


    public Player getPlayer() {
        return player;
    }

    private int[] getTilePosition(Stack tile) {
        int[] position = new int[2];
        for (int x = 0; x < 30; x++) {
            for (int y = 0; y < 30; y++) {
                if (tile == mapTiles[x][y]) {
                    position[0] = x;
                    position[1] = y;
                    System.out.println("Tile Index: " + x + " " + y);
                }
            }
        }
        return position;
    }

}
