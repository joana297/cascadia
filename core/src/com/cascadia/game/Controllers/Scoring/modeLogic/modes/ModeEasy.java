package com.cascadia.game.Controllers.Scoring.modeLogic.modes;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Enum.AnimalsEnum;

public class ModeEasy extends Mode {

    int posXNeighbor1 = -1;
    int posYNeighbor1 = -1;
    String neighbor1Orientation = "";
    int posXNeighbor2 = -1;
    int posYNeighbor2 = -1;
    String neighbor2Orientation = "";


    public ModeEasy(Animal[][] animals) {
        super(animals);
    }

    @Override
    public int getBearScore() {
        return getTotalAnimalScore(AnimalsEnum.BEAR);
    }

    @Override
    public int getBuzzardScore() {
        return getTotalAnimalScore(AnimalsEnum.BUZZARD);
    }

    @Override
    public int getDeerScore() {
        return getTotalAnimalScore(AnimalsEnum.DEER);
    }

    @Override
    public int getFoxScore() {
        return getTotalAnimalScore(AnimalsEnum.FOX);
    }

    @Override
    public int getSalmonScore() {
        return getTotalAnimalScore(AnimalsEnum.SALMON);
    }
//TODO
    public int getTotalAnimalScore(AnimalsEnum type) {
        int result = 0;
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                if (animals[i][j] != null)
                    result += getAnimalScore(i, j, type);
            }

        }
        return result;
    }

    /**
     * an a giver x and y of an animal and its type return the score
     *
     * @param x
     * @param y
     * @param animalType
     * @return
     */
    int getAnimalScore(int x, int y, AnimalsEnum animalType) {
        if ((animals[x][y] != null) && (0 <= x && x < 32) && (0 <= y && y < 32)) {
            if (!animals[x][y].isCounted) {
                animals[x][y].isCounted = true;
                int nbNeighbors = neighbors(x, y, animalType);
                if (nbNeighbors == 0) {
                    return 2;
                }
                if ((nbNeighbors == 1) && (!HasNeighbor(posXNeighbor1, posYNeighbor1, neighbor1Orientation, animalType))) {
                    return 5;
                }
                if ((nbNeighbors == 2) && (!HasNeighbor(posXNeighbor1, posYNeighbor1, neighbor1Orientation, animalType)) && (!HasNeighbor(posXNeighbor2, posYNeighbor2, neighbor2Orientation, animalType))) {
                    return 9;
                }
            }

        }
        return 0;
    }

    /**
     * if has neighbor set the neighbor positions and its orientation (depending on the animal that we want to score)
     *
     * @param x
     * @param y
     * @param orientation
     * @param nbNeighbors
     */
    void setNeighborPosition(int x, int y, String orientation, int nbNeighbors) {
        if (nbNeighbors == 0) {
            posXNeighbor1 = x;
            posYNeighbor1 = y;
            neighbor1Orientation = orientation;
        } else {
            posXNeighbor2 = x;
            posYNeighbor2 = y;
            neighbor2Orientation = orientation;
        }
        animals[x][y].isCounted = true;
    }

    /**
     * check if the animal that we want to score has neighbors
     * check the 6 neighbor if its has animal and the type of the animal is the same type as the animal that we want to score
     * save the position of the animal and its orientation and also set isCounted to true
     * and increase the neighbors number
     *
     * @param x
     * @param y
     * @param animalType
     * @return
     */
    int neighbors(int x, int y, AnimalsEnum animalType) {
        int nbNeighbors = 0;
        //up right
        if ((animals[x - 1][y - 1] != null) && (animals[x - 1][y - 1].getType() == animalType)) {

            setNeighborPosition(x - 1, y - 1, "up right", nbNeighbors);
            nbNeighbors++;
        }
        //up left
        if ((animals[x - 1][y] != null) && (animals[x - 1][y].getType() == animalType)) {
            setNeighborPosition(x - 1, y, "up left", nbNeighbors);
            nbNeighbors++;
        }
        //left
        if ((animals[x][y + 1] != null) && (animals[x][y + 1].getType() == animalType)) {
            setNeighborPosition(x, y + 1, "left", nbNeighbors);
            nbNeighbors++;
        }
        //down left
        if ((animals[x + 1][y] != null) && (animals[x + 1][y].getType() == animalType)) {
            setNeighborPosition(x + 1, y, "down left", nbNeighbors);
            nbNeighbors++;
        }
        //down right
        if ((animals[x + 1][y - 1] != null) && (animals[x + 1][y - 1].getType() == animalType)) {
            setNeighborPosition(x + 1, y - 1, "down right", nbNeighbors);
            nbNeighbors++;
        }
        //right
        if ((animals[x][y - 1] != null) && (animals[x][y - 1].getType() == animalType)) {
            setNeighborPosition(x, y - 1, "right", nbNeighbors);
            nbNeighbors++;
        }
        return nbNeighbors;

    }

    /**
     * Check if the neighbor has neighbor of the same animal
     *
     * @param posXNeighbor
     * @param posYNeighbor
     * @param neighborOrientation
     * @param animalType
     * @return
     */
    boolean HasNeighbor(int posXNeighbor, int posYNeighbor, String neighborOrientation, AnimalsEnum animalType) {
        switch (neighborOrientation) {
            case "up right":
                return checkUpRight(posXNeighbor, posYNeighbor, animalType);
            case "up left":
                return checkUpLeft(posXNeighbor, posYNeighbor, animalType);
            case "left":
                return checkLeft(posXNeighbor, posYNeighbor, animalType);
            case "down left":
                return checkDownLeft(posXNeighbor, posYNeighbor, animalType);
            case "down right":
                return checkDownRight(posXNeighbor, posYNeighbor, animalType);
            case "right":
                return checkRight(posXNeighbor, posYNeighbor, animalType);
        }
        return false;
    }

    /**
     * check if animal has the same type that we r searching
     * if null return true
     * if same animal return false and set isCounted to true
     * else return false
     *
     * @param x
     * @param y
     * @param type
     * @return
     */
    boolean checkIfNullOrHasNotSameAnimal(int x, int y, AnimalsEnum type) {


        if ((animals[x][y] != null) && (0 <= x && x < 32) && (0 <= y && y < 32)) {
            if (animals[x][y].getType() == type) {
                animals[x][y].isCounted = true;
                return true;
            } else
                return false;

        }
        return false;

    }

    /**
     * if any of the 3 other neightbor has the same animal return true
     *
     * @param x
     * @param y
     * @param type
     * @return
     */
    boolean checkUpRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x, y - 1, type) || checkIfNullOrHasNotSameAnimal(x - 1, y - 1, type) || checkIfNullOrHasNotSameAnimal(x - 1, y, type);

    }


    boolean checkUpLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y - 1, type) || checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type);

    }

    boolean checkLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);
    }


    boolean checkDownLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type) || checkIfNullOrHasNotSameAnimal(x + 1, y - 1, type);
    }


    boolean checkDownRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x, y - 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y - 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);
    }

    boolean checkRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y - 1, type) || checkIfNullOrHasNotSameAnimal(x, y - 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y - 1, type);

    }
}