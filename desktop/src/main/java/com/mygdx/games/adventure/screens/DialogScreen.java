package com.mygdx.games.adventure.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

/**
 * Écran de dialogue graphique pour AI Dungeon Adventure.
 * Affiche un arrière-plan, un texte de narration et des choix interactifs sous forme de boutons.
 */
public class DialogScreen implements Screen {

    private final SpriteBatch batch;
    private final Stage stage;
    private final Skin skin;
    private final BitmapFont font;
    
    private Texture backgroundTexture;
    private String currentStoryText;
    private String[] choices;
    private int currentChoiceIndex;
    
    // Exemple de données de dialogue (peut être chargé depuis une API ou un fichier JSON)
    private final String[] storyTexts = {
        "Tu te réveilles dans une forêt sombre. Le soleil ne perce pas à travers les arbres.",
        "Un loup hurle au loin. Que fais-tu ?",
        "Tu trouves une épée rouillée par terre. Elle semble ancienne...",
        "Tu décides de suivre le loup. Après quelques minutes, tu arrives devant une cabane en bois."
    };
    
    private final String[][] storyChoices = {
        {"Explorer la forêt", "Chercher de la nourriture"},
        {"Attaquer le loup", "Fuir", "Suivre le loup"},
        {"Prendre l'épée", "Laisser l'épée"},
        {"Entrer dans la cabane", "Attendre dehors"}
    };
    
    public DialogScreen() {
        this.batch = new SpriteBatch();
        this.stage = new Stage(new ScreenViewport());
        this.skin = new Skin(Gdx.files.internal("assets/skins/default/uiskin.json"));
        this.font = new BitmapFont(Gdx.files.internal("assets/fonts/medieval.fnt"));
        
        this.backgroundTexture = new Texture(Gdx.files.internal("assets/images/backgrounds/forest_dark.png"));
        this.currentStoryText = storyTexts[0];
        this.choices = storyChoices[0];
        this.currentChoiceIndex = 0;
        
        Gdx.input.setInputProcessor(stage);
        setupUI();
    }

    private void setupUI() {
        Table table = new Table();
        table.setFillParent(true);
        table.center().pad(20);
        
        // Texte de narration
        TextButton storyTextButton = new TextButton(currentStoryText, skin);
        storyTextButton.setDisabled(true);
        storyTextButton.getLabel().setWrap(true);
        storyTextButton.setWidth(Gdx.graphics.getWidth() * 0.8f);
        
        // Boutons de choix
        TextButton[] choiceButtons = new TextButton[choices.length];
        for (int i = 0; i < choices.length; i++) {
            final int index = i;
            choiceButtons[i] = new TextButton(choices[i], skin);
            choiceButtons[i].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    handleChoice(index);
                }
            });
        }
        
        // Disposition
        table.add(storyTextButton).width(Gdx.graphics.getWidth() * 0.8f).padBottom(30).row();
        for (TextButton button : choiceButtons) {
            table.add(button).width(Gdx.graphics.getWidth() * 0.6f).padBottom(10).row();
        }
        
        stage.addActor(table);
    }

    private void handleChoice(int choiceIndex) {
        // Logique pour avancer dans l'histoire en fonction du choix
        if (currentChoiceIndex < storyTexts.length - 1) {
            currentChoiceIndex++;
            currentStoryText = storyTexts[currentChoiceIndex];
            choices = storyChoices[currentChoiceIndex];
        } else {
            currentStoryText = "Fin de l'histoire pour l'instant.";
            choices = new String[]{"Recommencer"};
        }
        
        // Mettre à jour l'UI
        stage.clear();
        setupUI();
    }

    @Override
    public void show() {
        // Initialisation
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        batch.begin();
        batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.end();
        
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        batch.dispose();
        stage.dispose();
        backgroundTexture.dispose();
        skin.dispose();
        font.dispose();
    }
}