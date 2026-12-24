package com.simibubi.create;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

import com.simibubi.create.content.contraptions.actors.seat.SeatBlock;
import com.simibubi.create.content.decoration.palettes.AllPaletteBlocks;
import com.simibubi.create.content.equipment.armor.BacktankUtil;
import com.simibubi.create.content.equipment.toolbox.ToolboxBlock;
import com.simibubi.create.content.kinetics.crank.ValveHandleBlock;
import com.simibubi.create.content.logistics.packagePort.postbox.PostboxBlock;
import com.simibubi.create.content.logistics.tableCloth.TableClothBlock;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/**
 * Creative tabs for the 26.4 port, organised in thematic Create tabs.
 *
 * <p>The 26.4 port has no registrate registry, so every tab keeps its items as explicit id lists. A tab
 * behaves like upstream's {@code RegistrateDisplayItemsGenerator}: items first (2D models), then block items,
 * then 3D items, then the before/after orderings and the visibility rules. Every item appears in exactly one
 * tab; coloured variants stay in the search tab only, like upstream. The tab bar order is alphabetical by
 * identifier path, because Fabric's creative tab pagination sorts modded tabs by id.
 */
public final class AllCreativeModeTabs {
  public static final ResourceKey<CreativeModeTab> AUTOMATION = key("automation");
  public static final ResourceKey<CreativeModeTab> EQUIPMENT = key("equipment");
  public static final ResourceKey<CreativeModeTab> FOOD = key("food");
  public static final ResourceKey<CreativeModeTab> KINETICS = key("kinetics");
  public static final ResourceKey<CreativeModeTab> LOGISTICS = key("logistics");
  public static final ResourceKey<CreativeModeTab> MATERIALS = key("materials");
  public static final ResourceKey<CreativeModeTab> PALETTES = key("palettes");
  public static final ResourceKey<CreativeModeTab> POWER = key("power");
  public static final ResourceKey<CreativeModeTab> REDSTONE = key("redstone");
  public static final ResourceKey<CreativeModeTab> TRAINS = key("trains");

