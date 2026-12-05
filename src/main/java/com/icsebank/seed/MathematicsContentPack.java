package com.icsebank.seed;

import com.icsebank.entity.*;
import java.util.*;

/**
 * Provides verified ICSE 2027 Mathematics (M.L. Aggarwal Class 10) chapter notes,
 * structured worked examples, and formula sheets for all 18 prescribed chapters.
 */
public final class MathematicsContentPack {

  private MathematicsContentPack() {}

  public static void buildNoteForChapter(Chapter ch, ChapterNote note, List<SyllabusTopic> topics) {
    ContentTemplateHelper.ChapterSpec spec = switch (ch.getSlug()) {
      case "math-gst" -> spec(
          "Intra-state (CGST + SGST) and inter-state (IGST) Goods and Services Tax calculations, list price, discounts, and total billing amounts.",
          "Guarantees 4–5 marks in Section A of the ICSE Mathematics paper.",
          "Percentages, profit & discount.",
          """
          <h3>1. Intra-State vs Inter-State GST</h3>
          <ul>
            <li><strong>Intra-state (within same state):</strong> GST is split equally into <strong>CGST = r/2 %</strong> and <strong>SGST = r/2 %</strong>.</li>
            <li><strong>Inter-state (between two states):</strong> Entire GST is charged as <strong>IGST = r %</strong>.</li>
            <li><strong>Tax Calculation Order:</strong> First apply trade discount on Marked/List Price to get Sale Price (SP). Then compute GST on the <em>discounted Sale Price</em>!</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "GST Billing Flow (List Price → Discount → Taxable SP → CGST/SGST or IGST)",
          List.of(ContentTemplateHelper.formula("Total Invoice Bill", "Bill = SP × (1 + GST%/100)", "SP = Marked Price × (1 − Discount%/100)", "Rupees (₹)", "After discount", "Standard", "Percentage", "MP ₹2000, 10% discount ⇒ SP = ₹1800; 18% GST ⇒ ₹324; Bill = ₹2124.")),
          List.of(ContentTemplateHelper.example("Basic", "An article marked at ₹5,000 is sold at 20% discount with 12% GST (intra-state). Find CGST, SGST, and total bill.",
              "Discounted SP = 5000 × 0.80 = ₹4,000. CGST = 6% of 4000 = ₹240; SGST = ₹240. Total Bill = 4000 + 240 + 240 = ₹4,480.")),
          List.of("Sequential discounts before GST", "Finding List Price when GST-inclusive bill is given"),
          List.of("Computing GST on Marked Price instead of discounted Sale Price.")
      );
      case "math-banking" -> spec(
          "Recurring Deposit (RD) accounts: monthly instalment P, number of months n, annual rate r%, qualifying principal, simple interest I, and Maturity Value (MV).",
          "Reliable 3–4 mark Section A question every year.",
          "Simple interest, quadratic/linear equation solving.",
          """
          <h3>1. Recurring Deposit Formulae</h3>
          <p>When a fixed amount <strong>P</strong> is deposited every month for <strong>n</strong> months at <strong>r% p.a.</strong>:</p>
          <ul>
            <li><strong>Interest (I):</strong> I = P × [n(n+1) / (2 × 12)] × (r / 100)</li>
            <li><strong>Maturity Value (MV):</strong> MV = (P × n) + I</li>
          </ul>
          """,
          SvgDiagrams.mathMensurationOgiveSvg(), "RD Principal Accumulation Over n Months",
          List.of(ContentTemplateHelper.formula("RD Interest & Maturity Value", "I = P × [n(n+1)/24] × (r/100); MV = Pn + I", "P = monthly deposit, n = months, r = rate % p.a.", "Rupees (₹)", "Fixed monthly deposit", "Standard", "Sum of 1+2+...+n = n(n+1)/2", "P=₹1000, n=24, r=8% ⇒ I = 1000×(24×25/24)×0.08 = ₹2000 ⇒ MV = ₹26,000.")),
          List.of(ContentTemplateHelper.example("Basic", "Kiran deposits ₹800/month in an RD account for 1.5 years and gets ₹15,084 on maturity. Find rate of interest.",
              "n = 18 months, Total deposit = 800 × 18 = ₹14,400. Interest I = 15,084 − 14,400 = ₹684. 684 = 800 × (18×19/24) × (r/100) = 114r ⇒ r = 6% p.a.")),
          List.of("Converting years to months (n)", "Solving quadratic in n when MV, P, r are given"),
          List.of("Substituting n in years instead of months.")
      );
      case "math-shares-dividends" -> spec(
          "Nominal Value (NV), Market Value (MV), shares at par/premium/discount, annual dividend income, and percentage return on investment.",
          "Core Commercial Mathematics topic (4–5 marks).",
          "Percentages and unitary method.",
          """
          <h3>1. Shares & Dividends</h3>
          <ul>
            <li><strong>Dividend is ALWAYS paid on Nominal Value (NV / Face Value):</strong> Annual Income = No. of shares × (Dividend% / 100) × NV.</li>
            <li><strong>Total Investment</strong> = No. of shares × Market Value (MV).</li>
            <li><strong>Return %</strong> = (Annual Income / Total Investment) × 100. Also, Dividend% × NV = Return% × MV.</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Investment Return Relationship",
          List.of(ContentTemplateHelper.formula("Share Income & Return", "Income = N × (d%/100) × NV; Return% = (Income / (N × MV)) × 100", "N = number of shares", "₹ / %", "Annual dividend", "Standard", "Unitary", "₹100 share at ₹125 paying 15% dividend gives 12% return.")),
          List.of(ContentTemplateHelper.example("Basic", "A man invests ₹22,500 in ₹50 shares available at 10% discount. If dividend is 12%, find his annual income.",
              "MV = 50 − 5 = ₹45. Shares = 22500/45 = 500. Income = 500 × 0.12 × 50 = ₹3,000.")),
          List.of("Comparing two share investments", "Buying and selling shares to reinvest"),
          List.of("Calculating dividend on Market Value instead of Nominal Value.")
      );
      case "math-linear-inequations" -> spec(
          "Solving single-variable linear inequations over replacement sets N, W, Z, and R, and representing solution sets on a number line.",
          "Quick, guaranteed 3-mark Section A question.",
          "Number systems (N, W, Z, R).",
          """
          <h3>1. Rules for Linear Inequations</h3>
          <ul>
            <li>Multiplying or dividing both sides by a <strong>negative number reverses the inequality sign</strong> (&lt; becomes &gt;).</li>
            <li><strong>Number line plotting:</strong> Solid dot (●) for ≤ or ≥; hollow circle (○) for &lt; or &gt;; thick shaded line only when replacement set is Real numbers (R).</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Number Line Representation (Z vs R)",
          List.of(ContentTemplateHelper.formula("Sign Reversal Rule", "If a < b and k < 0, then ak > bk", "k is negative multiplier/divisor", "Real/Integer", "All linear inequations", "Sign flips on ×/−ve", "Algebraic axiom", "−2x ≤ 6 ⇒ x ≥ −3.")),
          List.of(ContentTemplateHelper.example("Basic", "Solve: −3 ≤ 1 − 2x < 7, x ∈ Z.",
              "Subtract 1: −4 ≤ −2x < 6. Divide by −2 (flip signs!): 2 ≥ x > −3 ⇒ {−2, −1, 0, 1, 2}.")),
          List.of("Compound inequalities A ≤ B < C (split into two)", "Correct replacement set formatting (dots vs shaded line)"),
          List.of("Forgetting to reverse the inequality sign when dividing by −2.")
      );
      case "math-quadratic-equations" -> spec(
          "Standard form ax² + bx + c = 0, factorisation, Shridharacharya quadratic formula, discriminant D = b² − 4ac (nature of roots), and two-decimal-place word problems.",
          "High-weightage Algebra unit (~8 marks).",
          "Algebraic identities, square roots.",
          """
          <h3>1. Quadratic Formula & Discriminant</h3>
          <ul>
            <li><strong>Formula:</strong> x = [−b ± √(b² − 4ac)] / (2a).</li>
            <li><strong>Nature of Roots (D = b² − 4ac):</strong> D &gt; 0 ⇒ real & distinct; D = 0 ⇒ real & equal; D &lt; 0 ⇒ no real roots.</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Discriminant & Root Behaviour",
          List.of(ContentTemplateHelper.formula("Quadratic Formula", "x = (−b ± √(b² − 4ac)) / 2a", "a ≠ 0", "Dimensionless", "D ≥ 0 for real roots", "Standard", "Completing the square", "x²−5x+6=0 ⇒ x = 2, 3.")),
          List.of(ContentTemplateHelper.example("Intermediate", "Solve 2x² − 7x + 4 = 0 correct to 2 decimal places.",
              "D = 49 − 32 = 17. x = (7 ± √17)/4 = (7 ± 4.123)/4 ⇒ x = 2.78 or 0.72.")),
          List.of("Speed-distance-time & consecutive-number word problems", "Significant figures / 2-decimal rounding"),
          List.of("Rejecting negative roots without checking context, or rounding √D too early.")
      );
      case "math-ratio-proportion" -> spec(
          "Ratio properties, continued proportion (a/b = b/c), mean proportional, and solving equations using Componendo, Dividendo, Alternendo, and Invertendo.",
          "Regularly tested 3–4 mark Algebra problem.",
          "Fractions and algebraic manipulation.",
          """
          <h3>1. Componendo & Dividendo and k-Method</h3>
          <ul>
            <li>If a/b = c/d, then <strong>(a + b)/(a − b) = (c + d)/(c − d)</strong> (Componendo & Dividendo).</li>
            <li><strong>Continued Proportion:</strong> a/b = b/c = k ⇒ b = ck, a = ck² (useful for symmetric proofs).</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Proportion Transformations",
          List.of(ContentTemplateHelper.formula("Componendo & Dividendo", "(a + b)/(a − b) = (c + d)/(c − d)", "Given a/b = c/d", "Ratio", "b ≠ ±a, d ≠ ±c", "Standard", "Add & divide", "Used to eliminate radicals like √(x+1) + √(x−1).")),
          List.of(ContentTemplateHelper.example("Intermediate", "Using properties of proportion, solve for x: (√(x+5) + √(x−5)) / (√(x+5) − √(x−5)) = 5.",
              "Applying Componendo & Dividendo: 2√(x+5) / 2√(x−5) = (5+1)/(5−1) = 6/4 = 3/2. Squaring: (x+5)/(x−5) = 9/4 ⇒ 4x+20 = 9x−45 ⇒ 5x = 65 ⇒ x = 13.")),
          List.of("Radical equations via Componendo & Dividendo", "k-method proofs for continued proportion"),
          List.of("Squaring before applying Componendo & Dividendo — apply C&D first so middle terms cancel!")
      );
      case "math-factor-theorem" -> spec(
          "Remainder theorem, Factor theorem, finding unknown coefficients, and complete factorisation of cubic polynomials.",
          "Guaranteed 3–4 mark Algebra problem.",
          "Polynomial division and quadratic factorisation.",
          """
          <h3>1. Remainder & Factor Theorems</h3>
          <ul>
            <li><strong>Remainder Theorem:</strong> When f(x) is divided by (x − a), Remainder = <strong>f(a)</strong>.</li>
            <li><strong>Factor Theorem:</strong> (x − a) is a factor of f(x) iff <strong>f(a) = 0</strong>.</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Polynomial Root-Factor Link",
          List.of(ContentTemplateHelper.formula("Factor Theorem", "(x − a) | f(x) ⇔ f(a) = 0", "f(x) polynomial degree ≤ 3", "Algebraic", "Linear divisor (x − a)", "Standard", "Remainder = 0", "For f(x)=x³−6x²+11x−6, f(1)=0 ⇒ (x−1) is a factor.")),
          List.of(ContentTemplateHelper.example("Basic", "Factorise completely: x³ − 3x² − 4x + 12.",
              "Test x = 2: f(2) = 8 − 12 − 8 + 12 = 0 ⇒ (x − 2) is a factor. Dividing gives x² − x − 6 = (x − 3)(x + 2). Hence (x − 2)(x − 3)(x + 2).")),
          List.of("Finding two unknowns a, b given two remainders/factors", "Cubic factorisation by trial + long division"),
          List.of("Stopping after finding one factor — 'factorise completely' requires all 3 linear factors!")
      );
      case "math-matrices" -> spec(
          "Order of matrices, types, transpose, addition/subtraction, scalar multiplication, and 2×2 matrix multiplication.",
          "High-accuracy 4–6 mark Algebra topic.",
          "Signed integer arithmetic.",
          """
          <h3>1. Matrix Operations</h3>
          <ul>
            <li><strong>Compatibility for Multiplication A × B:</strong> Number of columns of A MUST equal number of rows of B. Note: <strong>AB ≠ BA</strong> in general!</li>
            <li><strong>Identity Matrix (I₂):</strong> [[1, 0], [0, 1]].</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Row-by-Column Matrix Multiplication",
          List.of(ContentTemplateHelper.formula("2×2 Matrix Product", "(AB)_ij = Σ A_ik B_kj", "Row i of A dotted with Column j of B", "Matrix", "Cols(A) = Rows(B)", "Not commutative", "Linear algebra", "Find X in AX = B by testing order of X first.")),
          List.of(ContentTemplateHelper.example("Basic", "If A = [[2, 1], [0, −3]], find A² − 2A + I.",
              "A² = [[4, −1], [0, 9]]. 2A = [[4, 2], [0, −6]]. I = [[1, 0], [0, 1]]. Result = [[1, −3], [0, 16]].")),
          List.of("Determining order of unknown matrix M in A × M = B", "Evaluating A² + pA + qI"),
          List.of("Multiplying matrices element-wise instead of row-by-column.")
      );
      case "math-ap-gp" -> spec(
          "Arithmetic Progression (AP) and Geometric Progression (GP): nth term, sum of n terms, arithmetic/geometric means, and word problems.",
          "Verified ICSE 2027 Algebra topic (~7 marks).",
          "Exponents, simultaneous linear equations.",
          """
          <h3>1. AP vs GP Formulae</h3>
          <ul>
            <li><strong>AP:</strong> T_n = a + (n−1)d; S_n = (n/2)[2a + (n−1)d] = (n/2)(a + l).</li>
            <li><strong>GP:</strong> T_n = a rⁿ⁻¹; S_n = a(rⁿ − 1)/(r − 1) for r &gt; 1 (or a(1 − rⁿ)/(1 − r) for r &lt; 1).</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Linear AP vs Exponential GP Growth",
          List.of(ContentTemplateHelper.formula("AP & GP nth Term", "AP: T_n = a + (n−1)d | GP: T_n = a rⁿ⁻¹", "a = first term, d = common diff, r = common ratio", "Real", "Finite n terms", "Standard", "Inductive", "In GP 3, 6, 12..., T_5 = 3 × 2⁴ = 48.")),
          List.of(ContentTemplateHelper.example("Intermediate", "Find the sum of the first 6 terms of the GP: 2, 6, 18, ...",
              "a = 2, r = 3, n = 6. S_6 = 2(3⁶ − 1)/(3 − 1) = 729 − 1 = 728.")),
          List.of("Three numbers in AP (a−d, a, a+d) and GP (a/r, a, ar)", "Sum of multiples between two limits"),
          List.of("Using (rⁿ − 1) as r^(n−1) — notice the −1 is subtracted from rⁿ, not in the exponent!")
      );
      case "math-reflection" -> spec(
          "Reflection of points across x-axis, y-axis, origin, lines x = a and y = b, and identifying invariant points.",
          "Guaranteed 4-mark graph question in Section B.",
          "Cartesian coordinate plane plotting.",
          """
          <h3>1. Reflection Transformations</h3>
          <ul>
            <li><strong>M_x(x, y) = (x, −y)</strong> | <strong>M_y(x, y) = (−x, y)</strong> | <strong>M_O(x, y) = (−x, −y)</strong>.</li>
            <li><strong>M_{x=a}(x, y) = (2a − x, y)</strong> | <strong>M_{y=b}(x, y) = (x, 2b − y)</strong>.</li>
            <li><strong>Invariant Point:</strong> A point that lies ON the mirror line itself so its image coincides with itself.</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Coordinate Plane Reflection Transformations",
          List.of(ContentTemplateHelper.formula("Reflection in x = a", "P'(2a − x, y)", "Mirror line x = a", "Units", "Cartesian plane", "Standard", "Midpoint of P and P' is (a, y)", "Reflect (3, 4) in x = 1 ⇒ (2(1)−3, 4) = (−1, 4).")),
          List.of(ContentTemplateHelper.example("Basic", "Point P(4, −3) is reflected in the origin to P', and P' is reflected in the y-axis to P''. Find P' and P''.",
              "P' = M_O(4, −3) = (−4, 3). P'' = M_y(−4, 3) = (4, 3). Single transformation mapping P to P'' is reflection in the x-axis!")),
          List.of("Plotting reflected polygons & naming geometric shapes (kite, trapezium, arrowhead)", "Finding invariant points"),
          List.of("Forgetting to state scale on graph paper (e.g., 2 cm = 1 unit) and writing vertex labels.")
      );
      case "math-coordinate-line" -> spec(
          "Internal section formula, midpoint, triangle centroid, slope/gradient m = (y₂−y₁)/(x₂−x₁), parallel & perpendicular lines, and equation of a straight line.",
          "Major Coordinate Geometry unit (~8 marks).",
          "Linear equations in two variables.",
          """
          <h3>1. Section Formula & Straight Lines</h3>
          <ul>
            <li><strong>Section Formula (m₁:m₂):</strong> ((m₁x₂ + m₂x₁)/(m₁+m₂), (m₁y₂ + m₂y₁)/(m₁+m₂)).</li>
            <li><strong>Slope & Angle:</strong> m = tan θ = (y₂ − y₁)/(x₂ − x₁). Parallel: m₁ = m₂; Perpendicular: <strong>m₁ × m₂ = −1</strong>.</li>
            <li><strong>Line Equations:</strong> y = mx + c; y − y₁ = m(x − x₁).</li>
          </ul>
          """,
          SvgDiagrams.mathCoordinateSvg(), "Gradient, Midpoint & Perpendicular Bisector",
          List.of(ContentTemplateHelper.formula("Perpendicular Line Slope", "m₁ × m₂ = −1", "Non-vertical perpendicular lines", "Dimensionless", "90° intersection", "Opposite reciprocals", "Geometric rotation", "Line ⊥ to slope 2/3 has slope −3/2.")),
          List.of(ContentTemplateHelper.example("Intermediate", "Find the equation of the perpendicular bisector of segment joining A(2, 5) and B(6, −3).",
              "Midpoint M = (4, 1). Slope of AB = (−3−5)/(6−2) = −2. Perpendicular slope m = 1/2. Equation: y − 1 = ½(x − 4) ⇒ x − 2y − 2 = 0.")),
          List.of("Finding ratio in which x-axis or y-axis divides AB", "Collinearity using equal slopes"),
          List.of("Swapping m₁ and m₂ in section formula — remember m₁ multiplies x₂, NOT x₁!")
      );
      case "math-similarity" -> spec(
          "Basic Proportionality Theorem (Thales), AA/SAS/SSS triangle similarity, ratio of areas of similar triangles (k²), and scale factors for maps and 3D models.",
          "Essential Geometry chapter (~7 marks).",
          "Parallel line angle properties, congruence.",
          """
          <h3>1. Similarity & Scale Models</h3>
          <ul>
            <li><strong>Area Theorem:</strong> If ΔABC ~ ΔPQR with side ratio k, then <strong>Area(ΔABC) / Area(ΔPQR) = k²</strong>.</li>
            <li><strong>Scale Models:</strong> Length_actual = k × Length_model; Area_actual = k² × Area_model; Volume_actual = <strong>k³</strong> × Volume_model.</li>
          </ul>
          """,
          SvgDiagrams.mathCircleTheoremSvg(), "Similar Triangles & Scale Factor k, k², k³",
          List.of(ContentTemplateHelper.formula("Area & Volume Scaling", "Area Ratio = k²; Volume Ratio = k³", "k = linear scale factor", "Ratio", "Similar figures/solids", "Always > 0", "Dimension scaling", "Scale 1:50 ⇒ model volume × 50³ = actual volume.")),
          List.of(ContentTemplateHelper.example("Intermediate", "A model of a ship is built to a scale of 1 : 200. If the deck area of the model is 0.4 m², find the actual deck area.",
              "k = 200. Actual area = 0.4 × 200² = 0.4 × 40,000 = 16,000 m².")),
          List.of("BPT parallel-line riders", "Unit conversions in map scale problems (cm² to km², m³ to litres)"),
          List.of("Using k instead of k² for area or k³ for volume in model problems.")
      );
      case "math-loci-constructions" -> spec(
          "Three standard loci (circle, perpendicular bisector, angle bisector) and ruler-compass constructions of circumcircle, incircle, tangents from an external point, and regular hexagon.",
          "Hands-on Geometry scoring unit (~6 marks).",
          "Perpendicular bisector and angle bisector constructions.",
          """
          <h3>1. Loci & Constructions</h3>
          <ul>
            <li><strong>Circumcentre:</strong> Intersection of ⊥ bisectors of sides (equidistant from vertices).</li>
            <li><strong>Incentre:</strong> Intersection of angle bisectors (equidistant from sides).</li>
            <li><strong>Tangents from External Point P:</strong> Join OP, bisect OP at M, draw circle with centre M & radius MO cutting given circle at T₁, T₂.</li>
          </ul>
          """,
          SvgDiagrams.mathCircleTheoremSvg(), "Circumcircle, Incircle & Tangent Construction Geometry",
          List.of(ContentTemplateHelper.formula("Regular Hexagon Angle", "Each interior angle = 120°; Side = Circumradius R", "6 equilateral triangles", "Degrees", "Regular hexagon", "Standard", "Polygon sum (n−2)180/n", "Draw circumcircle of radius a, then step off arcs of radius a.")),
          List.of(ContentTemplateHelper.example("Basic", "Which locus locates a point P inside ΔABC equidistant from sides AB and BC, and equidistant from vertices A and C?",
              "Equidistant from sides AB & BC ⇒ Angle bisector of ∠ABC. Equidistant from vertices A & C ⇒ Perpendicular bisector of AC. Their intersection is P.")),
          List.of("Leaving all construction arcs clearly visible", "Using semi-circle 90° property for tangent construction"),
          List.of("Confusing circumcentre (⊥ bisectors of sides) with incentre (angle bisectors).")
      );
      case "math-circles" -> spec(
          "Angle at centre = 2× angle at circumference, angles in same segment, angle in semicircle (90°), cyclic quadrilaterals, tangent-radius perpendicularity, equal tangents, and alternate segment theorem.",
          "Highest-weightage Geometry chapter (~9 marks).",
          "Triangle angle sum, isosceles triangle properties.",
          """
          <h3>1. Key Circle Theorems</h3>
          <ul>
            <li><strong>Central Angle Theorem:</strong> ∠AOB = 2∠ACB. Angle in a semicircle = 90°.</li>
            <li><strong>Cyclic Quadrilateral:</strong> Opposite angles are supplementary (A + C = 180°); exterior angle = interior opposite angle.</li>
            <li><strong>Tangent-Secant Properties:</strong> Tangent ⊥ radius at contact; PA = PB; <strong>PA × PB = PT²</strong>; Alternate Segment Theorem (angle between tangent and chord = angle in alternate segment).</li>
          </ul>
          """,
          SvgDiagrams.mathCircleTheoremSvg(), "Central Angle, Cyclic & Tangent-Chord Theorems",
          List.of(ContentTemplateHelper.formula("Tangent-Secant Property", "PT² = PA × PB", "PT = tangent, PAB = secant", "units²", "External point P", "Standard", "Similar ΔPTA ~ ΔPBT", "If PA = 4 cm, AB = 5 cm ⇒ PB = 9 cm ⇒ PT = √(4×9) = 6 cm.")),
          List.of(ContentTemplateHelper.example("Intermediate", "In a tangent-secant figure, PA = 4 cm and AB = 5 cm. Find tangent length PT.",
              "PB = PA + AB = 4 + 5 = 9 cm. PT² = PA × PB = 4 × 9 = 36 ⇒ PT = 6 cm.")),
          List.of("Alternate segment theorem angle-chasing", "Writing explicit theorem reason beside every step"),
          List.of("Taking PT² = PA × AB instead of PA × PB (total secant length from P).")
      );
      case "math-mensuration" -> spec(
          "Curved surface area, total surface area, and volume of cylinder, hollow cylinder, cone, sphere, hemisphere, combined solids, and melting/recasting conservation of volume.",
          "Major 8-mark numerical chapter.",
          "Circle area πr², Pythagoras theorem l² = r² + h².",
          """
          <h3>1. 3D Solids Formulae</h3>
          <ul>
            <li><strong>Cylinder:</strong> CSA = 2πrh, TSA = 2πr(r+h), Vol = πr²h.</li>
            <li><strong>Cone:</strong> l = √(r²+h²), CSA = πrl, TSA = πr(r+l), Vol = ⅓πr²h.</li>
            <li><strong>Sphere & Hemisphere:</strong> Sphere SA = 4πr², Vol = (4/3)πr³; Solid Hemisphere TSA = 3πr², Vol = (2/3)πr³.</li>
          </ul>
          """,
          SvgDiagrams.mathMensurationOgiveSvg(), "Combined Cone-on-Cylinder & Volume Conservation",
          List.of(ContentTemplateHelper.formula("Volume Conservation (Recasting)", "V_original = N × V_new", "Melting & recasting without wastage", "cm³ or m³", "Solid transformation", "Standard", "Conservation of volume", "Sphere R=6 cm melted into cones r=3, h=4: N = (4/3 π 216)/(1/3 π 9 × 4) = 24.")),
          List.of(ContentTemplateHelper.example("Basic", "A solid tent consists of a cylinder of radius 7 m, height 4 m surmounted by a cone of slant height 10 m. Find canvas area (π = 22/7).",
              "Canvas = CSA(cylinder) + CSA(cone) = 2πrh + πrl = πr(2h + l) = (22/7)×7×(8 + 10) = 22 × 18 = 396 m².")),
          List.of("Canvas/exposed surface area (omit hidden base between joined solids!)", "Hollow pipe/shell volume π(R²−r²)h"),
          List.of("Adding internal common circular bases when computing surface area of combined solids.")
      );
      case "math-trigonometry" -> spec(
          "Pythagorean identities (sin²θ + cos²θ = 1, 1 + tan²θ = sec²θ, 1 + cot²θ = cosec²θ), algebraic identity proofs, and Heights & Distances (elevation & depression).",
          "Core 9-mark Trigonometry unit.",
          "Right-triangle SOH-CAH-TOA, standard angles 0°, 30°, 45°, 60°, 90°.",
          """
          <h3>1. Identities & Heights-Distances</h3>
          <ul>
            <li><strong>Identities:</strong> sin²θ + cos²θ = 1; sec²θ − tan²θ = 1; cosec²θ − cot²θ = 1.</li>
            <li><strong>Heights & Distances:</strong> Angle of elevation (looking up) = Angle of depression (looking down) by alternate interior angles.</li>
          </ul>
          """,
          SvgDiagrams.mathCircleTheoremSvg(), "Trigonometric Triangle & Angle of Elevation/Depression",
          List.of(ContentTemplateHelper.formula("Fundamental Identities", "sin²θ + cos²θ = 1; 1 + tan²θ = sec²θ; 1 + cot²θ = cosec²θ", "θ acute", "Dimensionless", "0° < θ < 90°", "All positive in Q1", "Pythagoras theorem", "Convert LHS to sin θ and cos θ when stuck on proofs.")),
          List.of(ContentTemplateHelper.example("Intermediate", "From the top of a 60 m cliff, the angles of depression of two boats in line are 30° and 45°. Find distance between the boats (√3 = 1.732).",
              "Closer boat d₁ = 60 / tan 45° = 60 m. Farther boat d₂ = 60 / tan 30° = 60√3 = 103.92 m. Distance = 103.92 − 60 = 43.92 m.")),
          List.of("Proving identities LHS = RHS without cross-multiplying", "Two-triangle elevation/depression word problems"),
          List.of("Cross-multiplying LHS and RHS in 'Prove that' questions — always transform LHS independently to RHS!")
      );
      case "math-statistics" -> spec(
          "Mean of grouped data (Direct, Short-cut, Step-deviation methods), Mode by Histogram, and Median/Quartiles/IQR by Cumulative Frequency Curve (Ogive).",
          "High-weightage 9-mark Statistics & Graphing unit.",
          "Class marks, continuous class boundaries.",
          """
          <h3>1. Mean, Histogram & Ogive</h3>
          <ul>
            <li><strong>Step-Deviation Mean:</strong> x̄ = A + [Σf_i u_i / Σf_i] × h, where u_i = (x_i − A)/h.</li>
            <li><strong>Histogram (Mode):</strong> Make classes <em>continuous</em> first (subtract/add 0.5). Join top corners of tallest bar to adjacent bars; intersection drops to Mode.</li>
            <li><strong>Ogive (Median & Quartiles):</strong> Plot upper class limits vs cumulative frequency. Median at N/2; Q₁ at N/4; Q₃ at 3N/4; IQR = Q₃ − Q₁.</li>
          </ul>
          """,
          SvgDiagrams.mathMensurationOgiveSvg(), "Cumulative Frequency Curve (Ogive) for Median & Quartiles",
          List.of(ContentTemplateHelper.formula("Step-Deviation Mean", "x̄ = A + (Σf u / Σf) × h", "A = assumed mean, h = class width", "Same as data", "Equal class widths", "Standard", "Linear scaling", "Cuts arithmetic errors dramatically on large class marks.")),
          List.of(ContentTemplateHelper.example("Basic", "In an ogive for N = 80 students, read the positions on the CF axis for Lower Quartile (Q₁), Median (Q₂), and Upper Quartile (Q₃).",
              "Q₁ corresponds to N/4 = 20; Median corresponds to N/2 = 40; Q₃ corresponds to 3N/4 = 60 on the cumulative frequency axis.")),
          List.of("Finding missing frequency p given Mean", "Plotting Ogive with kink/scale and finding IQR = Q₃ − Q₁"),
          List.of("Plotting mid-values instead of upper class boundaries on an Ogive.")
      );
      default -> spec(
          "Random experiments, sample space, equally likely events, coins, dice, playing cards, balls, and complementary events P(E) + P(not E) = 1.",
          "Guaranteed 3–4 mark Section A scoring chapter.",
          "Fractions and counting outcomes.",
          """
          <h3>1. Classical Probability</h3>
          <ul>
            <li><strong>Formula:</strong> P(E) = n(E) / n(S), where <strong>0 ≤ P(E) ≤ 1</strong>.</li>
            <li><strong>Complementary Event:</strong> P(not E) = 1 − P(E).</li>
            <li><strong>Standard Deck (52 cards):</strong> 4 suits (13 each), 26 red, 26 black, 12 face cards (J, Q, K).</li>
          </ul>
          """,
          SvgDiagrams.mathCircleTheoremSvg(), "Sample Space & Complementary Event Space",
          List.of(ContentTemplateHelper.formula("Event Probability", "P(E) = Favourable outcomes / Total outcomes", "0 ≤ P(E) ≤ 1", "Fraction / decimal", "Equally likely outcomes", "Never > 1 or < 0", "Axiom", "Rolling a prime on a die {2,3,5}: 3/6 = 1/2.")),
          List.of(ContentTemplateHelper.example("Basic", "Two fair dice are thrown simultaneously. Find the probability of getting a sum of 9.",
              "Total outcomes n(S) = 36. Sum 9 pairs: (3,6), (4,5), (5,4), (6,3) ⇒ 4 outcomes. P = 4/36 = 1/9.")),
          List.of("Always reduce fractions to lowest terms", "Leap year / non-leap year 53 Sundays problems"),
          List.of("Writing probability as a percentage > 1 or forgetting to simplify fractions like 4/36.")
      );
    };

    ContentTemplateHelper.populateStructuredChapter(ch, note, topics, spec,
        "In ICSE Mathematics, show every substitution step, state theorem reasons in brackets, and round decimal answers to the requested significant figures or 2 decimal places.",
        "Sketch neat labelled geometric/coordinate figures before solving riders or heights-and-distances problems.");
  }

  private static ContentTemplateHelper.ChapterSpec spec(
      String intro, String imp, String prereq, String theory, String svg, String diagTitle,
      List<Map<String, Object>> formulae, List<Map<String, Object>> examples,
      List<String> examTopics, List<String> mistakes) {
    return new ContentTemplateHelper.ChapterSpec(intro, imp, prereq, theory, svg, diagTitle, formulae, examples, examTopics, mistakes);
  }
}
