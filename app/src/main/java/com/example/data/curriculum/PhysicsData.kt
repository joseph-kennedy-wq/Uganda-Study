package com.example.data.curriculum

object PhysicsData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "phy_s1_t1",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Measurements, Density & States of Matter",
            competency = "Measure length, mass, volume, and time accurately using SI instruments, determine densities of regular and irregular bodies, and apply floating/sinking principles.",
            textbookSource = "NCDC Physics Learner's Book S1 (Ch. 1–3) • Fountain Secondary Physics S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Base SI Units, Vernier Calipers & Micrometer Screw Gauge",
                    overview = "Physics quantifies nature using seven SI base units. Choosing the right instrument and eliminating parallax and zero errors ensures experimental accuracy.",
                    keyPoints = listOf(
                        "Base SI units: Length (m), Mass (kg), Time (s), Electric Current (A), Thermodynamic Temperature (K), Amount of substance (mol), Luminous intensity (cd).",
                        "Vernier Caliper (least count = 0.01 cm = 0.1 mm): Reading = Main Scale reading (cm) + (Coinciding Vernier division × 0.01 cm). Measures internal/external tube diameters and depths.",
                        "Micrometer Screw Gauge (least count = 0.01 mm): Reading = Sleeve/Main Scale (mm, 0.5 mm marks) + (Thimble division × 0.01 mm). Adjust for zero error before recording.",
                        "Mass (scalar, kg, measured by beam/top-pan balance, invariant everywhere) vs Weight (vector force W = mg, Newtons, measured by spring balance; g ≈ 10 N/kg or 9.81 m/s² on Earth)."
                    ),
                    workedExample = "Vernier Caliper reading: Main scale before zero of vernier reads 2.4 cm; 6th vernier mark aligns exactly -> Total = 2.4 + (6 × 0.01) = 2.46 cm.\nIf zero error is +0.02 cm -> True diameter = 2.46 - 0.02 = 2.44 cm.",
                    ugandaContext = "Quality inspectors at Uganda National Bureau of Standards (UNBS) verify electrical cable gauges with micrometers and fuel dispenser volumes in SI litres/m³."
                ),
                SummarySection(
                    heading = "Density, Relative Density & Particle Theory of Matter",
                    overview = "Density (ρ = m/V) identifies pure materials and explains why steel ships float while solid steel bolts sink.",
                    keyPoints = listOf(
                        "Density ρ = m / V. Conversion: 1 g/cm³ = 1,000 kg/m³. Pure water density = 1.0 g/cm³ = 1,000 kg/m³.",
                        "Mixture density: ρ_mix = Total Mass (m₁ + m₂) ÷ Total Volume (V₁ + V₂) — never average the two densities directly unless volumes are equal!",
                        "Irregular solid volume: Lower gently into a measuring cylinder or Eureka (displacement) can; read bottom of water meniscus at eye level to avoid parallax.",
                        "Kinetic Particle Theory: Solids (closely packed, vibrate about fixed positions); Liquids (close, slide past each other); Gases (far apart, rapid random motion—demonstrated by Brownian motion of smoke cells)."
                    ),
                    workedExample = "A goldsmith mixes 193 g of gold (ρ = 19.3 g/cm³) with 89 g of copper (ρ = 8.9 g/cm³):\nV_gold = 193/19.3 = 10 cm³; V_copper = 89/8.9 = 10 cm³.\nTotal m = 282 g; Total V = 20 cm³ -> ρ_alloy = 282 / 20 = 14.1 g/cm³.",
                    ugandaContext = "Dairy cooperatives in Mbarara use lactometers (hydrometers) based on relative density to detect illegal water dilution in fresh milk."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Least Count", "Smallest measurement readable on an instrument (0.01 cm on vernier caliper; 0.01 mm on micrometer)."),
                KeyTerm("Parallax Error", "Apparent shift in scale reading when the eye is not positioned perpendicular to the mark."),
                KeyTerm("Brownian Motion", "Zigzag random motion of smoke or pollen particles caused by collisions with invisible moving fluid molecules."),
                KeyTerm("Relative Density", "Ratio of a substance's density to water's density (dimensionless, numerically equal to density in g/cm³).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s1_t1_q1",
                    scenario = "A Senior 1 learner in Jinja tests whether a metal bangle given to her aunt is pure gold (density 19.3 g/cm³) or brass (8.5 g/cm³). On a beam balance it reads 136 g, and when immersed carefully into a measuring cylinder, water rises from 40 cm³ to 56 cm³.",
                    question = "What is the bangle's density, and what volume would a genuine 136 g pure gold bangle have displaced instead?",
                    options = listOf(
                        "Density = 8.5 g/cm³ (brass); pure gold would displace about 7.05 cm³",
                        "Density = 19.3 g/cm³ (pure gold); pure gold would displace 16.0 cm³",
                        "Density = 3.4 g/cm³ (plastic); pure gold would displace 40.0 cm³",
                        "Density = 8.5 g/cm³ (gold); pure gold would displace 13.6 cm³"
                    ),
                    correctIndex = 0,
                    explanation = "Displaced volume = 56 - 40 = 16 cm³, so ρ = 136 / 16 = 8.5 g/cm³ (brass). Pure gold of mass 136 g would have V = 136 / 19.3 ≈ 7.05 cm³."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q2",
                    scenario = "During a physics practical in Masaka, Kato measures the diameter of a copper wire using a micrometer screw gauge. Before inserting the wire, he closes the jaws and notes a zero error of +0.04 mm. With the wire inserted, the sleeve reads 2.5 mm and the 18th thimble division aligns with the datum line.",
                    question = "What is the TRUE corrected diameter of the copper wire?",
                    options = listOf("2.18 mm", "2.64 mm", "2.68 mm", "2.72 mm"),
                    correctIndex = 1,
                    explanation = "Observed reading = 2.5 + (18 × 0.01) = 2.68 mm. Since zero error is +0.04 mm (instrument reads too high), True diameter = 2.68 - 0.04 = 2.64 mm."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q3",
                    scenario = "A dairy inspector in Mbarara mixes 400 cm³ of pure milk (density 1.03 g/cm³) with 100 cm³ of pure water (density 1.00 g/cm³) to calibrate a lactometer demonstration for farmers.",
                    question = "Assuming no volume contraction on mixing, what is the density of the mixture in SI units (kg/m³)?",
                    options = listOf("1,015 kg/m³", "1,024 kg/m³", "1,030 kg/m³", "1,006 kg/m³"),
                    correctIndex = 1,
                    explanation = "Total mass = (400×1.03) + (100×1.00) = 412 + 100 = 512 g. Total volume = 500 cm³ -> ρ = 512/500 = 1.024 g/cm³ = 1,024 kg/m³."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q4",
                    scenario = "In a dark-room practical, an S1 group illuminates a smoke cell under a microscope and observes bright specks jittering continuously in irregular zigzag paths. When the room heater gently warms the cell, the jittering speeds up noticeably.",
                    question = "What does this observation prove about the invisible air molecules surrounding the smoke specks?",
                    options = listOf(
                        "Air molecules are stationary until light hits them",
                        "Invisible air molecules are in constant, rapid, random kinetic motion whose speed increases with temperature",
                        "Smoke particles are alive and swim toward light",
                        "Glass walls attract smoke particles magnetically"
                    ),
                    correctIndex = 1,
                    explanation = "Brownian motion arises from continuous uneven collisions by invisible air molecules; warming increases molecular kinetic energy and collision speed."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q5",
                    scenario = "A solar contractor weighs a 60 kg battery bank on a calibrated spring balance and a beam balance in Kampala (g = 10 N/kg), then imagines testing identical equipment at a lunar station where g = 1.6 N/kg.",
                    question = "How do the beam balance reading and spring balance reading compare on the Moon?",
                    options = listOf(
                        "Beam balance reads 9.6 kg; spring balance reads 600 N",
                        "Beam balance reads 60 kg; spring balance reads 96 N",
                        "Beam balance reads 60 kg; spring balance reads 600 N",
                        "Both instruments drop to zero because there is no air on the Moon"
                    ),
                    correctIndex = 1,
                    explanation = "A beam balance compares masses (invariant at 60 kg), whereas a spring balance measures gravitational weight W = mg = 60 × 1.6 = 96 N."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q6",
                    scenario = "A workshop apprentice measures the internal diameter of a water pipe using vernier calipers that have a negative zero error of -0.03 cm. With the inside jaws fitted firmly in the pipe, the main scale reads 3.2 cm just before the vernier zero and the 7th vernier division coincides.",
                    question = "What is the corrected internal diameter of the pipe?",
                    options = listOf("3.24 cm", "3.27 cm", "3.30 cm", "3.90 cm"),
                    correctIndex = 2,
                    explanation = "Observed reading = 3.2 + (7 × 0.01) = 3.27 cm. Subtracting the negative zero error: 3.27 - (-0.03) = 3.30 cm."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q7",
                    scenario = "An alloy jeweller melts 386 g of gold (density 19.3 g/cm³) together with 267 g of copper (density 8.9 g/cm³) to cast an ornamental medal with no trapped air bubbles.",
                    question = "What is the density of the resulting gold-copper alloy?",
                    options = listOf("14.10 g/cm³", "13.06 g/cm³", "28.20 g/cm³", "11.50 g/cm³"),
                    correctIndex = 1,
                    explanation = "V_gold = 386 / 19.3 = 20 cm³; V_copper = 267 / 8.9 = 30 cm³. Total mass = 653 g; Total volume = 50 cm³ -> ρ = 653 / 50 = 13.06 g/cm³."
                )
            )
        ),
        StudyTopic(
            id = "phy_s1_t2",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Forces, Friction & Pressure in Solids and Fluids",
            competency = "Analyze balanced/unbalanced forces, control friction, and compute solid pressure (P = F/A), liquid pressure (P = hρg), atmospheric pressure, and hydraulic lifts.",
            textbookSource = "NCDC Physics Learner's Book S1 (Ch. 4–6) • Baroque Secondary Physics S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Forces, Surface Tension, Capillarity & Friction",
                    overview = "Forces change velocity or shape. In liquids, cohesive and adhesive molecular forces produce surface tension and capillary rise.",
                    keyPoints = listOf(
                        "Resultant force: forces in same direction add; opposite forces subtract; perpendicular forces combine via Pythagoras √(F₁² + F₂²).",
                        "Cohesion (attraction between LIKE molecules, e.g., mercury-mercury) vs Adhesion (UNLIKE molecules, e.g., water-glass). Water wets glass (concave meniscus) because adhesion > cohesion; mercury forms convex meniscus because cohesion > adhesion.",
                        "Capillarity: narrower tubes lift water higher (soil capillaries bring groundwater up; blotting paper absorbs ink; breaking soil crust by hoeing stops excessive evaporation).",
                        "Friction opposes sliding: increase using rubber treads/sand on slippery paths; decrease using oil/grease, ball bearings, or air cushions."
                    ),
                    workedExample = "Two oxen pull a plough straight forward with 350 N and 420 N against soil friction of 180 N:\nNet forward force = (350 + 420) - 180 = 590 N forward.",
                    ugandaContext = "Pond skaters walk on quiet swamp water due to surface tension; farmers mulch and harrow top soil to break capillary tubes and conserve soil moisture."
                ),
                SummarySection(
                    heading = "Solid Pressure, Fluid Pressure (P = hρg) & Pascal's Principle",
                    overview = "Pressure equals perpendicular force per unit area (Pa = N/m²). Enclosed fluids transmit pressure uniformly, multiplying mechanical force in hydraulic jacks.",
                    keyPoints = listOf(
                        "Solid Pressure: P = F / A. Maximum pressure occurs on the SMALLEST face area; minimum pressure on the LARGEST face area.",
                        "Hydrostatic (liquid) pressure: P = hρg (depends ONLY on depth h, liquid density ρ, and g—NOT on tank width or total volume!).",
                        "Atmospheric Pressure (≈ 101,300 Pa ≈ 76 cmHg ≈ 10.3 m of water): measured by a mercury barometer or Bourdon/aneroid gauge; drives drinking straws, syringes, and siphon pipes.",
                        "Hydraulic Press / Brake (Pascal's Principle): P₁ = P₂ => F₁ / A₁ = F₂ / A₂. A small force F₁ on small piston area A₁ lifts a heavy load F₂ on large area A₂."
                    ),
                    workedExample = "Hydraulic car lift: Small piston area A₁ = 0.005 m², large piston area A₂ = 0.25 m². What force F₁ lifts a 12,000 N car?\nF₁ / 0.005 = 12,000 / 0.25 -> F₁ = 48,000 × 0.005 = 240 N.",
                    ugandaContext = "Karuma and Owen Falls dam walls are engineered widest at the river bed because P = hρg reaches maximum hydrostatic thrust at the deepest point."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Adhesion vs Cohesion", "Attraction between different substances vs attraction between identical molecules."),
                KeyTerm("Capillarity", "Rise or fall of a liquid inside narrow bore tubes driven by surface tension and adhesion."),
                KeyTerm("Hydrostatic Pressure", "Fluid pressure at depth h given by P = hρg."),
                KeyTerm("Hydraulic Multiplication", "Force amplification F₂ = F₁(A₂/A₁) via equal pressure transmission in an incompressible fluid.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s1_t2_q1",
                    scenario = "A rectangular building brick used at a Wakiso site has dimensions 0.20 m × 0.10 m × 0.05 m and mass 3.0 kg (g = 10 N/kg). A mason checks how much pressure it exerts on freshly laid wet mortar when resting flat on its widest face versus standing upright on its smallest end.",
                    question = "What are the minimum and maximum pressures, and how many times larger is the maximum pressure than the minimum?",
                    options = listOf(
                        "Min 1,500 Pa; Max 6,000 Pa (4 times larger)",
                        "Min 600 Pa; Max 3,000 Pa (5 times larger)",
                        "Min 1,500 Pa; Max 3,000 Pa (2 times larger)",
                        "Min 3,000 Pa; Max 6,000 Pa (2 times larger)"
                    ),
                    correctIndex = 0,
                    explanation = "Weight = 3.0 × 10 = 30 N. Largest face = 0.02 m² -> Min P = 1,500 Pa. Smallest face = 0.005 m² -> Max P = 6,000 Pa. Ratio = 6,000 / 1,500 = 4."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q2",
                    scenario = "At a garage in Kampala, a mechanic uses a frictionless hydraulic jack whose pump piston has area 4 cm² and lift piston has area 200 cm² to lift a 15,000 N taxi rear axle. The mechanic pushes the pump piston down by 50 cm in one stroke.",
                    question = "What force must the mechanic apply, and how high does the taxi rise during that single stroke?",
                    options = listOf(
                        "75 N; rises 2.5 cm",
                        "300 N; rises 1.0 cm",
                        "600 N; rises 0.5 cm",
                        "300 N; rises 50.0 cm"
                    ),
                    correctIndex = 1,
                    explanation = "F₁ = 15,000 × (4/200) = 300 N. Volume displaced is equal: A₁d₁ = A₂d₂ -> 4 × 50 = 200 × d₂ -> d₂ = 1.0 cm."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q3",
                    scenario = "An elevated community water tank in Soroti has its free water surface 12 m vertically above a ground-floor tap. Atmospheric pressure outside is 100,000 Pa, water density ρ = 1,000 kg/m³, and g = 10 N/kg.",
                    question = "What are the GAUGE water pressure and the TOTAL ABSOLUTE pressure just behind the closed tap?",
                    options = listOf(
                        "Gauge = 12,000 Pa; Absolute = 112,000 Pa",
                        "Gauge = 120,000 Pa; Absolute = 220,000 Pa",
                        "Gauge = 100,000 Pa; Absolute = 120,000 Pa",
                        "Gauge = 1,200 Pa; Absolute = 101,200 Pa"
                    ),
                    correctIndex = 1,
                    explanation = "Gauge P = hρg = 12 × 1,000 × 10 = 120,000 Pa. Total absolute pressure = P_atm + hρg = 100,000 + 120,000 = 220,000 Pa."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q4",
                    scenario = "During dry-season farming in Nakasongola, an agricultural officer compares two plots: Plot A has compacted, cracked bare soil; Plot B has its top 3 cm crust lightly broken by shallow hoeing and covered with dry grass mulch.",
                    question = "Which molecular and capillary explanation accounts for why Plot B retains far more subsurface moisture?",
                    options = listOf(
                        "Breaking the crust destroys narrow soil capillary tubes, halting upward capillary rise while mulch cools the surface",
                        "Hoeing increases atmospheric pressure above Plot B",
                        "Mulch converts adhesive water-soil forces into magnetic repulsion",
                        "Cracked soil freezes water underground"
                    ),
                    correctIndex = 0,
                    explanation = "Intact narrow soil pores act as capillary tubes drawing groundwater up to evaporate; shallow cultivation breaks those capillaries."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q5",
                    scenario = "A learner tries to drink passion-fruit juice using a plastic straw that has a tiny pinhole halfway up above the liquid surface. When she sucks, only bubbles of air enter her mouth while the juice stays down in the glass.",
                    question = "Using pressure principles, why does atmospheric pressure fail to push the juice up?",
                    options = listOf(
                        "Surface tension seals the bottom end of the straw",
                        "Air enters through the pinhole and keeps pressure inside the straw equal to outside atmospheric pressure",
                        "Passion-fruit juice has higher density than mercury",
                        "Cohesion between juice and air pushes the liquid downward"
                    ),
                    correctIndex = 1,
                    explanation = "A straw relies on creating a partial vacuum inside so higher external atmospheric pressure pushes liquid up; the pinhole equalizes inside and outside pressures."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q6",
                    scenario = "Two ropes pull a 2.0 kg wooden crate across a smooth frictionless laboratory floor: Rope 1 pulls North with 6.0 N while Rope 2 simultaneously pulls East with 8.0 N.",
                    question = "What is the magnitude of the resultant horizontal force and the resulting acceleration of the crate?",
                    options = listOf(
                        "Resultant = 14.0 N; a = 7.0 m/s²",
                        "Resultant = 10.0 N; a = 5.0 m/s²",
                        "Resultant = 2.0 N; a = 1.0 m/s²",
                        "Resultant = 48.0 N; a = 24.0 m/s²"
                    ),
                    correctIndex = 1,
                    explanation = "Perpendicular forces combine via Pythagoras: F = √(6² + 8²) = √100 = 10.0 N. Acceleration a = F/m = 10.0 / 2.0 = 5.0 m/s²."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q7",
                    scenario = "At a weather station in Entebbe, a mercury barometer supports a vertical column of 76 cmHg (ρ_mercury = 13,600 kg/m³, g = 10 N/kg). A learner wonders how tall a barometer tube would need to be if filled with pure water (ρ_water = 1,000 kg/m³) instead.",
                    question = "What atmospheric pressure does 76 cmHg represent, and how tall would the equivalent water column be?",
                    options = listOf(
                        "10,336 Pa; 1.03 m of water",
                        "103,360 Pa; 10.34 m of water",
                        "76,000 Pa; 7.60 m of water",
                        "1,033,600 Pa; 103.4 m of water"
                    ),
                    correctIndex = 1,
                    explanation = "P = 0.76 × 13,600 × 10 = 103,360 Pa. For water: h = P / (ρg) = 103,360 / (1,000 × 10) = 10.336 m ≈ 10.34 m."
                )
            )
        ),
        StudyTopic(
            id = "phy_s1_t3",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Thermometry, Heat Transfer & Rectilinear Light",
            competency = "Calibrate liquid-in-glass thermometers, evaluate conduction/convection/radiation in thermal devices, and construct ray diagrams for pinhole cameras and plane mirrors.",
            textbookSource = "NCDC Physics Learner's Book S1 (Ch. 7–9) • MK Secondary Physics S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Thermometers, Anomalous Expansion & Heat Transfer",
                    overview = "Temperature measures average molecular kinetic energy (K = °C + 273), while heat flows via conduction, convection, and radiation.",
                    keyPoints = listOf(
                        "Calibration of ungraduated thermometer: θ = [(L_θ - L₀) / (L₁₀₀ - L₀)] × 100 °C, where L₀ is ice-point length (0 °C) and L₁₀₀ is steam-point length (100 °C).",
                        "Clinical thermometer: narrow range 35 °C–42 °C with a constriction bend above the bulb so mercury stays put when removed from the patient.",
                        "Mercury vs Alcohol: Mercury (freezes -39 °C, boils 357 °C, conducts fast, opaque, doesn't wet glass); Alcohol (freezes -115 °C — great for very cold places, boils 78 °C).",
                        "Anomalous expansion of water (0 °C to 4 °C): Water contracts on heating from 0 °C to 4 °C (MAX density at 4 °C!), so ice floats at 0 °C while 4 °C water sinks, protecting aquatic life.",
                        "Vacuum flask: double glass wall + vacuum (stops conduction & convection), silvered surfaces (reflect radiation), plastic stopper (blocks evaporation & convection)."
                    ),
                    workedExample = "An unmarked mercury column measures 4.0 cm at 0 °C and 24.0 cm at 100 °C. What temperature gives length 15.0 cm?\nθ = [(15.0 - 4.0) / (24.0 - 4.0)] × 100 = (11.0 / 20.0) × 100 = 55 °C.",
                    ugandaContext = "Improved clay-lined cookstoves reduce conduction/radiation losses, cutting charcoal use by half across Ugandan households."
                ),
                SummarySection(
                    heading = "Rectilinear Light: Shadows, Pinhole Cameras & Plane Mirrors",
                    overview = "Light travels in straight lines at 3.0 × 10⁸ m/s in vacuum, forming crisp geometric relationships in pinhole cameras and mirrors.",
                    keyPoints = listOf(
                        "Pinhole Camera Magnification: m = Image height (h_i) / Object height (h_o) = Image distance (v) / Object distance (u). Enlarging the pinhole makes the image brighter but BLURRED.",
                        "Laws of Reflection: (1) Incident ray, reflected ray, and normal lie in the same plane; (2) Angle of incidence i = Angle of reflection r (measured from the NORMAL, not the mirror surface!).",
                        "Plane mirror image: virtual, upright, same size, same distance behind mirror as object is in front, and laterally inverted.",
                        "Number of images between two plane mirrors inclined at angle θ: n = (360° / θ) - 1 (e.g., at 90° -> 3 images; parallel 0° -> infinite images)."
                    ),
                    workedExample = "A 1.6 m tall student stands 4.0 m in front of a pinhole camera of length 0.25 m. Image height h_i:\nh_i / 1.6 = 0.25 / 4.0 -> h_i = 1.6 × 0.0625 = 0.10 m (10 cm, inverted).",
                    ugandaContext = "Periscopes using 45° plane mirrors let observers see over crowds, and solar cookers focus radiant rays using shiny reflective surfaces."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Thermometric Calibration", "Finding unknown temperature θ from linear length change: [(L_θ - L₀)/(L₁₀₀ - L₀)] × 100 °C."),
                KeyTerm("Anomalous Expansion", "Water's unusual contraction between 0 °C and 4 °C, giving maximum density at 4 °C."),
                KeyTerm("Angle of Incidence (i)", "Angle between the incoming light ray and the normal perpendicular to the mirror."),
                KeyTerm("Pinhole Magnification", "Ratio h_i / h_o = v / u giving inverted real image size on a screen.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s1_t3_q1",
                    scenario = "In a school laboratory in Gulu, an ungraduated mercury thermometer records a thread length of 5.0 cm in pure melting ice (0 °C) and 25.0 cm in steam above boiling water (100 °C). When immersed in warm tea, the mercury thread stops at 19.0 cm.",
                    question = "What is the temperature of the tea in both Celsius (°C) and Kelvin (K)?",
                    options = listOf("65 °C; 338 K", "70 °C; 343 K", "76 °C; 349 K", "80 °C; 353 K"),
                    correctIndex = 1,
                    explanation = "θ = [(19 - 5) / (25 - 5)] × 100 = (14 / 20) × 100 = 70 °C. In Kelvin: T = 70 + 273 = 343 K."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q2",
                    scenario = "A Senior 1 learner builds a pinhole camera 20 cm long and points it at a 1.8 m tall pawpaw tree standing 6.0 m away. Later, she walks closer until the camera is 3.0 m from the tree.",
                    question = "What is the image height at 6.0 m, and how does the image change at 3.0 m?",
                    options = listOf(
                        "6.0 cm inverted at 6.0 m; doubles to 12.0 cm inverted at 3.0 m",
                        "6.0 cm upright at 6.0 m; halves to 3.0 cm upright at 3.0 m",
                        "54.0 cm inverted at 6.0 m; stays 54.0 cm at 3.0 m",
                        "12.0 cm inverted at 6.0 m; becomes 6.0 cm at 3.0 m"
                    ),
                    correctIndex = 0,
                    explanation = "At 6.0 m: h_i = 180 × (20/600) = 6.0 cm (real, inverted). Halving object distance to 300 cm doubles magnification, giving 12.0 cm."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q3",
                    scenario = "A barber shop in Jinja mounts two vertical plane mirrors on a hinged wall corner. Initially the mirrors are inclined at 60° to each other; later the barber folds them closer to 45°.",
                    question = "How many complete images are formed at 60°, and how many extra images appear when changed to 45°?",
                    options = listOf(
                        "5 images at 60°; 2 extra images (total 7 at 45°)",
                        "6 images at 60°; 2 extra images (total 8 at 45°)",
                        "4 images at 60°; 3 extra images (total 7 at 45°)",
                        "5 images at 60°; 4 extra images (total 9 at 45°)"
                    ),
                    correctIndex = 0,
                    explanation = "n = (360/θ) - 1. At 60°: 360/60 - 1 = 5 images. At 45°: 360/45 - 1 = 7 images, which is 2 extra images."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q4",
                    scenario = "An engineer compares two insulated storage flasks filled with identical boiling water at 98 °C: Flask X has a double-walled glass vessel with an evacuated vacuum and silvered surfaces; Flask Y has a single matte-black painted aluminium wall wrapped in thin cloth.",
                    question = "Why does Flask X retain heat drastically longer than Flask Y across all three heat-transfer modes?",
                    options = listOf(
                        "Flask X's vacuum blocks conduction and convection (no fluid particles), while silvered surfaces reflect infrared radiation back inside",
                        "Flask X's glass conducts heat faster back into the water",
                        "Flask Y's black wall absorbs extra thermal energy from cool room air",
                        "Silver emits infrared radiation faster than matte black"
                    ),
                    correctIndex = 0,
                    explanation = "A vacuum stops particle-dependent conduction and convection, while bright silver surfaces are poor emitters and strong reflectors of radiant heat."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q5",
                    scenario = "A narrow laser ray strikes a flat plane mirror at an angle of 32° measured from the MIRROR SURFACE itself.",
                    question = "What is the angle of reflection measured from the normal, and what is the total angle between the incident and reflected rays?",
                    options = listOf(
                        "r = 32°; total angle = 64°",
                        "r = 58°; total angle = 116°",
                        "r = 58°; total angle = 90°",
                        "r = 32°; total angle = 116°"
                    ),
                    correctIndex = 1,
                    explanation = "Angle of incidence i from normal = 90° - 32° = 58°. Since i = r, r = 58°, and the angle between incident and reflected rays is 58° + 58° = 116°."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q6",
                    scenario = "A student stands 2.5 m directly in front of a large vertical plane mirror in a tailoring shop in Kampala, then steps 1.0 m straight forward toward the mirror.",
                    question = "How far is the student from her own image BEFORE and AFTER stepping forward?",
                    options = listOf(
                        "2.5 m before; 1.5 m after",
                        "5.0 m before; 3.0 m after",
                        "5.0 m before; 4.0 m after",
                        "2.5 m before; 3.5 m after"
                    ),
                    correctIndex = 1,
                    explanation = "Image distance behind mirror equals object distance in front. Before: 2.5 + 2.5 = 5.0 m. After stepping 1.0 m closer (to 1.5 m): 1.5 + 1.5 = 3.0 m."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q7",
                    scenario = "During a severe cold snap on high-altitude lakes, surface water cools to 0 °C and freezes into a top ice sheet, yet fish survive comfortably in liquid water near the lake bed.",
                    question = "Which property of water between 0 °C and 4 °C makes this survival possible?",
                    options = listOf(
                        "Water reaches minimum density at 4 °C and rises to freeze at the bottom",
                        "Water expands when cooled from 4 °C to 0 °C (anomalous expansion), so dense 4 °C water sinks while less-dense 0 °C ice floats on top and insulates below",
                        "Ice conducts heat faster than copper",
                        "Water boils at 4 °C at high altitude"
                    ),
                    correctIndex = 1,
                    explanation = "Water has maximum density at 4 °C; cooling below 4 °C expands it, keeping 0 °C ice floating at the top as an insulating layer above 4 °C bottom water."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "phy_s2_t1",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Motion, Newton's Laws, Momentum & Turning Forces",
            competency = "Solve kinematics and momentum problems using Newton's three laws of motion and apply the Principle of Moments to levers and stability.",
            textbookSource = "NCDC Physics Learner's Book S2 (Ch. 1–3) • Fountain Secondary Physics S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Equations of Motion, Newton's Laws & Linear Momentum",
                    overview = "Linear mechanics quantifies acceleration, braking distance, and collisions via Newton's laws and conservation of momentum.",
                    keyPoints = listOf(
                        "Equations of uniformly accelerated motion: v = u + at; s = ut + ½at²; v² = u² + 2as; s = ½(u + v)t.",
                        "Newton's 1st Law (Inertia): body stays at rest or constant velocity unless a net external force acts (seatbelts prevent passengers flying forward during sudden braking).",
                        "Newton's 2nd Law: F_net = ma = (mv - mu) / t (impulse Ft = change in momentum Δp).",
                        "Newton's 3rd Law & Conservation of Momentum: In any collision with zero external net force, Total momentum before = Total momentum after: m₁u₁ + m₂u₂ = m₁v₁ + m₂v₂ (or (m₁ + m₂)v if they stick together)."
                    ),
                    workedExample = "A 1,200 kg car moving at 20 m/s collides and locks onto a stationary 800 kg trailer:\n1,200(20) + 800(0) = (1,200 + 800)v -> 24,000 = 2,000v -> v = 12 m/s.",
                    ugandaContext = "Crumple zones, airbags, and speed governors on Ugandan highway buses extend collision time t so impulsive force F = Δp/t drops sharply, saving lives."
                ),
                SummarySection(
                    heading = "Principle of Moments, Centre of Gravity & Stability",
                    overview = "Turning effect (Torque/Moment = Force × perpendicular distance from pivot, N m) governs seesaws, wheelbarrows, cranes, and bus stability.",
                    keyPoints = listOf(
                        "Principle of Moments: For a body in equilibrium: (1) Sum of upward forces = Sum of downward forces; (2) Sum of clockwise moments = Sum of anticlockwise moments about any pivot.",
                        "Centre of Gravity (CoG): Point where entire weight appears to act. Stability increases by LOWERING the CoG and WIDENING the base area.",
                        "Equilibrium types: Stable (CoG rises when tilted, returns), Unstable (CoG falls when tilted, topples), Neutral (CoG height stays constant, e.g., rolling ball)."
                    ),
                    workedExample = "Uniform 100 cm metre rule pivoted at 50 cm mark balances a 4 N weight at 20 cm mark with force F at 80 cm mark:\nAnticlockwise = 4 × (50 - 20) = 120 N cm. Clockwise = F × (80 - 50) = 30F -> F = 4 N.",
                    ugandaContext = "Overloading luggage high on top of rural commuter taxis raises the Centre of Gravity, making vehicles unstable and prone to overturning on sharp corners."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Linear Momentum", "Product of mass and velocity (p = mv, kg m/s); conserved in isolated collisions."),
                KeyTerm("Impulse", "Product F·t equal to change in momentum; extending impact time reduces peak force."),
                KeyTerm("Moment of a Force", "Turning effect τ = F × d_perp measured in Newton-metres (N m)."),
                KeyTerm("Centre of Gravity", "Point through which a body's entire resultant weight acts.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s2_t1_q1",
                    scenario = "On the Kampala–Masaka highway, a 1,500 kg van travelling at 20 m/s rear-ends a stationary 1,000 kg car, and their bumpers lock together on impact before skidding.",
                    question = "Ignoring friction during the brief impact, what is their common velocity immediately after colliding, and how much kinetic energy is lost as heat and deformation?",
                    options = listOf(
                        "v = 12 m/s; KE lost = 120,000 J",
                        "v = 12 m/s; KE lost = 0 J (perfectly elastic)",
                        "v = 10 m/s; KE lost = 180,000 J",
                        "v = 15 m/s; KE lost = 75,000 J"
                    ),
                    correctIndex = 0,
                    explanation = "v = (1,500×20) / 2,500 = 12 m/s. Initial KE = ½(1,500)(20²) = 300,000 J; Final KE = ½(2,500)(12²) = 180,000 J -> Lost = 120,000 J."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q2",
                    scenario = "A uniform 2.0 m wooden plank weighing 60 N (acting at its midpoint 1.0 m) rests on a sharp knife-edge pivot at the 0.8 m mark. A boy hangs a bag at the 0.2 m mark to balance it horizontally.",
                    question = "What weight must the bag have for horizontal equilibrium, and what upward reaction force does the knife-edge exert on the plank?",
                    options = listOf(
                        "Bag = 15 N; Reaction = 75 N",
                        "Bag = 20 N; Reaction = 80 N",
                        "Bag = 30 N; Reaction = 90 N",
                        "Bag = 20 N; Reaction = 40 N"
                    ),
                    correctIndex = 1,
                    explanation = "Moments: 60×(1.0 - 0.8) = W×(0.8 - 0.2) -> 12 = 0.6W -> W = 20 N. Total upward reaction = total downward force = 60 + 20 = 80 N."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q3",
                    scenario = "A traffic police reconstruction notes that a belted driver survived a sudden stop, while an unbelted passenger struck the dashboard. The 1,200 kg car decelerated uniformly from 25 m/s to rest over a braking distance of 50 m.",
                    question = "What was the car's braking deceleration, how long did it take to stop, and which law explains the unbelted passenger's forward motion?",
                    options = listOf(
                        "a = -6.25 m/s²; time = 4.0 s; Newton's First Law (inertia)",
                        "a = -0.50 m/s²; time = 50.0 s; Newton's Third Law",
                        "a = -12.5 m/s²; time = 2.0 s; Principle of Moments",
                        "a = -5.0 m/s²; time = 5.0 s; Archimedes' Principle"
                    ),
                    correctIndex = 0,
                    explanation = "v² = u² + 2as -> 0 = 625 + 100a -> a = -6.25 m/s². From v = u + at: t = 25 / 6.25 = 4.0 s. Unbelted inertia follows Newton's 1st Law."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q4",
                    scenario = "Traffic safety inspectors stop a commuter minibus in Mbale piled 1.5 m high with heavy maize sacks on its roof rack, while its under-floor luggage bay is completely empty.",
                    question = "Physically, why does loading heavy cargo high on the roof make the minibus prone to overturning on bends?",
                    options = listOf(
                        "It lowers the Centre of Gravity below the axles",
                        "It raises the Centre of Gravity so its vertical line of action easily falls outside the wheelbase base when tilted, creating a toppling moment",
                        "It reduces tire-road friction to zero on dry tarmac",
                        "It reverses the action-reaction pair on the engine"
                    ),
                    correctIndex = 1,
                    explanation = "High cargo raises the CoG and reduces the critical tilt angle before the weight vector crosses outside the wheel base."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q5",
                    scenario = "During a school football kick, a player's boot exerts an average force of 200 N on a stationary 0.45 kg ball during a contact time of 0.045 s.",
                    question = "What impulse is delivered to the ball, and what speed does it acquire as it leaves the boot?",
                    options = listOf(
                        "Impulse = 4.5 N s; speed = 10 m/s",
                        "Impulse = 9.0 N s; speed = 20 m/s",
                        "Impulse = 9.0 N s; speed = 40 m/s",
                        "Impulse = 20.0 N s; speed = 45 m/s"
                    ),
                    correctIndex = 1,
                    explanation = "Impulse = F·t = 200 × 0.045 = 9.0 N s. Since Ft = mv - 0, v = 9.0 / 0.45 = 20 m/s."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q6",
                    scenario = "A 1,000 kg delivery truck accelerates uniformly along a straight flat road from 5 m/s to 25 m/s in 4.0 s while overcoming a constant frictional drag of 1,000 N.",
                    question = "What forward driving force must the engine transmit through the tyres during those 4.0 s?",
                    options = listOf("4,000 N", "5,000 N", "6,000 N", "7,250 N"),
                    correctIndex = 2,
                    explanation = "a = (25 - 5)/4 = 5 m/s². Net force F_net = ma = 1,000 × 5 = 5,000 N. Engine force = F_net + friction = 5,000 + 1,000 = 6,000 N."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q7",
                    scenario = "In a safety-engineering experiment, two identical raw eggs are dropped from 2.0 m: Egg A lands on hard concrete (stopping in 0.005 s) and shatters; Egg B lands on a thick foam cushion (stopping in 0.20 s) and survives unbroken.",
                    question = "Using Newton's Second Law (F = Δp / t), why did the foam cushion save Egg B?",
                    options = listOf(
                        "It reduced Egg B's mass to zero before impact",
                        "Both eggs experienced the same momentum change Δp, but extending stopping time t by 40× reduced the peak impact force by 40×",
                        "Foam eliminated gravity during the fall",
                        "Concrete increased Egg A's speed above terminal velocity"
                    ),
                    correctIndex = 1,
                    explanation = "F = Δp / Δt. Because both eggs hit with the same momentum change, multiplying impact duration by 40 cuts impulsive force to 1/40th."
                )
            )
        ),
        StudyTopic(
            id = "phy_s2_t2",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Work, Energy, Power & Simple Machines",
            competency = "Apply conservation of mechanical energy, compute power and machine efficiency (MA, VR), and analyze pulleys, inclined planes, and gears.",
            textbookSource = "NCDC Physics Learner's Book S2 (Ch. 4–5) • Baroque Secondary Physics S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Work, Mechanical Energy & Power",
                    overview = "Energy transforms across forms without ever being created or destroyed. Calculating energy conversion rates determines motor and turbine ratings.",
                    keyPoints = listOf(
                        "Work done W = Force × distance moved in force direction (Joules, J). Carrying a bucket horizontally does ZERO gravitational work!",
                        "Gravitational Potential Energy PE = mgh; Kinetic Energy KE = ½mv². Falling from height h in vacuum: mgh = ½mv² -> v = √(2gh).",
                        "Power P = Work / Time = Force × velocity (Watts, W; 1 kW = 1,000 W).",
                        "Energy sources: Hydroelectric (Isimba/Karuma/Nalubaale), Solar PV, Biomass/Biogas, Geothermal (Katwe/Kibiro)."
                    ),
                    workedExample = "A 50 kg bag of coffee is lifted 4 m onto a lorry in 8 s (g = 10 N/kg):\nWork = mgh = 50 × 10 × 4 = 2,000 J. Power = 2,000 / 8 = 250 W.",
                    ugandaContext = "At Karuma Hydroelectric Power Station, falling Nile water converts gravitational PE -> rotational KE -> electrical energy."
                ),
                SummarySection(
                    heading = "Simple Machines: MA, VR & Efficiency",
                    overview = "Real machines always have efficiency below 100% because extra effort is lost overcoming friction and lifting moving machine parts.",
                    keyPoints = listOf(
                        "Mechanical Advantage (MA) = Load / Effort (no unit). Velocity Ratio (VR) = Distance moved by Effort / Distance moved by Load (depends strictly on machine geometry!).",
                        "Efficiency η = (Work Output / Work Input) × 100% = (MA / VR) × 100%.",
                        "VR of specific machines: Block-and-tackle pulley = number of supporting ropes (number of pulleys); Inclined plane = Length / Vertical height (1/sin θ); Wheel & Axle = R / r; Screw = 2πR / pitch; Gears = Teeth on Driven / Teeth on Driver.",
                        "Improve efficiency by oiling bearings/axles and using lighter pulley blocks."
                    ),
                    workedExample = "A 4-pulley block-and-tackle lifts a 600 N crate using an effort of 200 N:\nVR = 4; MA = 600 / 200 = 3; Efficiency = (3 / 4) × 100% = 75%.",
                    ugandaContext = "Construction workers hoisting concrete buckets on Kampala sites and water-well windlasses in rural villages rely on pulleys and wheel-and-axle machines."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Mechanical Advantage", "Force multiplication ratio Load ÷ Effort; drops when friction increases."),
                KeyTerm("Velocity Ratio (VR)", "Ratio of effort distance to load distance; fixed by geometry (e.g., pulley count)."),
                KeyTerm("Efficiency (η)", "Percentage ratio (MA / VR) × 100%, always under 100% in real machines due to friction."),
                KeyTerm("Watt", "SI unit of power equal to 1 Joule of work done per second.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s2_t2_q1",
                    scenario = "On a construction site in Entebbe, workers use a 5-pulley block-and-tackle system to hoist an 800 N bag of cement tiles vertically through 3.0 m. The operator pulls steadily with an effort of 200 N.",
                    question = "What are the Efficiency and the total Work Input supplied by the operator?",
                    options = listOf(
                        "Efficiency = 80%; Work Input = 3,000 J",
                        "Efficiency = 75%; Work Input = 2,400 J",
                        "Efficiency = 80%; Work Input = 2,400 J",
                        "Efficiency = 100%; Work Input = 3,000 J"
                    ),
                    correctIndex = 0,
                    explanation = "VR = 5, MA = 800/200 = 4 -> η = (4/5)×100% = 80%. Effort moves 5 × 3.0 = 15 m -> Work Input = 200 × 15 = 3,000 J (while output = 800×3 = 2,400 J)."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q2",
                    scenario = "A worker pushes a 300 N drum of cooking oil up a 5.0 m wooden ramp onto a lorry platform 1.5 m high, applying an effort of 120 N parallel to the ramp.",
                    question = "What is the efficiency of this inclined plane, and what average friction force opposed the drum along the ramp?",
                    options = listOf(
                        "Efficiency = 75%; Friction = 30 N",
                        "Efficiency = 60%; Friction = 150 N",
                        "Efficiency = 75%; Friction = 90 N",
                        "Efficiency = 80%; Friction = 30 N"
                    ),
                    correctIndex = 0,
                    explanation = "Output = 300×1.5 = 450 J; Input = 120×5 = 600 J -> η = 450/600 = 75%. Energy lost to friction = 150 J over 5 m -> Friction force = 150/5 = 30 N."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q3",
                    scenario = "An electric borehole pump at a school in Lira lifts 600 kg of water up a vertical shaft of 25 m in 50 s (g = 10 N/kg). Due to motor and pipe friction, the pump operates at 75% efficiency.",
                    question = "What are the useful power output AND the total electrical power input required by the pump?",
                    options = listOf(
                        "Useful = 1,500 W; Input = 2,000 W",
                        "Useful = 3,000 W; Input = 4,000 W",
                        "Useful = 3,000 W; Input = 2,250 W",
                        "Useful = 15,000 W; Input = 20,000 W"
                    ),
                    correctIndex = 1,
                    explanation = "Useful work = 600×10×25 = 150,000 J -> Useful Power = 150,000/50 = 3,000 W. Input Power = 3,000 / 0.75 = 4,000 W."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q4",
                    scenario = "A ripe mango of mass 0.4 kg detaches from a branch 5.0 m above the ground (g = 10 N/kg, ignore air drag). After bouncing slightly, it leaves a shallow dent in soft soil.",
                    question = "What kinetic energy and speed does the mango reach just as it touches the grass?",
                    options = listOf(
                        "KE = 20 J; speed = 10 m/s",
                        "KE = 20 J; speed = 5 m/s",
                        "KE = 2 J; speed = 10 m/s",
                        "KE = 40 J; speed = 14.1 m/s"
                    ),
                    correctIndex = 0,
                    explanation = "PE lost = mgh = 0.4 × 10 × 5.0 = 20 J = KE gained. ½(0.4)v² = 20 -> v² = 100 -> v = 10 m/s."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q5",
                    scenario = "A student walks 100 m at steady speed along a flat level corridor in Gulu carrying a 150 N stack of textbooks horizontally, then climbs a 4.0 m staircase to the library.",
                    question = "How much gravitational work is done on the books along the flat corridor vs up the staircase?",
                    options = listOf(
                        "15,000 J on corridor; 600 J on stairs",
                        "0 J on corridor; 600 J on stairs",
                        "150 J on corridor; 600 J on stairs",
                        "0 J on both corridor and stairs"
                    ),
                    correctIndex = 1,
                    explanation = "Gravity acts vertically; horizontal motion is perpendicular (0 J work). Climbing 4.0 m vertically does W = F·h = 150 × 4.0 = 600 J."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q6",
                    scenario = "In a village deep-well windlass (wheel-and-axle), the crank handle wheel has radius R = 40 cm while the rope drum axle has radius r = 8 cm. The machine operates at 80% efficiency when hoisting a 1,000 N water bucket.",
                    question = "What is the Velocity Ratio (VR) and the effort force needed on the crank handle?",
                    options = listOf(
                        "VR = 5; Effort = 200 N",
                        "VR = 5; Effort = 250 N",
                        "VR = 4; Effort = 250 N",
                        "VR = 32; Effort = 125 N"
                    ),
                    correctIndex = 1,
                    explanation = "VR = R/r = 40/8 = 5. With η = 80%, MA = 0.80 × 5 = 4. Effort = Load / MA = 1,000 / 4 = 250 N."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q7",
                    scenario = "At Karuma Hydroelectric Power Station, 500 kg of Nile water falls every second through a vertical turbine head of 40 m (g = 10 N/kg), and the generators convert 90% of that mechanical power into electricity.",
                    question = "What electrical power output does that water flow generate?",
                    options = listOf("180 kW", "200 kW", "222 kW", "18 kW"),
                    correctIndex = 0,
                    explanation = "Input power = (m/t)gh = 500 × 10 × 40 = 200,000 W = 200 kW. At 90% efficiency: Output = 0.90 × 200 = 180 kW."
                )
            )
        ),
        StudyTopic(
            id = "phy_s2_t3",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Specific Heat Capacity, Latent Heat & Archimedes' Principle",
            competency = "Solve calorimetry problems involving specific heat capacity and latent heat, and apply Archimedes' Principle and Law of Flotation to hydrometers and vessels.",
            textbookSource = "NCDC Physics Learner's Book S2 (Ch. 6–7) • MK Secondary Physics S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Heat Capacity, Specific Heat (c) & Latent Heat (l)",
                    overview = "Heating a substance either raises its temperature (Q = mcΔθ) OR changes its state at constant temperature (Q = ml).",
                    keyPoints = listOf(
                        "Specific Heat Capacity (c): Heat needed to raise 1 kg by 1 K (J/kg K). Water has very high c = 4,200 J/(kg K)—hence water cools engines well and moderates Lake Victoria shoreline temperatures!",
                        "Heat Equation (no state change): Q = m·c·Δθ; Heat Capacity C = m·c (J/K). Method of mixtures: Heat lost by hot body = Heat gained by cold body + calorimeter.",
                        "Latent Heat of Fusion (l_f, solid <-> liquid at melting point) and Vaporization (l_v, liquid <-> gas at boiling point): Q = m·l (temperature stays constant on flat heating-curve plateaus!).",
                        "Electrical heating: Power × time = V·I·t = m·c·Δθ (or m·l)."
                    ),
                    workedExample = "How much heat turns 0.5 kg of ice at 0 °C completely into water at 20 °C? (l_f = 336,000 J/kg; c_water = 4,200 J/kg K):\nMelt ice: Q₁ = 0.5 × 336,000 = 168,000 J.\nWarm water: Q₂ = 0.5 × 4,200 × 20 = 42,000 J.\nTotal Q = 210,000 J (210 kJ).",
                    ugandaContext = "Steam burns from boiling matooke pots are more severe than boiling water at 100 °C because steam releases extra Specific Latent Heat of Vaporization (2,260,000 J/kg) upon condensing on skin."
                ),
                SummarySection(
                    heading = "Archimedes' Principle & Law of Flotation",
                    overview = "Upthrust explains ships, submarines, hot-air balloons, and hydrometers.",
                    keyPoints = listOf(
                        "Archimedes' Principle: When a body is wholly or partially submerged in a fluid, it experiences an upward Upthrust EQUAL to the weight of the fluid displaced: U = W_air - W_fluid = V_submerged × ρ_fluid × g.",
                        "Law of Flotation: A floating object displaces its OWN WEIGHT of the fluid in which it floats (Upthrust = Total Weight).",
                        "Plimsoll lines painted on Lake Victoria ferries mark safe maximum loading depths in fresh vs denser water or stormy conditions.",
                        "Hydrometer: weighted bulb keeps it upright; thin stem increases sensitivity; sinks DEEPER in less dense liquids."
                    ),
                    workedExample = "A stone weighs 12 N in air and 8 N when fully submerged in water (ρ = 1,000 kg/m³, g = 10 N/kg):\nUpthrust = 12 - 8 = 4 N = weight of displaced water -> m_water = 0.4 kg -> V_stone = 0.0004 m³ (400 cm³).",
                    ugandaContext = "Cargo barges crossing Lake Victoria between Port Bell, Kisumu, and Mwanza rely on Plimsoll markings to avoid overloading."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Specific Heat Capacity (c)", "Heat energy required to raise 1 kg of a substance by 1 K (water = 4,200 J/kg K)."),
                KeyTerm("Latent Heat", "Hidden heat energy absorbed or released during a phase change at constant temperature (Q = ml)."),
                KeyTerm("Upthrust", "Net upward buoyant force exerted by a fluid, equal to the weight of displaced fluid."),
                KeyTerm("Law of Flotation", "A floating body displaces a weight of fluid equal to its own total weight.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s2_t3_q1",
                    scenario = "A school kitchen in Mbarara uses a 2,000 W electric kettle to heat 2.0 kg of water from 20 °C to 100 °C (c_water = 4,200 J/kg K). Measurements show that 80% of the electrical energy enters the water while 20% warms the kettle body and surrounding air.",
                    question = "How much heat enters the water, and how many seconds does boiling take when accounting for the 80% efficiency?",
                    options = listOf(
                        "672,000 J; 336 s",
                        "672,000 J; 420 s",
                        "840,000 J; 420 s",
                        "672,000 J; 269 s"
                    ),
                    correctIndex = 1,
                    explanation = "Heat to water Q = 2.0 × 4,200 × 80 = 672,000 J. Useful power = 0.80 × 2,000 = 1,600 W -> t = 672,000 / 1,600 = 420 s (7 minutes)."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q2",
                    scenario = "In a clinic autoclave, 0.1 kg of steam at 100 °C condenses on cold metal instruments (l_v = 2,260,000 J/kg) and then the condensed water cools down to 40 °C (c_water = 4,200 J/kg K).",
                    question = "What TOTAL heat energy is transferred to the instruments during condensation PLUS cooling to 40 °C?",
                    options = listOf("25,200 J", "226,000 J", "251,200 J", "198,800 J"),
                    correctIndex = 2,
                    explanation = "Condensation at 100 °C: Q₁ = 0.1 × 2,260,000 = 226,000 J. Cooling 100->40 °C: Q₂ = 0.1 × 4,200 × 60 = 25,200 J. Total = 251,200 J."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q3",
                    scenario = "During a physics practical, a solid metal cylinder weighs 4.5 N in air, 4.0 N when fully submerged in pure water (ρ = 1,000 kg/m³), and 3.8 N when fully submerged in concentrated brine (g = 10 N/kg).",
                    question = "What is the volume of the cylinder, and what is the density of the brine?",
                    options = listOf(
                        "50 cm³; brine density = 1,400 kg/m³",
                        "400 cm³; brine density = 1,050 kg/m³",
                        "50 cm³; brine density = 1,200 kg/m³",
                        "500 cm³; brine density = 1,400 kg/m³"
                    ),
                    correctIndex = 0,
                    explanation = "Upthrust in water = 4.5 - 4.0 = 0.5 N -> V = 0.5 / (1,000×10) = 0.00005 m³ = 50 cm³. Upthrust in brine = 4.5 - 3.8 = 0.7 N -> RD = 0.7/0.5 = 1.4 -> 1,400 kg/m³."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q4",
                    scenario = "A dairy inspector lowers a calibrated hydrometer into fresh pure milk (density 1.03 g/cm³) and then into a sample suspected of water dilution (density 1.01 g/cm³).",
                    question = "How does the hydrometer behave in the watered-down milk, and why is its stem made narrow?",
                    options = listOf(
                        "It floats higher; a narrow stem makes markings overlap",
                        "It sinks deeper to displace a larger volume equal to its weight; a narrow stem magnifies vertical spacing between scale divisions for high sensitivity",
                        "It stays at the exact same level; narrow stem saves glass",
                        "It sinks to the bottom immediately"
                    ),
                    correctIndex = 1,
                    explanation = "By Law of Flotation, Weight = V_sub × ρ × g, so lower ρ requires larger V_sub (sinking deeper). A thin stem converts small volume changes into large readable height shifts."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q5",
                    scenario = "Hot iron metal of mass 0.5 kg at 200 °C is dropped into 1.0 kg of water at 20 °C inside a well-insulated cup of negligible heat capacity. The final steady temperature is 29 °C (c_water = 4,200 J/kg K).",
                    question = "Calculate the specific heat capacity of the iron specimen:",
                    options = listOf("442 J/kg K", "884 J/kg K", "221 J/kg K", "4,200 J/kg K"),
                    correctIndex = 0,
                    explanation = "Heat gained by water = 1.0 × 4,200 × (29 - 20) = 37,800 J. Heat lost by iron = 0.5 × c × (200 - 29) = 85.5c -> c = 37,800 / 85.5 ≈ 442 J/kg K."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q6",
                    scenario = "An S2 learner places 0.20 kg of pure crushed ice at 0 °C into a heater that supplies steady heat until all ice melts and warms up to 25 °C (l_f = 336,000 J/kg; c_water = 4,200 J/kg K).",
                    question = "What total thermal energy is absorbed across both stages?",
                    options = listOf("21,000 J", "67,200 J", "88,200 J", "357,000 J"),
                    correctIndex = 2,
                    explanation = "Melting ice at 0 °C: Q₁ = 0.20 × 336,000 = 67,200 J. Warming melted water 0->25 °C: Q₂ = 0.20 × 4,200 × 25 = 21,000 J. Total = 88,200 J."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q7",
                    scenario = "A rectangular timber log of mass 120 kg and total volume 0.20 m³ floats upright in Lake Victoria freshwater (ρ = 1,000 kg/m³, g = 10 N/kg).",
                    question = "What percentage of the log's volume is submerged, and how much extra load can sit on top before the log sinks completely flush with the surface?",
                    options = listOf(
                        "60% submerged; 80 kg extra load",
                        "40% submerged; 120 kg extra load",
                        "60% submerged; 200 kg extra load",
                        "80% submerged; 40 kg extra load"
                    ),
                    correctIndex = 0,
                    explanation = "Floating log displaces 120 kg of water = 0.12 m³ -> (0.12/0.20)×100% = 60% submerged. Remaining 0.08 m³ can displace 80 kg more water -> 80 kg max load."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "phy_s3_t1",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Curved Mirrors, Refraction, Lenses & Dispersion",
            competency = "Solve concave/convex mirror and converging/diverging lens problems using ray diagrams and 1/f = 1/u + 1/v, explain total internal reflection, and correct eye defects.",
            textbookSource = "NCDC Physics Learner's Book S3 (Ch. 1–3) • Fountain Secondary Physics S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Curved Mirrors, Refraction (Snell's Law) & Total Internal Reflection",
                    overview = "Optics governs headlamps, shaving mirrors, road blind-corner mirrors, diamonds, optical fibres, and mirages.",
                    keyPoints = listOf(
                        "Concave mirror (converging): real inverted images when u > f (projector/satellite dish); virtual upright MAGNIFIED image when u < f (shaving/dentist mirror). Convex mirror ALWAYS gives virtual, upright, DIMINISHED wide-field images (car side/shop security mirrors).",
                        "Snell's Law: n₁ sin i = n₂ sin r; Refractive index n = sin i / sin r = Real Depth / Apparent Depth = Speed in air / Speed in medium.",
                        "Total Internal Reflection (TIR): occurs ONLY when light travels from DENSER -> LESS DENSE medium (e.g., glass -> air) AND angle of incidence i > Critical Angle c, where sin c = 1/n.",
                        "Applications of TIR: optical fibre internet cables along Kampala highways, prism periscopes/binoculars, and roadside cat's-eye reflectors."
                    ),
                    workedExample = "A coin sits at the bottom of a swimming pool 2.0 m deep (n_water = 1.33). Apparent depth = Real Depth / n = 2.0 / 1.33 = 1.50 m.",
                    ugandaContext = "High-speed broadband optical fibres laid across Ugandan cities transmit data pulses over kilometres using repeated Total Internal Reflection."
                ),
                SummarySection(
                    heading = "Thin Lenses, Optical Instruments & Eye Defects",
                    overview = "Converging (convex) lenses focus light onto camera sensors, projectors, and the human retina; diverging (concave) lenses correct short-sightedness.",
                    keyPoints = listOf(
                        "Lens Formula (Real-is-Positive convention): 1/f = 1/u + 1/v; Magnification m = v/u = h_i/h_o. Power P = 1 / f(in metres), measured in Dioptres (D).",
                        "Sign rules: Convex lens f > 0; Concave lens f < 0; Real image v > 0; Virtual image v < 0.",
                        "Short-sightedness (Myopia — sees near clearly, distant blurry; eyeball too long/lens too strong) -> corrected with DIVERGING (concave) lens.",
                        "Long-sightedness (Hypermetropia — sees distant clearly, near blurry) -> corrected with CONVERGING (convex) lens. White light dispersion through glass prism produces ROYGBIV (Red deviates least, Violet most)."
                    ),
                    workedExample = "Object placed 30 cm from a convex lens of focal length +15 cm:\n1/15 = 1/30 + 1/v -> 1/v = 1/15 - 1/30 = 1/30 -> v = +30 cm (real, inverted, same size m = 1).",
                    ugandaContext = "Optometrists at Mulago and regional eye clinics prescribe negative-dioptre concave spectacles for myopic students struggling to read chalkboards."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Critical Angle (c)", "Incidence angle in denser medium giving a 90° refracted ray; sin c = 1/n."),
                KeyTerm("Total Internal Reflection", "Complete reflection back into a denser medium when i > c."),
                KeyTerm("Dioptre (D)", "Unit of lens optical power equal to 1 / focal length in metres."),
                KeyTerm("Myopia", "Short-sightedness where distant light focuses in front of the retina, corrected by concave lenses.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s3_t1_q1",
                    scenario = "During a UCE optics practical, an S3 student places a 4.0 cm tall lit candle 20 cm in front of a converging (convex) lens of focal length 12 cm and slides a white screen along the metre rule until a sharp image forms.",
                    question = "Where must the screen be placed from the lens, and what is the height and orientation of the focused candle image?",
                    options = listOf(
                        "v = 30 cm; height = 6.0 cm, real and inverted",
                        "v = 7.5 cm; height = 1.5 cm, virtual and upright",
                        "v = 30 cm; height = 2.67 cm, real and inverted",
                        "v = 60 cm; height = 12.0 cm, real and upright"
                    ),
                    correctIndex = 0,
                    explanation = "1/12 = 1/20 + 1/v -> 1/v = (5 - 3)/60 = 1/30 -> v = +30 cm. Magnification m = v/u = 30/20 = 1.5 -> image height = 1.5 × 4.0 = 6.0 cm (real, inverted)."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q2",
                    scenario = "A Senior 3 student sitting at the back of a classroom in Mbarara complains that writing on the chalkboard appears blurred, although she reads small print in her textbook clearly at 25 cm. An optometrist measures her far point as closer than normal.",
                    question = "Which eye defect does she have, what structural cause produces it, and which spectacle lens corrects it?",
                    options = listOf(
                        "Hypermetropia (eyeball too short); converging convex lens",
                        "Myopia (eyeball too long or eye lens too strong, focusing distant rays in front of retina); diverging concave lens",
                        "Presbyopia; plane transparent glass",
                        "Astigmatism; convex shaving mirror"
                    ),
                    correctIndex = 1,
                    explanation = "Clear near vision with blurred distant vision is Myopia; rays focus in front of the retina and are corrected by a diverging (concave) lens."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q3",
                    scenario = "A telecom engineer inspects a glass optical fibre core of refractive index n = 1.50 surrounded by air (n = 1.00) along a Kampala broadband trunk line. Light enters the fibre core and strikes the glass-air boundary internally at 45°.",
                    question = "What is the critical angle of this glass-air boundary (sin⁻¹(0.667) ≈ 41.8°), and will the ray escape or stay inside the fibre?",
                    options = listOf(
                        "c = 30.0°; light escapes by refraction",
                        "c = 41.8°; since incidence 45° > 41.8° in the denser medium, Total Internal Reflection keeps all light inside",
                        "c = 48.6°; light escapes partially into air",
                        "c = 90.0°; light slows to zero"
                    ),
                    correctIndex = 1,
                    explanation = "sin c = 1/n = 1/1.50 = 0.667 -> c = 41.8°. Because 45° > 41.8° and light travels from denser glass toward air, TIR occurs completely."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q4",
                    scenario = "A supermarket manager in Kampala wants a blind-corner security mirror to view three aisles at once, while a dentist in the clinic next door needs a mirror held 2 cm from a tooth to inspect a magnified upright view of a tiny cavity.",
                    question = "Which pair of spherical mirrors matches the supermarket manager and the dentist respectively?",
                    options = listOf(
                        "Supermarket: plane mirror; Dentist: convex mirror",
                        "Supermarket: convex mirror (wide field, always upright diminished); Dentist: concave mirror used with u < f (upright magnified)",
                        "Supermarket: concave mirror; Dentist: convex mirror",
                        "Both should use convex mirrors"
                    ),
                    correctIndex = 1,
                    explanation = "Convex mirrors always produce virtual, upright, diminished images with wide field of view; concave mirrors give virtual upright magnified images when u < f."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q5",
                    scenario = "Looking vertically downward into a clear plunge pool at Sipi Falls, a bright pebble on the floor appears to lie 1.20 m below the water surface (refractive index of water n = 1.33).",
                    question = "What is the actual depth of the pool, and by how much does refraction raise the pebble's apparent position?",
                    options = listOf(
                        "Real depth = 0.90 m; raised by 0.30 m",
                        "Real depth = 1.60 m; raised by 0.40 m",
                        "Real depth = 1.33 m; raised by 0.13 m",
                        "Real depth = 2.53 m; raised by 1.33 m"
                    ),
                    correctIndex = 1,
                    explanation = "Real Depth = n × Apparent Depth = 1.33 × 1.20 ≈ 1.60 m. Apparent upward shift = 1.60 - 1.20 = 0.40 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q6",
                    scenario = "A diverging (concave) spectacle lens has a focal length of -20 cm. A student places an illuminated letter 'F' 30 cm in front of the lens.",
                    question = "What is the optical power of the lens in Dioptres (D), and where does the virtual image form?",
                    options = listOf(
                        "Power = +5.0 D; v = +60 cm",
                        "Power = -5.0 D; v = -12 cm (virtual, upright, 12 cm on same side as object)",
                        "Power = -0.05 D; v = -12 cm",
                        "Power = -5.0 D; v = +12 cm (real)"
                    ),
                    correctIndex = 1,
                    explanation = "f = -0.20 m -> Power P = 1 / (-0.20) = -5.0 D. From 1/f = 1/u + 1/v: 1/(-20) = 1/30 + 1/v -> 1/v = -5/60 = -1/12 -> v = -12 cm."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q7",
                    scenario = "A ray of light in air (speed = 3.0 × 10⁸ m/s, n = 1.00) enters a rectangular glass block (n = 1.50) at an angle of incidence of 30° (sin 30° = 0.50; sin⁻¹(0.333) = 19.5°).",
                    question = "What is the angle of refraction inside the glass, and what is the speed of light while travelling inside the glass?",
                    options = listOf(
                        "r = 19.5°; speed = 2.0 × 10⁸ m/s",
                        "r = 48.6°; speed = 4.5 × 10⁸ m/s",
                        "r = 30.0°; speed = 3.0 × 10⁸ m/s",
                        "r = 19.5°; speed = 1.5 × 10⁸ m/s"
                    ),
                    correctIndex = 0,
                    explanation = "Snell's Law: 1.00 × sin 30° = 1.50 × sin r -> sin r = 0.50/1.50 = 0.333 -> r = 19.5°. Speed in glass = c/n = (3.0×10⁸)/1.50 = 2.0 × 10⁸ m/s."
                )
            )
        ),
        StudyTopic(
            id = "phy_s3_t2",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Waves, Sound, Resonance & Electromagnetic Spectrum",
            competency = "Apply wave equation v = fλ, explain reflection, refraction, diffraction, interference, and echo sounding, and classify electromagnetic radiations by use and hazard.",
            textbookSource = "NCDC Physics Learner's Book S3 (Ch. 4–5) • Baroque Secondary Physics S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Wave Properties, Sound Echoes & Resonance",
                    overview = "Waves transfer energy without net transport of matter. Sound waves are longitudinal mechanical waves requiring a material medium.",
                    keyPoints = listOf(
                        "Wave Equation: v = fλ and f = 1/T (v in m/s, f in Hz, λ in m). Transverse (light, water, EM — vibrate perpendicular to travel) vs Longitudinal (sound — compressions & rarefactions parallel to travel).",
                        "Wave behaviors: Reflection (v, f, λ unchanged), Refraction (crossing deep->shallow water slows v and shortens λ while FREQUENCY f stays constant!), Diffraction (spreading through narrow gaps ~λ), Interference (constructive/destructive).",
                        "Echo distance formula (sound travels to cliff and BACK): 2d = v × t -> d = (v × t) / 2. Speed of sound in air ≈ 330–340 m/s (faster in liquids/solids; zero in vacuum).",
                        "Human audible range: 20 Hz to 20,000 Hz (20 kHz); >20 kHz = Ultrasound (medical prenatal scans, depth sounding on Lake Victoria). Pitch depends on frequency; Loudness on amplitude."
                    ),
                    workedExample = "A surveyor claps near a rock cliff in Tororo and hears the echo 1.6 s later (v_sound = 340 m/s):\nDistance d = (340 × 1.6) / 2 = 272 m.",
                    ugandaContext = "Lake Victoria survey boats measure lake bed depth using ultrasound echo-sounders, and hospital clinics in Uganda use ultrasound safely for maternity imaging."
                ),
                SummarySection(
                    heading = "The Electromagnetic (EM) Spectrum",
                    overview = "All EM waves are transverse and travel at c = 3.0 × 10⁸ m/s in a vacuum, ordered from longest wavelength/lowest frequency to shortest wavelength/highest energy.",
                    keyPoints = listOf(
                        "Order (long λ / low f -> short λ / high f): Radio -> Microwaves -> Infrared -> Visible Light -> Ultraviolet -> X-rays -> Gamma rays.",
                        "Radio & Microwaves: FM broadcasting (UBC/KFM), mobile telephony, satellite links, microwave cooking.",
                        "Infrared: TV remotes, night-vision, thermal therapy. Visible: sight, fibre-optic light, photosynthesis.",
                        "UV, X-rays & Gamma (ionizing): UV sterilizes water/detects fake UGX notes (excess causes skin cancer); X-rays image fractured bones/luggage; Gamma rays sterilize surgical tools and treat cancer tumours."
                    ),
                    workedExample = "A Kampala FM radio station broadcasts at 91.3 MHz (91.3 × 10⁶ Hz). Wavelength λ = c / f = (3.0 × 10⁸) / (9.13 × 10⁷) ≈ 3.29 m.",
                    ugandaContext = "Communication masts across Uganda transmit radio and microwave signals at c = 3.0 × 10⁸ m/s while medical X-ray rooms shield operators with lead aprons."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Frequency (f)", "Number of complete wave oscillations passing a point per second (Hertz, Hz); stays constant during refraction."),
                KeyTerm("Diffraction", "Bending and spreading of waves around an obstacle or through a gap comparable to wavelength λ."),
                KeyTerm("Echo", "Reflected sound heard distinctly after a delay; distance d = vt/2."),
                KeyTerm("Ultrasound", "Sound waves with frequency above human hearing (>20,000 Hz) used in prenatal scans and sonar.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s3_t2_q1",
                    scenario = "A bathymetric survey boat on Lake Victoria sends a 50 kHz (50,000 Hz) ultrasound pulse vertically downward to the lake floor and detects the reflected echo 0.08 s later. Sound travels at 1,500 m/s in freshwater.",
                    question = "What is the depth of Lake Victoria at that spot, and what is the wavelength of the ultrasound pulse in water?",
                    options = listOf(
                        "Depth = 60 m; λ = 0.03 m (3.0 cm)",
                        "Depth = 120 m; λ = 0.03 m (3.0 cm)",
                        "Depth = 60 m; λ = 33.3 m",
                        "Depth = 240 m; λ = 0.06 m"
                    ),
                    correctIndex = 0,
                    explanation = "Round-trip 2d = 1,500 × 0.08 = 120 m -> Depth d = 60 m. Wavelength λ = v / f = 1,500 / 50,000 = 0.03 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q2",
                    scenario = "A Ugandan radio station broadcasts on 100.0 MHz (1.0 × 10⁸ Hz) using electromagnetic radio waves travelling through air at 3.0 × 10⁸ m/s.",
                    question = "What are the wavelength and periodic time (T) of the radio wave?",
                    options = listOf(
                        "λ = 0.33 m; T = 1.0 × 10⁻⁸ s",
                        "λ = 3.0 m; T = 1.0 × 10⁻⁸ s",
                        "λ = 3.0 m; T = 1.0 × 10⁸ s",
                        "λ = 30.0 m; T = 3.0 × 10⁻⁸ s"
                    ),
                    correctIndex = 1,
                    explanation = "λ = c / f = (3.0 × 10⁸) / (1.0 × 10⁸) = 3.0 m. Period T = 1 / f = 1 / 10⁸ = 1.0 × 10⁻⁸ s."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q3",
                    scenario = "In a ripple-tank investigation, straight water waves generated by a vibrator at 5.0 Hz travel from deep water (speed 0.40 m/s) across a straight boundary into shallow water over a glass plate (speed 0.25 m/s).",
                    question = "How do the frequency and wavelength change as the waves enter the shallow region?",
                    options = listOf(
                        "Frequency stays constant at 5.0 Hz; wavelength shortens from 0.08 m to 0.05 m",
                        "Frequency drops to 3.1 Hz; wavelength stays 0.08 m",
                        "Both frequency and wavelength double in shallow water",
                        "Wave speed increases while wavelength expands to 0.12 m"
                    ),
                    correctIndex = 0,
                    explanation = "Wave frequency is set solely by the source (5.0 Hz). From v = fλ, λ_deep = 0.40/5 = 0.08 m and λ_shallow = 0.25/5 = 0.05 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q4",
                    scenario = "A regional referral hospital equips three specialist rooms: (1) Maternity ward scanning an unborn foetus without ionizing radiation, (2) Orthopaedic unit checking a fractured tibia, (3) Security desk verifying UV watermarks on UGX 50,000 notes.",
                    question = "Which wave type operates in rooms (1), (2), and (3) respectively?",
                    options = listOf(
                        "Ultrasound, X-rays, Ultraviolet",
                        "X-rays, Gamma rays, Infrared",
                        "Microwaves, Radio waves, Ultrasound",
                        "Gamma rays, Ultrasound, Visible light"
                    ),
                    correctIndex = 0,
                    explanation = "Ultrasound is non-ionizing mechanical sound >20 kHz safe for foetal imaging; X-rays image bones; UV causes banknote security threads to fluoresce."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q5",
                    scenario = "Standing in a corridor outside an open 1.0 m doorway to a music hall, a student hears low bass drum beats clearly before turning the corner to see the band, whereas a beam of light through the doorway keeps sharp straight edges.",
                    question = "Why do sound waves spread strongly around the 1.0 m doorway while light waves do not?",
                    options = listOf(
                        "Sound wavelengths (~0.5–2 m) are comparable to the 1.0 m doorway width, causing strong diffraction, whereas light wavelengths (~5×10⁻⁷ m) are millions of times smaller",
                        "Light travels slower than sound in corridors",
                        "Sound undergoes Total Internal Reflection off doors",
                        "Light is a longitudinal wave that cannot bend"
                    ),
                    correctIndex = 0,
                    explanation = "Significant diffraction occurs when gap width is comparable to wavelength λ; sound λ matches doorway size while visible light λ is microscopic."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q6",
                    scenario = "A hiker stands inside a narrow rock valley near Tororo Rock between two tall parallel cliff walls and fires a starting pistol. She hears the first echo after 1.0 s and the second echo from the farther wall after 2.4 s (speed of sound = 340 m/s).",
                    question = "What is the total horizontal distance separating the two parallel cliff walls?",
                    options = listOf("289 m", "578 m", "1,156 m", "340 m"),
                    correctIndex = 1,
                    explanation = "Distance to near cliff d₁ = (340×1.0)/2 = 170 m. Distance to far cliff d₂ = (340×2.4)/2 = 408 m. Total separation = 170 + 408 = 578 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q7",
                    scenario = "Observing waves on a pond in Entebbe, a learner counts 5 complete wave crests passing a floating bottle every 2.0 s, and measures the horizontal distance spanning 4 consecutive crests (3 complete wavelengths) as 1.20 m.",
                    question = "What are the wave's frequency, wavelength, and propagation speed?",
                    options = listOf(
                        "f = 2.5 Hz; λ = 0.40 m; v = 1.00 m/s",
                        "f = 5.0 Hz; λ = 0.30 m; v = 1.50 m/s",
                        "f = 2.5 Hz; λ = 0.30 m; v = 0.75 m/s",
                        "f = 0.4 Hz; λ = 0.40 m; v = 0.16 m/s"
                    ),
                    correctIndex = 0,
                    explanation = "f = 5 / 2.0 = 2.5 Hz. 4 crests span 3 wavelengths -> λ = 1.20 / 3 = 0.40 m. Speed v = fλ = 2.5 × 0.40 = 1.00 m/s."
                )
            )
        ),
        StudyTopic(
            id = "phy_s3_t3",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Electrostatics, Current Electricity & Domestic Circuits",
            competency = "Analyze series/parallel DC circuits using Ohm's Law and internal resistance, calculate electrical energy/power, and compute domestic electricity bills and circuit safety.",
            textbookSource = "NCDC Physics Learner's Book S3 (Ch. 6–8) • Fountain Secondary Physics S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Electrostatics, Ohm's Law & Series/Parallel Circuits",
                    overview = "Understanding charge, voltage, current, and resistance lets technicians wire safe solar and grid installations without overloading.",
                    keyPoints = listOf(
                        "Charge Q = I × t (Coulombs, C); Current I = Q / t (Amperes, A, ammeter in SERIES); Potential difference V = W / Q (Volts, V, voltmeter in PARALLEL).",
                        "Ohm's Law: V = I·R (for ohmic metallic conductors at constant temperature). Resistance R = ρL / A (longer wire -> higher R; thicker wire -> lower R).",
                        "Series resistors: R_total = R₁ + R₂ + ... (current I same everywhere; voltages share). Parallel resistors: 1/R_total = 1/R₁ + 1/R₂ (voltage V same across branches; currents split).",
                        "Cell EMF (E) & internal resistance (r): E = I(R + r) = V_terminal + Ir."
                    ),
                    workedExample = "Two resistors 6 Ω and 3 Ω in parallel are connected in series with a 4 Ω resistor across a 12 V battery:\nR_parallel = (6×3)/(6+3) = 2 Ω. R_total = 2 + 4 = 6 Ω. Total current I = 12 / 6 = 2 A.",
                    ugandaContext = "Lightning arresters (thick copper rods grounded deep into wet earth) protect tall schools and telecom towers across Uganda from static discharge."
                ),
                SummarySection(
                    heading = "Electrical Power, UMEME kWh Billing & Domestic Safety",
                    overview = "Electrical appliances are billed by Kilowatt-hours (kWh), while fuses, circuit breakers, and earth wires prevent electrocution and fires.",
                    keyPoints = listOf(
                        "Electrical Power: P = V·I = I²R = V²/R (Watts). Energy E = V·I·t (Joules).",
                        "Commercial Unit (1 Unit = 1 kWh): Energy (kWh) = Power (kW) × Time (hours). Cost = Units × Unit Tariff (1 kWh = 3.6 × 10⁶ J).",
                        "Uganda 3-pin plug wiring: LIVE (Brown — carries high ~240 V AC, fuse & switch MUST be on Live wire!), NEUTRAL (Blue — 0 V return path), EARTH (Green/Yellow — safety path to ground).",
                        "Fuse rating: Choose a fuse slightly ABOVE normal operating current I = P/V (e.g., if normal I = 4.2 A, pick a 5 A fuse, not 3 A or 30 A)."
                    ),
                    workedExample = "A 2,000 W iron runs 30 min/day for 20 days at UGX 800 per unit:\nPower = 2.0 kW; Hours = 0.5 × 20 = 10 h -> Units = 2.0 × 10 = 20 kWh -> Cost = 20 × 800 = UGX 16,000.",
                    ugandaContext = "Homeowners using Yaka prepaid meters track kilowatt-hours by replacing incandescent bulbs (60 W) with LED bulbs (9 W) to cut monthly bills."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Ohm's Law", "At constant temperature, current through a metallic conductor is directly proportional to potential difference (V = IR)."),
                KeyTerm("Kilowatt-Hour (kWh)", "Commercial unit of electrical energy equal to running a 1,000 W appliance for 1 hour (3.6 MJ)."),
                KeyTerm("Electromotive Force (EMF)", "Total energy supplied per coulomb by a cell across both external and internal resistances: E = I(R + r)."),
                KeyTerm("Fuse", "Thin low-melting-point wire placed in the Live wire that melts to break the circuit if excess current flows.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s3_t3_q1",
                    scenario = "A household in Entebbe on a prepaid Yaka meter runs a 1.5 kW water heater for 2 hours daily and four 15 W LED bulbs for 5 hours daily. Electricity costs UGX 850 per kWh unit.",
                    question = "How many total kWh units are consumed in 10 days, and what is the 10-day electricity cost?",
                    options = listOf(
                        "30.0 kWh; UGX 25,500",
                        "33.0 kWh; UGX 28,050",
                        "36.0 kWh; UGX 30,600",
                        "60.0 kWh; UGX 51,000"
                    ),
                    correctIndex = 1,
                    explanation = "Daily heater = 1.5×2 = 3.0 kWh; Daily bulbs = 4×0.015×5 = 0.3 kWh. Daily total = 3.3 kWh -> 10 days = 33.0 kWh × 850 = UGX 28,050."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q2",
                    scenario = "In a solar DC lighting lab, a 12 V battery (negligible internal resistance) supplies a 4 Ω resistor connected in series with a parallel combination of 6 Ω and 3 Ω resistors.",
                    question = "What total current leaves the battery, and what branch current flows specifically through the 6 Ω resistor?",
                    options = listOf(
                        "I_total = 2.00 A; I_6Ω = 1.00 A",
                        "I_total = 2.00 A; I_6Ω = 0.67 A",
                        "I_total = 1.50 A; I_6Ω = 0.50 A",
                        "I_total = 3.00 A; I_6Ω = 2.00 A"
                    ),
                    correctIndex = 1,
                    explanation = "R_p = (6×3)/(6+3) = 2 Ω -> R_total = 4 + 2 = 6 Ω -> I_total = 12/6 = 2.00 A. Voltage across parallel pair = 2.00 × 2 = 4.0 V -> I_6Ω = 4.0/6 = 0.67 A."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q3",
                    scenario = "An electric kettle in a school staffroom is rated 2,400 W, 240 V. The technician has 3 A, 5 A, 13 A, and 30 A fuses in his toolbox and needs to wire the Live pin of the 3-pin plug safely.",
                    question = "What is the normal operating current, and which fuse rating should be fitted in the Live pin?",
                    options = listOf(
                        "Normal current = 5 A; fit 5 A fuse",
                        "Normal current = 10 A; fit 13 A fuse",
                        "Normal current = 10 A; fit 30 A fuse",
                        "Normal current = 0.1 A; fit 3 A fuse"
                    ),
                    correctIndex = 1,
                    explanation = "Normal current I = P/V = 2,400/240 = 10 A. Select the next standard rating slightly above normal current: 13 A."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q4",
                    scenario = "A wireman repairing a wall socket in Kampala accidentally wires the wall switch into the blue Neutral wire instead of the brown Live wire, and omits the green/yellow Earth connection on a metal toaster casing.",
                    question = "Why are these two wiring mistakes life-threatening even when the wall switch is turned OFF?",
                    options = listOf(
                        "Internal parts stay live at 240 V when switched off, and any fault touching the metal casing won't blow the fuse via Earth, risking electrocution",
                        "The toaster heats up twice as fast when switched off",
                        "Current reverses from Neutral back to Earth inside the fuse",
                        "Voltage drops safely to 12 V DC"
                    ),
                    correctIndex = 0,
                    explanation = "Switches and fuses belong on the Live wire so turning off isolates the appliance; the Earth wire provides a low-resistance fault path to blow the fuse."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q5",
                    scenario = "A dry cell of EMF 1.5 V and internal resistance 0.5 Ω is connected across an external 2.5 Ω filament bulb.",
                    question = "What current flows, what is the terminal potential difference across the bulb, and what are the 'lost volts' inside the cell?",
                    options = listOf(
                        "I = 0.50 A; V_terminal = 1.25 V; lost volts = 0.25 V",
                        "I = 0.60 A; V_terminal = 1.50 V; lost volts = 0.00 V",
                        "I = 0.50 A; V_terminal = 1.50 V; lost volts = 0.50 V",
                        "I = 3.00 A; V_terminal = 0.75 V; lost volts = 0.75 V"
                    ),
                    correctIndex = 0,
                    explanation = "I = E/(R + r) = 1.5 / (2.5 + 0.5) = 0.50 A. V_terminal = IR = 0.50 × 2.5 = 1.25 V. Lost volts = Ir = 0.50 × 0.5 = 0.25 V."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q6",
                    scenario = "A uniform 2.0 m copper wire of cross-sectional area A has a measured resistance of 1.5 Ω at room temperature. A learner replaces it with a 4.0 m wire of the same copper alloy but with half the cross-sectional area (0.5 A).",
                    question = "Using R = ρL / A, what is the resistance of the new wire?",
                    options = listOf("1.5 Ω", "3.0 Ω", "6.0 Ω", "12.0 Ω"),
                    correctIndex = 2,
                    explanation = "Doubling length (×2) and halving area (÷0.5 = ×2) multiplies resistance by 2 × 2 = 4 -> R_new = 1.5 × 4 = 6.0 Ω."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q7",
                    scenario = "Two identical 12 V, 24 W headlamp bulbs (each having operating resistance 6 Ω) are tested across a 12 V car battery: first connected in SERIES, and then re-wired in PARALLEL.",
                    question = "Assuming constant resistance, what is the TOTAL power dissipated by the two bulbs in series vs in parallel?",
                    options = listOf(
                        "12 W total in series; 48 W total in parallel",
                        "48 W total in series; 12 W total in parallel",
                        "24 W total in both series and parallel",
                        "6 W total in series; 24 W total in parallel"
                    ),
                    correctIndex = 0,
                    explanation = "In series: R_total = 12 Ω -> P = V²/R = 144/12 = 12 W total. In parallel: each bulb gets full 12 V (24 W each) -> 48 W total."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "phy_s4_t1",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Magnetism, Electromagnetism & Transformers",
            competency = "Apply magnetic field rules (Right-Hand Grip, Fleming's Left- and Right-Hand Rules), explain motors and generators, and calculate transformer ratios and grid transmission losses.",
            textbookSource = "NCDC Physics Learner's Book S4 (Ch. 1–2) • Fountain Secondary Physics S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Magnetic Fields, Motor Effect & Electromagnetic Induction",
                    overview = "Electricity and magnetism interact symmetrically: currents create magnetic fields (motors), and changing magnetic flux induces voltage (generators).",
                    keyPoints = listOf(
                        "Magnetic properties: Soft iron magnetizes/demagnetizes easily (electromagnets, transformer cores); Steel retains magnetism (permanent magnets). Field lines run North -> South outside a magnet.",
                        "Fleming's Left-Hand Rule (MOTOR effect — current in B-field feels Force F = BIL): ThuMb = Motion/Force, First finger = Field (N->S), seCond finger = Current (+ to -). Split-ring commutator reverses coil current every half-turn for continuous DC rotation.",
                        "Faraday's Law: Induced EMF is proportional to the RATE of change of magnetic flux linkage. Lenz's Law: Induced current opposes the change producing it (conservation of energy).",
                        "Fleming's Right-Hand Rule (GENERATOR — moving wire in B-field induces current): AC generator uses slip rings; DC dynamo uses split-ring commutator."
                    ),
                    workedExample = "Increasing AC generator output voltage: (1) spin coil faster (doubles f AND peak EMF), (2) use stronger magnets, (3) wind more turns, (4) insert soft-iron core.",
                    ugandaContext = "At Isimba and Nalubaale hydro stations, water turbines spin huge rotors inside stator coils to induce Uganda's 50 Hz AC electricity."
                ),
                SummarySection(
                    heading = "Transformers & High-Voltage Grid Transmission",
                    overview = "Transformers step AC voltage up for long-distance transmission lines and step it down safely for homes and schools—never working on steady DC!",
                    keyPoints = listOf(
                        "Transformer Turns Equation: V_s / V_p = N_s / N_p. Step-up (N_s > N_p -> higher V, lower I); Step-down (N_s < N_p -> lower V, higher I).",
                        "Ideal Transformer Power: V_p I_p = V_s I_s. Real Efficiency: η = (V_s I_s / V_p I_p) × 100%.",
                        "Minimizing transformer losses: (1) Thick copper coils (reduce I²R heating), (2) Laminated soft-iron sheets (cut eddy-current heating), (3) Soft iron core (easy magnetization/hysteresis loss reduction), (4) Wound coils close together (reduce flux leakage).",
                        "Why high voltage (e.g., 132 kV / 220 kV) on national pylons? For fixed power P = VI, stepping voltage UP drastically lowers current I, slashing cable power loss P_loss = I²R!"
                    ),
                    workedExample = "A step-down transformer steps 240 V AC down to 12 V using 1,000 primary turns. Secondary turns N_s:\nN_s / 1,000 = 12 / 240 -> N_s = 50 turns. If secondary supplies 4 A (ideal), primary current I_p = (12×4)/240 = 0.2 A.",
                    ugandaContext = "UETCL steps Jinja/Karuma generator voltages up to 132–400 kV across steel pylons to Kampala and Gulu, then steps down to 240 V for schools."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Fleming's Left-Hand Rule", "Determines direction of magnetic force (Motion) on a current-carrying wire in a magnetic field."),
                KeyTerm("Lenz's Law", "Direction of induced EMF always opposes the magnetic flux change causing it."),
                KeyTerm("Laminated Core", "Thin insulated iron sheets stacked to block wasteful eddy currents in a transformer."),
                KeyTerm("Transmission Loss (I²R)", "Heat wasted in power cables, minimized by transmitting power at high voltage and low current.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s4_t1_q1",
                    scenario = "A school science lab in Fort Portal uses a step-down transformer connected to 240 V AC mains to power a 12 V, 48 W halogen lamp. The primary coil has 1,000 turns and the transformer's measured efficiency is 80%.",
                    question = "How many turns are on the secondary coil, and what current is drawn from the 240 V mains?",
                    options = listOf(
                        "50 turns; 0.20 A",
                        "50 turns; 0.25 A",
                        "20,000 turns; 0.25 A",
                        "50 turns; 4.00 A"
                    ),
                    correctIndex = 1,
                    explanation = "N_s = 1,000 × (12/240) = 50 turns. Since P_out = 48 W and η = 80%, Input power P_in = 48 / 0.80 = 60 W -> I_p = 60 / 240 = 0.25 A."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q2",
                    scenario = "UETCL transmits 4.0 MW of electrical power from a hydro station to a regional substation along transmission cables of total resistance 10 Ω. Engineers compare line power loss when stepping voltage to 20 kV vs 200 kV.",
                    question = "What is the line heat loss (I²R) at 20 kV vs 200 kV, and by what factor does stepping up 10× reduce cable wastage?",
                    options = listOf(
                        "40 kW at 20 kV vs 4 kW at 200 kV (10× reduction)",
                        "400 kW at 20 kV vs 4 kW at 200 kV (100× reduction)",
                        "4,000 kW at 20 kV vs 400 kW at 200 kV (10× reduction)",
                        "400 kW at both voltages because cable resistance is fixed"
                    ),
                    correctIndex = 1,
                    explanation = "At 20 kV: I = 4×10⁶/20,000 = 200 A -> I²R = 200²×10 = 400 kW. At 200 kV: I = 20 A -> I²R = 20²×10 = 4 kW (100× reduction)."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q3",
                    scenario = "A technician connects a 12 V car battery (pure steady DC) across the primary coil of a 1:20 step-up transformer expecting 240 V at the secondary, and notices a tiny brief kick on the galvanometer only when closing and opening the switch.",
                    question = "Why does the secondary voltmeter read 0 V while the switch remains steadily closed?",
                    options = listOf(
                        "12 V is too weak to magnetize copper",
                        "Steady DC produces constant magnetic flux (zero rate of change dΦ/dt), so by Faraday's Law no EMF is induced after switching settles",
                        "Soft iron cores block all DC currents",
                        "Transformers work only at temperatures below 10 °C"
                    ),
                    correctIndex = 1,
                    explanation = "Induced EMF depends on the RATE of change of magnetic flux linkage; steady DC creates a static field except during switching transients."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q4",
                    scenario = "While refurbishing an old power transformer, apprentices note three design choices: (1) a core built from thin varnished soft-iron laminations, (2) thick copper windings, and (3) secondary turns wound tightly over the primary on the same limb.",
                    question = "Which energy losses do choices (1), (2), and (3) specifically minimize?",
                    options = listOf(
                        "(1) Eddy-current heating, (2) I²R copper coil heating, (3) Magnetic flux leakage",
                        "(1) Friction, (2) Hysteresis loss, (3) Sound echoes",
                        "(1) Flux leakage, (2) Eddy currents, (3) Radiation",
                        "(1) Coil resistance, (2) Iron rust, (3) Capacitance"
                    ),
                    correctIndex = 0,
                    explanation = "Thin insulated laminations suppress circulating eddy currents; thick copper reduces winding resistance R; tight coupling prevents magnetic flux escape."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q5",
                    scenario = "In a simple DC motor project, a student removes the split-ring commutator and solders the coil ends directly to two continuous uncut slip rings connected to a DC battery.",
                    question = "How does the rectangular coil behave once the switch is closed?",
                    options = listOf(
                        "It spins continuously in one direction at double torque",
                        "It flips past vertical, reverses torque, and oscillates back and forth until settling vertically instead of rotating continuously",
                        "It generates 240 V AC mains",
                        "It levitates vertically out of the poles"
                    ),
                    correctIndex = 1,
                    explanation = "A split-ring commutator reverses coil current every half-turn so torque stays unidirectional; uncut slip rings keep current fixed so torque reverses past vertical."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q6",
                    scenario = "In a physics demonstration, a horizontal copper rod runs West-to-East between the poles of a strong horseshoe magnet whose North pole is directly ABOVE the rod and South pole is directly BELOW it. A DC battery drives conventional current EASTWARD through the rod.",
                    question = "Applying Fleming's Left-Hand Rule, in which compass direction does the copper rod experience a magnetic thrust?",
                    options = listOf("South", "North", "Vertically upward", "Vertically downward"),
                    correctIndex = 1,
                    explanation = "Left hand: First finger (Field N->S) points DOWNWARD; seCond finger (Current) points EAST -> Thumb (Motion/Force) points NORTH."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q7",
                    scenario = "A small bicycle AC dynamo spins at 25 revolutions per second, generating a sinusoidal output of frequency 25 Hz and peak EMF 6.0 V. The cyclist pedals faster until the dynamo spins at 50 revolutions per second.",
                    question = "How do the frequency and peak EMF of the generated AC change when rotational speed doubles?",
                    options = listOf(
                        "Frequency becomes 50 Hz; peak EMF doubles to 12.0 V",
                        "Frequency stays 25 Hz; peak EMF doubles to 12.0 V",
                        "Frequency becomes 50 Hz; peak EMF stays 6.0 V",
                        "Frequency becomes 12.5 Hz; peak EMF becomes 3.0 V"
                    ),
                    correctIndex = 0,
                    explanation = "Doubling spin speed doubles cycles per second (50 Hz) AND doubles the rate of magnetic flux cutting, doubling peak EMF to 12.0 V."
                )
            )
        ),
        StudyTopic(
            id = "phy_s4_t2",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Electronics, Cathode Rays, X-Rays & Radioactivity",
            competency = "Explain semiconductor diodes and logic gates, cathode-ray oscilloscopes and X-ray tubes, and solve nuclear decay equations and half-life problems safely.",
            textbookSource = "NCDC Physics Learner's Book S4 (Ch. 3–5) • Baroque Secondary Physics S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Semiconductor Diodes, Rectification & Logic Gates",
                    overview = "Diodes convert AC mains into smooth DC for phones and TVs, while logic gates perform binary control in automated circuits.",
                    keyPoints = listOf(
                        "Semiconductors (Silicon, Germanium): n-type (Group V impurity like Phosphorus -> extra free electrons); p-type (Group III like Boron -> holes).",
                        "p-n Junction Diode: conducts easily in FORWARD bias (+ to p-side, - to n-side); blocks current in REVERSE bias.",
                        "Rectification: Single diode = half-wave rectification; 4-diode bridge = full-wave rectification; adding a parallel CAPACITOR smooths ripples into steady DC.",
                        "Logic Gates: NOT (inverts), AND (1 only if BOTH inputs 1), OR (1 if AT LEAST one input 1), NAND (opposite of AND), NOR (opposite of OR)."
                    ),
                    workedExample = "A water pump controller uses an AND gate with Input A (Tank Low = 1) and Input B (Solar Power OK = 1). Pump turns ON (1) ONLY when A=1 AND B=1.",
                    ugandaContext = "Every phone charger, solar inverter, and computer motherboard in Uganda uses bridge rectifiers, smoothing capacitors, and logic gates."
                ),
                SummarySection(
                    heading = "Thermionic Emission, X-Rays & Radioactivity (Half-Life)",
                    overview = "Unstable atomic nuclei emit α, β, or γ radiation exponentially with a characteristic half-life, finding vital medical and archaeological uses.",
                    keyPoints = listOf(
                        "Thermionic emission: hot cathode releases electrons -> accelerated by anode -> deflected by Y/X electric plates in a Cathode Ray Oscilloscope (CRO) to measure AC voltage (V_peak = Y-gain × divisions) & frequency (f = 1/T).",
                        "X-rays: fast electrons hit a high-melting-point tungsten target (<1% converted to X-rays, >99% heat removed by copper cooling fins!). Hardness (penetration) increases with higher anode voltage; Intensity increases with higher filament current.",
                        "Radiation properties: Alpha (⁴₂He, +2, stopped by paper, strongest ionization); Beta (⁰₋₁e, -1, stopped by few mm Al); Gamma (EM wave, 0 charge/mass, reduced by thick lead).",
                        "Half-life (t₁/₂): Time for half of undecayed nuclei (or activity) to decay: N = N₀ × (½)ⁿ where n = Total Time / t₁/₂. (Subtract background count rate FIRST!)."
                    ),
                    workedExample = "A medical isotope has initial activity 800 Bq (after subtracting 40 Bq background? Wait: suppose raw count = 840 Bq, background = 40 Bq -> net = 800 Bq) and half-life 6 hours. After 18 hours (n = 3 half-lives): Net = 800 × (½)³ = 100 Bq -> Raw meter reads 100 + 40 = 140 Bq.",
                    ugandaContext = "Uganda Cancer Institute at Mulago uses controlled gamma radiotherapy (Cobalt-60) and diagnostic X-rays while storing radioactive sources in lead-lined vaults."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Rectification", "Converting alternating current (AC) into unidirectional direct current (DC) using diodes."),
                KeyTerm("Half-Life (t₁/₂)", "Constant time required for half of the radioactive nuclei in a sample to decay."),
                KeyTerm("Background Radiation", "Natural ambient radiation from rocks, soil, and cosmic rays that must be subtracted before decay calculations."),
                KeyTerm("Thermionic Emission", "Release of electrons from a heated metal filament in a vacuum.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s4_t2_q1",
                    scenario = "At a radiotherapy unit, a Geiger-Müller counter records 50 counts/min in an empty room (background). When a fresh medical tracer is placed nearby, the meter immediately reads 850 counts/min. The tracer's half-life is 4 hours.",
                    question = "What will the GM meter read 12 hours later, and after how many total hours from the start will the raw meter reading drop to 100 counts/min?",
                    options = listOf(
                        "100 counts/min after 12 h; drops to 100 after 12 h",
                        "150 counts/min after 12 h; drops to 100 counts/min after 16 hours",
                        "106.25 counts/min after 12 h; drops to 100 after 20 hours",
                        "250 counts/min after 12 h; drops to 100 after 8 hours"
                    ),
                    correctIndex = 1,
                    explanation = "Initial net = 850 - 50 = 800 cpm. At 12 h (n=3): net = 100 -> meter = 150 cpm. For meter = 100 cpm, net = 50 cpm = 800/(2⁴) -> n=4 -> 16 hours."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q2",
                    scenario = "A nuclear technologist tracks the sequential decay of Uranium-238 (²³⁸₉₂U): first it emits one alpha particle (⁴₂He) to form Y, and Y then emits one beta-minus particle (⁰₋₁e) plus a gamma photon to form daughter nucleus X.",
                    question = "What are the mass number and atomic number of daughter nucleus X?",
                    options = listOf(
                        "Mass 234, Atomic number 91",
                        "Mass 234, Atomic number 90",
                        "Mass 236, Atomic number 91",
                        "Mass 234, Atomic number 89"
                    ),
                    correctIndex = 0,
                    explanation = "Alpha emission: 238 - 4 = 234; 92 - 2 = 90. Beta emission keeps mass 234 and increases atomic number by 1 (90 + 1 = 91); gamma changes neither."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q3",
                    scenario = "A technician designs an automatic grain-dryer alarm in Masindi. The alarm bell (Output = 1) must sound ONLY when the chamber temperature is TOO HIGH (Sensor A = 1) AND the cooling fan has STOPPED (Sensor B = 0, where Fan Running = 1).",
                    question = "Which gate logic circuit turns the alarm ON (Output = 1) exclusively when A = 1 and B = 0?",
                    options = listOf(
                        "Pass B through a NOT gate, then feed A and NOT(B) into an AND gate",
                        "Feed A and B directly into an OR gate",
                        "Pass A through a NOT gate, then feed NOT(A) and B into an AND gate",
                        "Feed A and B into a NOR gate"
                    ),
                    correctIndex = 0,
                    explanation = "When A = 1 and B = 0, NOT(B) = 1; AND(1, 1) = 1. For any other combination (fan running or temp normal), output stays 0."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q4",
                    scenario = "An electronics apprentice in Kampala builds a 4-diode bridge rectifier fed from a 12 V AC transformer, but observes a pulsating bumpy DC trace on the CRO screen with voltage dropping repeatedly to zero.",
                    question = "Which component should be connected across the output load, and how does it flatten the DC ripples?",
                    options = listOf(
                        "A large parallel capacitor; it charges up on voltage peaks and discharges slowly between peaks to maintain steady voltage",
                        "An extra fuse in series; it blocks alternating current completely",
                        "A step-up transformer; it doubles the frequency",
                        "A neon indicator bulb; it absorbs excess electrons"
                    ),
                    correctIndex = 0,
                    explanation = "A parallel smoothing capacitor stores charge during peaks and releases it into the load during troughs, producing smooth DC."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q5",
                    scenario = "On a Cathode Ray Oscilloscope (CRO) screen, a sinusoidal AC waveform has a peak height of 3.0 vertical divisions above the centre line with Y-gain at 5 V/div, and 1 full wave spans 4.0 horizontal divisions with timebase at 5 ms/div.",
                    question = "What are the peak voltage (V₀) and frequency (f) of this AC signal?",
                    options = listOf(
                        "V₀ = 15 V; f = 50 Hz",
                        "V₀ = 15 V; f = 20 Hz",
                        "V₀ = 30 V; f = 50 Hz",
                        "V₀ = 8 V; f = 200 Hz"
                    ),
                    correctIndex = 0,
                    explanation = "V₀ = 3.0 × 5 = 15 V. Period T = 4.0 × 5 ms = 20 ms = 0.02 s -> f = 1 / 0.02 = 50 Hz (Uganda grid frequency!)."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q6",
                    scenario = "A hospital isotope lab receives 64.0 g of pure Iodine-131 (half-life = 8 days) for thyroid therapy and stores it safely in a lead container for 32 days.",
                    question = "How many grams of undecayed Iodine-131 REMAIN after 32 days, and how many grams have DECAYED?",
                    options = listOf(
                        "4.0 g remain; 60.0 g decayed",
                        "8.0 g remain; 56.0 g decayed",
                        "16.0 g remain; 48.0 g decayed",
                        "2.0 g remain; 62.0 g decayed"
                    ),
                    correctIndex = 0,
                    explanation = "Number of half-lives n = 32 / 8 = 4. Remaining mass = 64 × (½)⁴ = 64 / 16 = 4.0 g. Decayed mass = 64.0 - 4.0 = 60.0 g."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q7",
                    scenario = "At a Mulago radiology department, a radiographer needs to image a thick pelvic bone rather than a thin wrist. She adjusts the X-ray tube controls to increase beam penetrating power ('hardness').",
                    question = "Which control should she increase, and how is over 99% of the wasted electron kinetic energy removed at the tungsten target?",
                    options = listOf(
                        "Increase EHT anode accelerating voltage; heat is conducted away through copper rod and cooling fins/oil",
                        "Decrease anode voltage and increase filament current; heat escapes via paper",
                        "Increase filament current only; tungsten melts to absorb heat",
                        "Reverse the vacuum tube polarity; glass walls block X-rays"
                    ),
                    correctIndex = 0,
                    explanation = "Higher EHT voltage produces faster electrons and shorter, more penetrating ('harder') X-rays; copper cooling fins conduct away the >99% thermal waste."
                )
            )
        ),
        StudyTopic(
            id = "phy_s4_t3",
            subjectId = "physics",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Space Physics, Digital Systems & UCE Experimental Synthesis",
            competency = "Explain planetary orbits, seasons, satellites, and stellar lifecycles, and design/evaluate practical UCE physics investigations identifying variables and error controls.",
            textbookSource = "NCDC Physics Learner's Book S4 (Ch. 6–7) • UNEB UCE Competency Guide",
            summarySections = listOf(
                SummarySection(
                    heading = "Solar System, Satellites & Uganda's Equator Geography",
                    overview = "Gravity provides the centripetal force keeping planets and artificial satellites in orbit, while Earth's 23.5° axial tilt governs seasonal daylengths.",
                    keyPoints = listOf(
                        "Planets in order: Mercury, Venus, Earth, Mars (rocky inner) | Jupiter, Saturn, Uranus, Neptune (gas/ice giants). Gravity keeps objects orbiting—without gravity, planets fly off tangentially.",
                        "Geostationary satellites orbit directly above the Equator with period = 24 hours (appearing stationary over one ground dish—ideal for TV & weather monitoring); Low-Earth polar satellites scan the entire globe for mapping/crop monitoring (like Uganda's PearlAfricaSat-1!).",
                        "Earth's 23.5° axial tilt causes seasons at higher latitudes, while Uganda straddling the Equator experiences ~12-hour days year-round and two equinox overhead Sun passages (March & September).",
                        "Stars shine via nuclear fusion (Hydrogen -> Helium); Sun -> Red Giant -> White Dwarf; massive stars -> Supernova -> Neutron Star or Black Hole."
                    ),
                    workedExample = "Why PearlAfricaSat-1 (Low Earth Orbit ~400 km) moves fast across the sky (~90 min orbit), whereas DSTV/communications dishes point rigidly at a fixed geostationary satellite (~36,000 km altitude, 24 h period).",
                    ugandaContext = "Uganda's entry into space science (Mpoma Earth Station & PearlAfricaSat-1) uses satellite imagery for weather forecasting, landslide alerts on Mt. Elgon, and agricultural planning."
                ),
                SummarySection(
                    heading = "Designing UCE Practical Investigations & Graph Analysis",
                    overview = "UNEB UCE Physics practicals and scenario items test experimental planning: independent vs dependent vs controlled variables, tabulation, gradient units, and error prevention.",
                    keyPoints = listOf(
                        "Variables: Independent (what YOU deliberately vary), Dependent (what responds and you measure), Controlled (held constant for fair testing, e.g., pendulum amplitude/mass or room temperature).",
                        "Data tables: Include quantity symbol + unit in column headers (e.g., 'l / m', 'T² / s²') and record readings to consistent decimal places matching instrument precision.",
                        "Best-fit straight line: Do NOT join dots zig-zag! Draw one straight line passing evenly through plotted points, then use a LARGE triangle (over half the line) to compute gradient = Δy/Δx with correct units.",
                        "Pendulum formula: T = 2π√(l/g) => T² = (4π²/g) l -> gradient of T² vs l equals 4π²/g, allowing accurate determination of local g!"
                    ),
                    workedExample = "Gradient of T² (s²) vs l (m) is 4.0 s²/m. Find local g:\n4π²/g = 4.0 -> g = π² ≈ (3.142)² ≈ 9.87 m/s².",
                    ugandaContext = "Practical problem-solving skills prepare S4 graduates for careers in civil engineering, biomedical instrumentation, solar energy systems, and meteorology."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Geostationary Orbit", "24-hour equatorial orbit keeping a satellite fixed over one longitude for telecom and weather broadcasting."),
                KeyTerm("Controlled Variable", "Factor deliberately kept constant in an experiment to isolate the effect of the independent variable."),
                KeyTerm("Nuclear Fusion", "Joining light hydrogen nuclei into helium inside stars, releasing immense radiant energy."),
                KeyTerm("Line of Best Fit", "Smooth straight line drawn evenly among plotted data points to average out random errors.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "phy_s4_t3_q1",
                    scenario = "A physics club in Mukono compares two operational satellites: Satellite A orbits 36,000 km directly above the Equator with a period of 24 hours; Satellite B (like Uganda's PearlAfricaSat-1) orbits pole-to-pole at ~400–500 km altitude every ~95 minutes.",
                    question = "Which satellite serves fixed TV/weather dishes over East Africa, and which provides high-resolution mapping of Mt. Elgon landslides and crops across the globe?",
                    options = listOf(
                        "Satellite A (geostationary) for fixed ground dishes; Satellite B (low-Earth polar) for detailed global crop/landslide imaging",
                        "Satellite B for fixed ground dishes; Satellite A for close-up photos",
                        "Neither can transmit data through space",
                        "Both remain stationary above Kampala all day"
                    ),
                    correctIndex = 0,
                    explanation = "Geostationary Satellite A matches Earth's 24-hour spin so fixed dishes stay locked; Low-Earth polar Satellite B scans Earth closely as Earth rotates beneath."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q2",
                    scenario = "During a UCE practical exam, an S4 candidate plots T² (vertical axis, s²) against pendulum length l (horizontal axis, m) and draws a best-fit straight line through the origin. Using two widely separated points on the line—(0.20, 0.80) and (0.95, 3.80)—she computes the slope.",
                    question = "What is the gradient (with unit), the resulting value of g = 4π² / gradient (take π² = 9.87), and the length giving period T = 2.0 s?",
                    options = listOf(
                        "Gradient = 4.0 s²/m; g = 9.87 m/s²; l = 1.00 m",
                        "Gradient = 0.25 m/s²; g = 157.9 m/s²; l = 0.25 m",
                        "Gradient = 3.0 s²/m; g = 13.16 m/s²; l = 1.33 m",
                        "Gradient = 4.0 m/s²; g = 2.47 m/s²; l = 4.00 m"
                    ),
                    correctIndex = 0,
                    explanation = "Gradient = (3.80 - 0.80)/(0.95 - 0.20) = 3.00/0.75 = 4.0 s²/m. g = 4(9.87)/4.0 = 9.87 m/s². For T = 2.0 s, T² = 4.0 s² -> l = 4.0/4.0 = 1.00 m."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q3",
                    scenario = "A student investigates how the resistance of nichrome wire depends on its length by testing 20 cm, 40 cm, 60 cm, 80 cm, and 100 cm lengths with a voltmeter and ammeter, opening the switch between readings.",
                    question = "Which option correctly identifies the Independent, Dependent, and two essential Controlled variables?",
                    options = listOf(
                        "Independent: Wire length; Dependent: Resistance (V/I); Controlled: Wire thickness/material and temperature",
                        "Independent: Current; Dependent: Wire length; Controlled: Length",
                        "Independent: Wire thickness; Dependent: Battery age; Controlled: Length",
                        "Independent: Temperature; Dependent: Switch state; Controlled: Voltage reading"
                    ),
                    correctIndex = 0,
                    explanation = "Length is deliberately varied (independent), resistance is determined from V/I (dependent), and wire cross-section/temperature must remain constant."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q4",
                    scenario = "When timing oscillations of a simple pendulum to determine T, Learner X times only 2 swings starting at the extreme edge, whereas Learner Y places a fiducial pin at the lowest equilibrium midpoint and times 20 complete swings twice.",
                    question = "Why are Learner Y's measurements substantially more accurate than Learner X's?",
                    options = listOf(
                        "Timing 20 swings divides human reaction-time error across 20 periods (10× smaller % error), and the midpoint has maximum speed for sharpest transit timing",
                        "Pendulums lose all gravity after 2 swings",
                        "A fiducial pin removes air resistance around the bob",
                        "Reaction time doubles when watching the midpoint"
                    ),
                    correctIndex = 0,
                    explanation = "Averaging over 20 periods minimizes start/stop human reaction error, while the equilibrium midpoint offers the fastest, crispest visual reference."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q5",
                    scenario = "While tracking noon shadows at Entebbe (latitude 0°), learners observe nearly constant 12-hour days and nights year-round, plus two equinox days (March and September) when the Sun passes directly overhead.",
                    question = "What astronomical relationship explains Uganda's nearly constant daylengths compared to London or Cape Town?",
                    options = listOf(
                        "Because Uganda lies on the Equator (0°), Earth's 23.5° axial tilt bisects the equatorial circle of illumination almost equally throughout the orbit",
                        "The Sun stops moving relative to the Equator in December",
                        "The Moon stabilizes daylight at latitude 0°",
                        "Gravitational pull of Lake Victoria balances Earth's tilt"
                    ),
                    correctIndex = 0,
                    explanation = "At 0° latitude, every point along the Equator spends ~12 hours in sunlight and ~12 hours in shadow regardless of Earth's 23.5° seasonal tilt."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q6",
                    scenario = "An astrophysics poster compares the life cycle of our Sun (average-mass star) with Betelgeuse (a massive star >10× the Sun's mass), both powered initially by core nuclear fusion.",
                    question = "Which nuclear process powers main-sequence stars, and how do the end stages of the Sun vs a massive star differ?",
                    options = listOf(
                        "Nuclear fusion of Hydrogen into Helium; Sun ends as Red Giant -> White Dwarf, whereas massive stars explode as Supernovae -> Neutron Star or Black Hole",
                        "Nuclear fission of Uranium; both stars freeze into planets",
                        "Chemical burning of oxygen; Sun becomes a Black Hole",
                        "Radioactive alpha decay; massive stars turn into White Dwarfs"
                    ),
                    correctIndex = 0,
                    explanation = "Stars fuse Hydrogen nuclei into Helium; solar-mass stars gently shed planetary nebulae to leave White Dwarfs, while massive stars undergo Supernovae."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q7",
                    scenario = "In a UCE practical report, a student plots 6 experimental points on graph paper. Point 4 sits far off the straight pattern due to a stopwatch misread, so she draws zig-zag segments connecting every dot including Point 4, then uses points (0.1, 0.4) and (0.2, 0.8) to compute slope.",
                    question = "Which TWO graphical errors must the student correct to meet UNEB marking standards?",
                    options = listOf(
                        "Join points with a single smooth line of best fit ignoring the anomalous outlier, and use a large triangle spanning over half the line for the gradient",
                        "Erase all axes units and keep the zig-zag line",
                        "Force the line through the anomalous Point 4 only",
                        "Make the triangle as tiny as possible between two points"
                    ),
                    correctIndex = 0,
                    explanation = "A single straight line of best fit averages random errors (excluding clear outliers), and a large slope triangle minimizes percentage reading error."
                )
            )
        )
    )
}
