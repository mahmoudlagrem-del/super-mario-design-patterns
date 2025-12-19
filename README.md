# Super Mario Bros – Mini Game
## Projet Design Patterns

###  Description
Ce projet est un mini jeu *Super Mario Bros.
L’objectif est d’appliquer plusieurs patrons de conception dans un contexte réel
de développement d’un jeu vidéo.

Le jeu permet de contrôler Mario à travers différents niveaux, avec des ennemis,
des briques interactives et des power-ups.

---

### Membres du groupe
- Dhouha Bensaid
-seifeddine ajimi
-mahmoud lagrem


---

###  Technologies utilisées
- Langage : Java
- Architecture : MVC (Model – View – Controller)
- Interface graphique : Java (Graphics / JavaFX selon configuration)
- Logging : Système personnalisé (GameLogger)
- IDE : IntelliJ IDEA / VS Code

---

###  Design Patterns implémentés

1. *State Pattern*
   - Gestion des états de Mario (SmallMarioState, SuperMarioState, FireMarioState)
   - Gestion des états du jeu (GameStatus)
   - Permet de modifier dynamiquement le comportement sans conditions complexes

2. *Decorator Pattern*
   - Utilisé pour les briques (BrickDecorator, SurpriseBrick)
   - Permet d’ajouter des fonctionnalités dynamiques sans modifier les classes de base

3. *Composite Pattern*
   - Gestion des groupes d’ennemis (EnemyGroup)
   - Gestion de la carte (Map contenant plusieurs GameObject)
   - Traite un objet simple ou un groupe de la même manière

4. *Singleton Pattern*
   - Utilisé dans GameEngine
   - Garantit une seule instance du moteur de jeu

5. *Factory Pattern*
   - Implémenté via MapCreator
   - Centralise la création des ennemis, briques et objets du jeu

---

### Architecture du projet (MVC)


src/
├ manager/ → Controller
├ model/ → Logique métier
├ view/ → Interface graphique
└ media/ → Ressources (images, sons)

- Model : Mario, ennemis, briques, map
- View : affichage, animations, menus
- Controller (Manager) : moteur du jeu, gestion des entrées utilisateur

### ▶ Lancer le projet
1. Ouvrir le projet dans un IDE Java
2. Compiler le projet : -javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
                        -javac -encoding UTF-8 -d bin (Get-ChildItem src -Recurse -Filter *.java)
3. Lancer la classe principale (GameEngine ou Main) : java -cp bin manager.GameEngine
4. Utiliser le clavier pour contrôler Mario : 

- Flèches : déplacement
- Flèche haut : saut
- Échap : pause

###  Logging
Les événements suivants sont tracés :
- Changements d’état du jeu
- Changements d’état de Mario
- Interactions importantes

###  Conclusion 
Ce projet démontre l’application correcte des Design Patterns dans une architecture claire, modulaire et extensible, conformément aux exigences du module