package com.cascadia.game.Controllers.GameLogic;

import static org.junit.jupiter.api.Assertions.*;import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import org.junit.jupiter.api.Test;
import com.cascadia.game.Controllers.GameLogic.Combination;
import com.cascadia.game.Controllers.GameLogic.WildcardList;
import com.cascadia.game.Controllers.GameLogic.Bag;
import com.cascadia.game.Enum.AnimalsEnum;

public class CombinationTest {
    WildcardList wildcardList = new WildcardList();
    Bag bag = new Bag(20);
    Combination combination = new Combination(wildcardList, bag);

    @Test
    public void testSum() {
        int result = combination.sum(2, 3);
        assertEquals(5, result);
    }

    @Test
    void testRefill() {
        combination.refill();
        assertNotNull(combination.wildcards[0]);
        assertNotNull(combination.animals[0]);
    }

    @Test
    void testCheckOverPopulation() {
        combination.animals = new Animal[] {

                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png")))
        };
        combination.isOverPop();
        assertTrue(combination.isOverPop());
        combination.animals = new Animal[] {
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.FOX,new Texture(Gdx.files.external("Animal/BEAR/tile.png")))
        };
        combination.isOverPop();
        assertFalse(combination.isOverPop());
    }

    @Test
    void testRemoveAnimals() {
        combination.animals = new Animal[] {
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png"))),
                new Animal(AnimalsEnum.BEAR,new Texture(Gdx.files.external("Animal/BEAR/tile.png")))
        };
        combination.setIndexSameAnimals(new int[] {0, 1, 2, 3});
        combination.removeAnimals();
        assertEquals(combination.isOverPop(), true);
        /*assertFalse(combination.isOverPop());
        assertNotEquals(AnimalsEnum.BEAR, combination.animals[0].getType());*/
    }
}
