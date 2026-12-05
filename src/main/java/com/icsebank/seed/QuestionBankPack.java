package com.icsebank.seed;

import com.icsebank.entity.*;
import java.util.*;

/**
 * Generates original ICSE 2027 verified practice and examination questions across all 36 chapters.
 */
public final class QuestionBankPack {

  private QuestionBankPack() {}

  public static List<Question> buildQuestionsForChapter(Chapter ch, List<SyllabusTopic> topics) {
    SyllabusTopic t0 = topics.isEmpty() ? null : topics.get(0);
    SyllabusTopic tLast = topics.isEmpty() ? null : topics.get(topics.size() - 1);
    List<Question> list = new ArrayList<>();

    switch (ch.getSlug()) {
      case "phy-force-work-energy" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the SI unit of moment of a force (torque)?",
            List.of("N·m", "N/m", "Joule·s", "Watt"), "N·m", 1,
            "Moment of force τ = F × d, where F is in Newton and d is in metre, giving SI unit N·m."));
        list.add(num(ch, tLast, Difficulty.INTERMEDIATE,
            "A body of mass 4 kg falls freely from a height of 5 m. Calculate its kinetic energy just before hitting the ground (g = 10 m/s²).",
            200.0, 0.5, "J", 2,
            "Given: m = 4 kg, h = 5 m, g = 10 m/s² | Required: KE | Formula: KE = mgh | Substitution: 4 × 10 × 5 | Final Answer: 200 J."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "Why is uniform circular motion called an accelerated motion even though speed remains constant?",
            "Direction of velocity changes continuously due to centripetal force.",
            List.of("direction", "velocity", "changes", "centripetal"), 2,
            "Velocity is a vector; continuous change in direction produces centripetal acceleration directed towards the centre."));
      }
      case "phy-machines" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which class of lever ALWAYS has Mechanical Advantage greater than 1?",
            List.of("Class I", "Class II", "Class III", "None of these"), "Class II", 1,
            "In a Class II lever, the load lies between fulcrum and effort, so effort arm > load arm always (MA > 1)."));
        list.add(num(ch, tLast, Difficulty.INTERMEDIATE,
            "A block and tackle pulley system has 4 pulleys and efficiency 75%. Find the effort required to lift a load of 600 N.",
            200.0, 1.0, "N", 2,
            "Given: VR = 4, η = 0.75, L = 600 N | MA = VR × η = 4 × 0.75 = 3 | E = L / MA = 600 / 3 = 200 N."));
        list.add(diagramQ(ch, tLast, Difficulty.BASIC, SvgDiagrams.pulleySystemSvg(),
            "From the given 4-pulley block-and-tackle diagram, state its Velocity Ratio (VR).",
            "4", List.of("4", "four"), 2,
            "Four vertical rope segments support the movable lower block, so VR = 4."));
      }
      case "phy-refraction-lenses" -> {
        list.add(mcq(ch, tLast, Difficulty.BASIC, "What is the SI unit of Power of a lens?",
            List.of("Dioptre", "Watt", "Metre", "Candela"), "Dioptre", 1,
            "Power P = 1 / f(in metres), measured in Dioptre (D)."));
        list.add(num(ch, tLast, Difficulty.INTERMEDIATE,
            "An object is placed 30 cm in front of a convex lens of focal length +20 cm. Calculate the image distance v (in cm).",
            60.0, 0.5, "cm", 2,
            "Given: u = -30 cm, f = +20 cm | Formula: 1/v = 1/f + 1/u = 1/20 - 1/30 = 1/60 | Final Answer: +60 cm."));
        list.add(diagramQ(ch, tLast, Difficulty.INTERMEDIATE, SvgDiagrams.convexLensRaySvg(),
            "State the nature and orientation of the image shown in the convex lens ray diagram when the object lies between F₁ and 2F₁.",
            "Real, inverted and magnified",
            List.of("real", "inverted", "magnified"), 2,
            "Rays actually converge beyond 2F₂ on the opposite side, forming a real, inverted, magnified image."));
      }
      case "phy-spectrum" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which colour of white light suffers maximum deviation through a glass prism?",
            List.of("Red", "Green", "Yellow", "Violet"), "Violet", 1,
            "Violet has the shortest wavelength in glass, highest refractive index, and thus maximum deviation."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "Why are red lights used as danger signals?",
            "Red light has the longest visible wavelength and scatters the least in fog or smoke.",
            List.of("longest", "wavelength", "scatter", "least"), 2,
            "By Rayleigh scattering (intensity ∝ 1/λ⁴), red scatters least and remains visible from afar."));
      }
      case "phy-sound" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the minimum distance required in air (v = 340 m/s) to hear a distinct echo?",
            List.of("10 m", "17 m", "34 m", "85 m"), "17 m", 1,
            "d = v × t / 2 = 340 × 0.1 / 2 = 17 m."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "A ship emits an ultrasonic pulse and receives the seabed echo after 1.6 s (v = 1500 m/s). Find the seabed depth in metres.",
            1200.0, 1.0, "m", 2,
            "Given: t = 1.6 s, v = 1500 m/s | Formula: d = (v × t)/2 = (1500 × 1.6)/2 = 1200 m."));
      }
      case "phy-current-electricity" -> {
        list.add(mcq(ch, tLast, Difficulty.BASIC, "According to the new international colour convention, what colour is the Live wire insulation?",
            List.of("Brown", "Light Blue", "Green", "Black"), "Brown", 1,
            "New IEC code: Live = Brown, Neutral = Light Blue, Earth = Green/Yellow."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "Two resistors 6 Ω and 3 Ω are connected in parallel across a 12 V ideal battery. Calculate the total current drawn from the battery (in A).",
            6.0, 0.1, "A", 2,
            "1/R_p = 1/6 + 1/3 = 1/2 ⇒ R_p = 2 Ω. I = V / R_p = 12 / 2 = 6 A."));
        list.add(diagramQ(ch, t0, Difficulty.INTERMEDIATE, SvgDiagrams.circuitDiagramSvg(),
            "In the circuit shown (R₁ = 4 Ω parallel R₂ = 6 Ω, in series with R₃ = 2.6 Ω, ε = 10 V), compute the total circuit resistance in Ω.",
            "5", List.of("5", "5.0"), 2,
            "R_p = (4×6)/(4+6) = 2.4 Ω; R_total = 2.4 + 2.6 = 5 Ω."));
      }
      case "phy-electromagnetism" -> {
        list.add(mcq(ch, tLast, Difficulty.BASIC, "Which device converts mechanical energy into alternating electrical energy using slip rings?",
            List.of("DC Motor", "AC Generator", "Transformer", "Galvanometer"), "AC Generator", 1,
            "AC Generator uses slip rings and Fleming's Right-Hand Rule."));
        list.add(num(ch, tLast, Difficulty.INTERMEDIATE,
            "An ideal transformer has 500 primary turns and 100 secondary turns. If input is 220 V AC, find output secondary voltage (in V).",
            44.0, 0.2, "V", 2,
            "V_s / V_p = N_s / N_p ⇒ V_s = 220 × (100/500) = 44 V."));
      }
      case "phy-calorimetry" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the SI unit of specific heat capacity?",
            List.of("J kg⁻¹ K⁻¹", "J K⁻¹", "J kg⁻¹", "cal g⁻¹"), "J kg⁻¹ K⁻¹", 1,
            "c = Q / (m ΔT), so SI unit is J kg⁻¹ K⁻¹."));
        list.add(num(ch, tLast, Difficulty.INTERMEDIATE,
            "How much heat (in Joules) is required to melt 50 g of ice at 0°C into water at 0°C? (L_ice = 336 J/g)",
            16800.0, 10.0, "J", 2,
            "Given: m = 50 g, L = 336 J/g | Q = mL = 50 × 336 = 16,800 J."));
      }
      case "phy-radioactivity" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which nuclear radiation has the highest penetrating power and zero charge?",
            List.of("Alpha (α)", "Beta (β)", "Gamma (γ)", "Neutron"), "Gamma (γ)", 1,
            "Gamma rays are high-energy electromagnetic waves with zero charge and highest penetration."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "What happens to atomic number Z and mass number A when a nucleus emits one alpha particle?",
            "Atomic number Z decreases by 2 and mass number A decreases by 4.",
            List.of("decreases by 2", "decreases by 4", "z-2", "a-4"), 2,
            "Alpha particle is ⁴₂He, so Z → Z − 2 and A → A − 4."));
      }
      case "chem-periodic-table" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Across a period from left to right in the Modern Periodic Table, atomic size:",
            List.of("Decreases", "Increases", "Remains constant", "First increases then decreases"), "Decreases", 1,
            "Increasing nuclear charge pulls the outermost shell closer across a period."));
        list.add(mcq(ch, t0, Difficulty.INTERMEDIATE, "Which halogen has the highest electron affinity?",
            List.of("Fluorine", "Chlorine", "Bromine", "Iodine"), "Chlorine", 1,
            "Chlorine's larger 3p shell experiences less inter-electronic repulsion than Fluorine's compact 2p shell."));
      }
      case "chem-chemical-bonding" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which type of bond is formed when a lone pair of electrons is donated by water to H⁺ to form H₃O⁺?",
            List.of("Electrovalent bond", "Non-polar covalent bond", "Coordinate (dative) bond", "Metallic bond"), "Coordinate (dative) bond", 1,
            "Both shared electrons come from oxygen's lone pair in H₂O."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "Name the three types of chemical bonds present in solid Ammonium chloride (NH₄Cl).",
            "Covalent, coordinate (dative), and electrovalent (ionic) bonds.",
            List.of("covalent", "coordinate", "ionic"), 2,
            "N–H covalent bonds, N→H⁺ coordinate bond, and NH₄⁺···Cl⁻ ionic bond."));
      }
      case "chem-acids-bases-salts" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which method is used in the laboratory to prepare insoluble Lead(II) sulphate from Lead(II) nitrate?",
            List.of("Titration", "Precipitation (Double decomposition)", "Direct combination", "Simple displacement"), "Precipitation (Double decomposition)", 1,
            "Pb(NO₃)₂ + Na₂SO₄ → PbSO₄↓ + 2NaNO₃."));
        list.add(mcq(ch, t0, Difficulty.INTERMEDIATE, "What is the basicity of Acetic acid (CH₃COOH)?",
            List.of("1 (Monobasic)", "2 (Dibasic)", "3 (Tribasic)", "4 (Tetrabasic)"), "1 (Monobasic)", 1,
            "Only the carboxylic −COOH hydrogen ionises in water."));
      }
      case "chem-analytical-chemistry" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which metal hydroxide precipitate dissolves in excess NH₄OH to form a deep inky-blue solution?",
            List.of("Fe(OH)₂", "Fe(OH)₃", "Cu(OH)₂", "Pb(OH)₂"), "Cu(OH)₂", 1,
            "Cu(OH)₂ dissolves in excess NH₄OH forming [Cu(NH₃)₄]²⁺."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "State the colour of precipitate formed when NaOH is added to Ferric chloride (FeCl₃) solution.",
            "Reddish-brown precipitate of Fe(OH)₃, insoluble in excess NaOH.",
            List.of("reddish", "brown"), 2,
            "Fe³⁺ + 3OH⁻ → Fe(OH)₃↓ (reddish-brown)."));
      }
      case "chem-mole-concept" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "A gas has a Vapour Density of 22. Calculate its relative molecular mass (g/mol).",
            44.0, 0.1, "g/mol", 1,
            "Relative Molecular Mass = 2 × Vapour Density = 2 × 22 = 44 g/mol."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "Calculate the volume (in litres at STP) occupied by 2 moles of Carbon dioxide gas.",
            44.8, 0.2, "L", 2,
            "1 mole of any gas at STP occupies 22.4 L ⇒ 2 moles occupy 44.8 L."));
      }
      case "chem-electrolysis" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "During electroplating an iron spoon with silver, the spoon is connected to:",
            List.of("Cathode (−)", "Anode (+)", "Either electrode", "Salt bridge"), "Cathode (−)", 1,
            "Metal ions Ag⁺ migrate to the negative cathode to deposit as metallic silver."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "Why does the blue colour of aqueous CuSO₄ solution remain unchanged during electrolysis with copper electrodes?",
            "Cu²⁺ ions discharged at cathode are replenished at the exact same rate by oxidation of the copper anode.",
            List.of("anode", "replenish", "constant", "cu2+"), 2,
            "Anode: Cu → Cu²⁺ + 2e⁻; Cathode: Cu²⁺ + 2e⁻ → Cu; [Cu²⁺] stays constant."));
      }
      case "chem-metallurgy" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which chemical is added to alumina in the Hall-Héroult process to lower its melting point from 2050°C to ~950°C?",
            List.of("Cryolite (Na₃AlF₆)", "Quicklime (CaO)", "Haematite", "Zinc blende"), "Cryolite (Na₃AlF₆)", 1,
            "Cryolite acts as solvent, lowers fusion temperature, and boosts conductivity."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "Duralumin is an important light-weight alloy of:",
            List.of("Aluminium, Copper, Magnesium, Manganese", "Copper and Zinc", "Lead and Tin", "Iron and Chromium"), "Aluminium, Copper, Magnesium, Manganese", 1,
            "Duralumin (~95% Al + 4% Cu + Mg + Mn) is used in aircraft frames."));
      }
      case "chem-study-of-compounds" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which drying agent is used for Ammonia (NH₃) gas in the laboratory?",
            List.of("Quicklime (CaO)", "Concentrated H₂SO₄", "Anhydrous CaCl₂", "Phosphorus pentoxide"), "Quicklime (CaO)", 1,
            "NH₃ is basic and reacts with H₂SO₄/P₂O₅ and combines with CaCl₂; only CaO does not react."));
        list.add(mcq(ch, tLast, Difficulty.INTERMEDIATE, "Which catalyst is used in the Contact Process to oxidise SO₂ to SO₃?",
            List.of("Vanadium(V) oxide (V₂O₅)", "Finely divided Iron", "Platinum gauze", "Nickel"), "Vanadium(V) oxide (V₂O₅)", 1,
            "Contact process uses V₂O₅ at 450°C and 1–2 atm."));
        list.add(shortQ(ch, tLast, Difficulty.INTERMEDIATE,
            "What gas is evolved when Copper turnings react with concentrated Nitric acid (HNO₃)?",
            "Reddish-brown Nitrogen dioxide (NO₂) gas.",
            List.of("no2", "nitrogen dioxide", "brown"), 2,
            "Cu + 4HNO₃(conc.) → Cu(NO₃)₂ + 2H₂O + 2NO₂↑."));
      }
      case "chem-organic-chemistry" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which reagent distinguishes unsaturated Ethene from saturated Ethane?",
            List.of("Bromine in CCl₄ (decolourised)", "Aqueous NaCl", "Lime water", "Blue litmus"), "Bromine in CCl₄ (decolourised)", 1,
            "Ethene undergoes addition with Br₂ in CCl₄, discharging its reddish-brown colour."));
        list.add(mcq(ch, tLast, Difficulty.INTERMEDIATE, "Pure anhydrous acetic acid frozen below 16.5°C into ice-like crystals is called:",
            List.of("Glacial acetic acid", "Spurious spirit", "Oleum", "Aqua regia"), "Glacial acetic acid", 1,
            "Pure CH₃COOH freezes at 16.5°C resembling glacier ice."));
      }
      case "math-gst" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "An item listed at ₹2,000 is sold at 10% discount with 18% GST (inter-state). Find the total IGST in Rupees.",
            324.0, 0.5, "₹", 2,
            "Sale Price = 2000 × 0.90 = ₹1,800. IGST = 18% of 1800 = ₹324."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "In an intra-state sale with 12% GST rate, what is the CGST percentage?",
            List.of("6%", "12%", "24%", "0%"), "6%", 1,
            "Intra-state GST splits equally into CGST (6%) and SGST (6%)."));
      }
      case "math-banking" -> {
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "Riya deposits ₹1,000 per month in a Recurring Deposit account for 24 months at 10% p.a. Find the interest earned (in ₹).",
            2500.0, 1.0, "₹", 2,
            "I = 1000 × [24 × 25 / 24] × (10/100) = 1000 × 25 × 0.1 = ₹2,500."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "In the RD interest formula I = P × [n(n+1)/24] × (r/100), what does n represent?",
            List.of("Number of months", "Number of years", "Nominal value", "Annual rate"), "Number of months", 1,
            "n is always the total number of monthly instalments."));
      }
      case "math-shares-dividends" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "Find the annual dividend income from 200 shares of Nominal Value ₹100 each paying 15% dividend.",
            3000.0, 1.0, "₹", 2,
            "Income = 200 × (15/100) × 100 = ₹3,000."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "Dividend on a share is always calculated on its:",
            List.of("Nominal Value (Face Value)", "Market Value", "Brokerage Value", "Discount Value"), "Nominal Value (Face Value)", 1,
            "Companies declare dividend as a percentage of Nominal/Face Value."));
      }
      case "math-linear-inequations" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "If −3x ≤ 12, then which inequality holds for x?",
            List.of("x ≥ −4", "x ≤ −4", "x ≥ 4", "x ≤ 4"), "x ≥ −4", 1,
            "Dividing both sides by negative number −3 reverses ≤ to ≥."));
        list.add(shortQ(ch, t0, Difficulty.INTERMEDIATE,
            "Write the solution set of 2x − 1 < 5 where x ∈ W (Whole numbers).",
            "{0, 1, 2}",
            List.of("0", "1", "2"), 2,
            "2x < 6 ⇒ x < 3; whole numbers < 3 are {0, 1, 2}."));
      }
      case "math-quadratic-equations" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "For ax² + bx + c = 0 to have real and equal roots, the discriminant b² − 4ac must be:",
            List.of("0", "> 0", "< 0", "1"), "0", 1,
            "D = b² − 4ac = 0 yields repeated real root x = −b/(2a)."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "Find the positive root of the quadratic equation x² − 5x − 14 = 0.",
            7.0, 0.01, "", 2,
            "(x − 7)(x + 2) = 0 ⇒ x = 7 or x = −2. Positive root = 7."));
      }
      case "math-ratio-proportion" -> {
        list.add(num(ch, t0, Difficulty.BASIC, "Find the mean proportional between 9 and 16.",
            12.0, 0.01, "", 2,
            "Mean proportional b = √(9 × 16) = √144 = 12."));
        list.add(mcq(ch, t0, Difficulty.INTERMEDIATE, "If a/b = c/d, then (a+b)/(a−b) = (c+d)/(c−d) is called:",
            List.of("Componendo and Dividendo", "Alternendo", "Invertendo", "Continued proportion"), "Componendo and Dividendo", 1,
            "This identity combines componendo and dividendo simultaneously."));
      }
      case "math-factor-theorem" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "Find the remainder when f(x) = x³ − 2x² + 5x − 4 is divided by (x − 2).",
            6.0, 0.01, "", 2,
            "By Remainder Theorem, Remainder = f(2) = 8 − 8 + 10 − 4 = 6."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "If (x − 1) is a factor of x² + kx − 6, find the value of k.",
            5.0, 0.01, "", 2,
            "f(1) = 1 + k − 6 = 0 ⇒ k = 5."));
      }
      case "math-matrices" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "If Matrix A has order 2 × 3 and Matrix B has order 3 × 2, what is the order of product AB?",
            List.of("2 × 2", "3 × 3", "2 × 3", "Not defined"), "2 × 2", 1,
            "(2 × 3) multiplied by (3 × 2) gives a 2 × 2 matrix."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "If A = [[2, 3], [1, 4]] and I = [[1, 0], [0, 1]], find the top-left element of A² − 2I.",
            5.0, 0.01, "", 2,
            "Top-left of A² = 2×2 + 3×1 = 7. Subtracting 2×1 gives 7 − 2 = 5."));
      }
      case "math-ap-gp" -> {
        list.add(num(ch, t0, Difficulty.BASIC, "Find the 10th term of the AP: 5, 9, 13, 17, ...",
            41.0, 0.01, "", 2,
            "a = 5, d = 4 ⇒ T_10 = 5 + 9(4) = 41."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE, "Find the 5th term of the GP: 3, 6, 12, ...",
            48.0, 0.01, "", 2,
            "a = 3, r = 2 ⇒ T_5 = 3 × 2⁴ = 48."));
      }
      case "math-reflection" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the image of point P(−3, 5) upon reflection in the x-axis?",
            List.of("(−3, −5)", "(3, 5)", "(3, −5)", "(5, −3)"), "(−3, −5)", 1,
            "M_x(x, y) = (x, −y), so (−3, 5) maps to (−3, −5)."));
        list.add(mcq(ch, t0, Difficulty.INTERMEDIATE, "Which point is invariant under reflection in the line x = 4?",
            List.of("(4, −7)", "(−4, 7)", "(0, 4)", "(8, 0)"), "(4, −7)", 1,
            "Any point lying ON the mirror line x = 4 has x-coordinate 4 and remains invariant."));
      }
      case "math-coordinate-line" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "Find the slope of the line perpendicular to the line joining (1, 2) and (3, 8).",
            -0.33, 0.02, "", 2,
            "Slope m₁ = (8−2)/(3−1) = 3. Perpendicular slope m₂ = −1/3 ≈ −0.33."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the midpoint of the segment joining A(−4, 6) and B(8, −2)?",
            List.of("(2, 2)", "(4, 4)", "(6, 2)", "(2, 4)"), "(2, 2)", 1,
            "Midpoint = ((−4+8)/2, (6−2)/2) = (2, 2)."));
      }
      case "math-similarity" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "Two similar triangles have corresponding sides in ratio 3 : 5. If the area of the smaller triangle is 27 cm², find the area of the larger triangle (in cm²).",
            75.0, 0.1, "cm²", 2,
            "Area ratio = (3/5)² = 9/25 ⇒ 27 / A = 9 / 25 ⇒ A = 75 cm²."));
        list.add(mcq(ch, t0, Difficulty.INTERMEDIATE, "A model has scale 1 : 50. If the model volume is 10 cm³, what is the actual solid volume?",
            List.of("1,250,000 cm³", "25,000 cm³", "500 cm³", "125,000 cm³"), "1,250,000 cm³", 1,
            "Volume scales by k³ = 50³ = 125,000 ⇒ 10 × 125,000 = 1,250,000 cm³."));
      }
      case "math-loci-constructions" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "What is the locus of a point equidistant from two fixed points A and B?",
            List.of("Perpendicular bisector of AB", "Angle bisector", "Circle with diameter AB", "Line parallel to AB"), "Perpendicular bisector of AB", 1,
            "Every point on the perpendicular bisector is equidistant from endpoints A and B."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "The incentre of a triangle is the intersection of its:",
            List.of("Internal angle bisectors", "Perpendicular bisectors of sides", "Medians", "Altitudes"), "Internal angle bisectors", 1,
            "Angle bisectors meet at the incentre, equidistant from all three sides."));
      }
      case "math-circles" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "In a circle with centre O, chord AB subtends ∠ACB = 42° on the major arc. Find ∠AOB (in degrees).",
            84.0, 0.1, "°", 2,
            "Angle at centre = 2 × angle at circumference = 2 × 42° = 84°."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "A secant PAB cuts a circle at A and B with PA = 4 cm and AB = 5 cm. Find the length of tangent PT from P (in cm).",
            6.0, 0.05, "cm", 2,
            "PB = PA + AB = 9 cm. PT² = PA × PB = 4 × 9 = 36 ⇒ PT = 6 cm."));
      }
      case "math-mensuration" -> {
        list.add(num(ch, t0, Difficulty.BASIC,
            "Find the curved surface area (in cm²) of a cone of radius 7 cm and slant height 10 cm (π = 22/7).",
            220.0, 0.5, "cm²", 2,
            "CSA = π r l = (22/7) × 7 × 10 = 220 cm²."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "How many solid spheres of radius 2 cm can be cast by melting a solid sphere of radius 6 cm?",
            27.0, 0.1, "", 2,
            "N = (R/r)³ = (6/2)³ = 3³ = 27."));
      }
      case "math-trigonometry" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Evaluate: (sec²θ − tan²θ) + (cosec²θ − cot²θ).",
            List.of("2", "1", "0", "−1"), "2", 1,
            "Each bracket equals 1 by Pythagorean identities, so 1 + 1 = 2."));
        list.add(num(ch, t0, Difficulty.INTERMEDIATE,
            "From a point 40 m from the foot of a tower, the angle of elevation of the top is 45°. Find the height of the tower (in m).",
            40.0, 0.1, "m", 2,
            "tan 45° = h / 40 = 1 ⇒ h = 40 m."));
      }
      case "math-statistics" -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "Which graph is used in ICSE Class 10 Statistics to estimate the Median and Quartiles?",
            List.of("Cumulative frequency curve (Ogive)", "Histogram", "Bar graph", "Pie chart"), "Cumulative frequency curve (Ogive)", 1,
            "Ogive plots cumulative frequency vs upper limits; Histogram is used for Mode."));
        list.add(num(ch, t0, Difficulty.BASIC,
            "If the Upper Quartile Q₃ = 64 and Lower Quartile Q₁ = 38, find the Inter-Quartile Range (IQR).",
            26.0, 0.1, "", 1,
            "IQR = Q₃ − Q₁ = 64 − 38 = 26."));
      }
      default -> {
        list.add(mcq(ch, t0, Difficulty.BASIC, "A single fair die is rolled once. What is the probability of getting a prime number?",
            List.of("1/2", "1/3", "2/3", "1/6"), "1/2", 1,
            "Primes on a die are {2, 3, 5} ⇒ 3/6 = 1/2."));
        list.add(mcq(ch, t0, Difficulty.BASIC, "If P(E) = 0.37, what is P(not E)?",
            List.of("0.63", "0.37", "1.37", "0.73"), "0.63", 1,
            "P(not E) = 1 − P(E) = 1 − 0.37 = 0.63."));
      }
    }
    return list;
  }

  private static Question mcq(Chapter ch, SyllabusTopic t, Difficulty diff, String prompt,
      List<String> opts, String correct, int marks, String explanation) {
    Question q = base(ch, t, QuestionType.MCQ, diff, UsageMode.BOTH, prompt, correct, marks, explanation);
    q.setOptionsJson(ContentTemplateHelper.toJson(opts));
    return q;
  }

  private static Question num(Chapter ch, SyllabusTopic t, Difficulty diff, String prompt,
      Double ans, Double tol, String unit, int marks, String explanation) {
    Question q = base(ch, t, QuestionType.NUMERICAL, diff, UsageMode.BOTH, prompt,
        ans % 1 == 0 ? String.valueOf(ans.intValue()) : String.valueOf(ans), marks, explanation);
    q.setNumericAnswer(ans);
    q.setNumericTolerance(tol);
    q.setAnswerUnit(unit);
    return q;
  }

  private static Question shortQ(Chapter ch, SyllabusTopic t, Difficulty diff, String prompt,
      String correct, List<String> keywords, int marks, String explanation) {
    Question q = base(ch, t, QuestionType.SHORT_ANSWER, diff, UsageMode.BOTH, prompt, correct, marks, explanation);
    q.setAcceptableKeywordsJson(ContentTemplateHelper.toJson(keywords));
    return q;
  }

  private static Question diagramQ(Chapter ch, SyllabusTopic t, Difficulty diff, String svg, String prompt,
      String correct, List<String> keywords, int marks, String explanation) {
    Question q = base(ch, t, QuestionType.DIAGRAM_BASED, diff, UsageMode.BOTH, prompt, correct, marks, explanation);
    q.setDiagramSvg(svg);
    q.setAcceptableKeywordsJson(ContentTemplateHelper.toJson(keywords));
    return q;
  }

  private static Question base(Chapter ch, SyllabusTopic t, QuestionType type, Difficulty diff, UsageMode mode,
      String prompt, String correct, int marks, String explanation) {
    Question q = new Question();
    q.setChapter(ch);
    q.setTopic(t);
    q.setQuestionType(type);
    q.setDifficulty(diff);
    q.setUsageMode(mode);
    q.setPromptText(prompt);
    q.setCorrectAnswer(correct);
    q.setMarks(marks);
    q.setVerified2027(true);
    q.setSolutionStepsJson(ContentTemplateHelper.toJson(List.of(
        Map.of("label", "Concept & Method", "detail", explanation),
        Map.of("label", "Expected Answer", "detail", correct)
    )));
    q.setMarkingPointsJson(ContentTemplateHelper.toJson(List.of(
        "Correct concept / formula identification",
        "Accurate final value with appropriate unit/terminology"
    )));
    return q;
  }
}
