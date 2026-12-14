package meowtils.furiahvisuals.hook;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import meowtils.furiahvisuals.core.FuriahsVisuals;

/**
 * Traduz nomes MCP (usados no codigo-fonte) para os nomes reais das classes do
 * Minecraft no runtime.
 *
 * <p>No Forge os membros privados aparecem como {@code field_XXXX} / {@code func_XXXX}
 * (SRG). Sob Fabric/Ornithe o cliente e remapeado para o intermediary do Calamus
 * ({@code net/minecraft/unmapped/...} e {@code m_...}). A tabela
 * {@code /furiah_srg.txt} e gerada pelo build.gradle a partir de
 * {@code mcp-notch.srg} + {@code calamus-intermediary} e tem o formato:</p>
 *
 * <pre>F &lt;donoMCP&gt; &lt;nomeMCP&gt; &lt;donoRuntime&gt; &lt;nomeRuntime&gt;</pre>
 * <pre>M &lt;donoMCP&gt; &lt;nomeMCP&gt; &lt;donoRuntime&gt; &lt;nomeRuntime&gt;</pre>
 * <pre>C &lt;classeMCP&gt; &lt;classeRuntime&gt;</pre>
 *
 * <p>Sem a tabela, so os nomes MCP funcionam (ou seja, so no ambiente de
 * desenvolvimento com mappings nomeados).</p>
 */
public final class Srg {
   private static final Map<String, List<String>> FIELDS = new HashMap<>();
   private static final Map<String, List<String>> METHODS = new HashMap<>();
   private static final Map<String, String> CLASSES = new HashMap<>();
   private static boolean loaded;
   private static int entries;

   private Srg() {
   }

   private static synchronized void load() {
      if (loaded) {
         return;
      }
      loaded = true;
      try (InputStream in = Srg.class.getResourceAsStream("/furiah_srg.txt")) {
         if (in == null) {
            FuriahsVisuals.LOG.warn("Hooks: furiah_srg.txt is missing from the jar; private Minecraft members are only found by their MCP names (works in a named-mappings dev environment, NOT in a normal OneClient launch)");
            return;
         }
         BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
         String line;
         while ((line = r.readLine()) != null) {
            String[] p = line.trim().split(" ");
            if (p.length == 5) {
               Map<String, List<String>> target = p[0].equals("F") ? FIELDS : p[0].equals("M") ? METHODS : null;
               if (target == null) {
                  continue;
               }
               List<String> list = target.get(p[3] + "/" + p[2]);
               if (list == null) {
                  list = new ArrayList<>(1);
                  target.put(p[3] + "/" + p[2], list);
               }
               if (!list.contains(p[4])) {
                  list.add(p[4]);
               }
               entries++;
            } else if (p.length == 3 && p[0].equals("C")) {
               CLASSES.put(p[1], p[2]);
               entries++;
            }
         }
         FuriahsVisuals.LOG.info("Hooks: loaded {} MCP->runtime names", entries);
      } catch (Throwable t) {
         FuriahsVisuals.LOG.warn("Hooks: could not read furiah_srg.txt", t);
      }
   }

   /** Os nomes pedidos primeiro (MCP), depois os equivalentes no runtime. */
   public static String[] names(Class<?> owner, boolean method, String... names) {
      load();
      Set<String> out = new LinkedHashSet<>();
      for (String n : names) {
         out.add(n);
      }
      String base = owner.getName().replace('.', '/') + "/";
      Map<String, List<String>> table = method ? METHODS : FIELDS;
      for (String n : names) {
         List<String> runtime = table.get(base + n);
         if (runtime != null) {
            out.addAll(runtime);
         }
      }
      return out.toArray(new String[0]);
   }

   /**
    * Carrega uma classe do Minecraft a partir do nome MCP, resolvendo para o
    * nome intermediary quando a tabela estiver disponivel.
    */
   public static Class<?> classForName(String mcpName) throws ClassNotFoundException {
      load();
      String runtime = CLASSES.get(mcpName);
      return Class.forName(runtime != null ? runtime : mcpName, false, Srg.class.getClassLoader());
   }
}