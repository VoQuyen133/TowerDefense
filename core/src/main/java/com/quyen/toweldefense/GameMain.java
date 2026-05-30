package com.quyen.toweldefense;

import com.badlogic.gdx.Game;
import com.quyen.toweldefense.screens.GameScreen;

public class GameMain extends Game {

    @Override
    public void create() {
        setScreen(new GameScreen());
    }
}
