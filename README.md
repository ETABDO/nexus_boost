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
- Réglage avancé facultatif de la résolution d’écran par Shizuku : l’utilisateur autorise l’accès, choisit une échelle, puis lance un jeu. La valeur d’origine est enregistrée et restaurée au retour dans Gaming Booster ; un bouton de restauration reste disponible.
- Raccourcis vers les réglages système. L’accès Ne pas déranger est demandé uniquement quand l’utilisateur ouvre ce réglage et n’est jamais activé automatiquement.

Le réglage Shizuku demande d’installer et de démarrer l’application Shizuku (Android 11+ : débogage sans fil), puis d’autoriser Gaming Booster. Il utilise uniquement des opérations fixes de lecture, réglage et restauration de `wm size` ; aucune commande arbitraire n’est acceptée. L’échelle modifie la résolution système pendant la session et peut affecter l’interface du téléphone. Le support dépend du fabricant.

La compilation nécessite le SDK Android 35. L’application Gaming Booster ne demande pas la permission Internet et ne transmet aucune donnée. Aucune télémétrie ni aucun backend ne sont utilisés.
