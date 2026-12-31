<pre>
===============================================================================
                              Course de Martiens
                          Documentation du jeu vidéo
                Version 1 créée en 2024 et mise à jour en 2026
===============================================================================

<span id="Table des matières">Table des matières</span>
------------------

  <a href="#1">1. À propos</a>
  <a href="#2">2. Installation</a>
    <a href="#2.1">2.1. Préambule</a>
    <a href="#2.2">2.2. Pour jouer</a>
    <a href="#2.3">2.3. Pour développer</a>
  <a href="#3">3. Fonctionnement</a>
    <a href="#3.1">3.1. Synopsis</a>
    <a href="#3.2">3.2. Fenêtre</a>
    <a href="#3.3">3.3. Interface</a>
    <a href="#3.4">3.4. Règles</a>
  <a href="#4">4. Instructions</a>
    <a href="#4.1">4.1. Chargement</a>
    <a href="#4.2">4.2. Menu</a>
    <a href="#4.3">4.3. Session</a>
    <a href="#4.4">4.4. Pause</a>
    <a href="#4.5">4.5. Fin</a>
  <a href="#5">5. Licences</a>
    <a href="#5.1">5.1. Code source et fichier manifeste d’application</a>
    <a href="#5.2">5.2. Moteur de production</a>
    <a href="#5.3">5.3. Ressources</a>
    <a href="#5.4">5.4. Fichier APK</a>
    <a href="#5.5">5.5. Annexes et présent document</a>
  <a href="#6">6. Informations utiles</a>

  <span id="1."><a href="#Table des matières">1. À propos</a></span>
  ===========

« Course de Martiens » est :
– un jeu vidéo d’esquive ;
– une application développée en Kotlin avec Android Jetpack pour Android.

  <span id="2."><a href="#Table des matières">2. Installation</a></span>
  ===============

    <span id="2.1."><a href="#Table des matières">2.1. Préambule</a></span>
    --------------

Récupérez sur votre appareil ou votre ordinateur le dossier :
– par téléchargement puis décompression de l’archive à l’adresse
  <a href="https://github.com/pierre-halipre/course-de-martiens/archive/refs/tags/v1.zip">&lt;https://github.com/pierre-halipre/course-de-martiens/archive/refs/tags/</a>
  <a href="https://github.com/pierre-halipre/course-de-martiens/archive/refs/tags/v1.zip">v1.zip&gt;</a> ;
– nommé « course-de-martiens-1 » et correspondant au projet ;
– à ouvrir pour accéder aux fichiers d’image et de licences ;
– contenant les principaux éléments suivants :
  – dossier « app » du module,
  – dossier « docs » avec les annexes du présent document,
  – dossier « gradle » lié au moteur de production,
  – fichier de propriétés du moteur de production,
  – fichier de compilation de premier niveau,
  – fichier des paramètres du moteur de production,
  – fichiers du lanceur du moteur de production.

    <span id="2.2."><a href="#Table des matières">2.2. Pour jouer</a></span>
    ---------------

Récupérez sur votre appareil le fichier APK :
– par téléchargement à l’adresse
  <a href="https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/course_de_martiens.apk">&lt;https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/</a>
  <a href="https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/course_de_martiens.apk">course_de_martiens.apk&gt;</a> ;
– nommé « course_de_martiens.apk » ;
– à installer pour jouer au jeu vidéo ;
– pouvant d’abord nécessiter une autorisation :
  – demandée par le système d’exploitation,
  – d’installer une application depuis une source inconnue.

La configuration minimale est la suivante :
– le système d’exploitation Android 9 (niveau d’API 28) ;
– un espace de stockage disponible de 5 Mo réparti comme suit :
  – 2 Mo pour le téléchargement,
  – 3 Mo pour l’installation.

    <span id="2.3."><a href="#Table des matières">2.3. Pour développer</a></span>
    --------------------

Les prérequis sont les suivants :
– l’installation de l’environnement de développement intégré :
  – Android Studio Rabbit 2 | 2026.2.2,
  – après téléchargement à l’adresse
    <a href="https://developer.android.com/studio/archive">&lt;https://developer.android.com/studio/archive&gt;</a>,
  – via l’un des fichiers des programmes d’installation,
  – compatible avec votre système d’exploitation ;
– une connexion à l’internet pour la procédure initiale de développement.

Le dossier « gradle » contient :
– le fichier du catalogue de versions ;
– le fichier des critères de la machine virtuelle du moteur de production ;
– le dossier « wrapper » contenant les éléments suivants :
  – fichier de configuration pour le lanceur du moteur de production,
  – fichier exécutable d’amorçage du moteur de production.

