package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Views.GameScreen;

public class MapTable extends Table {
    private MainGame mainGame;
    private Player player;
    private GameScreen gameScreen;
    private final int rows;
    private final int columns;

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
        rows = player.getBoard().getWildcards().length;
        columns = player.getBoard().getWildcards()[0].length;

        this.setClip(true);

        mapTiles = new Stack[rows][columns];
        allowedTiles = new boolean[rows][columns];
        wildcardOn = new boolean[rows][columns];
        animalOn = new boolean[rows][columns];

        this.setClip(true);
        createMap();
        setStartcard(player.getBoard().getStartcard());
    }

    /**
     * creates the Map with rows and columns of the Board
     */
    private void createMap() {
        int i = 0;
        while (i < rows) {
            this.add(createGroup(i, columns));
            this.row();
            this.add(createGroup(i+1, columns-1).padTop(-15).padBottom(-15));
            this.row();
            i += 2;
        }
    }

    /**
     * creates a horizontal group of hexagonal map tiles and adds them to the mapTiles-Array
     * @param row
     * @param column
     * @return
     */
    private HorizontalGroup createGroup(int row, int column) {
        HorizontalGroup group = new HorizontalGroup();
        for (int i = 0; i < column; i++) {
            mapTiles[row][i] = createTile();
            group.addActor(mapTiles[row][i]);
        }
        return group;
    }

    /**
     * creates one hexagonal Map tile as a stack with click events
     * @return
     */
    private Stack createTile() {
        Stack stack = new Stack();
        stack.setWidth(54);
        stack.setHeight(62);
        Image tile = new Image(new Texture("mapTile.png"));
        Image overlay = new Image(new Texture("Map/mapTileOverlay.png"));
        overlay.setVisible(false);
        stack.add(tile);
        stack.add(overlay);

        stack.addListener(createListener(stack));

        return stack;
    }

    /**
     * creates the ClickListener for the Stacks (= Tiles) on the Map
     * @param stack
     * @return
     */
    private ClickListener createListener(Stack stack) {
        ClickListener listener = new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                int posX = getTilePosition(stack)[0];
                int posY = getTilePosition(stack)[1];

                //sets the Wildcard on the Map the first time
                if (wildcardIndex >= 0 && currentWildcard == null && !wildcardOn[posX][posY] && allowedTiles[posX][posY]) {
                    currentWildcard = gameScreen.combinationTable.getWildcardImg(wildcardIndex);
                    setWildcardOnMap(currentWildcard, posX, posY);
                }

                //changes the position of an already placed (but not confirmed) Wildcard on the Map
                else if (currentWildcard != null && wildcardIndex >= 0 && !wildcardOn[posX][posY] && allowedTiles[posX][posY]) {
                    setWildcardOnMap(currentWildcard, posX, posY);
                }

                //sets the Animal on the Map the first time
                else if (wildcardIndex == -1 && animalIndex >= 0 && currentAnimal == null && wildcardOn[posX][posY] && !animalOn[posX][posY]) {
                    if (checkAllowedAnimals(posX, posY)) {
                        currentAnimal = gameScreen.combinationTable.getAnimalImg(animalIndex);
                        setAnimalOnMap(currentAnimal, posX, posY);
                    }
                }
                //changes the position of an already placed (but not confirmed) Animal on the Map
                else if (wildcardIndex == -1 && animalIndex >= 0 && currentAnimal != null && wildcardOn[posX][posY] && !animalOn[posX][posY]) {
                    if (checkAllowedAnimals(posX, posY)) {
                        setAnimalOnMap(currentAnimal, posX, posY);
                    }
                }
            }
        };
        return listener;
    }

    /**
     * returns true if the selected Animal is allowed to place on the Wildcard
     * @param posX
     * @param posY
     * @return
     */
    private boolean checkAllowedAnimals(int posX, int posY) {
        boolean b = false;
        AnimalsEnum[] animals = player.getBoard().getWildcard(posX, posY).getAnimals();
        for (AnimalsEnum a : animals) {
            if (mainGame.getCombination().getAnimalType(animalIndex) == a) {
                b = true;
            }
        }
        return b;
    }


    /**
     * sets the Startcard Images on the Board (the first tile is on position [14,15]
     * @param startcard
     */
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

    /**
     * checks neighbours on the position [x,y] of the map, sets the allowedTiles-Array on this position to false
     * and sets all neighbour positions (with no wildcards on) to true
     * @param x
     * @param y
     */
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

    /**
     * sets if the allowed Tiles are visible on the Map
     * @param isVisible
     */
    public void allowedTilesVisible(boolean isVisible) {
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                if (allowedTiles[i][j]) {
                    mapTiles[i][j].getChild(1).setVisible(isVisible);
                }
            }
        }
    }

    /**
     * sets the image of a Wildcard to the mapTiles-Array on the specified position
     * @param img
     * @param posX
     * @param posY
     */
    private void setWildcardOnMap(Image img, int posX, int posY) {
        //Game Logic
        mapTiles[posX][posY].add(img);
        lastPosition = new int[]{posX, posY};

        //Screen Functions
        gameScreen.combinationTable.wildcardIsDisabled = true;
        gameScreen.boardTable.rotateButton.setDisabled(false);
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
        gameScreen.gameplayButtonTable.useSpikeButton.setDisabled(true);
        gameScreen.gameplayButtonTable.removeAnimalsButton.setDisabled(true);
    }

    /**
     * sets the Wildcard to the wildcards-Array of the Board on the last position that was clicked on the map
     */
    public void setWildcardOnBoard() {
        //Game Logic
        int x = lastPosition[0];
        int y = lastPosition[1];
        player.getBoard().setWildcard(mainGame.getCombination().getWildcard(wildcardIndex), x, y);
        wildcardOn[x][y] = true;
        setAllowedTiles(x, y);

        //Screen Functions
        gameScreen.combinationTable.wildcardIndex = -1;
        wildcardIndex = -1;
        currentWildcard = null;
        allowedTilesVisible(false);
        gameScreen.boardTable.rotateButton.setDisabled(true);
        gameScreen.boardTable.confirmButton.setDisabled(true);
        gameScreen.boardTable.disposeAnimalButton.setVisible(true);
    }

    /**
     * calls rotate-function on the selected Wildcard (still in Combination) and rotates the Image on the Map
     */
    public void rotate() {
        mainGame.getCombination().wildcards[wildcardIndex].rotate();
        int x = lastPosition[0];
        int y = lastPosition[1];
        mapTiles[x][y].getChild(2).setOrigin(27,31);
        mapTiles[x][y].getChild(2).rotateBy(-60);
    }

    /**
     * sets the image of an Animal to the mapTiles-Array on the specified position
     * @param img
     * @param posX
     * @param posY
     */
    private void setAnimalOnMap(Image img, int posX, int posY) {
        //Game Logic
        mapTiles[posX][posY].add(img);
        lastPosition = new int[]{posX, posY};

        //Screen Function
        gameScreen.boardTable.confirmButton.setDisabled(false);
        gameScreen.gameplayButtonTable.undoButton.setDisabled(false);
        gameScreen.boardTable.disposeAnimalButton.setVisible(false);
    }

    /**
     * sets the Animal to the animals-Array of the Board on the last position that was clicked on the map
     */
    public void setAnimalOnBoard() {
        //Game Logic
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

        //Screen Functions
        gameScreen.gameplayButtonTable.useSpikeButton.setText(String.valueOf(mainGame.getCurrentPlayer().getSpikes()));
        currentAnimal = null;
        animalIndex = -1;
        gameScreen.combinationTable.animalIndex = -1;
        gameScreen.boardTable.confirmButton.setDisabled(true);
        gameScreen.boardTable.disposeAnimalButton.setVisible(false);
        gameScreen.gameplayButtonTable.nextPlayerButton.setDisabled(false);
    }

    /**
     * returns an int-Array with int[0] is the x-position and int[1] is the y-position of the Tile on the Map
     * @param tile
     * @return
     */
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

    public Player getPlayer() {
        return player;
    }
}
