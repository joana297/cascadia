package com.cascadia.game.Controllers.Scoring.modeLogic.modes;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.Mode;

public class ModeEasy extends Mode {
    public ModeEasy(Animal[][] animals){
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




//    Animal[][] animals;
//
//
//
//    public int Score() {
//        switch (getScore(14, 15)) {
//            case 0:
//                return 1;
//            case 1:
//                return 5;
//            case 2:
//                return 9;
//            default:
//                return 0;
//
//        }
//    }
//
//   int getScore(int x,int y)
//   {
//       if(animals[x][y]!=null)
//       {
////           switch (countNeighborsNotNull(x,y))
////           {
////               case 0:return 0;
////               case 1:
////               case 2:
////               default:return -1;
//
//         //  }
//
//
//       }
//
//       return 0;
//   }
//
//   int countNeighborsNotNull(int x,int y,Animal animal)
//   {
////       int count =0;
////       if(animals[x-1][y-1]==null) {count++; animal=}
////              if (animals[x-1][y]==null) {count++; animal=}
////              if (animals[x][y+1]==null) {count++; animal=}
////             if  (animals[x+1][y]==null) {count++; animal=}
////             if  (animals[x+1][y-1]==null) {count++; animal=}
////             if  (animals[x][y-1]==null) {count++; animal=}
////             return count;
//   }

}
