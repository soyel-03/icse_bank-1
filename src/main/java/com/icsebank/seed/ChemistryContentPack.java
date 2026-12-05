package com.icsebank.seed;

import com.icsebank.entity.*;
import java.util.*;

/**
 * Provides verified ICSE 2027 Chemistry (Selina Concise Chemistry Class 10) chapter notes,
 * balanced equations, observations, and structured examples.
 */
public final class ChemistryContentPack {

  private ChemistryContentPack() {}

  public static void buildNoteForChapter(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.ChapterSpec spec = switch (ch.getSlug()) {
      case "chem-periodic-table" -> new ContentTemplateHelper.ChapterSpec(
          "Modern Periodic Law, periodicity in properties across Periods 2–3 and down Groups 1 and 17: atomic size, metallic & non-metallic character, ionisation potential, electron affinity, and electronegativity.",
          "Forms the conceptual foundation for Chemical Bonding, Acids/Bases, and Metallurgy.",
          "Atomic number, electronic configuration (K, L, M, N shells), valence electrons.",
          """
          <h3>1. Modern Periodic Law & Trends</h3>
          <p><strong>Modern Periodic Law (Moseley):</strong> Physical and chemical properties of elements are periodic functions of their <strong>atomic numbers (Z)</strong>.</p>
          <ul>
            <li><strong>Atomic Size (Radius):</strong> <em>Decreases</em> across a period (increasing effective nuclear charge pulls the same shell closer) and <em>increases</em> down a group (new electron shell added).</li>
            <li><strong>Ionisation Potential (IP):</strong> Energy required to remove the most loosely bound electron from an isolated gaseous atom. <em>Increases</em> across a period; <em>decreases</em> down a group.</li>
            <li><strong>Electron Affinity (EA):</strong> Energy released when an isolated gaseous atom gains an electron. <em>Increases</em> across a period (Cl has higher EA than F due to compact 2p repulsion in F).</li>
            <li><strong>Electronegativity (EN):</strong> Tendency to attract shared pair of electrons in a covalent bond. <em>Increases</em> across a period (F = 4.0 max); <em>decreases</em> down a group.</li>
            <li><strong>Metallic vs Non-Metallic Character:</strong> Metallic character decreases across a period and increases down a group (Francium/Caesium most metallic; Fluorine most non-metallic).</li>
          </ul>
          """,
          SvgDiagrams.periodicTrendsSvg(),
          "Periodic Trends Across Periods & Down Groups",
          List.of(
              ContentTemplateHelper.formula("Group & Period Identification", "Period = No. of Shells; Group = Valence Electrons (or 10 + v.e. for 3–8)", "Z = atomic number", "Count", "For elements Z = 1 to 20", "Standard", "Shell filling 2, 8, 8, 2", "Z = 17 (Cl): 2, 8, 7 ⇒ 3 shells (Period 3), 7 v.e. (Group 17)."),
              ContentTemplateHelper.formula("First Ionisation Equation", "M(g) + IE₁ → M⁺(g) + e⁻", "M = neutral gaseous atom", "kJ mol⁻¹ or eV/atom", "Isolated gaseous state", "Endothermic (+ΔH)", "Standard definition", "Li(g) + 520 kJ/mol → Li⁺(g) + e⁻.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "Arrange Na, Mg, Al, Si, Cl in increasing order of atomic size and ionisation potential.",
                  "All belong to Period 3. Across Period 3, atomic size decreases and IP increases: Atomic size: Cl < Si < Al < Mg < Na. Ionisation potential: Na < Mg < Al < Si < Cl."),
              ContentTemplateHelper.example("Intermediate", "Why is Chlorine's electron affinity greater than Fluorine's even though Fluorine is more electronegative?",
                  "Fluorine has an extremely small 2p orbital causing strong inter-electronic repulsion for an incoming electron, whereas Chlorine's larger 3p orbital accommodates the added electron more easily.")
          ),
          List.of("Period 3 & Group 1/17 trend reasoning", "Diagonal relationship & inert gases (Group 18 zero valency)", "Why Group 1 elements are strong reducing agents"),
          List.of("Confusing Electron Affinity (isolated atom gaining e⁻) with Electronegativity (pull on shared pair in a bond).", "Forgetting that atomic size decreases across a period despite increasing atomic mass.")
      );
      case "chem-chemical-bonding" -> new ContentTemplateHelper.ChapterSpec(
          "Electrovalent (ionic) bonding, covalent bonding (single, double, triple), polar vs non-polar covalent bonds, and coordinate (dative) bonding via lone-pair donation in H₃O⁺ and NH₄⁺.",
          "Essential for drawing Lewis electron-dot structures accurately in ICSE Paper 2.",
          "Valence electrons, octet/duplet rule, electronegativity difference.",
          """
          <h3>1. Electrovalent (Ionic) vs Covalent Bonding</h3>
          <ul>
            <li><strong>Electrovalent Bond:</strong> Formed by complete <em>transfer</em> of electrons from a low-IP metal (Group 1, 2) to a high-EA non-metal (Group 16, 17), e.g., NaCl, MgCl₂, CaO. High m.p./b.p., conduct electricity in molten/aqueous state.</li>
            <li><strong>Covalent Bond:</strong> Formed by <em>mutual sharing</em> of electron pairs between non-metals (H₂, Cl₂, O₂ double, N₂ triple, CH₄, CCl₄, H₂O, NH₃). Low m.p./b.p., non-conductors (except polar HCl in water which ionises).</li>
          </ul>
          <h3>2. Coordinate (Dative) Bond</h3>
          <p>A special covalent bond where <strong>both shared electrons are contributed by only one atom (donor)</strong> containing a <em>lone pair</em>, accepted by an electron-deficient atom/ion (acceptor).</p>
          <ul>
            <li><strong>Hydronium Ion (H₃O⁺):</strong> Water (H₂O) has 2 lone pairs on Oxygen; one lone pair is donated to H⁺ forming H₂O → H⁺.</li>
            <li><strong>Ammonium Ion (NH₄⁺):</strong> Ammonia (NH₃) has 1 lone pair on Nitrogen; donated to H⁺ forming NH₃ → H⁺.</li>
            <li><strong>Hydroxyl Ion (OH⁻):</strong> Formed when H₂O loses H⁺, leaving O with 3 lone pairs and −1 charge.</li>
          </ul>
          """,
          SvgDiagrams.coordinateBondSvg(),
          "Coordinate (Dative) Bond Formation in H₃O⁺",
          List.of(
              ContentTemplateHelper.formula("Bond Type Criterion", "ΔEN ≥ 1.7 ⇒ Ionic; ΔEN < 1.7 ⇒ Polar Covalent; ΔEN = 0 ⇒ Non-polar Covalent", "ΔEN = electronegativity difference", "Pauling scale", "Binary compounds", "Standard", "Pauling scale guideline", "HCl (ΔEN ≈ 0.9) is polar covalent; NaCl (ΔEN ≈ 2.1) is ionic.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "Name all types of chemical bonds present in Ammonium Chloride (NH₄Cl).",
                  "NH₄Cl contains all three: (1) Covalent N–H bonds inside NH₃, (2) Coordinate (dative) bond N→H⁺ forming NH₄⁺, and (3) Electrovalent (ionic) bond between NH₄⁺ and Cl⁻."),
              ContentTemplateHelper.example("Intermediate", "Explain why liquid HCl is a non-conductor while aqueous HCl conducts electricity.",
                  "Pure liquid HCl consists of neutral covalent molecules without free ions. In water, polar HCl molecules ionise via water's lone pair to produce mobile H₃O⁺ and Cl⁻ ions.")
          ),
          List.of("Electron-dot diagrams of MgCl₂, CaO, CH₄, NH₃, H₂O, H₃O⁺, NH₄⁺", "Identifying lone pairs vs shared pairs", "Comparing properties of ionic vs covalent compounds"),
          List.of("Drawing an arrow from H⁺ to O instead of from O's lone pair to H⁺.", "Forgetting square brackets and overall charge [ ]⁺ on H₃O⁺ and NH₄⁺ dot diagrams.")
      );
      case "chem-acids-bases-salts" -> new ContentTemplateHelper.ChapterSpec(
          "Arrhenius definitions, hydronium ion, strong vs weak acids/alkalis, basicity of acids, acidity of bases, pH scale, indicators, classification of salts, and laboratory preparation of normal/soluble/insoluble salts.",
          "Core inorganic reaction chapter (~10 marks) linking pH testing and salt synthesis.",
          "Chemical formulas, valency, balancing chemical equations.",
          """
          <h3>1. Acids, Bases & pH Scale</h3>
          <ul>
            <li><strong>Acid:</strong> Dissolves in water to yield <strong>H₃O⁺</strong> as the only positively charged ion. Strong acids (HCl, HNO₃, H₂SO₄) ionise almost completely; weak acids (CH₃COOH, H₂CO₃) ionise partially.</li>
            <li><strong>Base vs Alkali:</strong> Bases are metal oxides/hydroxides that neutralise acids to give salt + water only. Water-soluble bases are <strong>alkalis</strong> (NaOH, KOH, NH₄OH, Ca(OH)₂).</li>
            <li><strong>pH Scale (0–14):</strong> pH = 7 (neutral), pH &lt; 7 (acidic), pH &gt; 7 (alkaline). Lower pH = higher H⁺ concentration.</li>
          </ul>
          <h3>2. Salt Preparation Methods</h3>
          <ul>
            <li><strong>Direct Combination:</strong> Fe + Cl₂ → FeCl₃ (anhydrous); Fe + S → FeS.</li>
            <li><strong>Simple Displacement (Active metal + dil. acid):</strong> Zn + H₂SO₄ → ZnSO₄ + H₂↑.</li>
            <li><strong>Neutralisation / Titration (Soluble base + acid):</strong> NaOH + HCl → NaCl + H₂O.</li>
            <li><strong>Precipitation / Double Decomposition (Insoluble salts):</strong> Pb(NO₃)₂ + 2NaCl → PbCl₂↓ + 2NaNO₃; BaCl₂ + H₂SO₄ → BaSO₄↓ + 2HCl.</li>
          </ul>
          """,
          SvgDiagrams.coordinateBondSvg(),
          "Hydronium Ion (H₃O⁺) Formation Explaining Acidic Behaviour in Water",
          List.of(
              ContentTemplateHelper.formula("Neutralisation Reaction", "Acid + Base → Salt + Water", "H⁺(aq) + OH⁻(aq) → H₂O(l)", "Stoichiometric", "Always exothermic", "Standard", "Ionic equation", "CuO + H₂SO₄ → CuSO₄ + H₂O.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "How is insoluble Lead(II) sulphate (PbSO₄) prepared from Lead(II) carbonate (PbCO₃)?",
                  "Step 1: React PbCO₃ with dil. HNO₃ to form soluble Lead(II) nitrate: PbCO₃ + 2HNO₃ → Pb(NO₃)₂ + H₂O + CO₂↑. Step 2: Add dil. H₂SO₄ or Na₂SO₄ to precipitate insoluble PbSO₄: Pb(NO₃)₂ + Na₂SO₄ → PbSO₄↓ + 2NaNO₃. Filter, wash, and dry."),
              ContentTemplateHelper.example("Intermediate", "Distinguish between efflorescent, deliquescent, and hygroscopic substances with one example each.",
                  "Efflorescent (loses water of crystallisation to air, e.g., Na₂CO₃·10H₂O), Deliquescent (absorbs moisture and dissolves into solution, e.g., anhydrous CaCl₂/NaOH), Hygroscopic (absorbs moisture without dissolving, e.g., conc. H₂SO₄/CaO).")
          ),
          List.of("Choosing correct salt preparation route (titration vs precipitation)", "Acid/normal/basic salt classification (NaHSO₄ vs Na₂SO₄)", "Why PbSO₄ cannot be made directly from PbCO₃ + H₂SO₄ (insoluble coating stops reaction)"),
          List.of("Suggesting direct reaction of PbO with H₂SO₄ or HCl — always convert to soluble Pb(NO₃)₂ first!", "Confusing basicity of CH₃COOH (monobasic = 1, not 4!).")
      );
      case "chem-analytical-chemistry" -> new ContentTemplateHelper.ChapterSpec(
          "Identification of metal cations (Ca²⁺, Cu²⁺, Fe²⁺, Fe³⁺, Zn²⁺, Pb²⁺) using NaOH and NH₄OH, precipitate colours & solubility in excess, and amphoteric action of Zn, Al, Pb oxides/hydroxides.",
          "Directly tested in observation-based and practical chemistry questions (~7 marks).",
          "Salt solubility rules, hydroxide precipitation, balancing ionic/molecular equations.",
          """
          <h3>1. Action of NaOH and NH₄OH on Salt Solutions</h3>
          <ul>
            <li><strong>Ca²⁺:</strong> White ppt of Ca(OH)₂ with NaOH (sparingly soluble, insoluble in excess); <em>no ppt with NH₄OH</em>.</li>
            <li><strong>Cu²⁺ (Blue solution):</strong> Pale blue ppt of Cu(OH)₂. Insoluble in excess NaOH; <strong>soluble in excess NH₄OH giving deep inky-blue solution</strong> [Cu(NH₃)₄]²⁺.</li>
            <li><strong>Fe²⁺ (Pale green):</strong> Dirty green ppt of Fe(OH)₂, insoluble in excess NaOH and NH₄OH.</li>
            <li><strong>Fe³⁺ (Yellow/brown):</strong> Reddish-brown ppt of Fe(OH)₃, insoluble in excess NaOH and NH₄OH.</li>
            <li><strong>Zn²⁺ (Colourless):</strong> Gelatinous white ppt of Zn(OH)₂, <strong>soluble in BOTH excess NaOH and excess NH₄OH</strong>.</li>
            <li><strong>Pb²⁺ (Colourless):</strong> Chalky white ppt of Pb(OH)₂, <strong>soluble in excess NaOH</strong> (forms sodium plumbite Na₂PbO₂), <em>insoluble in excess NH₄OH</em>.</li>
          </ul>
          <h3>2. Amphoteric Metals & Oxides (Zn, Al, Pb)</h3>
          <p>React with BOTH acids and hot concentrated alkalis to evolve hydrogen (metals) or form salt + water (oxides/hydroxides): Zn + 2NaOH → Na₂ZnO₂ + H₂↑; 2Al + 2NaOH + 2H₂O → 2NaAlO₂ + 3H₂↑.</p>
          """,
          SvgDiagrams.periodicTrendsSvg(),
          "Cation Precipitate & Amphoteric Identification Overview",
          List.of(
              ContentTemplateHelper.formula("Amphoteric Reaction (Zincate)", "ZnO + 2NaOH → Na₂ZnO₂ + H₂O", "Na₂ZnO₂ = sodium zincate (colourless)", "Stoichiometric", "Hot conc. alkali", "Amphoteric oxide", "Standard", "Zn(OH)₂ + 2NaOH → Na₂ZnO₂ + 2H₂O.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "How will you distinguish between Zinc nitrate and Lead(II) nitrate solutions using Ammonium hydroxide?",
                  "Add NH₄OH dropwise then in excess. Both give a white precipitate initially, but Zn(OH)₂ dissolves in excess NH₄OH to give a clear colourless solution, whereas Pb(OH)₂ remains insoluble."),
              ContentTemplateHelper.example("Intermediate", "Write balanced equations when Aluminium reacts with (a) dil. HCl and (b) hot conc. NaOH.",
                  "(a) 2Al + 6HCl → 2AlCl₃ + 3H₂↑. (b) 2Al + 2NaOH + 2H₂O → 2NaAlO₂ + 3H₂↑ (sodium meta-aluminate + hydrogen).")
          ),
          List.of("Distinguishing Zn²⁺ vs Pb²⁺ vs Ca²⁺ using NH₄OH", "Distinguishing Fe²⁺ vs Fe³⁺", "Amphoteric equations of Zn, Al, Pb with NaOH/KOH"),
          List.of("Saying Ca²⁺ gives a white ppt with NH₄OH — NH₄OH is too weak an alkali to precipitate Ca(OH)₂.", "Writing NaZnO₂ instead of Na₂ZnO₂ (zincate has −2 charge).")
      );
      case "chem-mole-concept" -> new ContentTemplateHelper.ChapterSpec(
          "Gay-Lussac's Law of Combining Volumes, Avogadro's Law, relative atomic/molecular mass, mole concept (6.022 × 10²³), molar volume at STP (22.4 L), percentage composition, vapour density (M = 2 × VD), and empirical/molecular formula.",
          "High-weightage numerical chapter (~12 marks) in ICSE Chemistry Paper 2.",
          "Atomic masses (H=1, C=12, N=14, O=16, Na=23, S=32, Cl=35.5, Ca=40), balancing equations.",
          """
          <h3>1. Gas Laws & Mole Relationships</h3>
          <ul>
            <li><strong>Gay-Lussac's Law:</strong> At constant T and P, reacting gases and gaseous products bear a simple whole-number ratio by volume.</li>
            <li><strong>Avogadro's Law:</strong> Equal volumes of all gases under identical T and P contain equal numbers of molecules.</li>
            <li><strong>Mole (n):</strong> n = Mass(g) / Molar Mass(g/mol) = Particles / (6.022×10²³) = Volume at STP(L) / 22.4 L.</li>
            <li><strong>Vapour Density Relation:</strong> Relative Molecular Mass (M) = <strong>2 × Vapour Density (VD)</strong>.</li>
            <li><strong>Empirical vs Molecular Formula:</strong> Molecular Formula = (Empirical Formula)_n, where <strong>n = Molecular Mass / Empirical Formula Mass</strong>.</li>
          </ul>
          """,
          SvgDiagrams.periodicTrendsSvg(),
          "Mole Conversion Triangle (Mass ↔ Moles ↔ STP Volume / Particles)",
          List.of(
              ContentTemplateHelper.formula("Vapour Density & Molecular Mass", "M = 2 × V.D.", "M = relative molecular mass, V.D. = vapour density", "g/mol (M), no unit (V.D.)", "Gases/vapours", "Standard", "H₂ has molecular mass 2", "If V.D. = 22, Molecular Mass = 44 g/mol (CO₂)."),
              ContentTemplateHelper.formula("Empirical to Molecular Formula", "n = M / EFM; MF = (EF)_n", "EFM = empirical formula mass", "Integer n", "Percentage composition sums to 100%", "Round atomic ratio cleanly", "Standard", "If EF = CH₂ (EFM = 14) and M = 56 ⇒ n = 4 ⇒ C₄H₈.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "A hydrocarbon contains 80% Carbon and 20% Hydrogen. Its vapour density is 15. Find its empirical and molecular formula. (C=12, H=1).",
                  "Moles C = 80/12 = 6.67; Moles H = 20/1 = 20. Ratio C:H = 1:3 ⇒ Empirical Formula = CH₃ (EFM = 15). Molecular Mass = 2 × VD = 30. n = 30/15 = 2 ⇒ Molecular Formula = C₂H₆ (Ethane)."),
              ContentTemplateHelper.example("Intermediate", "450 cm³ of CO reacts with 200 cm³ of O₂ at STP: 2CO + O₂ → 2CO₂. Find the composition of the resulting gas mixture.",
                  "Volume ratio CO : O₂ : CO₂ = 2 : 1 : 2. 200 cm³ O₂ reacts with 400 cm³ CO to form 400 cm³ CO₂. Unused CO = 450 − 400 = 50 cm³. Resulting mixture = 400 cm³ CO₂ + 50 cm³ unreacted CO = 450 cm³ total.")
          ),
          List.of("Limiting reagent gas-volume problems (Gay-Lussac)", "Empirical & molecular formula tables", "STP molar volume 22.4 L stoichiometry"),
          List.of("Forgetting to double Vapour Density (M = 2 × VD).", "Applying Gay-Lussac volume ratios to liquids or solids like H₂O(l) or C(s) — it applies ONLY to gases!")
      );
      case "chem-electrolysis" -> new ContentTemplateHelper.ChapterSpec(
          "Electrolytes vs non-electrolytes, ionisation vs dissociation, electrochemical selective discharge series, electrolysis of molten PbBr₂, acidified water, and aq. CuSO₄ (inert vs copper electrodes), electroplating, and electrorefining.",
          "Guaranteed structured diagram/half-reaction questions (~9 marks) in ICSE Chemistry.",
          "Ionic & covalent bonding, oxidation (loss of e⁻ at anode) and reduction (gain of e⁻ at cathode).",
          """
          <h3>1. Mechanism of Electrolysis</h3>
          <ul>
            <li><strong>OIL RIG:</strong> <strong>Anode (+ve)</strong> attracts anions and causes <strong>Oxidation</strong> (loss of electrons). <strong>Cathode (−ve)</strong> attracts cations and causes <strong>Reduction</strong> (gain of electrons).</li>
            <li><strong>Selective Discharge Rules:</strong> (1) Position in electrochemical series (lower ion discharges preferentially: Cu²⁺ before H⁺; OH⁻ before SO₄²⁻/NO₃⁻); (2) Concentration (high Cl⁻ discharges before OH⁻); (3) Nature of electrode (active Cu anode oxidises itself: Cu → Cu²⁺ + 2e⁻).</li>
          </ul>
          <h3>2. Key Prescribed Electrolyses</h3>
          <ul>
            <li><strong>Molten PbBr₂ (Graphite electrodes):</strong> Cathode: Pb²⁺ + 2e⁻ → Pb (silvery bead); Anode: 2Br⁻ → Br₂↑ + 2e⁻ (reddish-brown fumes).</li>
            <li><strong>Acidified Water (Pt electrodes):</strong> Cathode: 2H⁺ + 2e⁻ → H₂↑ (2 vols); Anode: 4OH⁻ → 2H₂O + O₂↑ + 4e⁻ (1 vol).</li>
            <li><strong>Aq. CuSO₄ with Copper electrodes:</strong> Anode dissolves (Cu → Cu²⁺ + 2e⁻); Cathode deposits pink Cu (Cu²⁺ + 2e⁻ → Cu); <strong>blue colour of solution stays unchanged</strong>!</li>
            <li><strong>Electroplating with Silver/Nickel:</strong> Article to be plated = <strong>Cathode</strong>; Pure Ag/Ni block = <strong>Anode</strong>; Electrolyte = Na[Ag(CN)₂] or NiSO₄ with low direct current.</li>
          </ul>
          """,
          SvgDiagrams.electrolysisCellSvg(),
          "Electrolysis of Aqueous CuSO₄ Using Active Copper Electrodes",
          List.of(
              ContentTemplateHelper.formula("Anode & Cathode Half-Reactions (CuSO₄/Cu)", "Anode: Cu − 2e⁻ → Cu²⁺; Cathode: Cu²⁺ + 2e⁻ → Cu", "Cu²⁺ concentration remains constant", "Balanced e⁻", "Active Cu electrodes", "Oxidation at Anode, Reduction at Cathode", "Electron balance", "Blue intensity remains unchanged throughout.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "Why is Sodium argentocyanide Na[Ag(CN)₂] preferred over AgNO₃ solution during silver electroplating?",
                  "AgNO₃ dissociates rapidly causing uneven, spongy silver deposition. Na[Ag(CN)₂] releases Ag⁺ ions slowly and uniformly, yielding a smooth, firmly adherent silver coating."),
              ContentTemplateHelper.example("Intermediate", "Contrast the observations at anode during electrolysis of aq. CuSO₄ using (a) Platinum anode vs (b) Copper anode.",
                  "(a) With inert Pt anode, OH⁻ ions discharge to evolve O₂ gas and the blue solution gradually fades to colourless acidic H₂SO₄. (b) With active Cu anode, Cu atoms oxidise to Cu²⁺ ions, anode loses mass, and blue colour persists.")
          ),
          List.of("Balanced electrode half-equations with electrons on the right side for oxidation or written cleanly as − e⁻", "Why AC cannot be used for electroplating", "Why solid NaCl/PbBr₂ does not conduct electricity"),
          List.of("Writing +2e⁻ on the wrong side of anode oxidation equations.", "Using pure AgNO₃ instead of Na[Ag(CN)₂] for silver plating.")
      );
      case "chem-metallurgy" -> new ContentTemplateHelper.ChapterSpec(
          "Occurrence of metals, minerals vs ores, concentration (froth flotation, magnetic separation, chemical leaching), calcination vs roasting, extraction of Aluminium (Baeyer's process + Hall-Héroult electrolytic reduction), and important alloys.",
          "High-yield inorganic process chapter (~8 marks) focused on Aluminium extraction.",
          "Electrolysis, amphoteric behaviour of Al₂O₃, oxidation-reduction.",
          """
          <h3>1. Ore Dressing & Aluminium Extraction</h3>
          <ul>
            <li><strong>Main Ore of Aluminium:</strong> Bauxite (Al₂O₃·2H₂O). Other ores: Cryolite (Na₃AlF₆), Corundum (Al₂O₃).</li>
            <li><strong>Step 1 — Baeyer's Process (Purification of Bauxite):</strong> Dissolve bauxite in hot conc. NaOH (150°C): Al₂O₃·2H₂O + 2NaOH → 2NaAlO₂ + 3H₂O (Fe₂O₃ red mud filtered out). Hydrolyse sodium aluminate at 50°C: NaAlO₂ + 2H₂O → Al(OH)₃↓ + NaOH. Ignite Al(OH)₃ at 1100°C: 2Al(OH)₃ → Al₂O₃ + 3H₂O.</li>
            <li><strong>Step 2 — Hall-Héroult's Process (Electrolytic Reduction):</strong> Electrolyte = Al₂O₃ (20%) + Cryolite Na₃AlF₆ (60%) + Fluorspar CaF₂ (20%) at ~950°C. Cryolite lowers fusion temp from 2050°C to 950°C and increases conductivity. Graphite anodes burn away to CO/CO₂ and must be replaced periodically.</li>
            <li><strong>Important Alloys:</strong> Duralumin (Al+Cu+Mg+Mn — aircraft bodies), Magnalium (Al+Mg), Brass (Cu+Zn), Bronze (Cu+Sn), Solder (Pb+Sn).</li>
          </ul>
          """,
          SvgDiagrams.electrolysisCellSvg(),
          "Hall-Héroult Electrolytic Cell Concept & Electrode Reactions",
          List.of(
              ContentTemplateHelper.formula("Hall-Héroult Electrode Equations", "Cathode: 2Al³⁺ + 6e⁻ → 2Al; Anode: 3O²⁻ − 6e⁻ → 3[O] → 1.5 O₂ (C + O₂ → CO₂)", "Molten alumina in cryolite", "950°C", "Carbon lining cathode, graphite rods anode", "Reductive electrolysis", "Standard", "Powdered coke is sprinkled on top to prevent heat loss and anode oxidation.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "State two roles of Cryolite (Na₃AlF₆) in the Hall-Héroult process.",
                  "(1) It lowers the fusion temperature of alumina from 2050°C to about 950°C, saving electrical energy. (2) It acts as a solvent and enhances the electrical conductivity of the fused mixture."),
              ContentTemplateHelper.example("Intermediate", "Why are graphite anodes periodically replaced during Aluminium extraction?",
                  "Nascent oxygen liberated at the anode reacts with hot carbon anodes to form CO and CO₂ gases, gradually consuming the graphite rods.")
          ),
          List.of("3 balanced equations of Baeyer's process", "Roles of Cryolite, Fluorspar, and Coke layer", "Distinction between Calcination (limited air, carbonates) and Roasting (excess air, sulphides)"),
          List.of("Confusing Baeyer's process (purification) with Hall-Héroult's process (electrolytic reduction).", "Writing Brass as Cu+Sn instead of Cu+Zn.")
      );
      case "chem-study-of-compounds" -> new ContentTemplateHelper.ChapterSpec(
          "Laboratory preparation, drying, collection, fountain experiments, industrial synthesis (Haber, Ostwald, Contact processes), and characteristic reactions of HCl, NH₃, HNO₃, and H₂SO₄.",
          "Single highest-weightage Chemistry unit (~16 marks) in ICSE Class 10.",
          "Balancing redox reactions, acid-base chemistry, catalytic processes.",
          """
          <h3>1. Hydrogen Chloride (HCl) & Ammonia (NH₃)</h3>
          <ul>
            <li><strong>HCl Lab Prep:</strong> NaCl + conc. H₂SO₄ (&lt; 200°C) → NaHSO₄ + HCl↑. Dried by conc. H₂SO₄; collected by upward displacement of air. Fountain experiment shows extreme solubility + acidic nature (red fountain).</li>
            <li><strong>NH₃ Lab Prep & Haber Process:</strong> 2NH₄Cl + Ca(OH)₂ → CaCl₂ + 2H₂O + 2NH₃↑. Dried ONLY by <strong>quicklime (CaO)</strong> (never H₂SO₄/CaCl₂/P₂O₅!). Haber: N₂ + 3H₂ ⇌ 2NH₃ (450°C, 200 atm, Fe catalyst + Mo promoter). Blue fountain proves alkalinity + high solubility.</li>
          </ul>
          <h3>2. Nitric Acid (HNO₃) & Sulphuric Acid (H₂SO₄)</h3>
          <ul>
            <li><strong>Ostwald's Process (HNO₃):</strong> 4NH₃ + 5O₂ → 4NO + 6H₂O (Pt, 800°C) → 2NO + O₂ → 2NO₂ → 4NO₂ + 2H₂O + O₂ → 4HNO₃. Strong oxidising agent: Cu + 4HNO₃(conc.) → Cu(NO₃)₂ + 2H₂O + 2NO₂↑ (brown gas); 3Cu + 8HNO₃(dil.) → 3Cu(NO₃)₂ + 4H₂O + 2NO↑.</li>
            <li><strong>Contact Process (H₂SO₄):</strong> S + O₂ → SO₂; 2SO₂ + O₂ ⇌ 2SO₃ (V₂O₅, 450°C, 1–2 atm); SO₃ + H₂SO₄ → H₂S₂O₇ (Oleum); H₂S₂O₇ + H₂O → 2H₂SO₄. (SO₃ is NOT dissolved directly in water because it forms dense acidic mist).</li>
          </ul>
          """,
          SvgDiagrams.periodicTrendsSvg(),
          "Four Key Compounds Overview: HCl, NH₃, HNO₃, H₂SO₄",
          List.of(
              ContentTemplateHelper.formula("Copper + Conc. vs Dil. HNO₃", "Conc: Cu + 4HNO₃ → Cu(NO₃)₂ + 2NO₂ + 2H₂O; Dil: 3Cu + 8HNO₃ → 3Cu(NO₃)₂ + 2NO + 4H₂O", "NO₂ = reddish-brown; NO = colourless (turns brown in air)", "Balanced", "Room/warm temp", "Oxidising acid", "Electron balance", "Remember 1-4-1-2-2 for conc. and 3-8-3-2-4 for dil. HNO₃."),
              ContentTemplateHelper.formula("Dehydrating Action of Conc. H₂SO₄", "C₁₂H₂₂O₁₁ + [H₂SO₄] → 12C + 11H₂O", "Black spongy carbon sugar charcoal", "Conc. acid", "Removes H and O in 2:1 ratio", "Non-oxidising dehydration", "Standard", "Also dehydrates CuSO₄·5H₂O (blue) → CuSO₄ (white).")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "Why is quicklime (CaO) used to dry Ammonia gas instead of concentrated sulphuric acid or anhydrous CaCl₂?",
                  "NH₃ is basic and reacts with acidic conc. H₂SO₄ to form (NH₄)₂SO₄; it also forms an addition compound CaCl₂·8NH₃ with anhydrous CaCl₂. Basic CaO does not react with NH₃."),
              ContentTemplateHelper.example("Intermediate", "In Contact Process, why is SO₃ absorbed in 98% H₂SO₄ to form Oleum rather than dissolved directly in water?",
                  "Dissolving SO₃ directly in water is highly exothermic and produces a dense, corrosive acid mist of H₂SO₄ droplets that is difficult to condense.")
          ),
          List.of("Temperature control (<200°C vs >200°C) in HCl & HNO₃ lab prep", "Brown Ring Test for Nitrate ion (FeSO₄ + conc. H₂SO₄)", "Dilute vs Concentrated acid action on Cu, C, S, Zn"),
          List.of("Using CaCl₂ to dry NH₃ gas.", "Writing H₂ instead of NO/NO₂ when Cu reacts with HNO₃ (only very dil. 1% HNO₃ with Mg/Mn yields H₂!).")
      );
      default -> new ContentTemplateHelper.ChapterSpec(
          "Catenation & tetravalency of Carbon, homologous series, structural isomerism, IUPAC nomenclature (up to 5 carbons), alkanes (methane, ethane), alkenes (ethene), alkynes (ethyne), ethanol, and acetic acid.",
          "High-scoring chapter (~14 marks) covering IUPAC naming, structural formulas, and key reaction equations.",
          "Covalent bonding, balancing equations, functional groups.",
          """
          <h3>1. Hydrocarbons & IUPAC Nomenclature</h3>
          <ul>
            <li><strong>Alkanes (C_nH_{2n+2}):</strong> Saturated single bonds (methane, ethane). Undergo <em>substitution</em> with Cl₂ in diffused sunlight (CH₄ + Cl₂ → CH₃Cl + HCl). Lab prep: CH₃COONa + NaOH (CaO) → CH₄↑ + Na₂CO₃ (decarboxylation).</li>
            <li><strong>Alkenes (C_nH_{2n}):</strong> Unsaturated double bond (ethene C₂H₄). Undergo <em>addition</em> (decolourises reddish-brown Br₂ in CCl₄!). Lab prep: dehydration of ethanol with excess conc. H₂SO₄ at 170°C.</li>
            <li><strong>Alkynes (C_nH_{2n−2}):</strong> Triple bond (ethyne C₂H₂). Lab prep: CaC₂ + 2H₂O → Ca(OH)₂ + C₂H₂↑. Gives white ppt with ammoniacal AgNO₃ (distinguishes from ethene).</li>
          </ul>
          <h3>2. Alcohols (Ethanol) & Carboxylic Acids (Acetic Acid)</h3>
          <ul>
            <li><strong>Ethanol (C₂H₅OH):</strong> Prep by hydrolysis of bromoethane (C₂H₅Br + aq. KOH → C₂H₅OH + KBr). Reacts with Na (2C₂H₅OH + 2Na → 2C₂H₅ONa + H₂↑), dehydrates at 170°C to ethene, and esterifies with acetic acid.</li>
            <li><strong>Acetic Acid (CH₃COOH):</strong> Freezes at 16.5°C into ice-like crystals (<strong>glacial acetic acid</strong>). Reacts with ethanol in presence of conc. H₂SO₄ to give sweet fruity-smelling ethyl ethanoate (esterification).</li>
          </ul>
          """,
          SvgDiagrams.coordinateBondSvg(),
          "Functional Groups & Homologous Series Concept Map",
          List.of(
              ContentTemplateHelper.formula("Esterification Reaction", "CH₃COOH + C₂H₅OH ⇌ CH₃COOC₂H₅ + H₂O", "Catalyst: conc. H₂SO₄ (dehydrating agent)", "Sweet fruity odour", "Warming", "Reversible", "Removes −OH from acid & −H from alcohol", "Used as a diagnostic test for both ethanol and acetic acid.")
          ),
          List.of(
              ContentTemplateHelper.example("Basic", "State one chemical test to distinguish between Ethane, Ethene, and Ethyne.",
                  "(1) Pass through Bromine water (in CCl₄): Ethane shows no change; Ethene and Ethyne decolourise orange-brown Br₂. (2) Pass Ethene and Ethyne through ammoniacal CuCl: Ethyne gives a red precipitate of copper acetylide; Ethene shows no precipitate."),
              ContentTemplateHelper.example("Intermediate", "Write the IUPAC names of CH₃–CH(CH₃)–CH₂–CH₃ and CH₃–CH=CH–CH₃.",
                  "1) Longest chain = 4 carbons (butane), methyl at C-2: 2-methylbutane. 2) 4 carbons with double bond at C-2: but-2-ene.")
          ),
          List.of("IUPAC ↔ Structural formula conversions (chain/position isomers)", "Laboratory preparation of CH₄, C₂H₄, C₂H₂", "Reactions of Ethanol & Glacial Acetic Acid"),
          List.of("Numbering the carbon chain from the wrong end (must give lowest locant to double/triple bond or functional group).", "Confusing alcoholic KOH (dehydrohalogenation → alkene) with aqueous KOH (hydrolysis → alcohol).")
      );
    };
    ContentTemplateHelper.populateStructuredChapter(ch, note, topics, spec,
        "In ICSE Chemistry, always write balanced equations with reaction conditions (temperature, catalyst, conc./dil.) and clear colour/gas observations.",
        "Always draw clear electron-dot diagrams with distinct symbols (• and ×) for different atoms and bracketed charges for ions.");
  }
}
