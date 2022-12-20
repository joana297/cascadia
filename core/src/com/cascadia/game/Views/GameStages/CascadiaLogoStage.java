package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class CascadiaLogoStage {
    Cascadia cascadia;
    public Stage stage=new Stage(new ScreenViewport());
    Image logo;

    public CascadiaLogoStage(Cascadia cascadia)
    {
        this.cascadia=cascadia;
        logo=new Image(cascadia.cascadiaLogo);
        logo.setSize(100,100);
        stage.addActor(logo);
        stage.getRoot().setPosition(150,cascadia.CANVAS_HEIGHT-150);
    }
}
