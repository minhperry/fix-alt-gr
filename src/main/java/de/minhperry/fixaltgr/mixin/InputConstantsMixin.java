package de.minhperry.fixaltgr.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import de.minhperry.fixaltgr.FixAltGrClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.TimeUnit;

@Mixin(InputConstants.class)
public class InputConstantsMixin {

	@Inject(at = @At(value = "HEAD"), method = "isKeyDown", cancellable = true)
	private static void isKeyDown(long window, int code, CallbackInfoReturnable<Boolean> cir) {
		if (code != 341) return;

		if (!FixAltGrClient.listener.ctrlPressed || FixAltGrClient.listener.altPressed) {
			cir.setReturnValue(false);
		} else {
			try {
				TimeUnit.MILLISECONDS.sleep(10);
			} catch (InterruptedException e) {
				FixAltGrClient.LOGGER.error("The isKeyDown sleep was interrupted!");
			}

			if (!FixAltGrClient.listener.ctrlPressed || FixAltGrClient.listener.altPressed) {
				cir.setReturnValue(false);
			} else cir.setReturnValue(true);
		}
	}
}
