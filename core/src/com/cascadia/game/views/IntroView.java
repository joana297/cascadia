package com.cascadia.game.views;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class IntroView extends View {


    IntroView() {
//on call class call the create view and initialize the introStage
    }

    @Override
    public Stage createView() {
        this.view=new Stage();
        return null;
    }
}
