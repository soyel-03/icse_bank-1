package com.icsebank.seed;

/**
 * Generates scientifically and mathematically accurate labelled SVG diagrams for ICSE 2027 notes and questions.
 */
public final class SvgDiagrams {

  private SvgDiagrams() {}

  public static String forceMomentsSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Balanced Meter Rule Moment Diagram">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <rect x="60" y="96" width="520" height="16" rx="4" fill="#0b1f3a"/>
          <polygon points="350,112 334,148 366,148" fill="#c59b27"/>
          <line x1="40" y1="148" x2="600" y2="148" stroke="#64748b" stroke-width="2"/>
          <line x1="310" y1="112" x2="310" y2="165" stroke="#0f8a5f" stroke-width="3"/>
          <polygon points="310,175 304,162 316,162" fill="#0f8a5f"/>
          <text x="275" y="195" font-size="12" font-weight="bold" fill="#0f8a5f">CG (50 cm): W = 105 gf</text>
          <line x1="570" y1="112" x2="570" y2="165" stroke="#dc2626" stroke-width="3"/>
          <polygon points="570,175 564,162 576,162" fill="#dc2626"/>
          <text x="485" y="195" font-size="12" font-weight="bold" fill="#dc2626">100 cm: 20 gf</text>
          <text x="335" y="166" font-size="12" font-weight="bold" fill="#0b1f3a">Pivot (58 cm)</text>
          <text x="305" y="84" font-size="11" fill="#0b1f3a">8 cm</text>
          <text x="450" y="84" font-size="11" fill="#0b1f3a">42 cm</text>
          <text x="160" y="34" font-size="14" font-weight="bold" fill="#0b1f3a">Principle of Moments: 105 × 8 = 20 × 42 = 840 gf·cm</text>
        </svg>
        """;
  }

  public static String pulleySystemSvg() {
    return """
        <svg viewBox="0 0 640 260" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Block and Tackle Pulley System VR 4">
          <rect width="640" height="260" rx="12" fill="#f8fafc"/>
          <rect x="200" y="20" width="240" height="14" rx="4" fill="#0b1f3a"/>
          <line x1="320" y1="34" x2="320" y2="55" stroke="#0b1f3a" stroke-width="3"/>
          <circle cx="320" cy="75" r="24" fill="#e2e8f0" stroke="#0b1f3a" stroke-width="3"/>
          <circle cx="320" cy="112" r="16" fill="#cbd5e1" stroke="#0b1f3a" stroke-width="2.5"/>
          <circle cx="320" cy="175" r="24" fill="#e2e8f0" stroke="#0f8a5f" stroke-width="3"/>
          <line x1="296" y1="75" x2="296" y2="175" stroke="#0f8a5f" stroke-width="2.5"/>
          <line x1="304" y1="112" x2="304" y2="175" stroke="#0f8a5f" stroke-width="2.5"/>
          <line x1="336" y1="112" x2="336" y2="175" stroke="#0f8a5f" stroke-width="2.5"/>
          <line x1="344" y1="75" x2="385" y2="195" stroke="#c59b27" stroke-width="3"/>
          <polygon points="387,204 377,193 389,190" fill="#c59b27"/>
          <text x="396" y="195" font-size="13" font-weight="bold" fill="#b45309">Effort (E ↓)</text>
          <rect x="285" y="212" width="70" height="32" rx="5" fill="#0b1f3a"/>
          <line x1="320" y1="199" x2="320" y2="212" stroke="#0b1f3a" stroke-width="3"/>
          <text x="296" y="233" font-size="12" font-weight="bold" fill="#ffffff">Load L</text>
          <text x="30" y="65" font-size="13" font-weight="bold" fill="#0b1f3a">Upper Fixed Block</text>
          <text x="30" y="180" font-size="13" font-weight="bold" fill="#0f8a5f">Lower Movable Block</text>
          <text x="30" y="210" font-size="12" fill="#475569">4 Supporting Strands ⇒ VR = 4</text>
        </svg>
        """;
  }

  public static String convexLensRaySvg() {
    return """
        <svg viewBox="0 0 640 260" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Convex Lens Ray Diagram">
          <rect width="640" height="260" rx="12" fill="#f8fafc"/>
          <line x1="20" y1="135" x2="620" y2="135" stroke="#475569" stroke-width="1.5"/>
          <path d="M320,35 Q342,135 320,235 Q298,135 320,35 Z" fill="#dbeafe" stroke="#0b1f3a" stroke-width="2.5"/>
          <line x1="320" y1="28" x2="320" y2="242" stroke="#94a3b8" stroke-dasharray="4,4"/>
          <circle cx="140" cy="135" r="3" fill="#0b1f3a"/><text x="128" y="152" font-size="11" fill="#0b1f3a">2F₁</text>
          <circle cx="230" cy="135" r="3" fill="#0b1f3a"/><text x="223" y="152" font-size="11" fill="#0b1f3a">F₁</text>
          <circle cx="410" cy="135" r="3" fill="#0b1f3a"/><text x="403" y="152" font-size="11" fill="#0b1f3a">F₂</text>
          <circle cx="500" cy="135" r="3" fill="#0b1f3a"/><text x="490" y="152" font-size="11" fill="#0b1f3a">2F₂</text>
          <!-- Object AB between F1 and 2F1 -->
          <line x1="185" y1="135" x2="185" y2="85" stroke="#0f8a5f" stroke-width="3"/>
          <polygon points="185,78 180,88 190,88" fill="#0f8a5f"/>
          <text x="175" y="72" font-size="12" font-weight="bold" fill="#0f8a5f">Object</text>
          <!-- Ray 1: parallel to axis then through F2 -->
          <line x1="185" y1="80" x2="320" y2="80" stroke="#dc2626" stroke-width="2"/>
          <line x1="320" y1="80" x2="545" y2="218" stroke="#dc2626" stroke-width="2"/>
          <!-- Ray 2: through optical centre O -->
          <line x1="185" y1="80" x2="545" y2="218" stroke="#2563eb" stroke-width="2"/>
          <!-- Real inverted image beyond 2F2 -->
          <line x1="545" y1="135" x2="545" y2="210" stroke="#c59b27" stroke-width="3"/>
          <polygon points="545,218 540,206 550,206" fill="#c59b27"/>
          <text x="515" y="236" font-size="12" font-weight="bold" fill="#b45309">Real Image</text>
        </svg>
        """;
  }

  public static String prismDispersionSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Dispersion of White Light Through Prism">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <polygon points="240,200 330,50 420,200" fill="#e0f2fe" stroke="#0b1f3a" stroke-width="2.5"/>
          <line x1="60" y1="150" x2="282" y2="130" stroke="#0b1f3a" stroke-width="3.5"/>
          <text x="65" y="138" font-size="12" font-weight="bold" fill="#0b1f3a">White Light</text>
          <line x1="282" y1="130" x2="380" y2="134" stroke="#dc2626" stroke-width="2"/>
          <line x1="282" y1="130" x2="394" y2="156" stroke="#7c3aed" stroke-width="2"/>
          <line x1="380" y1="134" x2="560" y2="112" stroke="#dc2626" stroke-width="2.5"/>
          <line x1="384" y1="138" x2="560" y2="128" stroke="#f97316" stroke-width="2.5"/>
          <line x1="387" y1="143" x2="560" y2="144" stroke="#eab308" stroke-width="2.5"/>
          <line x1="390" y1="148" x2="560" y2="160" stroke="#16a34a" stroke-width="2.5"/>
          <line x1="392" y1="152" x2="560" y2="176" stroke="#2563eb" stroke-width="2.5"/>
          <line x1="394" y1="156" x2="560" y2="192" stroke="#7c3aed" stroke-width="2.5"/>
          <text x="568" y="116" font-size="11" font-weight="bold" fill="#dc2626">Red (Min δ, Max λ)</text>
          <text x="568" y="195" font-size="11" font-weight="bold" fill="#7c3aed">Violet (Max δ, Min λ)</text>
        </svg>
        """;
  }

  public static String echoResonanceSvg() {
    return """
        <svg viewBox="0 0 640 220" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Echo Reflection Diagram">
          <rect width="640" height="220" rx="12" fill="#f8fafc"/>
          <circle cx="95" cy="110" r="22" fill="#0b1f3a"/>
          <text x="68" y="152" font-size="12" font-weight="bold" fill="#0b1f3a">Source</text>
          <rect x="520" y="35" width="32" height="150" fill="#475569"/>
          <text x="502" y="204" font-size="12" font-weight="bold" fill="#0b1f3a">Cliff / Reflector</text>
          <line x1="125" y1="95" x2="510" y2="95" stroke="#0f8a5f" stroke-width="2.5"/>
          <polygon points="516,95 504,89 504,101" fill="#0f8a5f"/>
          <text x="255" y="84" font-size="12" font-weight="bold" fill="#0f8a5f">Incident Sound (d)</text>
          <line x1="510" y1="125" x2="125" y2="125" stroke="#c59b27" stroke-width="2.5" stroke-dasharray="6,4"/>
          <polygon points="119,125 131,119 131,131" fill="#c59b27"/>
          <text x="250" y="146" font-size="12" font-weight="bold" fill="#b45309">Reflected Echo (d)</text>
          <text x="210" y="190" font-size="13" font-weight="bold" fill="#0b1f3a">Total Path = 2d = v × t  ⇒  d ≥ 17 m (air, 0.1 s)</text>
        </svg>
        """;
  }

  public static String circuitDiagramSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Mixed Series-Parallel Resistor Circuit">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <rect x="90" y="55" width="460" height="130" fill="none" stroke="#0b1f3a" stroke-width="2.5"/>
          <!-- Parallel branch -->
          <rect x="170" y="30" width="130" height="50" fill="#f8fafc" stroke="#0b1f3a" stroke-width="2"/>
          <rect x="195" y="20" width="80" height="20" rx="3" fill="#dbeafe" stroke="#0b1f3a" stroke-width="2"/>
          <text x="220" y="34" font-size="11" font-weight="bold" fill="#0b1f3a">R₁ = 4 Ω</text>
          <rect x="195" y="70" width="80" height="20" rx="3" fill="#dbeafe" stroke="#0b1f3a" stroke-width="2"/>
          <text x="220" y="84" font-size="11" font-weight="bold" fill="#0b1f3a">R₂ = 6 Ω</text>
          <!-- Series resistor -->
          <rect x="370" y="45" width="90" height="22" rx="3" fill="#dcfce7" stroke="#0f8a5f" stroke-width="2"/>
          <text x="385" y="60" font-size="11" font-weight="bold" fill="#0f8a5f">R₃ = 2.6 Ω</text>
          <!-- Cell EMF and internal resistance -->
          <rect x="260" y="170" width="120" height="30" fill="#f8fafc"/>
          <line x1="295" y1="168" x2="295" y2="202" stroke="#0b1f3a" stroke-width="4"/>
          <line x1="312" y1="176" x2="312" y2="194" stroke="#0b1f3a" stroke-width="2"/>
          <text x="265" y="220" font-size="12" font-weight="bold" fill="#0b1f3a">ε = 10 V, r = 0 Ω ⇒ R_total = 5 Ω, I = 2 A</text>
          <circle cx="130" cy="120" r="16" fill="#fef3c7" stroke="#c59b27" stroke-width="2"/>
          <text x="125" y="124" font-size="13" font-weight="bold" fill="#b45309">A</text>
        </svg>
        """;
  }

  public static String transformerSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Step-Down Transformer Diagram">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <rect x="190" y="45" width="260" height="150" rx="8" fill="#cbd5e1" stroke="#0b1f3a" stroke-width="3"/>
          <rect x="240" y="85" width="160" height="70" rx="4" fill="#f8fafc" stroke="#0b1f3a" stroke-width="2"/>
          <path d="M165,70 C210,70 210,90 165,90 C210,90 210,110 165,110 C210,110 210,130 165,130 C210,130 210,150 165,150 C210,150 210,170 165,170" fill="none" stroke="#0f8a5f" stroke-width="3"/>
          <path d="M475,85 C430,85 430,115 475,115 C430,115 430,145 475,145" fill="none" stroke="#c59b27" stroke-width="3"/>
          <text x="40" y="115" font-size="12" font-weight="bold" fill="#0f8a5f">Primary (Np, Vp AC)</text>
          <text x="490" y="115" font-size="12" font-weight="bold" fill="#b45309">Secondary (Ns, Vs)</text>
          <text x="248" y="124" font-size="11" font-weight="bold" fill="#0b1f3a">Laminated Soft Iron Core</text>
        </svg>
        """;
  }

  public static String heatingCurveSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Heating Curve of Ice to Steam">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <line x1="70" y1="200" x2="590" y2="200" stroke="#0b1f3a" stroke-width="2"/>
          <line x1="70" y1="30" x2="70" y2="200" stroke="#0b1f3a" stroke-width="2"/>
          <polyline points="80,190 140,150 250,150 400,65 530,65 575,38" fill="none" stroke="#0f8a5f" stroke-width="3.5"/>
          <text x="15" y="154" font-size="11" font-weight="bold" fill="#0b1f3a">0°C</text>
          <text x="10" y="69" font-size="11" font-weight="bold" fill="#0b1f3a">100°C</text>
          <text x="150" y="142" font-size="11" font-weight="bold" fill="#c59b27">Melting (mL_ice)</text>
          <text x="415" y="57" font-size="11" font-weight="bold" fill="#c59b27">Boiling (mL_vap)</text>
          <text x="275" y="222" font-size="12" font-weight="bold" fill="#0b1f3a">Heat Supplied (Q) / Time →</text>
        </svg>
        """;
  }

  public static String radioactivityDeflectionSvg() {
    return """
        <svg viewBox="0 0 640 230" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Alpha Beta Gamma Electric Field Deflection">
          <rect width="640" height="230" rx="12" fill="#f8fafc"/>
          <rect x="65" y="90" width="55" height="50" rx="6" fill="#0b1f3a"/>
          <text x="72" y="119" font-size="11" font-weight="bold" fill="#ffffff">Pb Box</text>
          <rect x="210" y="30" width="220" height="14" fill="#dc2626"/>
          <text x="275" y="24" font-size="11" font-weight="bold" fill="#dc2626">(+) Positive Plate</text>
          <rect x="210" y="185" width="220" height="14" fill="#2563eb"/>
          <text x="275" y="216" font-size="11" font-weight="bold" fill="#2563eb">(−) Negative Plate</text>
          <line x1="120" y1="115" x2="540" y2="115" stroke="#0f8a5f" stroke-width="2.5"/>
          <text x="546" y="119" font-size="12" font-weight="bold" fill="#0f8a5f">γ (Undeflected)</text>
          <path d="M120,115 Q320,115 510,55" fill="none" stroke="#dc2626" stroke-width="2.5"/>
          <text x="516" y="58" font-size="12" font-weight="bold" fill="#dc2626">β⁻ (Stronger deflection to +)</text>
          <path d="M120,115 Q320,115 510,162" fill="none" stroke="#2563eb" stroke-width="2.5"/>
          <text x="516" y="166" font-size="12" font-weight="bold" fill="#2563eb">α²⁺ (Slight deflection to −)</text>
        </svg>
        """;
  }

  public static String periodicTrendsSvg() {
    return """
        <svg viewBox="0 0 640 230" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Periodic Trends Matrix">
          <rect width="640" height="230" rx="12" fill="#f8fafc"/>
          <rect x="130" y="45" width="380" height="130" rx="10" fill="#ffffff" stroke="#0b1f3a" stroke-width="2.5"/>
          <line x1="160" y1="30" x2="480" y2="30" stroke="#0f8a5f" stroke-width="3"/>
          <polygon points="488,30 476,24 476,36" fill="#0f8a5f"/>
          <text x="175" y="20" font-size="12" font-weight="bold" fill="#0f8a5f">Across Period (L → R): Atomic Size ↓ | IE ↑ | EA ↑ | EN ↑ | Non-metallic ↑</text>
          <line x1="100" y1="55" x2="100" y2="165" stroke="#c59b27" stroke-width="3"/>
          <polygon points="100,173 94,161 106,161" fill="#c59b27"/>
          <text x="12" y="108" font-size="11" font-weight="bold" fill="#b45309">Down Group</text>
          <text x="12" y="124" font-size="11" font-weight="bold" fill="#b45309">Size ↑ | IE ↓</text>
          <text x="12" y="140" font-size="11" font-weight="bold" fill="#b45309">Metallic ↑</text>
          <text x="180" y="95" font-size="13" font-weight="bold" fill="#0b1f3a">Group 1 (Alkali Metals) → Group 17 (Halogens)</text>
          <text x="190" y="122" font-size="12" fill="#475569">Largest Atom in Period: Group 1 | Smallest: Group 17</text>
          <text x="190" y="146" font-size="12" fill="#475569">Highest Electronegativity: Fluorine (F = 4.0)</text>
        </svg>
        """;
  }

  public static String coordinateBondSvg() {
    return """
        <svg viewBox="0 0 640 220" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Coordinate Bond Formation in Hydronium Ion">
          <rect width="640" height="220" rx="12" fill="#f8fafc"/>
          <text x="45" y="42" font-size="14" font-weight="bold" fill="#0b1f3a">Coordinate (Dative) Bond in Hydronium Ion (H₃O⁺)</text>
          <text x="70" y="115" font-size="18" font-weight="bold" fill="#0f8a5f">H — Ö̈ — H</text>
          <text x="108" y="142" font-size="11" fill="#475569">(2 lone pairs on O)</text>
          <text x="235" y="115" font-size="18" font-weight="bold" fill="#0b1f3a">+</text>
          <text x="280" y="115" font-size="18" font-weight="bold" fill="#dc2626">H⁺</text>
          <text x="260" y="142" font-size="11" fill="#dc2626">(empty orbital)</text>
          <text x="350" y="115" font-size="18" font-weight="bold" fill="#0b1f3a">→</text>
          <rect x="405" y="65" width="165" height="90" rx="8" fill="#ffffff" stroke="#0b1f3a" stroke-width="2"/>
          <text x="430" y="115" font-size="17" font-weight="bold" fill="#0b1f3a">[ H — O → H ]⁺</text>
          <text x="478" y="88" font-size="14" font-weight="bold" fill="#0b1f3a">|</text>
          <text x="475" y="77" font-size="14" font-weight="bold" fill="#0b1f3a">H</text>
          <text x="415" y="178" font-size="11" font-weight="bold" fill="#b45309">Arrow (→) = Lone pair donated by O to H⁺</text>
        </svg>
        """;
  }

  public static String electrolysisCellSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Electrolysis of CuSO4 Using Copper Electrodes">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <rect x="170" y="75" width="300" height="135" rx="6" fill="#dbeafe" stroke="#0b1f3a" stroke-width="2.5"/>
          <rect x="215" y="50" width="22" height="125" fill="#b45309" stroke="#0b1f3a" stroke-width="1.5"/>
          <rect x="403" y="50" width="22" height="125" fill="#b45309" stroke="#0b1f3a" stroke-width="1.5"/>
          <line x1="226" y1="50" x2="226" y2="25" stroke="#0b1f3a" stroke-width="2.5"/>
          <line x1="414" y1="50" x2="414" y2="25" stroke="#0b1f3a" stroke-width="2.5"/>
          <line x1="226" y1="25" x2="414" y2="25" stroke="#0b1f3a" stroke-width="2.5"/>
          <text x="155" y="42" font-size="12" font-weight="bold" fill="#dc2626">Anode (+)</text>
          <text x="435" y="42" font-size="12" font-weight="bold" fill="#0f8a5f">Cathode (−)</text>
          <text x="255" y="135" font-size="13" font-weight="bold" fill="#1d4ed8">Aq. CuSO₄ + H₂SO₄</text>
          <text x="235" y="162" font-size="11" fill="#0b1f3a">Anode: Cu → Cu²⁺ + 2e⁻ (diminishes)</text>
          <text x="235" y="182" font-size="11" fill="#0f8a5f">Cathode: Cu²⁺ + 2e⁻ → Cu (thickens)</text>
        </svg>
        """;
  }

  public static String mathCircleTheoremSvg() {
    return """
        <svg viewBox="0 0 640 240" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Circle Angle at Centre Theorem">
          <rect width="640" height="240" rx="12" fill="#f8fafc"/>
          <circle cx="220" cy="125" r="82" fill="#ffffff" stroke="#0b1f3a" stroke-width="2.5"/>
          <circle cx="220" cy="125" r="3.5" fill="#0b1f3a"/>
          <text x="226" y="128" font-size="12" font-weight="bold" fill="#0b1f3a">O</text>
          <polyline points="155,175 220,43 285,175" fill="none" stroke="#0f8a5f" stroke-width="2.5"/>
          <polyline points="155,175 220,125 285,175" fill="none" stroke="#c59b27" stroke-width="2.5"/>
          <text x="215" y="34" font-size="12" font-weight="bold" fill="#0f8a5f">C (θ)</text>
          <text x="138" y="190" font-size="12" font-weight="bold" fill="#0b1f3a">A</text>
          <text x="290" y="190" font-size="12" font-weight="bold" fill="#0b1f3a">B</text>
          <text x="206" y="148" font-size="12" font-weight="bold" fill="#b45309">2θ</text>
          <text x="355" y="95" font-size="13" font-weight="bold" fill="#0b1f3a">Angle at Centre = 2 × Angle at Circumference</text>
          <text x="355" y="122" font-size="12" fill="#475569">• ∠AOB = 2 ∠ACB</text>
          <text x="355" y="144" font-size="12" fill="#475569">• Angle in semicircle = 90°</text>
          <text x="355" y="166" font-size="12" fill="#475569">• Opposite angles of cyclic quad sum to 180°</text>
        </svg>
        """;
  }

  public static String mathCoordinateSvg() {
    return """
        <svg viewBox="0 0 640 230" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Coordinate Geometry Reflection and Line">
          <rect width="640" height="230" rx="12" fill="#f8fafc"/>
          <line x1="60" y1="115" x2="340" y2="115" stroke="#475569" stroke-width="2"/>
          <line x1="200" y1="20" x2="200" y2="210" stroke="#475569" stroke-width="2"/>
          <circle cx="265" cy="65" r="4.5" fill="#0f8a5f"/><text x="274" y="65" font-size="12" font-weight="bold" fill="#0f8a5f">P(3, 2)</text>
          <circle cx="265" cy="165" r="4.5" fill="#c59b27"/><text x="274" y="170" font-size="12" font-weight="bold" fill="#b45309">P'(3, -2) [M_x]</text>
          <circle cx="135" cy="65" r="4.5" fill="#2563eb"/><text x="72" y="65" font-size="12" font-weight="bold" fill="#2563eb">P''(-3, 2)</text>
          <line x1="265" y1="65" x2="265" y2="165" stroke="#c59b27" stroke-dasharray="4,4"/>
          <text x="375" y="80" font-size="13" font-weight="bold" fill="#0b1f3a">Reflection Rules (ICSE 2027)</text>
          <text x="375" y="106" font-size="12" fill="#475569">• M_x(x, y) = (x, −y)</text>
          <text x="375" y="128" font-size="12" fill="#475569">• M_y(x, y) = (−x, y)</text>
          <text x="375" y="150" font-size="12" fill="#475569">• M_O(x, y) = (−x, −y)</text>
          <text x="375" y="172" font-size="12" fill="#475569">• M_{x=a}(x, y) = (2a − x, y)</text>
        </svg>
        """;
  }

  public static String mathMensurationOgiveSvg() {
    return """
        <svg viewBox="0 0 640 230" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Combined Cone-Cylinder Solid and Ogive">
          <rect width="640" height="230" rx="12" fill="#f8fafc"/>
          <polygon points="140,40 90,115 190,115" fill="#dbeafe" stroke="#0b1f3a" stroke-width="2"/>
          <rect x="90" y="115" width="100" height="80" fill="#dcfce7" stroke="#0b1f3a" stroke-width="2"/>
          <text x="72" y="214" font-size="11" font-weight="bold" fill="#0b1f3a">Cone + Cylinder (r, h, l)</text>
          <line x1="330" y1="190" x2="585" y2="190" stroke="#0b1f3a" stroke-width="2"/>
          <line x1="330" y1="35" x2="330" y2="190" stroke="#0b1f3a" stroke-width="2"/>
          <path d="M335,185 Q420,165 460,112 T575,45" fill="none" stroke="#0f8a5f" stroke-width="3"/>
          <line x1="330" y1="112" x2="460" y2="112" stroke="#c59b27" stroke-dasharray="4,4" stroke-width="2"/>
          <line x1="460" y1="112" x2="460" y2="190" stroke="#c59b27" stroke-dasharray="4,4" stroke-width="2"/>
          <text x="292" y="116" font-size="11" font-weight="bold" fill="#b45309">N/2</text>
          <text x="442" y="208" font-size="11" font-weight="bold" fill="#b45309">Median</text>
          <text x="380" y="34" font-size="12" font-weight="bold" fill="#0b1f3a">Cumulative Frequency Curve (Ogive)</text>
        </svg>
        """;
  }
}
