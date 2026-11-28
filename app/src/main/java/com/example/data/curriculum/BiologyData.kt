package com.example.data.curriculum

object BiologyData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "bio_s1_t1",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Cells, Microscope Use & Classification of Living Things",
            competency = "Prepare wet-mount microscope slides, calculate magnification/actual cell size, relate specialized cell structures to functions, and classify organisms using binomial nomenclature and dichotomous keys.",
            textbookSource = "NCDC Biology Learner's Book S1 (Ch. 1–3) • Fountain Secondary Biology S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Cell Organelles, Specialization & Microscope Calculations",
                    overview = "All living things are built of cells (MRS GREN life processes). Specialization modifies organelles to perform distinct physiological jobs efficiently.",
                    keyPoints = listOf(
                        "Common organelles: Nucleus (DNA/controls cell), Cytoplasm (metabolic reactions), Cell membrane (partially permeable barrier), Mitochondria (aerobic respiration -> ATP), Ribosomes (protein synthesis).",
                        "Plant-only structures: Cellulose cell wall (prevents bursting/maintains shape), Chloroplasts (chlorophyll for photosynthesis), Large permanent sap vacuole (turgor pressure).",
                        "Specialized cells: Root hair cell (long extension for large surface area, NO chloroplasts!), Red blood cell (biconcave, no nucleus, haemoglobin for O₂), Palisade mesophyll (packed with chloroplasts), Sperm cell (flagellum + acrosome enzymes + rich mitochondria).",
                        "Microscope formula (I = A × M): Magnification = Image (drawing) size ÷ Actual specimen size (convert mm -> μm by × 1,000 FIRST!). Total magnification = Eyepiece × Objective."
                    ),
                    workedExample = "A drawing of an onion cell measures 45 mm wide at magnification ×500. Find actual width in micrometres (μm):\n45 mm = 45,000 μm. Actual size = 45,000 / 500 = 90 μm.",
                    ugandaContext = "Clinicians at Ugandan health centres use light microscopes (×400–×1,000 oil immersion) to identify Plasmodium malaria parasites inside red blood cells."
                ),
                SummarySection(
                    heading = "Five Kingdoms, Binomial System & Dichotomous Keys",
                    overview = "Taxonomy classifies organisms into nested ranks (Kingdom -> Phylum/Division -> Class -> Order -> Family -> Genus -> Species) and identifies specimens via paired contrasting traits.",
                    keyPoints = listOf(
                        "Binomial Nomenclature (Carolus Linnaeus): Two Latin names—Genus (Capitalized) + species (lowercase), italicized in print or underlined separately when handwritten (e.g., Homo sapiens; Zea mays = maize; Tilapia nilotica).",
                        "Five Kingdoms: Monera/Prokaryotae (bacteria—no true nucleus/membrane-bound organelles, circular DNA), Protoctista (amoeba, paramecium, euglena, algae—single-celled eukaryotes), Fungi (chitin cell wall, hyphae/mycelium, saprophytic), Plantae (cellulose, photosynthetic), Animalia (multicellular heterotrophs, no cell wall).",
                        "Note on Viruses: Non-cellular (protein coat capsid + DNA/RNA core); do NOT fit in any kingdom because they show life only inside host cells.",
                        "Dichotomous Keys: Constructed strictly from observable structural features (e.g., 'Wings present / Wings absent', NOT variable size/colour/behaviour)."
                    ),
                    workedExample = "Arthropod Class separation in a key:\n1a. 3 pairs of legs, 3 body divisions -> Insecta (grasshopper)\n1b. More than 3 pairs of legs -> Go to 2\n2a. 4 pairs of legs, 2 body divisions (cephalothorax + abdomen) -> Arachnida (spider/tick)\n2b. Many body segments, 1 or 2 pairs of legs per segment -> Myriapoda (centipede/millipede).",
                    ugandaContext = "Uganda Wildlife Authority biologists use dichotomous keys to catalog fishes of Lake Victoria, forest insects in Budongo, and medicinal plants."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Magnification (I/A)", "Ratio of drawing/image size to actual specimen size in identical units (1 mm = 1,000 μm)."),
                KeyTerm("Prokaryote (Monera)", "Unicellular organism such as bacteria lacking a true membrane-bound nucleus."),
                KeyTerm("Dichotomous Key", "Step-by-step identification tool offering paired contrasting observable characteristics."),
                KeyTerm("Cell Specialization", "Structural adaptation of a cell (e.g., root hair, xylem, RBC) for a specific physiological role.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s1_t1_q1",
                    scenario = "In a Senior 1 Biology practical in Kampala, a learner mounts thin leaf and root-tip sections from a bean seedling under a light microscope fitted with a ×10 eyepiece and ×40 objective lens, comparing a palisade mesophyll cell with a root hair cell.",
                    question = "Calculate total magnification, identify which organelle is present in the palisade cell but ABSENT in the root hair cell, and explain why the root hair cell still needs abundant mitochondria:",
                    options = listOf(
                        "Total magnification ×400; chloroplasts are absent in underground root hairs (no light), while abundant mitochondria supply ATP for active transport of mineral ions against concentration gradients",
                        "Total magnification ×50; nuclei are absent in root hairs, while mitochondria perform photosynthesis",
                        "Total magnification ×400; cellulose cell wall is absent in root hairs",
                        "Total magnification ×4,000; vacuoles are absent in palisade cells"
                    ),
                    correctIndex = 0,
                    explanation = "Total magnification = 10 × 40 = ×400. Underground root hair cells lack chloroplasts (no sunlight) yet pack mitochondria near the membrane to fuel active ion uptake."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q2",
                    scenario = "A student sketches an onion epidermal cell measuring 48 mm long in her practical notebook after viewing a specimen whose true length measured with an eyepiece graticule is 60 μm (1 mm = 1,000 μm).",
                    question = "What magnification MUST the student write cleanly beneath her biological drawing?",
                    options = listOf("×80", "×480", "×800", "×1,250"),
                    correctIndex = 2,
                    explanation = "Convert image size to μm: 48 mm × 1,000 = 48,000 μm. Magnification = Image ÷ Actual = 48,000 ÷ 60 = ×800."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q3",
                    scenario = "During a biodiversity walk in Mukono, learners find white button mushrooms sprouting out of rotting banana stems alongside green ferns and microscopic soil bacteria. One student classifies mushrooms with ferns because both are stationary and anchored to organic debris.",
                    question = "Which combination of cell structure and nutrition separates Kingdom Fungi from Kingdom Plantae and Kingdom Monera?",
                    options = listOf(
                        "Mushrooms have cellulose walls and make glucose at night; bacteria have chloroplasts",
                        "Mushrooms are eukaryotic with CHITIN cell walls and feed saprophytically (secrete enzymes externally) without chlorophyll, unlike plants (cellulose, autotrophic) or bacteria (prokaryotic, no true nucleus)",
                        "Mushrooms are prokaryotic unicells lacking cell walls",
                        "Mushrooms belong to Protoctista because they contain hyphae"
                    ),
                    correctIndex = 1,
                    explanation = "Fungi possess chitin cell walls, eukaryotic nuclei, and saprophytic nutrition (no chlorophyll), distinguishing them from autotrophic cellulose-walled plants and prokaryotic Monera."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q4",
                    scenario = "In a UCE conservation essay, a student writes the scientific names of the lion (Panthera leo), leopard (Panthera pardus), and Ugandan maize (zea Mays), underlining each phrase with one continuous line.",
                    question = "Which biological relationship and binomial formatting correction apply to this student's work?",
                    options = listOf(
                        "Lion and leopard can interbreed to produce fertile offspring; write ZEA MAYS",
                        "Maize shares the same genus as lion; capitalize both words",
                        "Both names are correct except 'Panthera' should be lowercase",
                        "Lion and leopard belong to the SAME genus (Panthera) and family but are distinct species; maize must be written 'Zea mays' with genus capitalized, species lowercase, and each word underlined separately"
                    ),
                    correctIndex = 3,
                    explanation = "Sharing the first name (Panthera) places lion and leopard in the same genus; binomial rules require Genus capitalized, species lowercase, and separate underlining when handwritten."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q5",
                    scenario = "A veterinary student in Mbarara inspects four invertebrates collected from a cattle kraal: Specimen A (3 pairs legs, 1 pair antennae, 2 pairs wings); Specimen B (4 pairs legs, 2 body regions, 0 antennae); Specimen C (many segments, 2 pairs legs per segment); Specimen D (many segments, 1 pair legs per segment).",
                    question = "Using standard arthropod classification, identify the Class of Specimen B (cattle tick) and Specimen C (millipede):",
                    options = listOf(
                        "B = Insecta; C = Chilopoda",
                        "B = Arachnida (tick); C = Diplopoda (millipede)",
                        "B = Crustacea; C = Arachnida",
                        "B = Chilopoda; C = Insecta"
                    ),
                    correctIndex = 1,
                    explanation = "4 pairs of jointed legs, cephalothorax + abdomen, and zero antennae characterize Class Arachnida (ticks/spiders); two leg pairs per body segment identifies Class Diplopoda (millipedes)."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q6",
                    scenario = "A lab technician places a human cheek/red blood cell and a peeled epidermis strip of red onion into separate drops of pure distilled water on glass slides and observes them under ×400 after 5 minutes.",
                    question = "Why does the red blood cell swell and burst (haemolysis) while the onion cell remains intact and firm?",
                    options = listOf(
                        "The onion cell possesses a rigid outer cellulose cell wall that resists osmotic expansion (creating turgor pressure), whereas the animal cell lacks a cell wall",
                        "Water enters the red blood cell by active transport only",
                        "The onion cell membrane is impermeable to distilled water",
                        "Red blood cells contain chloroplasts that explode in light"
                    ),
                    correctIndex = 0,
                    explanation = "In hypotonic distilled water, water enters both cells by osmosis; animal cells rupture due to lack of a cell wall, whereas plant cellulose walls exert inward wall pressure."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q7",
                    scenario = "A Senior 1 learner diagnosed with viral influenza demands amoxicillin antibiotic tablets from a clinic, insisting 'both bacteria and viruses are microscopic germs'.",
                    question = "Explain structurally why viruses are excluded from all Five Kingdoms and why antibiotics like penicillin fail against viruses:",
                    options = listOf(
                        "Viruses belong to Kingdom Fungi and digest antibiotics",
                        "Viruses have huge nuclei shielded by chitin shells",
                        "Viruses are non-cellular (just DNA/RNA inside a protein coat) lacking ribosomes, cytoplasm, or cell walls, so antibiotics that target bacterial cell-wall synthesis or 70S ribosomes cannot affect them",
                        "Penicillin only kills multicellular Protoctista"
                    ),
                    correctIndex = 2,
                    explanation = "Viruses lack cellular organelles and bacterial peptidoglycan cell walls, making antibiotics completely ineffective against viral infections."
                )
            )
        ),
        StudyTopic(
            id = "bio_s1_t2",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Insects, Vectors & Soil Biology",
            competency = "Examine insect adaptations and metamorphosis, design vector control strategies for Ugandan diseases, and analyze soil texture, water retention, humus, and nitrogen fixation.",
            textbookSource = "NCDC Biology Learner's Book S1 (Ch. 4–5) • Baroque Secondary Biology S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Insect Anatomy, Metamorphosis & Disease Vectors",
                    overview = "Insects dominate terrestrial ecosystems—serving as essential crop pollinators and honey producers, or as destructive pests and disease vectors.",
                    keyPoints = listOf(
                        "Insect features: Exoskeleton (chitin), 3 body divisions (head, thorax, abdomen), 3 pairs of legs + usually 2 pairs of wings on thorax, 1 pair of antennae, compound eyes, spiracles for tracheal breathing.",
                        "Complete Metamorphosis (Holometabolous — 4 stages: Egg -> Larva -> Pupa -> Adult): Housefly (Musca domestica — transmits cholera/typhoid mechanically on hairy legs & vomit drops), Mosquito (egg raft/single -> aquatic wriggler larva breathing via siphon -> comma pupa -> adult), Butterfly.",
                        "Incomplete Metamorphosis (Hemimetabolous — 3 stages: Egg -> Nymph -> Adult): Cockroach, Grasshopper/Nsenene, Locust. Nymph resembles small wingless adult and moults (ecdysis) repeatedly.",
                        "Control vectors at weakest life stage: Pour thin oil layer / drain stagnant pools / stock fish to kill aquatic mosquito larvae; cover latrines & food to break housefly breeding."
                    ),
                    workedExample = "Anopheles vs Culex mosquito identification:\nAnopheles: eggs laid singly with air floats; larva lies PARALLEL to water surface (no long siphon); adult rests at 45° angle; transmits Plasmodium (malaria).\nCulex: eggs in floating rafts; larva hangs at an angle with long siphon; adult rests parallel to wall.",
                    ugandaContext = "Breaking mosquito and tsetse fly (Glossina — transmits Trypanosoma sleeping sickness) life cycles saves thousands of Ugandan lives annually."
                ),
                SummarySection(
                    heading = "Soil Constituents, Physical Properties & Biological Fertility",
                    overview = "Healthy soil supports root respiration, anchorage, and mineral uptake via balanced mineral particle fractions, air, water, humus, and living organisms.",
                    keyPoints = listOf(
                        "Particle sizes: Sand (2.0–0.02 mm — highest drainage/aeration, lowest water retention), Silt (0.02–0.002 mm), Clay (<0.002 mm — highest capillarity & waterlogging, lowest aeration), Loam (~40% sand, 40% silt, 20% clay + rich humus -> ideal!).",
                        "Calculating % Humus experimentally: Weigh dry soil (m₁) -> heat strongly in crucible until smoke stops (burns organic humus) -> cool & reweigh (m₂) -> % Humus = [(m₁ - m₂) / m₁] × 100%.",
                        "Soil Nitrogen Cycle microbes: Rhizobium (symbiotic inside bean/groundnut root nodules: N₂ -> NH₄⁺), Azotobacter (free-living N-fixer), Nitrosomonas & Nitrobacter (nitrifying bacteria: NH₄⁺ -> NO₂⁻ -> NO₃⁻), Pseudomonas (denitrifying bacteria in waterlogged soil: NO₃⁻ -> N₂ gas!).",
                        "Soil conservation: Contour ploughing, fanya juu terraces, mulching, crop rotation with legumes, and windbreak agroforestry."
                    ),
                    workedExample = "A 50 g oven-dried soil sample (105 °C removes water without burning humus) weighs 44 g after strong ignition to constant mass:\nHumus burned = 50 - 44 = 6 g -> % Humus = (6 / 50) × 100% = 12%.",
                    ugandaContext = "Intercropping maize with beans in Uganda naturally replenishes nitrates via Rhizobium root nodules while banana-leaf mulching preserves soil moisture."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Complete Metamorphosis", "Four-stage insect life cycle (Egg -> Larva -> Pupa -> Adult) where larva differs completely from adult."),
                KeyTerm("Rhizobium", "Mutualistic nitrogen-fixing bacteria living inside root nodules of leguminous plants."),
                KeyTerm("Denitrification", "Conversion of soil nitrates back into useless N₂ gas by anaerobic bacteria in waterlogged soils."),
                KeyTerm("Mechanical Vector", "Organism like a housefly carrying pathogens externally on hairs/mouthparts from faeces to uncovered food.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s1_t2_q1",
                    scenario = "Following heavy El Niño rains in Wakiso, malaria cases surge at a boarding school. Members of the Biology Club inspect flooded borrow pits behind the compound and observe mosquito larvae floating flat and PARALLEL to the water surface, lacking a long breathing tube.",
                    question = "Identify the mosquito genus, the pathogen it transmits, and the integrated environmental method that kills these aquatic larvae fastest:",
                    options = listOf(
                        "Culex; spreads yellow fever -> spray classroom desks daily",
                        "Anopheles; transmits Plasmodium protozoon -> drain/fill stagnant puddles or apply a thin surface oil/larvicide film (and stock larvivorous fish) while sleeping under treated nets",
                        "Aedes; transmits Vibrio cholerae -> boil drinking water only",
                        "Tsetse fly; sleeps in deep mud -> cut down banana plants"
                    ),
                    correctIndex = 1,
                    explanation = "Anopheles larvae lack long siphons so they lie parallel to the surface film; draining water or breaking surface tension/blocking spiracles suffocates larvae before adulthood."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q2",
                    scenario = "An S1 agriculture group pours 100 cm³ of water over 100 g of three oven-dried soils in cotton-plugged funnels: Soil X lets 84 cm³ drain in 1 minute; Soil Y lets only 14 cm³ drain after 10 minutes; Soil Z drains 46 cm³ steadily. They also dip open-bottom glass tubes packed with X, Y, Z into water.",
                    question = "Identify X, Y, and Z, and predict which soil shows the HIGHEST capillary water rise after 24 hours vs which is best for growing vegetables:",
                    options = listOf(
                        "X = Clay, Y = Sand, Z = Loam; X rises highest by capillarity and is best for vegetables",
                        "X = Loam, Y = Clay, Z = Sand; Z rises highest by capillarity",
                        "X = Sand, Y = Loam, Z = Clay; Y is best for drainage",
                        "X = Sand (large air spaces, fast drainage), Y = Clay (tiny pores -> HIGHEST capillary rise & waterlogging), Z = Loam (best balanced vegetable soil)"
                    ),
                    correctIndex = 3,
                    explanation = "Coarse sand drains rapidly (84 cm³) with weak capillarity; ultra-fine clay pores create the strongest capillarity rise over time but waterlog; loam balances aeration, nutrients, and drainage."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q3",
                    scenario = "A student weighs 50.0 g of fresh garden soil from Mbale, heats it in an oven at 105 °C until constant mass of 40.0 g, then ignites the dried soil strongly over a Bunsen flame in a crucible until all smoking stops and mass stays constant at 36.0 g.",
                    question = "Calculate % water in the fresh soil and % humus in the DRY soil, and explain why the oven step is limited to 105 °C first:",
                    options = listOf(
                        "Water = 20.0% (10/50); Dry Humus = 10.0% (4/40); 105 °C evaporates water completely WITHOUT burning organic humus prematurely",
                        "Water = 10.0%; Humus = 8.0%; 105 °C burns nitrogen gas",
                        "Water = 28.0%; Humus = 20.0%; 105 °C melts clay silica",
                        "Water = 20.0%; Humus = 8.0%; 105 °C turns sand into silt"
                    ),
                    correctIndex = 0,
                    explanation = "Water mass = 50 − 40 = 10 g -> (10/50)×100% = 20%. Humus burned = 40 − 36 = 4 g -> (4/40)×100% = 10%. Heating above ~110 °C initially would burn humus together with water."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q4",
                    scenario = "Maize planted in a flooded valley near Lake Kyoga turns pale yellow despite the farmer having applied NPK fertilizer weeks earlier. Laboratory tests show nearly zero nitrate ions left in the waterlogged soil.",
                    question = "Which bacterial process destroyed the soil nitrates, and what soil management practice prevents this loss?",
                    options = listOf(
                        "Nitrogen fixation by Rhizobium; add extra water",
                        "Nitrification by Nitrosomonas; cover plot with black polythene",
                        "Denitrification by anaerobic bacteria (Pseudomonas) converting NO₃⁻ into escaping N₂ gas; dig drainage trenches/channels to restore soil oxygen",
                        "Saprophytic decay by mushrooms; add common salt"
                    ),
                    correctIndex = 2,
                    explanation = "Waterlogging displaces soil air, creating anaerobic conditions where denitrifying bacteria convert nitrates into N₂ gas; draining excess water restores aerobic nitrification."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q5",
                    scenario = "During a sanitation campaign in Gulu, health prefects trace how houseflies (Musca domestica) spread cholera while cockroaches infest food cupboards. One prefect claims both insects develop through identical nymph stages.",
                    question = "Correct the prefect's biology and explain how covering pit latrines targets the housefly's feeding larval stage:",
                    options = listOf(
                        "Houseflies undergo incomplete metamorphosis; nymphs live underwater",
                        "Houseflies undergo COMPLETE metamorphosis (Egg -> Maggot/Larva -> Pupa -> Adult) with maggots feeding on decaying faeces, whereas cockroaches undergo INCOMPLETE metamorphosis (Egg -> Nymph -> Adult)",
                        "Cockroaches undergo complete metamorphosis while houseflies skip the pupa stage",
                        "Neither insect transfers pathogens mechanically"
                    ),
                    correctIndex = 1,
                    explanation = "Houseflies are holometabolous (4 distinct stages, maggot larvae breed in rotting waste), whereas cockroaches are hemimetabolous (3 stages, wingless nymphs resemble adults)."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q6",
                    scenario = "Farmers in Masaka intercrop beans between rows of maize and notice pink swellings (nodules) on the bean roots. After harvesting beans and ploughing bean residues in, the next maize crop grows dark green without buying urea.",
                    question = "Name the symbiotic bacterium inside the bean root nodules and describe the exact two-way nutritional benefit:",
                    options = listOf(
                        "Rhizobium bacteria convert atmospheric N₂ gas into usable ammonium/nitrates for the plant, while the bean plant supplies sugars/carbohydrates and anaerobic shelter to the bacteria",
                        "Azotobacter eats maize roots in parasitism",
                        "Nitrosomonas converts nitrates into oxygen gas",
                        "Fungal hyphae fix carbon dioxide directly into starch"
                    ),
                    correctIndex = 0,
                    explanation = "Root-nodule Rhizobium displays classic mutualism: converting inert N₂ into plant-usable nitrogen compounds in exchange for photosynthetic glucose."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q7",
                    scenario = "To measure soil air volume in an S1 practical, a student places 100 cm³ of dry soil into a measuring cylinder, pours in 100 cm³ of water, and stirs thoroughly until air bubbles stop escaping. The final water meniscus stands at 172 cm³ instead of 200 cm³.",
                    question = "Calculate the percentage of air by volume in the dry soil sample:",
                    options = listOf("14%", "20%", "28%", "72%"),
                    correctIndex = 2,
                    explanation = "Expected total without air = 100 + 100 = 200 cm³. Displaced air volume = 200 − 172 = 28 cm³ -> (28 ÷ 100) × 100% = 28% air."
                )
            )
        ),
        StudyTopic(
            id = "bio_s1_t3",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Transport Across Membranes, Enzymes & Nutrition",
            competency = "Investigate osmosis, diffusion, and active transport quantitatively, conduct biochemical food tests, and explain enzyme specificity and human/plant nutrition.",
            textbookSource = "NCDC Biology Learner's Book S1 (Ch. 6–8) • MK Secondary Biology S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Diffusion, Osmosis, Plasmolysis & Active Transport",
                    overview = "Membrane transport maintains cell turgor in crops, mineral absorption in root hairs, and gas exchange in alveoli.",
                    keyPoints = listOf(
                        "Diffusion: net passive movement of solute/gas molecules down a concentration gradient (rate rises with larger concentration gradient, higher temperature, thinner membrane, larger surface area).",
                        "Osmosis: net movement of WATER molecules from high water potential (dilute solution/distilled water) to low water potential (concentrated sugar/salt) across a selectively permeable membrane.",
                        "Plant vs Animal cells in solutions: In distilled water -> plant cell becomes TURGID (cell wall prevents bursting!), while red blood cell swells and BURSTS (haemolysis). In concentrated sucrose -> plant cell loses water and PLASMOLYZES (cytoplasm pulls away from wall); RBC shrinks (crenation).",
                        "Active Transport: ATP-dependent carrier-protein movement AGAINST concentration gradient (inhibited by cyanide/lack of O₂, e.g., root hairs absorbing nitrates, gut villi absorbing glucose)."
                    ),
                    workedExample = "Potato strip experiment: 50 mm cylinder in distilled water grows to 54 mm (+8% gain, firm/turgid); identical strip in 1.0 M sucrose shrinks to 45 mm (-10% loss, soft/flaccid). The isotonic concentration where length change = 0% equals the cell sap concentration!",
                    ugandaContext = "Over-applying strong artificial fertilizer dry against young tomato stems creates a hypertonic soil solution that draws water OUT of roots by osmosis, wilting ('burning') seedlings."
                ),
                SummarySection(
                    heading = "Enzymes, Biochemical Food Tests & Digestive Pathway",
                    overview = "Enzymes are biological protein catalysts whose 3D active site matches specific substrates ('Lock and Key' hypothesis).",
                    keyPoints = listOf(
                        "Enzyme properties: Specific to one substrate; work fastest at optimum temperature (~37–40 °C in humans; DENATURED irreversibly >50 °C as active site loses shape!) and optimum pH (Pepsin in stomach = pH 2; Salivary amylase = pH 7; Pancreatic lipase/trypsin = pH 8).",
                        "Food Test Summary: Starch (Iodine -> Blue-black); Reducing sugar e.g., glucose/maltose (Benedict's + boil -> Blue->Green->Yellow->Brick-red ppt); Non-reducing sugar e.g., sucrose (boil with HCl to hydrolyze -> neutralize with NaHCO₃ -> Benedict's + boil -> Brick-red); Protein (Biuret NaOH + CuSO₄ -> Purple/Violet); Lipid (Ethanol + water -> Milky-white emulsion; or translucent grease spot).",
                        "Human digestion: Mouth (salivary amylase: starch -> maltose); Stomach (HCl kills bacteria & activates pepsin: proteins -> polypeptides); Duodenum (Bile emulsifies fats into tiny droplets increasing surface area; pancreatic amylase, trypsin, lipase); Ileum (peptidases -> amino acids, maltase/sucrase/lactase -> monosaccharides; absorbed by long folded VILLI with thin 1-cell epithelium, lacteal for fats, capillary network for glucose/amino acids)."
                    ),
                    workedExample = "Testing an unknown drink containing ONLY sucrose: Direct Benedict's test stays BLUE (sucrose is non-reducing!). Boil with dilute HCl (splits sucrose into glucose + fructose), neutralize excess acid with NaHCO₃, re-test with Benedict's + heat -> BRICK-RED!",
                    ugandaContext = "Deficiency disorders in Uganda—Kwashiorkor (severe protein lack: swollen belly, reddish hair), Marasmus (total energy/protein starvation), Goitre (iodine lack), Anaemia (iron lack)—are prevented by balanced local diets of beans, silverfish (mukene), greens, and posho."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Plasmolysis", "Shrinkage of cytoplasm and cell membrane away from the plant cell wall due to osmotic water loss."),
                KeyTerm("Denaturation", "Irreversible alteration of an enzyme's 3D active site shape by extreme heat or pH."),
                KeyTerm("Emulsification", "Physical breakdown of large fat globules into tiny droplets by bile salts to speed up lipase digestion."),
                KeyTerm("Non-Reducing Sugar", "Sugar such as sucrose requiring acid hydrolysis before giving a positive brick-red Benedict's test.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s1_t3_q1",
                    scenario = "A Senior 1 class in Soroti cuts uniform 50.0 mm potato cylinders, blots them dry, and submerges them for 60 minutes in sucrose solutions: 0.0 M -> 55.0 mm (rigid); 0.2 M -> 52.5 mm (firm); 0.4 M -> 50.0 mm; 0.6 M -> 47.0 mm (soft); 0.8 M -> 44.0 mm (flaccid).",
                    question = "Calculate the percentage length change in 0.8 M sucrose, deduce the potato cell sap concentration, and explain the microscopic state of cells in 0.8 M:",
                    options = listOf(
                        "+10% change; sap = 0.2 M; cells became turgid",
                        "-12% length change; sap ≈ 0.4 M (isotonic, 0% change); in 0.8 M water moved out by osmosis causing cytoplasm to shrink away from cell walls (plasmolysis)",
                        "-6% length change; sap = 0.8 M; cells burst via haemolysis",
                        "-12% length change; sucrose entered potato cells by active transport"
                    ),
                    correctIndex = 1,
                    explanation = "Length change in 0.8 M = (44.0 − 50.0)/50.0 × 100% = -12%. Zero net change at 0.4 M indicates isotonic sap; hypertonic 0.8 M induces plasmolysis."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q2",
                    scenario = "A nutrition analyst tests clarified sugarcane extract in Jinja: Iodine stays brown; Biuret stays blue; direct boiling with Benedict's stays blue. She then boils a fresh portion with dilute HCl, cools, adds excess NaHCO₃ powder until effervescence stops, and boils with Benedict's—forming a heavy brick-red precipitate.",
                    question = "Identify the sugar present and explain WHY adding NaHCO₃ after HCl boiling is strictly necessary before the second Benedict's test:",
                    options = listOf(
                        "Maltose; NaHCO₃ cools the test tube",
                        "Starch; NaHCO₃ turns iodine brick-red",
                        "Non-reducing sugar (sucrose hydrolyzed by HCl into glucose + fructose); NaHCO₃ neutralizes the leftover HCl because Benedict's reagent ONLY reacts in ALKALINE conditions",
                        "Lipid; NaHCO₃ emulsifies sucrose"
                    ),
                    correctIndex = 2,
                    explanation = "Acid hydrolyzes non-reducing sucrose into reducing monosaccharides, and Benedict's copper(II) reduction requires an alkaline medium so residual HCl must first be neutralized."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q3",
                    scenario = "To investigate enzyme specificity and environment, a group sets up four tubes with 2 cm³ cloudy egg-white suspension + enzyme: Tube 1 (Pepsin + HCl, pH 2, 37 °C -> clears in 8 min); Tube 2 (Pepsin + NaHCO₃, pH 9, 37 °C -> stays cloudy); Tube 3 (Boiled Pepsin + HCl, pH 2, 37 °C -> stays cloudy); Tube 4 (Salivary amylase + HCl, pH 2, 37 °C -> stays cloudy).",
                    question = "What distinct conclusion is proven by comparing Tube 1 against Tube 2, Tube 3, and Tube 4 respectively?",
                    options = listOf(
                        "Tube 2 proves Pepsin requires acidic pH 2; Tube 3 proves boiling permanently DENATURES the enzyme's 3D active site; Tube 4 proves enzyme SUBSTRATE SPECIFICITY (amylase cannot digest protein)",
                        "HCl digests egg white alone without any enzyme",
                        "Pepsin works fastest at 90 °C and pH 9",
                        "Amylase turns protein directly into maltose"
                    ),
                    correctIndex = 0,
                    explanation = "Together the four tubes demonstrate optimum pH (pH 2 vs 9), thermal denaturation of tertiary active-site shape (boiled control), and lock-and-key substrate specificity."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q4",
                    scenario = "At a rural health outreach in Pallisa, two malnourished toddlers arrive: Child A (20 months, weaned onto plain cassava/maize porridge) has swollen belly/ankles (oedema), patchy skin, and sparse reddish hair; Child B (9 months, prolonged starvation) is severely wasted with wizened skin-and-bones face and NO oedema.",
                    question = "Diagnose Child A and Child B accurately and prescribe sustainable local dietary recovery:",
                    options = listOf(
                        "Child A has scurvy; Child B has goitre -> feed only citrus juice",
                        "Child A has rickets; Child B has anaemia -> avoid sunlight",
                        "Both have cholera -> give plain boiled water",
                        "Child A has Kwashiorkor (severe protein deficiency); Child B has Marasmus (total energy + protein starvation) -> gradually introduce energy- and protein-rich local blends (milk, pounded mukene silverfish, groundnut paste, beans, mashed eggs)"
                    ),
                    correctIndex = 3,
                    explanation = "Protein-poor high-starch weaning causes oedematous Kwashiorkor (Child A), whereas severe calorie-and-protein deficit causes wasted non-oedematous Marasmus (Child B)."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q5",
                    scenario = "Physiologists measure root-hair uptake of nitrate ions (NO₃⁻) and water in young maize roots while varying dissolved oxygen: at 21% O₂, nitrate uptake is 4.5 mg/h; when oxygen is flushed out with pure N₂ (0% O₂), nitrate uptake drops to 0.4 mg/h while passive water uptake continues.",
                    question = "Explain the sharp drop in nitrate uptake alongside continued water movement:",
                    options = listOf(
                        "Nitrate enters by osmosis, which needs oxygen",
                        "Root hairs absorb nitrates against a concentration gradient via ACTIVE TRANSPORT requiring ATP from aerobic respiration, whereas water enters passively by OSMOSIS",
                        "Nitrogen gas combines with water to plug xylem vessels",
                        "Mitochondria dissolve when oxygen is absent"
                    ),
                    correctIndex = 1,
                    explanation = "Depriving cells of oxygen halts aerobic ATP production needed by carrier proteins for active ion transport, while passive osmosis down a water-potential gradient needs no ATP."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q6",
                    scenario = "A student incubates three tubes of full-cream milk + universal indicator (initially green, pH 7.5) at 38 °C: Tube A (milk + pancreatic lipase + bile salts); Tube B (milk + pancreatic lipase + water); Tube C (milk + boiled lipase + bile salts). Tube A turns red fastest, Tube B slowly, Tube C stays green.",
                    question = "Why does the indicator turn red, and why did bile salts make Tube A turn red MUCH faster than Tube B?",
                    options = listOf(
                        "Lipase converts lactose into HCl directly",
                        "Bile salts digest proteins into amino acids",
                        "Lipase hydrolyzes lipids into FATTY ACIDS and glycerol (lowering pH -> red); bile salts EMULSIFY large fat globules into tiny droplets, vastly increasing surface area for lipase collision",
                        "Bile salts act as enzymes with a pH 2 active site"
                    ),
                    correctIndex = 2,
                    explanation = "Bile contains no enzymes—it emulsifies lipids physically so lipase breaks down triglycerides into acidic fatty acids far more rapidly."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q7",
                    scenario = "A patient loses 70% of her ileum (small intestine) after emergency surgery, leaving only the stomach and large intestine intact. Despite eating nutritious meals, she suffers rapid weight loss and vitamin deficiencies.",
                    question = "Which structural features of the lost ileum villi normally maximize nutrient absorption into blood and lymph?",
                    options = listOf(
                        "Millions of folded villi + microvilli (huge surface area), 1-cell-thick epithelium (short diffusion path), dense capillary beds (absorbing glucose/amino acids via hepatic portal vein), and central lacteals (absorbing fats)",
                        "Thick waterproof keratin walls and dead lignified xylem tubes",
                        "Gastric pits secreting strong HCl and pepsin",
                        "Muscular valve rings storing faeces before egestion"
                    ),
                    correctIndex = 0,
                    explanation = "Villi and microvilli give enormous surface area across a 1-cell epithelium closely backed by blood capillaries and lacteals for rapid passive/active absorption."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "bio_s2_t1",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Photosynthesis & Transport in Flowering Plants",
            competency = "Investigate limiting factors of photosynthesis, trace leaf structure adaptations, and explain xylem transpiration pull and phloem translocation.",
            textbookSource = "NCDC Biology Learner's Book S2 (Ch. 1–2) • Fountain Secondary Biology S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Photosynthesis Equation, Leaf Adaptations & Limiting Factors",
                    overview = "Photosynthesis converts solar energy into chemical glucose: 6CO₂ + 6H₂O --(light & chlorophyll)--> C₆H₁₂O₆ + 6O₂.",
                    keyPoints = listOf(
                        "Two stages: Light-dependent stage (splits water 'photolysis' in chlorophyll grana -> releases O₂ + ATP/NADPH); Light-independent/Calvin stage (fixes CO₂ into glucose in stroma).",
                        "Testing a leaf for starch: (1) Boil in water 2 min (kills cells & stops enzymes), (2) Boil in ethanol inside water bath—NO naked flame! (dissolves chlorophyll), (3) Rinse in warm water (softens brittle leaf), (4) Add Iodine -> blue-black where starch was made.",
                        "Controlled experiments: Variegated leaf proves chlorophyll needed; Black foil strip proves light needed; Soda lime / KOH solution absorbs CO₂ to prove CO₂ needed.",
                        "Limiting factors (Blackman): Light intensity, CO₂ concentration, and Temperature—raising one factor speeds photosynthesis ONLY until another factor becomes limiting."
                    ),
                    workedExample = "Leaf mineral nutrition: Magnesium (Mg²⁺) is essential to build the chlorophyll molecule (lack -> yellowing/chlorosis between veins); Nitrate (NO₃⁻) builds amino acids & proteins for growth.",
                    ugandaContext = "Greenhouse tomato farmers in Wakiso balance ventilation (CO₂ supply), shading, and watering so no limiting factor bottlenecks crop yield."
                ),
                SummarySection(
                    heading = "Xylem Transpiration Pull & Phloem Translocation",
                    overview = "Vascular bundles move water/minerals upward through dead lignified xylem vessels and transport sucrose/amino acids bidirectionally in living phloem sieve tubes.",
                    keyPoints = listOf(
                        "Xylem (dead hollow tubes strengthened with spiral/ringed LIGNIN, no end walls): transports water + minerals UPWARD only via transpiration pull (cohesion-tension) + root pressure.",
                        "Phloem (living sieve-tube elements with perforated sieve plates + nucleated companion cells): translocates sucrose & amino acids UP and DOWN from sources (leaves) to sinks (roots, tubers, fruits) using ATP.",
                        "Transpiration factors (measured with a POTOMETER — cut shoot underwater to prevent air bubbles!): Rate INCREASES with higher temperature, faster wind, lower humidity, higher light intensity (opens stomata).",
                        "Xerophyte adaptations in dry Karamoja: thick waxy cuticle, sunken stomata, rolled leaves, spines (cacti), deep roots."
                    ),
                    workedExample = "Ringing (girdling) experiment: Removing a complete bark ring (containing outer phloem, leaving inner xylem intact) causes swelling ABOVE the ring due to accumulated sucrose, while water still reaches leaves—proving phloem carries sugars downward!",
                    ugandaContext = "Planting trees in drought-prone cattle corridors uses shade/mulch right after transplanting so transpiration loss does not outpace new root water uptake."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Potometer", "Apparatus measuring rate of water uptake by a leafy shoot as an estimate of transpiration rate."),
                KeyTerm("Translocation", "Energy-requiring bidirectional transport of organic nutrients (sucrose, amino acids) in phloem."),
                KeyTerm("Limiting Factor", "Environmental factor in shortest supply that restricts the rate of photosynthesis."),
                KeyTerm("Lignin", "Tough waterproof polymer thickening xylem walls to prevent collapse under negative transpiration tension.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s2_t1_q1",
                    scenario = "After destarching a potted variegated Coleus plant (green centre, white margins) in darkness for 48 hours, an S2 student clips black foil across half of Leaf A and seals half of Leaf B inside a sunlit flask containing KOH pellets. After 6 hours in sunlight, she tests both leaves with iodine.",
                    question = "Predict the iodine colours on (1) white margins of Leaf A, (2) green foil-covered band of Leaf A, and (3) green leaf tip inside Leaf B's KOH flask:",
                    options = listOf(
                        "Only the green exposed parts turn blue-black; ALL THREE test areas stay yellowish-brown because they respectively lacked chlorophyll (white margin), light (foil strip), and CO₂ (absorbed by KOH)",
                        "White margins turn blue-black because sucrose diffuses sideways",
                        "The KOH tip turns blue-black because potassium boosts enzymes",
                        "All leaf parts stay brown because 48 hours killed the plant"
                    ),
                    correctIndex = 0,
                    explanation = "Photosynthesis cannot form starch if ANY single requirement—chlorophyll (variegated white edge), light (foil mask), or CO₂ (removed by KOH)—is missing."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q2",
                    scenario = "In a Mukono orchard, a gardener accidentally rings (girdles) a 4 cm strip of outer bark completely around a mango branch, severing phloem sieve tubes while leaving the inner woody xylem intact. Over 3 weeks, fruits beyond the cut grow unusually sweet while bark directly ABOVE the cut swells, before the branch eventually weakens.",
                    question = "Account for BOTH the bark swelling/fruit sweetness above the ring and why girdling a main trunk eventually kills the entire tree:",
                    options = listOf(
                        "Blocking phloem traps downward-moving sucrose above the ring (causing tissue swelling and concentrated sugars toward leaves/fruits above), while starving roots below of respiratory sugars until roots die and water uptake fails",
                        "Cutting bark destroys xylem immediately so leaves wilt within 1 hour",
                        "Xylem carries sucrose upward into the swollen ring",
                        "Phloem transports mineral nitrates downward from sunlight"
                    ),
                    correctIndex = 0,
                    explanation = "Outer phloem carries sucrose down to roots (ringing causes accumulation above and root starvation below); inner xylem keeps water flowing upward until dead roots stop absorbing water."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q3",
                    scenario = "An S2 group measures water uptake of four identical leafy hibiscus shoots in bubble potometers over 10 minutes: Shoot 1 (still room air: 12 mm/min); Shoot 2 (electric fan wind: 27 mm/min); Shoot 3 (covered in clear humid polythene bag: 3 mm/min); Shoot 4 (Vaseline smeared ONLY over lower leaf surface: 1.5 mm/min).",
                    question = "Explain why Shoot 2 rose fastest while Shoot 4 dropped near zero even though its upper leaf surfaces remained completely uncovered:",
                    options = listOf(
                        "Fan wind freezes xylem; upper surfaces absorb rain",
                        "Polythene bag stops sunlight entering chlorophyll",
                        "Wind sweeps away moist air around leaves steepening the diffusion gradient (Shoot 2 = 27 mm/min), whereas dicot hibiscus stomata lie almost exclusively on the LOWER epidermis, so Vaseline on the underside sealed nearly all transpiration pores (Shoot 4)",
                        "Vaseline on the lower epidermis blocked active sugar translocation"
                    ),
                    correctIndex = 2,
                    explanation = "Moving air maintains a steep water-vapour gradient outside stomata; dicot leaves pack stomata on the shaded underside, so smearing petroleum jelly below nearly halts water vapour loss."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q4",
                    scenario = "During a leaf starch test, a learner writes these four steps: (1) Dip leaf in boiling water 2 minutes; (2) Place leaf in ethanol tube inside a hot water bath with Bunsen burner turned OFF; (3) Rinse decolourized leaf in warm water; (4) Flood with iodine solution.",
                    question = "State the exact biological/safety reason for Step 1, Step 2, and Step 3:",
                    options = listOf(
                        "Step 1 extracts chlorophyll; Step 2 breaks cellulose; Step 3 dissolves starch",
                        "Step 1 freezes stomata; Step 2 boils starch; Step 3 cools ethanol",
                        "Step 1 removes iodine; Step 2 opens phloem; Step 3 kills fungi",
                        "Step 1 kills cells and ruptures membranes/denatures enzymes; Step 2 extracts green chlorophyll safely without igniting flammable ethanol; Step 3 washes off ethanol and softens the brittle leaf for iodine penetration"
                    ),
                    correctIndex = 3,
                    explanation = "Boiling water halts reactions and makes membranes permeable; indirect water-bath heating prevents ethanol fire; warm water restores softness after ethanol dehydration."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q5",
                    scenario = "Hydroponic tomato plots in Wakiso receive different nutrient media: Plot 1 gets complete NPK+Mg; Plot 2 lacks Nitrogen (NO₃⁻); Plot 3 lacks Magnesium (Mg²⁺). Plot 2 stays severely stunted with uniformly pale yellow leaves; Plot 3 grows moderately tall but shows yellowing specifically between green leaf veins.",
                    question = "Relate the distinct symptoms in Plot 2 and Plot 3 to the molecular roles of NO₃⁻ and Mg²⁺:",
                    options = listOf(
                        "NO₃⁻ builds chlorophyll ring directly; Mg²⁺ makes glucose",
                        "NO₃⁻ supplies nitrogen for amino acids/proteins (lack -> severe stunting); Mg²⁺ forms the central atom of the chlorophyll molecule (lack -> interveinal chlorosis)",
                        "Both ions are required only for opening stomata",
                        "Mg²⁺ supplies energy ATP while NO₃⁻ forms cellulose walls"
                    ),
                    correctIndex = 1,
                    explanation = "Nitrates supply nitrogen needed for all proteins/enzymes and nucleic acids (stunted growth when scarce), whereas magnesium sits at the core of chlorophyll (yellowing between veins)."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q6",
                    scenario = "Inside a glasshouse in Entebbe, researchers measure Pondweed O₂ bubble rate while increasing CO₂ from 0.03% to 0.15%: at dim light (100 lux) bubble rate stays flat at 8 bubbles/min; at bright light (5,000 lux) bubble rate surges from 22 to 48 bubbles/min before levelling off.",
                    question = "Interpret these curves using Blackman's Law of Limiting Factors:",
                    options = listOf(
                        "At 100 lux, LIGHT INTENSITY is the limiting factor so extra CO₂ cannot increase rate; at 5,000 lux, CO₂ initially limited the rate until another factor (e.g., temperature/light saturation) became limiting",
                        "Carbon dioxide slows photosynthesis whenever light is bright",
                        "At 100 lux, pondweed stops respiring completely",
                        "Oxygen bubbles prove temperature is the only limiting factor"
                    ),
                    correctIndex = 0,
                    explanation = "Raising CO₂ boosts photosynthesis ONLY when light is sufficient; at 100 lux light bottlenecks the light-dependent stage regardless of CO₂ concentration."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q7",
                    scenario = "Botanists compare an Acacia/Euphorbia plant from semi-arid Karamoja with a water lily from Lake Kyoga. The Karamoja specimen shows tiny sunken stomata inside hairy pits, thick waxy cuticle, and green fleshy stems with needle-like spines.",
                    question = "Explain how TWO of those Karamoja xerophyte adaptations specifically conserve water without stopping CO₂ uptake completely:",
                    options = listOf(
                        "Thick cuticle blocks photosynthesis; spines store rainwater outside",
                        "Sunken stomata open only under water",
                        "Sunken hairy pits trap a still humid microclimate around stomata (reducing vapour diffusion gradient while keeping pores open for CO₂), and thick waxy cuticle blocks cuticular water evaporation",
                        "Fleshy stems pump water downward through phloem"
                    ),
                    correctIndex = 2,
                    explanation = "Trapping moist air inside sunken hairy stomatal pits narrows the water-vapour gradient while still letting CO₂ diffuse in, and reduced leaf surface + thick cuticle slash evaporation."
                )
            )
        ),
        StudyTopic(
            id = "bio_s2_t2",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Mammalian Circulation, Blood & Gas Exchange",
            competency = "Trace double circulation through heart chambers and blood vessels, relate blood cell roles to immunity and clotting, and explain breathing mechanics and respiration.",
            textbookSource = "NCDC Biology Learner's Book S2 (Ch. 3–4) • Baroque Secondary Biology S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Heart Double Circulation, Blood Vessels & Blood Components",
                    overview = "Mammals use double circulation (pulmonary loop to lungs + systemic loop to body) to maintain high oxygenated pressure to active tissues.",
                    keyPoints = listOf(
                        "Heart path: Vena cava -> Right Atrium -> Tricuspid valve -> Right Ventricle -> Pulmonary Artery (deoxygenated!) -> Lungs -> Pulmonary Vein (oxygenated!) -> Left Atrium -> Bicuspid (Mitral) valve -> Left Ventricle (THICKEST muscular wall to pump round entire body!) -> Aorta.",
                        "Coronary arteries supply the heart muscle itself; blockage by cholesterol plaques causes heart attack.",
                        "Arteries (thick elastic/muscular walls, narrow lumen, high pressure, no valves except semilunar) vs Veins (thin walls, wide lumen, low pressure, VALVES prevent backflow) vs Capillaries (1-cell-thick endothelium for fast diffusion).",
                        "Blood: RBCs (haemoglobin + O₂ -> oxyhaemoglobin), WBCs (Phagocytes engulf bacteria; Lymphocytes make antibodies), Platelets (release thromboplastin -> prothrombin to thrombin -> fibrinogen to insoluble FIBRIN mesh clot!), Plasma (transports CO₂ as HCO₃⁻, urea, hormones, heat)."
                    ),
                    workedExample = "Why does the Left Ventricle wall measure ~3× thicker than the Right Ventricle? Right ventricle only pumps short distance to lungs at low pressure (preventing capillary damage), whereas Left ventricle pumps high-pressure blood all the way to head and toes.",
                    ugandaContext = "Uganda Blood Transfusion Service (UBTS) screens donated blood for ABO/Rhesus compatibility and infections; knowing blood clotting prevents haemorrhage deaths."
                ),
                SummarySection(
                    heading = "Breathing Mechanism, Alveoli & Aerobic vs Anaerobic Respiration",
                    overview = "Ventilation moves air into alveoli, where O₂ diffuses into blood, while cellular respiration releases ATP energy inside every cell.",
                    keyPoints = listOf(
                        "Inhalation: External intercostal muscles CONTRACT (ribs move UP & OUT), Diaphragm muscles CONTRACT & FLATTEN -> thoracic volume INCREASES -> lung pressure drops BELOW atmospheric -> air rushes in. Exhalation reverses.",
                        "Alveolus adaptations: huge total surface area, moist thin 1-cell epithelium, dense capillary network, continuous ventilation/blood flow maintaining steep gradient.",
                        "Aerobic Respiration: C₆H₁₂O₆ + 6O₂ -> 6CO₂ + 6H₂O + 38 ATP (2880 kJ). Anaerobic in muscle during sprint: Glucose -> Lactic Acid + 2 ATP (creates Oxygen Debt repaid by deep panting afterwards as liver oxidizes lactic acid!). Anaerobic in yeast: Glucose -> Ethanol + CO₂ + 2 ATP.",
                        "Smoking risks: Tar (carcinogen -> lung cancer, paralyzes cilia causing bronchitis), Nicotine (addictive, narrows arteries), CO (reduces blood O₂ capacity)."
                    ),
                    workedExample = "Inhaled vs Exhaled air: O₂ drops from 21% to ~16%; CO₂ rises from 0.04% to ~4%; Water vapour rises to saturated; Nitrogen stays unchanged at 78%.",
                    ugandaContext = "Elite Ugandan long-distance runners training at high altitude in Kapchorwa (~2,000 m) develop higher red blood cell counts and lung efficiency."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Double Circulation", "Blood passes through the heart twice per full body circuit—once to lungs, once to systemic tissues."),
                KeyTerm("Oxygen Debt", "Extra oxygen required after vigorous exercise to oxidize accumulated lactic acid in muscles/liver."),
                KeyTerm("Fibrin", "Insoluble fibrous protein mesh formed from soluble fibrinogen during blood clotting."),
                KeyTerm("Bicuspid Valve", "Two-flap valve between Left Atrium and Left Ventricle preventing backflow during ventricular contraction.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s2_t2_q1",
                    scenario = "During a sheep-heart dissection in Gulu, learners measure the left ventricular wall at 15 mm thick vs the right ventricular wall at 5 mm thick, and trace chordae tendineae anchoring the two-flap bicuspid valve and three-flap tricuspid valve.",
                    question = "Explain BOTH why the left ventricle wall is 3× thicker than the right ventricle AND what prevents valve flaps from inverting upward during systole:",
                    options = listOf(
                        "Left ventricle pumps into lungs at high speed; chordae tendineae pump extra blood",
                        "Left ventricle must generate high pressure to pump blood around the ENTIRE body via the aorta (while right pumps gently to nearby delicate lung capillaries); tough chordae tendineae anchored to papillary muscles prevent AV valves flipping backward into atria",
                        "Right ventricle lacks valves completely",
                        "Left ventricle receives deoxygenated blood from the vena cava"
                    ),
                    correctIndex = 1,
                    explanation = "Systemic circulation demands far higher pressure than pulmonary circulation (low pressure avoids rupturing thin alveolar capillaries), and tendinous cords prevent valve prolapse."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q2",
                    scenario = "Blood lactate levels of a 400 m sprinter at Namboole Stadium jump from 10 mg/dL at the starting blocks to 115 mg/dL at the finish line, and she pants heavily for 8 minutes after stopping before lactate returns to baseline.",
                    question = "Trace the biochemical cause of the lactate surge and explain how post-race panting clears it from the body:",
                    options = listOf(
                        "During the sprint, oxygen delivery cannot match muscle ATP demand so muscles switch partly to anaerobic respiration (Glucose -> Lactic acid + 2 ATP); post-race panting repays the oxygen debt, supplying O₂ to the liver to oxidize/convert lactic acid back into glucose/glycogen and CO₂ + H₂O",
                        "Heavy panting converts carbon dioxide directly into muscle lactic acid",
                        "Sprinters stop respiring completely during 400 m races",
                        "Lactate is excreted unchanged through sweat glands only"
                    ),
                    correctIndex = 0,
                    explanation = "Anaerobic glycolysis yields quick ATP plus lactic acid debt; excess post-exercise oxygen consumption oxidizes/recycles accumulated lactate in the liver."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q3",
                    scenario = "A builder cuts his forearm; initially blood oozes freely, then within 4 minutes a sticky dark mesh seals the cut. However, a hospital patient with severe Vitamin K deficiency and low platelet count bleeds dangerously from a tiny scratch.",
                    question = "Trace the exact enzymatic clotting cascade that failed in the Vitamin K-deficient patient:",
                    options = listOf(
                        "Red blood cells fuse into bone tissue using calcium",
                        "Antibodies clump plasma urea into a scab",
                        "Damaged tissues/platelets release thromboplastin -> (with Ca²⁺ & Vitamin K-dependent factors) converts prothrombin to THROMBIN -> thrombin converts soluble FIBRINOGEN into insoluble FIBRIN threads trapping blood cells",
                        "White blood cells evaporate water from plasma"
                    ),
                    correctIndex = 2,
                    explanation = "Vitamin K is essential for liver synthesis of prothrombin and clotting factors; without prothrombin -> thrombin conversion, soluble fibrinogen cannot polymerize into a fibrin clot."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q4",
                    scenario = "A physiology table compares four human vessels after a high-protein meal: Vessel W (thick elastic wall, narrow lumen, carries deoxygenated blood); Vessel X (thick muscular wall, high pulsatile O₂ pressure); Vessel Y (1-cell wall, slow flow); Vessel Z (thin wall, wide lumen, pocket valves, richest in urea & amino acids?).",
                    question = "Match Vessel W and Vessel X correctly, and identify which vein carries the HIGHEST glucose/amino acid surge right after digestion vs the LOWEST urea concentration:",
                    options = listOf(
                        "W = Aorta, X = Vena cava; Renal artery has lowest urea",
                        "W = Vena cava, X = Pulmonary vein; Pulmonary vein has highest glucose",
                        "W = Renal vein, X = Hepatic portal vein; Aorta has zero urea",
                        "W = Pulmonary artery (thick elastic arterial wall yet deoxygenated blood), X = Aorta; Hepatic portal vein carries absorbed glucose/amino acids from gut to liver, while Renal vein leaves kidneys with the LOWEST urea"
                    ),
                    correctIndex = 3,
                    explanation = "Pulmonary artery is an artery carrying deoxygenated blood to lungs; hepatic portal vein transports gut-absorbed nutrients to the liver; renal vein carries blood cleaned of urea by the kidneys."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q5",
                    scenario = "During a thoracic mechanics demonstration, pulling a rubber sheet DOWN at the bottom of a sealed glass bell jar inflates two balloons inside. A thoughtful student raises her hand to point out one anatomical flaw in comparing the glass jar wall to the human ribcage.",
                    question = "State what muscle actions cause real inhalation AND identify the main structural limitation of the rigid glass bell jar model:",
                    options = listOf(
                        "Diaphragm relaxes upward; balloons breathe in nitrogen",
                        "In humans, BOTH the diaphragm contracts/flattens AND external intercostal muscles lift the ribcage UP & OUT to expand volume, whereas the rigid glass jar wall CANNOT move outward like the ribcage",
                        "Air enters lungs only when abdominal muscles push upward",
                        "Glass jars expand wider than human ribcages"
                    ),
                    correctIndex = 1,
                    explanation = "Real inspiration actively recruits both diaphragm flattening and intercostal rib elevation; rigid glass walls illustrate pressure drop well but fail to model ribcage expansion."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q6",
                    scenario = "Ugandan long-distance runners spend 8 weeks training at high altitude (~2,100 m) in Kapchorwa on Mt. Elgon, where atmospheric partial pressure of oxygen is lower than at sea level, before flying down to compete at sea level.",
                    question = "What haematological adaptation develops in their blood at Kapchorwa, and how does it boost sea-level race performance?",
                    options = listOf(
                        "Lower O₂ stimulates kidneys/erythropoietin to increase RED BLOOD CELL count and haemoglobin concentration, allowing higher oxygen-carrying capacity to working muscles at sea level",
                        "High altitude shrinks lung alveoli permanently",
                        "Runners stop producing white blood cells",
                        "Cold mountain air turns lactic acid directly into ATP"
                    ),
                    correctIndex = 0,
                    explanation = "Altitude acclimatization increases red blood cell mass and haemoglobin content, raising aerobic oxygen delivery when competing back at lower altitude."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q7",
                    scenario = "An expectant mother who smokes heavily delivers an underweight baby, while an older heavy smoker develops persistent morning 'smoker's cough' packed with infected mucus and darkened lungs.",
                    question = "Match the specific tobacco smoke toxins to (1) low fetal birth weight and (2) smoker's cough / chronic bronchitis:",
                    options = listOf(
                        "Nicotine paralyses trachea cilia; CO strengthens fetal haemoglobin",
                        "Nitrogen gas burns alveoli; tar widens bronchioles",
                        "Carbon monoxide (CO) + Nicotine deprive the fetus of O₂ and nutrients (carboxyhaemoglobin + placental vasoconstriction); TAR paralyses protective tracheal cilia causing mucus & bacteria buildup ('smoker's cough')",
                        "Oxygen overload dries out respiratory mucus"
                    ),
                    correctIndex = 2,
                    explanation = "CO reduces maternal/fetal O₂ transport and nicotine narrows placental blood vessels causing low birth weight, while sticky tar paralyzes cilia and irritates goblet cells."
                )
            )
        ),
        StudyTopic(
            id = "bio_s2_t3",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Excretion, Osmoregulation & Homeostasis",
            competency = "Explain mammalian kidney nephron filtration and selective reabsorption, ADH water balance, liver metabolic roles, and blood glucose/thermoregulation homeostasis.",
            textbookSource = "NCDC Biology Learner's Book S2 (Ch. 5–6) • MK Secondary Biology S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Kidney Nephron Function, ADH & Liver Excretion",
                    overview = "Excretion removes toxic metabolic wastes (CO₂, urea, excess salts)—NOT undigested faeces (egestion)! The nephron filters blood and reclaims vital nutrients.",
                    keyPoints = listOf(
                        "Liver deamination: Excess amino acids CANNOT be stored -> amino group removed as toxic ammonia (NH₃) -> converted to less toxic UREA (Ornithine cycle) -> carried in blood to kidneys; remaining carbon skeleton converted to glycogen/respired.",
                        "Nephron Step 1 — Ultrafiltration (Bowman's capsule & Glomerulus): High hydrostatic pressure (wider afferent arteriole -> narrower efferent arteriole!) forces water, glucose, urea, and ions into capsule; large plasma proteins & blood cells stay in blood!",
                        "Nephron Step 2 — Selective Reabsorption (Proximal Convoluted Tubule): 100% of glucose & amino acids (by active transport/co-transport!) plus most water & needed salts reabsorbed back into capillaries. (Glucose in urine signals Diabetes mellitus!).",
                        "Osmoregulation (ADH): Dehydration/salty meal -> hypothalamus detects high blood solute -> pituitary releases MORE ADH -> collecting duct becomes MORE permeable to water -> small volume of concentrated urine! Excess drinking -> LESS ADH -> dilute copious urine."
                    ),
                    workedExample = "Table comparison: Blood plasma contains ~7% protein & 0.1% glucose -> Glomerular filtrate contains 0% protein & 0.1% glucose -> Healthy urine contains 0% protein, 0% glucose, and ~2.0% urea (concentrated ~60×!).",
                    ugandaContext = "Hydrating adequately during hot dry fieldwork in northern Uganda prevents kidney stone formation and preserves ADH-regulated fluid balance."
                ),
                SummarySection(
                    heading = "Skin Thermoregulation & Blood Glucose Homeostasis",
                    overview = "Homeostasis uses negative feedback loops to maintain stable internal body temperature (~37 °C) and blood glucose (~90 mg/100 cm³).",
                    keyPoints = listOf(
                        "Negative Feedback: Change away from norm -> detected by receptors -> effectors reverse change back toward norm.",
                        "Hot conditions (>37 °C): Sweat glands secrete sweat (evaporation takes latent heat from skin); Arterioles VASODILATE (more warm blood near surface radiates heat); Hair erector muscles relax (hair lies flat).",
                        "Cold conditions (<37 °C): Arterioles VASOCONSTRICT (keep warm blood deep, pale skin); Shivering (rapid muscle respiration generates heat); Hair stands up trapping insulating air; sweating stops.",
                        "Pancreas (Islets of Langerhans): High blood glucose (after meal) -> secretes INSULIN (liver/muscles convert glucose -> insoluble GLYCOGEN). Low blood glucose (fasting) -> secretes GLUCAGON (liver converts glycogen -> glucose)."
                    ),
                    workedExample = "Why does wearing wet clothes in cold Kabale wind cool you dangerously? Water conducts heat away and evaporates continuously using body latent heat while vasoconstriction alone cannot keep up.",
                    ugandaContext = "Managing Type 1 and Type 2 diabetes across Ugandan clinics relies on dietary glycaemic control, exercise, and insulin regulation."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Ultrafiltration", "Pressure-driven filtration of small plasma solutes (water, glucose, urea, salts) from glomerulus into Bowman's capsule."),
                KeyTerm("Selective Reabsorption", "Active reclaiming of 100% of glucose and needed ions/water in the proximal convoluted tubule."),
                KeyTerm("ADH (Antidiuretic Hormone)", "Pituitary hormone increasing collecting duct permeability to conserve water during dehydration."),
                KeyTerm("Deamination", "Liver process removing nitrogen from excess amino acids to form urea.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s2_t3_q1",
                    scenario = "A clinical lab in Lira analyzes fluid samples (g/L): Blood Plasma (Protein 70, Glucose 1.0, Urea 0.3); Glomerular Filtrate (Protein 0, Glucose 1.0, Urea 0.3); Patient K Urine (Protein 0, Glucose 0, Urea 20.0); Patient M Urine (Protein 0, Glucose 12.0, Urea 18.0).",
                    question = "Account for why Urea jumps ~67× from filtrate to urine in Patient K, and diagnose why Glucose appears in Patient M's urine:",
                    options = listOf(
                        "Kidneys synthesize extra urea from glucose; Patient M has low ADH",
                        "Active secretion removes proteins; Patient M lacks a Bowman's capsule",
                        "Most water is reabsorbed along the nephron concentrating urea in Patient K (with 100% glucose actively reclaimed in the proximal tubule); Patient M has untreated DIABETES MELLITUS (insufficient insulin -> hyperglycaemia saturates proximal glucose transporters)",
                        "Patient K drank too much pure water; Patient M ate too much salt"
                    ),
                    correctIndex = 2,
                    explanation = "Water reabsorption concentrates remaining urea roughly 60–70×. Normally all filtered glucose is reabsorbed in the proximal convoluted tubule, but diabetic blood glucose exceeds transport capacity."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q2",
                    scenario = "Two hikers in Kidepo experience opposite hydration states: Hiker 1 sweats heavily for 4 hours without drinking water; Hiker 2 drinks 2 litres of plain water rapidly while resting in shade.",
                    question = "Contrast the hypothalamic-pituitary ADH negative feedback responses and resulting urine outputs in Hiker 1 vs Hiker 2:",
                    options = listOf(
                        "Hiker 1 (high blood solute) triggers MORE pituitary ADH -> collecting ducts become MORE permeable -> reabsorbs water giving small dark urine; Hiker 2 triggers LESS ADH -> ducts less permeable -> large volume of pale dilute urine",
                        "Hiker 1 stops ADH completely -> large dilute urine; Hiker 2 raises ADH",
                        "Both hikers release high insulin to reabsorb sodium",
                        "ADH causes Bowman's capsule to filter proteins in Hiker 2"
                    ),
                    correctIndex = 0,
                    explanation = "ADH acts via negative feedback on collecting duct water permeability: high osmolality boosts ADH to conserve water (Hiker 1), whereas excess hydration suppresses ADH (Hiker 2)."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q3",
                    scenario = "On a 10 °C misty morning in Kabale, a student waiting outside shivers uncontrollably, looks pale on his cheeks, and produces goosebumps, whereas by 2:00 PM at 28 °C his skin flushes warm and beads with sweat.",
                    question = "Compare the two involuntary skin and muscle mechanisms stabilizing his core body temperature at 37 °C at 7:00 AM vs 2:00 PM:",
                    options = listOf(
                        "At 7:00 AM arterioles vasodilate; at 2:00 PM shivering generates heat",
                        "At 7:00 AM skin arterioles VASOCONSTRICT (pale, cuts surface heat radiation), hair erectors trap air, and shivering muscles respire rapidly for heat; at 2:00 PM arterioles VASODILATE (flushed, radiates heat) and sweat evaporation removes latent heat",
                        "At 7:00 AM sweat glands freeze water; at 2:00 PM muscles contract violently",
                        "Body temperature swings freely from 10 °C to 28 °C like a lizard"
                    ),
                    correctIndex = 1,
                    explanation = "Mammalian endothermy uses vasoconstriction + shivering to conserve/generate heat in cold, and vasodilation + latent-heat evaporative sweating in heat."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q4",
                    scenario = "Inspecting an electron micrograph of a kidney glomerulus, a learner notices the incoming AFFERENT arteriole has nearly twice the internal diameter of the outgoing EFFERENT arteriole, while the capillary endothelium contains tiny fenestrations.",
                    question = "How does this diameter difference drive ultrafiltration, and which blood components are retained inside the capillary?",
                    options = listOf(
                        "Wider afferent -> narrower efferent lowers pressure to allow osmosis inward",
                        "Glucose molecules are too large to enter Bowman's capsule",
                        "Only urea passes into the capsule while water stays in blood",
                        "Narrower efferent exit creates high hydrostatic pressure that forces water, glucose, urea, and mineral ions into Bowman's capsule, while retaining large plasma proteins and red/white blood cells"
                    ),
                    correctIndex = 3,
                    explanation = "Blood entering faster through a wide afferent vessel meets outflow resistance at the narrower efferent vessel, generating ultrafiltration pressure across the molecular sieve."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q5",
                    scenario = "An adult eats an unbalanced high-protein meal of 400 g roasted beef with zero carbohydrates. Excess amino acids absorbed into the hepatic portal vein cannot be stored in muscles.",
                    question = "Trace the exact liver chemical pathway that prevents toxic ammonia buildup and converts the remaining carbon skeleton into usable energy:",
                    options = listOf(
                        "Kidneys deaminate proteins directly into glycogen",
                        "Liver DEAMINATES excess amino acids—stripping -NH₂ into toxic NH₃ and rapidly converting it (with CO₂) into less toxic UREA for kidney excretion, while converting the non-nitrogen residue into glycogen/glucose",
                        "Stomach pepsin excretes excess amino acids in faeces",
                        "Pancreas secretes bile to dissolve excess amino acids in plasma"
                    ),
                    correctIndex = 1,
                    explanation = "The liver's deamination + ornithine urea cycle safely detoxifies excess amino groups as urea while salvaging the carbohydrate skeleton for respiration or glycogen storage."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q6",
                    scenario = "A nurse monitors blood glucose after two volunteers drink 75 g of glucose: Volunteer P peaks at 135 mg/dL at 30 min and drops smoothly back to 90 mg/dL by 2 hours; Volunteer Q spikes to 240 mg/dL and stays above 200 mg/dL even after 3 hours.",
                    question = "Explain the pancreatic hormone action responsible for Volunteer P's recovery vs Volunteer Q's prolonged spike:",
                    options = listOf(
                        "In Volunteer P, high glucose stimulates pancreatic beta cells to secrete INSULIN, signaling liver and muscles to convert glucose into insoluble GLYCOGEN (plus increased cellular respiration); Volunteer Q lacks functional insulin response",
                        "In Volunteer P, glucagon converts glycogen into glucose",
                        "In Volunteer Q, ADH converted glucose into urea",
                        "Volunteer P secreted adrenaline to lower blood glucose"
                    ),
                    correctIndex = 0,
                    explanation = "Insulin restores elevated blood glucose to the ~90 mg/dL norm via glycogenesis and cell uptake; failure causes persistent hyperglycaemia."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q7",
                    scenario = "In a UCE Biology discussion, a student writes: 'Passing stool (faeces) from the rectum is a form of excretion just like passing urine and breathing out carbon dioxide.'",
                    question = "Correct the student's terminology by explaining the physiological boundary between EXCRETION and EGESTION:",
                    options = listOf(
                        "Urea is egestion because kidneys connect to the intestine",
                        "Sweating and breathing out CO₂ are both forms of egestion",
                        "EXCRETION removes toxic metabolic wastes produced INSIDE body cells (CO₂, urea, excess salts/bile pigments), whereas faeces consist mainly of undigested fibre/cellulose that never entered cells—its removal is EGESTION",
                        "Both terms mean identical chemical reactions inside mitochondria"
                    ),
                    correctIndex = 2,
                    explanation = "Excretion refers strictly to eliminating by-products of cellular metabolism; undigested food residues expelled from the alimentary canal undergo egestion (defecation)."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "bio_s3_t1",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Coordination (Nervous & Hormonal) & Locomotion",
            competency = "Trace reflex arcs and synaptic transmission, compare nervous vs hormonal coordination, explain eye accommodation, plant tropisms (auxins), and skeletal joint locomotion.",
            textbookSource = "NCDC Biology Learner's Book S3 (Ch. 1–3) • Fountain Secondary Biology S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Nervous System, Reflex Arc, Eye Accommodation & Auxins",
                    overview = "Living organisms detect stimuli via receptors and respond rapidly via electrical nerve impulses or slower, longer-lasting chemical hormones.",
                    keyPoints = listOf(
                        "Reflex Arc path: Stimulus -> Receptor -> Sensory neurone (cell body outside grey matter in dorsal root ganglion) -> Relay neurone (in spinal cord grey matter) -> Motor neurone -> Effector (muscle/gland). Synapses transmit chemically via neurotransmitters across a gap in ONE direction only!",
                        "Eye Accommodation: Viewing NEAR object -> Ciliary muscles CONTRACT -> Suspensory ligaments SLACKEN -> Lens becomes THICKER/MORE CONVEX (stronger refraction). Viewing DISTANT object -> Ciliary muscles RELAX -> Ligaments PULL TIGHT -> Lens flattens THIN. Iris regulates pupil size (bright light: circular contract, radial relax -> small pupil).",
                        "Nervous (electrical impulses along neurones, very fast, short-lived, localized) vs Endocrine/Hormonal (bloodstream chemicals, slower, widespread, long-lasting — e.g., Adrenaline increases heart rate, breathing, blood glucose during danger).",
                        "Plant Tropisms (Auxins — IAA made in shoot/root tips): In SHOOTS, shaded side accumulates more auxin -> cells elongate FASTER -> bends TOWARD light (+ve phototropism). In ROOTS laid horizontally, high auxin on lower side INHIBITS cell elongation -> upper side grows faster -> root bends DOWNWARD (+ve geotropism)!"
                    ),
                    workedExample = "Why does a potted bean seedling on a classroom windowsill curve toward sunlight? Unilateral light pushes auxin to the shaded side of the shoot tip; higher auxin accelerates cell elongation on the shaded side, bending the shoot toward light.",
                    ugandaContext = "Agronomists use synthetic auxins (2,4-D) as selective broad-leaf weedkillers in maize/millet fields, and ethylene/auxins to synchronize pineapple fruiting."
                ),
                SummarySection(
                    heading = "Skeleton, Antagonistic Muscles & Synovial Joints",
                    overview = "Vertebrate movement depends on rigid bone levers, incompressible synovial joints, tendons (muscle-to-bone), and ligaments (bone-to-bone).",
                    keyPoints = listOf(
                        "Joint types: Hinge joint (elbow, knee — 180° single-plane movement); Ball-and-socket joint (shoulder, hip — 360° all-plane rotation).",
                        "Synovial joint structure: Articular cartilage (smooth shock-absorbing cap), Synovial membrane secreting slippery Synovial fluid (reduces friction), Ligaments (elastic tough bands holding bones in socket without dislocation).",
                        "Antagonistic muscle pairs (muscles can ONLY pull by contracting, never push!): Bending arm (flexion) -> BICEPS CONTRACTS, TRICEPS RELAXES; Straightening arm (extension) -> TRICEPS CONTRACTS, BICEPS RELAXES.",
                        "Axial skeleton (skull, vertebral column protecting spinal cord, ribcage) vs Appendicular skeleton (limbs & girdles)."
                    ),
                    workedExample = "Tendon vs Ligament: Tendons are inelastic collagen cords connecting muscle to bone (transmitting pull cleanly); Ligaments are slightly elastic stabilizing bone-to-bone joints.",
                    ugandaContext = "Preventing sports injuries (sprained ligaments vs strained tendons) and ensuring adequate calcium/Vitamin D in school diets prevent rickets and osteoporosis."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Synapse", "Microscopic junction between two neurones where electrical impulses convert to chemical neurotransmitters."),
                KeyTerm("Accommodation", "Reflex adjustment of the eye lens curvature via ciliary muscles to focus near vs distant objects."),
                KeyTerm("Auxin (IAA)", "Plant growth hormone promoting shoot cell elongation while inhibiting root cell elongation at high concentrations."),
                KeyTerm("Antagonistic Pair", "Two opposing muscles (e.g., biceps and triceps) where one contracts as the other relaxes.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s3_t1_q1",
                    scenario = "While clearing thorny bush along a banana plantation boundary in Bushenyi, a farmer accidentally grips a sharp acacia spine. Within milliseconds, his biceps snaps his forearm backward out of danger—BEFORE his brain registers sharp pain in the palm.",
                    question = "Which exact neurone pathway executes this protective spinal reflex, and why is consciousness bypassed initially?",
                    options = listOf(
                        "Effector -> Motor neurone -> Brain -> Sensory neurone -> Receptor",
                        "Pain receptor in skin -> Sensory neurone -> Relay neurone in spinal cord -> Motor neurone -> Arm biceps muscle (faster path minimizing tissue damage)",
                        "Brain -> Spinal cord -> Sensory neurone -> Muscle",
                        "Adrenal gland -> Bloodstream -> Motor neurone -> Skin"
                    ),
                    correctIndex = 1,
                    explanation = "Spinal reflex arcs route impulses across sensory, relay (spinal grey matter), and motor neurones directly to the effector for rapid survival."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q2",
                    scenario = "A Senior 3 candidate revising small biology textbook notes at 30 cm distance suddenly looks up across the compound to read a signpost 50 metres away, then squints because distant letters look blurry while near print is sharp.",
                    question = "What lens accommodation should normally occur when shifting from book to signpost, and which defect/lens explains blurry distant vision?",
                    options = listOf(
                        "Ciliary muscles contract -> lens thickens; correct distance blur with convex lens",
                        "Ciliary muscles relax -> suspensory ligaments pull taut -> lens becomes thinner and flatter; distant blur indicates myopia (short-sightedness) corrected with concave diverging lenses",
                        "Circular iris muscles contract -> lens turns opaque; astigmatism",
                        "Optic nerve retracts backward; hypermetropia"
                    ),
                    correctIndex = 1,
                    explanation = "Distant rays need less refraction (ciliary relax, ligaments pull taut, lens flattens). In myopia, an elongated eyeball or overly curved lens focuses distant light in front of the retina, fixed by concave lenses."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q3",
                    scenario = "Students place a germinating maize seedling horizontally inside a completely dark sealed box for 48 hours. Upon opening, the shoot tip has curved sharply UPWARD toward the lid while the primary root has bent DOWNWARD.",
                    question = "How does the single plant hormone auxin (IAA) produce completely opposite bending directions in the shoot and the root?",
                    options = listOf(
                        "Auxin accumulates on the upper side of both organs equally",
                        "Gravity pools auxin on the LOWER side of both organs: high IAA concentration stimulates faster cell elongation in the shoot (upward bend) but inhibits elongation in the sensitive root (downward bend)",
                        "Darkness destroys auxin in roots only",
                        "Roots grow down solely because starch drops without hormones"
                    ),
                    correctIndex = 1,
                    explanation = "Gravity redistributes IAA to the lower side; shoots elongate fastest at higher IAA (negative geotropism), whereas roots are inhibited by that same concentration (positive geotropism)."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q4",
                    scenario = "At a village borehole in Lira, a boy bends his elbow upward to lift a 10 kg jerrycan onto his shoulder, then later extends his arm straight downward to lower it gently onto a wooden stand.",
                    question = "How do the antagonistic arm muscles, tendons, and elbow joint coordinate during the upward lift?",
                    options = listOf(
                        "Biceps contracts while triceps relaxes, pulling the radius upward via inelastic tendons across a hinge joint",
                        "Triceps contracts while biceps relaxes across a ball-and-socket elbow joint",
                        "Both biceps and triceps shorten equally across a fixed joint",
                        "Elastic ligaments contract actively to shorten the humerus"
                    ),
                    correctIndex = 0,
                    explanation = "Muscle fibers only pull: during flexion at the elbow hinge joint, the biceps contracts as agonist while the triceps relaxes as antagonist."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q5",
                    scenario = "Jogging along a forest path in Kapchorwa, an athlete suddenly meets a barking stray dog. Instantly her heart pounds, bronchioles dilate, pupils widen, gut digestion pauses, and blood glucose rises sharply without any conscious choice.",
                    question = "Which hormone triggers this rapid 'fight-or-flight' mobilization, and which organ converts stored glycogen to supply extra muscle fuel?",
                    options = listOf(
                        "Insulin from pancreas converting glucose into fat",
                        "Adrenaline from the adrenal glands stimulating liver glycogenolysis into blood glucose",
                        "Thyroxine from thyroid gland stopping breathing",
                        "ADH from pituitary gland increasing urine volume"
                    ),
                    correctIndex = 1,
                    explanation = "Adrenaline prepares muscles for emergency action by boosting cardiac output, oxygen intake, and liver glycogen breakdown into glucose."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q6",
                    scenario = "A vegetable farmer in Wakiso sprays an organophosphate pesticide without protective gloves; the chemical blocks acetylcholinesterase, an enzyme that normally breaks down acetylcholine neurotransmitters inside synaptic clefts after each impulse.",
                    question = "What neuromuscular symptom results when acetylcholine stays trapped inside synapses stimulating muscles continuously?",
                    options = listOf(
                        "Complete instant bone melting",
                        "Uncontrolled continuous muscle spasms, tremors, and respiratory muscle paralysis because post-synaptic receptors keep firing without resetting",
                        "Immediate lowering of resting heart rate to zero without nerve impulses",
                        "Synapses permanently turn into cartilage"
                    ),
                    correctIndex = 1,
                    explanation = "Normal synaptic transmission requires rapid enzymatic breakdown of neurotransmitter; blocking it causes sustained over-stimulation and dangerous spasms."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q7",
                    scenario = "After spinning rapidly 12 times during a school sports game, a student stops still yet feels the entire field still whirling around him and struggles to walk along a straight white line.",
                    question = "Which inner-ear structures continue sending motion signals immediately after his body stops spinning?",
                    options = listOf(
                        "The eardrum and Eustachian tube",
                        "Endolymph fluid momentum still sloshing over sensory hair cells in the three semicircular canals",
                        "The ossicles (hammer, anvil, stirrup) vibrating air",
                        "The cochlear oval window detecting bass drum sound"
                    ),
                    correctIndex = 1,
                    explanation = "Semicircular canals detect rotational balance; inertia keeps endolymph fluid moving briefly after stopping, giving a temporary sensation of spinning."
                )
            )
        ),
        StudyTopic(
            id = "bio_s3_t2",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Cell Division (Mitosis/Meiosis), Reproduction & Development",
            competency = "Contrast mitosis vs meiosis, trace sexual reproduction in flowering plants (pollination/double fertilization) and humans (menstrual cycle, placenta, contraceptives).",
            textbookSource = "NCDC Biology Learner's Book S3 (Ch. 4–5) • Baroque Secondary Biology S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Mitosis, Meiosis & Flowering Plant Reproduction",
                    overview = "Mitosis produces genetically identical diploid body cells for growth/repair; meiosis halves chromosome number to form genetically varied haploid gametes.",
                    keyPoints = listOf(
                        "Mitosis (PMAT): 1 division -> 2 genetically IDENTICAL diploid (2n) daughter cells (growth, tissue repair, asexual propagation like cassava stem cuttings & banana suckers).",
                        "Meiosis (2 divisions): 4 genetically DIFFERENT haploid (n) gametes (variation via crossing over in Prophase I & independent assortment in Metaphase I).",
                        "Wind-pollinated flowers (maize/grasses: small dull petals, NO scent/nectar, feathery exposed stigmas, dangling anthers, light smooth pollen) vs Insect-pollinated flowers (Hibiscus/beans: large bright petals, nectar, scent, sticky/spiky pollen inside).",
                        "Plant Fertilization: Pollen tube grows down style -> male nucleus fuses with egg cell -> diploid zygote (embryo); second male nucleus fuses with polar nuclei -> triploid endosperm (food store). Ovule -> Seed; Ovary -> Fruit."
                    ),
                    workedExample = "If a maize body cell has diploid number 2n = 20 chromosomes: Leaf cell after mitosis = 20; Pollen grain nucleus after meiosis = 10; Endosperm cell (3n) = 30!",
                    ugandaContext = "Vegetative propagation (tissue culture banana plantlets and mosaic-resistant cassava cuttings) uses mitosis so offspring retain identical high-yielding traits."
                ),
                SummarySection(
                    heading = "Human Reproduction, Menstrual Cycle, Placenta & Contraception",
                    overview = "Hormones coordinate ovulation and uterine preparation, while the placenta exchanges fetal nutrients and wastes safely without mixing maternal and fetal blood.",
                    keyPoints = listOf(
                        "Menstrual Cycle (28-day average): Days 1–5 Menstruation (low progesterone); Days 6–13 Follicle matures (FSH from pituitary -> follicle secretes OESTROGEN to repair/thicken uterine lining); Day 14 OVULATION triggered by LH surge!; Days 15–28 Corpus luteum secretes PROGESTERONE (maintains thick vascular endometrium; inhibits FSH/LH).",
                        "Placenta roles: Supplies O₂, glucose, amino acids, antibodies; removes fetal CO₂ & urea; produces progesterone after 3 months. (Alcohol, nicotine, HIV, and some viruses can cross!). Amniotic fluid cushions shock & allows movement.",
                        "Contraception & STI protection: Barrier (male/female condoms—ONLY method blocking both pregnancy AND HIV/STIs!), Hormonal (pills/implants/injectables prevent ovulation via oestrogen/progesterone), IUD (prevents implantation), Sterilization (vasectomy/tubal ligation)."
                    ),
                    workedExample = "During pregnancy, high Progesterone secreted by corpus luteum and then placenta keeps the uterine wall thick and suppresses FSH so no new follicles ovulate.",
                    ugandaContext = "Youth-friendly reproductive health clinics in Uganda emphasize abstinence, consistent condom use against HIV/STIs, and safe antenatal maternal care."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Meiosis", "Two-stage reduction cell division producing four genetically unique haploid gametes."),
                KeyTerm("Ovulation", "Release of a secondary oocyte from the ovary around Day 14, triggered by a surge in Luteinizing Hormone (LH)."),
                KeyTerm("Progesterone", "Hormone maintaining the thickened vascular uterine lining during luteal phase and pregnancy."),
                KeyTerm("Placenta", "Disc-shaped organ exchanging nutrients, gases, and wastes between maternal and fetal blood without direct mixing.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s3_t2_q1",
                    scenario = "At Kawanda Agricultural Research Institute, scientists multiply thousands of clean banana plantlets from meristem tips of a single elite Matooke plant (2n = 22 chromosomes), while a maize breeder (2n = 20) cross-pollinates tassels and silks to breed drought-tolerant seeds.",
                    question = "Which chromosome numbers will appear in a cloned Matooke leaf cell, a maize pollen generative nucleus, and a maize triploid endosperm cell respectively?",
                    options = listOf(
                        "Matooke leaf 11; maize pollen 20; maize endosperm 20",
                        "Matooke leaf 22 (mitosis preserves 2n); maize pollen 10 (meiosis produces n); maize endosperm 30 (3n double fertilization)",
                        "Matooke leaf 44; maize pollen 10; maize endosperm 10",
                        "Matooke leaf 22; maize pollen 20; maize endosperm 30"
                    ),
                    correctIndex = 1,
                    explanation = "Mitosis yields genetically identical diploid (2n) daughter cells for tissue culture; meiosis halves to haploid gametes (n = 10); double fertilization creates a 3n endosperm (30)."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q2",
                    scenario = "During a field walk around a school farm in Lira, learners log floral data: Plant X carries small green petals, zero nectar/scent, long dangling anthers, and feathery external stigmas; Plant Y has huge scarlet petals, basal nectaries, and sticky spiked pollen deep inside.",
                    question = "Which pollination vectors and pollen quantities match Plant X and Plant Y?",
                    options = listOf(
                        "Plant X is insect-pollinated with tiny pollen output; Plant Y is wind-pollinated",
                        "Plant X is wind-pollinated (producing massive lightweight pollen clouds easily snagged by feathery stigmas); Plant Y is insect-pollinated (bright petals & nectar guide bees efficiently with less pollen needed)",
                        "Both require bats at midnight",
                        "Feathery stigmas on Plant X secrete sweet honey for butterflies"
                    ),
                    correctIndex = 1,
                    explanation = "Wind pollination (e.g., maize/grasses) wastes much pollen so plants make huge light clouds; insect-pollinated flowers (e.g., Hibiscus) invest in colour/nectar for targeted bee delivery."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q3",
                    scenario = "In a 28-day menstrual cycle hormone graph, FSH rises during Days 3–10, Oestrogen peaks on Day 12 triggering a sharp LH spike on Day 13–14, followed by rising Progesterone from Days 15–25—which suddenly stays high past Day 28 if fertilization occurred.",
                    question = "What specific roles do the Day 14 LH surge and sustained post-Day 28 Progesterone play?",
                    options = listOf(
                        "LH sheds the uterine lining; Progesterone triggers immediate menstruation",
                        "The LH surge triggers ovulation of the mature egg; sustained Progesterone (corpus luteum -> placenta) maintains the thick vascular endometrium and inhibits FSH/LH so no new egg matures",
                        "LH raises stomach pH; Progesterone digests the zygote",
                        "Both trigger milk ejection in newborns immediately"
                    ),
                    correctIndex = 1,
                    explanation = "LH causes ovulation on ~Day 14 and forms the corpus luteum; sustained progesterone preserves the nutrient-rich uterine lining throughout pregnancy."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q4",
                    scenario = "At an antenatal clinic in Mbarara, a mother with Blood Group O asks why her baby (Blood Group A) does not suffer fatal blood-clumping before birth, and why nurses warn her strictly against alcohol and smoking during pregnancy.",
                    question = "How does the placenta handle maternal-fetal blood separation while still creating vulnerability to alcohol?",
                    options = listOf(
                        "Maternal red blood cells pump directly down the umbilical vein",
                        "Thin villus membranes keep maternal and fetal bloodstreams separate (preventing agglutination and pressure damage) while letting small dissolved O₂, glucose, AND harmful small toxins like alcohol diffuse across",
                        "The baby breathes air through the amniotic sac",
                        "Amniotic fluid blocks all nutrients and toxins completely"
                    ),
                    correctIndex = 1,
                    explanation = "Placental capillaries never fuse directly—protecting fetal pressure and differing blood groups—yet small soluble molecules like ethanol, nicotine, and some viruses cross easily."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q5",
                    scenario = "During a youth reproductive-health forum in Jinja, a peer educator explains four contraceptive methods: combined hormonal pills, copper IUD, latex condoms, and permanent vasectomy.",
                    question = "Which method prevents ovulation via hormone feedback vs which ONLY protects against BOTH unintended pregnancy and HIV/STIs?",
                    options = listOf(
                        "IUD stops ovulation; pills block HIV",
                        "Hormonal pills inhibit pituitary FSH/LH to prevent ovulation; consistent correct condom use uniquely provides dual barrier protection against pregnancy and HIV/STIs",
                        "Condoms alter FSH; vasectomy blocks chlamydia",
                        "Calendar counting prevents HIV transmission"
                    ),
                    correctIndex = 1,
                    explanation = "Combined oestrogen/progesterone pills suppress FSH/LH preventing ovulation, while physical latex barriers uniquely stop exchange of HIV and STI fluids."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q6",
                    scenario = "After a bee deposits pollen onto a bean flower stigma, a pollen tube grows down the style into the ovule carrying two male haploid nuclei while the fertilized flower later develops into an edible green bean pod.",
                    question = "How does double fertilization form the embryo and food store, and which floral parts become the bean seed vs pod?",
                    options = listOf(
                        "Both male nuclei fuse with the egg; petals become the pod",
                        "One male nucleus fuses with the egg (diploid zygote -> embryo) and the second fuses with two polar nuclei (triploid endosperm); each ovule becomes a seed while the swollen ovary wall becomes the fruit pod",
                        "Pollen tubes grow upward out of anthers; sepals become seeds",
                        "One male nucleus forms roots directly without fertilization"
                    ),
                    correctIndex = 1,
                    explanation = "Flowering plant double fertilization yields a 2n embryo and 3n endosperm inside the maturing ovule (seed), enclosed by the developing ovary wall (fruit/pod)."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q7",
                    scenario = "A Senior 3 Biology learner draws a Venn diagram comparing Meiosis and Mitosis before UCE exams, listing number of divisions, daughter chromosome number, genetic variation, and chiasmata/crossing-over.",
                    question = "Which single combination accurately summarizes Meiosis compared to Mitosis?",
                    options = listOf(
                        "1 division, 2 identical 2n cells, crossing-over occurs in anaphase",
                        "2 sequential divisions yielding 4 genetically varied haploid (n) gametes after crossing-over in Prophase I and independent assortment in Metaphase I",
                        "2 divisions producing 4 identical diploid skin cells",
                        "1 division halving DNA without spindle fibres"
                    ),
                    correctIndex = 1,
                    explanation = "Meiosis executes two divisions (reductional Meiosis I + equational Meiosis II) creating 4 unique haploid gametes with recombination variation."
                )
            )
        ),
        StudyTopic(
            id = "bio_s3_t3",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Genetics, Inheritance & Evolution",
            competency = "Solve monohybrid, incomplete/codominance, ABO blood group, sickle-cell, and sex-linked Punnett square problems, and explain Darwinian natural selection and antibiotic resistance.",
            textbookSource = "NCDC Biology Learner's Book S3 (Ch. 6–7) • Fountain Secondary Biology S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Mendelian Genetics, Codominance & Sex-Linked Traits",
                    overview = "Genes on chromosomes carry alleles inherited cleanly according to probability ratios tested frequently in UCE Section B genetics scenarios.",
                    keyPoints = listOf(
                        "Terminology: Genotype (genetic makeup, e.g., Tt), Phenotype (observable trait), Homozygous (TT or tt), Heterozygous (Tt). F₁ of TT × tt = 100% Tt; F₂ of Tt × Tt = 3:1 phenotypic ratio (1 TT : 2 Tt : 1 tt).",
                        "Codominance / Sickle-cell: Hbᴬ (normal) & Hbˢ (sickle) are codominant. HbᴬHbˢ (carrier/trait) has mild protection against severe Plasmodium falciparum malaria! Two carrier parents (HbᴬHbˢ × HbᴬHbˢ) have a 25% (1/4) chance of a sickle-cell anaemia child (HbˢHbˢ).",
                        "ABO Blood Groups: Iᴬ and Iᴮ are codominant; both are dominant over i (O). Group O genotype = ii; Group AB = IᴬIᴮ; Group A = IᴬIᴬ or Iᴬi; Group B = IᴮIᴮ or Iᴮi.",
                        "Sex Determination & Sex Linkage: Female = XX, Male = XY (father's sperm determines child's sex: 50% X, 50% Y). X-linked recessive traits (Haemophilia Xʰ, Red-green colour blindness) affect MALES far more often because males only have one X chromosome (XʰY)!"
                    ),
                    workedExample = "Parent A (Blood Group A, heterozygous Iᴬi) × Parent B (Blood Group B, heterozygous Iᴮi):\nGametes: (Iᴬ, i) × (Iᴮ, i) -> Offspring: IᴬIᴮ (AB), Iᴬi (A), Iᴮi (B), ii (O) — ALL FOUR blood groups are possible (25% each)!",
                    ugandaContext = "Pre-marital sickle-cell genotype screening (HbᴬHbᴬ vs HbᴬHbˢ) promoted by Uganda's Ministry of Health helps couples understand inheritance probabilities."
                ),
                SummarySection(
                    heading = "Variation, Natural Selection & Antibiotic Resistance",
                    overview = "Continuous variation (height, mass — polygenic + environment) contrasts with discontinuous variation (ABO blood group, tongue rolling — single gene).",
                    keyPoints = listOf(
                        "Darwin's Natural Selection: (1) Variation exists within a population (via mutation/meiosis), (2) Overproduction causes competition for scarce resources, (3) Individuals with advantageous traits survive and reproduce ('survival of the fittest'), (4) Beneficial alleles pass to offspring, changing population frequency over generations.",
                        "Antibiotic Resistance (e.g., MDR-TB / drug-resistant typhoid): Stopping antibiotic doses early or misusing antibiotics kills weak bacteria while allowing slightly resistant mutant bacteria to survive, multiply, and dominate!",
                        "Artificial selection: Ugandan breeders cross resilient Ankole cattle with high-milk Friesian cattle for productive climate-adapted hybrids."
                    ),
                    workedExample = "Why complete a full 7-day malaria/antibiotic prescription even when fever stops on Day 3? Stopping early leaves partially resistant microbes alive to multiply and evolve full drug resistance.",
                    ugandaContext = "Monitoring drug-resistant malaria and tuberculosis in Ugandan referral hospitals illustrates rapid real-time natural selection."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Codominance", "Situation where both alleles in a heterozygote express equally in the phenotype (e.g., IᴬIᴮ -> AB blood, HbᴬHbˢ)."),
                KeyTerm("Sex-Linked Gene", "Gene located on the X chromosome (e.g., haemophilia, colour blindness) expressed more frequently in XY males."),
                KeyTerm("Carrier", "Heterozygous individual carrying one recessive/disease allele (e.g., XᴴXʰ or HbᴬHbˢ) without showing full severe disease."),
                KeyTerm("Natural Selection", "Differential survival and reproduction of organisms best adapted to environmental pressures.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s3_t3_q1",
                    scenario = "At a pre-marital clinic in Jinja, a couple undergoes sickle-cell genotype screening. Both partners feel completely healthy and even note they rarely suffer severe malaria compared to neighbors, yet lab electrophoresis reveals both carry genotype HbᴬHbˢ.",
                    question = "What percentage chance exists that their first child will inherit full sickle-cell anaemia (HbˢHbˢ), and why has the Hbˢ allele stayed common around Lake Victoria?",
                    options = listOf(
                        "0%; because Hbˢ always kills embryos",
                        "25% (1 in 4) chance of HbˢHbˢ; carriers (HbᴬHbˢ, 50%) have selective survival advantage against severe Plasmodium falciparum malaria",
                        "50% chance of HbˢHbˢ; mosquitoes inject Hbˢ alleles",
                        "75% chance of HbˢHbˢ; Hbˢ is dominant over Hbᴬ"
                    ),
                    correctIndex = 1,
                    explanation = "Crossing HbᴬHbˢ × HbᴬHbˢ gives 1 HbᴬHbᴬ : 2 HbᴬHbˢ : 1 HbˢHbˢ (25% anaemia). Heterozygote carriers gain partial malaria resistance, preserving Hbˢ via natural selection."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q2",
                    scenario = "At Mbarara Regional Referral Hospital, a mother (Blood Group A) and father (Blood Group B) welcome a baby boy whose blood groups as Type O. Alarmed, the father suspects a maternity-ward baby swap until the Biology teacher draws a genetic cross.",
                    question = "Can two parents of Groups A and B genuinely have a Group O child, and what exact probabilities govern their future children?",
                    options = listOf(
                        "Impossible; Group A and B only ever produce AB children",
                        "Completely possible if both parents are heterozygous (Iᴬi × Iᴮi)—yielding 25% AB (IᴬIᴮ), 25% A (Iᴬi), 25% B (Iᴮi), and 25% O (ii)",
                        "Possible only if the mother is homozygous IᴬIᴬ",
                        "Possible only through a maternal blood transfusion"
                    ),
                    correctIndex = 1,
                    explanation = "Because i is recessive to both codominant alleles Iᴬ and Iᴮ, heterozygous Iᴬi × Iᴮi parents have an equal 25% chance of producing each of all four ABO blood groups."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q3",
                    scenario = "A couple exhibits completely normal blood clotting, yet the mother's father suffered from X-linked recessive haemophilia (XʰY) while the father has no family history of bleeding (XᴴY). They already have one healthy daughter.",
                    question = "What must the mother's genotype be, and what is the probability that their NEXT child will be a haemophiliac boy?",
                    options = listOf(
                        "Mother XᴴXᴴ; 0% chance",
                        "Mother is an obligate carrier (XᴴXʰ); 50% of all sons (25% of all pregnancies) inherit XʰY and suffer haemophilia",
                        "Mother XʰXʰ; 100% of children bleed",
                        "Father passes Xʰ on his Y chromosome to 50% of daughters"
                    ),
                    correctIndex = 1,
                    explanation = "An affected father passes his single Xʰ to every daughter (making her carrier XᴴXʰ). With normal father XᴴY, offspring are 25% XᴴXᴴ, 25% XᴴXʰ, 25% XᴴY, 25% XʰY (half of sons)."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q4",
                    scenario = "A patient in Soroti diagnosed with bacterial pneumonia stops taking prescribed amoxicillin after 48 hours as soon as his fever drops. Three weeks later, severe pneumonia relapses and standard amoxicillin fails completely.",
                    question = "Which Darwinian sequence explains how incomplete antibiotic dosing bred drug-resistant bacteria?",
                    options = listOf(
                        "Antibiotics mutated the patient's lung cells into bacteria",
                        "Variation existed (some mutant bacteria carried slight resistance); stopping early killed weak strains while allowing resistant mutants to survive, multiply, and pass resistance genes onward",
                        "Bacteria intentionally decided to block amoxicillin molecules after sensing pills",
                        "White blood cells stopped recognizing all oxygen"
                    ),
                    correctIndex = 1,
                    explanation = "Natural selection acts on pre-existing mutant variation: partial dosing removes susceptible bacteria and frees nutrients/space for resistant strains to dominate."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q5",
                    scenario = "A Ugandan crop geneticist at Namulonge crosses two tall heterozygous F₁ bean plants (Tt × Tt, where T = tall dominant, t = dwarf recessive) and harvests exactly 800 F₂ offspring pods in an experimental plot.",
                    question = "Approximately how many tall plants and dwarf plants should the geneticist expect among the 800 F₂ beans?",
                    options = listOf(
                        "400 tall : 400 dwarf",
                        "600 tall (TT or Tt) : 200 dwarf (tt), matching the 3:1 Mendelian F₂ phenotypic ratio",
                        "700 tall : 100 dwarf",
                        "800 tall : 0 dwarf"
                    ),
                    correctIndex = 1,
                    explanation = "Tt × Tt gives 1 TT : 2 Tt : 1 tt = 3/4 tall (0.75 × 800 = 600) and 1/4 dwarf (0.25 × 800 = 200)."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q6",
                    scenario = "Senior 3 learners survey two traits across 200 students: Trait 1 (ABO blood groups A, B, AB, O) forms four separate bars with no intermediate values; Trait 2 (student height from 142 cm to 186 cm) forms a smooth bell-shaped histogram.",
                    question = "What genetic and environmental differences produce these contrasting graph shapes?",
                    options = listOf(
                        "ABO blood group shows discontinuous variation (single gene locus, unaffected by diet); height shows continuous variation (polygenic + nutrition/health)",
                        "Height is controlled by one dominant allele; blood group changes with exercise",
                        "Both are governed purely by rainfall",
                        "Blood group is polygenic; height is non-heritable"
                    ),
                    correctIndex = 0,
                    explanation = "Discrete traits like ABO blood group depend on one gene with distinct phenotypes; continuous traits like height reflect many additive polygenes plus nutrition."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q7",
                    scenario = "Dairy farmers in Mbarara cross heat- and tick-tolerant indigenous Ankole long-horned cattle with high-milk-yielding European Friesian cows, selecting only top-producing healthy crossbred heifers over generations.",
                    question = "How does this selective breeding resemble yet differ from Darwinian natural selection?",
                    options = listOf(
                        "Both invent brand-new chromosomes in one hour without reproduction",
                        "Both select individuals with desirable traits to breed, but artificial selection relies on human farmer choice for milk/resilience rather than wild predator/climate survival alone",
                        "Natural selection happens faster inside laboratories only",
                        "Artificial selection eliminates all genetic inheritance"
                    ),
                    correctIndex = 1,
                    explanation = "Both processes shift population allele frequencies across generations via differential reproduction, directed by nature vs human breeding goals."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "bio_s4_t1",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Ecology, Energy Flow, Population & Human Impact",
            competency = "Construct pyramids of numbers/biomass/energy, calculate trophic energy efficiency, estimate populations via quadrats and capture-recapture, and design conservation plans for Ugandan ecosystems.",
            textbookSource = "NCDC Biology Learner's Book S4 (Ch. 1–2) • Fountain Secondary Biology S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Food Webs, Ecological Pyramids & Sampling Methods",
                    overview = "Ecosystems cycle matter endlessly (C, N, water) while energy flows one-way from sunlight -> producers -> consumers -> decomposers, losing ~90% at every trophic step.",
                    keyPoints = listOf(
                        "Energy loss (~90% per trophic level -> only ~10% passed on!): lost via respiration (heat), indigestible parts/faeces, urine, and uneaten bones/roots. Hence food chains rarely exceed 4–5 links and Pyramid of Energy is ALWAYS upright!",
                        "Pyramid of Numbers can be inverted (1 giant fig tree supporting 5,000 caterpillars supporting 20 birds!), whereas Pyramid of Biomass (dry mass) is usually upright.",
                        "Quadrat sampling (for stationary plants/slow snails): Throw randomly (never selectively!), count individuals per m², calculate Mean per m² × Total Habitat Area.",
                        "Lincoln Index (Capture-Recapture for mobile fish/grasshoppers): Estimated Total N = (n₁ × n₂) / m, where n₁ = marked initially, n₂ = total in 2nd sample, m = marked individuals recaptured."
                    ),
                    workedExample = "Capture-Recapture in a pond: 40 tilapia caught, tagged safely, and released (n₁ = 40). Next day 50 caught (n₂ = 50), of which 8 carry tags (m = 8):\nEstimated population N = (40 × 50) / 8 = 2,000 / 8 = 250 fish.",
                    ugandaContext = "Fisheries biologists on Lake George and Lake Kyoga use tag-and-recapture surveys and net-size laws to keep Nile tilapia breeding stocks sustainable."
                ),
                SummarySection(
                    heading = "Carbon Cycle, Sewage BOD & Ugandan Conservation",
                    overview = "Human pressure—wetland drainage, overfishing, charcoal deforestation, and untreated sewage—disrupts natural nutrient balances.",
                    keyPoints = listOf(
                        "Carbon Cycle: Photosynthesis ONLY removes atmospheric CO₂; Respiration (plants, animals, decomposers), Combustion (fossil fuels/charcoal), and Decomposition return CO₂.",
                        "Biological Oxygen Demand (BOD) in sewage pollution: Untreated sewage -> bacterial decomposition consumes dissolved O₂ -> BOD spikes high & dissolved O₂ crashes -> clean-water mayfly nymphs die while red bloodworms/rat-tailed maggots survive -> downstream recovery as O₂ replenishes.",
                        "Wetland ecosystem services: Natural flood sponges, heavy-metal/silt bio-filters (papyrus), fish breeding nurseries (mudfish/lungfish), and local craft fibre.",
                        "Invasive species control: Water hyacinth on Lake Victoria blocks light & lowers O₂, controlled via mechanical harvesters and Neochetina weevils."
                    ),
                    workedExample = "Energy flow calculation: If savanna grass captures 50,000 kJ/m²/yr and 10% transfers per trophic level: Grass (50,000) -> Zebra (5,000) -> Lion (500 kJ/m²/yr)!",
                    ugandaContext = "Uganda's Ramsar wetlands (Nakivubo, Lutembe Bay) act as living water purifiers before runoff enters Lake Victoria."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Trophic Level", "Feeding position in a food chain (Producer -> Primary Consumer -> Secondary Consumer -> Tertiary Consumer)."),
                KeyTerm("Lincoln Index", "Population estimate N = (n₁ × n₂) / m using mark-release-recapture sampling."),
                KeyTerm("BOD (Biological Oxygen Demand)", "Amount of dissolved oxygen consumed by microorganisms breaking down organic waste in water."),
                KeyTerm("Pyramid of Energy", "Always upright ecological diagram showing energy flowing through each trophic level per unit time.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s4_t1_q1",
                    scenario = "Ecology learners in Entebbe estimate grasshoppers in a fenced pasture using capture-recapture. On Day 1 they mark 60 grasshoppers with small white paint dots and release them; on Day 2 they catch 45 grasshoppers, 9 bearing white dots. Heavy overnight rain actually washed paint off 3 marked grasshoppers before Day 2.",
                    question = "What Lincoln Index estimate N do their raw counts give, and how did the washed-off paint bias that estimate?",
                    options = listOf(
                        "N = 270; washed-off paint made N look too small",
                        "N = 300 grasshoppers ((60 × 45) / 9); because fewer marked individuals were counted in m, N was OVERESTIMATED above the true population",
                        "N = 540; rain created new grasshoppers",
                        "N = 405; washed-off paint does not affect m"
                    ),
                    correctIndex = 1,
                    explanation = "N = (60 × 45) / 9 = 300. If 3 tags washed off (true m would be 12 -> true N = 225), shrinking denominator m artificially inflates the population estimate."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q2",
                    scenario = "In a Kidepo Valley savanna ecosystem, grass captures 200,000 kJ/m²/yr of solar energy as net primary production, supporting Kob antelopes and apex Lions with ~10% energy transfer between trophic levels.",
                    question = "How much energy reaches the Lion trophic level, and what happens to the ~90% lost at each step (explaining why 8-link food chains cannot exist)?",
                    options = listOf(
                        "20,000 kJ; lions eat grass directly",
                        "2,000 kJ/m²/yr; ~90% dissipates at every step via cellular respiration heat, indigestible faeces, urine, and uneaten bones/roots, starving higher links",
                        "200 kJ; energy multiplies upward",
                        "2,000 kJ; decomposers destroy solar radiation"
                    ),
                    correctIndex = 1,
                    explanation = "200,000 (Grass) -> 20,000 (Kob) -> 2,000 kJ (Lion). Huge respiratory heat and excretory losses make pyramids of energy upright and limit chains to 4–5 levels."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q3",
                    scenario = "An agro-processing factory near Jinja leaks untreated organic effluent into a slow stream. Monitoring shows at 200 m downstream: bacteria count and BOD spike, dissolved O₂ plunges near zero, and ammonia peaks; by 5 km downstream, nitrates peak, green algae bloom, and dissolved O₂ climbs back to normal.",
                    question = "Which organisms survive at 200 m vs disappearing, and what drives the oxygen recovery 5 km downstream?",
                    options = listOf(
                        "Nile perch thrive at 200 m; O₂ rises because bacteria stop existing",
                        "Clean-water fish & mayfly nymphs suffocate at 200 m while red bloodworms/rat-tailed maggots survive; 5 km downstream organic waste finishes decaying so algal photosynthesis (fed by nitrates) and surface re-aeration restore O₂",
                        "Papyrus roots consume 100% of river oxygen",
                        "Water boils at 200 m releasing pure oxygen"
                    ),
                    correctIndex = 1,
                    explanation = "High BOD from aerobic decomposers strips O₂ near the outfall; downstream mineralization yields nitrates feeding photosynthetic algae alongside atmospheric re-aeration."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q4",
                    scenario = "On a 50 m × 20 m (1,000 m²) grazing paddock in Mbarara, learners throw a 0.5 m × 0.5 m square quadrat 10 times randomly—NOT selectively on dense patches—counting 4, 2, 5, 3, 6, 1, 4, 3, 5, and 2 invasive tick-berry weeds (total 35 weeds).",
                    question = "What is the mean weed density per m² and the estimated total weed population across the entire 1,000 m² paddock?",
                    options = listOf(
                        "Mean 3.5 weeds/m²; total 3,500 weeds",
                        "Mean 14.0 weeds/m² (35 / 2.5 m²); estimated total 14,000 weeds across 1,000 m²",
                        "Mean 7.0 weeds/m²; total 7,000 weeds",
                        "Mean 0.35 weeds/m²; total 350 weeds"
                    ),
                    correctIndex = 1,
                    explanation = "Area of 10 quadrats = 10 × (0.5 × 0.5) = 2.5 m². Density = 35 / 2.5 = 14 weeds/m². Total = 14 × 1,000 = 14,000 weeds."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q5",
                    scenario = "A Kampala suburb council proposes filling a natural Nakivubo-style papyrus wetland with murram soil to construct an open lorry park, arguing that 'papyrus is idle unproductive bush.'",
                    question = "Which vital ecological and economic services would infilling the papyrus wetland destroy?",
                    options = listOf(
                        "Natural flood-sponge storage, heavy-metal/nitrate bio-filtration protecting Lake Victoria drinking water intakes, and fish/bird breeding nurseries",
                        "Underground crude oil generation and desert formation",
                        "Atmospheric nitrogen elimination",
                        "Glacier accumulation on Kampala hills"
                    ),
                    correctIndex = 0,
                    explanation = "Papyrus wetlands absorb stormwater surges, trap urban pollutants and sewage nitrates, and shelter native fish/biodiversity."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q6",
                    scenario = "Dense mats of invasive water hyacinth block landing sites along Lake Victoria, trapping fishing canoes, shutting out sunlight from submerged water plants, and collapsing dissolved oxygen beneath the mats.",
                    question = "Which integrated biological and mechanical management plan controls water hyacinth without poisoning native Nile tilapia?",
                    options = listOf(
                        "Pouring concentrated diesel and copper sulfate across the whole bay",
                        "Combining mechanical harvesting (turning harvested hyacinth into organic compost/briquettes) with host-specific biological control weevils (Neochetina)",
                        "Dumping raw sewage onto the mats to sink them",
                        "Draining Lake Victoria by 10 metres"
                    ),
                    correctIndex = 1,
                    explanation = "Host-specific Neochetina weevils weaken hyacinth growth sustainably alongside physical harvesting, avoiding toxic herbicides that kill fish."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q7",
                    scenario = "Smallholder farmers in Kabale intercrop climbing beans with maize without synthetic nitrogen fertilizer, yet soil tests show root-zone nitrate levels remain high—while an adjacent waterlogged swamp loses soil nitrates into N₂ gas.",
                    question = "Which two contrasting soil bacteria explain nitrate enrichment in bean roots vs nitrate loss in the airless swamp?",
                    options = listOf(
                        "Anaerobic yeast adds nitrates; Rhizobium destroys them",
                        "Symbiotic Rhizobium bacteria in bean root nodules fix N₂ gas into nitrates, whereas anaerobic denitrifying bacteria in waterlogged soil convert nitrates back to atmospheric N₂",
                        "Fungi photosynthesize nitrogen directly from sunlight",
                        "Earthworms convert phosphorus into nitrogen gas"
                    ),
                    correctIndex = 1,
                    explanation = "Aerobic Rhizobium fix nitrogen inside legume nodules, while waterlogged anoxic soils favor denitrifying bacteria that deplete usable soil nitrates."
                )
            )
        ),
        StudyTopic(
            id = "bio_s4_t2",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Immunity, Diseases, Biotechnology & UCE Health",
            competency = "Differentiate active vs passive immunity and vaccines, explain malaria/cholera/HIV/TB prevention, and evaluate recombinant insulin and fermentation biotechnology.",
            textbookSource = "NCDC Biology Learner's Book S4 (Ch. 3–4) • MK Secondary Biology S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Immunity, Vaccination & Pathogen Control",
                    overview = "The immune system defends against bacteria, viruses, fungi, and protozoa via physical barriers, phagocytes, and antigen-specific lymphocyte antibodies.",
                    keyPoints = listOf(
                        "Defences: Non-specific (skin barrier, stomach HCl, ciliated trachea mucus, clotting, phagocytes). Specific (B-lymphocytes produce matching ANTIBODIES + long-lived MEMORY CELLS).",
                        "Active Immunity (LONG-LASTING — body makes its own antibodies & memory cells): Natural (recovering from infection) OR Artificial (VACCINATION with weakened/dead pathogen or mRNA/antigen -> fast huge secondary response on re-exposure!).",
                        "Passive Immunity (IMMEDIATE but TEMPORARY — receives pre-made antibodies, NO memory cells): Natural (maternal IgG across placenta & IgA in breastmilk colostrum!) OR Artificial (antivenom/tetanus antiserum injection).",
                        "Key Ugandan diseases: Malaria (Plasmodium protozoon via female Anopheles); Cholera (Vibrio cholerae bacterium via contaminated water -> severe watery diarrhoea treated urgently with ORS!); TB (Mycobacterium tuberculosis airborne -> BCG vaccine + full DOTS antibiotics); HIV (retrovirus destroying CD4 T-helper lymphocytes -> suppressed immunity -> ART antiretroviral therapy suppresses viral load)."
                    ),
                    workedExample = "Primary vs Secondary Immune Graph: 1st vaccine dose triggers slow, low antibody peak after a lag; 2nd booster dose triggers memory cells to produce a MUCH FASTER, MUCH HIGHER antibody peak lasting months/years.",
                    ugandaContext = "Uganda's UNEPI childhood immunization schedule (BCG, Polio, DPT-HepB-Hib, Measles-Rubella, HPV) creates herd immunity protecting entire school communities."
                ),
                SummarySection(
                    heading = "Biotechnology: Fermentation, Genetic Engineering & Tissue Culture",
                    overview = "Biotechnology harnesses microorganisms and DNA engineering to manufacture insulin, vaccines, yoghurt, bread, and resilient crops.",
                    keyPoints = listOf(
                        "Traditional Fermentation: Lactobacillus bacteria ferment milk lactose -> lactic acid (thickens protein into yoghurt/bongo); Yeast anaerobic respiration produces CO₂ to raise bread dough or ethanol for biofuels.",
                        "Genetic Engineering (Recombinant DNA): Cut human insulin gene using RESTRICTION ENZYME -> cut bacterial plasmid with SAME enzyme -> join with DNA LIGASE -> insert into E. coli -> culture in sterile fermenter -> harvest pure human insulin (eliminates animal allergy & ethical issues!).",
                        "Fermenter controls: Cooling water jacket (removes metabolic heat so enzymes don't denature), paddles (mix nutrients/O₂), pH & temperature probes, sterile air sparger.",
                        "Ethical & biosafety considerations: GM crop pollen escape vs higher drought/pest resistance (e.g., cassava brown streak research at NARO Kawanda)."
                    ),
                    workedExample = "Why use the SAME restriction enzyme on both human DNA and bacterial plasmid? It cuts identical complementary 'sticky ends', allowing DNA ligase to anneal the human gene smoothly into the circular plasmid.",
                    ugandaContext = "NARO scientists at Kawanda and Namulonge apply tissue culture and molecular biology to combat Banana Bacterial Wilt and Cassava Mosaic Disease."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Active Immunity", "Long-term protection where the body's own lymphocytes produce antibodies and memory cells after infection or vaccination."),
                KeyTerm("Passive Immunity", "Short-term immediate protection from receiving ready-made antibodies (e.g., breastmilk or antivenom)."),
                KeyTerm("Oral Rehydration Salts (ORS)", "Life-saving glucose-salt solution replacing lost water and electrolytes in cholera/diarrhoea patients."),
                KeyTerm("Recombinant DNA", "DNA engineered by joining a desired gene (e.g., human insulin) into a bacterial plasmid using restriction enzymes and ligase.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s4_t2_q1",
                    scenario = "A mother in Masaka exclusively feeds her newborn on colostrum and breastmilk while faithfully taking her infant for UNEPI Measles-Rubella and Polio vaccines (including booster doses). A blood graph shows antibody levels after the booster rising twice as fast and 10× higher than after Dose 1.",
                    question = "How do breastmilk vs vaccines confer immunity differently, and what explains the dramatic booster response?",
                    options = listOf(
                        "Breastmilk provides permanent active immunity; vaccines inject maternal red cells",
                        "Breastmilk gives natural PASSIVE immunity (temporary pre-made IgA antibodies); vaccines trigger artificial ACTIVE immunity producing long-lived memory B-lymphocytes that erupt rapidly on booster exposure",
                        "Both destroy memory lymphocytes",
                        "Boosters only neutralize antibiotics"
                    ),
                    correctIndex = 1,
                    explanation = "Maternal milk offers temporary passive protection without infant memory cells; vaccines generate antigen-specific memory cells responsible for the fast, huge secondary response."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q2",
                    scenario = "After flash floods overwhelm pit latrines in a fishing landing site, 18 residents develop sudden profuse painless 'rice-water' diarrhoea, sunken eyes, and low blood pressure. Lab swabs confirm Vibrio cholerae.",
                    question = "What immediate life-saving treatment prevents fatal hypovolemic shock, and why does ORS include BOTH glucose and salt?",
                    options = listOf(
                        "Withhold all water until vomiting stops",
                        "Administer Oral Rehydration Solution (ORS) or IV Ringer's immediately—glucose triggers coupled Na⁺ co-transport in intestinal villi, drawing water osmotically back into blood",
                        "Give tetanus antiserum only",
                        "Feed dry roasted cassava exclusively"
                    ),
                    correctIndex = 1,
                    explanation = "Cholera toxin forces massive intestinal salt/water loss; ORS exploits sodium-glucose cotransporters so water is absorbed rapidly across the gut."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q3",
                    scenario = "Inside a sterile industrial fermenter culturing recombinant E. coli for human insulin, paddles stir oxygen and glucose broth continuously. Halfway through the run, the cooling-water jacket pump fails, pushing broth temperature from 37 °C up to 55 °C, and insulin yield crashes to zero.",
                    question = "Why does temperature climb inside sealed fermenters, and why did 55 °C halt insulin synthesis?",
                    options = listOf(
                        "Paddles boil water mechanically; bacteria switch to photosynthesis",
                        "Bacterial respiration releases metabolic heat; without cooling, 55 °C denatures bacterial enzymes and recombinant synthesis machinery, killing the culture",
                        "Oxygen liquefies at 55 °C",
                        "DNA ligase accelerates 100× at 55 °C"
                    ),
                    correctIndex = 1,
                    explanation = "Dense microbial respiration generates steady heat; cooling jackets keep ~37 °C because temperatures above ~45–55 °C denature enzyme active sites."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q4",
                    scenario = "Two patients test HIV-positive: Patient A starts daily Antiretroviral Therapy (ART) suppressing viral load to undetectable; Patient B refuses ART for 6 years until CD4 lymphocyte counts drop below 150 cells/µL and disseminated Tuberculosis strikes.",
                    question = "Which specific immune mechanism explains why untreated HIV opens the door to opportunistic TB?",
                    options = listOf(
                        "HIV mutates directly into Mycobacterium tuberculosis",
                        "HIV selectively infects and destroys CD4 T-helper lymphocytes, crippling both antibody activation and cell-mediated macrophage killing of pathogens",
                        "HIV dissolves all bone marrow erythrocytes immediately",
                        "ART triggers latent tuberculosis bacteria"
                    ),
                    correctIndex = 1,
                    explanation = "CD4 T-helper cells orchestrate adaptive immunity; losing them in untreated AIDS leaves the patient defenseless against opportunistic infections."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q5",
                    scenario = "A biotechnology student isolates the human insulin gene using restriction enzyme EcoRI, then accidentally opens the bacterial plasmid ring using a DIFFERENT enzyme, BamHI, before adding DNA ligase.",
                    question = "Why will the recombinant plasmid fail to assemble cleanly?",
                    options = listOf(
                        "EcoRI dissolves glass flasks",
                        "Different restriction enzymes cut non-complementary sticky-end base sequences, preventing hydrogen-bond pairing before DNA ligase can seal the backbone",
                        "Plasmids are single-stranded RNA",
                        "Ligase functions only inside chloroplast stroma"
                    ),
                    correctIndex = 1,
                    explanation = "Matching restriction cuts produce complementary overhanging sticky ends so the human gene anneals cleanly into the plasmid vector."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q6",
                    scenario = "In a dairy-and-bakery school workshop in Mbarara, learners use Lactobacillus bacteria to thicken warm boiled-and-cooled milk into yoghurt (bongo), while next door bakers mix Saccharomyces yeast into wheat dough which rises double in size.",
                    question = "Which distinct biochemical fermentation products cause milk thickening in yoghurt vs dough rising in bread?",
                    options = listOf(
                        "Yoghurt produces oxygen; bread produces lactic acid",
                        "Lactobacillus ferments lactose into lactic acid (lowering pH to coagulate milk proteins); Yeast respires sugars anaerobically releasing CO₂ gas bubbles that expand dough (plus trace ethanol baked off)",
                        "Both rely on photosynthesis",
                        "Yeast produces methane; Lactobacillus produces starch"
                    ),
                    correctIndex = 1,
                    explanation = "Lactic acid fermentation curdles casein proteins in yoghurt, whereas alcoholic yeast fermentation traps CO₂ gas inside elastic gluten dough."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q7",
                    scenario = "In an urban parish where 95% of children received UNEPI Measles vaccinations, an unvaccinated newborn with cancer immunity risk stays protected from outbreaks—until vaccine rumors drop uptake to 55% and severe measles erupts.",
                    question = "Which epidemiological concept explains why high coverage protects even vulnerable unvaccinated babies, and why dropping to 55% triggered outbreaks?",
                    options = listOf(
                        "Passive maternal osmosis",
                        "Herd immunity—when enough immunized hosts block transmission chains, the pathogen cannot spread easily until susceptible host numbers climb above threshold",
                        "Antibiotic resistance of measles virus",
                        "Active vaccination of mosquitoes"
                    ),
                    correctIndex = 1,
                    explanation = "Herd immunity breaks pathogen transmission chains; falling below the herd-immunity threshold (~90–95% for measles) allows rapid epidemic spread."
                )
            )
        ),
        StudyTopic(
            id = "bio_s4_t3",
            subjectId = "biology",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "UCE Practical Investigations & Competency Synthesis",
            competency = "Design controlled biological experiments, draw accurately labelled biological specimens with magnification, and integrate physiology, genetics, and ecology to solve UNEB UCE scenarios.",
            textbookSource = "NCDC Biology Learner's Book S4 (Ch. 5) • UNEB UCE Competency Biology Guide",
            summarySections = listOf(
                SummarySection(
                    heading = "Biological Drawing Standards & Controlled Experimental Design",
                    overview = "UNEB Biology practicals award marks strictly for scientific observation, clean single-line pencil drawings, experimental controls, and evidence-based reasoning.",
                    keyPoints = listOf(
                        "Biological Drawing Rules: Large size (≥ half page space), sharp HB pencil, continuous clean outlines (NO sketching/shading!), horizontal ruler-drawn label lines that NEVER cross, Title + View + Magnification stated below.",
                        "Experimental Controls: Every experiment needs a Control identical in every variable EXCEPT the one being tested (e.g., BOILED enzyme control proves living enzyme—not pH/heat alone—caused reaction; dark box vs lit window; dry seeds vs soaked seeds).",
                        "Germination requirements test (4 tubes): (A) Moist cotton + air + 25 °C (germinates!), (B) Dry cotton + air + 25 °C (no water), (C) Boiled cooled water + oil layer (no O₂), (D) Moist + air in fridge 4 °C (too cold for enzymes).",
                        "Reporting data: Plot Independent variable on X-axis and Dependent variable on Y-axis with full units and clear scales."
                    ),
                    workedExample = "Why use BOILED yeast/saliva as a control in an enzyme practical? Boiling denatures the enzyme permanently while keeping all salts and water identical—proving the catalytic effect was biological!",
                    ugandaContext = "Practical seed-viability and soil-pH testing skills empower learners supporting family farms and community health clubs across Uganda."
                ),
                SummarySection(
                    heading = "Tackling Multi-Concept UNEB UCE Scenario Items",
                    overview = "UCE Biology items weave nutrition, respiration, excretion, genetics, and ecology into single authentic community case studies.",
                    keyPoints = listOf(
                        "Step 1: Read the entire scenario carefully and list every biological clue (symptoms, plant leaf colour, blood/urine data, habitat disturbance).",
                        "Step 2: Link each clue to its exact organ, hormone, enzyme, ion, or ecological cycle.",
                        "Step 3: Explain CAUSE -> MECHANISM -> CONSEQUENCE step by step (e.g., wetland drainage -> loss of silt filtration -> eutrophication -> algal bloom -> O₂ depletion -> fish death).",
                        "Step 4: Propose realistic, scientifically sound community interventions."
                    ),
                    workedExample = "Integrated UCE scenario: Farmer notices maize stunted/yellow + high fertilizer runoff into fish pond + mosquito larvae in pond edges -> Diagnose: Nitrogen/Mg²⁺ deficiency + eutrophication anoxia + malaria vector breeding -> Advise legume crop rotation, buffer grass strips along pond, and introducing insectivorous tilapia/guppies.",
                    ugandaContext = "System-level thinking equips Ugandan graduates to solve interconnected health, agricultural, and environmental challenges sustainably."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Experimental Control", "Comparison setup identical to the test except lacking the factor under investigation."),
                KeyTerm("Epigeal Germination", "Seed germination where cotyledons are pushed above ground (e.g., bean) vs hypogeal (maize, below ground)."),
                KeyTerm("Biological Drawing", "Accurate, unshaded, single-line pencil diagram with non-crossing ruler label lines and magnification."),
                KeyTerm("Integrated Analysis", "Connecting physiological, genetic, and ecological mechanisms to solve a real-life scenario.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "bio_s4_t3_q1",
                    scenario = "A candidate sets up four flasks with viable bean seeds to test germination requirements: Flask 1 (moist cotton, 25 °C, open air); Flask 2 (dry cotton, 25 °C, open air); Flask 3 (boiled cooled water + oil seal on top, 25 °C); Flask 4 (moist cotton, 2 °C refrigerator, open air).",
                    question = "Which flask germinates successfully, and what specific factors do Flasks 3 and 4 independently prove?",
                    options = listOf(
                        "Only Flask 1 germinates; Flask 3 proves dissolved Oxygen is essential for aerobic germination respiration, and Flask 4 proves Warmth is needed for seed enzymes",
                        "Flasks 1 and 3 germinate; Flask 4 proves light is mandatory",
                        "Only Flask 2 germinates; Flask 3 proves oil feeds seeds",
                        "All four flasks germinate identically"
                    ),
                    correctIndex = 0,
                    explanation = "Seeds lack chlorophyll so light isn't needed initially, but require Water (missing in 2), Oxygen (blocked in 3), and Warmth (too cold in 4)."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q2",
                    scenario = "In a UCE enzyme practical using fresh Irish potato cubes + hydrogen peroxide (H₂O₂), brisk effervescence produces gas that relights a glowing splint. Tube B contains identical mass of BOILED-then-cooled potato cubes + H₂O₂ and shows zero bubbles.",
                    question = "What gas was released in Tube A, and why was Tube B essential as an experimental control?",
                    options = listOf(
                        "CO₂ gas; Tube B proves starch reacts faster when boiled",
                        "Oxygen gas from catalase breakdown of H₂O₂; Tube B proves living, undenatured enzyme structure—not non-living potato minerals or water—caused catalysis",
                        "Hydrogen gas; Tube B heats the peroxide",
                        "Nitrogen gas; Tube B measures glass volume"
                    ),
                    correctIndex = 1,
                    explanation = "Catalase converts H₂O₂ -> H₂O + O₂ (relighting a glowing splint); boiling permanently denatures the protein enzyme, proving biological catalysis."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q3",
                    scenario = "A UCE Biology candidate examines a fresh Hibiscus flower measuring 2.4 cm wide across its ovary/calyx base and draws a neat longitudinal section whose drawing width measures 9.6 cm—yet loses 2 marks under UNEB drawing rules.",
                    question = "What is the exact drawing magnification, and which drawing fault would cost those 2 marks?",
                    options = listOf(
                        "Magnification ×0.25; using a sharp HB pencil",
                        "Magnification ×4.0 (9.6 ÷ 2.4); shading petals artistically, sketchy/broken outlines, or crossing label lines with arrowheads",
                        "Magnification ×4.0; writing title and magnification underneath",
                        "Magnification ×2.4; drawing continuous single outlines"
                    ),
                    correctIndex = 1,
                    explanation = "Magnification = Drawing ÷ Specimen = 9.6 / 2.4 = ×4.0. UNEB forbids pencil shading, hairy/sketchy lines, and crossing/arrowed label lines."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q4",
                    scenario = "UCE Integrated Scenario: Residents around a brick-making valley in Wakiso leave flooded clay pits open, place unlined pit latrines beside a shallow spring, and cultivate maize up bare steep hillsides without contours—suffering simultaneous malaria, cholera, and muddy flooding.",
                    question = "Which integrated biological action plan breaks ALL THREE cycles simultaneously?",
                    options = listOf(
                        "Pour excess NPK fertilizer into the flooded clay pits",
                        "Drain/fill stagnant clay pits (removing Anopheles breeding), seal/relocate latrines + boil/chlorinate water (blocking Vibrio transmission), and build contour grass bunds/agroforestry (halting erosion & silting)",
                        "Clear the remaining valley trees to dry the mud",
                        "Distribute antibiotics only without fixing water or pits"
                    ),
                    correctIndex = 1,
                    explanation = "Eliminating vector breeding habitats, interrupting faecal-oral water contamination, and anchoring steep soils solves all three linked community hazards."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q5",
                    scenario = "Students place 20 soaked living germinating maize seeds in Respirometer A over a small dish of Potassium Hydroxide (KOH) pellets (which absorb CO₂) attached to a capillary tube with an ink drop; Respirometer B holds 20 boiled dead seeds over KOH.",
                    question = "Which direction will the ink drop move in Respirometer A vs Respirometer B after 30 minutes at 25 °C?",
                    options = listOf(
                        "Moves away from seeds in A; moves toward seeds in B",
                        "Moves steadily TOWARD the seeds in A (living seeds consume O₂ while KOH absorbs released CO₂, lowering gas pressure); stays stationary in B",
                        "Stays stationary in both tubes",
                        "Both ink drops shoot outward equally"
                    ),
                    correctIndex = 1,
                    explanation = "Because KOH absorbs all respired CO₂, any inward drop movement measures pure aerobic O₂ consumption by living germinating seeds."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q6",
                    scenario = "Using a bubble potometer fitted with a freshly cut hibiscus leafy shoot, learners record the air-bubble distance moved in 5 minutes under three conditions: Still dim room = 12 mm; Bright warm sun + electric fan = 44 mm; Clear polythene bag misted inside covering leaves = 4 mm.",
                    question = "What transpiration rate (mm/min) occurs under bright sun + fan, and why did the misted polythene bag drop the rate to 0.8 mm/min?",
                    options = listOf(
                        "8.8 mm/min; trapped humid vapour eliminated the leaf-to-air water-vapour diffusion gradient",
                        "4.4 mm/min; plastic blocked oxygen uptake",
                        "220 mm/min; fan pushed water backward out of roots",
                        "8.8 mm/min; polythene froze stomata closed"
                    ),
                    correctIndex = 0,
                    explanation = "44 mm ÷ 5 min = 8.8 mm/min. Wind sweeps humid boundary layers away raising transpiration, whereas trapped humidity in the bag flattens the diffusion gradient."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q7",
                    scenario = "During a UCE practical food-test on an unknown mashed seed extract, Tube 1 turns brick-red when heated with Benedict's solution; Tube 2 turns purple/violet with NaOH + 1% CuSO₄ (Biuret); Tube 3 turns deep blue-black with iodine.",
                    question = "Which exact combination of nutrients is present in the seed extract?",
                    options = listOf(
                        "Sucrose, Vitamin C, and lipid only",
                        "Reducing sugars (Benedict's brick-red), Proteins (Biuret violet), and Starch (iodine blue-black)",
                        "Protein and cellulose only",
                        "Starch and fat only"
                    ),
                    correctIndex = 1,
                    explanation = "Brick-red Benedict's precipitate = reducing sugars; Biuret purple = peptide bonds/protein; blue-black iodine = starch."
                )
            )
        )
    )
}
