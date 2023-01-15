package com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

public class SalmonA extends Mode {

    int salmonNeighbor()
    {
        return 0;
    }
    @Override
    public boolean insert(Animal animal) {
        if (salmonNeighbor()<=2)
        {
            return true;
        }
        return false;
    }

    @Override
    public int scoring() {
        switch (count) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 7;
            case 4:
                return 11;
            case 5:
                return 15;
            case 6:
                return 20;
            default:
                return 26;

        }
    }
}
