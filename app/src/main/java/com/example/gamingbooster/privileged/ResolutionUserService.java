package com.example.gamingbooster.privileged;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/** A narrowly scoped Shizuku user service for display-size commands only. */
public final class ResolutionUserService extends IResolutionService.Stub {
    @Override public String readDisplaySize() { return run("wm", "size"); }

    @Override public String setDisplaySize(int width, int height) {
        if (width < 240 || height < 320 || width > 10000 || height > 10000) return "Résolution refusée : dimensions hors limites.";
        return run("wm", "size", width + "x" + height);
    }

    @Override public String resetDisplaySize(boolean hadOverride, int originalWidth, int originalHeight) {
        if (hadOverride) {
            if (originalWidth < 240 || originalHeight < 320 || originalWidth > 10000 || originalHeight > 10000) return "Restauration refusée : dimensions enregistrées invalides.";
            return run("wm", "size", originalWidth + "x" + originalHeight);
        }
        return run("wm", "size", "reset");
    }

    private String run(String... command) {
        try {
            Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) output.append(line).append('\n');
            }
            int exit = process.waitFor();
            if (exit != 0) return "Échec de la commande Android (code " + exit + "). " + output.toString().trim();
            return output.toString().trim();
        } catch (Exception e) {
            return "Commande indisponible sur cet appareil : " + e.getClass().getSimpleName();
        }
    }

    @Override public void destroy() { System.exit(0); }
}
