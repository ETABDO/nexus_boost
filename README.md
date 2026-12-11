# Gaming Booster

Application Android native en Java et XML pour préparer une session de jeu et consulter les mesures exposées par Android. L’application fonctionne hors ligne, conserve ses profils sur l’appareil et ne possède aucun accès réseau.

## Ouvrir et lancer

1. Ouvrir ce dossier dans Android Studio et laisser Gradle synchroniser le projet.
2. Connecter un appareil Android 8.0 ou plus récent, ou démarrer un émulateur.
3. Lancer la configuration `app`.

Une compilation debug peut aussi être lancée avec `gradlew.bat assembleDebug` sous Windows.

## Fonctions

- Accueil avec l’état de la batterie, la mémoire système disponible et la température de batterie si Android la fournit.
- Écran Performance avec l’état thermique Android lorsqu’il est disponible. Les valeurs CPU et FPS ne sont pas inventées.
- Ajout d’applications lançables comme profils, préférences enregistrées localement et lancement du jeu.
- Conseils graphiques à appliquer dans le jeu. Android ne permet pas à cette application de modifier les réglages internes d’un jeu tiers.
- Raccourcis vers les réglages système. L’accès Ne pas déranger est demandé uniquement quand l’utilisateur ouvre ce réglage et n’est jamais activé automatiquement.

La compilation nécessite le SDK Android 35. Aucune permission Internet, aucun backend, aucune télémétrie et aucun service distant ne sont utilisés.
