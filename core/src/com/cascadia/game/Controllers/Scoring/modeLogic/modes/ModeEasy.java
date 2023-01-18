package com.cascadia.game.Controllers.Scoring.modeLogic.modes;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Enum.AnimalsEnum;

public class ModeEasy extends Mode {
    int count;
    //TODO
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
        return 0;
    }

    @Override
    public int getBuzzardScore() {
        return 0;
    }

    @Override
    public int getDeerScore() {
        return 0;
    }

    @Override
    public int getFoxScore() {
        return 0;
    }

    @Override
    public int getSalmonScore() {
        return 0;
    }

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
    }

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

    int score(int x, int y, AnimalsEnum animalType) {
        if (animals[x][y] != null) {
            if (!animals[x][y].isCounted) {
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

    boolean checkIfNullOrHasNotSameAnimal(int x, int y, AnimalsEnum type) {

        if (animals[x][y] != null) {
            return (animals[x][y].getType() != type);

        }
        return true;

    }

    //TODO
    boolean checkUpRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);

    }

    //TODO
    boolean checkUpLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);

    }

    boolean checkLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);
    }

    //TODO
    boolean checkDownLeft(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);
    }

    //TODO
    boolean checkDownRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y, type) || checkIfNullOrHasNotSameAnimal(x, y + 1, type) || checkIfNullOrHasNotSameAnimal(x + 1, y, type);
    }

    boolean checkRight(int x, int y, AnimalsEnum type) {
        return checkIfNullOrHasNotSameAnimal(x - 1, y-1, type) || checkIfNullOrHasNotSameAnimal(x, y -1 , type) || checkIfNullOrHasNotSameAnimal(x + 1, y-1, type);

    }
}