  /** Set by the client during init; the server keeps the 2D default, like upstream's platform check. */
  private static Predicate<Item> isItem3D = item -> false;
  private static final List<String> AUTOMATION_ITEMS = List.of(
      "crafter_slot_cover","super_glue"
  );
  private static final List<String> AUTOMATION_BLOCKS = List.of(
      "mechanical_crafter","deployer","mechanical_drill","mechanical_saw","mechanical_harvester",
      "mechanical_plough","mechanical_roller","mechanical_arm","sticker","portable_storage_interface",
      "portable_fluid_interface","contraption_controls","cart_assembler","controller_rail","linear_chassis",
      "secondary_linear_chassis","radial_chassis","redstone_contact"
  );
  private static final List<String> EQUIPMENT_ITEMS = List.of(
      "goggles","wrench","minecart_coupling","crafting_blueprint","empty_schematic","schematic_and_quill",
      "copper_backtank","netherite_backtank","copper_diving_helmet","netherite_diving_helmet","copper_diving_boots",
      "netherite_diving_boots","cardboard_helmet","cardboard_chestplate","cardboard_leggings","cardboard_boots",
      "sand_paper","red_sand_paper","linked_controller","potato_cannon","extendo_grip","wand_of_symmetry",
      "handheld_worldshaper","tree_fertilizer","cardboard_sword","filter","attribute_filter","package_filter"
  );
  private static final List<String> EQUIPMENT_BLOCKS = List.of(
      "schematicannon","schematic_table","clipboard","white_toolbox","orange_toolbox","magenta_toolbox",
      "light_blue_toolbox","yellow_toolbox","lime_toolbox","pink_toolbox","gray_toolbox","light_gray_toolbox",
      "cyan_toolbox","purple_toolbox","blue_toolbox","brown_toolbox","green_toolbox","red_toolbox","black_toolbox"
  );
  private static final List<String> FOOD_ITEMS = List.of(
      "wheat_flour","dough","cinder_flour","blaze_cake_base","blaze_cake","creative_blaze_cake","bar_of_chocolate",
      "sweet_roll","chocolate_glazed_berries","honeyed_apple","builders_tea","honey_bucket","chocolate_bucket"
  );
  private static final List<String> KINETICS_ITEMS = List.of(
      "vertical_gearbox"
  );
  private static final List<String> KINETICS_BLOCKS = List.of(
      "shaft","cogwheel","large_cogwheel","gearbox","clutch","gearshift","encased_chain_drive",
      "adjustable_chain_gearshift","turntable","hand_crank","cuckoo_clock","millstone","crushing_wheel",
      "mechanical_press","mechanical_mixer","basin","mechanical_piston","sticky_mechanical_piston",
      "piston_extension_pole","gantry_carriage","gantry_shaft","mechanical_bearing","clockwork_bearing",
      "rope_pulley","elevator_pulley","rotation_speed_controller","speedometer","stressometer","wooden_bracket",
      "metal_bracket","sequenced_gearshift"
  );
  private static final List<String> LOGISTICS_ITEMS = List.of(
      "belt_connector","cardboard_package_12x12","cardboard_package_10x12","cardboard_package_10x8",
      "cardboard_package_12x10"
  );
  private static final List<String> LOGISTICS_BLOCKS = List.of(
      "chain_conveyor","depot","weighted_ejector","chute","smart_chute","andesite_funnel","brass_funnel",
      "andesite_tunnel","brass_tunnel","creative_crate","item_vault","item_hatch","packager","repackager",
      "package_frogport","white_postbox","orange_postbox","magenta_postbox","light_blue_postbox","yellow_postbox",
      "lime_postbox","pink_postbox","gray_postbox","light_gray_postbox","cyan_postbox","purple_postbox",
      "blue_postbox","brown_postbox","green_postbox","red_postbox","black_postbox","stock_link","stock_ticker",
      "redstone_requester","factory_gauge","white_table_cloth","orange_table_cloth","magenta_table_cloth",
      "light_blue_table_cloth","yellow_table_cloth","lime_table_cloth","pink_table_cloth","gray_table_cloth",
      "light_gray_table_cloth","cyan_table_cloth","purple_table_cloth","blue_table_cloth","brown_table_cloth",
      "green_table_cloth","red_table_cloth","black_table_cloth","andesite_table_cloth","brass_table_cloth",
      "copper_table_cloth","content_observer","stockpile_switch"
  );
  private static final List<String> MATERIALS_ITEMS = List.of(
      "rose_quartz","polished_rose_quartz","powdered_obsidian","sturdy_sheet","propeller","whisk","brass_hand",
      "electron_tube","transmitter","pulp","cardboard","precision_mechanism","raw_zinc","andesite_alloy",
      "zinc_ingot","brass_ingot","copper_nugget","zinc_nugget","brass_nugget","experience_nugget","copper_sheet",
      "brass_sheet","iron_sheet","golden_sheet","crushed_raw_iron","crushed_raw_gold","crushed_raw_copper",
      "crushed_raw_zinc","crushed_raw_osmium","crushed_raw_platinum","crushed_raw_silver","crushed_raw_tin",
      "crushed_raw_lead","crushed_raw_quicksilver","crushed_raw_aluminum","crushed_raw_uranium",
      "crushed_raw_nickel"
  );
  private static final List<String> PALETTE_BLOCKS = List.of(
      "tiled_glass","framed_glass","horizontal_framed_glass","vertical_framed_glass","tiled_glass_pane",
      "framed_glass_pane","horizontal_framed_glass_pane","vertical_framed_glass_pane","oak_window","spruce_window",
      "birch_window","jungle_window","acacia_window","dark_oak_window","mangrove_window","crimson_window",
      "warped_window","cherry_window","bamboo_window","ornate_iron_window","industrial_iron_window",
      "weathered_iron_window","oak_window_pane","spruce_window_pane","birch_window_pane","jungle_window_pane",
      "acacia_window_pane","dark_oak_window_pane","mangrove_window_pane","crimson_window_pane","warped_window_pane",
      "cherry_window_pane","bamboo_window_pane","ornate_iron_window_pane","industrial_iron_window_pane",
      "weathered_iron_window_pane","cut_granite","cut_granite_stairs","cut_granite_slab","cut_granite_wall",
      "polished_cut_granite","polished_cut_granite_stairs","polished_cut_granite_slab","polished_cut_granite_wall",
      "cut_granite_bricks","cut_granite_brick_stairs","cut_granite_brick_slab","cut_granite_brick_wall",
      "small_granite_bricks","small_granite_brick_stairs","small_granite_brick_slab","small_granite_brick_wall",
      "layered_granite","granite_pillar","cut_diorite","cut_diorite_stairs","cut_diorite_slab","cut_diorite_wall",
      "polished_cut_diorite","polished_cut_diorite_stairs","polished_cut_diorite_slab","polished_cut_diorite_wall",
      "cut_diorite_bricks","cut_diorite_brick_stairs","cut_diorite_brick_slab","cut_diorite_brick_wall",
      "small_diorite_bricks","small_diorite_brick_stairs","small_diorite_brick_slab","small_diorite_brick_wall",
      "layered_diorite","diorite_pillar","cut_andesite","cut_andesite_stairs","cut_andesite_slab",
      "cut_andesite_wall","polished_cut_andesite","polished_cut_andesite_stairs","polished_cut_andesite_slab",
      "polished_cut_andesite_wall","cut_andesite_bricks","cut_andesite_brick_stairs","cut_andesite_brick_slab",
      "cut_andesite_brick_wall","small_andesite_bricks","small_andesite_brick_stairs","small_andesite_brick_slab",
      "small_andesite_brick_wall","layered_andesite","andesite_pillar","cut_calcite","cut_calcite_stairs",
      "cut_calcite_slab","cut_calcite_wall","polished_cut_calcite","polished_cut_calcite_stairs",
      "polished_cut_calcite_slab","polished_cut_calcite_wall","cut_calcite_bricks","cut_calcite_brick_stairs",
      "cut_calcite_brick_slab","cut_calcite_brick_wall","small_calcite_bricks","small_calcite_brick_stairs",
      "small_calcite_brick_slab","small_calcite_brick_wall","layered_calcite","calcite_pillar","cut_dripstone",
      "cut_dripstone_stairs","cut_dripstone_slab","cut_dripstone_wall","polished_cut_dripstone",
      "polished_cut_dripstone_stairs","polished_cut_dripstone_slab","polished_cut_dripstone_wall",
      "cut_dripstone_bricks","cut_dripstone_brick_stairs","cut_dripstone_brick_slab","cut_dripstone_brick_wall",
      "small_dripstone_bricks","small_dripstone_brick_stairs","small_dripstone_brick_slab",
      "small_dripstone_brick_wall","layered_dripstone","dripstone_pillar","cut_deepslate","cut_deepslate_stairs",
      "cut_deepslate_slab","cut_deepslate_wall","polished_cut_deepslate","polished_cut_deepslate_stairs",
      "polished_cut_deepslate_slab","polished_cut_deepslate_wall","cut_deepslate_bricks",
      "cut_deepslate_brick_stairs","cut_deepslate_brick_slab","cut_deepslate_brick_wall","small_deepslate_bricks",
      "small_deepslate_brick_stairs","small_deepslate_brick_slab","small_deepslate_brick_wall","layered_deepslate",
      "deepslate_pillar","cut_tuff","cut_tuff_stairs","cut_tuff_slab","cut_tuff_wall","polished_cut_tuff",
      "polished_cut_tuff_stairs","polished_cut_tuff_slab","polished_cut_tuff_wall","cut_tuff_bricks",
      "cut_tuff_brick_stairs","cut_tuff_brick_slab","cut_tuff_brick_wall","small_tuff_bricks",
      "small_tuff_brick_stairs","small_tuff_brick_slab","small_tuff_brick_wall","layered_tuff","tuff_pillar",
      "asurine","cut_asurine","cut_asurine_stairs","cut_asurine_slab","cut_asurine_wall","polished_cut_asurine",
      "polished_cut_asurine_stairs","polished_cut_asurine_slab","polished_cut_asurine_wall","cut_asurine_bricks",
      "cut_asurine_brick_stairs","cut_asurine_brick_slab","cut_asurine_brick_wall","small_asurine_bricks",
      "small_asurine_brick_stairs","small_asurine_brick_slab","small_asurine_brick_wall","layered_asurine",
      "asurine_pillar","crimsite","cut_crimsite","cut_crimsite_stairs","cut_crimsite_slab","cut_crimsite_wall",
      "polished_cut_crimsite","polished_cut_crimsite_stairs","polished_cut_crimsite_slab",
      "polished_cut_crimsite_wall","cut_crimsite_bricks","cut_crimsite_brick_stairs","cut_crimsite_brick_slab",
      "cut_crimsite_brick_wall","small_crimsite_bricks","small_crimsite_brick_stairs","small_crimsite_brick_slab",
      "small_crimsite_brick_wall","layered_crimsite","crimsite_pillar","limestone","cut_limestone",
      "cut_limestone_stairs","cut_limestone_slab","cut_limestone_wall","polished_cut_limestone",
      "polished_cut_limestone_stairs","polished_cut_limestone_slab","polished_cut_limestone_wall",
      "cut_limestone_bricks","cut_limestone_brick_stairs","cut_limestone_brick_slab","cut_limestone_brick_wall",
      "small_limestone_bricks","small_limestone_brick_stairs","small_limestone_brick_slab",
      "small_limestone_brick_wall","layered_limestone","limestone_pillar","ochrum","cut_ochrum","cut_ochrum_stairs",
      "cut_ochrum_slab","cut_ochrum_wall","polished_cut_ochrum","polished_cut_ochrum_stairs",
      "polished_cut_ochrum_slab","polished_cut_ochrum_wall","cut_ochrum_bricks","cut_ochrum_brick_stairs",
      "cut_ochrum_brick_slab","cut_ochrum_brick_wall","small_ochrum_bricks","small_ochrum_brick_stairs",
      "small_ochrum_brick_slab","small_ochrum_brick_wall","layered_ochrum","ochrum_pillar","scoria","cut_scoria",
      "cut_scoria_stairs","cut_scoria_slab","cut_scoria_wall","polished_cut_scoria","polished_cut_scoria_stairs",
      "polished_cut_scoria_slab","polished_cut_scoria_wall","cut_scoria_bricks","cut_scoria_brick_stairs",
      "cut_scoria_brick_slab","cut_scoria_brick_wall","small_scoria_bricks","small_scoria_brick_stairs",
      "small_scoria_brick_slab","small_scoria_brick_wall","layered_scoria","scoria_pillar","scorchia",
      "cut_scorchia","cut_scorchia_stairs","cut_scorchia_slab","cut_scorchia_wall","polished_cut_scorchia",
      "polished_cut_scorchia_stairs","polished_cut_scorchia_slab","polished_cut_scorchia_wall",
      "cut_scorchia_bricks","cut_scorchia_brick_stairs","cut_scorchia_brick_slab","cut_scorchia_brick_wall",
      "small_scorchia_bricks","small_scorchia_brick_stairs","small_scorchia_brick_slab","small_scorchia_brick_wall",
      "layered_scorchia","scorchia_pillar","veridium","cut_veridium","cut_veridium_stairs","cut_veridium_slab",
      "cut_veridium_wall","polished_cut_veridium","polished_cut_veridium_stairs","polished_cut_veridium_slab",
      "polished_cut_veridium_wall","cut_veridium_bricks","cut_veridium_brick_stairs","cut_veridium_brick_slab",
      "cut_veridium_brick_wall","small_veridium_bricks","small_veridium_brick_stairs","small_veridium_brick_slab",
      "small_veridium_brick_wall","layered_veridium","veridium_pillar","andesite_casing","brass_casing",
      "copper_casing","andesite_ladder","andesite_bars","brass_ladder","brass_bars","copper_ladder","copper_bars",
      "andesite_scaffolding","brass_scaffolding","copper_scaffolding","metal_girder","copycat_step","copycat_panel",
      "white_seat","orange_seat","magenta_seat","light_blue_seat","yellow_seat","lime_seat","pink_seat","gray_seat",
      "light_gray_seat","cyan_seat","purple_seat","blue_seat","brown_seat","green_seat","red_seat","black_seat",
      "andesite_door","brass_door","copper_door","train_door","train_trapdoor","framed_glass_door",
      "framed_glass_trapdoor","zinc_ore","deepslate_zinc_ore","raw_zinc_block","zinc_block","andesite_alloy_block",
      "industrial_iron_block","weathered_iron_block","brass_block","cardboard_block","bound_cardboard_block",
      "experience_block","rose_quartz_block","rose_quartz_tiles","small_rose_quartz_tiles"
  );
  private static final List<String> POWER_ITEMS = List.of(
      "empty_blaze_burner"
  );
  private static final List<String> POWER_BLOCKS = List.of(
      "creative_motor","water_wheel","large_water_wheel","windmill_bearing","sail_frame","white_sail","encased_fan",
      "nozzle","blaze_burner","flywheel","steam_engine","steam_whistle","fluid_pipe","mechanical_pump",
      "smart_fluid_pipe","fluid_valve","copper_valve_handle","white_valve_handle","orange_valve_handle",
      "magenta_valve_handle","light_blue_valve_handle","yellow_valve_handle","lime_valve_handle",
      "pink_valve_handle","gray_valve_handle","light_gray_valve_handle","cyan_valve_handle","purple_valve_handle",
      "blue_valve_handle","brown_valve_handle","green_valve_handle","red_valve_handle","black_valve_handle",
      "fluid_tank","creative_fluid_tank","hose_pulley","item_drain","spout"
  );
  private static final List<String> REDSTONE_BLOCKS = List.of(
      "display_link","display_board","nixie_tube","rose_quartz_lamp","redstone_link","analog_lever","placard",
      "pulse_repeater","pulse_extender","pulse_timer","powered_latch","powered_toggle_latch","peculiar_bell",
      "haunted_bell","desk_bell"
  );
  private static final List<String> TRAINS_ITEMS = List.of(
      "schedule"
  );
  private static final List<String> TRAINS_BLOCKS = List.of(
      "track","railway_casing","track_station","track_signal","track_observer","controls"
  );

