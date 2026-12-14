package meowtils.furiahvisuals.standalone;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import net.fabricmc.api.ClientModInitializer;

/**
 * Entrypoint do Fabric/Ornithe (cliente OneClient).
 *
 * <p>Substitui o antigo {@code @Mod} do Forge. Toda a inicializacao pesada
 * (registro dos modulos, config, hooks de runtime) continua em
 * {@link FuriahsVisuals}.</p>
 */
public final class FuriahVisualsMod implements ClientModInitializer {
    public static final String MOD_ID = "furiahsvisuals";
    public static final String NAME = "Furiah's Visuals";
    public static final String VERSION = "1.3.5";

    @Override
    public void onInitializeClient() {
        FuriahBootstrap.requestStart();
    }
}