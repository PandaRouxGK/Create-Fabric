package com.simibubi.create.content.trains.schedule;

import net.minecraft.client.gui.screens.MenuScreens;

public final class ScheduleClient {
    private ScheduleClient() {}
    public static void register() { com.simibubi.create.CreateClient.menuScreen(ScheduleMenu.TYPE, ScheduleScreen::new); }
}
