package com.example.gamingbooster.privileged;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/** Shizuku service limited to Android's per-package game downscaling controls. */
public final class ResolutionUserService extends IResolutionService.Stub {
    private static final Pattern PACKAGE = Pattern.compile("[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+");

    @Override public String setGameScale(String packageName, int percent) {
        if (!validPackage(packageName)) return "Nom de package invalide.";
        if (percent < 70 || percent > 90 || percent % 5 != 0) return "Échelle non prise en charge.";
        return run("cmd", "game", "downscale", String.format(java.util.Locale.ROOT, "%.2f", percent / 100.0), packageName);
    }

    @Override public String resetGameScale(String packageName) {
        if (!validPackage(packageName)) return "Nom de package invalide.";
        return run("cmd", "game", "downscale", "disable", packageName);
    }

    private boolean validPackage(String name) { return name != null && PACKAGE.matcher(name).matches(); }

    private String run(String... command) {
        try {
            Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) output.append(line).append('\n');
            }
            int exit = process.waitFor();
            String result = output.toString().trim();
            if (exit != 0) return "Échec de la commande Android (code " + exit + "). " + result;
            if (result.toLowerCase(java.util.Locale.ROOT).contains("unknown command") || result.toLowerCase(java.util.Locale.ROOT).contains("invalid")) return "Cette version d’Android ne permet pas ce réglage par jeu. " + result;
            return result.isEmpty() ? "Réglage appliqué." : result;
        } catch (Exception e) {
            return "Commande indisponible sur cet appareil : " + e.getClass().getSimpleName();
        }
    }

    @Override public void destroy() { System.exit(0); }
}
