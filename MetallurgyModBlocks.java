package net.mcreator.metallurgy.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.level.block.Block;

import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.block.*;

public class MetallurgyModBlocks {

	public static final DeferredRegister<Block> REGISTRY =
			DeferredRegister.create(ForgeRegistries.BLOCKS, MetallurgyMod.MODID);

	/* ===================================================== */
	/* ========================= ORES ====================== */
	/* ===================================================== */

	public static final RegistryObject<Block> ADAMANTINE_ORE = REGISTRY.register("adamantine_ore", AdamantineOreBlock::new);
	public static final RegistryObject<Block> ALDUORITE_ORE = REGISTRY.register("alduorite_ore", AlduoriteOreBlock::new);
	public static final RegistryObject<Block> ASTRAL_SILVER_ORE = REGISTRY.register("astral_silver_ore", AstralSilverOreBlock::new);
	public static final RegistryObject<Block> ATLARUS_ORE = REGISTRY.register("atlarus_ore", AtlarusOreBlock::new);
	public static final RegistryObject<Block> CARMOT_ORE = REGISTRY.register("carmot_ore", CarmotOreBlock::new);
	public static final RegistryObject<Block> CERUCLASE_ORE = REGISTRY.register("ceruclase_ore", CeruclaseOreBlock::new);
	public static final RegistryObject<Block> DEEP_IRON_ORE = REGISTRY.register("deep_iron_ore", DeepIronOreBlock::new);
	public static final RegistryObject<Block> EXIMITE_ORE = REGISTRY.register("eximite_ore", EximiteOreBlock::new);
	public static final RegistryObject<Block> IGNATIUS_ORE = REGISTRY.register("ignatius_ore", IgnatiusOreBlock::new);
	public static final RegistryObject<Block> INFUSCOLIUM_ORE = REGISTRY.register("infuscolium_ore", InfuscoliumOreBlock::new);
	public static final RegistryObject<Block> KALENDRITE_ORE = REGISTRY.register("kalendrite_ore", KalendriteOreBlock::new);
	public static final RegistryObject<Block> LEMURITE_ORE = REGISTRY.register("lemurite_ore", LemuriteOreBlock::new);
	public static final RegistryObject<Block> LUTETIUM_ORE = REGISTRY.register("lutetium_ore", LutetiumOreBlock::new);
	public static final RegistryObject<Block> MANGANESE_ORE = REGISTRY.register("manganese_ore", ManganeseOreBlock::new);
	public static final RegistryObject<Block> MEUTOITE_ORE = REGISTRY.register("meutoite_ore", MeutoiteOreBlock::new);
	public static final RegistryObject<Block> MIDASIUM_ORE = REGISTRY.register("midasium_ore", MidasiumOreBlock::new);
	public static final RegistryObject<Block> MITHRIL_ORE = REGISTRY.register("mithril_ore", MithrilOreBlock::new);
	public static final RegistryObject<Block> ORICHALCUM_ORE = REGISTRY.register("orichalcum_ore", OrichalcumOreBlock::new);
	public static final RegistryObject<Block> OSMIUM_ORE = REGISTRY.register("osmium_ore", OsmiumOreBlock::new);
	public static final RegistryObject<Block> OURECLASE_ORE = REGISTRY.register("oureclase_ore", OureclaseOreBlock::new);
	public static final RegistryObject<Block> PLATINUM_ORE = REGISTRY.register("platinum_ore", PlatinumOreBlock::new);
	public static final RegistryObject<Block> PROMETHEUM_ORE = REGISTRY.register("prometheum_ore", PrometheumOreBlock::new);
	public static final RegistryObject<Block> SANGUINITE_ORE = REGISTRY.register("sanguinite_ore", SanguiniteOreBlock::new);
	public static final RegistryObject<Block> RUBRACIUM_ORE = REGISTRY.register("rubracium_ore", RubraciumOreBlock::new);
	public static final RegistryObject<Block> SHADOW_IRON_ORE = REGISTRY.register("shadow_iron_ore", ShadowIronOreBlock::new);
	public static final RegistryObject<Block> SILVER_ORE = REGISTRY.register("silver_ore", SilverOreBlock::new);
	public static final RegistryObject<Block> TIN_ORE = REGISTRY.register("tin_ore", TinOreBlock::new);
	public static final RegistryObject<Block> ZINC_ORE = REGISTRY.register("zinc_ore", ZincOreBlock::new);
	public static final RegistryObject<Block> VULCANITE_ORE = REGISTRY.register("vulcanite_ore", VulcaniteOreBlock::new);
	public static final RegistryObject<Block> VYROXERES_ORE = REGISTRY.register("vyroxeres_ore", VyroxeresOreBlock::new);