Le dossier « app » contient :
– le fichier de compilation au niveau du module ;
– le dossier « src/main » contenant les éléments suivants :
  – fichier manifeste d’application,
  – dossier « java/com/coursedemartiens » avec le code source,
  – dossier « res » avec les ressources.

Le code source contient :
– la classe de l’activité principale :
  – implémentée dans le fichier source Kotlin « Activity.kt »,
  – déclarée dans le fichier manifeste d’application ;
– les fichiers sources Kotlin utilisés par « Activity.kt ».

Les ressources contiennent :
– le dossier « raw » avec les images et les sons ;
– les dossiers :
  – liés aux icônes d’application,
  – avec les fichiers pour différentes densités.

La procédure initiale de développement est la suivante :
– ouverture du projet dans l’environnement de développement intégré ;
– synchronisation du projet avec les fichiers du moteur de production ;
– sélection d’un appareil :
  – soit physique après l’avoir paramétré puis connecté,
  – soit virtuel après l’avoir créé dans le gestionnaire d’appareils ;
– exécution de l’application sur l’appareil sélectionné.

Les principaux éléments du système de compilation sont les suivants :
– le langage Kotlin 2.2.10 ;
– les outils de compilation :
  – Java Development Kit 25,
  – Gradle 9.6.0,
  – Android Gradle Plugin 9.5.3 ;
– les paramètres de compilation du module suivants :
  – Android 17 (niveau d’API 37) pour la compilation,
  – Android 17 (niveau d’API 37) pour le comportement d’exécution,
  – Android 9 (niveau d’API 28) pour la version minimale ;
– les bibliothèques :
  – AndroidX Activity Compose 1.13.0,
  – AndroidX AppCompat 1.8.0.

  <span id="3."><a href="#Table des matières">3. Fonctionnement</a></span>
  =================

    <span id="3.1."><a href="#Table des matières">3.1. Synopsis</a></span>
    -------------

Un vaisseau atterrit sur la surface de la Lune.
En piste pour une course de Martiens !
Effectivement, d’étranges extraterrestres se ruent droit devant.
Risque maximal d’entrer en collision avec eux !
Le vaisseau redémarre progressivement.
À vous de le déplacer maintenant !

<img src="./docs/SCREENSHOT_readme_3_1.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_3_1.png ».)"/>

    <span id="3.2."><a href="#Table des matières">3.2. Fenêtre</a></span>
    ------------

L’application :
– s’exécute dans une fenêtre :
  – s’affichant initialement dans l’orientation de l’écran,
  – ne s’adaptant pas à la rotation de l’écran durant l’exécution,
  – en mode portrait de préférence,
  – répondant uniquement aux commandes tactiles ;
– contrôle la visibilité des barres système comme suit :
  – affichage des barres d’état et de navigation,
  – masquage de la barre de légende ;
– commence par le chargement.

    <span id="3.3."><a href="#Table des matières">3.3. Interface</a></span>
    --------------

L’interface :
– est affichée à l’intérieur de la fenêtre après le chargement ;
– est composée de :
  – deux boutons placés à l’horizontale en haut de l’intérieur de la fenêtre,
  – la zone de la partie sur le reste de l’intérieur de la fenêtre ;
– a des éléments interactifs répondant aux commandes tactiles par appui ;
– possède les statuts suivants :
  – menu correspondant à une partie jouée automatiquement,
  – session correspondant à la partie en cours,
  – pause correspondant à la partie suspendue,
  – fin correspondant à la partie terminée ;
– conserve le même agencement durant tous les statuts.

La zone de la partie :
– représente la surface de la Lune ;
– est composée de trois colonnes possédant chacune une case :
  – délimitée visuellement,
  – placée en bas de la colonne,
  – interactive seulement durant la partie en cours ;
– peut selon le statut :
  – être grisée,
  – avoir des textes affichés dessus.

Les boutons :
– sont interactifs ;
– proposent des actions différentes selon le statut.

    <span id="3.4."><a href="#Table des matières">3.4. Règles</a></span>
    -----------

Le vaisseau :
– arrive initialement :
  – sur la case du milieu par le bas,
  – en émettant un bruitage ;
– occupe :
  – soit entièrement une case en ne se déplaçant pas,
  – soit partiellement deux cases en se déplaçant ;
