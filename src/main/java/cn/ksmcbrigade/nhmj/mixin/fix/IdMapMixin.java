package cn.ksmcbrigade.nhmj.mixin.fix;

import net.minecraft.core.IdMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(IdMap.class)
public interface IdMapMixin<T> extends Iterable<T> {
    @Shadow
    int getId(T t);

    /**
     * @author KSmc_brigade
     * @reason re
     */
    @Overwrite
    default int getIdOrThrow(T value) {
        int i = this.getId(value);
        if (i == -1) {
            return 0;
        } else {
            return i;
        }
    }
}
