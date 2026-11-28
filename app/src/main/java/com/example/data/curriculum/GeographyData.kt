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
                    scenario = "On a 1:50,000 Uganda Survey topographic map extract of Mukono, a Geography student measures a curving rural feeder road from a trading centre to a coffee hulling factory using a piece of damp thread and reads 9.6 cm against a ruler. Meanwhile, her partner traces a forest reserve spanning 4 full 2 cm × 2 cm grid squares and 6 half-squares.",
                    question = "What are the actual ground road distance and the approximate forest reserve area respectively?",
                    options = listOf(
                        "Road 4.8 km; Forest area 7.0 km²",
                        "Road 9.6 km; Forest area 10.0 km²",
                        "Road 19.2 km; Forest area 14.0 km²",
                        "Road 2.4 km; Forest area 3.5 km²"
                    ),
                    correctIndex = 0,
                    explanation = "At 1:50,000, 1 cm = 0.5 km, so 9.6 cm × 0.5 km/cm = 4.8 km. Each 2 cm × 2 cm grid square = 1 km², so 4 + (6 × 0.5) = 7.0 km²."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q2",
                    scenario = "During a map-reading field exercise in Wakiso, one learner records the 6-figure grid reference of a sub-county borehole as 184426 after reading the horizontal Northing grid line first, whereas her teammate reads Easting 42 (plus 6 tenths east) followed by Northing 18 (plus 4 tenths north).",
                    question = "Which 6-figure grid reference correctly locates the borehole, and what standard surveying rule justifies it?",
                    options = listOf(
                        "184426, because Northings always precede Eastings on Ugandan Survey sheets",
                        "426184, because map-reading convention always states Eastings ('along the corridor') before Northings ('up the stairs')",
                        "421864, because tenths are grouped together at the end",
                        "642418, because coordinates are read from right to left"
                    ),
                    correctIndex = 1,
                    explanation = "Always quote Eastings first (42 + 6 = 426), followed by Northings (18 + 4 = 184) → 426184."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q3",
                    scenario = "A Ugandan scholar in Kampala (East Africa Standard Time, 45°E, UTC+3) needs to join an international live online debate broadcast from London (0° GMT) at 16:00 GMT, and simultaneously call a cousin studying in Dakar, Senegal (15°W) two hours before the London broadcast starts.",
                    question = "At what EAT time in Kampala does the London debate air, and what local time is it in Dakar when the London broadcast begins?",
                    options = listOf(
                        "13:00 EAT in Kampala; 17:00 in Dakar",
                        "19:00 EAT in Kampala; 15:00 in Dakar",
                        "20:00 EAT in Kampala; 14:00 in Dakar",
                        "16:00 EAT in Kampala; 16:00 in Dakar"
                    ),
                    correctIndex = 1,
                    explanation = "45°E ÷ 15° = +3 hrs (East Gain Add) → 16:00 + 3 = 19:00 EAT. Dakar at 15°W is 1 hr West of GMT (West Lose Subtract) → 16:00 − 1 = 15:00."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q4",
                    scenario = "Examining a 1:50,000 contour map of Kapchorwa (Vertical Interval 20 m), a civil engineer observes brown contours at 1,400 m, 1,420 m, 1,440 m, and 1,460 m packed tightly together along a northern ridge, while across the southern plateau consecutive 20 m contours sit 3 cm apart and V-shaped bends point uphill toward 1,500 m.",
                    question = "Which paired relief features do the tightly packed northern contours and the uphill-pointing southern V-contours represent?",
                    options = listOf(
                        "A flat seasonal swamp in the north and a volcanic crater in the south",
                        "A steep slope/escarpment in the north and a river valley draining downhill in the south",
                        "A sand dune plateau in the north and an inselberg hilltop in the south",
                        "A gentle floodplain in the north and a vertical cliff in the south"
                    ),
                    correctIndex = 1,
                    explanation = "Tightly crowded contours signify rapid elevation drop (steep escarpment), wide spacing indicates gentle slope, and V-contours always point upstream/uphill in valleys."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q5",
                    scenario = "Tourists standing at the Kayabwe Equator Monument (0° latitude) notice vertical midday shadows vanish completely beneath their feet on two specific calendar dates, whereas on 21 June shadows at Kayabwe lean slightly south at midday.",
                    question = "Which astronomical dates experience the overhead vertical equatorial Sun, and why do June shadows lean southward at Kayabwe?",
                    options = listOf(
                        "21 June and 22 December; Earth stops rotating in June",
                        "21 March and 23 September (Equinoxes); on 21 June the overhead Sun shifts north to the Tropic of Cancer (23.5°N), casting midday shadows south at 0°",
                        "1 January and 9 October; Lake Victoria tilts Earth's orbit",
                        "21 March and 21 June; Tropic of Capricorn sits overhead in June"
                    ),
                    correctIndex = 1,
                    explanation = "On the Equinoxes (21 March & 23 September) the Sun sits overhead at 0°. On 21 June (Summer Solstice) the Sun is overhead at 23.5°N, casting equatorial shadows southward."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q6",
                    scenario = "Using a circular protractor on a 1:50,000 Entebbe map sheet, a scout measures the clockwise angle from Grid North (000°) at Kisubi Primary School (Grid 412510) to a ferry pier situated directly South-West of the school.",
                    question = "What compass bearing must the scout record for the ferry pier from the school?",
                    options = listOf("045°", "135°", "225°", "315°"),
                    correctIndex = 2,
                    explanation = "Three-figure bearings measure clockwise from North (000°): East = 090°, South = 180°, South-West = 180° + 45° = 225°."
                ),
                QuizQuestion(
                    id = "geo_s1_t1_q7",
                    scenario = "While studying Earth's movements in S1, learners notice that sunrise occurs ~35 minutes earlier in Moroto (eastern Uganda) than in Kisoro (southwestern Uganda), and that Uganda enjoys roughly 12 hours of daylight every month of the year unlike London or Oslo.",
                    question = "Which pair of planetary motions explains Moroto's earlier sunrise and Uganda's uniform year-round day length respectively?",
                    options = listOf(
                        "Revolution around the Sun causes earlier sunrise; ocean tides cause equal days",
                        "West-to-East axial rotation makes eastern longitudes meet sunrise first; equatorial location (4°N–1.5°S) on Earth's tilted orbit keeps day and night nearly 12 hours year-round",
                        "East-to-West rotation makes Kisoro darker; Mt. Rwenzori blocks twilight",
                        "Leap years cause early sunrises; high altitude creates 12-hour days"
                    ),
                    correctIndex = 1,
                    explanation = "Earth spins West-to-East so Moroto sees dawn before Kisoro, while proximity to 0° Equator avoids extreme summer/winter day-length swings."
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
                    scenario = "Geography learners compare field specimens collected at Kasese near Mt. Rwenzori's base (ancient folded Precambrian gneiss and schist flanked by towering fault scarps and U-shaped glacial valleys) against specimens from Bududa on Mt. Elgon (layered dark basalt, volcanic ash, and an 8-km summit caldera).",
                    question = "Which endogenic rock-and-landform pairing correctly explains the origin of Mt. Rwenzori versus Mt. Elgon?",
                    options = listOf(
                        "Both mountains formed by river silt deposition over downwarped plains",
                        "Mt. Rwenzori is a non-volcanic Block Mountain (Horst) uplifted between parallel fault zones, whereas Mt. Elgon is an extinct composite volcano built by eruptions and topped by a collapsed caldera",
                        "Mt. Rwenzori is a basaltic shield volcano, whereas Mt. Elgon is a limestone cave block",
                        "Both were formed simultaneously by wind abrasion from Lake Turkana"
                    ),
                    correctIndex = 1,
                    explanation = "Mt. Rwenzori is a fault-uplifted metamorphic Horst block; Mt. Elgon is an extinct volcano crowned by a summit caldera."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q2",
                    scenario = "Boat captains operating at Entebbe and Bukakata navigate wide, shallow bays (~40–84 m max depth) edged by indented papyrus shorelines, whereas captains at Butiaba and Kibiro dock beneath towering 300-meter rocky fault escarpments plunging abruptly into deep, elongated Lake Albert.",
                    question = "Why do Lake Victoria and Lake Albert exhibit such contrasting depths, shoreline geometries, and surrounding relief?",
                    options = listOf(
                        "Lake Victoria was excavated manually during colonial railway construction",
                        "Lake Victoria occupies a gently downwarped saucer basin between uplifted rift shoulders, whereas Lake Albert lies inside a steep-walled tectonic graben floor of the Western Rift Valley",
                        "Lake Albert was blocked by basalt lava flowing from Mt. Elgon",
                        "Lake Victoria sits inside a volcanic explosion maar crater"
                    ),
                    correctIndex = 1,
                    explanation = "Gentle crustal sagging created shallow, irregular Lake Victoria, while deep parallel faulting formed steep-sided, elongated Lake Albert."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q3",
                    scenario = "Hydrologists studying cross-sections of Rivers Katonga and Kafu in Western Uganda map broad central papyrus swamps acting as drainage divides from which water now flows sluggishly east into Lake Victoria/Kyoga and simultaneously west toward Lakes George and Albert.",
                    question = "Which major regional tectonic event produced this unusual split river reversal across Uganda?",
                    options = listOf(
                        "Rapid melting of glaciers atop Mt. Moroto in Karamoja",
                        "Uplift of the Western Rift Valley shoulders combined with central crustal downwarping of the Victoria–Kyoga plateau, ponding westward rivers backward",
                        "Construction of Nalubaale (Owen Falls) Dam at Jinja in 1954",
                        "Northeast trade wind erosion across Nakasongola"
                    ),
                    correctIndex = 1,
                    explanation = "Rising Western Rift margins tilted formerly westward-flowing rivers (Katonga, Kagera, Kafu) backward into the sagging Victoria and Kyoga basins."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q4",
                    scenario = "During fieldwork in Rubanda and Kabale, S1 students sketch Lake Bunyonyi's winding finger-like drowned inlets and 29 steep islands, noting fertile terraced slopes and nearby dormant Mufumbiro/Virunga volcanic peaks immediately to the south.",
                    question = "Which specific geomorphic sequence created Lake Bunyonyi's branching coastline and flooded hills?",
                    options = listOf(
                        "Wind deflation hollowing dry desert pans",
                        "Molten volcanic lava from the Virunga/Mufumbiro range flowed across a river valley, damming drainage water backward into tributary valleys whose hilltops became islands",
                        "Downwarping of flat central Precambrian granites",
                        "Meander cutoffs along an old alluvial floodplain"
                    ),
                    correctIndex = 1,
                    explanation = "Lava-dammed lakes form when volcanic flows block an existing dendritic valley, flooding side valleys while leaving ridge crests exposed as islands."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q5",
                    scenario = "Visitors standing on the steep circular rim of Lake Katwe inside Queen Elizabeth National Park look down upon shimmering evaporation pans where local workers harvest salt crystals despite the lake having neither an inlet river nor an outlet channel.",
                    question = "How did Lake Katwe's basin form, and why does its water remain heavily saline?",
                    options = listOf(
                        "An ox-bow lake cut off by River Semliki fed by sea tides",
                        "An explosion crater (maar) blasted by violent volcanic gas-steam eruptions, where intense Rift-floor evaporation concentrates dissolved mineral salts with no river outlet",
                        "A glacial cirque tarn carved by Rwenzori ice sheets",
                        "A downwarped freshwater basin linked directly to Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "Lake Katwe is a volcanic explosion crater; closed drainage plus high Rift-valley evaporation steadily concentrates mineral salts."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q6",
                    scenario = "Comparing soil productivity and settlement across Uganda, geographers observe dense Arabica coffee and Irish potato farming around Mbale, Bududa, and Kisoro, versus scattered pastoralism over rounded bare granite domes (inselbergs) in Nakasongola and Mubende.",
                    question = "Which geological difference accounts for the richer highland soils around Mt. Elgon and Kisoro compared to Mubende's inselbergs?",
                    options = listOf(
                        "Mt. Elgon and Kisoro sit inside saltwater coastal lagoons",
                        "Weathered young volcanic basalt and ash around Elgon and Virunga release abundant mineral nutrients and moisture-retaining loams, whereas ancient weathered Precambrian granite shields yield thinner sandy/lateritic plateau soils",
                        "Mubende experiences constant below-freezing snowfall",
                        "Granite inselbergs formed only 100 years ago from ash"
                    ),
                    correctIndex = 1,
                    explanation = "Recent volcanic ejecta weathers into fertile mineral-rich soils supporting intensive farming, unlike ancient leached granite plateau shields."
                ),
                QuizQuestion(
                    id = "geo_s1_t2_q7",
                    scenario = "When planning feeder roads across the Albertine Rift Valley around Fort Portal, Bundibugyo, and Hoima–Butiaba, civil engineers face extreme steep hair-pin escarpments, landslide-prone fault slopes, and sudden altitude drops from 1,400 m plateaus down to 620 m lake shores.",
                    question = "How do these tectonic rift landforms impact human infrastructure and economic activity in Western Uganda?",
                    options = listOf(
                        "They prevent any fishing or oil exploration along Lake Albert",
                        "Steep fault escarpments raise road construction/maintenance costs and landslide risks, yet create scenic tourism, crater lakes, hot springs (Sempaya), and mineral/petroleum traps inside deep rift sediments",
                        "Rift scarps keep temperatures colder on Lake Albert than atop Mt. Rwenzori",
                        "Faulting eliminates all hydropower waterfalls in Western Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Rifting complicates transport across scarps while rewarding Uganda with Albertine oil traps, geothermal hot springs, fisheries, and dramatic tourism landscapes."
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
                    scenario = "On a calm, hot sunny afternoon along Entebbe peninsula, learners observe moist air warming rapidly over Lake Victoria and rising vertically into towering dark anvil-shaped cumulonimbus clouds by 3:00 PM, followed by heavy localized downpours and thunder.",
                    question = "Which specific rainfall formation mechanism occurred, and what atmospheric cooling process triggers the cloud droplets?",
                    options = listOf(
                        "Relief rainfall triggered by mountain barriers blocking ocean winds",
                        "Convectional rainfall; intense surface solar heating drives warm humid air upward to expand and cool adiabatically to dew point",
                        "Temperate frontal rain along cold Arctic fronts",
                        "Glacial condensation over Lake Kyoga"
                    ),
                    correctIndex = 1,
                    explanation = "Intense tropical solar heating causes humid lake-breeze air to rise in convection currents, expand, cool adiabatically, and condense into afternoon storms."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q2",
                    scenario = "A school meteorological club in Gulu constructs a new weather station. One member suggests painting the wooden Stevenson Screen dark green to match surrounding hedges, placing it beneath a leafy mango tree, and sinking the rain gauge rim flush at ground level.",
                    question = "Why must the Geography teacher reject all three design suggestions?",
                    options = listOf(
                        "Green paint freezes mercury inside Six's thermometer",
                        "Dark paint absorbs solar heat, tree shade blocks free airflow and intercepts rain, and a flush rain-gauge rim admits ground splash-in—all corrupting true standard measurements",
                        "Stevenson screens belong indoors near chalkboards",
                        "Rain gauges must stand 3 metres high atop trees"
                    ),
                    correctIndex = 1,
                    explanation = "A white louvered screen 1.2 m over open short grass reflects radiant heat and measures true shade air, while a 30 cm raised rain-gauge rim prevents splash-in."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q3",
                    scenario = "Meteorological records show Jinja (1,150 m above sea level) averages a mean temperature of 23.0°C, whereas a highland research post higher up Mt. Elgon sits at 3,150 m above sea level (and Wagagai summit rises to 4,321 m).",
                    question = "Applying the standard Environmental Lapse Rate (6.5°C per 1,000 m), what approximate mean temperature should climbers expect at the 3,150 m research post?",
                    options = listOf("36.0°C", "16.5°C", "10.0°C", "2.0°C"),
                    correctIndex = 2,
                    explanation = "Altitude gain = 3,150 − 1,150 = 2,000 m. Cooling = (2,000 ÷ 1,000) × 6.5°C = 13.0°C. Expected mean = 23.0°C − 13.0°C = 10.0°C."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q4",
                    scenario = "An agricultural officer compares planting calendars across Uganda: farmers in Masaka sow beans twice a year (March and September), whereas farmers in Moroto (Karamoja) prepare fields for one main mid-year rainy season between April and September followed by a prolonged Nov–March dry spell.",
                    question = "What global atmospheric circulation explains Masaka's bimodal rainfall versus Moroto's unimodal regime?",
                    options = listOf(
                        "Cold Atlantic ocean currents hitting Masaka twice yearly",
                        "The seasonal north–south oscillation of the Inter-Tropical Convergence Zone (ITCZ) following the overhead Sun, crossing equatorial Masaka twice a year while reaching northern Moroto only around mid-year",
                        "Volcanic glaciers atop Moroto blocking December clouds",
                        "High-pressure ice sheets sitting permanently over Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "The ITCZ passes equatorial Uganda twice (March–May & Sept–Nov) giving bimodal peaks, whereas northern districts see a single merged rainy season when the ITCZ reaches its northern limit."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q5",
                    scenario = "Before traveling to investigate limestone quarrying in Tororo, S1 students draft measurable study objectives, prepare questionnaires for quarry supervisors, obtain permission letters, and send two scouts ahead to inspect quarry access roads and safety rules.",
                    question = "How is that advance site visit classified in fieldwork methodology, and why is it essential?",
                    options = listOf(
                        "Line transect sampling; used solely for sketching rocks",
                        "Pilot study / Reconnaissance survey; verifies site accessibility, safety hazards, permission, and refines data-collection tools beforehand",
                        "Panorama sketching; replaces interviewing",
                        "Divided bar-graph tabulation; summarizes final numbers"
                    ),
                    correctIndex = 1,
                    explanation = "A pre-fieldwork reconnaissance (pilot survey) confirms logistics, safety, and tool suitability before the full class visits."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q6",
                    scenario = "Examining wet-and-dry bulb hygrometer readings at Entebbe Weather Station after morning rain, a student reads Dry Bulb = 24°C and Wet Bulb = 23°C (tiny 1°C depression), whereas at 3:00 PM in dry Moroto Dry Bulb = 33°C and Wet Bulb = 21°C (12°C depression).",
                    question = "What do those hygrometer depressions reveal about relative humidity and evaporation rates at the two stations?",
                    options = listOf(
                        "Entebbe has dry desert air; Moroto has saturated humid air",
                        "Entebbe's tiny depression indicates very high relative humidity (nearly saturated air slowing evaporation from the wet muslin), whereas Moroto's wide depression shows dry air and rapid evaporation",
                        "Both stations have 0% relative humidity",
                        "Dry bulbs measure rainfall in millimetres"
                    ),
                    correctIndex = 1,
                    explanation = "Little cooling of the wet bulb means surrounding air already holds high moisture (high RH); rapid cooling (large depression) signals dry air."
                ),
                QuizQuestion(
                    id = "geo_s1_t3_q7",
                    scenario = "During a market fieldwork survey in Mbale, S1 students encounter three obstacles: elderly vendors speak only Lugisu, some traders suspect students are URA tax spies, and a sudden afternoon downpour threatens paper questionnaires.",
                    question = "Which practical fieldwork mitigation steps solve all three problems professionally?",
                    options = listOf(
                        "Invent imaginary prices in class and run back to the bus",
                        "Pair with a trusted local interpreter, present the school's official introductory letter politely clarifying pure academic purpose, and carry waterproof clipboards/folders and rain gear",
                        "Force reluctant vendors to answer using school prefects",
                        "Cancel all interviews whenever clouds appear"
                    ),
                    correctIndex = 1,
                    explanation = "UNEB fieldwork rubrics credit realistic field problems matched directly with respectful, practical solutions."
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
                    scenario = "During a Geography field excursion along the broad lower River Semliki plain in Bundibugyo, students map wide muddy bends where fast outer-bank undercutting narrowed a meander loop until a wet-season flood cut straight across the neck, leaving isolated crescent-shaped standing pools sealed by deposited silt.",
                    question = "Which fluvial process and landform sequence created those crescent pools?",
                    options = listOf(
                        "Explosive volcanic gas eruptions forming maar craters",
                        "Lateral erosion on outer concave banks followed by flood neck-cutoff and alluvial levee sealing, isolating an ox-bow lake",
                        "Vertical glacial plucking across Rwenzori ridges",
                        "Tectonic block faulting along the eastern plateau"
                    ),
                    correctIndex = 1,
                    explanation = "Mature/old-stage lateral erosion narrows meander necks until floodwater breaks through and silt seals off curved ox-bow lakes."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q2",
                    scenario = "On a 1:50,000 drainage map centered on Mount Elgon, streams descend outward in every direction—Sipi northwest toward Lake Kyoga, Manafwa southwest toward River Mpologoma, and Suam northeast toward Turkana—while on Uganda's central granite plateau, River Kafu tributaries join at acute branching angles like tree twigs.",
                    question = "Which pair of drainage patterns do Mount Elgon and River Kafu respectively illustrate?",
                    options = listOf(
                        "Trellis and Centripetal",
                        "Radial (radiating off a conical volcanic peak) and Dendritic (tree-like branching over uniform plateau rock)",
                        "Centripetal and Parallel",
                        "Braided and Annular"
                    ),
                    correctIndex = 1,
                    explanation = "Streams radiating off central cones form radial patterns, whereas uniform gentle slopes produce branching dendritic networks."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q3",
                    scenario = "At Sipi Falls in Kapchorwa, learners sketch a resistant dark volcanic basalt cap overlying softer crumbling rock below. Falling water churns loose boulders into a deep circular pool at the base while gradually carving backward into an upstream gorge.",
                    question = "Which river feature sits at the base of the falls, and which erosive processes drive its upstream retreat?",
                    options = listOf(
                        "Slip-off point bar formed solely by silt deposition",
                        "Plunge pool carved by hydraulic action and swirling pebble abrasion undercutting softer rock until the overhanging hard ledge collapses",
                        "Natural flood levee built by wind deflation",
                        "Estuarine delta formed in calm coastal seawater"
                    ),
                    correctIndex = 1,
                    explanation = "Hydraulic action and pebble abrasion hollow out a plunge pool beneath the resistant caprock, causing successive collapses and gorge retreat."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q4",
                    scenario = "A private developer begins tipping murram soil into Kampala's Lubigi papyrus wetland to construct a petrol station and warehouse without conducting an environmental study or consulting NEMA.",
                    question = "What vital ecosystem services are destroyed by infilling Lubigi, and which statutory rule did the developer breach?",
                    options = listOf(
                        "Desert storm generation; breached URSB company naming rules",
                        "Floodwater sponge storage and biological filtration of urban stormwater/sewage before reaching Lake Victoria; breached mandatory NEMA Environmental Impact Assessment (EIA) and wetland buffer-zone laws",
                        "Overproduction of hydroelectricity; breached 1900 Mailo land tenure",
                        "Glacial meltwater regulation; breached mining royalties"
                    ),
                    correctIndex = 1,
                    explanation = "Kampala wetlands absorb torrential runoff and bio-filter pollutants; under Uganda's National Environment Act, wetland encroachment without NEMA EIA clearance is illegal."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q5",
                    scenario = "Examining an East African drainage atlas, S2 learners trace Rivers Kagera (from southwest), Katonga (from west), and Mara/Nzoia (from east) converging from surrounding higher terrain into one shallow central depression.",
                    question = "What drainage pattern is demonstrated by rivers feeding Lake Victoria, and what single major outlet drains that basin northward?",
                    options = listOf(
                        "Radial drainage; drained by River Tana",
                        "Centripetal drainage (converging inward into a downwarped basin); drained northward at Jinja by the Victoria Nile",
                        "Trellis drainage; drained by River Congo",
                        "Parallel drainage; no outlet exists"
                    ),
                    correctIndex = 1,
                    explanation = "Inward-flowing tributaries form centripetal drainage into Lake Victoria, which exits northward via the Victoria Nile."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q6",
                    scenario = "At Murchison (Kabalega) Falls, the wide Victoria Nile accelerates through a narrow 7-metre rock cleft, plunges 43 metres into a turbulent cauldron, and then slows across a wide alluvial valley entering Lake Albert at a branching marshy mouth.",
                    question = "How does the river's dominant work shift from the gorge above Murchison Falls to its mouth on Lake Albert?",
                    options = listOf(
                        "Deposition dominates inside the 7-metre gorge; vertical rock cutting dominates at the calm lake mouth",
                        "Vigorous vertical erosion (hydraulic action/abrasion) dominates at the rocky falls/gorge, shifting to silt deposition and braided delta/marsh formation where gradient flattens into Lake Albert",
                        "Solution alone carves the gorge; wind builds the lake mouth",
                        "Glacial plucking carries silt into Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "High-energy steep drops drive vertical cutting, whereas abrupt deceleration entering still Lake Albert forces sediment deposition."
                ),
                QuizQuestion(
                    id = "geo_s2_t1_q7",
                    scenario = "Rice farmers near Doho Wetland in Butaleja and brickmakers along Nakivubo edge argue that wetlands are 'idle wasteland mosquitoes' that should be completely drained into dry farmland and industrial plots.",
                    question = "Which sustainable 'wise-use' management strategy balances community livelihoods with wetland conservation?",
                    options = listOf(
                        "Excavating deep brick pits across every square metre of swamp",
                        "Enforcing intact central papyrus bio-filter cores and 30–100 m river buffers while zoning peripheral regulated rice paddies, sustainable papyrus mat harvesting, and mudfish ponds",
                        "Spraying heavy crude oil across swamp channels",
                        "Paving over all wetlands with tarmac roads"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's wetland wise-use policy protects core hydrological filtration zones while permitting regulated non-destructive harvesting, aquaculture, and zoned perimeter farming."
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
                    scenario = "A farming cooperative in Bududa District (1,850 m above sea level on Mt. Elgon's fertile volcanic slopes) compares proposals for an export tree-crop expansion. One faction wants to plant Robusta coffee seedlings bought from Mukono, while the agricultural officer insists on Arabica coffee seedlings suited to cool 16–21°C mountain conditions.",
                    question = "Why is the agricultural officer's recommendation ecologically and economically superior for Bududa?",
                    options = listOf(
                        "Robusta coffee requires volcanic altitudes above 2,500 m",
                        "Arabica coffee thrives between 1,400–2,200 m on cool, deep, well-drained volcanic slopes like Mt. Elgon, producing high-aroma specialty beans suited to mountain smallholder terraces",
                        "Sisal and oil palm yield higher export margins at 1,850 m frost risk",
                        "Robusta beans cannot grow anywhere below 1,500 m in Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Arabica coffee needs higher cool volcanic elevations (1,400–2,200 m), whereas Robusta thrives in the warmer, lower Lake Victoria crescent (1,000–1,400 m)."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q2",
                    scenario = "Smallholder farmers living around Kakira in Jinja District plant two hectares of sugarcane on their own family plots, receiving improved disease-free seed canes, tractor ploughing on credit, agronomic extension visits, and guaranteed haulage trucks to the central crushing mill.",
                    question = "Which commercial agricultural organization model are these Jinja smallholders operating within, and what dual benefit does it create?",
                    options = listOf(
                        "Nomadic pastoralism; eliminates all fixed land boundaries",
                        "Nucleus estate and outgrower scheme; links independent family smallholders to guaranteed industrial markets, credit, and technical inputs while expanding mill cane supply",
                        "Shifting slash-and-burn cultivation; abandons fields after one season",
                        "Urban hydroponics; grows sugarcane indoors without soil"
                    ),
                    correctIndex = 1,
                    explanation = "Outgrower schemes pair a central nucleus plantation/factory (Kakira, Lugazi, Kinyara) with surrounding contract smallholders sharing inputs and reliable purchase."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q3",
                    scenario = "In Kiruhura District inside Uganda's Cattle Corridor, pastoralists who once trekked Ankole cattle 40 km daily in dry seasons now fence paddocks, excavate rainwater valley tanks, plant high-protein Brachiaria and Rhodes grass, crossbreed with Friesians, and chill milk daily at solar-powered cooperative coolers.",
                    question = "How has this ranching modernization transformed productivity and environmental sustainability across Kiruhura?",
                    options = listOf(
                        "It lowered daily milk yield per cow while spreading tick-borne East Coast Fever",
                        "Controlled paddock grazing, permanent water tanks, improved fodder, and cold-chain marketing cut trekking weight loss, curbed pasture degradation/erosion, and boosted steady commercial dairy incomes",
                        "It ended dairy processing factories in Mbarara",
                        "It forced all cattle exports to cease across East Africa"
                    ),
                    correctIndex = 1,
                    explanation = "Paddock rotation, valley tanks, improved pastures, crossbreeding, and milk coolers protect rangeland soils while multiplying dairy output."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q4",
                    scenario = "A large boarding secondary school of 950 students in Wakiso burns three full truckloads of natural forest firewood weekly over open three-stone hearths to cook posho and beans, triggering complaints from NFA rangers and heavy smoke inside the kitchen.",
                    question = "Which paired energy and forestry interventions most sustainably cut the school's deforestation footprint and fuel bill?",
                    options = listOf(
                        "Cooking in wider outdoor trenches using wet green timber",
                        "Installing insulated institutional rocket/briquette stoves (cutting fuelwood use by 50–70%) and planting a fast-growing school eucalyptus/Calliandra woodlot",
                        "Clearing nearby Mabira Forest reserve buffers secretly at night",
                        "Draining surrounding papyrus swamps to fire brick charcoal kilns"
                    ),
                    correctIndex = 1,
                    explanation = "Efficient institutional rocket stoves slash fuel demand sharply while dedicated fast-growing school woodlots supply renewable poles/fuel without raiding natural forests."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q5",
                    scenario = "Smallholder farmers on steep Kabale slopes face three simultaneous problems: intense rain washes topsoil and fertilizer down bare bean beds, families lack strong wooden stakes for climbing beans, and zero-grazed dairy goats run short of protein fodder.",
                    question = "Which single integrated land-use practice directly resolves soil loss, bean-staking, and goat nutrition together?",
                    options = listOf(
                        "Burning dry grass before rains and ploughing straight down the slope",
                        "Planting agroforestry hedgerows (such as Calliandra and Grevillea) along contour bunds to anchor terraces, supply protein fodder leaves, and yield strong stakes/firewood",
                        "Spraying double doses of chemical herbicide across every hillside",
                        "Replacing all terraces with smooth bare cattle tracks"
                    ),
                    correctIndex = 1,
                    explanation = "Contour agroforestry strips trap eroding soil behind root barriers while pruned branches yield climbing-bean stakes and protein-rich fodder."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q6",
                    scenario = "Maize growers in Masindi and Iganga lose up to 30% of their harvest income every season because they sell wet grain cheaply at harvest gate to avoid weevil damage and dangerous aflatoxin mold during damp rainy-season storage.",
                    question = "Which post-harvest infrastructure and cooperative practices solve both quality loss and forced low-price selling?",
                    options = listOf(
                        "Piling undried cobs directly onto damp earth floors under tarpaulins",
                        "Drying maize cleanly to <13.5% moisture on raised tarps/solar dryers, storing in airtight hermetic PICS bags or community silos, and selling collectively under warehouse-receipt cooperatives",
                        "Exporting moldy grain rapidly before inspection",
                        "Harvesting green maize stalks weeks before cob maturity"
                    ),
                    correctIndex = 1,
                    explanation = "Proper solar/raised drying prevents carcinogenic aflatoxin, hermetic storage kills weevils without toxins, and collective bulking secures fair prices."
                ),
                QuizQuestion(
                    id = "geo_s2_t2_q7",
                    scenario = "In Bunyoro's Bugoma and Hoima forest landscapes, tensions escalate between local farmers needing fuelwood/grazing land and NFA guards patrolling shrinking natural tropical forest boundaries.",
                    question = "Which participatory forestry model used by NFA reduces encroachment conflicts more sustainably than armed eviction alone?",
                    options = listOf(
                        "Dividing the entire natural forest reserve into permanent individual charcoal plots",
                        "Collaborative Forest Management (CFM)—signing agreements granting organized border communities legal regulated access to deadwood, honey/medicinal plants, and boundary-tree seedlings in return for joint wildfire and illegal-logging protection",
                        "Replacing ancient mahogany forest completely with monoculture concrete factories",
                        "Removing all boundary pillars so limits remain unmarked"
                    ),
                    correctIndex = 1,
                    explanation = "Collaborative Forest Management gives neighboring villages a concrete stake in forest survival, combining legal non-destructive benefits with community patrolling."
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
                    scenario = "UBOS population census statisticians present a district age–sex pyramid: the bottom three horizontal bars (ages 0–14) stretch exceptionally wide on both male and female sides, representing 48% of residents, whereas bars above age 60 taper sharply to a narrow tip.",
                    question = "Which immediate socio-economic dependency pressure must the District Council plan for based on this population structure?",
                    options = listOf(
                        "Closing primary schools and converting maternity clinics into retirement hostels",
                        "A heavy youth dependency burden requiring rapid expansion of UPE/USE classrooms, child immunization clinics, clean water, and future vocational job creation",
                        "Severe shortage of school-age youth entering the workforce over the next twenty years",
                        "Immediate population decline requiring immigration subsidies"
                    ),
                    correctIndex = 1,
                    explanation = "A broad-based expansive pyramid signals high birth rates and a huge dependent youth cohort requiring education, healthcare, and productive employment."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q2",
                    scenario = "Geography hikers ascending Mount Elgon from Bududa (1,200 m) toward Wagagai Peak (4,321 m) record four distinct ecological belts in order: cultivated banana/tropical forest, dense hollow bamboo thickets, giant lobelia/heath moorland, and finally bare frost-shattered volcanic rock.",
                    question = "Which primary climatic driver explains this vertical succession of plant communities up East Africa's high peaks?",
                    options = listOf(
                        "East-to-west changes in planetary longitude across Uganda",
                        "Steady temperature decline (~6.5°C per 1,000 m) coupled with changing orographic rainfall, wind exposure, and thinner soils with rising altitude",
                        "Daily saltwater tides pushing inland from the Indian Ocean",
                        "Human charcoal burning restricted solely to summit craters"
                    ),
                    correctIndex = 1,
                    explanation = "Falling temperature, shifting moisture zones, and harsher mountain winds with altitude produce vertical montane vegetation zonation."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q3",
                    scenario = "In Kisoro and Mbale, inherited family farms have been subdivided among six or seven siblings across generations until many plots measure barely half an acre, pushing thousands of young adults toward Wakiso and Kampala hoping for factory, construction, or boda-boda wages.",
                    question = "In East African migration analysis, how are shrinking ancestral plots versus Wakiso factory jobs respectively classified?",
                    options = listOf(
                        "Urban pull factor versus rural push factor",
                        "Rural push factor (acute land fragmentation and low farm earnings) versus urban pull factor (perceived non-farm employment and services)",
                        "Demographic dividend versus counter-urbanization",
                        "Stepwise seasonal pastoralism versus international brain drain"
                    ),
                    correctIndex = 1,
                    explanation = "Land scarcity and falling rural returns push youths off the land, while urban wages, training colleges, and amenities pull them into towns."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q4",
                    scenario = "Census data compares two Ugandan sub-regions: District X around the Lake Victoria crescent covers 2,500 km² with 1,000,000 residents, whereas semi-arid District Y in the northeast covers 4,000 km² with 160,000 residents.",
                    question = "What are the exact population densities of District X and District Y, and which geographical factors best account for the gap?",
                    options = listOf(
                        "District X = 40/km², District Y = 400/km² due to higher rainfall in District Y",
                        "District X = 400 persons/km², District Y = 40 persons/km²—reflecting District X's bimodal rainfall, fertile soils, fishing/trade hubs versus District Y's drier unimodal pastoral climate",
                        "Both districts average 100 persons/km² across equal rainfall",
                        "District X = 250 persons/km², District Y = 80 persons/km² due to Rift volcanoes"
                    ),
                    correctIndex = 1,
                    explanation = "Population Density = Population ÷ Area. X: 1,000,000 ÷ 2,500 = 400/km²; Y: 160,000 ÷ 4,000 = 40/km², shaped by rainfall reliability, soils, and economic hubs."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q5",
                    scenario = "Every rainy season in Kampala, crowded unplanned settlements erected inside former drainage valleys (such as Bwaise and Kisenyi) flood waist-deep after two hours of downpour, contaminating shallow pit latrines and trapping commuters in gridlocked taxis.",
                    question = "Which dual urban-planning strategy tackles both Kampala's localized floods and Uganda's over-concentration in one primate city?",
                    options = listOf(
                        "Concreting over the remaining Lubigi and Nakivubo wetlands for extra parking lots",
                        "Enforcing physical zoning and restoring choked drainage wetlands alongside investing in serviced industrial parks and universities in regional cities (Gulu, Mbarara, Mbale, Jinja, Arua)",
                        "Prohibiting public buses while promoting single-passenger taxis",
                        "Relocating all rural farmers directly into Kisenyi"
                    ),
                    correctIndex = 1,
                    explanation = "Restoring urban storm-drain wetlands prevents flash floods, while decentralizing industry and services to regional cities eases migration pressure on Kampala."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q6",
                    scenario = "A Ugandan district records 180,000 children aged 0–14, 200,000 economically active adults aged 15–64, and 20,000 elderly residents aged 65+. Officials want to quantify the strain placed on working-age taxpayers.",
                    question = "What is the district's age dependency ratio, and what strategic investment converts a large youth cohort into a future 'Demographic Dividend'?",
                    options = listOf(
                        "50 dependents per 100 workers; achieved by cutting secondary education budgets",
                        "100 dependents per 100 working-age adults [(180,000 + 20,000) ÷ 200,000 × 100]; converted into a dividend via quality STEM/vocational education, healthcare, lower fertility, and job creation",
                        "20 dependents per 100 workers; achieved by raising early marriage rates",
                        "200 dependents per 100 workers; solved by stopping industrial parks"
                    ),
                    correctIndex = 1,
                    explanation = "Dependency Ratio = [(Pop 0–14 + Pop 65+) ÷ Pop 15–64] × 100 = (200,000 ÷ 200,000) × 100 = 100. Educated, healthy youths entering decent jobs drive rapid growth."
                ),
                QuizQuestion(
                    id = "geo_s2_t3_q7",
                    scenario = "Comparing East African natural vegetation maps, students observe dense salt-tolerant mangrove forests along the tidal creeks of Mombasa and Lamu, broad grassy Acacia savanna across Queen Elizabeth National Park, and thorny drought-adapted scrub across northern Turkana and eastern Karamoja.",
                    question = "Which environmental variable primarily governs the stark contrast between coastal mangroves and Karamoja's thorny scrub?",
                    options = listOf(
                        "Tidal brackish coastal estuaries with silt waterlogging versus inland rain-shadow semi-aridity (<500 mm rainfall) with high evaporation",
                        "Glacial ice caps melting over Mombasa Port",
                        "Identical 2,000 mm annual rainfall across both zones",
                        "Volcanic lava flows covering all of Kenya's coast"
                    ),
                    correctIndex = 0,
                    explanation = "Mangroves specialize in salty/brackish tidal mudflats, whereas Karamoja/Turkana semi-arid scrub adapts to low erratic rainfall (<500 mm) and intense heat."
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
                    scenario = "In Mubende District, unregulated artisanal gold miners strip hillside trees, excavate 8-metre open pits beside a seasonal stream, and pour liquid mercury into pans to amalgamate fine gold before leaving flooded pits behind.",
                    question = "Which interrelated environmental hazards result from these practices, and which sustainable engineering fixes remedy them?",
                    options = listOf(
                        "Excess glacier formation; remedy by burning coal",
                        "Mercury bioaccumulation poisoning downstream food chains, stream siltation, and Anopheles malaria-breeding pits; remedy via mercury-free gravity sluices/retorts, pit backfilling, and native tree reclamation",
                        "Ozone layer thickening; remedy by deeper trenches",
                        "Soil salinization; remedy by draining Lake Victoria"
                    ),
                    correctIndex = 1,
                    explanation = "Mercury is a persistent neurotoxin entering fish and drinking water, while abandoned open pits breed mosquitoes; gravity concentration and land reclamation eliminate both."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q2",
                    scenario = "An East African Energy Summit compares electricity profiles: Uganda draws >85% of grid power from Nile River turbines (Karuma 600 MW, Isimba 183 MW, Bujagali 250 MW) plus bagasse cogeneration, whereas Kenya produces nearly half its electricity from superheated steam wells at Olkaria near Naivasha.",
                    question = "Which geological and hydrological advantages explain Uganda's hydropower strength vs Kenya's geothermal specialization?",
                    options = listOf(
                        "Uganda uses ocean tides; Kenya burns imported peat",
                        "Uganda utilizes steady Lake Victoria Nile outflow over hard-rock cascades, whereas Kenya taps tectonic heat and volcanic steam along the Eastern Rift Valley",
                        "Uganda runs nuclear plants; Kenya burns brown coal",
                        "Both depend 100% on diesel generators"
                    ),
                    correctIndex = 1,
                    explanation = "Steady Nile head/flow anchors Uganda's hydro grid (supplemented by Kakira sugarcane bagasse), while active Rift magmatism fuels Kenya's geothermal wells."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q3",
                    scenario = "A juice and food-processing firm evaluates two sites: Site A inside Kampala–Namanve Industrial Park (three-phase grid power, Northern Corridor tarmac/rail link, effluent treatment plant, dense urban buyers) vs Site B in a steep remote valley 80 km from paved roads or grid lines.",
                    question = "Beyond Namanve's clear power and market advantages, what additional factor makes Site A environmentally safer for Lake Victoria?",
                    options = listOf(
                        "Remote valleys lack sunlight for juice",
                        "Serviced industrial parks provide centralized effluent pre-treatment, tarmac transport efficiency, and flat planned plots avoiding ad-hoc wetland pollution",
                        "Namanve forbids delivery lorries",
                        "Site B sits on top of open copper mines"
                    ),
                    correctIndex = 1,
                    explanation = "Planned industrial parks cut unit logistics/power costs while clustering factories into monitored waste-treatment infrastructure."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q4",
                    scenario = "Smallholder farmers bordering Bwindi Impenetrable and Queen Elizabeth National Parks suffer night crop raids by elephants destroying banana and maize gardens, tempting some frustrated youths to guide illegal poachers.",
                    question = "Which integrated UWA conservation strategy protects crops simultaneously while turning wildlife into local parish wealth?",
                    options = listOf(
                        "Clearing natural forest around park borders",
                        "Digging deep elephant barrier trenches + installing beehive fences (yielding honey income!) + sharing 20% of UWA park-entry revenue with bordering parish schools/clinics",
                        "Arresting all farmers in Kanungu and Rubirizi",
                        "Relocating all elephants out of East Africa"
                    ),
                    correctIndex = 1,
                    explanation = "Physical/biological deterrents cut crop loss while 20% revenue sharing gives border communities direct economic incentives to report poachers."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q5",
                    scenario = "Oil rigs in Buliisa's Tilenga and Kikuube's Kingfisher fields sit beside sensitive Lake Albert fisheries and Murchison Falls delta wetlands, extracting waxy crude oil that solidifies at ambient temperatures unless kept warm inside the EACOP pipeline.",
                    question = "Why do PAU and NEMA enforce insulated heated pipelines, zero-discharge lined waste pits, and strict buffer zones around the Albertine Graben?",
                    options = listOf(
                        "To freeze crude oil solid before it reaches Tanga",
                        "To maintain crude viscosity safely without ruptures while preventing toxic drilling mud or oil spills from devastating Lake Albert fish and wildlife tourism",
                        "To stop all Nile hydropower production immediately",
                        "To prevent local Ugandans from training as engineers"
                    ),
                    correctIndex = 1,
                    explanation = "Waxy crude requires controlled heating for safe flow, while zero-discharge containment protects shared fisheries and biodiversity."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q6",
                    scenario = "At Tororo and Hima, large quarries blast limestone rock to feed rotary kilns making cement, while nearby Sukulu Hills holds huge phosphate deposits suitable for agricultural superphosphate fertilizers.",
                    question = "How does processing Tororo limestone and Sukulu phosphates domestically benefit Uganda's wider economy?",
                    options = listOf(
                        "It forces farmers to import more cement from overseas",
                        "It lowers construction and fertilizer import bills (import substitution), creates local industrial jobs, and boosts crop yields across Uganda",
                        "It eliminates the need for environmental dust filters",
                        "It converts limestone into volcanic oil"
                    ),
                    correctIndex = 1,
                    explanation = "Domestic mineral beneficiation reduces foreign-exchange drain on imported cement and fertilizers while supporting infrastructure and agriculture."
                ),
                QuizQuestion(
                    id = "geo_s3_t1_q7",
                    scenario = "In Kasese District, closed historic copper-cobalt mining left huge heaps of sulfide-rich Kilembe tailings beside River Nyamwamba, where rainwater leaching can wash copper, iron, and acidic runoff toward Queen Elizabeth wetlands.",
                    question = "Which sustainable mine-rehabilitation measure best stabilizes the Kilembe tailings against water pollution?",
                    options = listOf(
                        "Dumping tailings directly into River Nyamwamba during floods",
                        "Capping/re-grading dumps with lined drainage channels, phytoremediation planting (heavy-metal-absorbing grasses/shrubs), and safe mineral re-processing",
                        "Setting fire to the rocky tailings",
                        "Expanding open pits without retention walls"
                    ),
                    correctIndex = 1,
                    explanation = "Containment drainage, protective vegetation cover (phytoremediation), and regulated cobalt/copper recovery prevent toxic metal leaching."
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
                    scenario = "A Ugandan floriculture exporter in Wakiso cuts 4 tonnes of fresh roses at dawn and chilled Nile perch fillets from Entebbe that must reach European auctions within 24 hours before wilting or spoiling.",
                    question = "Which multimodal cold-chain link MUST the exporter use despite higher freight tariffs per kilogram?",
                    options = listOf(
                        "Lake Victoria barge via Port Bell to Mwanza then rail",
                        "Refrigerated trucks directly to Entebbe International Airport for rapid international air freight",
                        "Unrefrigerated meter-gauge cargo wagons via Malaba",
                        "Wooden canoes down the Victoria Nile"
                    ),
                    correctIndex = 1,
                    explanation = "Ultra-perishable high-value exports (fresh flowers, chilled fish fillets) justify air freight speed through Entebbe to preserve shelf life."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q2",
                    scenario = "Along the Malaba–Jinja–Kampala highway, overloaded 40-tonne clinker trucks and petrol tankers tear up asphalt surfaces, cause deadly tailbacks, and cost UNRA billions in annual repairs.",
                    question = "Which long-term freight shift lowers cost per tonne-kilometre for heavy non-perishable bulk cargo while saving Uganda's tarmac roads?",
                    options = listOf(
                        "Splitting cement bags onto motorcycles",
                        "Transferring bulk containers, cement clinker, and fuel onto Standard Gauge / upgraded railways, pipelines, and Lake Victoria wagon ferries",
                        "Closing Mombasa port permanently",
                        "Transporting steel bars by passenger airplane"
                    ),
                    correctIndex = 1,
                    explanation = "Rail, pipelines, and inland wagon ferries carry massive bulk tonnages cheaply with far lower road wear and carbon emissions."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q3",
                    scenario = "Landlocked Switzerland loads precision industrial chemicals onto multi-barge push-tows at Basel Port that glide smoothly through France, Germany, and the Netherlands directly into deep-sea container ships at Rotterdam Europort.",
                    question = "Which combined legal and engineering lessons from the Rhine Waterway can East Africa apply to Lake Victoria and cross-border rail?",
                    options = listOf(
                        "Charging punitive customs blockades at every border bridge",
                        "Binding multi-country free-navigation treaties (like the 1868 Mannheim Convention), deep dredged ports, and seamless barge-rail-road container transfers",
                        "Constructing artificial rapids across channels",
                        "Banning standardized steel shipping containers"
                    ),
                    correctIndex = 1,
                    explanation = "Cooperative riparian agreements, mechanized multimodal terminals, and channel maintenance let landlocked states compete globally."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q4",
                    scenario = "Geographers comparing the Rhine and Nile note that cargo vessels travel uninterrupted ~800 km from Basel to the North Sea, whereas no single ocean barge can sail straight from Lake Victoria to Cairo.",
                    question = "Which natural physical obstacles break continuous long-distance navigation along the Nile unlike the Rhine?",
                    options = listOf(
                        "Seasonal winter sea ice across Lake Victoria",
                        "Steep rocky waterfalls/cataracts (Owen, Bujagali, Murchison, Khartoum–Aswan) and dense floating Sudd papyrus swamps in South Sudan",
                        "Complete lack of river water south of Aswan",
                        "Coral atolls inside Lake Kyoga"
                    ),
                    correctIndex = 1,
                    explanation = "Tectonic waterfalls/rapids and vast choking Sudd marshes confine Nile shipping to isolated navigable reaches (e.g., Lake Albert, Lake Victoria)."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q5",
                    scenario = "During an El Niño drought year, an upstream Nile basin country proposes diverting massive river volumes for desert irrigation without notifying Uganda or downstream Sudan and Egypt, risking severe water-level drops.",
                    question = "Which intergovernmental organization headquartered in Entebbe exists specifically to mediate equitable, cooperative Nile management?",
                    options = listOf("Uganda National Bureau of Standards", "The Nile Basin Initiative (NBI)", "NEMA", "Civil Aviation Authority"),
                    correctIndex = 1,
                    explanation = "The 10-nation Nile Basin Initiative (secretariat in Entebbe) coordinates shared hydro, irrigation, and environmental planning peacefully."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q6",
                    scenario = "An importer in Kampala brings 50 containers from Asia. She compares Route 1: Mombasa → Nairobi → Malaba → Kampala (Northern Corridor, ~1,150 km) vs Route 2: Dar es Salaam → Mwanza → Lake Victoria wagon ferry MV Kaawa → Port Bell (Central Corridor).",
                    question = "Why is maintaining BOTH the Northern and Central Corridors strategically vital for landlocked Uganda?",
                    options = listOf(
                        "Because Dar es Salaam lies inside Uganda",
                        "Diversifying sea routes prevents economic strangulation if one corridor faces port congestion, border strikes, or floods while spurring competitive transit tariffs",
                        "Central Corridor requires zero border clearance",
                        "Northern Corridor carries only air freight"
                    ),
                    correctIndex = 1,
                    explanation = "Alternate access through both Kenyan and Tanzanian corridors gives landlocked Uganda supply security and competitive freight pricing."
                ),
                QuizQuestion(
                    id = "geo_s3_t2_q7",
                    scenario = "Before the Eldoret–Kisumu pipeline extensions and Lake Victoria oil-jetty upgrades, hundreds of fuel tankers queued weekly on narrow highways through eastern Uganda, causing frequent fiery road crashes.",
                    question = "Which specific transport advantages make pipelines superior to road tankers for refined petroleum transport?",
                    options = listOf(
                        "Pipelines carry bulky timber and bananas alongside petrol",
                        "Continuous underground flow reduces highway crashes, fuel pilferage, road damage, and weather delays once high upfront capital is laid",
                        "Pipelines require zero electricity or pumping stations",
                        "Road tankers are completely immune to traffic jams"
                    ),
                    correctIndex = 1,
                    explanation = "Despite high initial construction cost, pipelines transport liquid fuel continuously, safely, and cheaply without tearing up national roads."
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
                    scenario = "On steep volcanic ridges of Bududa District, families clear deep-rooted trees to cultivate right up to vertical slopes; after three days of torrential El Niño downpour, saturated topsoil liquefies and collapses onto lower homesteads.",
                    question = "Which combined physical trigger and human factor caused the landslide, and what sustainable intervention reduces future deaths?",
                    options = listOf(
                        "Deep earthquakes from oil drilling; solve by steeper ploughing",
                        "Deforestation removed binding tree roots on steep unstable slopes soaked by intense rain; solve via hillside agroforestry, stone terraces, and OPM planned resettlement off high-risk scarps",
                        "Glacial meltwater from Lake Victoria; solve by paving slopes",
                        "River ox-bow cutoffs; solve by burning grass"
                    ),
                    correctIndex = 1,
                    explanation = "Removing stabilizing tree roots lets saturated volcanic regolith slide; reforestation, terracing, and moving settlements off scarps save lives."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q2",
                    scenario = "A district council in Nakasongola funds two climate projects: Project A distributes solar drip-irrigation kits and drought-tolerant early cassava cuttings; Project B replaces town diesel generators with solar mini-grids and plants 20,000 indigenous trees.",
                    question = "How do climate scientists classify Project A vs Project B?",
                    options = listOf(
                        "Project A is Mitigation; Project B is Adaptation",
                        "Project A is Climate Adaptation (helping farmers cope with dry spells); Project B is Climate Mitigation (cutting root CO₂ emissions and expanding carbon sinks)",
                        "Both increase atmospheric greenhouse gases",
                        "Both are physical weathering processes"
                    ),
                    correctIndex = 1,
                    explanation = "Adaptation reduces vulnerability to existing/expected climate impacts, whereas Mitigation cuts root greenhouse gas accumulation."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q3",
                    scenario = "A Ugandan weather station records monthly means: Jan 25°C (15 mm), Feb 26°C (25 mm), Mar 25°C (90 mm), Apr 24°C (190 mm), May 23°C (160 mm), Jun 22°C (70 mm), Jul 22°C (55 mm), Aug 23°C (80 mm), Sep 24°C (120 mm), Oct 24°C (175 mm), Nov 24°C (130 mm), Dec 25°C (40 mm).",
                    question = "What are the station's Annual Temperature Range and Total Annual Rainfall, and which Ugandan climate zone does it represent?",
                    options = listOf(
                        "Range 14°C; Total 650 mm; Karamoja semi-arid",
                        "Range 4°C (26°C − 22°C); Total 1,150 mm; Southern / Lake Victoria Basin bimodal regime (peaks in Apr and Oct)",
                        "Range 22°C; Total 2,400 mm; Alpine glacier zone",
                        "Range 1°C; Total 150 mm; Sahara Desert"
                    ),
                    correctIndex = 1,
                    explanation = "26°C − 22°C = 4°C range; summing all 12 monthly rainfall totals = 1,150 mm with classic Apr/Oct equatorial bimodal peaks."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q4",
                    scenario = "In Kasese Municipality, torrential mountain storms repeatedly swell River Nyamwamba until boulder-laden floods smash bridges and flood homes erected close to the banks.",
                    question = "Which engineered structural measure stabilizes eroding riverbanks while pairing safely with land-use rules?",
                    options = listOf(
                        "Dumping loose plastic sacks inside the riverbed",
                        "Constructing wire-mesh stone gabion walls along vulnerable curves, desilting channels, and enforcing settlement-free riverbank buffers",
                        "Clearing upper Rwenzori forests to speed runoff",
                        "Blocking the river mouth with clay bricks"
                    ),
                    correctIndex = 1,
                    explanation = "Flexible stone-filled gabion baskets absorb flood-boulder impact and protect banks while buffer zoning keeps homes out of flood paths."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q5",
                    scenario = "Comparing colonial expedition maps from 1906 with 2023 satellite imagery, glaciologists measure Mount Rwenzori's equatorial ice caps shrinking from ~6.5 km² to less than 0.4 km².",
                    question = "Which global atmospheric trend explains this 117-year glacial retreat, and what downstream effect threatens Kasese farmers?",
                    options = listOf(
                        "Rapid global cooling increasing ice volume",
                        "Rising global temperatures from accumulating greenhouse gases (CO₂, CH₄), eventually reducing dry-season glacial meltwater feeding Rwenzori rivers like Mubuku",
                        "Sudden sinking of Mt. Rwenzori below sea level",
                        "Increasing snowfall across western Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Tropical mountain glaciers are sensitive thermometers of atmospheric warming; losing them disrupts steady dry-season river flow."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q6",
                    scenario = "When drawing a climograph for Moroto (unimodal 740 mm rain peaking May–Aug, Nov–Feb <15 mm/month) during a UCE practical, a learner draws temperature as vertical bars and rainfall as a jagged line both sharing one scale.",
                    question = "What standard graphical convention must the learner correct on her climograph?",
                    options = listOf(
                        "Put years instead of Jan–Dec on the X-axis",
                        "Plot monthly rainfall (mm) as vertical bars on one Y-axis and monthly mean temperature (°C) as a smooth continuous line on the opposite dual Y-axis",
                        "Omit the dry-season months",
                        "Draw both rainfall and temperature as pie slices"
                    ),
                    correctIndex = 1,
                    explanation = "Standard climographs use dual Y-axes: bar columns for rainfall totals (mm) and a smooth line curve for mean temperature (°C)."
                ),
                QuizQuestion(
                    id = "geo_s3_t3_q7",
                    scenario = "Record rainfall in 2020–2024 pushed Lake Victoria's water level higher than the 1964 peak, submerging beaches, hotels, and informal settlements built inside low-lying shoreline reserves near Entebbe, Ggaba, and Jinja.",
                    question = "What key urban-planning lesson must lakeside councils enforce as lake levels fluctuate under climate change?",
                    options = listOf(
                        "Grant permanent land titles inside submerged reed beds",
                        "Strictly enforce NEMA's shoreline buffer zone (100–200 m above high-water mark), elevate port piers, and preserve lakeside papyrus buffers",
                        "Drain Lake Victoria down by 20 metres",
                        "Build brick houses closer to open waves"
                    ),
                    correctIndex = 1,
                    explanation = "Respecting high-water shoreline setbacks and intact papyrus buffers protects communities and infrastructure during natural wet-decade surges."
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
                    scenario = "On a comparative study tour in Saskatchewan, Canada, a single family enterprise cultivates 950 hectares of flat black Chernozem prairie using GPS-steered seed drills, combine harvesters, and pneumatic augers loading grain directly into towering rail-side elevators bound for Thunder Bay on Lake Superior. Meanwhile, a smallholder family in Kabale cultivates 1.2 hectares across four fragmented hillside terraces using hand hoes and ox-ploughs.",
                    question = "Which geographical and socio-economic combination explains why the Canadian Prairies achieve far higher output per worker while East African highlands require an alternative mechanization strategy?",
                    options = listOf(
                        "Saskatchewan farms lie on terraced volcanic craters requiring hand labor",
                        "Vast glacial plains, unified large landholdings, sparse rural labor, high capital access, and integrated rail-seaway bulk logistics favor giant machinery in Canada, whereas Uganda's steep hills and small plots suit shared mini-tractors, ox-traction, and contour soil conservation",
                        "Canada experiences year-round equatorial rainfall allowing six wheat harvests annually",
                        "Kabale lacks fertile volcanic and humic soils needed for highland crop growth"
                    ),
                    correctIndex = 1,
                    explanation = "Gentle topography, large consolidated acreage, scarce labor, capital investment, and St. Lawrence bulk transport allow Prairie economies of scale, whereas Ugandan highlands require appropriate small-scale mechanization."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q2",
                    scenario = "During the 1930s on the US Great Plains, farmers ploughed under deep-rooted native prairie grasses across millions of acres to plant continuous monoculture wheat, exposing loose topsoil to fierce dry winds that blew black dust storms ('Dust Bowl') all the way to the Atlantic coast. Several Ugandan pastoral-agricultural transitions in Nakasongola and Karamoja now risk similar bare-soil wind erosion when bush is cleared indiscriminately.",
                    question = "Which integrated set of agronomic soil-conservation techniques restored the North American Prairies and directly protects dry Ugandan farm corridors?",
                    options = listOf(
                        "Deep annual disc ploughing followed by burning all crop stalks after harvest",
                        "Planting windbreak tree shelterbelts perpendicular to prevailing winds, strip cropping alternating wheat with hay, crop rotation with legumes, and zero/minimum tillage leaving protective surface stubble",
                        "Draining all seasonal wetlands and eliminating livestock completely",
                        "Applying heavy synthetic nitrates without organic mulch or cover crops"
                    ),
                    correctIndex = 1,
                    explanation = "Shelterbelts break wind speed near ground level, while zero-tillage stubble and strip/legume rotations bind soil moisture and organic humus against deflation."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q3",
                    scenario = "Before 1933, the Tennessee River Valley suffered devastating spring floods that washed stripped hillside red clay into reservoirs, left rural farms without electricity, and disrupted river barges—until the Tennessee Valley Authority (TVA) built 30+ dams alongside mass hillside reforestation, contour farming, malaria-drainage works, and fertilizer extension across seven states.",
                    question = "What critical watershed-governance principle from the TVA must Uganda apply across the River Rwizi, Manafwa, and Upper Victoria Nile basins to protect Isimba and Karuma dams?",
                    options = listOf(
                        "Construct concrete dam walls without consulting upstream hillside farmers",
                        "Treat each river basin as one integrated unit linking hydropower engineering with upper-catchment reforestation, terraced soil conservation, flood control, and rural livelihood support so silt never chokes reservoirs",
                        "Evict every farmer within 100 km of any river tributary permanently",
                        "Allow unrestricted sand mining immediately upstream of power turbines"
                    ),
                    correctIndex = 1,
                    explanation = "TVA succeeded because hydroelectric reservoirs were protected by aggressive upstream reforestation, contour farming, and community economic revitalization—preventing reservoir siltation."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q4",
                    scenario = "When deep Ruhr coal seams in Germany grew expensive and Asian steelmakers outcompeted traditional blast furnaces around Essen, Duisburg, and Dortmund in the late 20th century, regional authorities resisted abandoning the cities. Instead, they converted slag heaps into landscaped parks, built technical universities, subsidized robotics and clean logistics hubs along the Rhine–Ruhr canal network, and retrained laid-off miners.",
                    question = "What strategic industrial-planning lesson does the Ruhr restructuring offer Ugandan industrializing hubs such as Jinja, Tororo, and Kasese (post-Kilembe copper)?",
                    options = listOf(
                        "Concentrate an entire town's employment permanently on a single raw mineral extraction plant",
                        "Reinvest early extractive wealth into technical/STEM education, clean infrastructure, and high-value diversified manufacturing and logistics before primary deposits deplete",
                        "Dismantle railways and ports whenever commodity prices fluctuate downward",
                        "Ignore environmental remediation of abandoned mines and industrial effluents"
                    ),
                    correctIndex = 1,
                    explanation = "Industrial resilience requires upgrading workforce STEM skills, rehabilitating post-mining land, and diversifying into clean high-value industries before single-resource shocks hit."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q5",
                    scenario = "A private real-estate syndicate cites the Netherlands' famous Zuiderzee and Flevoland polders—reclaimed behind the 32-km Afsluitdijk seawall for high-yield horticulture and stall-fed dairy—as justification to backfill Kampala's Nakivubo and Lubigi freshwater papyrus swamps with murram for residential warehouses.",
                    question = "Why is citing Dutch polder reclamation to justify draining Kampala's inland papyrus wetlands geographically and ecologically flawed?",
                    options = listOf(
                        "Uganda lacks sufficient rainfall to sustain grass growth on drained swamp soil",
                        "The densely populated Netherlands enclosed shallow coastal saltwater bays behind sea dykes out of acute territorial scarcity, whereas Uganda's inland freshwater wetlands act as irreplaceable flood buffers and natural bio-filters purifying urban runoff before Lake Victoria drinking-water intakes",
                        "Dutch polders lie at 2,500 m above sea level inside volcanic calderas",
                        "Papyrus wetlands in Uganda generate commercial crude oil reserves"
                    ),
                    correctIndex = 1,
                    explanation = "Dutch coastal sea reclamation solved extreme land scarcity while carefully preserving inland water storage; draining Kampala's urban wetlands destroys flood attenuation and sewage filtration."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q6",
                    scenario = "Before the St. Lawrence Seaway opened in 1959, ocean vessels sailing up the St. Lawrence River halted at Montreal because fierce rapids and a 183-metre elevation jump up to Lake Superior blocked passage to steel mills in Chicago, Cleveland, and Hamilton. Engineers constructed deep dredged channels, series of hydraulic locks (such as the Welland Canal bypassing Niagara Falls), and river ice-control booms.",
                    question = "How does the St. Lawrence Seaway illustrate the overcoming of physical transport barriers compared to river navigation challenges in East Africa?",
                    options = listOf(
                        "Locks and bypassed canals permanently eliminated winter freezing across North America",
                        "Engineering locks and bypass canals overcame steep gradient breaks and waterfalls to link landlocked continental industrial hubs directly to ocean shipping—paralleling why rapids like Murchison Falls historically fragmented continuous Nile navigation",
                        "It proved inland waterways only work in tropical equatorial lakes",
                        "It replaced all freight trains across Canada with passenger ferries"
                    ),
                    correctIndex = 1,
                    explanation = "River rapids, falls, and elevation drops break continuous navigation; engineered lock canals overcame them on the St. Lawrence (though seasonal winter ice still closes it ~3 months annually), whereas East Africa relies on rail/road bypasses around Nile falls."
                ),
                QuizQuestion(
                    id = "geo_s4_t1_q7",
                    scenario = "Following the 1953 North Sea storm surge that killed over 1,800 people in Zeeland, Dutch engineers combined rigid concrete seawalls with movable storm-surge barriers (like the Maeslantkering) and later shifted toward 'Room for the River' projects—widening floodplains and lowering dykes selectively rather than simply building higher concrete embankments everywhere.",
                    question = "Which flood-resilience lesson from modern Dutch 'Room for the River' planning applies directly to flood-prone zones like Kasese's River Nyamwamba and Mbale's River Nabuyonga?",
                    options = listOf(
                        "Narrow river channels as tightly as possible with concrete shops right on the banks",
                        "Pair structural protection around critical infrastructure with wide vegetated floodplain buffers and setback zones that give seasonal floodwaters safe space to spread and slow down",
                        "Remove all upstream mountain vegetation to speed peak runoff into Lake Kyoga",
                        "Build hospitals inside dry seasonal riverbeds because floods occur infrequently"
                    ),
                    correctIndex = 1,
                    explanation = "Giving rivers room via wide vegetated floodplains and strict encroachment setbacks reduces peak flood velocity far more safely than squeezing channels between walls."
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
                    scenario = "Since the Aswan High Dam impounded Lake Nasser in 1970, Egyptian farmers along the Nile Valley cultivate three irrigated crops annually instead of one seasonal flood crop and tap 2,100 MW of hydroelectricity. However, coastal engineers report Mediterranean seawater encroaching into shrinking Nile Delta rice fields while farmers spend millions importing synthetic nitrate fertilizers.",
                    question = "How did a single river-engineering project produce both these agricultural gains and ecological drawbacks?",
                    options = listOf(
                        "Lake Nasser dried up Lake Victoria completely while cooling Mediterranean waters",
                        "Regulated perennial storage behind Aswan eliminated seasonal droughts and powered industry, yet trapped fertile alluvial silt in Lake Nasser—starving downstream floodplains of natural nutrients and reducing delta sediment deposition against sea waves",
                        "The dam reversed the Nile southward into Ethiopia's highlands",
                        "Egyptian cotton crops consumed all underground crude oil reserves"
                    ),
                    correctIndex = 1,
                    explanation = "Trapping silt behind Aswan enabled reliable perennial irrigation and hydro power, but deprived downstream soils of natural silt fertility and accelerated coastal delta erosion and salinization."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q2",
                    scenario = "During a comparative geography seminar, students examine industrial trade statistics for Japan's Tokyo–Yokohama (Keihin) and Osaka–Kobe–Kyoto (Hanshin) belts: mountainous volcanic islands with almost no domestic iron ore, bauxite, or petroleum nevertheless export high-value automobiles, robotics, precision optics, and ships worldwide.",
                    question = "Which strategic combination enabled Japan to overcome acute domestic mineral scarcity?",
                    options = listOf(
                        "Closing all seaports and prohibiting international raw-material imports",
                        "Building deep-water coastal ports on reclaimed bays to import bulk ores cheaply by supertanker, backed by abundant hydro/nuclear power, disciplined STEM education, 'Kaizen' quality control, and high-value export engineering",
                        "Converting steep mountain peaks into vast mechanized wheat prairies",
                        "Depending solely on raw timber exports to Europe"
                    ),
                    correctIndex = 1,
                    explanation = "Coastal bulk-import logistics, reliable industrial power, skilled human capital, and continuous precision innovation turn low-cost imported inputs into high-value exports."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q3",
                    scenario = "In 1980, Shenzhen on China's Pearl River Delta was a modest fishing settlement of ~30,000 people; within four decades it grew into a multi-million global electronics and logistics powerhouse after Beijing designated it a Special Economic Zone (SEZ) with serviced factory parks, deep container ports, tax holidays, and fast customs clearance.",
                    question = "How are Uganda's industrial parks at Namanve, Mbale, and Kapeeka adapting China's SEZ concept, and what complementary bottlenecks must still be solved?",
                    options = listOf(
                        "By replacing all paved roads with footpaths and banning foreign investment",
                        "By clustering serviced land, dedicated electricity substations, and tax incentives to attract factories—while needing reliable affordable power, skilled vocational technicians, and efficient Standard Gauge Rail/port links to Mombasa to match SEZ export competitiveness",
                        "By exporting exclusively unprocessed wet coffee cherries through Entebbe Airport",
                        "By abandoning domestic food production to focus only on fishing"
                    ),
                    correctIndex = 1,
                    explanation = "SEZs succeed when serviced parks pair with low-cost reliable energy, skilled labor, streamlined bureaucracy, and cheap freight corridors to seaports."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q4",
                    scenario = "In Nigeria's Niger Delta, decades of unmonitored oil spills, pipeline sabotage, and continuous routine gas flaring have blackened mangrove creeks, killed artisanal fisheries, caused acid rain over cassava plots, and fueled local militancy despite massive national petroleum earnings.",
                    question = "Which concrete regulatory and economic safeguards must govern Uganda's Albertine Graben oil and refinery operations (Tilenga, Kingfisher, Kabaale) to avoid the Niger Delta 'resource curse'?",
                    options = listOf(
                        "Exempting oil multinationals from Environmental Impact Assessments to speed extraction",
                        "Strictly banning routine gas flaring (capturing LPG/power), enforcing double-walled pipeline monitoring and produced-water treatment, funding transparent local content/community royalties, and investing revenues in agriculture, education, and roads",
                        "Closing Murchison Falls National Park and relocating all fishermen permanently",
                        "Shipping 100% of oil wealth abroad without developing domestic value addition"
                    ),
                    correctIndex = 1,
                    explanation = "Strict environmental enforcement (zero routine flaring, oil-spill containment), transparent revenue management, and reinvesting finite oil earnings into durable sectors prevent resource-curse decay."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q5",
                    scenario = "Economists comparing Uganda's coffee-led export structure with Ghana's Cocoa Triangle (Kumasi–Sunyani) observe that when international futures prices fall by 35% due to bumper harvests in Brazil or Côte d'Ivoire, smallholder incomes crash—whereas European chocolate and roasted-coffee brands earn stable high retail margins from the very same beans.",
                    question = "Which structural economic transformation protects both Uganda and Ghana from volatile raw-commodity price shocks?",
                    options = listOf(
                        "Uprooting perennial coffee and cocoa trees to import refined sugar",
                        "Investing in domestic agro-processing (roasting, instant coffee, cocoa butter/chocolate manufacture), strict quality grading, and intra-African regional trade under EAC and AfCFTA",
                        "Exporting ungraded wet beans faster at spot farm-gate prices",
                        "Dismantling farmer marketing cooperatives so middlemen set prices individually"
                    ),
                    correctIndex = 1,
                    explanation = "Local agro-value addition captures higher margins and jobs while diversified regional AfCFTA/EAC markets cushion global commodity price swings."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q6",
                    scenario = "South Africa's Witwatersrand / Gauteng (Johannesburg–Pretoria–Vereeniging) industrial belt initially grew around deep gold reefs and nearby coal basins, then expanded into iron-and-steel works, Sasol synthetic fuels, mining machinery, banking, and railways—yet today faces power blackouts, acid mine drainage contaminating streams, and mine closures.",
                    question = "What dual lesson does South Africa's PWV/Gauteng industrial experience highlight for East Africa's emerging mining and manufacturing corridors (e.g., Tororo phosphates/steel, Kilembe cobalt tailings, Karamoja marble/gold)?",
                    options = listOf(
                        "Mineral wealth automatically eliminates power grid planning and water pollution risks",
                        "Backward and forward linkages (turning minerals into machinery, chemicals, and steel) multiply urban jobs, but neglecting energy diversification and acid-mine-drainage remediation creates severe long-term ecological and economic costs",
                        "Coal mining cannot coexist with railway construction",
                        "Gold reefs permanently regenerate within five years of excavation"
                    ),
                    correctIndex = 1,
                    explanation = "Industrial linkages turn extraction into broad manufacturing capacity, yet sustainable growth requires clean energy investment and strict mine-water remediation."
                ),
                QuizQuestion(
                    id = "geo_s4_t2_q7",
                    scenario = "Over the past two decades, rapid coal-powered industrialization in northern and eastern China caused severe urban smog and river pollution, prompting Beijing to mandate strict factory emissions caps and become the world's largest installer of solar panels, wind turbines, electric vehicles, and mega-hydropower like the Three Gorges Dam.",
                    question = "Why does China's industrial-environmental pivot offer a vital 'leapfrogging' opportunity for Uganda's clean energy and transport planning?",
                    options = listOf(
                        "Uganda should first build heavy coal power plants across Wakiso before adopting hydro or solar",
                        "Because Uganda already generates most electricity from hydropower and enjoys high equatorial solar potential, it can power industrial parks, electric buses/motorcycles, and agro-processing cleanly from the outset rather than repeating costly fossil-fuel smog cycles",
                        "Three Gorges Dam proved hydropower produces zero electricity",
                        "Solar panels cannot generate current near the Equator"
                    ),
                    correctIndex = 1,
                    explanation = "Clean hydropower and solar energy let Uganda industrialize and electrify urban mobility without suffering severe coal-era air pollution."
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
                    scenario = "On a 1:50,000 Uganda Survey topographic map extract of Kapchorwa, a sub-county health clinic stands at Grid 314582 on the 1,240 m contour, while a gravity-fed water reservoir tank at Grid 350606 sits on the 1,420 m contour. A student measures the straight-line pipeline route between the two points on paper as 4.5 cm.",
                    question = "What is the average slope gradient along the proposed pipeline from the reservoir down to the health clinic?",
                    options = listOf("1 in 8", "1 in 12.5", "1 in 25", "1 in 125"),
                    correctIndex = 1,
                    explanation = "Vertical Interval (VI) = 1,420 m − 1,240 m = 180 m. Horizontal Equivalent (HE) = 4.5 cm × 500 m/cm = 2,250 m. Gradient = 180 / 2,250 = 1 / 12.5 (1 in 12.5)."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q2",
                    scenario = "Urban planners in Jinja examine a photograph captured directly downward at 90° from a survey aircraft: every street intersection forms crisp right angles, corrugated iron rooftops and roundabouts appear at uniform scale, no sky or horizon line is visible, and side walls of buildings are hidden.",
                    question = "Which photograph type are the planners analyzing, and what specific advantage and limitation does it pose compared to a ground photograph?",
                    options = listOf(
                        "Ground general-view photograph; advantage is showing vertical crop heights, limitation is blocking distant valleys",
                        "Vertical aerial photograph; advantage is minimal perspective distortion making it ideal for scaled town-plan mapping, while its limitation is hiding building heights and vertical cliff profiles",
                        "Low oblique photograph; advantage is showing horizon clouds clearly",
                        "Panoramic ground sketch; usable only for identifying soil colors"
                    ),
                    correctIndex = 1,
                    explanation = "A vertical aerial photo lacks horizon perspective distortion so distances/angles map accurately, though heights and vertical profiles are concealed."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q3",
                    scenario = "During a UCE Geography Paper 1 mock exam, a candidate looks at a scenic photograph of terraced Kigezi hills and writes: 'There are lush green crops, houses, and steep dark mountains.' The examiner awards only 1 out of 6 marks because no spatial zoning or crop/landform evidence was cited.",
                    question = "How must the candidate systematically locate and describe features to earn full UCE photograph-interpretation marks?",
                    options = listOf(
                        "Assign 6-figure Eastings and Northings directly onto the camera print",
                        "Divide the frame into a 3×3 grid (Foreground, Middleground, Background × Left, Centre, Right), identify specific observable features (e.g., terraced banana/Irish potato strips in the right middleground, nucleated homesteads in the left foreground), and deduce climate/relief from visible clues",
                        "Write district population statistics memorized from textbooks instead of visual observations",
                        "Draw a pie chart in place of a framed landscape sketch"
                    ),
                    correctIndex = 1,
                    explanation = "Photographs have no map grid coordinates; UCE examiners award marks for precise 3×3 zone referencing and visual evidence-based deduction."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q4",
                    scenario = "District engineers reviewing a 1:50,000 map sheet of Wakiso must select a site for a new regional referral hospital and boarding college. Site A (Grid 412584) lies within blue papyrus-swamp symbols beside a meandering river; Site B (Grid 446602) occupies widely spaced brown contours 400 m from an all-weather tarmac road junction; Site C (Grid 488635) sits atop a steep conical hill where 20 m contours almost touch.",
                    question = "Which site provides the soundest geographical justification, and why are the other two unsuitable?",
                    options = listOf(
                        "Site A (412584), because wetland mud lowers concrete foundation costs",
                        "Site B (446602), because wide contours indicate gentle, stable, flood-free terrain with convenient road access, whereas Site A risks flooding/malaria/NEMA violations and Site C's steep cliffs impose high earthworks and transport barriers",
                        "Site C (488635), because ambulances climb vertical escarpments rapidly",
                        "Site A (412584), because papyrus reeds supply hospital electricity directly"
                    ),
                    correctIndex = 1,
                    explanation = "Gentle well-drained relief near transport corridors minimizes construction, flooding, and vector risks while respecting wetland buffer laws."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q5",
                    scenario = "Inspecting a 1:50,000 topographic sheet along the Kampala–Gulu highway, learners notice black settlement huts strung tightly for 7 km along both road verges while wide savannas behind remain empty. Two squares east, across a dry Karamoja grazing belt, isolated homesteads appear scattered irregularly kilometers apart.",
                    question = "Which pair of settlement patterns do these two map zones illustrate, and what geographical factors explain each pattern?",
                    options = listOf(
                        "Radial settlement along the highway driven by volcanoes; nucleated settlement in the rangeland",
                        "Linear settlement along the highway attracted by transport access, roadside markets, and utility lines; dispersed settlement in the rangeland driven by extensive pastoral land use and scattered water points",
                        "Clustered mining settlement along the highway; rectangular plantation grid in Karamoja",
                        "Circular crater settlement along the highway; linear coastal fishing strip in Karamoja"
                    ),
                    correctIndex = 1,
                    explanation = "Transport arteries pull trade-oriented homes into linear ribbons, whereas pastoralism and wide farmland scatter homesteads into dispersed patterns."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q6",
                    scenario = "On a 1:50,000 Uganda Survey map sheet where each printed blue grid square measures 2 cm × 2 cm (representing 1 km² on the ground), a Forestry officer traces a protected central forest reserve covering 9 full grid squares and 10 partially covered perimeter squares.",
                    question = "Using the standard UCE square-counting method (full squares + half × partial squares), what is the approximate ground area of the forest reserve?",
                    options = listOf("9.5 km²", "14.0 km²", "19.0 km²", "28.0 km²"),
                    correctIndex = 1,
                    explanation = "Area ≈ Full squares + (Partial squares ÷ 2) = 9 + (10 ÷ 2) = 9 + 5 = 14.0 km² (since each 2 cm × 2 cm grid square on a 1:50,000 map equals 1 km²)."
                ),
                QuizQuestion(
                    id = "geo_s4_t3_q7",
                    scenario = "Examining an unfamiliar 1:50,000 East African map extract, a student spots three map symbols clustered around Grid 624318: green woodland plantation shading, a 'Coffee Factory' label beside a spur road, and a blue seasonal river flowing past contour terraces at 1,650 m elevation.",
                    question = "Which evidence-backed deduction of human economic activities follows strictly from those map symbols?",
                    options = listOf(
                        "Deep-sea marine petroleum drilling and Arctic ice fishing",
                        "Commercial highland coffee growing and primary processing, agro-forestry/timber harvesting, and linked rural road trade supported by stream water supply",
                        "Large-scale urban shipbuilding and nuclear uranium enrichment",
                        "Mechanized Canadian prairie wheat harvesting by river barges"
                    ),
                    correctIndex = 1,
                    explanation = "Map-reading deductions must cite specific printed symbols: coffee factory + 1,650 m terraces indicate highland coffee farming/processing, woodland symbols indicate forestry, and roads indicate trade."
                )
            )
        )
    )
}