– se déplace :
  – latéralement et seulement entre les cases,
  – après un appui sur une case non occupée entièrement par le vaisseau,
  – durant un moment proportionnel à la distance jusqu’à la case ciblée,
  – en émettant un bruitage,
  – en s’arrêtant sur la case ciblée ;
– peut changer de case ciblée en cours de déplacement ;
– sort de la zone de la partie par le haut :
  – une fois la partie terminée,
  – en émettant un bruitage.

Les Martiens :
– se ruent sur la zone de la partie comme suit :
  – arrivée sur l’une des colonnes par le haut en émettant un bruitage,
  – traversée progressive de la colonne en ligne droite,
  – sortie de la colonne par le bas en émettant un bruitage ;
– entrent en collision avec le vaisseau :
  – en occupant même partiellement une portion de case occupée par le vaisseau,
  – en n’étant pas déjà entrés en collision,
  – en émettant un bruitage,
  – jusqu’à leur sortie.

Concernant le déroulement :
– l’objectif est d’éviter les entrées en collision des Martiens ;
– un appui sur une case ne permettant pas de déplacer le vaisseau :
  – n’a pas d’effet,
  – n’est pas mis en attente ;
– la marque :
  – est initialement de zéro point,
  – augmente par pas de quarante points,
  – s’actualise après la sortie de chaque Martien non entré en collision,
  – n’est affichée qu’une fois la partie terminée ;
– la partie :
  – débute par la phase d’accélération,
  – peut continuer par la phase de surchauffe.

Concernant la phase d’accélération :
– vingt-cinq Martiens se ruent progressivement ;
– la durée de ruée des Martiens diminue :
  – après la sortie de chacun d’eux non entré en collision,
  – sans diminuer celle de ceux en cours de ruée ;
– un nombre de Martiens entrés en collision :
  – d’au moins un termine la partie après la sortie du vingt-cinquième Martien,
  – de zéro permet de continuer par la phase de surchauffe ;
– le temps de la phase varie de vingt à trente secondes.

Concernant la phase de surchauffe :
– une animation se déclenche :
  – après la sortie du vingt-cinquième Martien de la phase d’accélération,
  – autour du vaisseau en indiquant la phase de surchauffe ;
– un nombre indéfini de Martiens se ruent progressivement ;
– la durée de ruée des Martiens est constamment à son minimum ;
– en cas d’entrée en collision d’un Martien :
  – plus aucun nouveau Martien ne se rue,
  – la partie se termine après la sortie du dernier Martien en cours de ruée ;
– le temps de la phase est potentiellement infini.

  <span id="4."><a href="#Table des matières">4. Instructions</a></span>
  ===============

    <span id="4.1."><a href="#Table des matières">4.1. Chargement</a></span>
    ---------------

À l’intérieur de la fenêtre :
– le nom du jeu vidéo est affiché en haut ;
– l’icône du jeu vidéo est affichée au milieu ;
– la mention de droit d’auteur du jeu vidéo est affichée en bas.

<img src="./docs/SCREENSHOT_readme_4_1.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_4_1.png ».)"/>

Patientez :
– quelques secondes ;
– jusqu’à l’affichage du menu à l’intérieur de la fenêtre.

    <span id="4.2."><a href="#Table des matières">4.2. Menu</a></span>
    ---------

Durant l’affichage du menu :
– la zone de la partie est grisée ;
– « COURSE DE MARTIENS » est affiché au milieu de la zone de la partie ;
– une partie est jouée automatiquement en arrière-plan comme démonstration.

<img src="./docs/SCREENSHOT_readme_4_2.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_4_2.png ».)"/>

Appuyez sur le bouton de :
– gauche pour commencer une nouvelle partie ;
– droite pour fermer l’application.

    <span id="4.3."><a href="#Table des matières">4.3. Session</a></span>
    ------------

Durant l’affichage de la session :
– la zone de la partie n’est pas grisée ;
– le temps de la partie s’écoule ;
– la partie est en cours.

<img src="./docs/SCREENSHOT_readme_4_3.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_4_3.png ».)"/>

Appuyez sur :
– une case pour tenter de déplacer le vaisseau vers celle-ci ;
– le bouton de :
  – gauche pour suspendre la partie,
  – droite pour arrêter la partie et aller au menu.

    <span id="4.4."><a href="#Table des matières">4.4. Pause</a></span>
    ----------

Durant l’affichage de la pause :
– la zone de la partie est grisée ;
– « PARTIE EN PAUSE » est affiché en haut de la zone de la partie ;
– le temps écoulé de la partie est affiché en bas de la zone de la partie ;
– le temps de la partie ne s’écoule pas ;
– la partie est suspendue.

