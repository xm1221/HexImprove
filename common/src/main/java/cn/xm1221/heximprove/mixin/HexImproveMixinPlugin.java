package cn.xm1221.heximprove.mixin;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Mixin config plugin that safely gates optional addon compatibility mixins before target classes load.
 *
 * <p>Naming convention: any mixin placed under {@code *.compat.<modid>.*} is only applied when
 * {@code <modid>} is present in the active mod loader (Fabric, Forge, or NeoForge). Individual
 * mixins can also be force-disabled via {@code -Dheximprove.disableMixin.<SimpleName>=true}.</p>
 */
public final class HexImproveMixinPlugin implements IMixinConfigPlugin {
    private static final Logger LOGGER = LogManager.getLogger("heximprove-mixin");
    private static final String COMPAT_MARKER = ".compat.";

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String simpleName = mixinClassName.substring(mixinClassName.lastIndexOf('.') + 1);
        if (Boolean.getBoolean("heximprove.disableMixin." + simpleName)) {
            LOGGER.info("Skipping mixin {} because -Dheximprove.disableMixin.{}=true", mixinClassName, simpleName);
            return false;
        }

        String compatModId = extractCompatModId(mixinClassName);
        if (compatModId != null) {
            boolean loaded = isModLoadedEarly(compatModId);
            if (!loaded) {
                LOGGER.debug("Skipping optional compat mixin {} (mod '{}' is not loaded)", mixinClassName, compatModId);
            }
            return loaded;
        }

        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    private static String extractCompatModId(String mixinClassName) {
        int idx = mixinClassName.indexOf(COMPAT_MARKER);
        if (idx < 0) {
            return null;
        }
        int modStart = idx + COMPAT_MARKER.length();
        int modEnd = mixinClassName.indexOf('.', modStart);
        if (modEnd <= modStart) {
            return null;
        }
        return mixinClassName.substring(modStart, modEnd);
    }

    /**
     * Checks mod presence safely during early Mixin initialization without touching Minecraft classes.
     */
    private static boolean isModLoadedEarly(String modId) {
        // 1. Fabric Loader
        try {
            Class<?> fabricLoader = Class.forName("net.fabricmc.loader.api.FabricLoader");
            Object instance = fabricLoader.getMethod("getInstance").invoke(null);
            Method isModLoaded = fabricLoader.getMethod("isModLoaded", String.class);
            return Boolean.TRUE.equals(isModLoaded.invoke(instance, modId));
        } catch (ReflectiveOperationException ignored) {
        }

        // 2. NeoForge LoadingModList (1.21+)
        if (checkLoadingModList("net.neoforged.fml.loading.LoadingModList", modId)) {
            return true;
        }

        // 3. Forge LoadingModList (1.20.1)
        return checkLoadingModList("net.minecraftforge.fml.loading.LoadingModList", modId);
    }

    private static boolean checkLoadingModList(String className, String modId) {
        try {
            Class<?> loadingModList = Class.forName(className);
            Object instance = loadingModList.getMethod("get").invoke(null);
            if (instance == null) {
                return false;
            }
            Object modFile = loadingModList.getMethod("getModFileById", String.class).invoke(instance, modId);
            return modFile != null;
        } catch (ReflectiveOperationException ignored) {
            return false;
        }
    }
}
