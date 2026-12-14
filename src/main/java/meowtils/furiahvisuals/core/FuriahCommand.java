package meowtils.furiahvisuals.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import meowtils.furiahvisuals.gui.GuiCheck;
import meowtils.furiahvisuals.gui.GuiColors;
import meowtils.furiahvisuals.gui.UiProbe;
import meowtils.furiahvisuals.module.Module;
import meowtils.furiahvisuals.module.watermark.IslandCheck;
import meowtils.furiahvisuals.module.weapons.WeaponsModule;
import meowtils.furiahvisuals.setting.BooleanSetting;
import meowtils.furiahvisuals.setting.Setting;
import net.minecraft.client.Minecraft;

/**
 * Comando {@code /furiah} (e o alias {@code /furiahsvisuals}).
 *
 * <p>No Forge isto era um {@code CommandBase} registrado no
 * {@code ClientCommandHandler}. No Fabric/Ornithe o comando e interceptado
 * diretamente no envio de chat (ver {@code GuiScreenMixin}), sem depender de
 * APIs de comando opcionais.</p>
 */
public final class FuriahCommand {
    private static final List<String> ALIASES = Collections.unmodifiableList(Arrays.asList("furiah", "furiahsvisuals"));

    private FuriahCommand() {
    }

    public static String usage() {
        return "/furiah [movehud | dummy [remove|jump|run|kill [crit]] | weapon [reload|play <clip>] | hooks | gui [check|overlay|colors]]";
    }

    /** Devolve true quando a mensagem era um comando deste mod (e ja foi tratada). */
    public static boolean handle(String message) {
        if (message == null) {
            return false;
        }
        String trimmed = message.trim();
        if (!trimmed.startsWith("/")) {
            return false;
        }
        String[] parts = trimmed.substring(1).split(" ");
        if (parts.length == 0 || !ALIASES.contains(parts[0].toLowerCase(Locale.ROOT))) {
            return false;
        }
        process(Arrays.copyOfRange(parts, 1, parts.length));
        return true;
    }

    public static void process(String[] args) {
        if (FuriahsVisuals.instance == null || !FuriahsVisuals.instance.isRunning()) {
            FuriahsVisuals.chat("Furiah's Visuals is not initialized.");
            return;
        }
        Minecraft mc = Minecraft.getMinecraft();
        if (args.length == 0) {
            FuriahsVisuals.instance.openMenuNextTick();
            return;
        }
        if ("movehud".equalsIgnoreCase(args[0]) || "hud".equalsIgnoreCase(args[0])) {
            if (mc.theWorld != null) {
                FuriahsVisuals.instance.openMoveHudNextTick();
            }
            return;
        }
        if ("hooks".equalsIgnoreCase(args[0])) {
            java.util.List<String> on = new java.util.ArrayList<String>(meowtils.furiahvisuals.hook.Hooks.INSTALLED);
            Collections.sort(on);
            FuriahsVisuals.chat("Hooks active (" + on.size() + "): " + (on.isEmpty() ? "none" : String.join(", ", on)));
            return;
        }
        if ("gui".equalsIgnoreCase(args[0])) {
            String what = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
            if (what.equals("check") && args.length > 2 && args[2].equalsIgnoreCase("island")) {
                if (!IslandCheck.start("the menu was not checked", 0)) {
                    FuriahsVisuals.chat("The island's check needs a world and the WaterMark on.");
                }
            } else if (what.equals("check")) {
                GuiCheck.request();
            } else if (what.equals("overlay")) {
                UiProbe.overlay = !UiProbe.overlay;
                FuriahsVisuals.chat(UiProbe.overlay
                    ? "GUI overlay on: the menu outlines every control and text, overlapping ones in red."
                    : "GUI overlay off.");
            } else if (what.equals("colors") || what.equals("colours")) {
                GuiColors.request();
            } else {
                FuriahsVisuals.chat("Usage: /furiah gui check [island] | overlay | colors");
            }
            return;
        }
        if ("weapon".equalsIgnoreCase(args[0]) || "weapons".equalsIgnoreCase(args[0])) {
            Module module = FuriahsVisuals.instance.getModules().get("weapons");
            if (module instanceof WeaponsModule) {
                FuriahsVisuals.chat(((WeaponsModule) module).command(Arrays.copyOfRange(args, 1, args.length)));
            }
            return;
        }
        if (!"dummy".equalsIgnoreCase(args[0])) {
            FuriahsVisuals.chat("Usage: " + usage());
            return;
        }
        String action = args.length > 1 ? args[1].toLowerCase(Locale.ROOT) : "";
        if (action.isEmpty() || action.equals("spawn")) {
            TestDummy.spawn(mc);
        } else if (action.equals("remove")) {
            TestDummy.remove(mc, true);
        } else if (action.equals("run")) {
            if (TestDummy.runAround(mc, Long.MAX_VALUE, true)) {
                FuriahsVisuals.chat("The test dummy runs circles around you to try Trails; /furiah dummy remove stops it.");
            }
        } else if (action.equals("kill")) {
            boolean crit = args.length > 2 && "crit".equalsIgnoreCase(args[2]);
            if (!mc.isSingleplayer()) {
                FuriahsVisuals.chat("The test dummy only works in singleplayer.");
            } else if (TestDummy.isDead()) {
                FuriahsVisuals.chat("The test dummy is already dead; it comes back in a moment.");
            } else if (!FuriahsVisuals.instance.getKillEffects().isEnabled()) {
                FuriahsVisuals.chat("Kill Effects is switched off.");
            } else {
                FuriahsVisuals.instance.getKillEffects().testKill(mc, crit);
            }
        } else if (action.equals("jump")) {
            BooleanSetting jumps = dummyJumpSetting();
            boolean on = !TestDummy.isJumping();
            if (jumps != null) {
                jumps.set(on);
            } else {
                TestDummy.setJumping(on);
            }
            FuriahsVisuals.chat(on ? "The test dummy now jumps every 2 seconds." : "The test dummy stopped jumping.");
        } else {
            FuriahsVisuals.chat("Usage: " + usage());
        }
    }

    private static BooleanSetting dummyJumpSetting() {
        Module module = FuriahsVisuals.instance.getModules().get("landing_impact");
        if (module == null) {
            return null;
        }
        for (Setting setting : module.getSettings()) {
            if (setting instanceof BooleanSetting && setting.getId().equals("dummyJumps")) {
                return (BooleanSetting) setting;
            }
        }
        return null;
    }
}