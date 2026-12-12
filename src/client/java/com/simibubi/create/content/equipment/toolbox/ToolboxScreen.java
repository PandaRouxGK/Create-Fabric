package com.simibubi.create.content.equipment.toolbox;

import com.simibubi.create.content.trains.schedule.ScheduleTextures;
import com.simibubi.create.foundation.gui.widget.ScheduleWidget;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class ToolboxScreen extends AbstractContainerScreen<ToolboxMenu>{
    public ToolboxScreen(ToolboxMenu menu,Inventory inventory,Component title){super(menu,inventory,title,218,255);}
    @Override protected void init(){super.init();leftPos-=11;addRenderableWidget(new Button(leftPos+185,topPos+147,0,1,Component.translatable("gui.done"),()->minecraft.player.closeContainer()));addRenderableWidget(new Button(leftPos+111,topPos+69,11,3,Component.translatable("create.toolbox.depositBox"),()->ClientPlayNetworking.send(new ToolboxDisposeAllPacket(menu.contentHolder.getBlockPos(),menu.contentHolder.getUniqueId()))));}
    @Override public void extractBackground(GuiGraphicsExtractor gui){int mouseX=gui.mouseX(),mouseY=gui.mouseY();float partial=net.minecraft.client.Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);super.extractBackground(gui);ToolboxTextures.BOX.render(gui,leftPos+30,topPos);ToolboxTextures.PLAYER.render(gui,leftPos,topPos+147);ToolboxPortrait.extract(gui,menu.contentHolder,leftPos+268,topPos+183,partial);}
    @Override protected void extractLabels(GuiGraphicsExtractor gui){int mouseX=gui.mouseX(),mouseY=gui.mouseY();float partial=net.minecraft.client.Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);gui.text(font,title,45,4,0xFF592424,false);}
    @Override protected void extractSlots(GuiGraphicsExtractor gui){super.extractSlots(gui);for(Slot slot:menu.slots){if(!(slot instanceof ToolboxSlot))continue;if(slot.getContainerSlot()%4!=0)continue;int compartment=slot.getContainerSlot()/4;ItemStack sample=slot.getItem();if(sample.isEmpty())sample=menu.getFilter(compartment);if(sample.isEmpty())continue;gui.item(sample,leftPos+slot.x,topPos+slot.y);gui.itemDecorations(font,sample,leftPos+slot.x,topPos+slot.y,Integer.toString(menu.totalCountInCompartment(compartment)));}}
    @Override public void extractRenderState(GuiGraphicsExtractor gui){super.extractRenderState(gui);var hovered=getHoveredSlot();if(hovered!=null&&hovered.slot() instanceof ToolboxSlot slot&&slot.getItem().isEmpty()){ItemStack filter=menu.getFilter(slot.getContainerSlot()/4);if(!filter.isEmpty())gui.setTooltipForNextFrame(font,filter,gui.mouseX(),gui.mouseY());}}
    private static final class Button extends ScheduleWidget{
        private final int u,v;private final Runnable action;
        Button(int x,int y,int u,int v,Component label,Runnable action){super(x,y,18,18);this.u=u;this.v=v;this.action=action;toolTip.add(label);setMessage(label);}
        @Override public void onClick(MouseButtonEvent event,boolean twice){action.run();}
        @Override public boolean keyPressed(net.minecraft.client.input.KeyEvent event){if(active&&isVisible()&&event.isConfirmation()){action.run();return true;}return false;}
        @Override protected void extractWidgetRenderState(GuiGraphicsExtractor gui){int mouseX=gui.mouseX(),mouseY=gui.mouseY();float partial=net.minecraft.client.Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);((isHovered() || isFocused())?ScheduleTextures.BUTTON_HOVER:ScheduleTextures.BUTTON).render(gui,getX(),getY());ToolboxTextures.icon(gui,getX()+1,getY()+1,u,v);super.extractWidgetRenderState(gui);}
    }
}
