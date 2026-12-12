package com.simibubi.create;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.content.logistics.depot.DepotRenderer;
import com.simibubi.create.content.processing.basin.BasinRenderer;
import com.simibubi.create.content.processing.burner.BlazeBurnerRenderer;
import com.simibubi.create.foundation.model.InlineMeshModel;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public final class CreateClient implements ClientModInitializer {
    public static final com.simibubi.create.content.equipment.zapper.ZapperRenderHandler ZAPPER_RENDER_HANDLER=com.simibubi.create.content.equipment.EquipmentClient.ZAPPER;
  public static final com.simibubi.create.content.schematics.client.ClientSchematicLoader SCHEMATIC_SENDER =
      com.simibubi.create.content.schematics.client.SchematicsClient.LOADER;
  public static final com.simibubi.create.content.schematics.client.SchematicHandler SCHEMATIC_HANDLER =
      com.simibubi.create.content.schematics.client.SchematicsClient.HANDLER;
  public static final com.simibubi.create.content.schematics.client.SchematicAndQuillHandler SCHEMATIC_AND_QUILL_HANDLER =
      com.simibubi.create.content.schematics.client.SchematicsClient.QUILL;
  @Override
  public void onInitializeClient() {
    AllCreativeModeTabs.setItem3DTest(item -> {
      var state = new net.minecraft.client.renderer.item.ItemStackRenderState();
      net.minecraft.client.Minecraft.getInstance()
          .getItemModelResolver()
          .updateForTopItem(state, new net.minecraft.world.item.ItemStack(item),
              net.minecraft.world.item.ItemDisplayContext.GUI, null, null, 0);
      return state.usesBlockLight();
    });
    com.simibubi.create.infrastructure.config.ClientConfigHooks.register();
    AllKeys.register();
    com.simibubi.create.content.logistics.filter.FilterItemTooltip.setShiftDown(AllKeys::shiftDown);
    com.simibubi.create.infrastructure.gui.OpenCreateMenuButton.register();
    com.simibubi.create.infrastructure.gui.CreateMenuArtwork.register();
    net.createmod.ponder.Ponder.registerEngineFoundation();
    net.createmod.ponder.command.SimplePonderActions.register();
    com.simibubi.create.foundation.ponder.CreatePonderPlugin.register();
    com.simibubi.create.foundation.sound.SoundScapes.register();
    com.simibubi.create.content.trains.CameraDistanceModifier.register();
    com.simibubi.create.content.legacy.ChromaticCompoundColor.register();
    com.simibubi.create.content.logistics.itemHatch.ItemHatchModels.register();
    blockEntityRenderer(AllBlockEntityTypes.ITEM_HATCH,com.simibubi.create.content.logistics.itemHatch.ItemHatchRenderer::new);
    com.simibubi.create.content.equipment.tool.CardboardSwordClient.register();
    com.simibubi.create.content.equipment.blueprint.BlueprintClient.register();
    com.simibubi.create.content.equipment.blueprint.BlueprintRenderer.register();
    com.simibubi.create.content.decoration.copycat.CopycatModel.register();
    com.simibubi.create.content.schematics.client.SchematicsClient.register();
    com.simibubi.create.content.equipment.EquipmentClient.register();
    blockEntityRenderer(AllBlockEntityTypes.CUCKOO_CLOCK,com.simibubi.create.content.kinetics.clock.CuckooClockRenderer::new);
    com.simibubi.create.content.equipment.toolbox.ToolboxHandlerClient.register();
    com.simibubi.create.content.contraptions.wrench.RadialWrenchHandler.register();
    com.simibubi.create.foundation.placement.KineticPlacementPreview.register();
    com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelPlacementClient.register();
    com.simibubi.create.content.redstone.displayLink.DisplayLinkClient.register();
    com.simibubi.create.content.trains.track.TrackModel.register();
    com.simibubi.create.content.trains.track.TrackPlacementPreview.register();
    com.simibubi.create.content.trains.graph.sync.RailwayGraphClient.register();
    com.simibubi.create.content.trains.graph.TrackGraphVisualizer.register();
    com.simibubi.create.content.trains.bogey.BogeyRenderers.registerStandard();
    blockEntityRenderer(
        AllBlockEntityTypes.BOGEY,
        com.simibubi.create.content.trains.bogey.BogeyBlockEntityRenderer::new);
    com.simibubi.create.content.decoration.girder.GirderModels.register();
    com.simibubi.create.content.redstone.nixieTube.NixieTubeModel.register();
    com.simibubi.create.content.redstone.nixieTube.NixieSignalModels.register();
    blockEntityRenderer(
        AllBlockEntityTypes.NIXIE_TUBE,
        com.simibubi.create.content.redstone.nixieTube.NixieTubeRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PLACARD,
        com.simibubi.create.content.decoration.placard.PlacardRenderer::new);
    com.simibubi.create.content.trains.display.FlapDisplayModel.register();
    blockEntityRenderer(
        AllBlockEntityTypes.FLAP_DISPLAY,
        com.simibubi.create.content.trains.display.FlapDisplayRenderer::new);
    com.simibubi.create.content.trains.station.StationClient.register();
    com.simibubi.create.content.trains.schedule.ScheduleClient.register();
    com.simibubi.create.content.trains.signal.SignalClient.register();
    blockEntityRenderer(
        AllBlockEntityTypes.TRACK_STATION,
        com.simibubi.create.content.trains.station.StationRenderer::new);
    com.simibubi.create.content.trains.track.TrackModels.register();
    blockEntityRenderer(
        AllBlockEntityTypes.TRACK, com.simibubi.create.content.trains.track.TrackRenderer::new);
    com.simibubi.create.content.trains.track.TrackBlockOutline.register();
    com.simibubi.create.content.trains.track.CurvedTrackInteraction.register();
    com.simibubi.create.content.decoration.palettes.RailwayGlassCTModel.register();
    com.simibubi.create.content.redstone.diodes.BrassDiodeSettingsClient.register();
    com.simibubi.create.content.contraptions.gantry.GantryClient.register();
    com.simibubi.create.content.contraptions.elevator.ElevatorControlsHandler.register();
    entityRenderer(
        AllEntityTypes.GANTRY_CONTRAPTION,
        com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ROPE_PULLEY,
        com.simibubi.create.content.contraptions.pulley.PulleyRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ELEVATOR_PULLEY,
        com.simibubi.create.content.contraptions.elevator.ElevatorPulleyRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.GANTRY_SHAFT,
        com.simibubi.create.content.kinetics.gantry.GantryShaftRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.GANTRY_PINION,
        com.simibubi.create.content.contraptions.gantry.GantryCarriageRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PULSE_EXTENDER,
        com.simibubi.create.content.redstone.diodes.BrassDiodeRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PULSE_REPEATER,
        com.simibubi.create.content.redstone.diodes.BrassDiodeRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PULSE_TIMER,
        com.simibubi.create.content.redstone.diodes.BrassDiodeRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ANALOG_LEVER,
        com.simibubi.create.content.redstone.analogLever.AnalogLeverRenderer::new);

    entityRenderer(
        AllEntityTypes.ORIENTED_CONTRAPTION,
        com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer::new);
    entityRenderer(
        AllEntityTypes.LINEAR_CONTRAPTION,
        com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_PISTON,
        com.simibubi.create.content.contraptions.piston.MechanicalPistonRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SEQUENCED_GEARSHIFT, KineticBlockEntityRenderer::new);
    com.simibubi.create.content.contraptions.piston.PistonSettingsClient.register();
    menuScreen(
        com.simibubi.create.content.kinetics.transmission.sequencer.SequencedGearshiftMenu.TYPE,
        com.simibubi.create.content.kinetics.transmission.sequencer.SequencedGearshiftScreen::new);
    com.simibubi.create.content.decoration.slidingDoor.DoorClient.register();
    blockEntityRenderer(
        AllBlockEntityTypes.WINDMILL_BEARING,
        com.simibubi.create.content.contraptions.bearing.BearingRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.CLOCKWORK_BEARING,
        com.simibubi.create.content.contraptions.bearing.BearingRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.STICKER,
        com.simibubi.create.content.contraptions.chassis.StickerRenderer::new);
    com.simibubi.create.content.contraptions.chassis.ChassisSettingsClient.register();
    blockEntityRenderer(
        AllBlockEntityTypes.REDSTONE_LINK,
        com.simibubi.create.content.redstone.link.LinkRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.LECTERN_CONTROLLER,
        com.simibubi.create.content.redstone.link.controller.LecternControllerRenderer::new);
    menuScreen(
        com.simibubi.create.content.redstone.link.controller.LinkedControllerMenu.TYPE,
        com.simibubi.create.content.redstone.link.controller.LinkedControllerScreen::new);
    com.simibubi.create.content.redstone.link.controller.LinkedControllerClientHandler.register();
    com.simibubi.create.content.redstone.link.LinkClientOverlay.register();
    blockEntityRenderer(
        AllBlockEntityTypes.SLIDING_DOOR,
        com.simibubi.create.content.decoration.slidingDoor.SlidingDoorRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.CONTRAPTION_CONTROLS,
        com.simibubi
                .create
                .content
                .contraptions
                .actors
                .contraptionControls
                .ContraptionControlsRenderer
            ::new);
    com.simibubi.create.content.equipment.bell.BellEffects.register();
    blockEntityRenderer(
        AllBlockEntityTypes.PECULIAR_BELL,
        com.simibubi.create.content.equipment.bell.BellRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.HAUNTED_BELL,
        com.simibubi.create.content.equipment.bell.BellRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.DESK_BELL,
        com.simibubi.create.content.redstone.deskBell.DeskBellRenderer::new);
    var particles =
        net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance();
    particles.register(
        AllParticleTypes.SOUL,
        com.simibubi.create.content.equipment.bell.SoulParticle.Factory::new);
    particles.register(
        AllParticleTypes.SOUL_PERIMETER,
        com.simibubi.create.content.equipment.bell.SoulParticle.Factory::new);
    particles.register(
        AllParticleTypes.SOUL_EXPANDING_PERIMETER,
        com.simibubi.create.content.equipment.bell.SoulParticle.Factory::new);
    particles.register(
        AllParticleTypes.SOUL_BASE,
        com.simibubi.create.content.equipment.bell.SoulBaseParticle.Factory::new);
    AllMovementRenderers.register();
    com.simibubi.create.content.contraptions.ContraptionClient.register();
    com.simibubi.create.content.contraptions.minecart.MinecartControllerClient.register();
    com.simibubi.create.content.contraptions.minecart.CouplingHandlerClient.register();
    com.simibubi.create.content.contraptions.minecart.CouplingRenderer.register();
    com.simibubi.create.content.contraptions.mounted.CartAssemblerSettingsClient.register();
    net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry.register(java.util.List.of(net.minecraft.client.color.block.BlockTintSources.redstone()),AllBlocks.CONTROLLER_RAIL);
    com.simibubi.create.content.contraptions.actors.seat.ContraptionPlayerPassengerRotation
        .register();
    entityRenderer(
        AllEntityTypes.CONTROLLED_CONTRAPTION,
        com.simibubi.create.content.contraptions.render.ContraptionEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_BEARING,
        com.simibubi.create.content.contraptions.bearing.BearingRenderer::new);
    com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorRenderer.register();
    com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorRidingHandler.register();
    com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorOverlay.register();
    com.simibubi.create.content.contraptions.glue.SuperGlueSelectionHandler.register();
    entityRenderer(
        AllEntityTypes.SUPER_GLUE,
        com.simibubi.create.content.contraptions.glue.SuperGlueRenderer::new);
    com.simibubi.create.content.trains.TrainMailModels.register();
    blockEntityRenderer(
        AllBlockEntityTypes.PACKAGE_POSTBOX,
        com.simibubi.create.content.logistics.packagePort.postbox.PostboxRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.TRACK_OBSERVER,
        com.simibubi.create.content.trains.observer.TrackObserverRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PACKAGE_FROGPORT,
        com.simibubi.create.content.logistics.packagePort.frogport.FrogportRenderer::new);
    menuScreen(
        com.simibubi.create.content.logistics.packagePort.PackagePortMenu.TYPE,
        com.simibubi.create.content.logistics.packagePort.PackagePortScreen::new);
    com.simibubi.create.content.equipment.hats.EntityHats.register();
    com.simibubi.create.content.logistics.stockTicker.StockKeeperPortrait.register();
    com.simibubi.create.content.logistics.stockTicker.StockTickerPaymentInspectionClient.register();
    com.simibubi.create.content.logistics.tableCloth.TableClothModel.register();
    com.simibubi.create.content.logistics.tableCloth.TableClothOverlayRenderer.register();
    blockEntityRenderer(
        AllBlockEntityTypes.TABLE_CLOTH,
        com.simibubi.create.content.logistics.tableCloth.TableClothRenderer::new);
    com.simibubi.create.content.logistics.redstoneRequester.RedstoneRequesterScreen.register();
    com.simibubi.create.content.logistics.stockTicker.StockTickerScreen.register();
    blockEntityRenderer(
        AllBlockEntityTypes.FACTORY_PANEL,
        com.simibubi.create.content.logistics.factoryBoard.FactoryPanelRenderer::new);
    menuScreen(
        com.simibubi.create.content.logistics.factoryBoard.FactoryPanelMenu.TYPE,
        com.simibubi.create.content.logistics.factoryBoard.FactoryPanelScreen::new);
    com.simibubi.create.content.logistics.factoryBoard.FactoryPanelConnectionHandler.register();
    blockEntityRenderer(
        AllBlockEntityTypes.PACKAGER_LINK,
        com.simibubi.create.content.logistics.packagerLink.PackagerLinkRenderer::new);
    net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance()
        .register(
            AllParticleTypes.WIFI,
            com.simibubi.create.content.logistics.packagerLink.WiFiParticle.Factory::new);
    com.simibubi.create.content.logistics.vault.ItemVaultModel.register();
    blockEntityRenderer(
        AllBlockEntityTypes.CREATIVE_CRATE,
        com.simibubi.create.content.logistics.crate.CreativeCrateRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PACKAGER,
        com.simibubi.create.content.logistics.packager.PackagerRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.REPACKAGER,
        com.simibubi.create.content.logistics.packager.PackagerRenderer::new);
    com.simibubi.create.content.logistics.box.PackageRenderer.register();
    entityRenderer(
        AllEntityTypes.SEAT,
        com.simibubi.create.content.contraptions.actors.seat.SeatRenderer::new);
    menuScreen(
        com.simibubi.create.content.logistics.filter.PackageFilterMenu.TYPE,
        com.simibubi.create.content.logistics.filter.PackageFilterScreen::new);
    com.simibubi.create.content.logistics.filter.AttributeFilterScreen.register();
    menuScreen(
        com.simibubi.create.content.logistics.filter.FilterMenu.TYPE,
        com.simibubi.create.content.logistics.filter.FilterScreen::new);
    menuScreen(
        com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchMenu.TYPE,
        com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchScreen::new);
    blockEntityRenderer(
        AllBlockEntityTypes.THRESHOLD_SWITCH,
        com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchRenderer::new);
    AllFluidModels.register();
    com.simibubi.create.content.processing.sequenced.SequencedAssemblyTooltip.register();
    com.simibubi.create.content.kinetics.motor.KineticSpeedSettingsClient.register();
    com.simibubi.create.foundation.blockEntity.behaviour.FilteringSettingsClient.register();
    com.simibubi.create.content.contraptions.actors.roller.RollerSettingsClient.register();
    com.simibubi.create.content.logistics.tunnel.TunnelSettingsClient.register();
    com.simibubi.create.content.logistics.tunnel.BrassTunnelModel.register();
    com.simibubi.create.content.equipment.goggles.GoggleOverlayRenderer.register();
    com.simibubi.create.content.kinetics.gauge.GaugeObservationClient.register();
    com.simibubi.create.content.decoration.steamWhistle.WhistleModel.register();
    com.simibubi.create.content.decoration.steamWhistle.WhistleBlockEntity.CLIENT_TICK =
        com.simibubi.create.content.decoration.steamWhistle.WhistleEffects::tick;
    blockEntityRenderer(
        AllBlockEntityTypes.STEAM_WHISTLE,
        com.simibubi.create.content.decoration.steamWhistle.WhistleRenderer::new);
    net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance()
        .register(
            AllParticleTypes.AIR, com.simibubi.create.foundation.particle.AirParticle.Factory::new);
    net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance()
        .register(
            AllParticleTypes.AIR_FLOW,
            com.simibubi.create.content.kinetics.fan.AirFlowParticle.Factory::new);
    net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance()
        .register(
            AllParticleTypes.STEAM_JET,
            com.simibubi.create.content.kinetics.steamEngine.SteamJetParticle.Factory::new);
    net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry.getInstance()
        .register(
            AllParticleTypes.CUBE, com.simibubi.create.content.trains.CubeParticle.Factory::new);
    com.simibubi.create.content.kinetics.steamEngine.SteamEngineBlockEntity.CLIENT_TICK =
        com.simibubi.create.content.kinetics.steamEngine.SteamEngineEffects::tick;
    com.simibubi.create.content.decoration.palettes.PaletteCTModel.register();
    com.simibubi.create.content.decoration.palettes.WindowRoofCTModel.register();
    InlineMeshModel.register();
    com.simibubi.create.content.fluids.tank.FluidTankModel.register();
    blockEntityRenderer(
        AllBlockEntityTypes.FLUID_TANK,
        com.simibubi.create.content.fluids.tank.FluidTankRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.CREATIVE_FLUID_TANK,
        com.simibubi.create.content.fluids.tank.FluidTankRenderer::new);
    AllPartialModels.register();
    com.simibubi.create.content.equipment.symmetryWand.SymmetryWandClient.register();
    com.simibubi.create.content.kinetics.NativeKineticsClient.register();
    com.simibubi.create.content.decoration.NativeDecorationCTModel.register();
    blockEntityRenderer(AllBlockEntityTypes.FLUID_PIPE,com.simibubi.create.content.decoration.bracket.BracketRenderer::new);
    com.simibubi.create.content.trains.entity.TrainClient.register();
    blockEntityRenderer(
        AllBlockEntityTypes.STEAM_ENGINE,
        com.simibubi.create.content.kinetics.steamEngine.SteamEngineRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.POWERED_SHAFT, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ROTATION_SPEED_CONTROLLER, KineticBlockEntityRenderer::new);
    com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPointHandler.register();
    blockEntityRenderer(AllBlockEntityTypes.MECHANICAL_ARM,com.simibubi.create.content.kinetics.mechanicalArm.ArmRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.DEPLOYER,
        com.simibubi.create.content.kinetics.deployer.DeployerRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.SPEEDOMETER, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.STRESSOMETER, KineticBlockEntityRenderer::new);
    com.simibubi.create.content.kinetics.crafter.CrafterCTModel.register();
    blockEntityRenderer(AllBlockEntityTypes.KINETIC, KineticBlockEntityRenderer::new);
    for (var type :
        java.util.List.of(
            AllBlockEntityTypes.BRACKETED_KINETIC,
            AllBlockEntityTypes.MOTOR,
            AllBlockEntityTypes.HAND_CRANK,
            AllBlockEntityTypes.GEARSHIFT,
            AllBlockEntityTypes.CLUTCH,
            AllBlockEntityTypes.GEARBOX,
            AllBlockEntityTypes.ADJUSTABLE_CHAIN_GEARSHIFT)) {
      blockEntityRenderer(type, KineticBlockEntityRenderer::new);
    }
    blockEntityRenderer(AllBlockEntityTypes.MILLSTONE, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_PRESS, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SMART_OBSERVER,
        com.simibubi.create.content.redstone.smartObserver.SmartObserverRenderer::new);
    com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchScreen.register();
    blockEntityRenderer(
        AllBlockEntityTypes.CHUTE, com.simibubi.create.content.logistics.chute.ChuteRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SMART_CHUTE,
        com.simibubi.create.content.logistics.chute.ChuteRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ANDESITE_TUNNEL,
        com.simibubi.create.content.logistics.tunnel.BeltTunnelRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.BRASS_TUNNEL,
        com.simibubi.create.content.logistics.tunnel.BeltTunnelRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.FUNNEL,
        com.simibubi.create.content.logistics.funnel.FunnelRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.DEPOT, DepotRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.WEIGHTED_EJECTOR,com.simibubi.create.content.logistics.depot.EjectorRenderer::new);
    com.simibubi.create.content.logistics.depot.EjectorTargetHandler.register();
    blockEntityRenderer(AllBlockEntityTypes.WATER_WHEEL, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.LARGE_WATER_WHEEL, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_MIXER, KineticBlockEntityRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.BASIN, BasinRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.HEATER, BlazeBurnerRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.ENCASED_FAN, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.BELT, com.simibubi.create.content.kinetics.belt.BeltRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.CRUSHING_WHEEL, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_CRAFTER,
        com.simibubi.create.content.kinetics.crafter.MechanicalCrafterRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PORTABLE_STORAGE_INTERFACE,
        com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.PORTABLE_FLUID_INTERFACE,
        com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_ROLLER,
        com.simibubi.create.content.contraptions.actors.roller.RollerRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.HARVESTER,
        com.simibubi.create.content.contraptions.actors.harvester.HarvesterRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.DRILL,
        com.simibubi.create.content.kinetics.base.CuttingToolRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SAW,
        com.simibubi.create.content.kinetics.base.CuttingToolRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.MECHANICAL_PUMP, KineticBlockEntityRenderer::new);
    blockEntityRenderer(AllBlockEntityTypes.FLUID_VALVE, KineticBlockEntityRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SMART_FLUID_PIPE,
        com.simibubi.create.content.fluids.pipes.SmartFluidPipeRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.SPOUT, com.simibubi.create.content.fluids.spout.SpoutRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.ITEM_DRAIN,
        com.simibubi.create.content.fluids.drain.ItemDrainRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.HOSE_PULLEY,
        com.simibubi.create.content.fluids.hosePulley.HosePulleyRenderer::new);
    blockEntityRenderer(
        AllBlockEntityTypes.STRAIGHT_PIPE,
        com.simibubi.create.content.fluids.pipes.TransparentStraightPipeRenderer::new);
    com.simibubi.create.content.fluids.PipeAttachmentModel.register();
  }

  // 26.4 fills the renderer registries from client registries during bootstrap, and client mod init
  // runs before that bootstrap. The registrations are collected here and flushed into the real
  // registries by the bootstrap mixins.
  private static final java.util.Map<net.minecraft.world.level.block.entity.BlockEntityType<?>,
      net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>> PENDING_BLOCK_ENTITY_RENDERERS =
      new java.util.LinkedHashMap<>();
  private static final java.util.Map<net.minecraft.world.entity.EntityType<?>,
      net.minecraft.client.renderer.entity.EntityRendererProvider<?>> PENDING_ENTITY_RENDERERS =
      new java.util.LinkedHashMap<>();
  private static final java.util.Map<net.minecraft.world.inventory.MenuType<?>,
      net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?>> PENDING_MENU_SCREENS =
      new java.util.LinkedHashMap<>();

  private static net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>> BLOCK_ENTITY_RENDERER_REGISTRY;
  private static net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.entity.EntityRendererProvider<?>> ENTITY_RENDERER_REGISTRY;
  private static net.minecraft.core.WritableRegistry<net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?>> MENU_SCREEN_REGISTRY;

  /** 26.4 refuses one provider instance under two keys, so every key gets its own delegate object. */
  @SuppressWarnings({"unchecked","rawtypes"})
  private static net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>
      freshBlockEntityRenderer(net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?> provider) {
    net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider raw = provider;
    return new net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider() {
      @Override public net.minecraft.client.renderer.blockentity.BlockEntityRenderer create(
          net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context context) {
        return raw.create(context);
      }
    };
  }

  @SuppressWarnings({"unchecked","rawtypes"})
  private static net.minecraft.client.renderer.entity.EntityRendererProvider<?>
      freshEntityRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider<?> provider) {
    net.minecraft.client.renderer.entity.EntityRendererProvider raw = provider;
    return new net.minecraft.client.renderer.entity.EntityRendererProvider() {
      @Override public net.minecraft.client.renderer.entity.EntityRenderer create(
          net.minecraft.client.renderer.entity.EntityRendererProvider.Context context) {
        return raw.create(context);
      }
    };
  }

  @SuppressWarnings({"unchecked","rawtypes"})
  private static net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?>
      freshMenuScreen(net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?> constructor) {
    net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor raw = constructor;
    return new net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor() {
      @Override public net.minecraft.client.gui.screens.Screen create(
          net.minecraft.world.inventory.AbstractContainerMenu menu,
          net.minecraft.world.entity.player.Inventory inventory,
          net.minecraft.network.chat.Component title) {
        return raw.create(menu, inventory, title);
      }
    };
  }

  private static void registerBlockEntityRenderer(net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>> registry,
      net.minecraft.world.level.block.entity.BlockEntityType<?> type,
      net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?> provider) {
    net.minecraft.core.Registry.register(registry,
        net.minecraft.resources.ResourceKey.create(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER,
            net.minecraft.core.registries.BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)), freshBlockEntityRenderer(provider));
  }

  private static void registerEntityRenderer(net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.entity.EntityRendererProvider<?>> registry,
      net.minecraft.world.entity.EntityType<?> type, net.minecraft.client.renderer.entity.EntityRendererProvider<?> provider) {
    net.minecraft.core.Registry.register(registry,
        net.minecraft.resources.ResourceKey.create(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER,
            net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type)), freshEntityRenderer(provider));
  }

  private static void registerMenuScreen(net.minecraft.core.WritableRegistry<net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?>> registry,
      net.minecraft.world.inventory.MenuType<?> type, net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?> constructor) {
    net.minecraft.core.Registry.register(registry,
        net.minecraft.resources.ResourceKey.create(net.minecraft.client.core.registries.ClientRegistries.MENU_SCREEN,
            net.minecraft.core.registries.BuiltInRegistries.MENU.getKey(type)), freshMenuScreen(constructor));
  }

  public static <T extends net.minecraft.world.level.block.entity.BlockEntity, S extends net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState>
      void blockEntityRenderer(net.minecraft.world.level.block.entity.BlockEntityType<? extends T> type,
          net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<T,S> provider) {
    PENDING_BLOCK_ENTITY_RENDERERS.put(type, provider);
    if (BLOCK_ENTITY_RENDERER_REGISTRY != null) registerBlockEntityRenderer(BLOCK_ENTITY_RENDERER_REGISTRY, type, provider);
  }

  public static <T extends net.minecraft.world.entity.Entity> void entityRenderer(
      net.minecraft.world.entity.EntityType<? extends T> type,
      net.minecraft.client.renderer.entity.EntityRendererProvider<T> provider) {
    PENDING_ENTITY_RENDERERS.put(type, provider);
    if (ENTITY_RENDERER_REGISTRY != null) registerEntityRenderer(ENTITY_RENDERER_REGISTRY, type, provider);
  }

  public static <M extends net.minecraft.world.inventory.AbstractContainerMenu, U extends net.minecraft.client.gui.screens.Screen & net.minecraft.client.gui.screens.inventory.MenuAccess<M>>
      void menuScreen(net.minecraft.world.inventory.MenuType<? extends M> type,
          net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<M,U> constructor) {
    PENDING_MENU_SCREENS.put(type, constructor);
    if (MENU_SCREEN_REGISTRY != null) registerMenuScreen(MENU_SCREEN_REGISTRY, type, constructor);
  }

  public static void bootstrapBlockEntityRenderers(net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>> registry) {
    BLOCK_ENTITY_RENDERER_REGISTRY = registry;
    PENDING_BLOCK_ENTITY_RENDERERS.forEach((type, provider) -> registerBlockEntityRenderer(registry, type, provider));
  }

  public static void bootstrapEntityRenderers(net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.entity.EntityRendererProvider<?>> registry) {
    ENTITY_RENDERER_REGISTRY = registry;
    PENDING_ENTITY_RENDERERS.forEach((type, provider) -> registerEntityRenderer(registry, type, provider));
  }

  public static void bootstrapMenuScreens(net.minecraft.core.WritableRegistry<net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?,?>> registry) {
    MENU_SCREEN_REGISTRY = registry;
    PENDING_MENU_SCREENS.forEach((type, constructor) -> registerMenuScreen(registry, type, constructor));
  }
}