  private static final String[][] ORDERINGS = {
    {"before", "empty_blaze_burner", "blaze_burner"},
    {"before", "schedule", "track_station"},
    {"after", "vertical_gearbox", "gearbox"},
    {"after", "cardboard_package_12x12", "packager"},
    {"after", "cardboard_package_10x12", "packager"},
    {"after", "cardboard_package_10x8", "packager"},
    {"after", "cardboard_package_12x10", "packager"}
  };

  private record TabDefinition(ResourceKey<CreativeModeTab> key, Supplier<ItemStack> icon,
      List<String> items, List<String> blocks, boolean copperRoofs) {}

  private static final List<TabDefinition> TABS = List.of(
      new TabDefinition(AUTOMATION, () -> new ItemStack(AllBlocks.MECHANICAL_ARM.asItem()),
          AUTOMATION_ITEMS, AUTOMATION_BLOCKS, false),
      new TabDefinition(EQUIPMENT, () -> new ItemStack(AllItems.WRENCH),
          EQUIPMENT_ITEMS, EQUIPMENT_BLOCKS, false),
      new TabDefinition(FOOD, () -> new ItemStack(AllItems.BUILDERS_TEA),
          FOOD_ITEMS, List.of(), false),
      new TabDefinition(KINETICS, () -> new ItemStack(AllBlocks.COGWHEEL.asItem()),
          KINETICS_ITEMS, KINETICS_BLOCKS, false),
      new TabDefinition(LOGISTICS, () -> new ItemStack(AllBlocks.BRASS_FUNNEL.asItem()),
          LOGISTICS_ITEMS, LOGISTICS_BLOCKS, false),
      new TabDefinition(MATERIALS, () -> new ItemStack(AllItems.BRASS_INGOT),
          MATERIALS_ITEMS, List.of(), false),
      new TabDefinition(PALETTES, () -> new ItemStack(AllPaletteBlocks.ORNATE_IRON_WINDOW),
          List.of(), PALETTE_BLOCKS, true),
      new TabDefinition(POWER, () -> new ItemStack(AllBlocks.STEAM_ENGINE.asItem()),
          POWER_ITEMS, POWER_BLOCKS, false),
      new TabDefinition(REDSTONE, () -> new ItemStack(AllBlocks.ROSE_QUARTZ_LAMP.asItem()),
          List.of(), REDSTONE_BLOCKS, false),
      new TabDefinition(TRAINS, () -> new ItemStack(AllBlocks.TRACK.asItem()),
          TRAINS_ITEMS, TRAINS_BLOCKS, false));

