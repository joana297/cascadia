package com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

public class HawkA extends Mode {
    boolean hasHawkNeighbor()
    {
        return false;
    }
    @Override
    public boolean insert(Animal animal) {
        if (!hasHawkNeighbor())
        {
            count++;
            return true;
        }
        return false;
    }

    @Override
    public int scoring() {
        switch (count)
        {
            case 1: return 2;
            case 2: return 5;
            case 3: return 8;
            case 4: return 11;
            case 5: return 14;
            case 6: return 18;
            case 7: return 22;

            default:return 26;
        }
    }
}
