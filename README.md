Lemonade App — Jetpack Compose

Une application Android simple et interactive développée avec Jetpack Compose.
L’utilisateur passe par plusieurs étapes : cueillir un citron, le presser, boire la limonade, puis recommencer.

-Fonctionnalités

Interface moderne basée sur Jetpack Compose
Interaction tactile : chaque image représente une étape du processus
Cycle complet :

Arbre à citron
Pressage du citron (nombre aléatoire entre 2 et 4 pressions)
Boire la limonade
Recommencer une nouvelle limonade

-Ressources utilisées

Les images doivent être placées dans le dossier res/drawable :

lemon_tree.png
lemon_squeeze.png
lemon_drink.png
lemon_restart.png
Les textes se trouvent dans res/values/strings.xml.

-Technologies

Kotlin
Jetpack Compose
Gestion d’état compose (remember { mutableIntStateOf() })

