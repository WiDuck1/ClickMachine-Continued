package dev.shadowsoffire.clickmachine;

import dev.shadowsoffire.clickmachine.gui.ClickMachineScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = ClickMachine.MODID, dist = Dist.CLIENT)
public class ClickMachineClient {

    public ClickMachineClient(IEventBus bus) {
        var screens = DependentDeferredRegister.createMenuScreens(ClickMachine.MODID);
        screens.registerScreen(ClickMachine.CLICK_MACHINE_MENU, ClickMachineScreen::new);
        screens.register(bus);
    }
}
