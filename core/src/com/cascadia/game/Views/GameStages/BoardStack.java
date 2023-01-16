package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Views.GameScreen;

public class BoardStack extends Stack {

    private MainGame mainGame;
    private GameScreen gameScreen;
    private Player player;
    private Stack[][] mapTiles;
    private boolean[][] wildcardOn;
    private boolean[][] animalOn;


    public BoardStack(Cascadia cascadia, GameScreen gameScreen, Player player) {
        this.mainGame = cascadia.getMainGame();
        this.gameScreen = gameScreen;
        this.player = player;
        mapTiles = new Stack[30][30];
        wildcardOn = new boolean[30][30];
        animalOn = new boolean[30][30];

        this.addActor(createBoard());
        this.add(createOverlay(player));
    }
    private Table createBoard() {
        Table mapTable = new Table();
        mapTable.setClip(true);

        int i = 0;
        while (i < 30) {
            mapTable.add(createGroup(i, 30));
            mapTable.row();
            mapTable.add(createGroup(i+1, 29).padTop(-15).padBottom(-15));
            mapTable.row();
            i += 2;
        }
        setStartcard(player.getBoard().getStartcard());
        return mapTable;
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
                int wildcardIndex = gameScreen.combinationTable.getWildcardIndex();
                int animalIndex = gameScreen.combinationTable.getAnimalIndex();
                int posX = getTilePosition(stack)[0];
                int posY = getTilePosition(stack)[1];
                System.out.println("Tile clicked " + posX + " " + posY);


                if (wildcardIndex >= 0 && wildcardOn[posX][posY]==false ) { //ToDo: function to proof if position is neighbour to the placed ones
                    setWildcard(wildcardIndex, posX, posY);
                    gameScreen.combinationTable.setWildcardIndex(-1);
                    gameScreen.combinationTable.setWildcardIsDisabled(true);
                    gameScreen.combinationTable.setAnimalDisabled(false);
                } else if (animalIndex >= 0 && wildcardOn[posX][posY]==true && animalOn[posX][posY]==false) {
                    setAnimal(animalIndex, posX, posY);
                    gameScreen.gameplayButtonTable.nextPlayerButton.setDisabled(false);
                    gameScreen.combinationTable.setAnimalIndex(-1);
                    gameScreen.combinationTable.setAnimalDisabled(true);
                } else if (wildcardIndex == -1 || animalIndex == -1) {
                    System.out.println("Nothing selected");
                }

            }
        });

        Image tile = new Image(new Texture("mapTile.png"));
        stack.add(tile);
        return stack;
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
    private void setStartcard(Startcard startcard) {
        int x = 14;
        int y = 15;

        mapTiles[x][y].add(new Image(startcard.getWildcard(0).getImage()));
        wildcardOn[x][y] = true;
        mapTiles[x+1][y-1].add(new Image(startcard.getWildcard(1).getImage()));
        wildcardOn[x+1][y-1] = true;
        mapTiles[x+1][y].add(new Image(startcard.getWildcard(2).getImage()));
        wildcardOn[x+1][y-1] = true;
    }
    private void setWildcard(int index, int posX, int posY) {
        mapTiles[posX][posY].add(gameScreen.combinationTable.getWildcardImg(index));
        player.getBoard().setWildcard(mainGame.getCombination().getWildcard(index), posX, posY);
        wildcardOn[posX][posY] = true;
        gameScreen.combinationTable.setWildcardIsDisabled(true);
        gameScreen.combinationTable.setAnimalDisabled(false);
    }
    private void setAnimal(int index, int posX, int posY) {
        mapTiles[posX][posY].add(gameScreen.combinationTable.getAnimalImg(index));
        player.getBoard().setAnimal(mainGame.getCombination().getAnimal(index), posX, posY);
        animalOn[posX][posY] = true;
        gameScreen.combinationTable.setAnimalDisabled(true);
    }


    private Table createOverlay(Player player) {
        Table overlayTable = new Table();
        overlayTable.align(Align.topLeft);

        Label nameLabel = new Label(player.getName(), gameScreen.getSkin(), "title", Color.WHITE);
        Label roundLabel = new Label("Rounds left: " + player.getRoundsLeft(), gameScreen.getSkin(), "font", Color.WHITE);
        TextButton rotateButton = new TextButton("Rotate", gameScreen.getSkin());
        rotateButton.setDisabled(true);
        rotateButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Rotate clicked");
            }
        });


        TextButton confirmButton = new TextButton("Confirm", gameScreen.getSkin());
        confirmButton.setDisabled(true);
        confirmButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Tile confirmed");
            }
        });

        if (player == mainGame.getCurrentPlayer()) {
            overlayTable.add(nameLabel);
            overlayTable.add(roundLabel).padLeft(50);
            overlayTable.row();
            overlayTable.add(rotateButton).left();
            overlayTable.row();
            overlayTable.add(confirmButton).left();
        } else {
            overlayTable.add(nameLabel);
        }
        return overlayTable;
    }

}
