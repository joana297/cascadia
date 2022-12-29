package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;


import java.io.File;
import java.util.ArrayList;
import java.util.EnumSet;

import static com.cascadia.game.GameViewClassesRelated.Animals.*;


public class WildcardList {
    private ArrayList<Wildcard> wildcards;

    private void setOneArea() {
//        Areas[] desert = {DESERT, DESERT, DESERT, DESERT, DESERT, DESERT};
//        Areas[] forest = {FOREST, FOREST, FOREST, FOREST, FOREST, FOREST};
//        Areas[] mountain = {MOUNTAIN, MOUNTAIN, MOUNTAIN, MOUNTAIN, MOUNTAIN, MOUNTAIN};
//        Areas[] river = {RIVER, RIVER, RIVER, RIVER, RIVER, RIVER};
//        Areas[] wetland = {WETLAND, WETLAND, WETLAND, WETLAND, WETLAND, WETLAND};
    }

    private void setTwoArea() {
//        Areas[] desertRiver = {DESERT, DESERT, DESERT, RIVER, RIVER, RIVER};
//        Areas[] desertWetland = {DESERT, DESERT, DESERT, WETLAND, WETLAND, WETLAND};
//        Areas[] forestDesert = {FOREST, FOREST, FOREST, DESERT, DESERT, DESERT};
//        Areas[] forestRiver = {FOREST, FOREST, FOREST, RIVER, RIVER, RIVER};
//        Areas[] forestWetland = {FOREST, FOREST, FOREST, WETLAND, WETLAND, WETLAND};
//        Areas[] mountainForest = {MOUNTAIN, MOUNTAIN, MOUNTAIN, FOREST, FOREST, FOREST};
//        Areas[] mountainDesert = {MOUNTAIN, MOUNTAIN, MOUNTAIN, DESERT, DESERT, DESERT};
//        Areas[] mountainWetland = {MOUNTAIN, MOUNTAIN, MOUNTAIN, WETLAND, WETLAND, WETLAND};
//        Areas[] riverMountain = {RIVER, RIVER, RIVER, MOUNTAIN, MOUNTAIN, MOUNTAIN};
//        Areas[] wetlandRiver = {WETLAND, WETLAND, WETLAND, RIVER, RIVER, RIVER};
    }

    private void setOneAnimal() {
        Animals[] bear = {BEAR};
        Animals[] buzzard = {BUZZARD};
        Animals[] deer = {DEER};
        Animals[] fox = {FOX};
        Animals[] salmon = {SALMON};
    }

    private void setTwoAnimal() {
        Animals[] bearBuzzard = {BEAR, BUZZARD};
        Animals[] bearDeer = {BEAR, DEER};
        Animals[] bearFox = {BEAR, FOX};
        Animals[] bearSalmon = {BEAR, SALMON};
        Animals[] buzzardDeer = {BUZZARD, DEER};
        Animals[] buzzardFox = {BUZZARD, FOX};
        Animals[] buzzardSalmon = {BUZZARD, SALMON};
        Animals[] deerFox = {DEER, FOX};
        Animals[] deerSalmon = {DEER, SALMON};
        Animals[] foxSalmon = {FOX, SALMON};
    }

    private void setThreeAnimals() {
        Animals[] bearBuzzardDeer = {BEAR, BUZZARD, DEER};
        Animals[] bearBuzzardFox = {BEAR, BUZZARD, FOX};
        Animals[] bearBuzzardSalmon = {BEAR, BUZZARD, SALMON};
        Animals[] bearDeerFox = {BEAR, DEER, FOX};
        Animals[] bearDeerSalmon = {BEAR, DEER, SALMON};
        Animals[] bearFoxSalmon = {BEAR, FOX, SALMON};
        Animals[] buzzardDeerFox = {BUZZARD, DEER, FOX};
        Animals[] buzzardDeerSalmon = {BUZZARD, DEER, SALMON};
        Animals[] buzzardFoxSalmon = {BUZZARD, FOX, SALMON};
        Animals[] deerFoxSalmon = {DEER, FOX, SALMON};
    }

    public WildcardList() {
        wildcards = new ArrayList<>();

        setOneArea();

        setTwoArea();

        setOneAnimal();
        setTwoAnimal();
        setThreeAnimals();

        setOneAreaWildCards();

        //TODO
        //Desert Cards

        // sort();

    }