  public static void register() {
    TABS.stream()
        .sorted(Comparator.comparing(tab -> tab.key().identifier().toString()))
        .forEach(tab -> Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tab.key(),
            FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.create." + tab.key().identifier().getPath()))
                .icon(tab.icon())
                .displayItems(new Generator(tab))
                .build()));
  }

  /** Client-only hook: upstream sorts by {@code BakedModel.isGui3d()}, 26.4 exposes the block-light flag instead. */
  public static void setItem3DTest(Predicate<Item> test) {
    isItem3D = test;
  }

  private static ResourceKey<CreativeModeTab> key(String path) {
    return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Create.asResource(path));
  }

  private static Item item(String id) {
    return BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath(Create.ID, id));
  }

  private static final class Generator implements CreativeModeTab.DisplayItemsGenerator {
    private final TabDefinition tab;

    private Generator(TabDefinition tab) {
      this.tab = tab;
    }

    @Override
    public void accept(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
      List<Item> items = new ArrayList<>();
      List<Item> threeDimensional = new ArrayList<>();

      for (String id : tab.items()) {
        Item item = item(id);
        if (item == null)
          continue;
        if (isItem3D.test(item))
          threeDimensional.add(item);
        else
          items.add(item);
      }

      for (String id : tab.blocks()) {
        Item item = item(id);
        if (item != null)
          items.add(item);
      }

      if (tab.copperRoofs()) {
        addCopperRoofs(items, AllBlocks.COPPER_SHINGLES);
        addCopperRoofs(items, AllBlocks.COPPER_TILES);
      }

      items.addAll(threeDimensional);
      applyOrderings(items);

      for (Item item : items)
        output.accept(stack(item), visibility(item));
    }
  }

  private static void addCopperRoofs(List<Item> items, com.simibubi.create.foundation.block.CopperBlockSet set) {
    for (Block block : set.blocks())
      items.add(block.asItem());
  }

  private static void applyOrderings(List<Item> items) {
    for (String[] ordering : ORDERINGS) {
      Item anchor = item(ordering[2]);
      int anchorIndex = anchor == null ? -1 : items.indexOf(anchor);
      if (anchorIndex == -1)
        continue;
      Item moved = item(ordering[1]);
      int itemIndex = moved == null ? -1 : items.indexOf(moved);
      if (itemIndex != -1) {
        items.remove(itemIndex);
        if (itemIndex < anchorIndex)
          anchorIndex--;
      }
      if (moved != null)
        items.add("after".equals(ordering[0]) ? anchorIndex + 1 : anchorIndex, moved);
    }
  }

  private static ItemStack stack(Item item) {
    ItemStack stack = new ItemStack(item);
    if (item == AllItems.COPPER_BACKTANK || item == AllItems.NETHERITE_BACKTANK)
      stack.set(AllDataComponents.BACKTANK_AIR, BacktankUtil.maxAirWithoutEnchants());
    return stack;
  }

  private static CreativeModeTab.TabVisibility visibility(Item item) {
    if (item == AllItems.BLAZE_CAKE_BASE)
      return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
    if (item instanceof BlockItem blockItem) {
      Block block = blockItem.getBlock();
      if (block instanceof ValveHandleBlock && AllBlocks.DYED_VALVE_HANDLES.containsValue(block))
        return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
      if (block instanceof SeatBlock seat && seat.getColor() != DyeColor.RED)
        return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
      if (block instanceof TableClothBlock cloth && AllBlocks.TABLE_CLOTHS.containsValue(block)
          && cloth.getColor() != DyeColor.RED)
        return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
      if (block instanceof PostboxBlock postbox && postbox.getColor() != DyeColor.WHITE)
        return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
      if (block instanceof ToolboxBlock toolbox && toolbox.getColor() != DyeColor.BROWN)
        return CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY;
    }
    return CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
  }

  private AllCreativeModeTabs() {}
}
