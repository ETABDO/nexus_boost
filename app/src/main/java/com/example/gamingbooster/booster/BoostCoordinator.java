package com.example.gamingbooster.booster;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.app.NotificationManager;
import java.util.ArrayList;
import java.util.List;

public final class BoostCoordinator {
    public List<String> prepare(Context context) {
        List<String> actions=new ArrayList<>();
        actions.add("Contrôles batterie et mémoire actualisés depuis Android.");
        NotificationManager nm=(NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE);
        actions.add(nm.isNotificationPolicyAccessGranted()?"Accès Ne pas déranger déjà autorisé ; aucun changement appliqué.":"Ne pas déranger : accès spécial à autoriser dans les réglages, puis activation manuelle.");
        actions.add("Aucune application tierce n’a été fermée ; Android gère la mémoire.");
        return actions;
    }
    public Intent notificationAccessIntent(){return new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS);}
}