    private void setOneAreaWildCards(){
        int id=1;
        for(Areas areas:Areas.values())
        {
            for(Animals animals:Animals.values()) {

                   if( new File("./WildCard/OneArea/"+areas+"/"+animals+".png").isFile()) {
                       wildcards.add(new Wildcard(id, areas, true, animals, true, new Texture("./WildCard/OneArea/" + areas + "/" + animals + ".png")));
                       id++;
                   }

            }
        }
    }


private void allWildCards(){
        //Dessert
//    wildcards.add(new Wildcard(1, Areas.DESERT, salmon, true, new Texture("WildCard/OneArea/tile11.png")));
//    wildcards.add(new Wildcard(2, desert, salmon, true, new Texture("tile14.png")));
//    wildcards.add(new Wildcard(3, desert, fox, true, new Texture("tile17.png")));
//    wildcards.add(new Wildcard(4, desert, deer, true, new Texture("tile61.png")));
//    wildcards.add(new Wildcard(5, desert, deer, true, new Texture("tile65.png")));

//        //Forest Cards
//        wildcards.add(new Wildcard(6, forest, deer, true, new Texture("tile6.png")));
//        wildcards.add(new Wildcard(7, forest, fox, true, new Texture("tile25.png")));
//        wildcards.add(new Wildcard(8, forest, fox, true, new Texture("tile41.png")));
//        wildcards.add(new Wildcard(9, forest, bear, true, new Texture("tile63.png")));
//        wildcards.add(new Wildcard(10, forest, bear, true, new Texture("tile85.png")));
//
//        //Mountain Cards
//        wildcards.add(new Wildcard(11, mountain, deer, true, new Texture("tile15.png")));
//        wildcards.add(new Wildcard(12, mountain, deer, true, new Texture("tile56.png")));
//        wildcards.add(new Wildcard(13, mountain, buzzard, true, new Texture("tile20.png")));
//        wildcards.add(new Wildcard(14, mountain, buzzard, true, new Texture("tile78.png")));
//        wildcards.add(new Wildcard(15, mountain, bear, true, new Texture("tile12.png")));
//
//        //River Cards
//        wildcards.add(new Wildcard(16, river, salmon, true, new Texture("tile34.png")));
//        wildcards.add(new Wildcard(17, river, buzzard, true, new Texture("tile67.png")));
//        wildcards.add(new Wildcard(18, river, buzzard, true, new Texture("tile74.png")));
//        wildcards.add(new Wildcard(19, river, bear, true, new Texture("tile1.png")));
//        wildcards.add(new Wildcard(20, river, bear, true, new Texture("tile60.png")));
//
//        //Wetland Cards
//        wildcards.add(new Wildcard(21, wetland, salmon, true, new Texture("tile23.png")));
//        wildcards.add(new Wildcard(22, wetland, salmon, true, new Texture("tile84.png")));
//        wildcards.add(new Wildcard(23, wetland, buzzard, true, new Texture("tile66.png")));
//        wildcards.add(new Wildcard(24, wetland, fox, true, new Texture("tile4.png")));
//        wildcards.add(new Wildcard(25, wetland, fox, true, new Texture("tile48.png")));
//
//        //Two Area Cards
//        wildcards.add(new Wildcard(26, desertRiver, bearFox, false, new Texture("tile80.png")));
//        wildcards.add(new Wildcard(27, desertRiver, buzzardDeer, false, new Texture("tile57.png")));
//        wildcards.add(new Wildcard(28, desertRiver, buzzardFox, false, new Texture("tile83.png")));
//        wildcards.add(new Wildcard(29, desertRiver, deerSalmon, false, new Texture("tile26.png")));
//        wildcards.add(new Wildcard(30, desertRiver, bearBuzzardFox, false, new Texture("tile32.png")));
//        wildcards.add(new Wildcard(31, desertRiver, bearFoxSalmon, false, new Texture("tile52.png")));
//
//        wildcards.add(new Wildcard(32, desertWetland, buzzardFox, false, new Texture("tile70.png")));
//        wildcards.add(new Wildcard(33, desertWetland, buzzardSalmon, false, new Texture("tile22.png")));
//        wildcards.add(new Wildcard(34, desertWetland, deerFox, false, new Texture("tile13.png")));
//        wildcards.add(new Wildcard(35, desertWetland, deerSalmon, false, new Texture("tile51.png")));
//        wildcards.add(new Wildcard(36, desertWetland, buzzardFoxSalmon, false, new Texture("tile40.png")));
//        wildcards.add(new Wildcard(37, desertWetland, deerFoxSalmon, false, new Texture("tile18.png")));
//
//        wildcards.add(new Wildcard(38, forestDesert, bearFox, false, new Texture("tile68.png")));
//        wildcards.add(new Wildcard(39, forestDesert, bearDeer, false, new Texture("tile9.png")));
//        wildcards.add(new Wildcard(40, forestDesert, deerFox, false, new Texture("tile54.png")));
//        wildcards.add(new Wildcard(41, forestDesert, deerSalmon, false, new Texture("tile46.png")));
//        wildcards.add(new Wildcard(42, forestDesert, foxSalmon, false, new Texture("tile3.png")));
//        wildcards.add(new Wildcard(43, forestDesert, deerFoxSalmon, false, new Texture("tile62.png")));
//
//        wildcards.add(new Wildcard(44, forestRiver, bearDeer, false, new Texture("tile5.png")));
//        wildcards.add(new Wildcard(45, forestRiver, bearFox, false, new Texture("tile30.png")));
//        wildcards.add(new Wildcard(46, forestRiver, bearSalmon, false, new Texture("tile71.png")));
//        wildcards.add(new Wildcard(47, forestRiver, buzzardDeer, false, new Texture("tile28.png")));
//        wildcards.add(new Wildcard(48, forestRiver, foxSalmon, false, new Texture("tile19.png")));
//        wildcards.add(new Wildcard(49, forestRiver, buzzardDeerFox, false, new Texture("tile2.png")));
//
//        wildcards.add(new Wildcard(50, forestWetland, bearFox, false, new Texture("tile33.png")));
//        wildcards.add(new Wildcard(51, forestWetland, bearSalmon, false, new Texture("tile76.png")));
//        wildcards.add(new Wildcard(52, forestWetland, buzzardDeer, false, new Texture("tile55.png")));
//        wildcards.add(new Wildcard(53, forestWetland, buzzardFox, false, new Texture("tile7.png")));
//        wildcards.add(new Wildcard(54, forestWetland, deerSalmon, false, new Texture("tile64.png")));
//        wildcards.add(new Wildcard(55, forestWetland, buzzardDeerSalmon, false, new Texture("tile44.png")));
//
//        wildcards.add(new Wildcard(56, mountainForest, bearBuzzard, false, new Texture("tile24.png")));
//        wildcards.add(new Wildcard(57, mountainForest, bearFox, false, new Texture("tile27.png")));
//        wildcards.add(new Wildcard(58, mountainForest, buzzardDeer, false, new Texture("tile38.png")));
//        wildcards.add(new Wildcard(59, mountainForest, deerFox, false, new Texture("tile37.png")));
//        wildcards.add(new Wildcard(60, mountainForest, bearBuzzardDeer, false, new Texture("tile49.png")));
//        wildcards.add(new Wildcard(61, mountainForest, bearDeerFox, false, new Texture("tile75.png")));
//
//        wildcards.add(new Wildcard(62, mountainDesert, bearSalmon, false, new Texture("tile59.png")));
//        wildcards.add(new Wildcard(63, mountainDesert, buzzardDeer, false, new Texture("tile79.png")));
//        wildcards.add(new Wildcard(64, mountainDesert, buzzardFox, false, new Texture("tile35.png")));
//        wildcards.add(new Wildcard(65, mountainDesert, deerSalmon, false, new Texture("tile77.png")));
//        wildcards.add(new Wildcard(66, mountainDesert, bearDeerFox, false, new Texture("tile31.png")));
//        wildcards.add(new Wildcard(67, mountainDesert, bearFoxSalmon, false, new Texture("tile39.png")));
//
//        wildcards.add(new Wildcard(68, mountainWetland, bearSalmon, false, new Texture("tile47.png")));
//        wildcards.add(new Wildcard(69, mountainWetland, buzzardDeer, false, new Texture("tile16.png")));
//        wildcards.add(new Wildcard(70, mountainWetland, buzzardSalmon, false, new Texture("tile36.png")));
//        wildcards.add(new Wildcard(71, mountainWetland, deerFox, false, new Texture("tile50.png")));
//        wildcards.add(new Wildcard(72, mountainWetland, bearBuzzardFox, false, new Texture("tile42.png")));
//        wildcards.add(new Wildcard(73, mountainWetland, bearDeerSalmon, false, new Texture("tile81.png")));
//
//        wildcards.add(new Wildcard(74, riverMountain, bearBuzzard, false, new Texture("tile8.png")));
//        wildcards.add(new Wildcard(75, riverMountain, bearDeer, false, new Texture("tile10.png")));
//        wildcards.add(new Wildcard(76, riverMountain, bearSalmon, false, new Texture("tile73.png")));
//        wildcards.add(new Wildcard(77, riverMountain, buzzardDeer, false, new Texture("tile43.png")));
//        wildcards.add(new Wildcard(78, riverMountain, buzzardSalmon, false, new Texture("tile82.png")));
//        wildcards.add(new Wildcard(79, riverMountain, bearBuzzardSalmon, false, new Texture("tile45.png")));
//
//        wildcards.add(new Wildcard(80, wetlandRiver, bearBuzzard, false, new Texture("tile29.png")));
//        wildcards.add(new Wildcard(81, wetlandRiver, bearSalmon, false, new Texture("tile21.png")));
//        wildcards.add(new Wildcard(82, wetlandRiver, buzzardSalmon, false, new Texture("tile69.png")));
//        wildcards.add(new Wildcard(83, wetlandRiver, buzzardFox, false, new Texture("tile72.png")));
//        wildcards.add(new Wildcard(84, wetlandRiver, foxSalmon, false, new Texture("tile58.png")));
   // wildcards.add(new Wildcard(85, wetlandRiver, bearBuzzardSalmon, false, new Texture("./WildCard/TwoAreas/WetlandRiver/tile53.png")));

}
    private void sort() {
        ArrayList<Wildcard> temp = new ArrayList<Wildcard>();
        for (int i = 0; i < wildcards.size(); i++) {
            int index = (int) ((wildcards.size() - 1) * Math.random());
            temp.add(i, temp.get(index));
        }
        wildcards = temp;
    }

    public Wildcard getWildcard() {
        //change the list and get the last wild card of the list
        return wildcards.remove(wildcards.size() - 1);
    }
}