	// TAIGA / TIER 6–7
	public static final RegistryObject<Block> ABYSSIUM_ORE = REGISTRY.register("abyssium_ore", AbyssiumOreBlock::new);
	public static final RegistryObject<Block> PALLADIUM_ORE = REGISTRY.register("palladium_ore", PalladiumOreBlock::new);
	public static final RegistryObject<Block> IRIDIUM_ORE = REGISTRY.register("iridium_ore", IridiumOreBlock::new);
	public static final RegistryObject<Block> TITANIUM_ORE = REGISTRY.register("titanium_ore", TitaniumOreBlock::new);
	public static final RegistryObject<Block> VALYRIUM_ORE = REGISTRY.register("valyrium_ore", ValyriumOreBlock::new);
	public static final RegistryObject<Block> TROPILITE_ORE = REGISTRY.register("tropilite_ore", TropiliteOreBlock::new);
	public static final RegistryObject<Block> KARMEZIUM_ORE = REGISTRY.register("karmezium_ore", KarmeziumOreBlock::new);

	/* ===================================================== */
	/* ====================== BLOCKS ======================= */
	/* ===================================================== */

	public static final RegistryObject<Block> ADAMANTINE_BLOCK = REGISTRY.register("adamantine_block", AdamantineBlockBlock::new);
	public static final RegistryObject<Block> ALDUORITE_BLOCK = REGISTRY.register("alduorite_block", AlduoriteBlockBlock::new);
	public static final RegistryObject<Block> ASTRAL_SILVER_BLOCK = REGISTRY.register("astral_silver_block", AstralSilverBlockBlock::new);
	public static final RegistryObject<Block> ATLARUS_BLOCK = REGISTRY.register("atlarus_block", AtlarusBlockBlock::new);
	public static final RegistryObject<Block> CARMOT_BLOCK = REGISTRY.register("carmot_block", CarmotBlockBlock::new);
	public static final RegistryObject<Block> CERUCLASE_BLOCK = REGISTRY.register("ceruclase_block", CeruclaseBlockBlock::new);
	public static final RegistryObject<Block> DEEP_IRON_BLOCK = REGISTRY.register("deep_iron_block", DeepIronBlockBlock::new);
	public static final RegistryObject<Block> EXIMITE_BLOCK = REGISTRY.register("eximite_block", EximiteBlockBlock::new);
	public static final RegistryObject<Block> IGNATIUS_BLOCK = REGISTRY.register("ignatius_block", IgnatiusBlockBlock::new);
	public static final RegistryObject<Block> INFUSCOLIUM_BLOCK = REGISTRY.register("infuscolium_block", InfuscoliumBlockBlock::new);
	public static final RegistryObject<Block> KALENDRITE_BLOCK = REGISTRY.register("kalendrite_block", KalendriteBlockBlock::new);
	public static final RegistryObject<Block> LEMURITE_BLOCK = REGISTRY.register("lemurite_block", LemuriteBlockBlock::new);
	public static final RegistryObject<Block> LUTETIUM_BLOCK = REGISTRY.register("lutetium_block", LutetiumBlockBlock::new);
	public static final RegistryObject<Block> MANGANESE_BLOCK = REGISTRY.register("manganese_block", ManganeseBlockBlock::new);
	public static final RegistryObject<Block> MEUTOITE_BLOCK = REGISTRY.register("meutoite_block", MeutoiteBlockBlock::new);
	public static final RegistryObject<Block> MIDASIUM_BLOCK = REGISTRY.register("midasium_block", MidasiumBlockBlock::new);
	public static final RegistryObject<Block> MITHRIL_BLOCK = REGISTRY.register("mithril_block", MithrilBlockBlock::new);
	public static final RegistryObject<Block> ORICHALCUM_BLOCK = REGISTRY.register("orichalcum_block", OrichalcumBlockBlock::new);
	public static final RegistryObject<Block> OSMIUM_BLOCK = REGISTRY.register("osmium_block", OsmiumBlockBlock::new);
	public static final RegistryObject<Block> OURECLASE_BLOCK = REGISTRY.register("oureclase_block", OureclaseBlockBlock::new);
	public static final RegistryObject<Block> PLATINUM_BLOCK = REGISTRY.register("platinum_block", PlatinumBlockBlock::new);
	public static final RegistryObject<Block> PROMETHEUM_BLOCK = REGISTRY.register("prometheum_block", PrometheumBlockBlock::new);
	public static final RegistryObject<Block> SANGUINITE_BLOCK = REGISTRY.register("sanguinite_block", SanguiniteBlockBlock::new);
	public static final RegistryObject<Block> RUBRACIUM_BLOCK = REGISTRY.register("rubracium_block", RubraciumBlockBlock::new);
	public static final RegistryObject<Block> SHADOW_IRON_BLOCK = REGISTRY.register("shadow_iron_block", ShadowIronBlockBlock::new);
	public static final RegistryObject<Block> SILVER_BLOCK = REGISTRY.register("silver_block", SilverBlockBlock::new);
	public static final RegistryObject<Block> TIN_BLOCK = REGISTRY.register("tin_block", TinBlockBlock::new);
	public static final RegistryObject<Block> ZINC_BLOCK = REGISTRY.register("zinc_block", ZincBlockBlock::new);
	public static final RegistryObject<Block> VULCANITE_BLOCK = REGISTRY.register("vulcanite_block", VulcaniteBlockBlock::new);
	public static final RegistryObject<Block> VYROXERES_BLOCK = REGISTRY.register("vyroxeres_block", VyroxeresBlockBlock::new);

