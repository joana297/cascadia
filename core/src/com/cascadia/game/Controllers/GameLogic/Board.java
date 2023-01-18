package com.cascadia.game.Controllers.GameLogic;

public class Board {
    private Startcard startcard;
    private Wildcard[][] wildcards;
    private Animal[][] animals;


    public Board(Startcard startcard)  {
        this.startcard = startcard;
        wildcards = new Wildcard[30][30];
        animals = new Animal[30][30];
        setStartcard(startcard);
    }

    private void setStartcard(Startcard startcard) {
        int x = 14;
        int y = 15;
        wildcards[x][y] = startcard.getWildcard(0);
        wildcards[x+1][y-1] = startcard.getWildcard(1);
        wildcards[x+1][y] = startcard.getWildcard(2);
    }

    /**
     * returns the Startcard of the Board
     * @return
     */
    public Startcard getStartcard() {
        return startcard;
    }

    /**
     * sets a Wildcard on the specified position[x][y] in the Wildcards[][]-Array of the Board
     * @param wildcard
     * @param posX
     * @param posY
     */
    public void setWildcard(Wildcard wildcard, int posX, int posY) {
        wildcards[posX][posY] = wildcard;
    }

    /**
     * returns the Wildcard (from the Wildcards[][]-Array) on the specified position[x][y]
     * @param posX
     * @param posY
     * @return
     */
    public Wildcard getWildcard(int posX, int posY) {
        return wildcards[posX][posY];
    }

    /**
     * sets an Animal on the specified position[x][y] in the Animals[][]-Array of the Board
     * @param animal
     * @param posX
     * @param posY
     */
    public void setAnimal(Animal animal, int posX, int posY) {
        animals[posX][posY] = animal;
    }

    /**
     * returns the Animal (from the Animals[][]-Array) on the specified position[x][y]
     * @param animal
     * @param posX
     * @param posY
     * @return
     */
    public Animal getAnimal(Animal animal, int posX, int posY) {
        return animals[posX][posY];
    }

    /**
     * returns all Wildcards on the Board ( returns the complete Wildcards[][]-Array)
     * @return
     */
    public Wildcard[][] getWildcards() {
        return wildcards;
    }

    /**
     * returns all Animals on the Board ( returns the complete Animals[][]-Array)
     * @return
     */
    public Animal[][] getAnimals(){
        return animals;
    }

}
