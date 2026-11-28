package com.example.data.curriculum

object GeographyData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "geo_s1_t1",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Introduction to Geography, Solar System & Map Reading",
            competency = "Read topographic map scales, symbols, 4- and 6-figure grid references, and explain Earth's rotation and revolution.",
            textbookSource = "NCDC Geography Learner's Book 1 (Ch. 1–3); Macmillan Secondary Geography of East Africa; Baroque S1 Geography",
            summarySections = listOf(
                SummarySection(
                    heading = "Earth's Movements: Rotation, Time & Revolution",
                    overview = "Geography studies Earth's physical systems and human-environment relationships, beginning with Earth's axial rotation and solar orbit.",
                    keyPoints = listOf(
                        "Rotation: Earth spins West-to-East on a 23.5° tilted axis once every 24 hours (360° ÷ 24 = 15° per hour, or 4 minutes per 1° of longitude), causing day & night, apparent sunrise/sunset, ocean tides, and Coriolis deflection of winds.",
                        "Local & Standard Time: East Africa Standard Time (EAT) is UTC+3 (45°E); moving 15° East adds 1 hour ('East Gain Add' — E.G.A.) and moving West subtracts 1 hour ('West Lose Subtract' — W.L.S.).",
                        "Revolution: Earth orbits the Sun every 365¼ days (causing leap years and seasons): Solstices on 21 June (Sun overhead Tropic of Cancer 23.5°N) and 22 December (Tropic of Capricorn 23.5°S); Equinoxes on 21 March and 23 September (Sun overhead Equator 0°).",
                        "Uganda spans ~4°N to 1.5°S astride the Equator (marked at Kayabwe on Kampala–Masaka Road and Kasese), giving nearly 12-hour days and nights all year."
                    ),
                    ugandaContext = "Standing at the Kayabwe Equator Monument (0° latitude), travelers see equal day-night length year-round and East Africa's EAT (UTC+3) zone.",
                    workedExample = "Longitude & Time Calculation (UCE Paper 1):\n• Kampala is near 32°E (Standard EAT = 45°E, UTC+3). Suppose Accra, Ghana lies at 0° longitude (GMT) and it is 12:00 noon in Accra.\n• Step 1: Longitude difference to East Africa's time meridian (45°E) = 45° − 0° = 45°.\n• Step 2: Time difference = 45° ÷ 15°/hr = 3 hours.\n• Step 3: EAT is East of GMT (East Gain Add) → 12:00 + 3 hrs = 3:00 PM EAT."
                ),
                SummarySection(
                    heading = "Topographic Map Reading: Scales, Grids, Bearings & Contours",
                    overview = "Standard East African Survey topographic maps use a 1:50,000 scale, standardized conventional symbols, grid coordinates, and brown contour lines.",
                    keyPoints = listOf(
                        "Scale conversions on 1:50,000 Uganda sheets: 1 cm on map = 50,000 cm = 500 m = 0.5 km (so 2 cm on map = 1 km ground distance; 1 cm² grid square = 0.5 km × 0.5 km = 0.25 km², or 2 cm × 2 cm grid square = 1 km²).",
                        "Grid References: always read Eastings (vertical grid lines numbered left-to-right) FIRST, then Northings (horizontal lines numbered bottom-to-top). 4-figure locates a 1 km × 1 km grid square (e.g., 4218); 6-figure divides each side into tenths (e.g., 426183) to pinpoint a school or borehole.",
                        "Bearings: measured clockwise from True/Grid North (000° to 360°) using a protractor (e.g., East = 090°, South-West = 225°).",
                        "Contours & Relief: brown lines join places of equal altitude above sea level (Vertical Interval usually 20 m or 50 ft); closely spaced contours indicate steep slopes/escarpments, wide spacing indicates gentle plains, V-contours pointing upstream show valleys, and concentric oval rings show hills or craters."
                    ),
                    ugandaContext = "District planners in Wakiso, Mbale, and Mbarara read 1:50,000 Department of Surveys and Mapping (Entebbe) sheets to site feeder roads, boreholes, and flood-safe clinics.",
                    workedExample = "Map Distance, Area & Grid Reference:\n• Measure a straight road between Health Centre (Grid 342618) and Market (Grid 382648) = 7.4 cm on a 1:50,000 map.\n• Ground distance = 7.4 × 0.5 km = 3.7 km.\n• Area of a forest reserve covering 6 full 1-km² grid squares + 8 half-squares = 6 + (8 × 0.5) = 10 km²."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Equinox", "March 21 and September 23, when the midday Sun sits overhead at 0° Equator giving 12-hour days and nights globally."),
                KeyTerm("Representative Fraction (1:50,000)", "Map ratio where 1 cm on paper represents 50,000 cm (0.5 km) on the actual Ugandan ground."),
                KeyTerm("Six-Figure Grid Reference", "Precise map coordinate giving 3-digit Eastings followed by 3-digit Northings to locate a specific point."),
                KeyTerm("Vertical Interval (V.I.)", "Constant difference in height between two adjacent contour lines on a topographic map.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s1_t1_q1",
                    scenario = "On a 1:50,000 Uganda Survey map extract of Mukono, a Geography student measures a curving rural feeder road using a piece of thread and finds its total map length from the trading centre to a coffee factory is 9.6 cm.",
                    question = "What is the actual ground distance along that winding road?",
                    options = listOf("4.8 km", "9.6 km", "19.2 km", "0.48 km"),
                    correctIndex = 0,
                    explanation = "At 1:50,000, 1 cm = 0.5 km (or 2 cm = 1 km). Therefore 9.6 cm × 0.5 km/cm = 4.8 km."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q2",
                    scenario = "While locating a rural borehole on a map extract, one student writes the grid reference as 184426 by reading the horizontal Northing line first, while her partner reads Easting 42 (6 tenths across) and Northing 18 (4 tenths up).",
                    question = "Which 6-figure grid reference correctly follows map-reading convention?",
                    options = listOf("184426", "426184", "421864", "642418"),
                    correctIndex = 1,
                    explanation = "Always read Eastings first (42 + 6 = 426), followed by Northings (18 + 4 = 184) → 426184."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q3",
                    scenario = "A Ugandan student watching a live football match played in London (0° GMT) sees kick-off listed as 16:00 GMT, while Uganda operates on East Africa Standard Time (45°E).",
                    question = "At what local time in Kampala should the student switch on the television for kick-off?",
                    options = listOf("13:00 EAT", "16:00 EAT", "19:00 EAT", "20:00 EAT"),
                    correctIndex = 2,
                    explanation = "45°E is 45° ÷ 15° = 3 hours East of GMT. Using East Gain Add: 16:00 + 3 hours = 19:00 (7:00 PM) EAT."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q4",
                    scenario = "Inspecting a 1:50,000 contour map of Kapchorwa, an engineer notices brown contour lines at 1,400 m, 1,420 m, 1,440 m, and 1,460 m packed almost on top of each other on the northern edge of a plateau, while contours to the south are 3 cm apart.",
                    question = "What landform feature do the tightly packed contours represent?",
                    options = listOf(
                        "A flat seasonal papyrus swamp",
                        "A very steep slope or fault escarpment/cliff",
                        "A broad meandering river floodplain",
                        "A dry flat desert pan"
                    ),
                    correctIndex = 1,
                    explanation = "Closely packed contours indicate rapid elevation change over a short horizontal distance—a steep slope or escarpment."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q5",
                    scenario = "Tourists visiting Kayabwe Equator Monument in Mpigi notice that midday shadows point almost straight beneath their feet on two specific days of the year when the Sun crosses the Equator vertically.",
                    question = "Which two dates experience this vertical overhead equatorial Sun?",
                    options = listOf(
                        "21 June and 22 December",
                        "21 March and 23 September",
                        "1 January and 9 October",
                        "15 February and 15 August"
                    ),
                    correctIndex = 1,
                    explanation = "The Vernal (21 March) and Autumnal (23 September) Equinoxes occur when the Sun is directly overhead at 0° Equator."
                )
            )
        ),
        StudyTopic(
            id = "geo_s1_t2",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Relief & Landforms of Uganda (Rift Valley, Mountains & Lakes)",
            competency = "Explain the formation of Uganda's major landforms—Block mountains, Volcanic peaks, Rift Valley, and Downwarped Lake Victoria basin.",
            textbookSource = "NCDC Geography Learner's Book 1 (Ch. 4–5); R.B. Bunnett, General Geography in Diagrams; Longhorn S1 Geography",
            summarySections = listOf(
                SummarySection(
                    heading = "Endogenic Forces: Faulting, Block Mountains & Volcanicity",
                    overview = "Internal tectonic forces—faulting (tension and compression) and volcanicity—carved Uganda's Western Rift Valley, Rwenzori horst massif, and Eastern/Southwestern volcanic peaks.",
                    keyPoints = listOf(
                        "Western Rift Valley (Albertine Rift): formed by tensional/compressional faulting pulling East Africa's crust apart along parallel normal/reverse faults, dropping the central graben floor holding Lakes Albert, Edward, and George.",
                        "Mt. Rwenzori (Margherita Peak, 5,109 m — Uganda's highest peak): a Block Mountain (Horst) pushed upward by tectonic faulting between the Semliki and Mubuku fault zones; uniquely hosts equatorial glaciers above 4,500 m.",
                        "Volcanic Mountains: formed when magma forced through crustal vents solidified as layered composite cones (Mt. Elgon / Wagagai 4,321 m with an 8 km wide caldera; Virunga/Mufumbiro range — Muhabura, Mgahinga, Sabyinyo) and ancient dissected plugs (Moroto, Kadam, Napak).",
                        "Inselbergs & Plateaus: ancient Precambrian granite/gneiss shields weathered into central plateaus (~1,100–1,300 m) dotted with rounded inselbergs (e.g., Mubende, Nakasongola, Kachumbala Rock)."
                    ),
                    ugandaContext = "Weathered basalt and volcanic ash on Mt. Elgon and Kisoro yield Uganda's richest Arabica coffee, Irish potatoes, and climbing-pea soils.",
                    workedExample = "Horst vs Volcanic Mountain Identification:\n• Mt. Rwenzori: Non-volcanic Block Mountain (Horst); steep fault-scarp sides; Precambrian metamorphic rock; glacial cirques & U-shaped valleys.\n• Mt. Elgon: Shield/composite volcano; gentle lava slopes; basalt/ash soils; giant summit caldera & radial rivers (Sipi, Manafwa)."
                ),
                SummarySection(
                    heading = "Formation & Value of Uganda's Diverse Lakes",
                    overview = "Lakes occupy nearly 15% of Uganda's surface area and originated from five distinct geomorphic processes.",
                    keyPoints = listOf(
                        "Crustal Downwarping Lakes: Lake Victoria (68,800 km², max depth ~84 m) and Lake Kyoga formed when central plateau crust sagged gently between the uplifting Western and Eastern Rift shoulders, reversing westward rivers (Katonga, Kagera, Kafu).",
                        "Rift Valley (Graben) Lakes: Lake Albert (Mwitanzige) and Lake Edward lie inside deep, elongated fault troughs bordered by steep escarpments (e.g., Butiaba/Kibiro escarpments).",
                        "Volcanic Lava-Dammed Lakes: Lake Bunyonyi, Lake Mutanda, and Lake Mulehe formed when Virunga lava flows blocked Kigezi river valleys.",
                        "Explosion Crater & Ox-Bow Lakes: Lake Katwe, Lake Nyamunuka, and Kasenyi in Queen Elizabeth National Park occupy gas-blasted maars/explosion craters; small ox-bow lakes line meandering Semliki/Kafu floodplains."
                    ),
                    ugandaContext = "Lake Victoria feeds Uganda's hydropower cascade (Nalubaale–Kiira–Bujagali–Isimba–Karuma) while Lake Katwe yields natural crystalline salt.",
                    workedExample = "Classifying Uganda's Lakes by Origin:\n• Downwarped (shallow, dendritic/irregular shoreline): Victoria, Kyoga, Wamala, Bisina.\n• Tectonic Rift (deep, steep-sided, elongated): Albert, Edward.\n• Lava-dammed (winding drowned valleys/islands): Bunyonyi, Mutanda.\n• Explosion Crater (circular, salty/mineral-rich): Katwe, Nyamunuka."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Horst (Block Mountain)", "Crustal block uplifted between parallel fault lines by tectonic forces, exemplified by Mt. Rwenzori."),
                KeyTerm("Downwarping", "Gentle sagging of Earth's crust between uplifting rift arms, forming shallow Lakes Victoria and Kyoga."),
                KeyTerm("Caldera", "Giant basin-shaped depression atop a volcano formed when the magma chamber collapses, as on Mt. Elgon."),
                KeyTerm("Lava-Dammed Lake", "Winding highland lake created when molten volcanic lava blocks a river valley, like Lake Bunyonyi.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s1_t2_q1",
                    scenario = "Geography learners compare rocks collected from Kasese's Rwenzori foothills (ancient folded gneiss and schist flanked by sharp fault scarps) with rocks from Bududa on Mt. Elgon (layered dark basalt, tuff, and volcanic ash surrounding an 8-km summit depression).",
                    question = "Which geomorphic pair correctly accounts for the formation of Mt. Rwenzori and Mt. Elgon respectively?",
                    options = listOf(
                        "Both were formed by river deposition",
                        "Mt. Rwenzori formed by faulting uplift (Block Mountain/Horst), whereas Mt. Elgon formed by volcanic eruption and caldera collapse",
                        "Mt. Rwenzori is a lava volcano, whereas Mt. Elgon is a downwarped plateau",
                        "Both are limestone caves"
                    ),
                    correctIndex = 1,
                    explanation = "Mt. Rwenzori is a fault-uplifted Horst (non-volcanic), while Mt. Elgon is an extinct composite volcano crowned by a huge caldera."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q2",
                    scenario = "Fishermen landing at Entebbe and Bukakata work on wide, shallow shores with dozens of bays and swampy inlets, whereas fishermen near Butiaba look straight up at towering 300-meter rocky escarpments rising abruptly from deep water.",
                    question = "Why do Lake Victoria and Lake Albert differ so sharply in depth and shoreline shape?",
                    options = listOf(
                        "Lake Victoria was dug by humans",
                        "Lake Victoria occupies a gently downwarped saucer basin, whereas Lake Albert sits inside a steep-walled fault graben of the Western Rift Valley",
                        "Lake Albert was blocked by lava from Mt. Elgon",
                        "Lake Victoria is an explosion crater"
                    ),
                    correctIndex = 1,
                    explanation = "Downwarping produced shallow, irregular Lake Victoria (~84 m max), while rifting created steep, deep, elongated Lake Albert."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q3",
                    scenario = "Looking at a cross-section of Rivers Katonga and Kafu in Western Uganda, geologists notice swamps sitting in broad middle valleys where water now drains partly east toward Lake Victoria and partly west toward Lakes George/Albert.",
                    question = "What geological event caused those rivers to reverse direction in ancient Uganda?",
                    options = listOf(
                        "Glacial melting on Mt. Moroto",
                        "Uplift of the Western Rift Valley shoulders and central crustal downwarping of the Victoria basin",
                        "Construction of Owen Falls Dam in 1954",
                        "Wind erosion from the Sahara"
                    ),
                    correctIndex = 1,
                    explanation = "Western Rift uplift tilted westward-flowing rivers backward into the newly downwarped Lake Victoria/Kyoga basins."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q4",
                    scenario = "During fieldwork in Rubanda and Kabale, students sketch Lake Bunyonyi's steep finger-like inlets and 29 islands—noting nearby dormant Mufumbiro/Virunga cones to the south.",
                    question = "How did Lake Bunyonyi originate?",
                    options = listOf(
                        "Wind deflation in a desert",
                        "Volcanic lava flowed across a pre-existing river valley, damming water behind it",
                        "Downwarping of Precambrian granite",
                        "Ox-bow cutoff on the Nile"
                    ),
                    correctIndex = 1,
                    explanation = "Lava flows from the Virunga volcanoes blocked a valley system, drowning tributary valleys to form winding Lake Bunyonyi."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q5",
                    scenario = "Tourists standing on the rim of a circular bowl in Queen Elizabeth National Park look down at flat evaporation pans where miners harvest pink-white salt crystals without any inlet or outlet river.",
                    question = "What type of lake is Lake Katwe?",
                    options = listOf("Ox-bow lake", "Explosion crater lake (maar)", "Glacial tarn", "Man-made reservoir"),
                    correctIndex = 1,
                    explanation = "Lake Katwe occupies a volcanic explosion crater formed by violent gas-steam eruptions, trapping mineral salts through high evaporation."
                )
            )
        ),
        StudyTopic(
            id = "geo_s1_t3",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Weather, Climate of Uganda & Fieldwork Techniques",
            competency = "Measure weather elements at a Stevenson screen, explain Uganda's bimodal vs unimodal rainfall patterns, and conduct local geography fieldwork.",
            textbookSource = "NCDC Geography Learner's Book 1 (Ch. 6–8); UNMA Seasonal Climate Bulletins; Fountain Practical Geography",
            summarySections = listOf(
                SummarySection(
                    heading = "Weather Station Instruments, Lapse Rate & Uganda's Rainfall",
                    overview = "Weather describes atmospheric conditions over hours/days, whereas climate averages 30–35 years of temperature, pressure, wind, humidity, and rainfall.",
                    keyPoints = listOf(
                        "Stevenson Screen houses Six's maximum-minimum thermometer (°C), dry-and-wet bulb hygrometer (relative humidity %), and is painted white (reflects solar heat), louvered (ventilation), and stands 1.2 m (4 ft) above short grass away from trees/buildings.",
                        "Other instruments: Rain gauge (funnel sunk/raised 30 cm to prevent splash-in, read in mm), Cup Anemometer (wind speed in knots/m/s), Wind vane (direction wind blows FROM), Aneroid/Mercury Barometer (millibars/hPa), Campbell-Stokes Sunshine Recorder.",
                        "Environmental Lapse Rate: temperature drops ~0.65°C per 100 m ascent (6.5°C per 1,000 m), explaining why Kabale (~2,000 m) is much cooler than Kasese (~960 m) or Entebbe (~1,150 m).",
                        "Uganda Rainfall Regimes: Equator-zone / Lake Victoria basin receives BIMODAL rainfall (March–May 'first rains' and Sept–Nov 'second rains') driven by the twice-yearly passage of the ITCZ plus lake breezes; Northern Uganda & Karamoja receive UNIMODAL rainfall (April–Sept) with a marked Nov–March dry season."
                    ),
                    ugandaContext = "UNMA seasonal advisories warn farmers in bimodal central Uganda vs unimodal Karamoja when La Niña/El Niño shifts rains.",
                    workedExample = "Altitude–Temperature Calculation (UCE Practical):\n• Kasese sits at ~960 m altitude with mean temperature 26°C. What is the expected temperature on Mt. Rwenzori at 3,960 m?\n• Height difference = 3,960 m − 960 m = 3,000 m.\n• Temperature drop = (3,000 ÷ 1,000) × 6.5°C = 19.5°C.\n• Expected temp = 26°C − 19.5°C = 6.5°C."
                ),
                SummarySection(
                    heading = "Rainfall Types & Local Geography Fieldwork Methods",
                    overview = "Uganda receives convectional, relief (orographic), and convergence (ITCZ) rainfall, while fieldwork builds primary investigation skills outside class.",
                    keyPoints = listOf(
                        "Convectional rainfall: intense afternoon solar heating warms moist air over Lake Victoria/wetlands → rises, cools adiabatically, condenses into cumulonimbus clouds → heavy afternoon thunderstorms (Kampala, Entebbe, Jinja).",
                        "Relief (Orographic) rainfall: moist winds forced up Mt. Elgon, Rwenzori, or Kigezi highlands cool on windward slopes causing heavy rain, leaving drier rain-shadow zones (e.g., Semliki/Western Rift floor, parts of Kiruhura/Karamoja).",
                        "Fieldwork Stages: (1) Pre-fieldwork (topic, clear measurable objectives, reconnaissance, permission letters, tools: tape measure, notebook, camera, questionnaire); (2) Fieldwork data collection (Direct observation, Interviewing, Questionnaire, Pacing/Measurement, Sketching, Sampling); (3) Follow-up (tabulating data, drawing graphs/cross-sections, sharing findings & recommendations).",
                        "Fieldwork problems & solutions: language barrier (use local interpreter), uncooperative respondents (explain academic purpose politely), sudden rain (carry raincoats/protective folders)."
                    ),
                    ugandaContext = "Conducting fieldwork at a nearby market, brickyard, or swamp teaches S1 students to link classroom concepts to district livelihoods.",
                    workedExample = "Writing Proper Fieldwork Objectives:\n• Poor objective: 'To know everything about Jinja Market.' (too vague)\n• Good measurable objective: 'To identify the major agricultural commodities sold in Jinja Central Market and trace the districts they originate from.'"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Stevenson Screen", "White, louvered wooden shelter raised 1.2 m above short grass housing thermometers and hygrometer."),
                KeyTerm("Environmental Lapse Rate", "Average temperature decrease of ~6.5°C for every 1,000 m rise in altitude."),
                KeyTerm("Bimodal Rainfall", "Two annual rainfall maxima (March–May and Sept–Nov) caused by the ITCZ crossing southern Uganda twice."),
                KeyTerm("Rain Shadow", "Drier leeward side of a mountain range where descending air warms and inhibits condensation.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s1_t3_q1",
                    scenario = "On a calm, hot sunny afternoon in Entebbe, geography learners observe warm moist air rising rapidly off Lake Victoria, towering dark anvil-shaped cumulonimbus clouds forming by 3:00 PM, followed by heavy rain and thunder.",
                    question = "Which rainfall formation mechanism did the learners observe?",
                    options = listOf(
                        "Relief (orographic) rainfall",
                        "Convectional rainfall",
                        "Temperate frontal cyclonic rain",
                        "Glacial condensation"
                    ),
                    correctIndex = 1,
                    explanation = "Intense surface heating over Lake Victoria causes warm moist air to rise in convection currents, cool, and condense into afternoon thunderstorms."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q2",
                    scenario = "A school meteorological club in Gulu constructs a new weather station. One member wants to paint the Stevenson Screen dark green to blend with trees and place it directly beneath a tall mango tree.",
                    question = "Why does the Geography teacher reject both suggestions?",
                    options = listOf(
                        "Green paint makes mercury freeze",
                        "Dark paint absorbs heat and tree shade blocks normal airflow/rain—distorting true open-grass shade air readings",
                        "Thermometers work only indoors",
                        "Stevenson screens must sit inside swamps"
                    ),
                    correctIndex = 1,
                    explanation = "A Stevenson Screen must be painted white to reflect radiant heat and placed over open short grass away from trees or buildings."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q3",
                    scenario = "Climatic data shows Jinja (1,150 m above sea level) averages 23.0°C, while a weather post higher up Mt. Elgon sits at 3,150 m above sea level.",
                    question = "Using the standard environmental lapse rate (6.5°C per 1,000 m), what approximate mean temperature should climbers expect at 3,150 m?",
                    options = listOf("36.0°C", "16.5°C", "10.0°C", "2.0°C"),
                    correctIndex = 2,
                    explanation = "Altitude gain = 3,150 − 1,150 = 2,000 m. Cooling = 2 × 6.5°C = 13.0°C. Expected temperature = 23.0°C − 13.0°C = 10.0°C."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q4",
                    scenario = "An agricultural officer compares planting calendars: farmers in Masaka plant beans twice a year (March and September), whereas farmers in Moroto (Karamoja) prepare fields for a single main wet season centered mid-year.",
                    question = "What atmospheric factor explains Masaka's bimodal rainfall versus Karamoja's unimodal regime?",
                    options = listOf(
                        "Ocean tides from the Atlantic",
                        "The seasonal north–south migration of the ITCZ, which crosses equatorial southern Uganda twice a year",
                        "Karamoja's volcanic glaciers",
                        "High-pressure ice sheets over Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "As the Inter-Tropical Convergence Zone (ITCZ) follows the overhead Sun north and south, equatorial Uganda experiences two rainy peaks."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q5",
                    scenario = "Before traveling to investigate limestone quarrying in Tororo, S1 learners draft clear objectives, write structured questions for quarry workers, and walk around the site to test whether roads are passable.",
                    question = "Which specific pre-fieldwork activity is walking around the site beforehand to check access and hazards?",
                    options = listOf(
                        "Line transect sampling",
                        "Pilot study / Reconnaissance survey",
                        "Panorama sketching",
                        "Bar-graph tabulation"
                    ),
                    correctIndex = 1,
                    explanation = "A reconnaissance (pilot survey) familiarizes researchers with site layout, safety, and logistics before actual data collection."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "geo_s2_t1",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Drainage Systems, River Profiles & Wetlands in Uganda",
            competency = "Trace river stages (youthful, mature, old), explain waterfall/ox-bow formation, and evaluate Uganda's wetland conservation.",
            textbookSource = "NCDC Geography Learner's Book 2 (Ch. 1–2); NEMA State of the Environment Report for Uganda; Fountain Geography S2",
            summarySections = listOf(
                SummarySection(
                    heading = "River Long Profile Stages, Erosion & Landforms",
                    overview = "A river's long profile changes from a steep high-energy source to a gentle wide lower floodplain, shifting from vertical cutting to lateral widening and deposition.",
                    keyPoints = listOf(
                        "Processes of river erosion: Hydraulic action (sheer force of water), Abrasion/Corrasion (rock load grinding bed/banks), Attrition (pebbles colliding and rounding), Solution/Corrosion (dissolving soluble minerals).",
                        "Upper (Youthful) stage: steep gradient, rapid flow, vertical erosion creates V-shaped valleys, interlocking spurs, potholes, rapids, gorges, and Waterfalls/Plunge pools where a hard resistant rock band overlies softer rock (e.g., Murchison Falls on Victoria Nile, Sipi Falls on Mt. Elgon).",
                        "Middle (Mature) stage: gentler gradient, lateral erosion undercuts outer concave meander banks (river cliffs) while depositing sand/gravel on inner convex point bars (slip-off slopes).",
                        "Lower (Old) stage: sluggish river deposits silt forming wide floodplains, raised natural levees, braided channels, OX-BOW LAKES (when a flood cuts across a tight meander neck and silt seals the abandoned loop, e.g., along River Semliki/Kafu), and deltas."
                    ),
                    ugandaContext = "At Murchison Falls (Kabalega Falls), the Victoria Nile plunges 43 m through a 7-metre gorge cut across resistant faulted rock.",
                    workedExample = "How a Waterfall Forms & Retreats (4-Step UCE Diagram Explanation):\n1. River flows over a horizontal/tilted layer of hard resistant rock above softer rock.\n2. Water erodes the underlying softer rock faster by hydraulic action & abrasion, forming a deep plunge pool.\n3. Overhanging hard rock loses support and collapses.\n4. Repeating this process causes the waterfall to retreat upstream, carving a steep-sided gorge (like below Murchison Falls)."
                ),
                SummarySection(
                    heading = "Drainage Patterns & Sustainable Wetland Management",
                    overview = "Slope and underlying geology determine river network geometry, while wetlands covering ~11–13% of Uganda act as vital ecological sponges.",
                    keyPoints = listOf(
                        "Drainage Patterns: Dendritic (tree-like tributaries joining at acute angles on uniform plateau rock, e.g., R. Katonga/Kafu), Radial (flowing outward off volcanic cones like Mt. Elgon — Sipi, Manafwa, Bukwa), Trellis (rectangular joints in faulted ridges), Centripetal (flowing inward into a basin like Lake Victoria/Kyoga), Parallel (down steep rift escarpments).",
                        "Ecosystem functions of Uganda's wetlands (Nakivubo, Lubigi, Nabajjuzi, Kyoga papyrus swamps): flood absorption, groundwater recharge, sediment/sewage bio-filtration before water enters Lake Victoria, fish breeding (mudfish/lungfish), and sustainable papyrus crafts.",
                        "Pressures: illegal sand mining, wetland-edge brick kilns, industrial effluent, rice-paddy drainage in Eastern Uganda (Doho/Kibimba), and urban housing.",
                        "Conservation under NEMA & Wetland Management Department: enforcing the 30–100 m river/lake buffer zone, Mandatory Environmental Impact Assessments (EIAs), evicting illegal encroachers, and restoring degraded swamps."
                    ),
                    ugandaContext = "Kampala's Nakivubo and Lubigi wetlands filter urban stormwater before it reaches Murchison Bay—saving NWSC millions in water treatment costs.",
                    workedExample = "Drainage Pattern Matching:\n• Mt. Elgon summit → Streams radiate in 360° → Radial.\n• Central Uganda uniform granite plateau → Branching twigs → Dendritic.\n• Lake Victoria saucer basin → Kagera, Nzoia, Katonga converge inward → Centripetal."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Abrasion (Corrasion)", "Mechanical wearing away of a river's bed and banks by sand, pebbles, and boulders carried in the current."),
                KeyTerm("Ox-Bow Lake", "Crescent lake left behind when floodwaters cut straight across a narrow meander neck and seal the old loop."),
                KeyTerm("Radial Drainage", "Drainage pattern where rivers radiate outward like wheel spokes from a central highland cone such as Mt. Elgon."),
                KeyTerm("NEMA & EIA", "National Environment Management Authority and Environmental Impact Assessment required before major projects near wetlands.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s2_t1_q1",
                    scenario = "During a Geography excursion along the lower River Semliki in Bundibugyo, students notice wide muddy plains with crescent-shaped standing pools separated from the main curving channel by low banks of deposited sand.",
                    question = "Which geomorphic process formed those crescent-shaped standing pools?",
                    options = listOf(
                        "Volcanic explosion craters",
                        "Lateral erosion narrowed a meander neck until floodwaters cut straight through and deposited silt sealing off an ox-bow lake",
                        "Vertical glacial plucking on a mountain",
                        "Crustal downwarping of Precambrian rocks"
                    ),
                    correctIndex = 1,
                    explanation = "Mature/old rivers erode outer meander banks until the neck breaks during floods, cutting off curved ox-bow lakes."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q2",
                    scenario = "On a 1:50,000 drainage sketch around Mount Elgon, streams flow outward in every direction—Sipi northwest toward Lake Kyoga, Manafwa southwest, and Suam northeast toward Turkana.",
                    question = "Which drainage pattern is illustrated around Mount Elgon?",
                    options = listOf("Trellis", "Radial", "Centripetal", "Dendritic"),
                    correctIndex = 1,
                    explanation = "Rivers flowing outward down all sides of a conical volcanic mountain form a radial drainage pattern."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q3",
                    scenario = "At Sipi Falls in Kapchorwa, learners observe dark resistant volcanic rock forming a ledge above rapidly crumbling softer rock below, where swirling boulders have carved a deep basin at the base of the falls.",
                    question = "Which river feature and dominant erosive process created the deep basin beneath the waterfall?",
                    options = listOf(
                        "Point bar created by deposition",
                        "Plunge pool carved by hydraulic action and abrasion of swirling pebbles",
                        "Levee created by wind",
                        "Delta formed in calm ocean water"
                    ),
                    correctIndex = 1,
                    explanation = "Falling water and churning boulders grind out a plunge pool via hydraulic action and abrasion, undermining the hard rock ledge."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q4",
                    scenario = "A private developer begins dumping murram soil into Kampala's Lubigi Wetland to build a petrol station and warehouse without consulting environmental authorities.",
                    question = "What immediate ecological consequence and legal failure make this project illegal?",
                    options = listOf(
                        "Wetlands increase desert storms; violates URSB rules",
                        "Destroys natural flood absorption and sewage filtration, worsening Kampala floods; violates NEMA buffer-zone and EIA regulations",
                        "Creates too much hydroelectric power",
                        "Violates the 1900 Buganda Mailo clause"
                    ),
                    correctIndex = 1,
                    explanation = "Infilling wetlands destroys Kampala's flood buffer and natural water filter; under the National Environment Act, projects require NEMA EIA clearance."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q5",
                    scenario = "Examining an atlas map of East Africa, S2 students trace rivers Kagera (from west), Mara and Nzoia (from east), and Katonga converging from multiple sides into one broad central basin.",
                    question = "What type of drainage pattern do rivers flowing inward into Lake Victoria demonstrate?",
                    options = listOf("Radial", "Centripetal", "Braided", "Annular"),
                    correctIndex = 1,
                    explanation = "Rivers flowing inward from surrounding higher rim lands into a central depression form centripetal drainage."
                )
            )
        ),
        StudyTopic(
            id = "geo_s2_t2",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Agriculture, Livestock & Forestry in Uganda and East Africa",
            competency = "Compare subsistence, commercial, and plantation farming in Uganda, evaluate dairy/pastoral modernization, and promote sustainable forestry.",
            textbookSource = "NCDC Geography Learner's Book 2 (Ch. 3–5); Uganda Bureau of Statistics (UBOS) Agricultural Census; NFA Forestry Guidelines",
            summarySections = listOf(
                SummarySection(
                    heading = "Crop Systems, Plantations & Cattle Corridor Modernization",
                    overview = "Agriculture sustains ~68% of Ugandan households across diverse agro-ecological zones—ranging from banana-coffee systems to semi-arid pastoral ranches.",
                    keyPoints = listOf(
                        "Perennial Cash Crops: Robusta coffee (warm humid 1,000–1,400 m Lake Victoria crescent — Mukono, Masaka, Luwero), Arabica coffee (cool fertile 1,300–2,200 m volcanic highlands — Bugisu, Sebei, Rwenzori, Nebbi), Tea (acidic well-drained slopes — Kabarole, Bushenyi, Hoima), Sugarcane plantations & outgrowers (Kakira-Madhvani, Lugazi-Mehta, Kinyara-Masindi).",
                        "Annual & Food Crops: Maize, beans, cassava, sweet potatoes, simsim (northern Uganda), Irish potatoes (Kabale/Kisoro), and irrigated rice (Doho, Olweny, Mubuku).",
                        "Uganda's Cattle Corridor (stretching SW–NE from Isingiro, Kiruhura, Mbarara, Sembabule, Nakasongola to Karamoja): transitioning from open communal grazing toward paddocked ranches, crossbred Friesian/Ankole dairy cows, zero-grazing stalls, silage fodder, valley tanks, and milk-cooling centers.",
                        "Persistent farming challenges & solutions: rain-fed vulnerability → solar micro-irrigation; post-harvest aflatoxin/weevil loss → hermetic bags & silos; price swings → cooperative value addition & crop insurance."
                    ),
                    ugandaContext = "Mbarara and Kiruhura form Uganda's 'Milk Shed', feeding modern UHT/powdered milk factories supplying the entire EAC market.",
                    workedExample = "Robusta vs Arabica Coffee Comparison (UCE Favorite):\n• Robusta: Native to Lake Victoria basin; thrives 1,000–1,400 m, 22–26°C, heavier/hardier yield, lower acidity.\n• Arabica: Highland volcanic slopes (Mt. Elgon/Rwenzori); thrives 1,400–2,200 m, 15–22°C, aromatic premium export bean."
                ),
                SummarySection(
                    heading = "Forestry, Deforestation & Sustainable Agroforestry",
                    overview = "Uganda's tropical high forests (Mabira, Budongo, Bugoma, Kibale, Bwindi), montane bamboo forests, and savanna woodlands regulate rainfall, protect soil, and anchor ecotourism.",
                    keyPoints = listOf(
                        "Forestry Values: timber & poles (commercial pine/eucalyptus plantations), watershed protection (preventing siltation of rivers/dams), biodiversity habitats (chimpanzees in Kibale/Budongo, mountain gorillas in Bwindi), and carbon storage.",
                        "Causes of rapid deforestation: high reliance on firewood/charcoal (>85% household cooking energy), illegal logging, sugarcane/settlement encroachment on central forest reserves, and wildfires.",
                        "Agroforestry practices: intercropping nitrogen-fixing or fast-growing multipurpose trees (Calliandra, Sesbania, Grevillea robusta, Markhamia, fruit trees) along farm contours to supply fodder, stakes for climbing beans/bananas, firewood, and shade.",
                        "Institutional conservation: National Forestry Authority (NFA) boundary re-demarcation, collaborative forest management (CFM) with adjacent villages, efficient institutional rocket stoves in schools, and tree-planting campaigns (e.g., Running Out of Trees)."
                    ),
                    ugandaContext = "Budongo (Masindi) and Mabira (Buikwe) face constant conservation pressure, making community woodlots and clean cookstoves urgent priorities.",
                    workedExample = "Agroforestry Problem–Solution Analysis:\n• Problem in Kigezi highlands: Heavy rain washes topsoil off steep bean plots + acute firewood shortage.\n• Solution: Plant Calliandra & Grevillea strips along contour bunds → Roots anchor soil terraces, leaves enrich mulch/goat fodder, pruned branches yield clean household firewood."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Cattle Corridor", "Semi-arid diagonal belt running from southwest Uganda through central rangelands to Karamoja."),
                KeyTerm("Zero Grazing", "Intensive dairy system confining cattle in sheltered stalls and feeding chopped fodder like Napier grass and Calliandra."),
                KeyTerm("Outgrower Scheme", "Partnership where smallholder farmers grow crops like sugarcane or tea sold under contract to a central processing estate."),
                KeyTerm("Agroforestry", "Intentional integration of multipurpose trees with crops or livestock on the same plot of farmland.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s2_t2_q1",
                    scenario = "A farming cooperative in Bududa (1,850 m above sea level on Mt. Elgon) wants to expand export tree-crop production on deep, cool, well-drained volcanic slopes.",
                    question = "Which cash crop is ecologically best suited to Bududa's altitude and climate?",
                    options = listOf("Robusta coffee", "Arabica coffee", "Sisal", "Oil palm"),
                    correctIndex = 1,
                    explanation = "Arabica coffee thrives at high altitudes (1,400–2,200 m) with cool temperatures and rich volcanic soils like Mt. Elgon."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q2",
                    scenario = "Smallholder farmers living around Kakira in Jinja District plant two hectares of sugarcane on their own family plots, receiving improved seed canes, tractor ploughing on credit, and guaranteed truck transport to the central factory.",
                    question = "Which commercial agricultural model are these Jinja smallholders participating in?",
                    options = listOf("Shifting cultivation", "Nucleus estate and outgrower scheme", "Nomadic pastoralism", "Hydroponics"),
                    correctIndex = 1,
                    explanation = "Outgrower schemes link independent smallholder growers with a core nucleus processing estate (like Kakira or Kinyara)."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q3",
                    scenario = "In Kiruhura District, herders who once walked cattle 40 km daily during dry seasons now divide land into fenced paddocks, excavate rainwater valley tanks, plant Bracharia grass, and deliver chilled milk every morning to a cooperative cooler.",
                    question = "How has this modernization transformed Uganda's Cattle Corridor?",
                    options = listOf(
                        "It lowered daily milk output per cow",
                        "It reduced overgrazing and tick-borne disease while raising steady dairy incomes and soil cover",
                        "It ended all dairy processing",
                        "It forced cattle out of Mbarara"
                    ),
                    correctIndex = 1,
                    explanation = "Paddocking, water harvesting, pasture improvement, and cooling chains turned traditional herding into productive commercial dairy farming."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q4",
                    scenario = "A secondary school in Wakiso cuts down three truckloads of indigenous forest firewood weekly to cook posho and beans for 900 boarding students, worrying local environmental clubs.",
                    question = "Which pair of practical interventions most effectively lowers the school's deforestation footprint?",
                    options = listOf(
                        "Cooking outdoors over open three-stone fires",
                        "Installing institutional energy-saving rocket/briquette stoves and establishing a school eucalyptus/Calliandra woodlot",
                        "Buying timber from Mabira Forest",
                        "Draining nearby swamps for charcoal"
                    ),
                    correctIndex = 1,
                    explanation = "Energy-efficient institutional stoves cut firewood consumption by 50–70%, while planted woodlots stop harvesting natural forests."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q5",
                    scenario = "Farmers on steep Kabale hillsides suffer sheet erosion washing fertilizer downhill while also lacking stakes for climbing beans and fodder for stall-fed dairy goats.",
                    question = "Which single integrated farming practice solves all three challenges simultaneously?",
                    options = listOf(
                        "Burning crop residues before rain",
                        "Planting agroforestry hedgerows (e.g., Calliandra/Grevillea) along contour bunds",
                        "Ploughing straight up and down the steepest slope",
                        "Applying double chemical herbicide"
                    ),
                    correctIndex = 1,
                    explanation = "Contour agroforestry strips trap eroding soil, yield protein-rich goat fodder, and provide strong bean stakes/firewood."
                )
            )
        ),
        StudyTopic(
            id = "geo_s2_t3",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "East African Geography: Climate, Vegetation & Population",
            competency = "Analyze vegetation zones across East Africa, interpret population pyramids, and evaluate causes and effects of urbanization.",
            textbookSource = "NCDC Geography Learner's Book 2 (Ch. 6–8); UBOS National Population & Housing Census Data; East African Regional Geography",
            summarySections = listOf(
                SummarySection(
                    heading = "East African Vegetation Belts & Population Distribution",
                    overview = "Rainfall, altitude, and soils divide East Africa into distinct natural biomes, while fertility, water, security, and jobs govern where people cluster.",
                    keyPoints = listOf(
                        "East African Vegetation Zones: Equatorial Rainforest (multi-layered evergreen canopy, mahogany/mvule, >1,500 mm rain — Mabira, Congo border); Tropical Savanna Woodland/Grassland (Miombo in Tanzania, Acacia-elephant grass in Queen Elizabeth/Kidepo); Semi-Desert Scrub (Karamoja, Turkana, Chalbi <500 mm); Mangrove Forests (brackish tidal estuaries — Mombasa, Lamu, Rufiji); Montane Zonation (rainforest → bamboo → heath/moorland → bare rock/glaciers above 4,500 m).",
                        "High Population Density zones (>300 people/km²): Lake Victoria crescent (Kampala, Wakiso, Mukono, Jinja), Kigezi (Kabale/Kisoro), Mt. Elgon/Bugisu, Kenyan Central Highlands, and Kilimanjaro slopes—driven by volcanic/alluvial soils, bimodal rain, and commercial hubs.",
                        "Sparse Population Density zones (<40 people/km²): Karamoja, Northeast Kenya (Turkana/Marsabit), and tsetse-infested Miombo belts in central/southern Tanzania.",
                        "Uganda's Population Pyramid: broad base (over 45% below age 15) and tapering apex → high Total Fertility Rate (~4.5–5), high Youth Dependency Ratio, requiring massive investment in UPE/USE, technical colleges, maternal health, and job creation to unlock a 'Demographic Dividend'."
                    ),
                    ugandaContext = "Wakiso and Kampala hold Uganda's highest urban population concentration, while Kabale's dense rural slopes face acute plot fragmentation.",
                    workedExample = "Population Density & Dependency Calculation (UBOS Style):\n• District A has 420,000 people living on 1,200 km² → Density = 420,000 ÷ 1,200 = 350 persons/km² (densely populated).\n• Age breakdown: 190,000 under age 15; 210,000 aged 15–64; 20,000 aged 65+.\n• Dependency Ratio = ((190,000 + 20,000) ÷ 210,000) × 100 = 100 dependents per 100 working-age adults!"
                ),
                SummarySection(
                    heading = "Rural–Urban Migration, Primate Cities & Regional Cities",
                    overview = "Rapid rural-to-urban migration has propelled Kampala, Nairobi, and Dar es Salaam into sprawling metropolises, prompting Uganda to elevate regional secondary cities.",
                    keyPoints = listOf(
                        "Push Factors (rural): land fragmentation (Kigezi/Bugisu), low farm-gate earnings, seasonal drought, limited secondary schools/specialist clinics.",
                        "Pull Factors (urban): factory/service employment, universities, referral hospitals, reliable grid power, modern entertainment.",
                        "Urbanization Problems: unplanned slums (Katanga, Kisenyi, Bwaise, Kibera), peak-hour traffic congestion, solid waste/plastic clogging drainage channels, wetland flooding, and youth underemployment.",
                        "Sustainable Urban Solutions: upgrading regional cities (Gulu, Mbarara, Mbale, Jinja, Arua, Lira, Fort Portal, Hoima, Soroti, Masaka) with industrial parks, planned low-cost housing, strict physical planning, and mass rapid transit."
                    ),
                    ugandaContext = "Creating 10 new regional cities across Uganda aims to keep talented youths working closer to home instead of crowding Kampala.",
                    workedExample = "Solving Kampala Traffic & Slum Floods:\n• Cause: Unplanned wetland construction blocks runoff + single-occupancy boda/taxi commuters converge on CBD.\n• Integrated Solutions: Restore Nakivubo/Lubigi drainage channels, enforce KCCA building permits, introduce dedicated Bus Rapid Transit (BRT) lanes, and expand regional industrial cities."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Population Density", "Average number of inhabitants per square kilometre (Total Population ÷ Total Land Area)."),
                KeyTerm("Dependency Ratio", "Ratio of dependents (ages 0–14 plus 65+) to the economically active population (15–64)."),
                KeyTerm("Demographic Dividend", "Accelerated economic growth when fertility declines and a large educated working-age youth bulge enters productive employment."),
                KeyTerm("Montane Zonation", "Vertical belts of changing vegetation up a high mountain (forest → bamboo → moorland → snow/rock) caused by cooling altitude.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s2_t3_q1",
                    scenario = "Demographers present a bar-graph pyramid for a Ugandan district: the bottom three bars (ages 0–14) stretch very wide on both male and female sides, while bars above age 60 shrink sharply to a thin point.",
                    question = "Which immediate planning challenge must the District Council prioritize based on this pyramid?",
                    options = listOf(
                        "Closing primary schools due to lack of children",
                        "High dependency burden requiring rapid expansion of primary/secondary classrooms, immunization clinics, and future youth vocational jobs",
                        "Shortage of young labor for decades",
                        "Empty maternity wards"
                    ),
                    correctIndex = 1,
                    explanation = "A wide-based pyramid reflects high birth rates and a large dependent youth population demanding education, healthcare, and job creation."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q2",
                    scenario = "Hikers ascending Mount Elgon from Bududa (1,200 m) to Wagagai Peak (4,321 m) pass first through banana gardens and dense tropical trees, then tall hollow bamboo thickets, then giant lobelia/heather moorland, and finally bare frost-shattered rock.",
                    question = "What causes these distinct horizontal bands of vegetation up the mountain?",
                    options = listOf(
                        "Changes in longitude",
                        "Decrease in temperature and changes in rainfall/wind exposure with increasing altitude (montane zonation)",
                        "Saltwater tides from the Indian Ocean",
                        "Human charcoal burning only"
                    ),
                    correctIndex = 1,
                    explanation = "As altitude rises, temperature drops (~6.5°C/1,000 m), creating successive montane ecological zones."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q3",
                    scenario = "Young people from Kisoro and Mbale leave family plots that have been subdivided among six siblings until each plot is barely half an acre, moving to Wakiso District hoping to find factory or boda-boda income.",
                    question = "In migration geography, how is the shrinking family plot in Kisoro/Mbale classified?",
                    options = listOf(
                        "An urban pull factor",
                        "A rural push factor (land fragmentation forcing out-migration)",
                        "A demographic dividend",
                        "Counter-urbanization"
                    ),
                    correctIndex = 1,
                    explanation = "Land scarcity and sub-division push rural youths to leave home villages in search of non-farm wages in towns."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q4",
                    scenario = "Data for two Ugandan districts shows: District X covers 2,500 km² with 1,000,000 residents around Lake Victoria; District Y covers 4,000 km² in semi-arid northeast with 160,000 residents.",
                    question = "How do their population densities compare mathematically?",
                    options = listOf(
                        "District X = 40/km², District Y = 400/km²",
                        "District X = 400 persons/km², District Y = 40 persons/km²",
                        "Both have 100 persons/km²",
                        "District X = 250 persons/km², District Y = 80 persons/km²"
                    ),
                    correctIndex = 1,
                    explanation = "Density = Population ÷ Area. District X: 1,000,000 ÷ 2,500 = 400/km². District Y: 160,000 ÷ 4,000 = 40/km²."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q5",
                    scenario = "Every rainy season, unplanned neighborhoods built over former drainage wetlands in Kampala flood after two hours of downpour, trapping commuters and contaminating shallow wells.",
                    question = "Which sustainable urban policy addresses both this flooding and over-concentration in Kampala?",
                    options = listOf(
                        "Paving over the remaining wetlands completely",
                        "Strict physical planning, restoring urban wetland channels, and investing in regional cities like Mbarara, Gulu, and Mbale",
                        "Banning all buses in Kampala",
                        "Allowing unregulated factories in swamps"
                    ),
                    correctIndex = 1,
                    explanation = "Enforcing wetland zoning, expanding storm drains, and decentralizing jobs to regional cities ease urban flood and overcrowding risks."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "geo_s3_t1",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Mining, Energy, Industrialization & Tourism in East Africa",
            competency = "Assess sustainable extraction of minerals and petroleum, compare renewable vs non-renewable energy, and analyze industrial and tourism growth.",
            textbookSource = "NCDC Geography Learner's Book 3 (Ch. 1–4); Petroleum Authority of Uganda (PAU) Briefs; UWA Conservation Guidelines",
            summarySections = listOf(
                SummarySection(
                    heading = "Minerals, Albertine Petroleum & Clean Energy Mix",
                    overview = "East Africa balances mineral/hydrocarbon wealth with renewable power generation while trying to avoid environmental degradation.",
                    keyPoints = listOf(
                        "Key East African Minerals: Tororo/Hima limestone (cement), Sukulu Hills phosphates (fertilizers), Kilembe copper/cobalt tailings, Karamoja gold/marble, Buhweju/Mubende alluvial gold, Kenya's Lake Magadi soda ash (trona), Tanzania's Mwadui diamonds and Geita gold.",
                        "Albertine Graben Oil & Gas (Lake Albert — Tilenga in Buliisa/Nwoya, Kingfisher in Kikuube, Kabalega Industrial Park Refinery & heated EACOP pipeline to Tanga): governed by National Oil & Gas Policy, Local Content rules, and NEMA/PAU spill-prevention safeguards.",
                        "Renewable Energy Dominance: Uganda generates >85% electricity from hydropower along the Nile (Karuma 600 MW, Isimba 183 MW, Bujagali 250 MW, Kiira 200 MW, Nalubaale 180 MW), plus solar PV (Soroti, Tororo, Kabulasoke) and Kakira bagasse cogeneration; Kenya leads Africa in Rift Valley geothermal (Olkaria) and wind (Lake Turkana).",
                        "Mining Hazards & Reclamation: open-cast pits leave stagnant mosquito-breeding pools, heavy-metal runoff (mercury/cyanide in artisanal gold), and dust—requiring mine backfilling, tailings ponds, mercury-free sluicing, and afforestation."
                    ),
                    ugandaContext = "Tororo Cement and Hima Cement rely on local limestone quarries, while Karuma and Isimba dams expanded Uganda's clean electricity capacity.",
                    workedExample = "Hydropower Plant Siting Factors (Nile River):\n• Hard impervious basement rock (Owen Falls / Karuma) to anchor dam foundations.\n• Steep river gradient / rapids for high hydraulic head.\n• High reliable water discharge from Lake Victoria natural reservoir.\n• Proximity to high-voltage transmission grid & industrial corridors."
                ),
                SummarySection(
                    heading = "Industrialization & Community-Centered Ecotourism",
                    overview = "Industrial parks add value to Ugandan farm and mineral resources, while wildlife and cultural tourism generate vital foreign exchange.",
                    keyPoints = listOf(
                        "Industrial Parks (Namanve, Jinja, Mbale, Kapeeka, Soroti): manufacture steel/iron bars, cement, plastics, pharmaceuticals, edible oils, textiles, and Kiira electric vehicles—located near power lines, highways/railways, flat industrial land, and urban consumer markets.",
                        "Industrial challenges: high power tariffs, imported machinery costs, competition from cheap imports, and effluent discharge into Lake Victoria—mitigated by Namanve effluent treatment plants and UNBS standards.",
                        "Uganda's Tourism Assets: mountain gorillas (Bwindi & Mgahinga — >50% of world population), chimpanzees (Kibale), Big Five savannas (Murchison Falls, Queen Elizabeth, Kidepo Valley), Rwenzori alpine trekking, and Source of the Nile rafting.",
                        "Human–Wildlife Conflict & Solutions: crop-raiding elephants/baboons near park boundaries are countered by UWA's 20% gate-fee revenue sharing with parishes, deep elephant trenches, Mauritius thorn hedges, and chili-grease/beehive fences."
                    ),
                    ugandaContext = "Bwindi communities receive 20% of gorilla/park entrance revenue to fund local classrooms, health centres, and bridges—turning poachers into conservation partners.",
                    workedExample = "Solving Human–Wildlife Conflict Around Queen Elizabeth NP:\n• Issue: Elephants raid maize gardens in Rubirizi/Kasese, angering villagers.\n• Integrated UCE Solution: Dig barrier trenches + place beehive fences (elephants fear bees + farmers harvest honey!) + share 20% UWA park revenue with parish councils."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Albertine Graben", "Rift basin along Lake Albert holding Uganda's commercial crude oil and natural gas reserves."),
                KeyTerm("Geothermal Energy", "Renewable electricity generated using natural underground volcanic steam, prominent in Kenya's Olkaria Rift."),
                KeyTerm("Bagasse Cogeneration", "Generating electricity and steam heat by burning crushed sugarcane fiber residue (as at Kakira Sugar)."),
                KeyTerm("Revenue Sharing (20%)", "Uganda Wildlife Authority policy returning 20% of park entry fees to bordering communities for local development.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s3_t1_q1",
                    scenario = "Artisanal miners in Mubende clear hillside vegetation, dig deep open pits near a seasonal stream, and use liquid mercury to separate fine gold dust from river silt before abandoning the flooded pits.",
                    question = "Which pair of environmental hazards and sustainable remedies applies to this mining site?",
                    options = listOf(
                        "Excess glacier formation; remedy by burning coal",
                        "Stream mercury poisoning, siltation, and malaria-breeding pits; remedy via mercury-free gravity sluices, backfilling pits, and tree planting",
                        "Ozone depletion; remedy by deeper open pits",
                        "Soil salinization; remedy by draining Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "Artisanal mercury pollutes water food chains and open pits breed mosquitoes; gravity concentration, backfilling, and revegetation restore land safely."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q2",
                    scenario = "An energy investor comparing East African power generation notes that Uganda relies mostly on Nile River cascades (including 600 MW Karuma), while Kenya produces nearly half its grid power from superheated steam wells near Naivasha.",
                    question = "Which two renewable energy sources do these countries rely on respectively?",
                    options = listOf(
                        "Tidal power in Uganda and coal in Kenya",
                        "Hydropower in Uganda and geothermal energy in Kenya's Rift Valley (Olkaria)",
                        "Nuclear fission in Uganda and peat in Kenya",
                        "Diesel generators in both"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda harnesses the Nile's flow (Karuma, Isimba, Bujagali), while Kenya exploits tectonic Rift Valley steam at Olkaria."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q3",
                    scenario = "A beverage and food-processing firm evaluates whether to build its new bottling factory inside Kampala-Namanve Industrial Park or in a remote valley 80 km from any tarmac road or three-phase power line.",
                    question = "Which combination of industrial location factors favors Namanve Industrial Park?",
                    options = listOf(
                        "Snowfall, steep slopes, and absence of workers",
                        "Three-phase grid power, Kampala consumer market, paved Mombasa highway/rail access, and serviced industrial plots",
                        "Strict ban on transport trucks",
                        "Deep open-cast copper mines"
                    ),
                    correctIndex = 1,
                    explanation = "Reliable power, transport corridors, flat serviced land, and market proximity minimize factory operating costs."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q4",
                    scenario = "Villagers bordering Bwindi Impenetrable National Park complain that forest elephants destroy their banana gardens at night, tempting some youths to assist illegal snares.",
                    question = "Which sustainable conservation strategy gives local residents both crop protection and economic benefits from wildlife?",
                    options = listOf(
                        "Clearing Bwindi forest completely",
                        "Building elephant trenches/beehive fences alongside UWA's 20% park-fee revenue sharing for parish schools and clinics",
                        "Arresting all farmers in Kanungu",
                        "Exporting all mountain gorillas overseas"
                    ),
                    correctIndex = 1,
                    explanation = "Physical deterrents (trenches/beehives) protect crops while revenue sharing gives communities tangible returns from ecotourism."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q5",
                    scenario = "Drilling rigs operate in Buliisa District near Murchison Falls National Park's delta wetlands to extract waxy crude oil that requires heating to stay fluid during long-distance pipeline transport.",
                    question = "Why do PAU and NEMA mandate strict zero-discharge waste pits, wildlife buffer zones, and heated pipeline monitoring here?",
                    options = listOf(
                        "To stop all tourism in Uganda",
                        "To prevent toxic crude spills from contaminating Lake Albert fisheries and sensitive wildlife habitats",
                        "To freeze crude oil solid inside pipes",
                        "To replace Nile hydropower immediately"
                    ),
                    correctIndex = 1,
                    explanation = "Because the Albertine Graben holds both fisheries and biodiversity hotspots, strict spill containment and monitoring are essential."
                )
            )
        ),
        StudyTopic(
            id = "geo_s3_t2",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Transport, Trade & Regional Development (Rhine & Rest of Africa)",
            competency = "Compare road, rail, water, and air transport in East Africa and draw lessons from the Rhine waterway and African river basins.",
            textbookSource = "NCDC Geography Learner's Book 3 (Ch. 5–6); EAC Transport & Corridor Reports; Macmillan Geography of Europe & Africa",
            summarySections = listOf(
                SummarySection(
                    heading = "East African Transport Corridors & Mode Selection",
                    overview = "As a landlocked country ~1,100 km from the Indian Ocean, Uganda relies on integrated road, railway, inland ferry, pipeline, and air links to lower import/export costs.",
                    keyPoints = listOf(
                        "Two Sea Corridors: Northern Corridor (Mombasa → Nairobi → Malaba/Busia → Jinja → Kampala → Kigali/Juba) carrying ~90% of Uganda's overseas trade; Central Corridor (Dar es Salaam → Dodoma/Isaka → Mwanza/Mutukula → Uganda via wagon ferries or road).",
                        "Mode Trade-offs: Roads (flexible door-to-door, high maintenance cost under overloaded trucks); Railways / planned Standard Gauge Railway (best for heavy bulk cargo—cement, fuel, clinker, containers—lowest cost per tonne-km); Inland Lake Ferries (Port Bell, Jinja, Bukakata linking Kisumu & Mwanza); Air freight (Entebbe International Airport for perishable fresh cut flowers, Nile perch fillets, pharmaceuticals, tourism).",
                        "Natural barriers to East African rivers/lakes: waterfalls & rapids (Murchison, Owen, Bujagali), floating papyrus/water hyacinth mats, seasonal low levels, and fluctuating Lake Victoria depth.",
                        "ICT & Pipelines: Kenya–Uganda Eldoret/Kisumu fuel pipeline saves roads from heavy fuel tankers; digital cargo tracking cuts border transit delays."
                    ),
                    ugandaContext = "Upgrading the Tororo–Kampala meter-gauge railway and Lake Victoria MV Kaawa/MV Pamba wagon ferries reduces container transport costs from Mombasa.",
                    workedExample = "Transport Mode Selection Matrix (UCE Decision Task):\n• 2,000 tonnes of clinker from Mombasa to Tororo → Railway (cheapest per tonne for non-perishable bulk).\n• 5 tonnes of fresh roses from Entebbe farms to Amsterdam → Air freight via Entebbe (avoids spoilage within 12 hours).\n• Retail groceries from Kampala to rural village shops → Road lorry/pickup (door-to-door flexibility)."
                ),
                SummarySection(
                    heading = "Comparative Case Study: The Rhine Waterway & Nile Basin",
                    overview = "Europe's Rhine River (~1,320 km from the Swiss Alps through Germany and France to Rotterdam/North Sea) provides a benchmark for turning inland waterways into industrial arteries.",
                    keyPoints = listOf(
                        "Why the Rhine succeeds: navigable deep ice-free channel, Mannheim–Basel canalization/dredging, electrified industrial Ruhr/Basel hinterlands, automated container barges pushing 4–6 lighters, and seamless integration with rail/Autobahn highways at Rotterdam (Europort).",
                        "International cooperation: the 1868 Mannheim Convention guarantees toll-free peaceful navigation for all Rhine riparian nations—making landlocked Switzerland's Basel port thrive.",
                        "Comparing Nile & Congo Rivers with the Rhine: the Nile faces Sudd swamps in South Sudan and Murchison/Fola rapids, limiting continuous ocean-to-Victoria navigation without locks/canals.",
                        "Shared water diplomacy: the 10-nation Nile Basin Initiative (NBI, headquartered in Entebbe) promotes equitable cooperative sharing of Nile waters for hydropower, irrigation, and lake transport rather than upstream–downstream conflict."
                    ),
                    ugandaContext = "Entebbe hosts the Nile Basin Initiative Secretariat, coordinating cooperative river planning from Lake Victoria down to Cairo.",
                    workedExample = "Rhine vs Nile Navigation Comparison:\n• Rhine: Gentle lower gradient, dredged deep channels, 1868 free-navigation treaty, linked to giant Rotterdam seaport.\n• Nile: Interrupted by cataracts/waterfalls (Murchison, Khartoum–Aswan) & Sudd papyrus swamps, mostly navigable in isolated reaches (e.g., Lake Albert, Lake Victoria)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Northern Corridor", "Primary transport artery linking Uganda, Rwanda, and South Sudan to Mombasa seaport via Kenya."),
                KeyTerm("Containerization / Multimodal", "Packing cargo in standardized steel containers easily transferred between ships, trains, barges, and trucks."),
                KeyTerm("Rotterdam Europort", "Europe's largest seaport at the Rhine-Meuse delta serving landlocked Switzerland and industrial Germany."),
                KeyTerm("Nile Basin Initiative", "Intergovernmental partnership headquartered in Entebbe promoting cooperative management of shared Nile waters.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s3_t2_q1",
                    scenario = "A Ugandan horticulture company in Wakiso harvests 4 tonnes of fresh roses at dawn that must reach flower auctions in the Netherlands within 24 hours before petals wilt.",
                    question = "Which transport mode and terminal in Uganda must the company use?",
                    options = listOf(
                        "Lake Victoria barge via Port Bell",
                        "Cold-chain refrigerated truck to Entebbe International Airport for air freight",
                        "Meter-gauge cargo train via Malaba",
                        "River Nile wooden canoe"
                    ),
                    correctIndex = 1,
                    explanation = "Perishable, high-value exports like fresh flowers and chilled fish fillets depend on rapid air transport through Entebbe Airport."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q2",
                    scenario = "Heavy overloaded fuel tankers and 40-tonne clinker lorries crack asphalt roads along the Malaba–Jinja–Kampala highway, costing UNRA billions in annual repairs and causing long traffic jams.",
                    question = "Which transport shift offers the most economical long-term solution for bulk non-perishable cargo?",
                    options = listOf(
                        "Using smaller motorcycles for cement",
                        "Shifting bulk fuel and containers onto modernized railway/SGR lines and Lake Victoria wagon ferries",
                        "Closing Mombasa port",
                        "Shipping cement by helicopter"
                    ),
                    correctIndex = 1,
                    explanation = "Rail and lake wagon ferries haul heavy bulk goods at far lower cost per tonne-kilometre while sparing national highways."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q3",
                    scenario = "Landlocked Switzerland exports precision chemicals and machinery via barges loaded at Basel Port that travel unhindered through France, Germany, and the Netherlands straight to ocean ships at Rotterdam.",
                    question = "Which key lesson from the Rhine Waterway can Uganda and EAC neighbors apply to Lake Victoria and cross-border rail?",
                    options = listOf(
                        "Charging high transit blockades at every border",
                        "Multi-country treaty cooperation (like the Mannheim Convention), dredged ports, and seamless barge-rail-road transfers",
                        "Building waterfalls across rivers",
                        "Banning containerized cargo"
                    ),
                    correctIndex = 1,
                    explanation = "Cooperative treaties, mechanized container ports, and multimodal integration let landlocked Switzerland compete globally."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q4",
                    scenario = "Explorers trying to sail a single cargo vessel uninterrupted from Lake Victoria all the way to the Mediterranean Sea encounter impassable rocky gorges near Masindi/Pakwach and vast tangled papyrus channels in South Sudan.",
                    question = "Which physical obstacles prevent continuous ocean-to-source navigation along the Nile unlike the Rhine?",
                    options = listOf(
                        "Frozen winter sea ice",
                        "Waterfalls/rapids (Owen, Bujagali, Murchison, cataracts) and dense Sudd swamp vegetation",
                        "Absence of water in Lake Victoria",
                        "Coral reefs inside Lake Kyoga"
                    ),
                    correctIndex = 1,
                    explanation = "Steep falls/cataracts and the marshy Sudd block continuous long-distance shipping along the Nile."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q5",
                    scenario = "During a dry year, an upstream Nile nation announces plans to divert huge volumes of river water for desert irrigation without consulting Uganda, Kenya, or downstream neighbors.",
                    question = "Which regional body based in Entebbe provides the diplomatic forum to negotiate fair basin-wide water sharing?",
                    options = listOf("UNBS", "The Nile Basin Initiative (NBI)", "NEMA", "Civil Aviation Authority"),
                    correctIndex = 1,
                    explanation = "The Nile Basin Initiative (headquartered in Entebbe) coordinates equitable water use and joint projects among Nile riparian states."
                )
            )
        ),
        StudyTopic(
            id = "geo_s3_t3",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Climate Change, Disasters & Environmental Management",
            competency = "Analyze causes and impacts of climate change, landslides, and droughts in Uganda and propose practical mitigation and adaptation plans.",
            textbookSource = "NCDC Geography Learner's Book 3 (Ch. 7–8); Uganda National Climate Change Policy; OPM Disaster Risk Management Briefs",
            summarySections = listOf(
                SummarySection(
                    heading = "Greenhouse Effect, Climate Impacts & Ugandan Disasters",
                    overview = "Accumulating greenhouse gases (CO₂, CH₄, N₂O) trap outgoing long-wave terrestrial radiation, intensifying extreme rains, droughts, and glacial retreat across East Africa.",
                    keyPoints = listOf(
                        "Human Causes: burning fossil fuels in transport/industry, widespread deforestation & charcoal production (removing carbon sinks), wetland drainage (releasing peat methane), and open waste burning.",
                        "Measured Ugandan Impacts: Mt. Rwenzori glaciers shrank >85% since 1906; unpredictable rainy onset confusing planting; intense storms triggering deadly mudslides in Bududa, Manafwa, Bulambuli, and Kasese flash floods (River Nyamwamba); prolonged Karamoja/Cattle Corridor droughts; 2020–2024 Lake Victoria record shoreline flooding.",
                        "Mitigation (cuts root greenhouse emissions): reforestation/agroforestry, solar/hydro clean energy, biogas & improved cookstoves, public buses reducing car exhaust.",
                        "Adaptation (adjusts to live safely with climate shifts): drought-tolerant early-maturing sorghum/cassava/NARO seeds, rainwater harvesting valley dams, hillside terracing, gabion riverbanks, and relocating homes off landslide scarps."
                    ),
                    ugandaContext = "OPM's Bulambuli resettlement program and River Nyamwamba gabion walls in Kasese illustrate active Ugandan disaster risk reduction.",
                    workedExample = "Mitigation vs Adaptation Check (UCE Exam Distinction):\n• Action 1: Planting 5,000 indigenous trees in Mabira to absorb atmospheric CO₂ → MITIGATION (targets cause).\n• Action 2: Raising school latrines on concrete pillars above Lake Kyoga flood level & planting drought-resistant cassava → ADAPTATION (reduces vulnerability)."
                ),
                SummarySection(
                    heading = "Interpreting Climographs & Statistical Geography Data",
                    overview = "UNEB UCE Geography regularly tests interpreting monthly rainfall-temperature tables, climographs, and disaster-preparedness trends.",
                    keyPoints = listOf(
                        "Climograph structure: months (Jan–Dec) on horizontal X-axis; vertical bars represent monthly rainfall (mm) read on one Y-axis, while a smooth line graph represents mean monthly temperature (°C) read on the opposite Y-axis.",
                        "Key climate calculations from tables: Mean Annual Temperature = sum of 12 monthly means ÷ 12; Annual Temperature Range = Highest monthly temp − Lowest monthly temp; Total Annual Rainfall = sum of all 12 monthly totals (mm).",
                        "Diagnosing climate from a table: small temp range (2–4°C) + two rainfall peaks (Apr & Oct) >1,200 mm → Equatorial/Modified Equatorial (Entebbe/Kampala); wider temp range + single rainy season + <750 mm → Semi-arid Savanna (Moroto/Kotido).",
                        "Early-warning preparedness: UNMA flood/storm SMS alerts, clearing school stormwater trenches before March/September rains, and protecting hillside tree belts."
                    ),
                    ugandaContext = "Comparing Entebbe's bimodal climograph (~1,550 mm, range ~2°C) with Moroto's (~750 mm, dry Dec–Feb) immediately guides regional farm advice.",
                    workedExample = "Station Climate Table Analysis:\n• Station Z: Highest month temp = 29°C (Feb); Lowest = 24°C (Jul). Monthly rain peaks May (140 mm) & Aug (135 mm); Dec–Feb <10 mm each; Annual Total = 760 mm.\n• Annual Temp Range = 29 − 24 = 5°C.\n• Diagnosis: Northern/Northeastern semi-arid unimodal regime → Needs valley tanks, sorghum/millet, and dry-season fodder storage."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Climate Mitigation", "Interventions that reduce greenhouse gas emissions or expand carbon-absorbing forests and wetlands."),
                KeyTerm("Climate Adaptation", "Practical adjustments in crops, housing, and drainage to cope safely with climate hazards."),
                KeyTerm("Climograph", "Dual-axis chart combining monthly rainfall bars (mm) with a monthly mean temperature line (°C)."),
                KeyTerm("Annual Temperature Range", "Difference between the hottest month's mean temperature and the coolest month's mean temperature.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s3_t3_q1",
                    scenario = "On steep volcanic slopes of Bududa District, families cut down deep-rooted trees to grow crops right up to vertical cliff edges; after three days of torrential El Niño rain, saturated topsoil collapses down the valley burying homes.",
                    question = "Which combination of human factor and long-term adaptation solution explains and prevents such Bududa disasters?",
                    options = listOf(
                        "Earthquakes from oil drilling; solve by deeper ploughing",
                        "Deforestation removed binding tree roots on steep slopes; solve via hillside agroforestry, stone terraces, and relocating homes to safer lower ground",
                        "Glacial melting; solve by paving all slopes",
                        "River meanders; solve by building ox-bow lakes"
                    ),
                    correctIndex = 1,
                    explanation = "Tree roots anchor steep hillside regolith; removing vegetation lets rain-saturated soil slide, requiring afforestation, terracing, and planned resettlement."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q2",
                    scenario = "A community development committee in Nakasongola drafts two projects: Project A distributes solar-powered drip-irrigation kits and drought-tolerant NARO cassava cuttings; Project B replaces diesel town generators with solar mini-grids and plants 20,000 trees.",
                    question = "How are Project A and Project B classified in climate science?",
                    options = listOf(
                        "Project A is Mitigation; Project B is Adaptation",
                        "Project A is Climate Adaptation; Project B is Climate Mitigation",
                        "Both increase greenhouse emissions",
                        "Both are purely geological weathering"
                    ),
                    correctIndex = 1,
                    explanation = "Drip irrigation and drought crops help farmers adapt to dry spells (Adaptation), while solar mini-grids and trees cut atmospheric CO₂ (Mitigation)."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q3",
                    scenario = "Examining a station's weather data: Jan 25°C (15 mm), Feb 26°C (25 mm), Mar 25°C (90 mm), Apr 24°C (190 mm), May 23°C (160 mm), Jun 22°C (70 mm), Jul 22°C (55 mm), Aug 23°C (80 mm), Sep 24°C (120 mm), Oct 24°C (175 mm), Nov 24°C (130 mm), Dec 25°C (40 mm).",
                    question = "What is the annual temperature range, and which Ugandan region matches this bimodal rainfall pattern?",
                    options = listOf(
                        "Range 14°C; Karamoja semi-desert",
                        "Range 4°C (26°C − 22°C); Southern / Lake Victoria Basin bimodal regime",
                        "Range 22°C; Alpine glacier summit",
                        "Range 1°C; Sahara Desert"
                    ),
                    correctIndex = 1,
                    explanation = "Highest (26°C) minus lowest (22°C) = 4°C; two rainfall peaks (Apr & Oct) characterize Uganda's Lake Victoria bimodal climate."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q4",
                    scenario = "In Kasese Town, heavy mountain storms cause River Nyamwamba to burst its banks every few years, sweeping boulders across bridges and destroying homes built close to the riverbank.",
                    question = "Which structural flood-risk reduction measure reinforces unstable riverbanks while respecting the river buffer?",
                    options = listOf(
                        "Dumping plastic sacks inside the channel",
                        "Constructing wire-mesh stone gabion walls along vulnerable bends and enforcing settlement-free buffer zones",
                        "Deforesting the upper Rwenzori valley",
                        "Blocking the river with mud"
                    ),
                    correctIndex = 1,
                    explanation = "Stone-filled gabion baskets dissipate flood energy against bank erosion, paired with clearing buildings out of the flood zone."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q5",
                    scenario = "Satellite photos taken in 1906, 1990, and 2023 show the white ice caps atop Margherita Peak on Mount Rwenzori shrinking from ~6.5 km² to less than 0.4 km².",
                    question = "What global environmental trend is directly confirmed by this 117-year retreat of equatorial glaciers?",
                    options = listOf(
                        "Rapid global cooling",
                        "Long-term atmospheric warming driven by rising greenhouse gas concentrations",
                        "Sudden drop in Uganda's altitude",
                        "Increased snowfall over Kasese"
                    ),
                    correctIndex = 1,
                    explanation = "Rising global and regional temperatures accelerate melting of tropical mountain glaciers faster than snowfall can replenish them."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "geo_s4_t1",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Comparative Regional Geography: North America & Europe",
            competency = "Compare agricultural mechanization, industrial belts, and environmental management in North America and Europe with East Africa.",
            textbookSource = "NCDC Geography Learner's Book 4 (Ch. 1–3); Pritchard, Geography of North America & Europe; Longhorn S4 Geography",
            summarySections = listOf(
                SummarySection(
                    heading = "North America: Prairies, TVA & Great Lakes/St. Lawrence Seaway",
                    overview = "Studying specialized North American agriculture and multi-purpose river engineering highlights productivity and environmental trade-offs relevant to East Africa.",
                    keyPoints = listOf(
                        "Canadian Prairies (Alberta, Saskatchewan, Manitoba) & US Great Plains: vast flat terrain, fertile black Chernozem soils, summer rain, combine harvesters, grain elevators, and Canadian Pacific / St. Lawrence Seaway exports make them global breadbaskets.",
                        "Ecological risks of Prairie monoculture: 1930s 'Dust Bowl' wind erosion → solved via contour ploughing, shelterbelts, strip cropping, crop rotation (wheat–canola–alfalfa), and zero-tillage.",
                        "Tennessee Valley Authority (TVA, 1933): integrated multi-purpose basin scheme across 7 US states using 30+ dams (Norris, Wilson) to halt catastrophic floods, generate cheap hydroelectricity, end hillside gullying via reforestation, and maintain a 1,000-km navigation channel.",
                        "Great Lakes–St. Lawrence Seaway: deep canals & locks link inland industrial cities (Chicago, Detroit, Toronto, Montreal) straight to Atlantic ocean freighters—carrying iron ore, grain, and manufactures."
                    ),
                    ugandaContext = "Uganda can adapt TVA-style integrated watershed care (reforesting upper catchments + valley dams + hydro) without repeating Prairie chemical monoculture.",
                    workedExample = "Prairie Mechanization vs Ugandan Smallholder Reality:\n• Canadian Prairies: Flat glacial plains + sparse rural population + huge capital → giant combine harvesters work 1,000-acre farms.\n• Uganda: Steep Kigezi hills or small divided plots → Cooperative shared tractors, mini-planters, and soil conservation terraces fit better."
                ),
                SummarySection(
                    heading = "Europe: Germany's Ruhr Industrial Region & Dutch Polders",
                    overview = "Western Europe demonstrates how heavy-industry regions reinvent themselves cleanly and how engineering overcomes coastal land scarcity.",
                    keyPoints = listOf(
                        "Ruhr Conurbation (Germany — Essen, Dortmund, Duisburg): rose on rich Ruhr/Lippe coalfields, imported iron ore via Rhine–Dortmund–Ems canals, and dense railways. When coal seams deepened and steel faced global competition, Germany retrained workers into clean high-tech engineering, robotics, logistics, universities, and reclaimed green parks.",
                        "Netherlands Zuiderzee & Delta Polders: over 25% of Holland lies below sea level; engineers built enclosing dykes (e.g., Afsluitdijk, 1932), pumped seawater into drainage canals (initially windmills, now electric/diesel pumps), leached salt using reeds, and created fertile polders for tulips, vegetables, and stall-fed dairy.",
                        "Critical Geography Contrast: Reclaiming shallow coastal seabed in land-scarce Holland differs sharply from draining Uganda's inland freshwater papyrus wetlands, which purify drinking water and prevent flood surges."
                    ),
                    ugandaContext = "Just as the Ruhr pivoted from coal to high-tech skills and clean energy, Uganda's industrial parks must adopt green manufacturing from the start.",
                    workedExample = "Step-by-Step Dutch Polder Reclamation:\n1. Build a watertight outer Ring Dyke enclosing shallow sea/lake water.\n2. Pump water continuously over the dyke into surrounding ring canals.\n3. Dig drainage ditches; plant reeds to soak moisture and let rain leach out sea salt.\n4. Plough enriched marine clay into high-value horticultural/dairy farmland."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Chernozem", "Deep, humus-rich black prairie soil ideal for large-scale wheat, barley, and maize cultivation."),
                KeyTerm("TVA (1933)", "Tennessee Valley Authority—landmark multi-purpose river scheme combining flood control, hydropower, reforestation, and navigation."),
                KeyTerm("Dutch Polder", "Low-lying tract of fertile land reclaimed from sea/lake behind protective dykes and pumped drainage canals."),
                KeyTerm("Industrial Restructuring", "Transitioning declining coal/steel regions (like Germany's Ruhr) toward high-tech engineering, clean energy, and services.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s4_t1_q1",
                    scenario = "A single farming family in Saskatchewan, Canada cultivates 800 hectares of flat black soil using GPS-guided seed drills and combine harvesters, storing grain in tall railway-side silos for St. Lawrence Seaway bulk ships.",
                    question = "Which geographical factors explain why Canadian Prairies achieve high output per worker despite sparse rural labor?",
                    options = listOf(
                        "Terraced steep volcanic slopes",
                        "Vast flat topography, fertile Chernozem soils, full mechanization, and bulk rail-to-seaway transport",
                        "Year-round equatorial convectional thunderstorms",
                        "Intensive hand-hoe weeding by thousands of laborers"
                    ),
                    correctIndex = 1,
                    explanation = "Flat expansive plains allow giant machinery to operate efficiently, backed by fertile soils and integrated rail/waterway exports."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q2",
                    scenario = "In the 1930s, severe drought and relentless monoculture wheat ploughing turned US Great Plains topsoil into choking black dust storms ('Dust Bowl') that ruined thousands of farms.",
                    question = "Which soil conservation practices restored Prairie productivity and also benefit dry Ugandan rangelands?",
                    options = listOf(
                        "Continuous deep ploughing of bare soil in dry winds",
                        "Planting tree shelterbelts, strip cropping, crop rotation, and zero/minimum tillage mulching",
                        "Draining all rivers",
                        "Burning grass every month"
                    ),
                    correctIndex = 1,
                    explanation = "Windbreak shelterbelts, crop rotation, and leaving protective stubble cover prevent wind erosion and retain soil moisture."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q3",
                    scenario = "Before 1933, the Tennessee River flooded towns every spring while stripped hillsides washed red clay downstream; today a chain of dams powers rural factories, controls floods, and supports busy river barges.",
                    question = "What core planning principle from the Tennessee Valley Authority (TVA) applies directly to Uganda's river basins?",
                    options = listOf(
                        "Treating power dams separately from forest conservation",
                        "Multi-purpose basin planning integrating hydropower, watershed reforestation, flood control, and community agriculture",
                        "Prohibiting all dams globally",
                        "Exporting water by airplane"
                    ),
                    correctIndex = 1,
                    explanation = "TVA showed that dams last longest when paired with upper-catchment reforestation, soil care, navigation, and rural electrification."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q4",
                    scenario = "When deep underground coal mines in Germany's Ruhr Valley became uneconomic in the late 20th century, planners did not abandon cities like Essen and Dortmund; instead, they funded technical universities, clean logistics, and parkland restoration.",
                    question = "What strategic lesson does the Ruhr transition teach Ugandan industrial towns like Jinja or Kasese?",
                    options = listOf(
                        "Rely permanently on one declining raw mineral",
                        "Diversify into skilled technical education, modern manufacturing, clean tech, and multi-sector services",
                        "Demolish railways when mines close",
                        "Ban foreign engineering training"
                    ),
                    correctIndex = 1,
                    explanation = "Economic resilience comes from retraining labor and diversifying beyond a single extractive resource."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q5",
                    scenario = "A local developer argues that because the Netherlands successfully drained Dutch polders for lucrative dairy and flower farms, Wakiso District should drain all remaining Lake Victoria papyrus swamps for estates.",
                    question = "Why is this geographical comparison flawed for Uganda?",
                    options = listOf(
                        "Papyrus swamps contain too much gold",
                        "Holland reclaimed coastal saltwater bays due to extreme land scarcity behind sea dykes, whereas Uganda's inland wetlands are essential freshwater filters and flood buffers",
                        "Uganda lacks sunshine for grass",
                        "Dutch polders lie 3,000 m above sea level"
                    ),
                    correctIndex = 1,
                    explanation = "Draining Uganda's inland freshwater wetlands destroys flood control, fisheries, and clean-water filtration needed by cities around Lake Victoria."
                )
            )
        ),
        StudyTopic(
            id = "geo_s4_t2",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Comparative Geography: China, Japan & Rest of Africa",
            competency = "Evaluate rapid industrialization in China/Japan and agricultural/mining transformations across Africa (Egypt, Ghana, South Africa, Nigeria).",
            textbookSource = "NCDC Geography Learner's Book 4 (Ch. 4–6); Macmillan Rest of Africa & Asia Geography; World Bank Development Briefs",
            summarySections = listOf(
                SummarySection(
                    heading = "Rest of Africa: Nile Irrigation, Cocoa, Gold & Oil Economies",
                    overview = "Major African economic hubs illustrate how water engineering, cash crops, and mineral extraction drive growth—and the environmental risks when one resource dominates.",
                    keyPoints = listOf(
                        "Egypt (Aswan High Dam & Lake Nasser, 1970): switched Egypt from seasonal basin flooding to year-round perennial irrigation supporting cotton, rice, wheat, and sugarcane plus 2,100 MW electricity—but trapped fertile alluvial silt behind the dam, increasing Nile Delta erosion and artificial fertilizer use.",
                        "Ghana (Cocoa Triangle — Kumasi, Sunyani + Akosombo Dam on Volta River): world #2 cocoa exporter alongside Akosombo hydropower (aluminum smelting at Tema) and gold; vulnerable to global cocoa price swings and swollen-shoot disease.",
                        "South Africa (Witwatersrand / PWV Industrial Belt — Johannesburg, Pretoria, Vereeniging): gold, coal, platinum, and iron ore sparked Africa's deepest manufacturing base (Sasol, steel, automotive, finance), now grappling with acid mine drainage and energy transitions.",
                        "Nigeria (Niger Delta Petroleum): huge crude oil/LNG wealth brought foreign exchange, yet unchecked oil spills, pipeline vandalism, and gas flaring devastated fishing/farming ecosystems—a warning for Uganda's Albertine Graben."
                    ),
                    ugandaContext = "Nigeria's Niger Delta crisis directly shaped Uganda's strict National Oil & Gas Policy prohibiting raw gas flaring and mandating environmental safeguards.",
                    workedExample = "Aswan High Dam Cost–Benefit Summary:\n• Benefits: Year-round multiple cropping, flood/drought control, 2,100 MW hydroelectricity, Nile navigation.\n• Drawbacks: Trapped nutrient silt (forcing chemical fertilizer imports), salinization in poorly drained soils, bilharzia in stagnant canals, coastal Delta retreat."
                ),
                SummarySection(
                    heading = "Japan & China: Resource-Scarce Precision vs SEZ Manufacturing",
                    overview = "East Asia shows that disciplined human skills, reliable ports, electricity, and export logistics can propel industrial transformation even with limited domestic minerals.",
                    keyPoints = listOf(
                        "Japan (Tokyo–Yokohama, Osaka–Kobe–Kyoto / Hanshin, Nagoya belts): mountainous earthquake-prone islands with minimal coal, iron, or oil—yet became an industrial giant by importing bulk raw materials through deep-water coastal ports and exporting high-precision robotics, automobiles, ships, and electronics powered by STEM excellence and 'Kaizen' quality.",
                        "China (Pearl River Delta/Shenzhen, Shanghai–Yangtze Delta, Beijing–Tianjin): transformed from agrarian poverty via coastal Special Economic Zones (SEZs) offering ready factories, tax incentives, abundant skilled technical labor, high-speed rail, and giant container ports.",
                        "China's environmental balancing act: rapid coal-fired growth caused severe urban smog, pushing China today to lead globally in solar panels, electric vehicles, and hydropower (Three Gorges Dam).",
                        "Lessons for Uganda: value addition before export, vocational STEM training, affordable industrial electricity (Karuma/Isimba), and Standard Gauge Rail/industrial parks."
                    ),
                    ugandaContext = "Industrial parks at Namanve, Mbale, and Kapeeka borrow directly from China's SEZ infrastructure-park strategy.",
                    workedExample = "Why Japan Overcame Scarcity of Raw Materials:\n1. Deep coastal reclaimed ports (Tokyo Bay, Osaka) accept giant ore/oil tankers cheaply.\n2. World-class engineering education & discipline produce high-value goods (cars, microchips) worth far more than raw imported metal.\n3. Hydroelectric/nuclear/LNG power grids & Shinkansen high-speed rail link factories efficiently."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Perennial Irrigation", "Supplying water to crops continuously throughout all seasons using dams, barrages, and lined canals (e.g., Nile in Egypt)."),
                KeyTerm("Special Economic Zone (SEZ)", "Designated industrial area (e.g., Shenzhen, China) providing tax breaks, fast permits, and modern utilities for exporters."),
                KeyTerm("Gas Flaring", "Wasteful burning of natural gas associated with crude oil drilling, polluting air and warming climate."),
                KeyTerm("Kaizen / Precision Industry", "Japanese continuous-improvement philosophy turning imported raw materials into ultra-reliable vehicles and electronics.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s4_t2_q1",
                    scenario = "Egyptian farmers along the Nile Valley harvest three irrigated crops per year instead of one flood crop, yet agronomists complain they must buy costly chemical nitrates while Mediterranean seawater creeps slowly into coastal delta rice fields.",
                    question = "How did the Aswan High Dam create both the farming gain and the delta drawback?",
                    options = listOf(
                        "It dried up Lake Victoria completely",
                        "Lake Nasser stores water for year-round perennial irrigation, but traps natural nutrient-rich river silt behind the dam",
                        "It turned Nile water into crude oil",
                        "It reversed the Nile into Ethiopia"
                    ),
                    correctIndex = 1,
                    explanation = "Aswan stabilized water supply for perennial irrigation while trapping natural silt in Lake Nasser, eroding delta fertility and coastal balance."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q2",
                    scenario = "While touring coastal port factories near Tokyo and Osaka, students are surprised to find giant steelworks and car assembly plants operating in a country with almost no domestic iron ore or oilfields.",
                    question = "Which strategic combination explains Japan's industrial success despite poor domestic mineral reserves?",
                    options = listOf(
                        "Banning foreign trade completely",
                        "Deep coastal ports importing bulk raw materials cheaply + highly skilled technical workforce adding high precision value for global export",
                        "Mining gold under Mount Fuji",
                        "Focusing solely on subsistence rice"
                    ),
                    correctIndex = 1,
                    explanation = "Coastal deep-water logistics, reliable energy, and superior engineering/education let Japan turn imported inputs into high-value exports."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q3",
                    scenario = "In the 1980s, Shenzhen was a small fishing town; after planners provided serviced land, reliable power, deep container berths, and export tax incentives, thousands of electronics and textile factories clustered there creating millions of jobs.",
                    question = "Which Chinese development tool transformed Shenzhen, and what is Uganda's closest parallel?",
                    options = listOf(
                        "Nomadic herding; parallel to Karamoja pastures",
                        "Special Economic Zones (SEZs); parallel to Uganda's serviced industrial parks like Namanve, Mbale, and Kapeeka",
                        "Closed isolationism; parallel to 1970s magendo",
                        "Monoculture plantations; parallel to Mabira Forest"
                    ),
                    correctIndex = 1,
                    explanation = "SEZs concentrated infrastructure and investor incentives to ignite manufacturing—a model Uganda adapts through serviced industrial parks."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q4",
                    scenario = "Fishermen in Nigeria's Rivers State abandon ruined creeks coated in black crude oil slicks while continuous gas flares light up the night sky, sparking local protests despite billions in national oil revenue.",
                    question = "Which critical policy safeguard must Uganda's Albertine oil development enforce to avoid repeating this tragedy?",
                    options = listOf(
                        "Allowing unmonitored waste dumping",
                        "Zero routine gas flaring, strict pipeline leak detection, water-treatment facilities, and transparent local community benefits",
                        "Closing all schools in Hoima",
                        "Refusing environmental audits"
                    ),
                    correctIndex = 1,
                    explanation = "Strict environmental monitoring, banning routine gas flaring, and transparent community investment prevent the 'resource curse'."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q5",
                    scenario = "Economists compare Uganda's dependence on raw coffee beans with Ghana's cocoa sector: whenever global London commodity prices dip by 30%, thousands of rural growers lose expected income even after a good harvest.",
                    question = "Which structural economic step protects both Uganda and Ghana from raw-commodity price shocks?",
                    options = listOf(
                        "Cutting down all coffee and cocoa trees",
                        "Local agro-processing (roasting coffee, making chocolate/cocoa butter) and diversifying exports across EAC/AfCFTA markets",
                        "Exporting wet unprocessed beans faster",
                        "Stopping agricultural cooperatives"
                    ),
                    correctIndex = 1,
                    explanation = "Value addition and export diversification reduce vulnerability to volatile raw-commodity world markets."
                )
            )
        ),
        StudyTopic(
            id = "geo_s4_t3",
            subjectId = "geography",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Photograph Interpretation, Map Synthesis & UCE Practical Skills",
            competency = "Interpret ground, oblique, and aerial photographs alongside topographic map sheets and statistical diagrams in UCE geography scenarios.",
            textbookSource = "NCDC Geography Learner's Book 4 (Practical Synthesis); UNEB UCE Geography Paper 1 Fieldwork, Maps & Photograph Guides",
            summarySections = listOf(
                SummarySection(
                    heading = "Photograph Interpretation (Ground, Oblique & Vertical Aerial)",
                    overview = "UCE Paper 1 requires learners to distinguish camera angles, sketch accurately using a 3×3 frame, and deduce human-environment relationships from visual clues.",
                    keyPoints = listOf(
                        "Identifying Photo Types: Ground horizontal photo (horizon visible, foreground objects much larger than background, shows clear vertical height of crops/buildings/cliffs); Low/High Oblique photo (taken at an angle from an elevated ridge or aircraft, showing both roofs and side walls, perspective narrows backward); Vertical Aerial photo (camera pointing 90° straight down—no horizon, uniform scale useful for mapping/planning, roofs visible but heights hidden).",
                        "3×3 Grid Reference System: divide any ground/oblique photo into Foreground, Middleground, and Background horizontally, and Left, Centre, Right vertically (9 cells) to cite exact positions (e.g., 'terraced banana gardens in the right middleground').",
                        "Drawing a Landscape Sketch: draw a neat rectangle proportional to the photo, mark skyline/horizon first, lightly separate Foreground/Middleground/Background, label key physical & human features cleanly with straight horizontal label lines, and add a clear title."
                    ),
                    ugandaContext = "Identifying tea estates in Kabarole, terraced slopes in Kisoro, or Lake Victoria landing sites from exam photos requires citing exact photo zones.",
                    workedExample = "UCE Photo Description Frame:\n• Photo Type: Ground general-view photograph (horizon visible at top third, clear side view of valley slopes).\n• Physical & Human Evidence: 'In the foreground, closely spaced Arabica coffee trees with banana intercropping grow on dark volcanic soil; in the middleground, a winding murram road runs along a gentle spur; in the background, forest-covered ridges rise into mist.'"
                ),
                SummarySection(
                    heading = "Topographic Map Synthesis, Gradient & Land-Use Siting",
                    overview = "Modern UCE scenario items integrate topographic map evidence—contours, settlements, drainage, and scale—to solve real community planning decisions.",
                    keyPoints = listOf(
                        "Gradient Calculation Formula: Gradient = Vertical Interval (height difference between two points in metres) ÷ Horizontal Equivalent (actual ground distance converted to metres!) → express as reduced ratio 1 : X (e.g., 120 m ÷ 600 m = 1 : 5 — steep; 20 m ÷ 2,000 m = 1 : 100 — gentle).",
                        "Settlement Patterns & Causes: Linear (strung along roads, railways, or dry river levees for transport/trade); Nucleated/Clustered (tightly grouped around trading centers, water points, or mines); Dispersed/Scattered (isolated homesteads across pastoral plains or large farms).",
                        "Deducing Economic Activities from Map Symbols: Coffee/tea factory symbol + contour plantations → commercial farming; quarry/mine symbol → mining; landing site/piers → fishing/water transport; forest reserve + sawmills → forestry; market/post office/roads → trade.",
                        "Evidence-Based Planning: when justifying where to site a school, health center, or road on a map extract, always cite 6-figure grid references, gentle contour spacing, absence of seasonal swamp symbols, and proximity to roads/settlements."
                    ),
                    ugandaContext = "Choosing flood-free sites above the 1,140 m Lake Victoria contour for new landing-site clinics prevents waterborne disasters.",
                    workedExample = "Full UCE Gradient Calculation:\n• Hilltop Trigonometrical Station (Grid 245610) = 1,460 m. Road Junction (Grid 275630) = 1,220 m.\n• Map distance measured between them = 4.8 cm on 1:50,000 map.\n• Step 1 (Vertical Interval) = 1,460 m − 1,220 m = 240 m.\n• Step 2 (Horizontal Equivalent) = 4.8 cm × 500 m/cm = 2,400 m.\n• Step 3 (Gradient) = 240 / 2,400 = 1 / 10 (or 1 in 10 — fairly steep)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Vertical Aerial Photograph", "90° downward overhead photograph with uniform plan view used for cartography and urban land-use mapping."),
                KeyTerm("Landscape Sketch", "Simplified framed drawing reproducing major physical and human zones from a photograph in exact proportions."),
                KeyTerm("Gradient (1 in X)", "Slope steepness calculated as Vertical Elevation Difference divided by Horizontal Ground Distance in identical units."),
                KeyTerm("Nucleated Settlement", "Clustered pattern of homesteads grouped closely around a trading junction, market, or water source.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "geo_s4_t3_q1",
                    scenario = "On a 1:50,000 topographic map extract, a sub-county health clinic lies at elevation 1,180 m while a hilltop water reservoir tank 3.0 cm away on the map sits at elevation 1,330 m.",
                    question = "What is the average slope gradient of the gravity water pipe running from the reservoir to the clinic?",
                    options = listOf("1 in 5", "1 in 10", "1 in 20", "1 in 50"),
                    correctIndex = 1,
                    explanation = "Vertical Interval = 1,330 − 1,180 = 150 m. Horizontal Equivalent = 3.0 cm × 500 m/cm = 1,500 m. Gradient = 150 / 1,500 = 1 in 10."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q2",
                    scenario = "An engineering team receives a photograph of Jinja City taken directly from an aircraft flying vertically overhead: every street intersection forms true right angles, rooftops are clear, no sky or horizon appears, and building heights cannot be seen.",
                    question = "Which type of photograph are the engineers analyzing, and why is it ideal for town mapping?",
                    options = listOf(
                        "Ground portrait photograph; shows side wall heights best",
                        "Vertical aerial photograph; provides a distortion-minimal plan view suitable for measuring road grids and land plots",
                        "Low oblique photograph; includes skyline mountains",
                        "Underwater bathymetrical photo"
                    ),
                    correctIndex = 1,
                    explanation = "A 90° vertical aerial photograph lacks horizon distortion, functioning almost directly like a scaled planimetric map."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q3",
                    scenario = "During a UCE photograph section, a student writes: 'There are dark volcanic rocks and cows.' without specifying where in the photograph those features appear.",
                    question = "How must the student rewrite the observation to score full UCE geography marks?",
                    options = listOf(
                        "Use Eastings and Northings on the photograph",
                        "Specify the exact 3×3 zone—such as 'in the left foreground, Friesian cattle graze' and 'in the central background, a steep volcanic cone rises'",
                        "Guess the district name without describing features",
                        "Skip sketching the skyline"
                    ),
                    correctIndex = 1,
                    explanation = "Photographs have no map grid coordinates; accurate answers reference Foreground, Middleground, Background and Left, Centre, Right."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q4",
                    scenario = "Inspecting a Ugandan map extract, planners want to build a new boarding secondary school. Site A (Grid 412584) sits on blue papyrus-swamp symbols beside a winding river; Site B (Grid 446602) sits on widely spaced brown contours 1.5 km from a murram road and trading centre.",
                    question = "Which site should planners recommend and why?",
                    options = listOf(
                        "Site A, because swamp mud anchors foundations best",
                        "Site B (446602), because gently sloping, well-drained ground near roads avoids flood/malaria risks and complies with wetland protection",
                        "Site A, because papyrus blocks access roads",
                        "Neither, because schools must sit on vertical cliffs"
                    ),
                    correctIndex = 1,
                    explanation = "Wide contours indicate gentle, stable, flood-free terrain with easy road access while sparing protected wetlands."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q5",
                    scenario = "Looking along the Kampala–Gulu highway on a topographic map sheet, small black settlement rectangles stretch continuously for 6 kilometres right along both sides of the tarmac road, leaving wide open pastures far behind them.",
                    question = "Which settlement pattern is shown, and what primary factor attracts homesteads into that formation?",
                    options = listOf(
                        "Dispersed pattern caused by mining pits",
                        "Linear settlement pattern attracted by roadside transport access, markets, and utility lines",
                        "Radial pattern caused by volcanoes",
                        "Circular pattern inside a caldera"
                    ),
                    correctIndex = 1,
                    explanation = "Elongated homestead strings along transport arteries form a linear settlement driven by trade and mobility access."
                )
            )
        )
    )
}