<img src="./docs/SCREENSHOT_readme_4_4.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_4_4.png ».)"/>

Appuyez sur le bouton de :
– gauche pour reprendre la partie ;
– droite pour arrêter la partie et aller au menu.

    <span id="4.5."><a href="#Table des matières">4.5. Fin</a></span>
    --------

Durant l’affichage de la fin :
– la zone de la partie est grisée ;
– « PARTIE TERMINÉE » est affiché en haut de la zone de la partie ;
– la marque de la partie est affichée en bas de la zone de la partie ;
– le temps de la partie ne s’écoule pas ;
– la partie est terminée.

<img src="./docs/SCREENSHOT_readme_4_5.png" alt="(Voir dans le dossier « docs » le fichier « SCREENSHOT_readme_4_5.png ».)"/>

Appuyez sur le bouton de :
– gauche pour commencer une nouvelle partie ;
– droite pour aller au menu.

  <span id="5."><a href="#Table des matières">5. Licences</a></span>
  ===========

    <span id="5.1."><a href="#Table des matières">5.1. Code source et fichier manifeste d’application</a></span>
    ---------------------------------------------------

Les fichiers suivants sont distribués sous licence GPL-3.0-or-later :
– fichier manifeste d’application ;
– fichiers sources Kotlin du code source.

    <span id="5.2."><a href="#Table des matières">5.2. Moteur de production</a></span>
    -------------------------

Les fichiers suivants sont distribués sous licence GPL-3.0-or-later :
– fichier de propriétés du moteur de production ;
– fichier de compilation de premier niveau ;
– fichier des paramètres du moteur de production ;
– fichier du catalogue de versions ;
– fichier des critères de la machine virtuelle du moteur de production ;
– fichier de configuration pour le lanceur du moteur de production ;
– fichier de compilation au niveau du module.

Les fichiers suivants sont distribués sous licence Apache-2.0 :
– fichiers du lanceur du moteur de production ;
– fichier exécutable d’amorçage du moteur de production.

    <span id="5.3."><a href="#Table des matières">5.3. Ressources</a></span>
    ---------------

Le dossier « res » contient des ressources qualifiées :
– soit de dérivées ;
– soit d’originales.

Les ressources dérivées :
– ont pour origine des ressources tierces réparties en :
  – images,
  – sons,
  – polices de caractères ;
– correspondent à des ressources tierces :
  – provenant d’une ou de plusieurs origines,
  – conservant chacune ses conditions de licence ;
– sont distribuées chacune selon les conditions de licence de :
  – soit son origine,
  – soit chacune de ses origines.

Les origines des images dérivées sont les suivantes :
– « Emoji Invaders » par ZomBCool <a href="https://opengameart.org/users/zombcool">&lt;https://opengameart.org/users/zombcool&gt;</a> à
  l’adresse <a href="https://opengameart.org/content/emoji-invaders">&lt;https://opengameart.org/content/emoji-invaders&gt;</a> sous licence
  OGA-BY-3.0 pour :
  – « background_0.png » en 2024 après découpage et réorganisation,
  – « bump_0.png » en 2024 après découpage et réorganisation,
  – « enemy_0.png » en 2024 après découpage et réorganisation,
  – « loading_background.png » en 2024 après découpage et réorganisation,
  – « loading_foreground.png » en 2024 après découpage et réorganisation,
  – « obstacle_0.png » en 2024 après découpage et réorganisation,
  – « player_0.png » en 2024 après découpage et réorganisation,
  – « scrolling_0.png » en 2024 après découpage et réorganisation,
  – « warp_0.png » en 2024 après découpage et réorganisation ;
– « [LPC] Farming tilesets, magic animations and UI elements » par Daniel
  Eddeland à l’adresse
  <a href="https://opengameart.org/content/lpc-farming-tilesets-magic-animations-and-ui-elements">&lt;https://opengameart.org/content/</a>
  <a href="https://opengameart.org/content/lpc-farming-tilesets-magic-animations-and-ui-elements">lpc-farming-tilesets-magic-animations-and-ui-elements&gt;</a> sous licence
  GPL-3.0-or-later pour :
  – « background_1.png » en 2026 après découpage et réorganisation,
  – « bump_1.png » en 2026 après découpage et réorganisation,
  – « enemy_1.png » en 2026 après découpage et réorganisation,
  – « obstacle_1.png » en 2026 après découpage et réorganisation,
  – « scrolling_1.png » en 2026 après découpage et réorganisation,
  – « warp_1.png » en 2026 après découpage et réorganisation ;
