# AI Dungeon Adventure - Template libGDX

Ce dépôt contient un **template de base** pour intégrer une version graphique (mode hybride) de **AI Dungeon Adventure** utilisant **libGDX**. Ce template est conçu pour être **léger**, **multiplateforme** (Android, Windows, etc.) et **facile à étendre**.

---

## 📁 Structure du Projet

```
AI-Dungeon-Adventure-libgdx/
├── android/          # Module Android (version mobile actuelle)
│   ├── src/
│   ├── build.gradle
│   └── ...
├── core/             # Module Core (logique commune : IA, génération d'histoire)
│   ├── src/
│   └── build.gradle
├── desktop/          # Module Desktop (version Windows 11 avec graphismes)
│   ├── src/
│   └── build.gradle
├── assets/           # Contient tous les assets graphiques (sprites, décors, polices, sons)
│   ├── fonts/
│   ├── images/
│   ├── sounds/
│   └── ...
└── build.gradle     # Script de build global
```

---

## 🚀 Configuration Initiale

### 1. Prérequis
- **Java JDK 17+** (recommandé : [Adoptium Temurin](https://adoptium.net/))
- **Android Studio** (pour le module Android)
- **Un IDE** (IntelliJ IDEA, Eclipse, ou VS Code avec plugins Gradle)
- **Git** (pour cloner le dépôt)

### 2. Cloner le dépôt
```bash
# Clone le dépôt
https://github.com/data-Twx/AI-Dungeon-Adventure-libgdx.git

# Accède au dossier
cd AI-Dungeon-Adventure-libgdx
```

### 3. Importer le projet dans Android Studio
1. Ouvre **Android Studio**.
2. Sélectionne **File > Open** et choisis le dossier du projet.
3. Android Studio détectera automatiquement la structure Gradle.
4. Synchronise le projet avec les fichiers Gradle.

### 4. Lancer le projet Desktop (Windows 11)
1. Dans Android Studio, ouvre le module **desktop** dans l'explorateur de fichiers.
2. Ouvre la classe `MainDesktop.java` (ou équivalent) dans `desktop/src`.
3. Exécute la classe (icône de lecture verte).
4. Une fenêtre libGDX s'ouvrira avec un écran de test.

---

## 🎨 Configuration des Graphismes

### 1. Structure des Assets
Place tous tes assets graphiques dans le dossier `assets/` :

```
assets/
├── fonts/
│   └── medieval.fnt          # Police personnalisée (ex. : pour les dialogues)
├── images/
│   ├── backgrounds/           # Arrière-plans (forêt, château, etc.)
│   ├── characters/            # Sprites de personnages
│   ├── ui/                    # Boutons, icônes, curseurs
│   └── items/                 # Objets interactifs
└── sounds/                    # Sons (musique, effets sonores)
```

### 2. Exemple de Police Personnalisée
Pour utiliser une police personnalisée (ex. : médiévale) :

1. **Génère un fichier `.fnt`** avec [Hiero](https://libgdx.com/wiki/tools/hiero) ou [BMFont](http://www.angelcode.com/products/bmfont/).
2. Place le fichier `.fnt` et la texture de police (ex. : `medieval.png`) dans `assets/fonts/`.
3. Charge la police dans ton code :
   ```java
   // Charger la police
   BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/medieval.fnt"));
   ```

### 3. Exemple de Sprite
Pour afficher un sprite (ex. : un personnage) :

```java
// Charger la texture
Texture playerTexture = new Texture(Gdx.files.internal("images/characters/player.png"));

// Créer un sprite
Sprite playerSprite = new Sprite(playerTexture);
playerSprite.setPosition(100, 100);

// Dessiner le sprite
spriteBatch.begin();
playerSprite.draw(spriteBatch);
spriteBatch.end();
```

---

## 📱 Adaptation du Mode Hybride

### 1. Écran Textuel → Écran Graphique
Remplace les éléments textuels par des **sprites**, **boutons graphiques** et **décors**.

#### Exemple : Écran de Dialogue
**Avant (textuel)** :
```java
// Dans GameScreen.java (version actuelle)
label.setText("Tu entres dans une forêt sombre. Que fais-tu ?");
```

**Après (graphique)** :
```java
// Dans DesktopGameScreen.java (nouveau module Desktop)
// Charger l'arrière-plan
Texture background = new Texture(Gdx.files.internal("images/backgrounds/forest.png"));

// Afficher le texte avec une police stylisée
BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/medieval.fnt"));
font.draw(spriteBatch, "Tu entres dans une forêt sombre...", 100, 200);

// Ajouter des boutons pour les choix
Texture buttonTexture = new Texture(Gdx.files.internal("images/ui/button.png"));
Sprite exploreButton = new Sprite(buttonTexture);
exploreButton.setPosition(100, 50);

// Gérer les clics sur les boutons
if (Gdx.input.justTouched()) {
    Vector3 touchPos = new Vector3();
    touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
    camera.unproject(touchPos);
    
    if (exploreButton.getBoundingRectangle().contains(touchPos.x, touchPos.y)) {
        // Action : générer une nouvelle histoire
        generateNewStory("Explorer la forêt");
    }
}
```

### 2. Système de Boutons Graphiques
Utilise des sprites pour les boutons et gère les interactions :

```java
public class Button {
    private Sprite sprite;
    private String action; // Ex. : "Explorer", "Attaquer"
    
    public Button(Texture texture, float x, float y, String action) {
        this.sprite = new Sprite(texture);
        this.sprite.setPosition(x, y);
        this.action = action;
    }
    
    public boolean isClicked(Vector3 touchPos) {
        return sprite.getBoundingRectangle().contains(touchPos.x, touchPos.y);
    }
    
    public void draw(SpriteBatch batch) {
        sprite.draw(batch);
    }
}
```

---

## 🔧 Configuration du Build

### 1. Build pour Android
1. Ouvre le module **android** dans Android Studio.
2. Synchronise le projet avec les fichiers Gradle.
3. Sélectionne **Build > Build Bundle(s) / APK(s) > Build APK**.
4. L'APK sera généré dans `android/build/outputs/apk/`.

### 2. Build pour Desktop (Windows 11)
1. Dans Android Studio, ouvre le module **desktop**.
2. Exécute la classe `MainDesktop.java`.
3. Le jeu s'ouvrira dans une fenêtre native.

---

## 📌 Prochaines Étapes

1. **Ajouter des assets** : Place tes sprites, décors et polices dans `assets/`.
2. **Adapter les écrans** : Commence par convertir un écran textuel (ex. : menu principal) en graphique.
3. **Intégrer la logique IA** : Utilise le module `core/` pour garder la génération d'histoire.
4. **Tester** : Vérifie que tout fonctionne sur Android et Windows 11.

---

## 🔗 Ressources Utiles

- [Documentation officielle libGDX](https://libgdx.com/wiki/)
- [Tutoriel libGDX pour débutants](https://github.com/libgdx/libgdx/wiki/A-simple-game)
- [Outils pour créer des assets](https://itch.io/game-assets/free/tag-sprite)
- [Exemple de projet libGDX](https://github.com/libgdx/libgdx/tree/master/tests/gdx-tests)

---

## 🤝 Contribuer

Si tu veux contribuer à ce template ou ajouter des fonctionnalités, ouvre une **Pull Request** sur le dépôt !

---

📌 **Note** : Ce template est une base pour démarrer. Tu peux l'étendre avec des fonctionnalités comme des animations, des effets sonores, ou un système de sauvegarde.

Bon développement ! 🚀