package com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

public class FoxA extends Mode {

    @Override
    public boolean insert(Animal animal) {

        return true;
    }

    int neighborCount()
    {
        return 0;
    }
    @Override
    public int scoring() {
        //loop throw all the fox in the array
        if (neighborCount()==5)
            count++;


        return count;
    }
}