	// TAIGA BLOCKS
	public static final RegistryObject<Block> ABYSSIUM_BLOCK = REGISTRY.register("abyssium_block", AbyssiumBlockBlock::new);
	public static final RegistryObject<Block> PALLADIUM_BLOCK = REGISTRY.register("palladium_block", PalladiumBlockBlock::new);
	public static final RegistryObject<Block> IRIDIUM_BLOCK = REGISTRY.register("iridium_block", IridiumBlockBlock::new);
	public static final RegistryObject<Block> TITANIUM_BLOCK = REGISTRY.register("titanium_block", TitaniumBlockBlock::new);
	public static final RegistryObject<Block> VALYRIUM_BLOCK = REGISTRY.register("valyrium_block", ValyriumBlockBlock::new);
	public static final RegistryObject<Block> TROPILITE_BLOCK = REGISTRY.register("tropilite_block", TropiliteBlockBlock::new);
	public static final RegistryObject<Block> KARMEZIUM_BLOCK = REGISTRY.register("karmezium_block", KarmeziumBlockBlock::new);


	/* ===================================================== */
	/* ====================== ALLOYS ======================= */
	/* ===================================================== */

	public static final RegistryObject<Block> BRONZE_BLOCK = REGISTRY.register("bronze_block", BronzeBlockBlock::new);
	public static final RegistryObject<Block> HEPATIZON_BLOCK = REGISTRY.register("hepatizon_block", HepatizonBlockBlock::new);
	public static final RegistryObject<Block> DAMASCUS_STEEL_BLOCK = REGISTRY.register("damascus_steel_block", DamascusSteelBlockBlock::new);
	public static final RegistryObject<Block> ANGMALLEN_BLOCK = REGISTRY.register("angmallen_block", AngmallenBlockBlock::new);
	public static final RegistryObject<Block> STEEL_BLOCK = REGISTRY.register("steel_block", SteelBlockBlock::new);
	public static final RegistryObject<Block> INOLASHITE_BLOCK = REGISTRY.register("inolashite_block", InolashiteBlockBlock::new);
	public static final RegistryObject<Block> AMORDRINE_BLOCK = REGISTRY.register("amordrine_block", AmordrineBlockBlock::new);
	public static final RegistryObject<Block> BLACK_STEEL_BLOCK = REGISTRY.register("black_steel_block", BlackSteelBlockBlock::new);
	public static final RegistryObject<Block> QUICK_SILVER_BLOCK = REGISTRY.register("quick_silver_block", QuickSilverBlockBlock::new);
	public static final RegistryObject<Block> HADEROTH_BLOCK = REGISTRY.register("haderoth_block", HaderothBlockBlock::new);
	public static final RegistryObject<Block> CELENEGIL_BLOCK = REGISTRY.register("celenegil_block", CelenegilBlockBlock::new);
	public static final RegistryObject<Block> TARTARITE_BLOCK = REGISTRY.register("tartarite_block", TartariteBlockBlock::new);
	public static final RegistryObject<Block> DESICHALKOS_BLOCK = REGISTRY.register("desichalkos_block", DesichalkosBlockBlock::new);
	public static final RegistryObject<Block> KRIK_BLOCK = REGISTRY.register("krik_block", KrikBlockBlock::new);
	public static final RegistryObject<Block> DICABRIUM_BLOCK = REGISTRY.register("dicabrium_block", DicabriumBlockBlock::new);

	/* ===================================================== */
	/* ====================== MACHINE ====================== */
	/* ===================================================== */

	public static final RegistryObject<Block> ALLOY_FURNACE =
			REGISTRY.register("alloy_furnace", AlloyFurnaceBlock::new);
}
