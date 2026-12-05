package com.icsebank.seed;

import com.icsebank.entity.*;
import java.util.*;

/**
 * Provides verified ICSE 2027 Physics (Selina Concise Physics Class 10) chapter notes,
 * SVG scientific diagrams, structured numerical examples, and practice/exam questions.
 */
public final class PhysicsContentPack {

  private PhysicsContentPack() {}

  public static void buildNoteForChapter(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    String slug = ch.getSlug();
    switch (slug) {
      case "phy-force-work-energy" -> populateForceWorkEnergy(ch, note, topics);
      case "phy-machines" -> populateMachines(ch, note, topics);
      case "phy-refraction-lenses" -> populateRefractionLenses(ch, note, topics);
      case "phy-current-electricity" -> populateCurrentElectricity(ch, note, topics);
      case "phy-electromagnetism" -> populateElectromagnetism(ch, note, topics);
      case "phy-calorimetry" -> populateCalorimetry(ch, note, topics);
      default -> ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
          switch (slug) {
            case "phy-spectrum" -> new ContentTemplateHelper.ChapterSpec(
                "Dispersion of white light through a prism, electromagnetic spectrum regions (Gamma to Radio), properties & uses of UV and IR radiations, and Rayleigh scattering.",
                "Explains why the sky appears blue, how rainbows form, and why infrared is used in night-vision and remote controls.",
                "Refraction through a prism, wavelength, frequency relation c = f * lambda.",
                """
                <h3>1. Dispersion and Spectrum</h3>
                <p><strong>Dispersion</strong> is the phenomenon of splitting of polychromatic (white) light into its constituent seven colours (VIBGYOR) when passing through a transparent refracting medium such as a glass prism.</p>
                <ul>
                  <li><strong>Cause of Dispersion:</strong> Different colours travel with different speeds in glass (though all travel at 3 × 10⁸ m/s in vacuum). Violet has the shortest wavelength (~400 nm), lowest speed in glass, highest refractive index, and suffers <em>maximum deviation</em>. Red (~700 nm) has the highest speed in glass and suffers <em>minimum deviation</em>.</li>
                  <li><strong>Electromagnetic Spectrum (increasing wavelength):</strong> Gamma rays → X-rays → Ultraviolet (UV) → Visible (VIBGYOR) → Infrared (IR) → Microwaves → Radio waves.</li>
                  <li><strong>Infrared Radiations (700 nm – 1 mm):</strong> Detected by thermopile or blackened bulb thermometer; used in remote controls, physiotherapy, and night photography because they scatter less through fog.</li>
                  <li><strong>Ultraviolet Radiations (10 nm – 400 nm):</strong> Cause fluorescence and chemical activity on photographic plates; absorbed by ordinary glass (quartz prisms are used); used for sterilising medical equipment and detecting forged currency.</li>
                  <li><strong>Scattering of Light:</strong> Intensity of scattered light is inversely proportional to λ⁴ (Rayleigh criterion for particles smaller than wavelength). Hence blue light scatters strongly (blue sky), while red light scatters least (danger signals).</li>
                </ul>
                """,
                SvgDiagrams.prismDispersionSvg(),
                "Prism Dispersion (VIBGYOR) & Wavelength Order",
                List.of(
                    ContentTemplateHelper.formula("Wave Speed Relation", "c = f × λ", "c = speed of EM wave in vacuum (3×10⁸ m/s), f = frequency, λ = wavelength", "m/s", "Valid for all electromagnetic waves in vacuum/air", "Standard", "c = fλ", "Find frequency of 600 nm orange light: f = 3×10⁸ / (600×10⁻⁹) = 5×10¹⁴ Hz."),
                    ContentTemplateHelper.formula("Photon Energy Relation", "E = h × f = hc / λ", "h = Planck's constant (6.63×10⁻³⁴ J·s)", "Joule (J)", "Qualitative comparison of UV vs IR energy", "Standard", "Inverse with λ", "Shorter wavelength UV photons carry higher energy than IR photons.")
                ),
                List.of(
                    ContentTemplateHelper.physicsNumerical("Basic", "Calculate the frequency of yellow light of wavelength 5.5 × 10⁻⁷ m in vacuum (c = 3 × 10⁸ m/s).",
                        "λ = 5.5 × 10⁻⁷ m, c = 3 × 10⁸ m/s", "Frequency f", "f = c / λ", "f = (3 × 10⁸) / (5.5 × 10⁻⁷)", "5.45 × 10¹⁴", "5.45 × 10¹⁴ Hz", "Frequency remains unchanged when light enters another medium; only wavelength and speed change."),
                    ContentTemplateHelper.example("Intermediate", "Why is a quartz prism used instead of a glass prism to obtain the ultraviolet spectrum?",
                        "Ordinary crown/flint glass strongly absorbs ultraviolet radiations below ~350 nm, whereas fused quartz is transparent to UV wavelengths and transmits the UV spectrum clearly.")
                ),
                List.of("Order of deviation in prism (Violet max, Red min)", "Comparison of UV, Visible, and IR detection & uses", "Why danger signals are red (least scattering)"),
                List.of("Confusing wavelength order with frequency order — remember λ increases from Violet to Red while frequency decreases.", "Saying dispersion creates colours — the prism only separates pre-existing constituent wavelengths.")
            );
            case "phy-sound" -> new ContentTemplateHelper.ChapterSpec(
                "Reflection of sound waves, echoes, SONAR ranging, natural/damped/forced vibrations, resonance, and characteristics of musical sound (loudness, pitch, quality).",
                "Connects wave mechanics to acoustics, musical instruments, medical ultrasonography, and structural resonance safety.",
                "Wave speed v = fλ, longitudinal mechanical waves, reflection of waves.",
                """
                <h3>1. Reflection of Sound and Echoes</h3>
                <p>An <strong>echo</strong> is the sound heard after reflection from a distant rigid obstacle after the original sound has ceased.</p>
                <ul>
                  <li><strong>Essential Conditions for Hearing a Distinct Echo:</strong> (1) Minimum time gap of <strong>0.1 s</strong> (persistence of hearing); (2) Minimum distance of reflecting surface in air at 20°C (v ≈ 340 m/s): <strong>d = vt/2 = 340 × 0.1 / 2 = 17 m</strong>; (3) Size of reflector must be large compared to wavelength.</li>
                  <li><strong>SONAR & Echo Ranging:</strong> Total distance travelled is 2d, so <strong>d = (v × t) / 2</strong>. Ultrasonic waves (&gt; 20 kHz) are used because they are highly directional and suffer minimal diffraction.</li>
                </ul>
                <h3>2. Vibrations and Resonance</h3>
                <ul>
                  <li><strong>Natural (Free) Vibrations:</strong> Constant amplitude vibrations in vacuum with frequency depending only on shape, size, and elasticity.</li>
                  <li><strong>Damped Vibrations:</strong> Amplitude gradually decays due to frictional/air resistance (e.g., pendulum in air).</li>
                  <li><strong>Forced Vibrations & Resonance:</strong> When an external periodic force drives a body at a frequency equal to its natural frequency, amplitude becomes very large — this special case is <strong>Resonance</strong> (e.g., tuning fork over air column, soldiers breaking step on bridges).</li>
                </ul>
                <h3>3. Characteristics of Sound</h3>
                <ul>
                  <li><strong>Loudness (Subjective) vs Intensity (Objective):</strong> Depends on amplitude² (L ∝ a²), surface area, distance, and medium density; measured in <strong>decibel (dB)</strong>.</li>
                  <li><strong>Pitch:</strong> Depends on <strong>frequency</strong> (higher frequency = shriller sound).</li>
                  <li><strong>Quality (Timbre):</strong> Depends on <strong>waveform</strong> (number and relative amplitude of overtones/harmonics), distinguishing a sitar from a flute at the same pitch and loudness.</li>
                </ul>
                """,
                SvgDiagrams.echoResonanceSvg(),
                "Echo Ranging (d = vt/2) & Resonance Tube",
                List.of(
                    ContentTemplateHelper.formula("Echo Distance Formula", "d = (v × t) / 2", "d = distance to reflector, v = speed of sound in medium, t = echo return time", "metre (m)", "Valid when source and receiver are at the same position", "Standard", "Total path 2d = v × t", "For t = 0.4 s and v = 340 m/s, d = 340 × 0.4 / 2 = 68 m."),
                    ContentTemplateHelper.formula("Wave Velocity", "v = f × λ", "v = wave speed, f = frequency (Hz), λ = wavelength (m)", "m/s", "Uniform medium", "Standard", "v = λ/T = fλ", "At 1000 Hz and v = 340 m/s, λ = 0.34 m.")
                ),
                List.of(
                    ContentTemplateHelper.physicsNumerical("Basic", "A boy stands 85 m in front of a high cliff and claps. If speed of sound in air is 340 m/s, find the time after which he hears the echo.",
                        "d = 85 m, v = 340 m/s", "Echo time t", "t = 2d / v", "t = (2 × 85) / 340 = 170 / 340", "0.5", "0.5 s", "Because 0.5 s > 0.1 s, a clear distinct echo is heard."),
                    ContentTemplateHelper.physicsNumerical("Intermediate", "A ship sends an ultrasonic pulse to the seabed and receives the echo after 2.4 s. Speed of sound in seawater is 1500 m/s. Find seabed depth.",
                        "t = 2.4 s, v = 1500 m/s", "Depth d", "d = (v × t) / 2", "d = (1500 × 2.4) / 2", "1800", "1800 m", "SONAR divides by 2 because the ultrasonic wave travels down and back.")
                ),
                List.of("17 m minimum echo distance derivation", "Distinction between Forced Vibrations and Resonance", "Mapping Loudness↔Amplitude, Pitch↔Frequency, Quality↔Waveform"),
                List.of("Forgetting the factor of 2 in echo numericals.", "Confusing loudness (subjective sensation in dB) with physical intensity (W/m²).")
            );
            default -> new ContentTemplateHelper.ChapterSpec(
                "Atomic structure, isotopes/isobars/isotones, alpha-beta-gamma emissions, nuclear fission and fusion, background radiation, and radiation safety.",
                "Builds foundational understanding of nuclear stability, medical radiotherapy, carbon-14 dating, and clean nuclear power generation.",
                "Atomic number Z, mass number A, conservation of mass-energy and charge.",
                """
                <h3>1. Nuclear Structure and Isotopes</h3>
                <p>An atom is represented as <strong>ₐXᶻ</strong> (correctly <sup>A</sup><sub>Z</sub>X), where <strong>Z</strong> is atomic number (protons) and <strong>A</strong> is mass number (protons + neutrons).</p>
                <ul>
                  <li><strong>Isotopes:</strong> Same Z, different A (e.g., ¹H, ²H, ³H; ¹²C, ¹⁴C). Identical chemical properties.</li>
                  <li><strong>Isobars:</strong> Same A, different Z (e.g., ¹⁴C and ¹⁴N). Different chemical properties.</li>
                  <li><strong>Isotones:</strong> Same number of neutrons (A − Z), e.g., ²³Na and ²⁴Mg (12 neutrons each).</li>
                </ul>
                <h3>2. Alpha (α), Beta (β), and Gamma (γ) Radiations</h3>
                <ul>
                  <li><strong>Alpha (⁴₂He):</strong> Doubly ionised helium nucleus (+2e, mass 4 u). Highest ionising power, lowest penetrating power (stopped by paper). Decay rule: Z → Z−2, A → A−4.</li>
                  <li><strong>Beta (⁰₋₁e):</strong> Fast-moving nuclear electron (−e). Moderate ionising and penetrating power (stopped by ~5 mm Al). Decay rule: Z → Z+1, A unchanged (neutron → proton + electron + antineutrino).</li>
                  <li><strong>Gamma (γ):</strong> High-frequency electromagnetic radiation (no mass, no charge). Lowest ionising power, highest penetrating power (needs thick lead). Z and A remain unchanged.</li>
                </ul>
                <h3>3. Nuclear Fission, Fusion & Safety</h3>
                <ul>
                  <li><strong>Nuclear Fission:</strong> Heavy nucleus (e.g., ²³⁵U) splits on thermal neutron capture into lighter nuclei + 2–3 neutrons + ~200 MeV energy (controlled in nuclear reactors).</li>
                  <li><strong>Nuclear Fusion:</strong> Light nuclei (e.g., deuterium + tritium) combine at ultra-high temperature (~10⁷ K) to form helium + energy (powers the Sun & stars).</li>
                </ul>
                """,
                SvgDiagrams.radioactivityDeflectionSvg(),
                "Deflection of α, β, γ Rays in Electric/Magnetic Field",
                List.of(
                    ContentTemplateHelper.formula("Alpha Decay Equation", "ᴬ_Z X → ᴬ⁻⁴_{Z-2} Y + ⁴_2 He + Energy", "A = mass number, Z = atomic number", "Dimensionless counts", "Conservation of A and Z", "Standard", "Total A and Z conserved on both sides", "²³⁸₉₂U → ²³⁴₉₀Th + ⁴₂He."),
                    ContentTemplateHelper.formula("Einstein Mass-Energy Equivalence", "E = Δm × c²", "Δm = mass defect (kg), c = 3×10⁸ m/s", "Joule (J) or MeV (1 u ≈ 931.5 MeV)", "Nuclear reactions", "Standard", "Δm converted to binding/kinetic energy", "Loss of 1 u mass releases ~931.5 MeV.")
                ),
                List.of(
                    ContentTemplateHelper.example("Basic", "A nucleus ²⁴₁₁Na emits a beta particle to become Mg. Write the balanced nuclear equation.",
                        "In β⁻ decay, mass number A stays 24 and atomic number Z increases by 1 (11 → 12): ²⁴₁₁Na → ²⁴₁₂Mg + ⁰₋₁e (β⁻)."),
                    ContentTemplateHelper.example("Intermediate", "Why is nuclear fusion called a thermonuclear reaction, and why does it release more energy per unit mass than fission?",
                        "Fusion requires kinetic energy sufficient to overcome electrostatic repulsion between positively charged nuclei (~10⁷ K temperature). Per nucleon/unit mass, the mass defect Δm fraction in light-nuclei fusion is much larger than in heavy-nuclei fission.")
                ),
                List.of("Balancing sequential α and β decay chains", "Comparing charge, mass, ionisation, penetration, and field deflection of α, β, γ", "Background radiation sources & lead-apron safety rules"),
                List.of("Thinking β particles come from orbital shells — they originate inside the nucleus when a neutron transforms into a proton.", "Reversing deflection directions of α (+ve) and β (−ve) in electric/magnetic fields.")
            );
          });
    }
  }

  private static void populateForceWorkEnergy(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Moment of a force (torque), translational & rotational equilibrium, principle of moments, centre of gravity, uniform circular motion, work, kinetic & potential energy, power, and mechanical energy conservation.",
            "Carries ~12 marks in ICSE Science Paper 1 and underpins Machines, Sound, and Electromagnetism.",
            "Newton's laws of motion, vectors/scalars, basic SI units (N, m, s, kg).",
            """
            <h3>1. Moment of a Force (Torque) and Equilibrium</h3>
            <p>The turning effect of a force about a fixed axis is called the <strong>moment of force</strong> or <strong>torque (τ)</strong>.</p>
            <ul>
              <li><strong>Formula:</strong> τ = F × d, where d is the <em>perpendicular distance</em> from the pivot to the line of action of force. SI unit: <strong>N·m</strong>.</li>
              <li><strong>Sign Convention:</strong> Anticlockwise moment = <strong>Positive (+)</strong>; Clockwise moment = <strong>Negative (−)</strong>.</li>
              <li><strong>Couple:</strong> Two equal and opposite parallel forces not acting along the same line produce pure rotation. Moment of couple = Either force × couple arm.</li>
              <li><strong>Principle of Moments:</strong> In rotational equilibrium, Sum of Anticlockwise Moments = Sum of Clockwise Moments.</li>
              <li><strong>Centre of Gravity (CG):</strong> The point through which the entire weight of the body appears to act vertically downward (e.g., geometric centre for sphere/square, intersection of medians for triangular lamina at h/3 from base).</li>
            </ul>
            <h3>2. Uniform Circular Motion (UCM)</h3>
            <p>Motion in a circular path with constant speed is <strong>accelerated motion</strong> because velocity direction continuously changes.</p>
            <ul>
              <li><strong>Centripetal Force:</strong> Real force directed towards the centre keeping the body in circular path.</li>
              <li><strong>Centrifugal Force:</strong> Fictitious/pseudo outward force observed only in the rotating frame.</li>
            </ul>
            <h3>3. Work, Energy, Power & Conservation</h3>
            <ul>
              <li><strong>Work:</strong> W = F s cos θ (SI unit: <strong>Joule</strong>; 1 J = 1 N·m). Work is zero when θ = 90° (e.g., centripetal force or coolie carrying load horizontally).</li>
              <li><strong>Power:</strong> P = W/t = F × v (SI unit: <strong>Watt</strong>; 1 HP = 746 W).</li>
              <li><strong>Energy:</strong> Kinetic Energy K = ½mv² = p²/(2m); Gravitational Potential Energy U = mgh. 1 kWh = 3.6 × 10⁶ J; 1 eV = 1.6 × 10⁻¹⁹ J.</li>
              <li><strong>Conservation of Mechanical Energy:</strong> For a freely falling body or simple pendulum in vacuum, K + U = constant throughout motion.</li>
            </ul>
            """,
            SvgDiagrams.forceMomentsSvg(),
            "Principle of Moments (Balanced Meter Rule) & Pendulum Energy Conservation",
            List.of(
                ContentTemplateHelper.formula("Moment of Force", "τ = F × d", "F = force (N), d = perpendicular distance from pivot (m)", "N·m", "Pivot fixed; d perpendicular to force line", "Anticlockwise +, Clockwise −", "τ = r F sin 90°", "A 15 N force at 0.4 m perpendicular distance produces 6 N·m torque."),
                ContentTemplateHelper.formula("Work Done", "W = F s cos θ", "F = force, s = displacement, θ = angle between F and s", "Joule (J)", "Constant force", "Positive (θ<90°), Zero (θ=90°), Negative (θ>90°)", "W = F·s", "Pulling a box 5 m with 20 N at 60°: W = 20×5×0.5 = 50 J."),
                ContentTemplateHelper.formula("Kinetic Energy & Momentum", "K = ½mv² = p² / (2m)", "m = mass (kg), v = speed (m/s), p = mv", "Joule (J)", "Non-relativistic speeds", "Always ≥ 0", "K = ½m(p/m)²", "Doubling speed quadruples kinetic energy."),
                ContentTemplateHelper.formula("Mechanical Power", "P = W / t = F × v", "W = work (J), t = time (s), v = velocity (m/s)", "Watt (W)", "Constant force along velocity", "1 HP = 746 W", "P = Fs/t = Fv", "Lifting 50 kg by 4 m in 5 s: P = (50×10×4)/5 = 400 W.")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "A uniform metre rule balances horizontally on a knife edge at the 58 cm mark when a 20 gf weight is suspended from one end. Which end is it suspended from, and what is the weight of the rule?",
                    "Pivot at 58 cm, CG of uniform metre rule at 50 cm, W_1 = 20 gf", "Weight of rule W", "Anticlockwise moment = Clockwise moment", "W × (58 − 50) = 20 × (100 − 58) => 8W = 840", "105", "105 gf (weight suspended at 100 cm end)", "Since pivot (58 cm) is right of CG (50 cm), the extra 20 gf must balance on the right end (100 cm) to create clockwise moment."),
                ContentTemplateHelper.physicsNumerical("Intermediate", "A body of mass 2 kg is dropped from a height of 20 m. Calculate its kinetic energy and speed just before hitting the ground (g = 10 m/s²).",
                    "m = 2 kg, h = 20 m, g = 10 m/s²", "KE and speed v", "K_bottom = U_top = mgh; ½mv² = mgh", "K = 2 × 10 × 20 = 400 J; v = √(2 × 10 × 20)", "400 J, 20 m/s", "400 J and 20 m/s", "By conservation of mechanical energy, all initial potential energy converts to kinetic energy.")
            ),
            List.of("Metre rule balancing problems with non-central pivots", "Work done = 0 cases (circular motion, normal reaction)", "KE vs momentum comparisons when mass or velocity changes"),
            List.of("Using the pivot scale reading directly instead of (pivot − CG) as lever arm distance.", "Forgetting to convert cm to m or gf to N when Joule/Watt is asked.")
        ));
  }

  private static void populateMachines(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Technical terms (Load, Effort, MA, VR, Efficiency η), Principle of a machine, Levers (Classes I, II, III), Single fixed pulley, Single movable pulley, and Block-and-Tackle pulley systems.",
            "High-scoring Mechanics chapter with guaranteed diagram + numerical problems in ICSE Physics.",
            "Moment of force, tension in inextensible strings, gravitational weight W = mg.",
            """
            <h3>1. Fundamental Machine Parameters</h3>
            <ul>
              <li><strong>Mechanical Advantage (MA):</strong> Ratio of Load (L) to Effort (E), <strong>MA = L / E</strong>. (No unit).</li>
              <li><strong>Velocity Ratio (VR):</strong> Ratio of velocity of effort to velocity of load = <strong>d_E / d_L</strong>. VR depends <em>only on geometry</em>, never on friction.</li>
              <li><strong>Efficiency (η):</strong> Ratio of work output to work input = <strong>MA / VR</strong> (or %η = (MA/VR) × 100). Ideal machine: η = 1 (MA = VR). Practical machine: η &lt; 1 due to friction and weight of moving parts.</li>
            </ul>
            <h3>2. Levers (Principle: L × load arm = E × effort arm)</h3>
            <ul>
              <li><strong>Class I (Fulcrum in middle):</strong> See-saw, scissors, crowbar. MA can be &gt; 1, = 1, or &lt; 1.</li>
              <li><strong>Class II (Load in middle):</strong> Nutcracker, wheelbarrow, bottle opener. Effort arm &gt; Load arm, so <strong>MA &gt; 1 always</strong> (force multiplier).</li>
              <li><strong>Class III (Effort in middle):</strong> Sugar tongs, forearm lifting weight, knife. Load arm &gt; Effort arm, so <strong>MA &lt; 1 always</strong> (speed multiplier).</li>
            </ul>
            <h3>3. Pulley Systems</h3>
            <ul>
              <li><strong>Single Fixed Pulley:</strong> VR = 1, Ideal MA = 1. Only changes direction of effort conveniently downwards.</li>
              <li><strong>Single Movable Pulley:</strong> VR = 2, Ideal MA = 2. Used as force multiplier (effort = L/2 ideally).</li>
              <li><strong>Block and Tackle System with n pulleys:</strong> VR = n (number of strands supporting the movable lower block). If weight of lower block is w, E = (L + w)/n, MA = n / (1 + w/L), η = 1 − w/(nE).</li>
            </ul>
            """,
            SvgDiagrams.pulleySystemSvg(),
            "Block and Tackle Pulley System (n = 4 pulleys, VR = 4)",
            List.of(
                ContentTemplateHelper.formula("MA, VR & Efficiency Relation", "MA = VR × η", "MA = L/E, VR = d_E/d_L, η = efficiency (decimal)", "Dimensionless", "All simple machines", "η ≤ 1", "η = W_out/W_in = (L·d_L)/(E·d_E) = MA/VR", "If VR = 4 and η = 80% (0.8), MA = 4 × 0.8 = 3.2."),
                ContentTemplateHelper.formula("Block & Tackle Effort with Lower Block Weight w", "n × E = L + w", "n = number of pulleys/strands, w = weight of lower block", "Newton (N) or kgf", "Neglecting pulley friction", "VR = n", "Total upward tension nT balances L + w", "For n = 4, L = 180 kgf, w = 20 kgf => E = (180+20)/4 = 50 kgf.")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "A block and tackle system of 5 pulleys is used to raise a load of 500 N through 2 m by applying an effort of 125 N. Find VR, MA, and Efficiency.",
                    "n = 5, L = 500 N, E = 125 N, d_L = 2 m", "VR, MA, and η", "VR = n; MA = L/E; η = (MA/VR)×100", "VR = 5; MA = 500/125 = 4; η = (4/5)×100", "VR=5, MA=4, η=80%", "VR = 5, MA = 4, Efficiency = 80%", "Effort moves d_E = n × d_L = 5 × 2 = 10 m."),
                ContentTemplateHelper.example("Intermediate", "Why is a Class III lever used in sugar tongs or human forearm even though its mechanical advantage is less than 1?",
                    "A Class III lever gives a gain in speed (velocity ratio < 1, so load moves faster/further than effort) and precision control at the tip.")
            ),
            List.of("Drawing tension arrows accurately on block-and-tackle diagrams", "Identifying lever classes from everyday objects", "Calculating effort & efficiency when lower block weight w is given"),
            List.of("Drawing the effort strand upward in a standard block-and-tackle when n is even — effort pulls DOWN from the top fixed block.", "Saying VR decreases with friction — VR stays constant; only MA and efficiency decrease.")
        ));
  }

  private static void populateRefractionLenses(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Laws of refraction (Snell's Law), refractive index, lateral displacement in glass slab, real & apparent depth, prism deviation, critical angle & total internal reflection (TIR), convex & concave lenses, ray diagrams, lens formula, magnification, and power.",
            "Highest-weightage unit in Light (~14 marks); ray diagram accuracy and sign convention are heavily tested.",
            "Rectilinear propagation of light, basic trigonometry (sin i / sin r), geometry of triangles.",
            """
            <h3>1. Refraction & Total Internal Reflection (TIR)</h3>
            <ul>
              <li><strong>Snell's Law:</strong> sin i / sin r = μ (refractive index) = c / v = λ_air / λ_medium.</li>
              <li><strong>Principle of Reversibility & Real/Apparent Depth:</strong> μ = Real Depth / Apparent Depth; Shift = Real Depth × (1 − 1/μ).</li>
              <li><strong>Prism Deviation:</strong> δ = (i₁ + i₂) − (r₁ + r₂) and A = r₁ + r₂. At minimum deviation, i₁ = i₂ and refracted ray is parallel to base.</li>
              <li><strong>Critical Angle (i_c):</strong> Angle of incidence in denser medium for which angle of refraction in rarer medium is 90°. <strong>sin i_c = 1 / μ</strong> (≈ 42° for crown glass, ≈ 24° for diamond).</li>
              <li><strong>Conditions for TIR:</strong> (1) Light must travel from <em>denser to rarer</em> medium; (2) Angle of incidence i &gt; i_c. Used in 45°-90°-45° totally reflecting prisms (periscope, binoculars) and optical fibres.</li>
            </ul>
            <h3>2. Convex and Concave Lenses</h3>
            <ul>
              <li><strong>Cartesian Sign Convention:</strong> Optical centre O is origin; incident light goes left → right. Distances in direction of light are <strong>+ve</strong> (convex f is <strong>+ve</strong>, real v is <strong>+ve</strong>); opposite are <strong>−ve</strong> (object u is always <strong>−ve</strong>, concave f is <strong>−ve</strong>).</li>
              <li><strong>Lens Formula:</strong> 1/f = 1/v − 1/u. <strong>Magnification:</strong> m = v / u = h₂ / h₁ (m is negative for real inverted image, positive for virtual erect image).</li>
              <li><strong>Power of Lens:</strong> P = 1 / f(in metres) = 100 / f(in cm). SI unit: <strong>Dioptre (D)</strong>.</li>
            </ul>
            """,
            SvgDiagrams.convexLensRaySvg(),
            "Convex Lens Ray Diagram (Object between F₁ and 2F₁ → Real, Inverted, Magnified Image beyond 2F₂)",
            List.of(
                ContentTemplateHelper.formula("Snell's Law & Critical Angle", "μ = sin i / sin r = 1 / sin i_c", "μ = refractive index, i_c = critical angle", "No unit", "Denser to rarer for i_c", "μ > 1", "At i = i_c, r = 90°, sin 90° = 1", "For μ = 1.5, sin i_c = 1/1.5 = 0.667 ⇒ i_c ≈ 42°."),
                ContentTemplateHelper.formula("Thin Lens Formula", "1/f = 1/v − 1/u", "f = focal length, v = image distance, u = object distance", "m or cm (consistent)", "Thin lens, paraxial rays", "u < 0 always; convex f > 0, concave f < 0", "Standard Cartesian convention", "With u = −30 cm, f = +20 cm: 1/v = 1/20 + 1/(−30) = 1/60 ⇒ v = +60 cm."),
                ContentTemplateHelper.formula("Lens Power", "P = 1 / f(m) = 100 / f(cm)", "f = focal length", "Dioptre (D)", "Sign of P matches sign of f", "+D convex, −D concave", "Reciprocal of focal length in metres", "f = +25 cm ⇒ P = +100/25 = +4 D.")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "An object is placed at a distance of 15 cm in front of a convex lens of focal length 10 cm. Find the position, nature, and magnification of the image.",
                    "u = −15 cm, f = +10 cm", "Image distance v, magnification m, and nature", "1/f = 1/v − 1/u; m = v/u", "1/v = 1/10 + 1/(−15) = (3 − 2)/30 = 1/30 ⇒ v = +30 cm; m = 30/(−15) = −2", "+30 cm, m = −2", "v = +30 cm (on other side), Real, Inverted, Magnified (2×)", "Since u is between F (10 cm) and 2F (20 cm), image forms beyond 2F."),
                ContentTemplateHelper.physicsNumerical("Intermediate", "A coin lies at the bottom of a water tank 1.6 m deep. Given μ_water = 4/3, find the apparent depth and vertical shift.",
                    "Real depth = 1.6 m, μ = 4/3", "Apparent depth and shift", "Apparent depth = Real depth / μ; Shift = Real − Apparent", "Apparent = 1.6 / (4/3) = 1.2 m; Shift = 1.6 − 1.2 = 0.4 m", "1.2 m, shift 0.4 m", "Apparent depth = 1.2 m, Shift = 0.4 m", "Refracted rays bend away from normal, making the coin appear raised by 0.4 m.")
            ),
            List.of("All 6 ray diagrams of convex lens + 2 of concave lens with arrows", "Right-angled isosceles (45°-90°-45°) prism turning rays by 90° and 180°", "Sign errors in lens formula"),
            List.of("Using mirror formula (1/v + 1/u) instead of lens formula (1/v − 1/u).", "Omitting arrowheads on light rays in diagrams — ICSE deducts marks for missing arrows.")
        ));
  }

  private static void populateCurrentElectricity(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Electric current, potential difference, Ohm's law, resistance & resistivity, series & parallel combinations, cell EMF & internal resistance, electrical power & energy billing, and household ring circuits with fuse, earthing, and colour codes.",
            "Core high-weightage unit (~14 marks) combining circuit numericals with practical domestic safety.",
            "Charge conservation, potential energy, basic algebra of fractions for parallel resistors.",
            """
            <h3>1. Ohm's Law, Resistance & EMF</h3>
            <ul>
              <li><strong>Ohm's Law:</strong> At constant temperature, I ∝ V, i.e., <strong>V = I R</strong>. Ohmic conductors give a straight-line V–I graph passing through origin; slope of V vs I gives R.</li>
              <li><strong>Specific Resistance (Resistivity ρ):</strong> R = ρ L / A (SI unit of ρ: <strong>Ω·m</strong>). Resistivity depends only on material and temperature, NOT on length or thickness.</li>
              <li><strong>EMF (ε) and Terminal Voltage (V):</strong> ε = V + Ir = I(R + r), where r is internal resistance of the cell and Ir is voltage drop inside the cell.</li>
            </ul>
            <h3>2. Series & Parallel Resistors</h3>
            <ul>
              <li><strong>Series:</strong> R_s = R₁ + R₂ + ... (Same current I; voltage divides).</li>
              <li><strong>Parallel:</strong> 1/R_p = 1/R₁ + 1/R₂ + ... (Same voltage V; current divides).</li>
            </ul>
            <h3>3. Electrical Power & Household Circuits</h3>
            <ul>
              <li><strong>Power & Energy:</strong> P = VI = I²R = V²/R (Watt). Energy E = P × t = VIt. Commercial unit: <strong>1 kWh = 3.6 × 10⁶ J</strong>.</li>
              <li><strong>Household Wiring & Colour Code (New International Standard):</strong> Live = <strong>Brown</strong> (old Red), Neutral = <strong>Light Blue</strong> (old Black), Earth = <strong>Green or Yellow</strong>.</li>
              <li><strong>Safety Rules:</strong> Fuse (low melting point Pb-Sn alloy) and Switch MUST always be connected on the <strong>Live wire</strong>; all appliances are connected in <strong>parallel</strong> (ring system).</li>
            </ul>
            """,
            SvgDiagrams.circuitDiagramSvg(),
            "Mixed Series-Parallel Circuit with Cell EMF (ε), Internal Resistance (r), Ammeter & Voltmeter",
            List.of(
                ContentTemplateHelper.formula("Cell EMF & Internal Resistance", "I = ε / (R + r); V = ε − Ir", "ε = EMF (V), R = external resistance (Ω), r = internal resistance (Ω)", "Volt (V), Ampere (A)", "Closed circuit", "V < ε when drawing current", "Total resistance = R + r", "If ε = 6 V, r = 1 Ω, R = 5 Ω ⇒ I = 6/6 = 1 A, V = 6 − 1 = 5 V."),
                ContentTemplateHelper.formula("Electrical Power & Billing", "P = VI = V²/R; Cost = (Watts × hours / 1000) × rate", "P in W, t in h", "Watt (W) / kWh", "Steady supply voltage", "Standard", "1 unit = 1 kWh = 1000 W × 3600 s", "A 2 kW heater run for 3 h consumes 6 kWh (6 units).")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "Two resistors of 4 Ω and 6 Ω are connected in parallel, and this combination is connected in series with a 2.6 Ω resistor and a 10 V battery (r = 0 Ω). Find total resistance and current.",
                    "R₁ = 4 Ω, R₂ = 6 Ω (parallel), R₃ = 2.6 Ω (series), V = 10 V", "Total R and current I", "1/R_p = 1/R₁ + 1/R₂; R_total = R_p + R₃; I = V/R_total", "R_p = (4×6)/(4+6) = 2.4 Ω; R_total = 2.4 + 2.6 = 5 Ω; I = 10/5 = 2 A", "5 Ω, 2 A", "Total R = 5 Ω, Circuit current = 2 A", "Parallel equivalent is always smaller than the smallest parallel branch."),
                ContentTemplateHelper.physicsNumerical("Intermediate", "An electric oven rated 2000 W, 220 V is used for 2 hours daily for 30 days. Calculate the monthly electricity bill at ₹6.50 per kWh.",
                    "P = 2000 W = 2 kW, time = 2 × 30 = 60 h, rate = ₹6.50/kWh", "Monthly bill", "Energy (kWh) = P(kW) × t(h); Cost = Energy × rate", "Energy = 2 × 60 = 120 kWh; Cost = 120 × 6.50", "₹780", "₹780.00", "Always convert Watts to kilowatts by dividing by 1000 before multiplying by hours.")
            ),
            List.of("Mixed resistor + internal resistance circuits", "Why switches/fuses go on the live wire", "Three-pin plug earth pin (longer & thicker) safety explanation"),
            List.of("Taking slope of I-vs-V graph directly as R — slope of V-vs-I is R, whereas slope of I-vs-V is 1/R.", "Forgetting internal resistance r when computing circuit current.")
        ));
  }

  private static void populateElectromagnetism(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Oersted's experiment, right-hand thumb rule, solenoid polarity, electromagnets vs permanent magnets, Lorentz force & Fleming's Left-Hand Rule, DC motor, Faraday's laws, Lenz's law, Fleming's Right-Hand Rule, AC generator, and Step-up/Step-down transformers.",
            "Bridges electricity and magnetism (~10 marks), featuring rule-based direction questions and transformer numericals.",
            "Electric current, magnetic poles, magnetic field lines.",
            """
            <h3>1. Magnetic Effect of Current & DC Motor</h3>
            <ul>
              <li><strong>Right-Hand Thumb Rule:</strong> Thumb points along current; curled fingers give direction of circular magnetic field lines.</li>
              <li><strong>Clock Rule (Solenoid Polarity):</strong> Looking at a coil face, if current is <strong>Anticlockwise → North pole</strong>; if <strong>Clockwise → South pole</strong>.</li>
              <li><strong>Fleming's Left-Hand Rule (Motor Rule):</strong> Thumb = <strong>Force/Motion</strong>, Forefinger = <strong>Magnetic Field (N→S)</strong>, Middle finger = <strong>Current (+→−)</strong>.</li>
              <li><strong>DC Motor:</strong> Converts electrical energy to mechanical energy using a split-ring commutator (reverses coil current every half rotation to maintain unidirectional torque).</li>
            </ul>
            <h3>2. Electromagnetic Induction, AC Generator & Transformer</h3>
            <ul>
              <li><strong>Faraday's Laws:</strong> Changing magnetic flux linked with a coil induces an EMF proportional to the rate of change of flux.</li>
              <li><strong>Lenz's Law:</strong> Induced current always opposes the cause producing it (consequence of conservation of energy).</li>
              <li><strong>Fleming's Right-Hand Rule (Generator Rule):</strong> Thumb = Motion of conductor, Forefinger = Field, Middle finger = Induced Current.</li>
              <li><strong>AC Generator:</strong> Converts mechanical energy to AC electrical energy using <strong>slip rings</strong>.</li>
              <li><strong>Transformer:</strong> Works on mutual induction (AC only!). <strong>Step-up:</strong> N_s &gt; N_p (V_s &gt; V_p, I_s &lt; I_p). <strong>Step-down:</strong> N_s &lt; N_p (V_s &lt; V_p). Laminated soft iron core minimises eddy current and hysteresis losses.</li>
            </ul>
            """,
            SvgDiagrams.transformerSvg(),
            "Step-Up / Step-Down Transformer on Laminated Soft Iron Core (Vs/Vp = Ns/Np)",
            List.of(
                ContentTemplateHelper.formula("Ideal Transformer Relation", "V_s / V_p = N_s / N_p = I_p / I_s", "V = voltage, N = turns, I = current (p=primary, s=secondary)", "Ratio (no unit)", "AC input only; 100% ideal efficiency P_in = P_out", "V ∝ N, I ∝ 1/N", "V_p I_p = V_s I_s", "With N_p=200, N_s=1000, V_p=220 V ⇒ V_s = 220 × (1000/200) = 1100 V."),
                ContentTemplateHelper.formula("Magnetic Force on Conductor", "F = I B L sin θ", "I = current, B = magnetic field, L = length", "Newton (N)", "Maximum when conductor ⊥ B (θ=90°)", "Direction by Fleming's Left-Hand Rule", "Qualitative in ICSE", "Zero force when current is parallel to magnetic field.")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "A transformer steps down 220 V AC to 11 V. If the primary coil has 1000 turns, calculate the number of turns in the secondary coil.",
                    "V_p = 220 V, V_s = 11 V, N_p = 1000", "Secondary turns N_s", "N_s / N_p = V_s / V_p", "N_s = 1000 × (11 / 220) = 50", "50", "50 turns", "Since V_s < V_p, N_s < N_p confirming a step-down transformer."),
                ContentTemplateHelper.example("Intermediate", "Why does a transformer NOT work with a DC battery source, and why is its core laminated?",
                    "DC produces constant magnetic flux (zero rate of change dΦ/dt = 0), so no EMF is induced in the secondary coil. The soft iron core is laminated into thin insulated sheets to block large circulating eddy currents and reduce heat loss.")
            ),
            List.of("Distinction: DC Motor (split-ring commutator, Left-Hand Rule) vs AC Generator (slip rings, Right-Hand Rule)", "Why soft iron is used for electromagnets vs steel for permanent magnets", "Transformer turns-ratio & current-ratio numericals"),
            List.of("Mixing up Left-Hand Rule (Motor) and Right-Hand Rule (Generator).", "Applying transformer ratio to DC sources.")
        ));
  }

  private static void populateCalorimetry(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.populateStructuredPhysicsChapter(ch, note, topics,
        new ContentTemplateHelper.ChapterSpec(
            "Heat vs temperature, thermal/heat capacity (C'), specific heat capacity (c), calorimeter & principle of method of mixtures, natural consequences of water's high specific heat, change of phase, and specific latent heat of fusion of ice.",
            "Guarantees at least one multi-step mixture/phase-change numerical (~10 marks) in the ICSE board paper.",
            "States of matter, thermal equilibrium, energy conservation.",
            """
            <h3>1. Heat Capacity & Specific Heat Capacity</h3>
            <ul>
              <li><strong>Specific Heat Capacity (c):</strong> Heat required to raise temperature of 1 kg of a substance by 1 K (or 1°C). <strong>Q = m c ΔT</strong>. SI unit: <strong>J kg⁻¹ K⁻¹</strong>.</li>
              <li><strong>Water's High Specific Heat (4200 J kg⁻¹ K⁻¹):</strong> Explains land & sea breezes, hot water bottles, engine coolants, and mild coastal climates.</li>
              <li><strong>Heat Capacity (C'):</strong> C' = Q / ΔT = m × c (SI unit: <strong>J K⁻¹</strong>).</li>
              <li><strong>Principle of Method of Mixtures:</strong> When no heat escapes to surroundings, <strong>Heat lost by hot body = Heat gained by cold body (+ calorimeter)</strong>.</li>
            </ul>
            <h3>2. Change of Phase & Latent Heat</h3>
            <ul>
              <li><strong>Specific Latent Heat (L):</strong> Heat absorbed/released by 1 kg of substance during isothermal phase change. <strong>Q = m L</strong> (SI unit: <strong>J kg⁻¹</strong>).</li>
              <li><strong>Specific Latent Heat of Fusion of Ice:</strong> L_ice = <strong>3.36 × 10⁵ J kg⁻¹</strong> (or 336 J g⁻¹ / 80 cal g⁻¹).</li>
              <li><strong>Heating Curve of Ice:</strong> Temperature remains constant at 0°C while ice melts (all heat breaks intermolecular bonds to increase potential energy, not kinetic energy).</li>
            </ul>
            """,
            SvgDiagrams.heatingCurveSvg(),
            "Heating Curve of Ice (-10°C Ice → 0°C Ice → 0°C Water → 100°C Water → Steam)",
            List.of(
                ContentTemplateHelper.formula("Sensible Heat Equation", "Q = m × c × ΔT", "m = mass (kg), c = specific heat capacity (J kg⁻¹ K⁻¹), ΔT = temp change (K or °C)", "Joule (J)", "No phase change during ΔT", "ΔT in K = ΔT in °C", "Definition of c", "Heating 2 kg water from 20°C to 70°C: Q = 2 × 4200 × 50 = 420,000 J."),
                ContentTemplateHelper.formula("Latent Heat Equation", "Q = m × L", "m = mass (kg), L = specific latent heat (J kg⁻¹)", "Joule (J)", "Constant temperature phase change", "At 0°C or 100°C", "Isothermal state change", "Melting 0.5 kg ice at 0°C: Q = 0.5 × 336000 = 168,000 J.")
            ),
            List.of(
                ContentTemplateHelper.physicsNumerical("Basic", "Calculate the total heat required to convert 200 g of ice at 0°C into water at 50°C. (L_ice = 336 J/g, c_water = 4.2 J/g°C).",
                    "m = 200 g, L = 336 J/g, c = 4.2 J/g°C, ΔT = 50 − 0 = 50°C", "Total heat Q", "Q = mL + mcΔT", "Q = (200 × 336) + (200 × 4.2 × 50) = 67,200 + 42,000", "109200", "109,200 J (or 109.2 kJ)", "Two distinct stages: latent heat for melting at 0°C, then sensible heat from 0°C to 50°C."),
                ContentTemplateHelper.physicsNumerical("Intermediate", "50 g of metal at 100°C is dropped into 100 g of water at 20°C in a calorimeter of negligible heat capacity. Final temperature is 24°C. Find specific heat capacity of metal (c_w = 4.2 J/g°C).",
                    "m_m = 50 g, T_m = 100°C, m_w = 100 g, T_w = 20°C, T_f = 24°C", "c_metal", "m_m c_m (T_m − T_f) = m_w c_w (T_f − T_w)", "50 × c_m × (100 − 24) = 100 × 4.2 × (24 − 20) => 3800 c_m = 1680", "0.44", "0.442 J g⁻¹ °C⁻¹ (442 J kg⁻¹ K⁻¹)", "By method of mixtures, heat lost by metal equals heat gained by water.")
            ),
            List.of("Heating curve plateau explanation (PE increases, KE constant)", "Why ice at 0°C cools a drink more effectively than water at 0°C", "Calorimeter copper construction (thin walls, low c, polished outer surface)"),
            List.of("Mixing grams and kg or cal and Joules in the same equation.", "Forgetting to include the latent heat term mL when ice melts.")
        ));
  }
}