– « Space Bot Rework » par Jordan Irwin (AntumDeluge) et DoubleU Creativity à
  l’adresse <a href="https://opengameart.org/content/space-bot-rework">&lt;https://opengameart.org/content/space-bot-rework&gt;</a> sous licence
  CC-BY-3.0 pour :
  – « player_1.png » en 2026 après découpage et réorganisation ;
– « LPC style farm animals » par Daniel Eddeland à l’adresse
  <a href="https://opengameart.org/content/lpc-style-farm-animals">&lt;https://opengameart.org/content/lpc-style-farm-animals&gt;</a> sous licence
  GPL-2.0-or-later pour :
  – « enemy_1.png » en 2026 après découpage et réorganisation,
  – « obstacle_1.png » en 2026 après découpage et réorganisation ;
– « UI pack: RPG extension » par Kenney (Kenney) à l’adresse
  <a href="https://opengameart.org/content/ui-pack-rpg-extension">&lt;https://opengameart.org/content/ui-pack-rpg-extension&gt;</a> sous licence CC0-1.0
  pour :
  – « background_2.png » en 2026 après découpage et réorganisation ;
– « Tiny Ski » par Kenney (Kenney) à l’adresse
  <a href="https://opengameart.org/content/tiny-ski">&lt;https://opengameart.org/content/tiny-ski&gt;</a> sous licence CC0-1.0 pour :
  – « bump_2.png » en 2026 après découpage et réorganisation,
  – « enemy_2.png » en 2026 après découpage et réorganisation,
  – « obstacle_2.png » en 2026 après découpage et réorganisation,
  – « player_2.png » en 2026 après découpage et réorganisation,
  – « scrolling_2.png » en 2026 après découpage et réorganisation,
  – « warp_2.png » en 2026 après découpage et réorganisation ;
– « Tiny Creatures » par Clint Bellanger et Kenney (Kenney) à l’adresse
  <a href="https://opengameart.org/content/tiny-creatures">&lt;https://opengameart.org/content/tiny-creatures&gt;</a> sous licence CC0-1.0 pour :
  – « obstacle_2.png » en 2026 après découpage et réorganisation.

Les images dérivées nommées :
– « ic_launcher_foreground.png » sont liées à « loading_foreground.png » :
  – par leur origine,
  – en 2024 après redimensionnement ;
– « ic_launcher_background.png » sont liées à « loading_background.png » :
  – par leur origine,
  – en 2024 après redimensionnement.

Les origines des sons dérivés sont les suivantes :
– « 512 Sound Effects (8-bit style) » par SubspaceAudio à l’adresse
  <a href="https://opengameart.org/content/512-sound-effects-8-bit-style">&lt;https://opengameart.org/content/512-sound-effects-8-bit-style&gt;</a> sous licence
  CC0-1.0 pour :
  – « sound_bump_0.mp3 » en 2024 après raccourcissement et conversion,
  – « sound_cutscene_0.mp3 » en 2024 après raccourcissement et conversion,
  – « sound_move_0.mp3 » en 2024 après raccourcissement et conversion,
  – « sound_vacuum_0.mp3 » en 2024 après raccourcissement et conversion,
  – « sound_warp_0.mp3 » en 2024 après raccourcissement et conversion,
  – « sound_bump_1.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_cutscene_1.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_move_1.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_vacuum_1.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_warp_1.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_bump_2.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_cutscene_2.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_move_2.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_vacuum_2.mp3 » en 2026 après raccourcissement et conversion,
  – « sound_warp_2.mp3 » en 2026 après raccourcissement et conversion.

Les origines des images dérivées de polices de caractères sont les suivantes :
– « Boxy Bold » par william.thompsonj à l’adresse
  <a href="https://fontstruct.com/fontstructions/show/855993/boxy_bold">&lt;https://fontstruct.com/fontstructions/show/855993/boxy_bold&gt;</a> sous licence
  CC-BY-3.0 pour :
  – « button_0.png » en 2024 après rendu typographique,
  – « number_0.png » en 2024 après rendu typographique,
  – « text_0.png » en 2024 après rendu typographique ;
