package top.andro.ender_goblin.util;

import net.minecraft.resources.ResourceLocation;
import top.andro.ender_goblin.Reference;

public class Utils {
    public static ResourceLocation resource(String name) {
        return ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, name);
    }
}
