package com.mygdx.games.adventure;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;

/**
 * Classe principale pour la version graphique (Desktop) du jeu AI Dungeon Adventure.
 * Ce fichier est un point de départ pour intégrer libGDX et adapter l'interface textuelle en graphique.
 */
public class MainDesktop extends ApplicationAdapter {
    private SpriteBatch spriteBatch;
    private Texture backgroundTexture;
    private BitmapFont font;
    private Texture buttonTexture;
    
    @Override
    public void create() {
        // Initialiser le SpriteBatch pour le rendu
        spriteBatch = new SpriteBatch();
        
        // Charger les assets (exemple)
        backgroundTexture = new Texture(Gdx.files.internal("assets/images/backgrounds/forest.png"));
        font = new BitmapFont(Gdx.files.internal("assets/fonts/medieval.fnt"));
        buttonTexture = new Texture(Gdx.files.internal("assets/images/ui/button.png"));
    }
    
    @Override
    public void render() {
        // Effacer l'écran
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        // Dessiner l'arrière-plan
        spriteBatch.begin();
        spriteBatch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        
        // Dessiner le texte (exemple)
        font.draw(spriteBatch, "Bienvenue dans AI Dungeon Adventure !", 100, 400);
        font.draw(spriteBatch, "Que veux-tu faire ?", 100, 350);
        
        // Dessiner un bouton d'exemple
        spriteBatch.draw(buttonTexture, 100, 200, 200, 50);
        font.draw(spriteBatch, "Explorer la forêt", 120, 230);
        
        spriteBatch.end();
        
        // Gérer les clics sur le bouton
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3();
            touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            
            // Convertir les coordonnées de l'écran en coordonnées du monde
            touchPos = spriteBatch.getProjectionMatrix().unproject(touchPos);
            
            // Vérifier si le clic est sur le bouton
            if (touchPos.x >= 100 && touchPos.x <= 300 && touchPos.y >= 200 && touchPos.y <= 250) {
                System.out.println("Bouton 'Explorer la forêt' cliqué !");
                // Ici, tu peux appeler la logique pour générer une nouvelle histoire
                // generateNewStory("Explorer la forêt");
            }
        }
    }
    
    @Override
    public void dispose() {
        // Libérer les ressources
        spriteBatch.dispose();
        backgroundTexture.dispose();
        font.dispose();
        buttonTexture.dispose();
    }
}
