package cn.ksmcbrigade.nhmj.mixin.reg;

import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MappedRegistry.class)
public abstract class NeoRegistryMixin {
    @Shadow
    @Deprecated
    public abstract void unfreeze();

    @Shadow
    public boolean frozen;

    @Inject(method = "freeze",at = @At("TAIL"))
    public void nonFreeze(CallbackInfoReturnable<Registry> cir){
        this.unfreeze();
        this.frozen = false;
    }
}
