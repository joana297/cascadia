package com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

public class BearA extends Mode {


int countBearNeighbors()
{
    return 0;
}

    @Override
    public boolean insert(Animal animal) {
        if (countBearNeighbors()<=1)
        {
            count++;
            return true;
        }
        return false;
    }

    @Override
    public int scoring() {

    switch (count/2)
    {
        case 1: return 4;
        case 2: return 11;
        case 3: return 19;
        case 4: return 27;

        default:return 0;
    }

    }
}
