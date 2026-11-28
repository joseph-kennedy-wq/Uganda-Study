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
                    scenario = "A Senior 1 learner in Jinja tests whether a metal bangle given to her aunt is pure gold (density 19.3 g/cm³) or brass (8.5 g/cm³). On a beam balance it reads 136 g, and when immersed in a measuring cylinder, water rises from 40 cm³ to 56 cm³.",
                    question = "What is the bangle's density, and what conclusion should the learner make?",
                    options = listOf(
                        "8.5 g/cm³ — it is made of brass, not pure gold",
                        "19.3 g/cm³ — it is pure gold",
                        "3.4 g/cm³ — it is aluminum",
                        "2.7 g/cm³ — it is pure glass"
                    ),
                    correctIndex = 0,
                    explanation = "Volume = 56 - 40 = 16 cm³. Density = 136 / 16 = 8.5 g/cm³, matching brass rather than pure gold."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q2",
                    scenario = "During a physics practical in Masaka, Kato measures the diameter of a copper wire using a micrometer screw gauge. The sleeve shows 2.5 mm and the 18th thimble division aligns with the datum line.",
                    question = "What is the recorded diameter of the copper wire (assuming zero error = 0)?",
                    options = listOf("2.18 mm", "2.68 mm", "4.30 mm", "2.518 mm"),
                    correctIndex = 1,
                    explanation = "Micrometer reading = Sleeve (2.5 mm) + Thimble (18 × 0.01 mm = 0.18 mm) = 2.68 mm."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q3",
                    scenario = "A dairy technician mixes 400 cm³ of pure milk (density 1.03 g/cm³) with 100 cm³ of pure water (density 1.00 g/cm³) to demonstrate why adulterated milk fails quality inspection.",
                    question = "What is the overall density of the 500 cm³ mixture?",
                    options = listOf("1.015 g/cm³", "1.024 g/cm³", "1.030 g/cm³", "1.006 g/cm³"),
                    correctIndex = 1,
                    explanation = "Mass of milk = 400×1.03 = 412 g; mass of water = 100×1.00 = 100 g. Total mass = 512 g; Total volume = 500 cm³ -> ρ = 512/500 = 1.024 g/cm³."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q4",
                    scenario = "In a dark room practical, an S1 group shines a torch into a smoke cell under a microscope and observes bright specks jittering continuously in zigzag paths.",
                    question = "What causes the bright smoke specks to move randomly?",
                    options = listOf(
                        "Convection currents from the battery",
                        "Continuous uneven bombardment by invisible fast-moving air molecules",
                        "Magnetic attraction inside the glass cell",
                        "Evaporation of the glass lens"
                    ),
                    correctIndex = 1,
                    explanation = "Brownian motion directly demonstrates that air molecules are in constant, rapid, random kinetic motion."
                ),
                QuizQuestion(
                    id = "phy_s1_t1_q5",
                    scenario = "A solar contractor weighs a 60 kg battery bank in Kampala (g = 10 N/kg) before shipping a identical unit to an experimental lunar rover base (g = 1.6 N/kg).",
                    question = "How do the battery bank's mass and weight compare on the Moon?",
                    options = listOf(
                        "Mass = 9.6 kg, Weight = 600 N",
                        "Mass = 60 kg, Weight = 96 N",
                        "Mass = 60 kg, Weight = 600 N",
                        "Mass = 10 kg, Weight = 16 N"
                    ),
                    correctIndex = 1,
                    explanation = "Mass remains constant at 60 kg everywhere, while Weight W = mg = 60 × 1.6 = 96 N."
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
                    scenario = "A rectangular building brick used in Wakiso has dimensions 0.20 m × 0.10 m × 0.05 m and weighs 30 N. A builder places it flat on soft wet mortar vs standing upright on its smallest end.",
                    question = "What are the MINIMUM and MAXIMUM pressures the brick can exert on the mortar?",
                    options = listOf(
                        "Min 1,500 Pa; Max 6,000 Pa",
                        "Min 600 Pa; Max 3,000 Pa",
                        "Min 1,500 Pa; Max 3,000 Pa",
                        "Min 3,000 Pa; Max 6,000 Pa"
                    ),
                    correctIndex = 0,
                    explanation = "Largest area = 0.20 × 0.10 = 0.02 m² -> Min P = 30/0.02 = 1,500 Pa. Smallest area = 0.10 × 0.05 = 0.005 m² -> Max P = 30/0.005 = 6,000 Pa."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q2",
                    scenario = "At a garage in Kampala, a mechanic uses a hydraulic jack whose pump piston has area 4 cm² and lift piston has area 200 cm² to raise the rear axle of a taxi requiring 15,000 N.",
                    question = "What minimum effort force must the mechanic apply to the small pump piston?",
                    options = listOf("75 N", "300 N", "600 N", "750 N"),
                    correctIndex = 1,
                    explanation = "F₁/A₁ = F₂/A₂ -> F₁ = 15,000 × (4 / 200) = 15,000 × 0.02 = 300 N."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q3",
                    scenario = "An elevated community water tank in Soroti has its water surface 12 m above a ground-floor tap. Take water density ρ = 1,000 kg/m³ and g = 10 N/kg.",
                    question = "What gauge water pressure is available at the ground tap?",
                    options = listOf("12,000 Pa", "120,000 Pa", "1,200 Pa", "1,200,000 Pa"),
                    correctIndex = 1,
                    explanation = "P = hρg = 12 × 1,000 × 10 = 120,000 Pa (120 kPa)."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q4",
                    scenario = "During dry-season farming in Nakasongola, an extension officer advises farmers to lightly loosen the crust on top of soil between rows rather than leaving hard vertical cracks.",
                    question = "Which physics principle explains how loosening top soil reduces water loss?",
                    options = listOf(
                        "It increases atmospheric pressure",
                        "It breaks narrow soil capillary tubes, stopping underground moisture from rising to the hot surface",
                        "It turns adhesion into cohesion",
                        "It freezes subsurface moisture"
                    ),
                    correctIndex = 1,
                    explanation = "Breaking continuous narrow capillary channels at the surface halts upward capillary rise and evaporation."
                ),
                QuizQuestion(
                    id = "phy_s1_t2_q5",
                    scenario = "A student attempts to suck passion-fruit juice through a straw that has a tiny pinhole halfway up its side above the juice.",
                    question = "Why does juice fail to rise into the student's mouth?",
                    options = listOf(
                        "Surface tension blocks the bottom of the straw",
                        "Outside air rushes in through the pinhole, preventing reduced pressure inside the straw so atmospheric pressure cannot push the juice up",
                        "Juice density exceeds mercury density",
                        "Capillarity pushes the juice downward"
                    ),
                    correctIndex = 1,
                    explanation = "A drinking straw works when air pressure inside drops below external atmospheric pressure; a pinhole equalizes pressure so atmospheric push fails."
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
                    scenario = "In a school laboratory in Gulu, a mercury thermometer without markings reads a thread length of 5 cm in pure melting ice (0 °C) and 25 cm in steam from boiling water (100 °C). When placed in warm tea, the thread reaches 19 cm.",
                    question = "What is the temperature of the tea?",
                    options = listOf("65 °C", "70 °C", "76 °C", "80 °C"),
                    correctIndex = 1,
                    explanation = "θ = [(19 - 5) / (25 - 5)] × 100 = (14 / 20) × 100 = 70 °C."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q2",
                    scenario = "A Senior 1 learner builds a pinhole camera 20 cm long and points it at a 1.8 m tall pawpaw tree standing 6.0 m away.",
                    question = "What is the height and orientation of the image on the tracing-paper screen?",
                    options = listOf(
                        "6.0 cm, inverted",
                        "6.0 cm, upright",
                        "54.0 cm, inverted",
                        "12.0 cm, inverted"
                    ),
                    correctIndex = 0,
                    explanation = "h_i / 180 cm = 20 cm / 600 cm -> h_i = 180 × (1/30) = 6.0 cm, real and inverted."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q3",
                    scenario = "A barber shop in Jinja mounts two vertical plane mirrors on adjacent walls meeting at an angle of 60°.",
                    question = "How many complete images of a customer sitting between the mirrors are visible?",
                    options = listOf("4 images", "5 images", "6 images", "7 images"),
                    correctIndex = 1,
                    explanation = "Number of images n = (360° / 60°) - 1 = 6 - 1 = 5 images."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q4",
                    scenario = "An engineer tests two water storage flasks: Flask X is polished bright silver outside with a vacuum gap; Flask Y is painted matte black outside with an air gap.",
                    question = "Which flask keeps hot porridge warm longest, and why?",
                    options = listOf(
                        "Flask X, because the vacuum blocks conduction/convection and shiny silver walls reflect radiant heat back inside",
                        "Flask Y, because black absorbs heat from cold air faster",
                        "Flask Y, because trapped air conducts better than a vacuum",
                        "Both cool at the exact same rate"
                    ),
                    correctIndex = 0,
                    explanation = "Vacuum eliminates conduction and convection (no particles), while shiny silver reflects infrared radiation rather than emitting it."
                ),
                QuizQuestion(
                    id = "phy_s1_t3_q5",
                    scenario = "A laser pointer strikes a flat mirror at an angle of 32° measured from the MIRROR SURFACE itself.",
                    question = "What is the angle of reflection measured from the normal, and what is the angle between incident and reflected rays?",
                    options = listOf(
                        "r = 32°; total angle = 64°",
                        "r = 58°; total angle = 116°",
                        "r = 58°; total angle = 90°",
                        "r = 32°; total angle = 116°"
                    ),
                    correctIndex = 1,
                    explanation = "Angle of incidence i from normal = 90° - 32° = 58°. By law of reflection r = i = 58°. Total angle between rays = 58° + 58° = 116°."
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
                    scenario = "On the Kampala–Masaka highway, a 1,500 kg van travelling at 20 m/s rear-ends a stationary 1,000 kg car, and their bumpers lock together on impact.",
                    question = "Ignoring road friction during the brief impact, what is their common velocity immediately after colliding?",
                    options = listOf("8 m/s", "10 m/s", "12 m/s", "15 m/s"),
                    correctIndex = 2,
                    explanation = "Total initial momentum = 1,500 × 20 + 0 = 30,000 kg m/s. Combined mass = 2,500 kg -> v = 30,000 / 2,500 = 12 m/s."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q2",
                    scenario = "A uniform 2.0 m wooden plank weighing 60 N (acting at its midpoint 1.0 m) rests on a pivot at the 0.8 m mark. A boy hangs a bag at the 0.2 m mark to balance it horizontally.",
                    question = "What weight must the bag have to keep the plank in horizontal equilibrium?",
                    options = listOf("15 N", "20 N", "30 N", "40 N"),
                    correctIndex = 1,
                    explanation = "Clockwise moment (plank weight at 1.0 m) = 60 × (1.0 - 0.8) = 12 N m. Anticlockwise (bag at 0.2 m) = W × (0.8 - 0.2) = 0.6W -> W = 12 / 0.6 = 20 N."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q3",
                    scenario = "A traffic police investigation notes that a driver wearing a seatbelt survived a sudden stop, while an unbelted passenger struck the windscreen. The car decelerated from 25 m/s to 0 m/s over 50 m.",
                    question = "What was the car's braking deceleration, and which law explains the unbelted passenger's motion?",
                    options = listOf(
                        "6.25 m/s²; Newton's First Law (inertia)",
                        "0.5 m/s²; Newton's Third Law",
                        "12.5 m/s²; Principle of Moments",
                        "5.0 m/s²; Archimedes' Principle"
                    ),
                    correctIndex = 0,
                    explanation = "v² = u² + 2as -> 0 = 25² + 2a(50) -> 100a = -625 -> a = -6.25 m/s². By Newton's 1st Law, the unbelted passenger's inertia kept them moving forward."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q4",
                    scenario = "Traffic safety inspectors stop a minibus in Mbale piled 1.5 m high with heavy sacks on its roof carrier.",
                    question = "Physically, why does tall roof loading make the minibus dangerous on hilly bends?",
                    options = listOf(
                        "It lowers the Centre of Gravity below the axles",
                        "It raises the Centre of Gravity so its vertical line easily falls outside the wheelbase during cornering, creating a toppling moment",
                        "It decreases tire-road friction to zero",
                        "It makes the engine run backward"
                    ),
                    correctIndex = 1,
                    explanation = "Raising the CoG reduces stability; when tilted on a curve, the line of action of weight moves outside the base and topples the vehicle."
                ),
                QuizQuestion(
                    id = "phy_s2_t1_q5",
                    scenario = "During a school football kick, a player's boot exerts an average force of 200 N on a 0.45 kg ball for 0.045 s from rest.",
                    question = "What speed does the ball acquire as it leaves the boot?",
                    options = listOf("10 m/s", "20 m/s", "40 m/s", "45 m/s"),
                    correctIndex = 1,
                    explanation = "Impulse Ft = mv - mu -> 200 × 0.045 = 0.45v -> 9.0 = 0.45v -> v = 20 m/s."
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
                    scenario = "On a construction site in Entebbe, workers use a 5-pulley block-and-tackle system to raise an 800 N bag of tiles. The operator pulls with an effort of 200 N.",
                    question = "What are the Velocity Ratio (VR), Mechanical Advantage (MA), and Efficiency of this pulley system?",
                    options = listOf(
                        "VR = 5, MA = 4, Efficiency = 80%",
                        "VR = 4, MA = 5, Efficiency = 80%",
                        "VR = 5, MA = 4, Efficiency = 75%",
                        "VR = 4, MA = 4, Efficiency = 100%"
                    ),
                    correctIndex = 0,
                    explanation = "For a 5-pulley block-and-tackle, VR = 5. MA = 800 / 200 = 4. Efficiency = (MA/VR) × 100% = (4/5) × 100% = 80%."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q2",
                    scenario = "A worker pushes a 300 N drum of cooking oil up a 5 m wooden ramp onto a lorry platform 1.5 m high, applying an effort of 120 N parallel to the ramp.",
                    question = "What is the efficiency of this inclined plane?",
                    options = listOf("60%", "75%", "80%", "90%"),
                    correctIndex = 1,
                    explanation = "Useful work output = Load × height = 300 × 1.5 = 450 J. Work input = Effort × ramp length = 120 × 5 = 600 J. Efficiency = (450/600) × 100% = 75%."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q3",
                    scenario = "An electric borehole pump at a school in Lira lifts 600 kg of water up a vertical shaft of 25 m in 50 seconds (take g = 10 N/kg).",
                    question = "What minimum useful power output does the pump deliver?",
                    options = listOf("300 W", "1,500 W", "3,000 W", "15,000 W"),
                    correctIndex = 2,
                    explanation = "Work = mgh = 600 × 10 × 25 = 150,000 J. Power = 150,000 / 50 = 3,000 W (3 kW)."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q4",
                    scenario = "A ripe mango of mass 0.4 kg detaches from a branch 5 m above the ground (g = 10 N/kg, ignore air drag).",
                    question = "With what kinetic energy and speed does the mango hit the grass?",
                    options = listOf(
                        "KE = 20 J; speed = 10 m/s",
                        "KE = 20 J; speed = 5 m/s",
                        "KE = 2 J; speed = 10 m/s",
                        "KE = 40 J; speed = 14.1 m/s"
                    ),
                    correctIndex = 0,
                    explanation = "PE lost = mgh = 0.4 × 10 × 5 = 20 J = KE gained. ½(0.4)v² = 20 -> v² = 100 -> v = 10 m/s."
                ),
                QuizQuestion(
                    id = "phy_s2_t2_q5",
                    scenario = "A student walks 100 m along a flat level corridor in Gulu carrying a 150 N stack of textbooks horizontally at constant height.",
                    question = "How much work does the student do against gravity?",
                    options = listOf("15,000 J", "1,500 J", "150 J", "0 J"),
                    correctIndex = 3,
                    explanation = "Gravitational force acts vertically downward while displacement is horizontal (90° apart: cos 90° = 0), so zero work is done against gravity."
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
                    scenario = "A school kitchen in Mbarara uses a 2,000 W electric kettle to heat 2.0 kg of water from 20 °C to 100 °C (c_water = 4,200 J/kg K, assume no heat loss).",
                    question = "How much heat energy is absorbed by the water, and how many seconds does it take?",
                    options = listOf(
                        "672,000 J; 336 s",
                        "336,000 J; 168 s",
                        "840,000 J; 420 s",
                        "672,000 J; 168 s"
                    ),
                    correctIndex = 0,
                    explanation = "Q = mcΔθ = 2.0 × 4,200 × (100 - 20) = 672,000 J. Time t = Q / P = 672,000 / 2,000 = 336 s (5 min 36 s)."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q2",
                    scenario = "In a clinic autoclave, 0.1 kg of steam at 100 °C condenses on cold metal instruments to release latent heat (l_v = 2,260,000 J/kg) before cooling.",
                    question = "Why does 100 °C steam transfer far more scalding heat than 100 °C boiling water of the same mass?",
                    options = listOf(
                        "Steam has lower specific heat capacity",
                        "Steam first releases 226,000 J of latent heat of vaporization at 100 °C as it condenses into water",
                        "Steam travels slower than liquid water",
                        "Water freezes upon touching skin"
                    ),
                    correctIndex = 1,
                    explanation = "Condensing 0.1 kg of steam releases m·l_v = 226,000 J at 100 °C BEFORE it even starts cooling below 100 °C."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q3",
                    scenario = "During a physics practical, a brass block weighs 4.5 N in air and 4.0 N when completely submerged in water (ρ = 1,000 kg/m³, g = 10 N/kg).",
                    question = "Using Archimedes' Principle, what is the volume of the brass block?",
                    options = listOf("50 cm³", "450 cm³", "400 cm³", "500 cm³"),
                    correctIndex = 0,
                    explanation = "Upthrust = 4.5 - 4.0 = 0.5 N = ρVg -> 0.5 = 1,000 × V × 10 -> V = 0.00005 m³ = 50 cm³."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q4",
                    scenario = "A dairy inspector lowers a calibrated hydrometer into fresh pure milk (density 1.03 g/cm³) and then into watered-down milk (density 1.01 g/cm³).",
                    question = "How does the hydrometer behave in the watered-down milk?",
                    options = listOf(
                        "It floats higher because less volume is needed to displace its weight",
                        "It sinks deeper because a larger volume of less-dense liquid must be displaced to equal its weight",
                        "It stays at the exact same level",
                        "It explodes due to surface tension"
                    ),
                    correctIndex = 1,
                    explanation = "By Law of Flotation, Weight = V_submerged × ρ × g. Lower density ρ requires a larger submerged volume V, so the stem sinks deeper."
                ),
                QuizQuestion(
                    id = "phy_s2_t3_q5",
                    scenario = "Hot iron metal of mass 0.5 kg at 200 °C is dropped into 1.0 kg of water at 20 °C inside a well-insulated cup. The final steady temperature is 29 °C (c_water = 4,200 J/kg K).",
                    question = "Assuming negligible heat loss to the cup, calculate the specific heat capacity of the iron:",
                    options = listOf("442 J/kg K", "884 J/kg K", "221 J/kg K", "4,200 J/kg K"),
                    correctIndex = 0,
                    explanation = "Heat gained by water = 1.0 × 4,200 × (29 - 20) = 37,800 J. Heat lost by iron = 0.5 × c × (200 - 29) = 85.5c -> c = 37,800 / 85.5 ≈ 442 J/kg K."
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
                    scenario = "During a UCE optics practical, an S3 student places a lit candle 20 cm in front of a converging lens of focal length 12 cm and adjusts a white screen until a sharp image appears.",
                    question = "Where must the screen be placed, and what is the magnification of the image?",
                    options = listOf(
                        "v = 30 cm; m = 1.5 (real, inverted, magnified)",
                        "v = 7.5 cm; m = 0.375 (virtual, upright)",
                        "v = 30 cm; m = 0.67 (real, diminished)",
                        "v = 60 cm; m = 3.0 (real, magnified)"
                    ),
                    correctIndex = 0,
                    explanation = "1/12 = 1/20 + 1/v -> 1/v = 1/12 - 1/20 = (5 - 3)/60 = 2/60 = 1/30 -> v = +30 cm. Magnification m = v/u = 30/20 = 1.5."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q2",
                    scenario = "A student sitting at the back of an S3 classroom in Mbarara complains that notes on the chalkboard look blurry, though she reads her exercise book clearly at normal reading distance.",
                    question = "Which eye defect does she have, and what type of spectacle lens should an optician prescribe?",
                    options = listOf(
                        "Hypermetropia; converging (convex) lens",
                        "Myopia (short-sightedness); diverging (concave) lens",
                        "Presbyopia; plane glass",
                        "Astigmatism; opaque mirror"
                    ),
                    correctIndex = 1,
                    explanation = "Seeing near clearly while distant objects blur is Myopia; a diverging (concave) lens spreads rays slightly before entering the eye so focus lands back on the retina."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q3",
                    scenario = "A telecom engineer inspects a glass optical fibre core with refractive index n = 1.50 surrounded by air/cladding.",
                    question = "What is the minimum angle of incidence inside the glass required for Total Internal Reflection against air (sin⁻¹(0.667) ≈ 41.8°)?",
                    options = listOf("30.0°", "41.8°", "48.6°", "90.0°"),
                    correctIndex = 1,
                    explanation = "sin c = 1 / n = 1 / 1.50 = 0.667 -> critical angle c ≈ 41.8°; angles exceeding 41.8° undergo TIR."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q4",
                    scenario = "A supermarket owner in Kampala wants to mount a mirror at a blind corner aisle to watch a wide area of shelves simultaneously.",
                    question = "Which mirror should be installed, and why?",
                    options = listOf(
                        "Plane mirror, because it magnifies customers",
                        "Concave mirror, because it produces inverted images",
                        "Convex mirror, because it always forms upright diminished images giving a very wide field of view",
                        "Parabolic reflector, because it focuses parallel rays to a point"
                    ),
                    correctIndex = 2,
                    explanation = "Convex mirrors diverge reflected rays, providing an upright image with a wide field of view."
                ),
                QuizQuestion(
                    id = "phy_s3_t1_q5",
                    scenario = "Looking straight down into a clear pool at Kisoro waterfall, a stone appears to lie 1.2 m below the surface (n_water = 1.33).",
                    question = "What is the actual depth of the stone?",
                    options = listOf("0.90 m", "1.33 m", "1.60 m", "2.53 m"),
                    correctIndex = 2,
                    explanation = "n = Real Depth / Apparent Depth -> Real Depth = 1.33 × 1.2 ≈ 1.60 m."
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
                    scenario = "A depth-sounding vessel on Lake Victoria sends an ultrasound pulse vertically downward to the lake floor and receives the reflected echo 0.08 s later. Speed of sound in freshwater is 1,500 m/s.",
                    question = "How deep is the lake at that spot?",
                    options = listOf("60 m", "120 m", "240 m", "18,750 m"),
                    correctIndex = 0,
                    explanation = "Total round-trip distance 2d = 1,500 × 0.08 = 120 m -> Lake depth d = 120 / 2 = 60 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q2",
                    scenario = "A Ugandan radio station transmits on 100.0 MHz (1.0 × 10⁸ Hz) using electromagnetic radio waves travelling at 3.0 × 10⁸ m/s.",
                    question = "What is the wavelength of the station's radio signal?",
                    options = listOf("0.33 m", "3.0 m", "30.0 m", "3.0 × 10¹⁶ m"),
                    correctIndex = 1,
                    explanation = "λ = v / f = (3.0 × 10⁸) / (1.0 × 10⁸) = 3.0 m."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q3",
                    scenario = "In a ripple tank demonstration, straight water waves of frequency 5 Hz travel from deep water into a shallow glass plate region, causing their speed to drop from 0.40 m/s to 0.25 m/s.",
                    question = "What happens to the frequency and wavelength as the waves enter shallow water?",
                    options = listOf(
                        "Frequency stays 5 Hz; wavelength decreases from 0.08 m to 0.05 m",
                        "Frequency decreases to 3.1 Hz; wavelength stays 0.08 m",
                        "Both frequency and wavelength double",
                        "Speed increases while frequency drops"
                    ),
                    correctIndex = 0,
                    explanation = "During refraction, frequency stays fixed by the source (5 Hz); from v = fλ, λ = 0.40/5 = 0.08 m in deep water and 0.25/5 = 0.05 m in shallow water."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q4",
                    scenario = "A hospital in Mbale equips three diagnostic rooms: (1) Obstetric clinic checking an unborn baby safely without ionizing radiation, (2) Orthopaedic ward checking a broken femur, (3) Bank teller checking UV security strips on UGX 50,000 notes.",
                    question = "Which wave type matches rooms (1), (2), and (3) in correct order?",
                    options = listOf(
                        "Ultrasound, X-rays, Ultraviolet",
                        "X-rays, Gamma rays, Infrared",
                        "Microwaves, Radio waves, Ultrasound",
                        "Gamma rays, Ultrasound, Visible light"
                    ),
                    correctIndex = 0,
                    explanation = "Ultrasound safely images soft tissue/foetuses; X-rays penetrate flesh to reveal bone fractures; UV fluoresces bank-note security threads."
                ),
                QuizQuestion(
                    id = "phy_s3_t2_q5",
                    scenario = "Standing outside a school hall wall with an open doorway 1.0 m wide, a learner clearly hears the brass band playing low bass notes inside before seeing the players.",
                    question = "Which wave phenomenon explains why sound bends easily around the doorway edges into the corridor?",
                    options = listOf("Dispersion", "Diffraction", "Polarization", "Total internal reflection"),
                    correctIndex = 1,
                    explanation = "Sound wavelengths (~0.5–2 m) are comparable to the doorway width, producing strong diffraction around the opening."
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
                    scenario = "A household in Entebbe on a prepaid Yaka meter runs a 1.5 kW water heater for 2 hours daily and four 15 W LED bulbs for 5 hours daily. Electricity costs UGX 850 per kWh (unit).",
                    question = "What is the electricity cost for 10 days?",
                    options = listOf("UGX 25,500", "UGX 28,050", "UGX 30,600", "UGX 51,000"),
                    correctIndex = 1,
                    explanation = "Heater daily = 1.5 × 2 = 3.0 kWh. Bulbs = 4 × 0.015 kW × 5 h = 0.3 kWh. Daily total = 3.3 kWh -> 10 days = 33 kWh × 850 = UGX 28,050."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q2",
                    scenario = "In a solar DC lighting lab, a 12 V battery (negligible internal resistance) supplies a 4 Ω lamp connected in series with a parallel combination of 6 Ω and 3 Ω resistors.",
                    question = "What current flows from the battery through the 4 Ω lamp?",
                    options = listOf("0.92 A", "1.50 A", "2.00 A", "3.00 A"),
                    correctIndex = 2,
                    explanation = "Parallel branch R_p = (6×3)/(6+3) = 2 Ω. Total resistance R = 4 + 2 = 6 Ω. Current I = 12 / 6 = 2.00 A."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q3",
                    scenario = "An electric kettle in a school staffroom is rated 2,400 W, 240 V. The technician has 3 A, 5 A, 13 A, and 30 A fuses in his toolbox.",
                    question = "Which fuse rating is safest to fit in the kettle's Live pin plug?",
                    options = listOf("3 A", "5 A", "13 A", "30 A"),
                    correctIndex = 2,
                    explanation = "Normal current I = P/V = 2,400 / 240 = 10 A. Select the next standard fuse just above 10 A: 13 A (3 A and 5 A blow immediately; 30 A fails to protect)."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q4",
                    scenario = "A wireman repairing a wall socket mistakenly connects the room switch in the Neutral wire instead of the Live wire.",
                    question = "Why is this wiring extremely hazardous even when the wall switch is turned OFF?",
                    options = listOf(
                        "The appliance remains connected to the 240 V Live supply, risking electrocution if someone touches internal parts",
                        "The bulb will glow twice as brightly",
                        "The Earth wire will melt immediately",
                        "Voltage drops to 12 V"
                    ),
                    correctIndex = 0,
                    explanation = "If the switch is on the Neutral wire, turning it off leaves the appliance at high Live potential (240 V) relative to Earth."
                ),
                QuizQuestion(
                    id = "phy_s3_t3_q5",
                    scenario = "A dry cell of EMF 1.5 V and internal resistance 0.5 Ω drives a 2.5 Ω bulb.",
                    question = "What current flows and what terminal voltage appears across the bulb?",
                    options = listOf(
                        "I = 0.5 A; V = 1.25 V",
                        "I = 0.6 A; V = 1.50 V",
                        "I = 0.5 A; V = 1.50 V",
                        "I = 3.0 A; V = 0.75 V"
                    ),
                    correctIndex = 0,
                    explanation = "I = E / (R + r) = 1.5 / (2.5 + 0.5) = 0.5 A. Terminal V = I·R = 0.5 × 2.5 = 1.25 V."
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
                    scenario = "A school science lab in Fort Portal uses a step-down transformer connected to 240 V AC mains to power a 12 V, 36 W microscope lamp. The primary coil has 800 turns and the transformer is 100% efficient.",
                    question = "How many turns are on the secondary coil, and what current is drawn from the 240 V mains?",
                    options = listOf(
                        "40 turns; 0.15 A",
                        "40 turns; 3.0 A",
                        "16,000 turns; 0.15 A",
                        "80 turns; 0.30 A"
                    ),
                    correctIndex = 0,
                    explanation = "N_s = N_p × (V_s/V_p) = 800 × (12/240) = 40 turns. Power = 36 W -> I_p = 36 / 240 = 0.15 A."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q2",
                    scenario = "Uganda Electricity Transmission Company (UETCL) transmits 40 MW of power from Karuma Dam to Kampala along cables of total resistance 10 Ω. Engineers compare transmitting at 20 kV vs 200 kV.",
                    question = "How does stepping transmission voltage up 10 times (from 20 kV to 200 kV) affect power wasted as heat in the cables?",
                    options = listOf(
                        "Heat loss increases 10 times",
                        "Current drops 10 times, so cable heat loss (I²R) drops by a factor of 100",
                        "Heat loss stays unchanged because R is constant",
                        "Voltage drops to zero"
                    ),
                    correctIndex = 1,
                    explanation = "Since P = VI, increasing V by 10× reduces current I by 10×. Cable loss P_loss = I²R drops by 10² = 100×!"
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q3",
                    scenario = "A technician connects a 12 V car battery (pure steady DC) across the primary coil of a transformer expecting 240 V at the secondary.",
                    question = "Why does the secondary voltmeter read 0 V after the switch settles?",
                    options = listOf(
                        "12 V is too small to enter copper",
                        "Steady DC produces a constant magnetic field with zero flux change, so no EMF is induced in the secondary",
                        "Soft iron repels DC electricity",
                        "Transformers only work in cold weather"
                    ),
                    correctIndex = 1,
                    explanation = "Electromagnetic induction requires a CHANGING magnetic flux (Faraday's Law); steady DC produces constant flux."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q4",
                    scenario = "While dismantling a burnt step-down transformer at a workshop, learners notice its iron core is made of many thin varnished sheets rather than one solid iron block.",
                    question = "What is the purpose of laminating the transformer core?",
                    options = listOf(
                        "To make the transformer lighter for transport",
                        "To increase core resistance and drastically reduce wasteful eddy-current heating",
                        "To convert AC into DC",
                        "To double the primary voltage"
                    ),
                    correctIndex = 1,
                    explanation = "Varnished laminations break wide conducting paths inside the core, suppressing circulating eddy currents and overheating."
                ),
                QuizQuestion(
                    id = "phy_s4_t1_q5",
                    scenario = "In a simple DC motor project, a student replaces the split-ring commutator with two continuous uncut slip rings connected to a battery.",
                    question = "What will happen to the rectangular coil once switched on?",
                    options = listOf(
                        "It will rotate smoothly in one direction at double speed",
                        "It will rock back and forth around the vertical plane instead of spinning continuously in one direction",
                        "It will levitate upward",
                        "It will generate 240 V AC"
                    ),
                    correctIndex = 1,
                    explanation = "Without a split-ring commutator to reverse coil current every half-turn, torque reverses past vertical and stalls oscillation."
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
                    scenario = "At a radiotherapy unit, a Geiger-Müller counter records 50 counts/min in an empty room (background). When a fresh medical tracer is placed nearby, the meter reads 850 counts/min. The tracer's half-life is 4 hours.",
                    question = "What will the Geiger-Müller meter read 12 hours later?",
                    options = listOf("100 counts/min", "106.25 counts/min", "150 counts/min", "250 counts/min"),
                    correctIndex = 2,
                    explanation = "Initial net activity = 850 - 50 = 800 counts/min. After 12 h (n = 12/4 = 3 half-lives), net = 800 × (½)³ = 100 counts/min. Adding back 50 background gives 150 counts/min."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q2",
                    scenario = "A nuclear technologist checks the decay of Uranium-238 (²³⁸₉₂U) emitting one alpha particle (⁴₂He) followed by one beta particle (⁰₋₁e) to form daughter nucleus X.",
                    question = "What are the mass number and atomic number of daughter nucleus X?",
                    options = listOf(
                        "Mass 234, Atomic number 91",
                        "Mass 234, Atomic number 90",
                        "Mass 236, Atomic number 91",
                        "Mass 234, Atomic number 89"
                    ),
                    correctIndex = 0,
                    explanation = "Alpha emission: 238 - 4 = 234; 92 - 2 = 90. Subsequent beta emission: mass stays 234; atomic number rises by 1: 90 - (-1) = 91."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q3",
                    scenario = "A technician designs an automatic grain-dryer alarm in Masindi. The alarm bell (Output = 1) must ring ONLY if the temperature is TOO HIGH (Sensor A = 1) AND the fan is STOPPED (Sensor B = 0, meaning Fan Running = 1).",
                    question = "Which gate combination triggers the alarm when A = 1 and B = 0?",
                    options = listOf(
                        "Pass B through a NOT gate, then combine with A in an AND gate",
                        "Connect A and B directly to an OR gate",
                        "Pass A through a NOT gate, then combine with B in an AND gate",
                        "Connect A and B to a NOR gate"
                    ),
                    correctIndex = 0,
                    explanation = "When B = 0, NOT(B) = 1. Feeding A (=1) and NOT(B) (=1) into an AND gate produces Output = 1 only when high temp coincides with stopped fan."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q4",
                    scenario = "An electronics apprentice in Kampala connects a 4-diode bridge rectifier to an AC transformer, but observes a pulsating bumpy DC waveform on the CRO screen.",
                    question = "Which component should be connected in parallel across the load resistor to smooth the DC output?",
                    options = listOf("A large electrolytic capacitor", "An extra fuse", "A step-up transformer", "A neon bulb"),
                    correctIndex = 0,
                    explanation = "A parallel smoothing capacitor charges during voltage peaks and discharges slowly between peaks, flattening ripples into steady DC."
                ),
                QuizQuestion(
                    id = "phy_s4_t2_q5",
                    scenario = "On a Cathode Ray Oscilloscope (CRO) screen, an AC waveform has a peak height of 3 vertical divisions with Y-gain set to 5 V/div, and 1 full wave spans 4 horizontal divisions with timebase 5 ms/div.",
                    question = "What are the peak voltage and frequency of the AC signal?",
                    options = listOf(
                        "V_peak = 15 V; f = 50 Hz",
                        "V_peak = 15 V; f = 20 Hz",
                        "V_peak = 8 V; f = 50 Hz",
                        "V_peak = 30 V; f = 200 Hz"
                    ),
                    correctIndex = 0,
                    explanation = "V_peak = 3 × 5 = 15 V. Period T = 4 × 5 ms = 20 ms = 0.02 s -> Frequency f = 1 / 0.02 = 50 Hz."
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
                    scenario = "A physics club in Mukono compares two satellites: Satellite A orbits at 36,000 km directly above the Equator taking 24 hours per orbit; Satellite B orbits pole-to-pole at 500 km altitude every 95 minutes.",
                    question = "Which satellite is best suited for fixed television broadcast dishes, and which for high-resolution daily crop/landslide mapping across Uganda?",
                    options = listOf(
                        "Satellite A for fixed TV dishes (geostationary); Satellite B for detailed Earth mapping",
                        "Satellite B for fixed TV dishes; Satellite A for close-up photos",
                        "Neither can transmit radio waves through space",
                        "Both remain stationary above Kampala"
                    ),
                    correctIndex = 0,
                    explanation = "Geostationary Satellite A matches Earth's 24-hour rotation so fixed ground dishes stay locked on; low-altitude Satellite B captures sharper surface imagery across the whole globe."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q2",
                    scenario = "During a UCE practical exam, an S4 candidate plots a graph of T² (vertical axis, s²) against pendulum length l (horizontal axis, m). Using two points on the best-fit line—(0.20, 0.80) and (0.95, 3.80)—she calculates the slope.",
                    question = "What is the gradient (with unit) and the resulting value of g = 4π² / gradient (take π² = 9.87)?",
                    options = listOf(
                        "Gradient = 4.0 s²/m; g = 9.87 m/s²",
                        "Gradient = 0.25 m/s²; g = 157.9 m/s²",
                        "Gradient = 3.0 s²/m; g = 13.16 m/s²",
                        "Gradient = 4.0 m/s²; g = 2.47 m/s²"
                    ),
                    correctIndex = 0,
                    explanation = "Gradient = (3.80 - 0.80) / (0.95 - 0.20) = 3.00 / 0.75 = 4.0 s²/m. Then g = 4(9.87) / 4.0 = 9.87 m/s²."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q3",
                    scenario = "A student investigates how the resistance of nichrome wire depends on its length. She measures current and voltage for lengths 20 cm, 40 cm, 60 cm, 80 cm, and 100 cm.",
                    question = "Which pair correctly identifies the Independent Variable and an essential Controlled Variable?",
                    options = listOf(
                        "Independent: Wire length; Controlled: Wire thickness (cross-sectional area) and temperature",
                        "Independent: Current; Controlled: Wire length",
                        "Independent: Wire thickness; Controlled: Length",
                        "Independent: Battery age; Controlled: Voltage reading"
                    ),
                    correctIndex = 0,
                    explanation = "Length is deliberately changed (independent); wire gauge/material and temperature must stay constant so only length's effect is measured."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q4",
                    scenario = "When timing 20 oscillations of a simple pendulum to find period T, a learner starts the stopwatch at the extreme end of the swing instead of the midpoint and times only 2 swings.",
                    question = "Why does timing 20 swings past a fiducial marker at the centre give a much more reliable result?",
                    options = listOf(
                        "Dividing total time by 20 reduces reaction-time percentage error by 10×, and the centre has the fastest, sharpest transit",
                        "Pendulums stop swinging after 2 swings",
                        "Gravity increases after 10 swings",
                        "Air resistance disappears at the centre"
                    ),
                    correctIndex = 0,
                    explanation = "Timing 20 oscillations spreads human start/stop reaction error over 20 periods, and timing through the equilibrium midpoint maximizes visual precision."
                ),
                QuizQuestion(
                    id = "phy_s4_t3_q5",
                    scenario = "While observing the Sun's overhead shadow at a school in Entebbe (near latitude 0°), learners notice almost equal 12-hour days and nights throughout the year.",
                    question = "What astronomical fact explains why Uganda lacks extreme winter/summer daylight shifts?",
                    options = listOf(
                        "Uganda lies right on the Equator, where Earth's 23.5° axial tilt causes minimal daylength variation",
                        "The Sun orbits directly around Uganda once every 24 hours",
                        "The Moon blocks winter cold at the Equator",
                        "Gravity is zero at latitude 0°"
                    ),
                    correctIndex = 0,
                    explanation = "At 0° latitude (the Equator), the circle of illumination always bisects the Equator nearly equally despite Earth's 23.5° tilt."
                )
            )
        )
    )
}