– « Red Menace Outline » par JustinOperable à l’adresse
  <a href="https://fontstruct.com/fontstructions/show/81637/red_menace_outline">&lt;https://fontstruct.com/fontstructions/show/81637/red_menace_outline&gt;</a> sous
  licence CC-BY-3.0 pour :
  – « button_1.png » en 2026 après rendu typographique,
  – « number_1.png » en 2026 après rendu typographique,
  – « text_1.png » en 2026 après rendu typographique ;
– « Arcade » par Fantusz à l’adresse
  <a href="https://fontstruct.com/fontstructions/show/1522806/arcade-19">&lt;https://fontstruct.com/fontstructions/show/1522806/arcade-19&gt;</a> sous licence
  CC-BY-3.0 pour :
  – « button_2.png » en 2026 après rendu typographique,
  – « number_2.png » en 2026 après rendu typographique,
  – « text_2.png » en 2026 après rendu typographique.

Les ressources originales :
– correspondent aux fichiers suivants :
  – « place_0.png »,
  – « place_1.png »,
  – « place_2.png »,
  – « background_3.png »,
  – « bump_3.png »,
  – « button_3.png »,
  – « enemy_3.png »,
  – « number_3.png »,
  – « obstacle_3.png »,
  – « place_3.png »,
  – « player_3.png »,
  – « scrolling_3.png »,
  – « text_3.png »,
  – « warp_3.png »,
  – « sound_bump_3.mp3 »,
  – « sound_cutscene_3.mp3 »,
  – « sound_move_3.mp3 »,
  – « sound_vacuum_3.mp3 »,
  – « sound_warp_3.mp3 »,
  – « loading_copyright.png »,
  – « loading_title.png »,
  – « ic_launcher.xml » ;
– sont distribuées sous licence GPL-3.0-or-later.

    <span id="5.4."><a href="#Table des matières">5.4. Fichier APK</a></span>
    ----------------

Le fichier APK :
– inclut des éléments sous leurs propres conditions de licence ;
– est distribué sous licence GPL-3.0-or-later.

Les éléments inclus dans le fichier APK sont les suivants :
– code compilé :
  – à partir des fichiers sources Kotlin du code source,
  – sous licence GPL-3.0-or-later ;
– ressources :
  – chacune dans un fichier distinct,
  – conservant leurs conditions de licence ;
– bibliothèques sous licence Apache-2.0 suivantes :
  – Kotlin Standard Library 2.2.10 ainsi que ses dépendances,
  – AndroidX Activity Compose 1.13.0 ainsi que ses dépendances,
  – AndroidX AppCompat 1.8.0 ainsi que ses dépendances ;
– code tiers incorporé à Kotlin Standard Library 2.2.10 et correspondant à :
  – soit du code sous licence Apache-2.0,
  – soit Boost.Math sous licence BSL-1.0,
  – soit ThreeTen-Backport sous licence BSD-3-Clause ;
– fichier manifeste sous licence GPL-3.0-or-later après fusion de :
  – celui de l’application et sous licence GPL-3.0-or-later,
  – ceux des bibliothèques et conservant leurs conditions de licence.

    <span id="5.5."><a href="#Table des matières">5.5. Annexes et présent document</a></span>
    --------------------------------

Le dossier « docs » contient les éléments suivants :
– fichiers de licences :
  – mentionnées dans le présent document,
  – nommés « LICENSE_X.txt » avec « X » comme identifiant de licence ;
– fichiers d’image :
  – représentant la fenêtre à différents instants,
  – reproduisant des ressources conservant leurs conditions de licence,
  – affichant des textes sous licence GPL-3.0-or-later,
  – sous licence GPL-3.0-or-later pour l’arrangement des ressources.

Le présent document :
– se trouve à l’adresse
  <a href="https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/lisezmoi.txt">&lt;https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/</a>
  <a href="https://github.com/pierre-halipre/course-de-martiens/releases/download/v1/lisezmoi.txt">lisezmoi.txt&gt;</a> ;
– est distribué sous licence GPL-3.0-or-later.

  <span id="6."><a href="#Table des matières">6. Informations utiles</a></span>
  ======================

Contactez l’auteur :
– à l’adresse <a href="mailto:pierre.halipre@mailo.com">&lt;pierre.halipre@mailo.com&gt;</a> ;
– pour toute question ;
– pour signaler une anomalie.

Retrouvez « Course de Martiens » :
– à l’adresse <a href="https://github.com/pierre-halipre/course-de-martiens">&lt;https://github.com/pierre-halipre/course-de-martiens&gt;</a> ;
– pour suivre ses actualités.

===============================================================================
                    « Copyright 2024, 2026 Pierre Halipré »
===============================================================================
</pre>
