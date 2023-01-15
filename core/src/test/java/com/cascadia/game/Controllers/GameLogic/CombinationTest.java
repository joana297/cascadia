package com.cascadia.game.Controllers.GameLogic;


import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class CombinationTest {
    @Test
    public void demoTestMethod() {
        Combination combination = new Combination(null, null);

        assertEquals(5, combination.sum(2, 3));
    }


}