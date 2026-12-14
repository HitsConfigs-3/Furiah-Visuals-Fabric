package meowtils.furiahvisuals.standalone;

import java.io.File;
import meowtils.furiahvisuals.core.FuriahsVisuals;
import net.minecraft.client.Minecraft;

/**
 * O entrypoint do Fabric roda durante a construcao do {@code Minecraft}, antes
 * de existirem {@code gameSettings}, {@code ingameGUI}, {@code effectRenderer}
 * e companhia. Adiamos a inicializacao para o primeiro tick, quando o cliente
 * ja esta completo, evitando NPE no registro das keybinds e dos hooks.
 */
public final class FuriahBootstrap {
    private static boolean requested;
    private static boolean started;

    private FuriahBootstrap() {
    }

    public static void requestStart() {
        requested = true;
    }

    public static boolean started() {
        return started;
    }

    /** Chamado no inicio de cada client tick. */
    public static void tick(Minecraft mc) {
        if (started || !requested || mc == null || mc.gameSettings == null) {
            return;
        }
        started = true;
        File configDir = new File(mc.mcDataDir, "config");
        FuriahsVisuals.start(configDir).resume();
        FuriahsVisuals.LOG.info("Furiah's Visuals {} initialized as a Fabric/Ornithe (OneClient) 1.8.9 mod.", FuriahVisualsMod.VERSION);
    }
}