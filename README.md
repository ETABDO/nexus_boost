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
- Réglage facultatif de l’échelle de rendu d’un jeu par Shizuku. Sur les appareils compatibles, Android applique la réduction au package choisi, sans changer la résolution de l’interface du téléphone. Le réglage est réinitialisé au retour dans Gaming Booster.
- Raccourcis vers les réglages système. L’accès Ne pas déranger est demandé uniquement quand l’utilisateur ouvre ce réglage et n’est jamais activé automatiquement.

Le réglage Shizuku demande Android 12 ou plus, Shizuku démarré (Android 11+ : débogage sans fil) et l’autorisation de Gaming Booster. Il utilise uniquement la commande Android fixe `cmd game downscale` pour le package du jeu puis sa commande de réinitialisation ; aucune commande arbitraire n’est acceptée. La fonctionnalité dépend de la version Android, du fabricant et du jeu. Le jeu peut nécessiter un redémarrage pour refléter le changement.

La compilation nécessite le SDK Android 35. L’application Gaming Booster ne demande pas la permission Internet et ne transmet aucune donnée. Aucune télémétrie ni aucun backend ne sont utilisés.
