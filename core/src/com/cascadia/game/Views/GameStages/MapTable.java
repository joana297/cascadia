package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Views.GameScreen;

import java.util.ArrayList;

public class MapTable extends Table {
    private MainGame mainGame;
    private Player player;
    private GameScreen gameScreen;
    private Stack[][] mapTiles;
    private boolean[][] allowedTiles;
    private boolean[][] wildcardOn;
    private boolean[][] animalOn;
    public int wildcardIndex = -1;
    public int animalIndex = wildcardIndex;
    public Image currentWildcard;
    public Image currentAnimal;
    private int[] lastPosition;

    public MapTable(MainGame mainGame, GameScreen gameScreen, Player player) {
        this.mainGame = mainGame;
        this.gameScreen = gameScreen;
        this.player = player;

        this.setClip(true);

        mapTiles = new Stack[30][30];
        allowedTiles = new boolean[30][30];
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
        Image tile = new Image(new Texture("mapTile.png"));
        Image overlay = new Image(new Texture("Map/mapTileOverlay.png"));
        overlay.setVisible(false);
        stack.add(tile);
        stack.add(overlay);
        stack.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                int posX = getTilePosition(stack)[0];
                int posY = getTilePosition(stack)[1];
                System.out.println("Tile clicked " + posX + " " + posY);

                if (currentWildcard == null && wildcardIndex >= 0 && !wildcardOn[posX][posY] && allowedTiles[posX][posY]) {
                    currentWildcard = gameScreen.combinationTable.getWildcardImg(wildcardIndex);
                    setWildcard(currentWildcard, posX, posY);
                    gameScreen.gameplayButtonTable.removeAnimalsButton.setDisabled(true);
                    System.out.println("Wildcard placed");

                } else if (currentWildcard != null && wildcardIndex >= 0 && !wildcardOn[posX][posY] && allowedTiles[posX][posY]) {
                    setWildcard(currentWildcard, posX, posY);

                } else if (currentAnimal == null && wildcardIndex == -1 && animalIndex >= 0 && wildcardOn[posX][posY] && !animalOn[posX][posY]) {
                    AnimalsEnum[] animals = player.getBoard().getWildcard(posX, posY).getAnimals();
                    for (AnimalsEnum a : animals) {
                        if (mainGame.getCombination().getAnimalType(animalIndex) == a) {
                            currentAnimal = gameScreen.combinationTable.getAnimalImg(animalIndex);
                            setAnimal(currentAnimal, posX, posY);
                            gameScreen.boardTable.disposeAnimalButton.setVisible(false);
                            System.out.println("set Animal");
                        }
                    }
                } else if (currentAnimal != null && wildcardIndex == -1 && animalIndex >= 0 && wildcardOn[posX][posY] && !animalOn[posX][posY]) {
                    AnimalsEnum[] animals = player.getBoard().getWildcard(posX, posY).getAnimals();
                    for (AnimalsEnum a : animals) {
                        if (mainGame.getCombination().getAnimalType(animalIndex) == a) {
                            setAnimal(currentAnimal, posX, posY);
                            gameScreen.boardTable.disposeAnimalButton.setVisible(false);
                            System.out.println("set Animal");
                        }
                    }
                } else if (wildcardIndex == -1 && animalIndex == -1) {
                    System.out.println("Nothing selected");
                } else {
                    System.out.println("do sth else");
                }
            }
        });


        return stack;
    }


    private void setStartcard(Startcard startcard) {
        int x = 14;
        int y = 15;

        mapTiles[x][y].add(new Image(startcard.getWildcard(0).getImage()));
        wildcardOn[x][y] = true;
        setAllowedTiles(x, y);
        mapTiles[x+1][y-1].add(new Image(startcard.getWildcard(1).getImage()));
        wildcardOn[x+1][y-1] = true;
        setAllowedTiles(x+1, y-1);
        mapTiles[x+1][y].add(new Image(startcard.getWildcard(2).getImage()));
        wildcardOn[x+1][y] = true;
        setAllowedTiles(x+1, y);
    }

    //14,15

    public void setAllowedTiles(int x, int y) {
        allowedTiles[x][y] = false;

        if ((x%2==0) && !wildcardOn[x + 1][y - 1]) {
            allowedTiles[x+1][y-1] = true;
        }
        if (!wildcardOn[x][y - 1]) {
            allowedTiles[x][y-1] = true;
        }
        if ((x%2==0) && !wildcardOn[x - 1][y - 1]) {
            allowedTiles[x-1][y-1] = true;
        }
        if (!wildcardOn[x - 1][y]) {
            allowedTiles[x-1][y] = true;
        }
        if ((x%2!=0) && !wildcardOn[x - 1][y + 1]) {
            allowedTiles[x-1][y+1] = true;
        }
        if (!wildcardOn[x][y + 1]) {
            allowedTiles[x][y+1] = true;
        }
        if ((x%2!=0) && !wildcardOn[x + 1][y + 1]) {
            allowedTiles[x+1][y+1] = true;
        }
        if (!wildcardOn[x + 1][y]) {
            allowedTiles[x+1][y] = true;
        }

    }

    public void allowedTilesVisible(boolean isVisible) {
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                if (allowedTiles[i][j]) {
                    mapTiles[i][j].getChild(1).setVisible(isVisible);
                }
            }
        }
    }

    private void setWildcard(Image img, int posX, int posY) {
        mapTiles[posX][posY].add(img);
        lastPosition = new int[]{posX, posY};
        gameScreen.combinationTable.setWildcardIsDisabled(true);
        gameScreen.boardTable.rotateButton.setDisabled(false);
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
    }

    public void setWildcardOnBoard() {
        int x = lastPosition[0];
        int y = lastPosition[1];
        player.getBoard().setWildcard(mainGame.getCombination().getWildcard(wildcardIndex), x, y);
        wildcardOn[x][y] = true;
        setAllowedTiles(x, y);
    }

    public void rotate() {
        mainGame.getCombination().wildcards[wildcardIndex].rotate();
        int x = lastPosition[0];
        int y = lastPosition[1];
        mapTiles[x][y].getChild(2).setOrigin(27,31);
        mapTiles[x][y].getChild(2).rotateBy(-60);
    }
    private void setAnimal(Image img, int posX, int posY) {
        mapTiles[posX][posY].add(img);
        lastPosition = new int[]{posX, posY};
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
    }

    public void setAnimalOnBoard() {
        int x = lastPosition[0];
        int y = lastPosition[1];
        Animal animal = mainGame.getCombination().getAnimal(animalIndex);
        player.getBoard().setAnimal(animal, x, y);
        animalOn[x][y] = true;
        Wildcard wildcard = player.getBoard().getWildcard(x,y);
        wildcard.setAnimalOn(animal);
        if (wildcard.hasSpike()) {
            mainGame.subSpike();
            player.addSpike();
        }
        gameScreen.gameplayButtonTable.useSpikeButton.setText("Use spike: " + mainGame.getCurrentPlayer().getSpikes());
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
                }
            }
        }
        return position;
    }

}
