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
                    scenario = "In a Senior 1 Biology practical in Kampala, a learner observes a palisade leaf cell and a root hair cell from a bean seedling under a microscope with a ×10 eyepiece and ×40 objective lens.",
                    question = "Which organelle is abundant in the palisade cell but ABSENT in the underground root hair cell, and what is the total magnification?",
                    options = listOf(
                        "Chloroplasts absent in root hair; total magnification ×400",
                        "Mitochondria absent in root hair; total magnification ×50",
                        "Cell wall absent in root hair; total magnification ×400",
                        "Nucleus absent in palisade cell; total magnification ×4,000"
                    ),
                    correctIndex = 0,
                    explanation = "Root hair cells live underground in darkness so they lack chloroplasts (while retaining mitochondria for active ion uptake); total magnification = 10 × 40 = ×400."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q2",
                    scenario = "A student draws a cheek epithelial cell 30 mm wide from a micrograph marked ×600 magnification.",
                    question = "What is the actual diameter of the cheek cell in micrometres (μm)?",
                    options = listOf("20 μm", "50 μm", "180 μm", "500 μm"),
                    correctIndex = 1,
                    explanation = "30 mm = 30,000 μm. Actual size = Image / Magnification = 30,000 / 600 = 50 μm."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q3",
                    scenario = "While classifying organisms found on a decomposing banana stem in Mukono, learners examine mushrooms, bacteria, and earthworms. One learner classifies mushrooms as plants because they grow out of soil.",
                    question = "Why do biologists place mushrooms in Kingdom Fungi instead of Kingdom Plantae?",
                    options = listOf(
                        "Mushrooms lack chlorophyll, have chitin cell walls, and feed saprophytically by extracellular digestion",
                        "Mushrooms lack cell walls completely",
                        "Mushrooms carry out photosynthesis only at night",
                        "Mushrooms belong to Kingdom Monera"
                    ),
                    correctIndex = 0,
                    explanation = "Fungi lack chloroplasts/chlorophyll, have chitin (not cellulose) walls, and secrete enzymes onto dead organic matter to absorb soluble nutrients."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q4",
                    scenario = "An agricultural researcher writes a report on East African maize pests and needs to format the scientific name of maize in handwritten notes.",
                    question = "Which handwritten format strictly obeys binomial nomenclature rules?",
                    options = listOf(
                        "zea mays (not underlined)",
                        "Zea mays (with 'Zea' and 'mays' underlined separately)",
                        "ZEA MAYS",
                        "Zea Mays (underlined together as one word)"
                    ),
                    correctIndex = 1,
                    explanation = "Genus ('Zea') starts with a capital letter, species ('mays') is lowercase, and in handwriting each word is underlined separately."
                ),
                QuizQuestion(
                    id = "bio_s1_t1_q5",
                    scenario = "A livestock farmer in Mbarara finds an external parasite on a cow. Under a hand lens, the specimen has NO antennae, NO wings, 2 main body parts, and 4 pairs (8) of jointed legs.",
                    question = "To which arthropod class does this parasite belong?",
                    options = listOf("Insecta", "Arachnida (tick)", "Crustacea", "Diplopoda"),
                    correctIndex = 1,
                    explanation = "8 legs (4 pairs), 2 body regions (cephalothorax + abdomen), and no antennae/wings define Class Arachnida (ticks, mites, spiders)."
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
                    scenario = "After heavy rains in Wakiso, stagnant puddles form near a boarding school, and malaria cases rise. The Health Club investigates mosquito larvae lying flat and parallel to the water surface.",
                    question = "Which mosquito genus did they identify, and which practical intervention disrupts its aquatic larval breathing most effectively?",
                    options = listOf(
                        "Culex; spray insecticide inside classrooms only",
                        "Anopheles; drain/fill puddles or apply a thin oil film/larvicide to suffocate larvae at the water surface",
                        "Aedes; plant tall grass around dormitories",
                        "Housefly; close classroom windows"
                    ),
                    correctIndex = 1,
                    explanation = "Anopheles larvae lack a long breathing tube so they lie parallel to the surface; draining breeding sites or blocking surface tension/spiracles kills larvae before adulthood."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q2",
                    scenario = "An S1 agriculture group tests three soil samples (X, Y, Z) by pouring 100 cm³ of water through 100 g of each in funnels. Sample X drains 82 cm³ in 1 minute; Sample Y drains 15 cm³ after 10 minutes; Sample Z drains 48 cm³ moderately.",
                    question = "Identify soils X, Y, and Z, and state which is best for growing cabbages and beans:",
                    options = listOf(
                        "X = Sand, Y = Clay, Z = Loam; Loam (Z) is best due to balanced drainage, aeration, and water retention",
                        "X = Clay, Y = Sand, Z = Loam; Clay (Y) is best",
                        "X = Loam, Y = Clay, Z = Sand; Sand (X) is best",
                        "X = Silt, Y = Loam, Z = Clay; Clay (Y) is best"
                    ),
                    correctIndex = 0,
                    explanation = "Large sand pores drain fastest (X = 82 cm³); tiny clay pores trap water causing waterlogging (Y = 15 cm³); loam (Z) balances air and moisture."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q3",
                    scenario = "A student weighs 40.0 g of fresh garden soil from Mbale, dries it in an oven at 105 °C to constant mass of 32.0 g, and then heats the dry soil strongly over a Bunsen flame until constant mass of 28.8 g.",
                    question = "What are the percentages of WATER (in fresh soil) and HUMUS (in dry soil)?",
                    options = listOf(
                        "Water = 20%; Humus = 10%",
                        "Water = 8%; Humus = 20%",
                        "Water = 10%; Humus = 28%",
                        "Water = 25%; Humus = 12%"
                    ),
                    correctIndex = 0,
                    explanation = "Water lost = 40.0 - 32.0 = 8.0 g -> (8/40)×100% = 20%. Humus burned = 32.0 - 28.8 = 3.2 g -> (3.2/32.0)×100% = 10%."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q4",
                    scenario = "During a prolonged rainy season in low-lying fields near Lake Kyoga, water fills all soil air spaces for weeks and maize leaves turn pale yellow despite earlier fertilizer application.",
                    question = "Which microbial process depletes usable nitrates under waterlogged anaerobic conditions?",
                    options = listOf(
                        "Nitrogen fixation by Rhizobium",
                        "Denitrification by anaerobic bacteria converting NO₃⁻ into escaping N₂ gas",
                        "Photosynthesis in maize roots",
                        "Earthworm burrowing"
                    ),
                    correctIndex = 1,
                    explanation = "In oxygen-poor waterlogged soils, denitrifying bacteria reduce soil nitrates to atmospheric nitrogen gas, starving crops of nitrogen."
                ),
                QuizQuestion(
                    id = "bio_s1_t2_q5",
                    scenario = "To prepare an effective school sensitization poster against cholera in a crowded trading centre, learners trace how houseflies spread Vibrio cholerae.",
                    question = "At which stage of the housefly's COMPLETE metamorphosis do maggots feed on uncovered pit-latrine waste before pupating?",
                    options = listOf("Nymph stage", "Larva (maggot) stage", "Egg stage", "Pupa stage"),
                    correctIndex = 1,
                    explanation = "Houseflies undergo complete metamorphosis (Egg -> Larva/maggot -> Pupa -> Adult); maggots actively feed in decaying organic waste."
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
                    scenario = "A Senior 1 learner in Soroti places 50 mm potato strips into four sugar solutions: 0.0 M, 0.2 M, 0.4 M, and 0.8 M. After 45 minutes, the strip in 0.4 M remains exactly 50 mm long, while the 0.8 M strip shrinks to 44 mm.",
                    question = "What does the 0.4 M result reveal, and why did the 0.8 M strip shrink?",
                    options = listOf(
                        "0.4 M is isotonic to the potato cell sap; in 0.8 M water left the cells by osmosis toward the lower water potential outside",
                        "0.4 M boiled the potato; in 0.8 M sugar entered the cells by osmosis",
                        "0.8 M is isotonic; 0.4 M caused plasmolysis",
                        "Active transport pumped starch out of the 0.8 M strip"
                    ),
                    correctIndex = 0,
                    explanation = "Zero net length change indicates equal water potential inside and outside (isotonic = 0.4 M); higher external concentration (0.8 M) draws water out by osmosis."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q2",
                    scenario = "A student tests sugarcane juice in Jinja. Adding Iodine stays brown. Boiling with Benedict's solution directly stays blue. She then boils a fresh sample with dilute HCl, cools and neutralizes with NaHCO₃, and boils again with Benedict's—obtaining a brick-red precipitate.",
                    question = "Which nutrient was present in the sugarcane juice?",
                    options = listOf("Starch", "Non-reducing sugar (sucrose)", "Protein", "Lipids"),
                    correctIndex = 1,
                    explanation = "Negative direct Benedict's turning positive brick-red only after HCl hydrolysis confirms a non-reducing sugar (sucrose)."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q3",
                    scenario = "A clinical lab checks three test tubes containing boiled egg-white protein + Pepsin enzyme at 37 °C: Tube 1 at pH 2 (HCl), Tube 2 at pH 7 (water), Tube 3 at pH 9 (NaHCO₃). Only Tube 1 clears within 10 minutes.",
                    question = "What biological principle does Tube 1 demonstrate?",
                    options = listOf(
                        "Pepsin is a stomach protease whose optimum activity occurs in acidic pH 2",
                        "HCl alone digests protein without pepsin",
                        "Pepsin works fastest in strong alkalis",
                        "37 °C denatures human enzymes"
                    ),
                    correctIndex = 0,
                    explanation = "Gastric pepsin has an acidic optimum around pH 1.5–2.5 (provided by stomach HCl) and is inactive at neutral/alkaline pH."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q4",
                    scenario = "A health worker visiting a rural clinic examines an 18-month-old child fed mainly watery maize porridge after weaning, showing swollen belly/oedema, thin discoloured hair, and poor wound healing.",
                    question = "Which deficiency condition is shown, and which local Ugandan foods should supplement the child's diet?",
                    options = listOf(
                        "Scurvy; add dry white rice",
                        "Kwashiorkor (protein deficiency); enrich porridge with groundnut paste, silverfish (mukene) powder, milk, or mashed beans",
                        "Rickets; avoid sunlight",
                        "Beriberi; feed pure sugar"
                    ),
                    correctIndex = 1,
                    explanation = "Oedema and hair/skin changes on a high-starch low-protein diet characterize Kwashiorkor, treated with protein-rich local foods like mukene, milk, eggs, and beans."
                ),
                QuizQuestion(
                    id = "bio_s1_t3_q5",
                    scenario = "An experiment measures nitrate uptake by young barley roots under normal air vs roots bubbling nitrogen gas (zero oxygen). Nitrate uptake drops by 90% without oxygen.",
                    question = "Why does oxygen deprivation halt root nitrate uptake?",
                    options = listOf(
                        "Osmosis needs oxygen gas directly",
                        "Root hairs absorb nitrates against a concentration gradient via active transport, which requires ATP from aerobic respiration",
                        "Nitrogen gas freezes root hairs",
                        "Diffusion stops without oxygen"
                    ),
                    correctIndex = 1,
                    explanation = "Active transport uses ATP energy generated during aerobic respiration; without O₂, ATP supply falls and active uptake ceases."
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
                    scenario = "An S2 student tests a destarched potted plant leaf that had part of it enclosed inside a sealed flask containing Potassium Hydroxide (KOH) pellets for 6 hours in bright sunlight, then tests it for starch.",
                    question = "What result appears inside vs outside the flask, and why?",
                    options = listOf(
                        "Inside stays brown (no starch) because KOH absorbed CO₂; outside turns blue-black",
                        "Inside turns blue-black because KOH released extra oxygen",
                        "Both parts stay brown because sunlight cannot enter glass",
                        "Inside turns brick-red due to potassium uptake"
                    ),
                    correctIndex = 0,
                    explanation = "KOH absorbs CO₂, proving carbon dioxide is essential for photosynthesis to synthesize starch."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q2",
                    scenario = "In a forestry demonstration in Mukono, a worker accidentally cuts a complete 3 cm ring of outer bark all the way around a young avocado tree trunk, removing the phloem while leaving central xylem wood untouched.",
                    question = "What happens above the ring over the next few weeks, and why does the tree eventually die?",
                    options = listOf(
                        "Leaves wilt immediately because xylem is cut",
                        "Bark swells ABOVE the cut as sucrose accumulates in phloem, and roots eventually starve of sugars and die, cutting off water uptake",
                        "Roots grow twice as fast from extra sunlight",
                        "The cut turns into new chlorophyll"
                    ),
                    correctIndex = 1,
                    explanation = "Outer phloem carries sugars downward to roots; girdling blocks translocation, swelling tissue above the ring and starving roots of respiratory substrate."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q3",
                    scenario = "Using a bubble potometer on a mango shoot, an S2 group records bubble movement of 12 mm/min in still classroom air, then turns on a desktop electric fan blowing across the leaves.",
                    question = "How does the potometer bubble speed change, and why?",
                    options = listOf(
                        "Bubble moves slower because wind closes stomata instantly",
                        "Bubble moves faster because wind sweeps away humid boundary-layer air around leaves, steepening the water-vapour diffusion gradient",
                        "Bubble stops because water freezes in wind",
                        "Bubble reverses backward into the leaf"
                    ),
                    correctIndex = 1,
                    explanation = "Moving air removes moist air surrounding stomata, keeping the concentration gradient steep and increasing transpiration rate."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q4",
                    scenario = "During a starch-test lab, a learner turns off the Bunsen flame BEFORE placing the test tube of ethanol holding a boiled green leaf into a hot water bath.",
                    question = "Why is turning off the naked Bunsen flame mandatory when boiling ethanol?",
                    options = listOf(
                        "Ethanol turns starch purple if heated directly",
                        "Ethanol is highly flammable with a low boiling point (78 °C) and its vapour can ignite from an open flame",
                        "Hot water destroys iodine solution",
                        "Flames dissolve the cellulose cell wall"
                    ),
                    correctIndex = 1,
                    explanation = "Ethanol vapour catches fire easily; using an electric water bath or extinguished burner hot water prevents lab fires."
                ),
                QuizQuestion(
                    id = "bio_s2_t1_q5",
                    scenario = "A bean plot in Masindi receives plenty of water and sunlight, yet leaves turn pale yellow between the veins while older leaves drop early.",
                    question = "Which mineral ion deficiency most directly prevents chlorophyll synthesis?",
                    options = listOf("Calcium ions", "Magnesium ions (Mg²⁺)", "Chloride ions", "Sodium ions"),
                    correctIndex = 1,
                    explanation = "Magnesium forms the central atom of every chlorophyll molecule; Mg²⁺ deficiency causes interveinal chlorosis."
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
                    scenario = "During a Biology dissection of a sheep heart in Gulu, a learner compares the thickness of the four chambers and notices one lower chamber has a dramatically thicker muscular wall.",
                    question = "Which chamber is thickest, and what physiological function requires this extra muscle?",
                    options = listOf(
                        "Right atrium, to push blood into the vena cava",
                        "Left ventricle, to generate high pressure needed to pump oxygenated blood through the aorta to the entire body",
                        "Right ventricle, to pump blood upward to the brain",
                        "Left atrium, to filter urea"
                    ),
                    correctIndex = 1,
                    explanation = "The left ventricle drives systemic circulation across the whole body against high resistance, whereas the right ventricle only pumps nearby to the lungs."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q2",
                    scenario = "After sprinting 400 m at Namboole Stadium, an athlete breathes rapidly and deeply for several minutes even while standing still.",
                    question = "What physiological process explains this continued heavy breathing after the race ends?",
                    options = listOf(
                        "Repaying the oxygen debt by supplying extra O₂ to the liver to break down lactic acid built up during anaerobic respiration",
                        "Producing extra lactic acid for energy",
                        "Cooling the vocal cords",
                        "Storing nitrogen gas in red blood cells"
                    ),
                    correctIndex = 0,
                    explanation = "During intense sprinting, muscle cells respire anaerobically forming lactic acid; post-exercise deep breathing provides oxygen to oxidize/convert lactic acid."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q3",
                    scenario = "A patient injured on a construction site is losing blood rapidly from a forearm vein, yet within minutes the blood thickens into a solid clot sealing the cut.",
                    question = "Which sequence of blood components seals the wound?",
                    options = listOf(
                        "Red blood cells turn into white blood cells",
                        "Platelets trigger conversion of prothrombin -> thrombin, which converts soluble fibrinogen into insoluble fibrin threads trapping blood cells",
                        "Lymphocytes dissolve capillaries",
                        "Plasma evaporates instantly"
                    ),
                    correctIndex = 1,
                    explanation = "Damaged tissues & platelets release clotting factors (with Ca²⁺ & Vitamin K) turning soluble plasma fibrinogen into an insoluble fibrin mesh."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q4",
                    scenario = "A medical student draws two cross-sections of blood vessels: Vessel P has thick muscular elastic walls and a narrow lumen; Vessel Q has thin walls, wide lumen, and pocket valves.",
                    question = "Which blood vessels do P and Q represent, and how does blood in the Pulmonary Artery compare to the Aorta?",
                    options = listOf(
                        "P = Artery, Q = Vein; Pulmonary Artery carries DEOXYGENATED blood while Aorta carries oxygenated blood",
                        "P = Vein, Q = Artery; both carry oxygenated blood",
                        "P = Capillary, Q = Artery; Pulmonary Artery carries oxygenated blood",
                        "P = Vein, Q = Capillary; Aorta carries deoxygenated blood"
                    ),
                    correctIndex = 0,
                    explanation = "Thick elastic walls belong to arteries (P); thin walls with valves belong to veins (Q). Pulmonary artery is the exception carrying deoxygenated blood from heart to lungs."
                ),
                QuizQuestion(
                    id = "bio_s2_t2_q5",
                    scenario = "During a thoracic mechanics model test, a rubber sheet at the bottom of a bell jar is pulled DOWNWARD, causing two balloons inside the sealed jar to inflate.",
                    question = "In the human chest during inhalation, what real action corresponds to pulling the rubber sheet down?",
                    options = listOf(
                        "Diaphragm muscles relax and arch upward",
                        "Diaphragm muscles contract and flatten downward while external intercostal muscles raise the ribcage, lowering internal pressure",
                        "Internal intercostals push ribs inward",
                        "Trachea closes tightly"
                    ),
                    correctIndex = 1,
                    explanation = "Contraction flattens the diaphragm and lifts ribs, expanding thoracic volume and dropping lung pressure below air pressure outside."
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
                    scenario = "A patient in a Lira hospital undergoes a urine dipstick and Benedict's test. Results show NO protein, high UREA, and a strong BRICK-RED precipitate with Benedict's solution.",
                    question = "Which organ/hormone defect is indicated by glucose appearing in the patient's urine?",
                    options = listOf(
                        "Failure of liver to make bile",
                        "Pancreas fails to produce enough Insulin (or cells fail to respond — Diabetes mellitus), so blood glucose exceeds the kidney's reabsorption threshold",
                        "Excess ADH secretion",
                        "Kidney glomerulus bursts"
                    ),
                    correctIndex = 1,
                    explanation = "Normally 100% of filtered glucose is reabsorbed in the proximal tubule; in untreated diabetes, blood glucose is so high that transporters saturate and glucose spills into urine."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q2",
                    scenario = "After running a 10 km cross-country race in hot sunshine without drinking water, an athlete visits the washroom and passes a very small volume of dark yellow urine.",
                    question = "Which hormonal mechanism produced this concentrated urine?",
                    options = listOf(
                        "Increased ADH release from the pituitary made the kidney collecting ducts MORE permeable, reabsorbing maximum water back into blood",
                        "Decreased ADH stopped all water reabsorption",
                        "Insulin converted urine into glycogen",
                        "Glomerular filtration completely shut down"
                    ),
                    correctIndex = 0,
                    explanation = "High blood osmotic pressure triggers ADH release, opening water channels in collecting ducts to conserve body water."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q3",
                    scenario = "On a chilly misty morning in Kabale (11 °C), a student waiting for assembly starts shivering and notices his fingertips look pale.",
                    question = "How do skin arterioles and skeletal muscles help keep his core temperature near 37 °C?",
                    options = listOf(
                        "Arterioles vasodilate to dump heat; muscles relax completely",
                        "Skin arterioles vasoconstrict (reducing blood flow and heat loss near skin surface) while rapid shivering contractions generate metabolic heat",
                        "Sweat glands secrete extra water to warm the skin",
                        "Hair erector muscles flatten hairs tightly"
                    ),
                    correctIndex = 1,
                    explanation = "Vasoconstriction minimizes surface heat radiation (causing paleness), and shivering generates heat via muscle respiration."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q4",
                    scenario = "Comparing fluid composition in a healthy kidney nephron, plasma proteins measure 72 g/L in the afferent arteriole, yet measure 0 g/L inside Bowman's capsule filtrate.",
                    question = "Why are plasma proteins absent from the glomerular filtrate?",
                    options = listOf(
                        "Proteins are digested inside the aorta",
                        "Plasma protein molecules are too large to pass through the tiny basement-membrane pores of the glomerulus",
                        "Proteins evaporate in the renal vein",
                        "Insulin destroys plasma proteins before reaching kidneys"
                    ),
                    correctIndex = 1,
                    explanation = "Ultrafiltration acts as a molecular sieve: small molecules (glucose, urea, ions, water) pass through, while large plasma proteins and blood cells remain in the blood."
                ),
                QuizQuestion(
                    id = "bio_s2_t3_q5",
                    scenario = "After eating a heavy meal of roasted beef and beans, excess amino acids cannot be stored in the human body.",
                    question = "Which organ converts excess amino acids into urea, and what process removes the amino group?",
                    options = listOf(
                        "Kidney; ultrafiltration",
                        "Liver; deamination",
                        "Pancreas; emulsification",
                        "Stomach; peristalsis"
                    ),
                    correctIndex = 1,
                    explanation = "The liver deaminates excess amino acids into ammonia -> urea (carried in plasma to kidneys) while converting the carbohydrate part for energy/glycogen."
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
                    scenario = "While pruning a banana plantation in Bushenyi, a farmer's bare hand accidentally touches a sharp thorn and jerks back instantly BEFORE he even feels pain.",
                    question = "Which exact sequence of neurones carries this protective spinal reflex?",
                    options = listOf(
                        "Effector -> Motor neurone -> Brain -> Sensory neurone -> Receptor",
                        "Pain receptor in skin -> Sensory neurone -> Relay neurone in spinal cord -> Motor neurone -> Arm biceps muscle",
                        "Brain -> Spinal cord -> Sensory neurone -> Muscle",
                        "Adrenal gland -> Bloodstream -> Motor neurone -> Skin"
                    ),
                    correctIndex = 1,
                    explanation = "Simple spinal reflex arcs bypass conscious brain deliberation for speed: Receptor -> Sensory -> Relay (spinal cord) -> Motor -> Effector."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q2",
                    scenario = "A student reading small textbook print looks up to read a signpost 50 metres away across the school compound.",
                    question = "What changes occur in the student's ciliary muscles, suspensory ligaments, and eye lens to focus on the distant signpost?",
                    options = listOf(
                        "Ciliary muscles contract -> ligaments slacken -> lens becomes thicker",
                        "Ciliary muscles relax -> suspensory ligaments pull taut -> lens becomes thinner and flatter",
                        "Circular iris muscles contract -> lens turns opaque",
                        "Optic nerve moves backward"
                    ),
                    correctIndex = 1,
                    explanation = "Distant parallel rays need less refraction: ciliary muscles relax, tension in suspensory ligaments increases, stretching the lens thinner."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q3",
                    scenario = "A potted maize seedling is placed horizontally inside a dark box for 48 hours. Afterwards, its shoot tip bends sharply UPWARD while its primary root bends DOWNWARD.",
                    question = "How does auxin (IAA) cause opposite bending in the shoot vs the root?",
                    options = listOf(
                        "Auxin moves to the upper side of both organs",
                        "Gravity accumulates auxin on the LOWER side of both: high auxin STIMULATES cell elongation in the shoot (bends up) but INHIBITS cell elongation in the root (bends down)",
                        "Auxin is destroyed by darkness",
                        "Roots lack cell walls"
                    ),
                    correctIndex = 1,
                    explanation = "Gravity pools IAA along the lower side; shoot cells elongate faster with high auxin (negative geotropism), whereas root cells are inhibited by high auxin (positive geotropism)."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q4",
                    scenario = "While lifting a 10 kg jerrycan of water at a borehole, a learner flexes (bends) his elbow upward toward his shoulder.",
                    question = "Which muscle state and joint type operate during this upward lift?",
                    options = listOf(
                        "Biceps contracts while triceps relaxes; hinge joint at the elbow",
                        "Triceps contracts while biceps relaxes; ball-and-socket joint at the elbow",
                        "Both biceps and triceps contract equally; fixed joint",
                        "Ligaments contract to shorten the humerus"
                    ),
                    correctIndex = 0,
                    explanation = "Elbow is a hinge joint; flexion is produced when the biceps contracts (pulling the radius via inelastic tendons) while the antagonistic triceps relaxes."
                ),
                QuizQuestion(
                    id = "bio_s3_t1_q5",
                    scenario = "A runner in Kapchorwa suddenly encounters a stray barking dog on a forest trail. Instantly, her heart races, pupils widen, and blood glucose rises.",
                    question = "Which hormone triggers this rapid 'fight-or-flight' preparation, and from which gland is it secreted?",
                    options = listOf(
                        "Insulin from pancreas",
                        "Adrenaline from the adrenal glands",
                        "Thyroxine from thyroid gland",
                        "Oestrogen from ovaries"
                    ),
                    correctIndex = 1,
                    explanation = "Adrenal medulla releases adrenaline into the bloodstream, raising heart rate, dilating bronchioles/pupils, and mobilizing liver glycogen to glucose."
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
                    scenario = "A tissue-culture laboratory in Kawanda multiplies disease-free banana plantlets from a single high-yielding mother Matooke plant, while a breeder also cross-pollinates two varieties using flowers to breed new hybrids.",
                    question = "Which type of cell division drives tissue culture cloning vs pollen/ovule gamete formation?",
                    options = listOf(
                        "Mitosis for cloning (identical diploid 2n plantlets); Meiosis for gamete formation (varied haploid n cells)",
                        "Meiosis for cloning; Mitosis for gametes",
                        "Binary fission for both",
                        "Mitosis reduces chromosomes by half"
                    ),
                    correctIndex = 0,
                    explanation = "Cloning and vegetative growth rely on mitosis (genetically identical 2n clones), whereas sexual reproduction uses meiosis for genetic variation."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q2",
                    scenario = "During a field walk around a school garden in Lira, learners examine maize tassels (dangling anthers, feathery stigmas, no scent) alongside bright red Hibiscus flowers (sticky pollen, nectar guides).",
                    question = "How are maize flowers vs Hibiscus flowers adapted for their respective pollination agents?",
                    options = listOf(
                        "Maize is wind-pollinated (light pollen easily blown, feathery stigmas trap airborne grains); Hibiscus is insect-pollinated (bright petals & nectar attract bees/butterflies)",
                        "Maize is insect-pollinated; Hibiscus is water-pollinated",
                        "Both depend strictly on nocturnal bats",
                        "Feathery stigmas on maize produce sweet honey"
                    ),
                    correctIndex = 0,
                    explanation = "Grasses/maize produce abundant light pollen and feathery external stigmas for wind; Hibiscus invests energy in colour, scent, and nectar to attract insects."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q3",
                    scenario = "In a 28-day menstrual cycle chart analyzed by an S3 class, a sharp spike in Luteinizing Hormone (LH) appears on Day 13–14, followed by rising Progesterone from Days 15–25.",
                    question = "What key events do the LH spike and subsequent Progesterone rise accomplish?",
                    options = listOf(
                        "LH triggers ovulation (egg release); Progesterone maintains the thick blood-rich uterine lining for potential implantation",
                        "LH triggers menstruation; Progesterone destroys the placenta",
                        "LH lowers blood glucose; Progesterone digests the egg",
                        "Both stop blood clotting"
                    ),
                    correctIndex = 0,
                    explanation = "LH surge induces ovulation around Day 14; the remaining follicle becomes the corpus luteum secreting progesterone to sustain the endometrium."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q4",
                    scenario = "An expectant mother at an antenatal clinic asks how her unborn baby gets oxygen and food without her high-pressure blood bursting the baby's delicate capillaries.",
                    question = "How does the placenta solve this physiological challenge?",
                    options = listOf(
                        "Maternal and fetal blood remain separated by thin villus membranes across which O₂, glucose, and CO₂ diffuse safely without mixing blood directly",
                        "The baby breathes air through the umbilical cord",
                        "The mother's heart pumps directly into the fetal aorta",
                        "Amniotic fluid carries red blood cells into the baby's mouth"
                    ),
                    correctIndex = 0,
                    explanation = "Placental villi create a large, thin diffusion barrier—keeping maternal high blood pressure and differing blood groups separate while transferring nutrients and gases."
                ),
                QuizQuestion(
                    id = "bio_s3_t2_q5",
                    scenario = "At a youth health seminar, teenagers compare contraceptive options: oral contraceptive pills, IUDs, and latex condoms.",
                    question = "Which method provides dual protection against BOTH unintended pregnancy AND sexually transmitted infections like HIV?",
                    options = listOf("Oral contraceptive pill", "Copper IUD", "Consistent correct use of condoms", "Calendar rhythm counting"),
                    correctIndex = 2,
                    explanation = "Only barrier methods (male/female condoms) physically prevent exchange of infected bodily fluids as well as sperm."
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
                    scenario = "A young couple in Jinja undergoes genetic counselling before marriage. Both discover they are healthy carriers of the sickle-cell trait (genotype HbᴬHbˢ).",
                    question = "What is the percentage probability that their first child will inherit full sickle-cell anaemia (HbˢHbˢ)?",
                    options = listOf("0%", "25% (1 in 4)", "50% (1 in 2)", "75% (3 in 4)"),
                    correctIndex = 1,
                    explanation = "Crossing HbᴬHbˢ × HbᴬHbˢ yields 1 HbᴬHbᴬ (25% normal) : 2 HbᴬHbˢ (50% trait carriers) : 1 HbˢHbˢ (25% sickle-cell anaemia)."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q2",
                    scenario = "At a maternity ward in Mbarara, a mother with Blood Group A and a father with Blood Group B give birth to a healthy baby whose blood tests as Group O.",
                    question = "Is this genetically possible, and what MUST the parents' genotypes be?",
                    options = listOf(
                        "Impossible; Group A and B can only produce AB",
                        "Yes, completely possible if BOTH parents are heterozygous (Iᴬi and Iᴮi), giving a 25% chance of ii (Group O)",
                        "Possible only if the mother is IᴬIᴬ",
                        "Impossible unless a blood transfusion occurred"
                    ),
                    correctIndex = 1,
                    explanation = "Because allele i is recessive, heterozygous parents Iᴬi (Group A) and Iᴮi (Group B) each carry an i allele and can produce an ii (Group O) child."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q3",
                    scenario = "A couple has normal blood clotting, though the mother's father had haemophilia (making the mother a carrier XᴴXʰ and the father normal XᴴY).",
                    question = "What is the probability that a SON born to this couple will have haemophilia (XʰY)?",
                    options = listOf(
                        "0% of sons",
                        "50% of sons (25% of all children)",
                        "100% of sons",
                        "50% of daughters will bleed severely"
                    ),
                    correctIndex = 1,
                    explanation = "A son receives Y from father and either Xᴴ or Xʰ (50% chance) from mother, so half of sons inherit XʰY (haemophilia)."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q4",
                    scenario = "A patient in Soroti stops taking prescribed amoxicillin after 2 days as soon as his cough improves. Three weeks later, the infection returns and amoxicillin no longer works.",
                    question = "Which evolutionary mechanism explains why the medicine failed the second time?",
                    options = listOf(
                        "The bacteria intentionally learned to dislike medicine",
                        "Stopping early allowed mutant bacteria with higher natural tolerance to survive, reproduce, and replace the population by natural selection",
                        "The patient's white blood cells turned into bacteria",
                        "Amoxicillin mutated into sugar"
                    ),
                    correctIndex = 1,
                    explanation = "Incomplete treatment eliminates susceptible strains while positively selecting resistant mutants that pass resistance alleles to offspring."
                ),
                QuizQuestion(
                    id = "bio_s3_t3_q5",
                    scenario = "In a UCE survey of S3 learners across Uganda, learners plot a bar chart of ABO blood groups vs a smooth bell-shaped histogram of learners' heights.",
                    question = "Why do the two traits produce completely different graph shapes?",
                    options = listOf(
                        "Blood group is discontinuous variation (single gene, distinct categories); height is continuous variation (many polygenes + nutrition/environment)",
                        "Height is controlled by one allele only",
                        "Blood group changes daily with diet",
                        "Both are caused solely by rainfall"
                    ),
                    correctIndex = 0,
                    explanation = "Discontinuous traits fall into discrete non-overlapping classes controlled by 1–2 genes; continuous traits show smooth intermediate ranges shaped by multiple genes and environment."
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
                    scenario = "Ecology students in Entebbe estimate grasshoppers in a school pasture using mark-release-recapture. On Day 1 they mark 60 grasshoppers with harmless white paint dots and release them. On Day 2 they catch 45 grasshoppers, 9 of which have white dots.",
                    question = "Using the Lincoln Index, what is the estimated grasshopper population in the pasture?",
                    options = listOf("270", "300", "405", "540"),
                    correctIndex = 1,
                    explanation = "N = (n₁ × n₂) / m = (60 × 45) / 9 = 2,700 / 9 = 300 grasshoppers."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q2",
                    scenario = "In a Kidepo Valley savanna food chain: Grass (200,000 kJ) -> Kob antelope -> Lion. Only 10% of energy transfers successfully from one trophic level to the next.",
                    question = "How much energy reaches the Lion level, and why are food chains with 7 or 8 consumers impossible?",
                    options = listOf(
                        "20,000 kJ; lions eat grass directly",
                        "2,000 kJ; ~90% is lost at each step via respiration heat, waste, and uneaten parts, leaving too little energy past 4–5 levels",
                        "200 kJ; energy increases going up",
                        "2,000 kJ; decomposers destroy sunlight"
                    ),
                    correctIndex = 1,
                    explanation = "200,000 -> 20,000 (Kob) -> 2,000 kJ (Lion). Rapid ~90% respiratory/waste energy loss restricts food chains to 4–5 levels."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q3",
                    scenario = "An industrial tannery discharges untreated organic waste into a slow river near Jinja. Sampling 200 m downstream shows bacteria booming, Biological Oxygen Demand (BOD) soaring, and dissolved O₂ dropping near zero.",
                    question = "Which aquatic organisms disappear first just downstream of the pipe, and how do dissolved oxygen levels recover 5 km downstream?",
                    options = listOf(
                        "Sensitive fish and mayfly larvae die from suffocation; further downstream, waste dilutes/finishes decaying and aquatic algae photosynthesis plus water aeration restore O₂",
                        "Bacteria die immediately; O₂ reaches 100% at the pipe",
                        "Papyrus roots consume all O₂",
                        "Bloodworms suffocate while trout thrive in zero oxygen"
                    ),
                    correctIndex = 0,
                    explanation = "High BOD depletes dissolved O₂ killing clean-water fish/invertebrates; once organic matter is mineralized downstream, photosynthesis and surface re-aeration restore oxygen."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q4",
                    scenario = "On a 50 m × 20 m (1,000 m²) pasture in Mbarara, learners toss a 0.5 m × 0.5 m (0.25 m²) quadrat randomly 10 times and count a total of 35 invasive tick-berry weeds.",
                    question = "What is the estimated total number of weeds across the entire 1,000 m² pasture?",
                    options = listOf("3,500", "14,000", "7,000", "350"),
                    correctIndex = 1,
                    explanation = "Total sampled area = 10 × 0.25 = 2.5 m². Mean density = 35 / 2.5 = 14 weeds/m². Total in 1,000 m² = 14 × 1,000 = 14,000 weeds."
                ),
                QuizQuestion(
                    id = "bio_s4_t1_q5",
                    scenario = "A community near Kampala proposes draining a natural papyrus wetland to build an unpaved parking yard, arguing papyrus 'just wastes land'.",
                    question = "Which critical ecological services would destroying the papyrus wetland eliminate?",
                    options = listOf(
                        "Natural flood-water storage, trapping of silt/heavy metals/sewage before entering Lake Victoria, and fish breeding nurseries",
                        "Salt production and volcanic eruptions",
                        "Solar eclipse formation",
                        "Nitrogen gas elimination from the atmosphere"
                    ),
                    correctIndex = 0,
                    explanation = "Papyrus wetlands act as vital bio-filters, flood buffers, and biodiversity nurseries protecting Lake Victoria water quality."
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
                    scenario = "A mother in Masaka brings her newborn for UNEPI BCG and Polio vaccines while exclusively breastfeeding the infant on colostrum and breastmilk.",
                    question = "What types of immunity do breastmilk antibodies vs the Measles/Polio vaccine provide?",
                    options = listOf(
                        "Breastmilk provides natural PASSIVE immunity (immediate, temporary); vaccination induces artificial ACTIVE immunity (stimulates memory cells for lasting protection)",
                        "Both provide permanent active immunity",
                        "Breastmilk destroys memory cells",
                        "Vaccines inject ready-made white blood cells"
                    ),
                    correctIndex = 0,
                    explanation = "Maternal antibodies in breastmilk give temporary passive protection without baby making memory cells; vaccines train the baby's own lymphocytes for long-term active immunity."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q2",
                    scenario = "Following floods in a trading centre, several residents develop sudden painless rice-water diarrhoea and severe dehydration. Vibrio cholerae is diagnosed.",
                    question = "What is the MOST urgent immediate life-saving treatment alongside antibiotics and sanitation?",
                    options = listOf(
                        "Give dry roasted maize only",
                        "Administer Oral Rehydration Solution (ORS) or IV fluids immediately to replace lost water and mineral salts",
                        "Vaccinate against tetanus",
                        "Withhold all fluids until vomiting stops"
                    ),
                    correctIndex = 1,
                    explanation = "Cholera toxin triggers massive osmotic water and electrolyte loss across the gut; rapid ORS/IV rehydration prevents fatal hypovolemic shock."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q3",
                    scenario = "A biotechnology team produces human insulin in large sterile steel fermenters containing genetically engineered E. coli bacteria. Halfway through a batch, the cooling-water jacket pump fails and temperature rises to 55 °C.",
                    question = "Why does insulin production crash immediately at 55 °C?",
                    options = listOf(
                        "Bacteria convert insulin into glucose",
                        "High temperature denatures bacterial metabolic enzymes and kills the E. coli culture",
                        "Oxygen turns liquid at 55 °C",
                        "DNA ligase speeds up 100×"
                    ),
                    correctIndex = 1,
                    explanation = "Bacterial respiration generates heat; without cooling, temperatures above ~45–55 °C denature essential bacterial enzymes and halt synthesis."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q4",
                    scenario = "Two patients test HIV-positive: Patient A starts daily Antiretroviral Therapy (ART) immediately; Patient B refuses ART for years until CD4 T-helper lymphocyte counts drop critically low and opportunistic TB appears.",
                    question = "Why does untreated HIV make Patient B vulnerable to opportunistic infections like TB?",
                    options = listOf(
                        "HIV directly turns into Mycobacterium tuberculosis",
                        "HIV destroys CD4 T-helper lymphocytes that coordinate antibody and cell-mediated immune defences",
                        "HIV blocks red blood cell haemoglobin",
                        "ART causes tuberculosis"
                    ),
                    correctIndex = 1,
                    explanation = "By infecting and depleting helper T-cells, untreated HIV disables adaptive immunity, allowing normally controlled microbes to cause AIDS-related infections."
                ),
                QuizQuestion(
                    id = "bio_s4_t2_q5",
                    scenario = "In a recombinant DNA lab, a student cuts out the human insulin gene with Restriction Enzyme EcoRI, then accidentally cuts the bacterial plasmid with a DIFFERENT enzyme, BamHI.",
                    question = "Why will the insulin gene fail to join cleanly into the plasmid?",
                    options = listOf(
                        "Different restriction enzymes cut non-matching DNA base overhangs ('sticky ends'), preventing complementary base pairing before ligase seals",
                        "EcoRI dissolves glass",
                        "Plasmids contain RNA instead of DNA",
                        "Ligase only works on plant cells"
                    ),
                    correctIndex = 0,
                    explanation = "Using the same restriction enzyme creates complementary sticky ends so hydrogen bonding aligns the gene and plasmid for DNA ligase sealing."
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
                    scenario = "A student sets up four flasks to verify conditions needed for bean germination: Flask 1 (wet cotton, 25 °C, open air); Flask 2 (dry cotton, 25 °C, open air); Flask 3 (boiled cooled water + oil seal, 25 °C); Flask 4 (wet cotton, 2 °C fridge, open air).",
                    question = "Which flask(s) germinate after 4 days, and what do Flasks 3 and 4 respectively prove?",
                    options = listOf(
                        "Only Flask 1 germinates; Flask 3 proves Oxygen is required and Flask 4 proves Warmth (optimum temperature) is required",
                        "Flasks 1 and 3 germinate; Flask 4 proves light is required",
                        "Only Flask 2 germinates; Flask 3 proves oil helps growth",
                        "All four germinate equally"
                    ),
                    correctIndex = 0,
                    explanation = "Germination requires Water (absent in 2), Oxygen (blocked in 3), and Warmth for enzyme activity (too cold in 4); only Flask 1 has all three."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q2",
                    scenario = "During a UCE Biology practical on catalase enzyme in fresh liver/Irish potato, an examiner asks the candidate to set up a second tube with BOILED potato cubes + hydrogen peroxide.",
                    question = "What is the scientific purpose of the boiled potato control tube?",
                    options = listOf(
                        "To show that once enzymes are denatured by boiling, no O₂ effervescence occurs—proving living enzyme catalysis caused the reaction",
                        "To create more oxygen bubbles",
                        "To measure the boiling point of hydrogen peroxide",
                        "To sterilize the test tube rack"
                    ),
                    correctIndex = 0,
                    explanation = "The boiled control holds identical tissue mass and H₂O₂ without active enzyme, proving catalytic breakdown depends on intact protein enzyme."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q3",
                    scenario = "Inspecting a candidate's drawing of a hibiscus flower longitudinal section, the Biology teacher praises the accurate proportions but deducts 2 marks for presentation.",
                    question = "Which error violates standard UNEB biological drawing rules?",
                    options = listOf(
                        "Drawing with a sharp pencil on plain paper",
                        "Shading the petals heavily with pencil and letting label lines cross each other with arrowheads",
                        "Writing the title and magnification underneath",
                        "Drawing single continuous clear outlines"
                    ),
                    correctIndex = 1,
                    explanation = "Biological drawings must NEVER use artistic shading, sketchy hairy lines, or crossing label lines."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q4",
                    scenario = "UCE Integrated Scenario: Residents around a brick-making valley in Wakiso dump pit-latrine waste near stagnant clay pits, grow maize on bare steep slopes without terraces, and experience frequent cholera, malaria, and muddy river flooding.",
                    question = "Which integrated biological action plan addresses ALL THREE problems simultaneously?",
                    options = listOf(
                        "Drain/fill stagnant clay pits (halting Anopheles), boil water & cover latrines (halting cholera/houseflies), and plant contour grass/terraces/trees (stopping erosion & silting)",
                        "Spray pure fertilizer into the river",
                        "Cut down remaining valley trees to dry the mud",
                        "Move brick kilns inside the school kitchen"
                    ),
                    correctIndex = 0,
                    explanation = "Combining vector habitat removal, sanitation/safe water hygiene, and vegetative contour conservation resolves malaria, cholera, and soil erosion together."
                ),
                QuizQuestion(
                    id = "bio_s4_t3_q5",
                    scenario = "In a seed-germination experiment comparing soaked maize grains vs boiled maize grains placed over alkaline pyrogallol (absorbs O₂) vs limewater in sealed respirometers.",
                    question = "Which change occurs ONLY in the flask with living soaked germinating seeds + limewater?",
                    options = listOf(
                        "Limewater turns milky as aerobic respiration of stored starch releases CO₂",
                        "Boiled seeds produce twice as much CO₂",
                        "Temperature drops below freezing",
                        "Seeds photosynthesize in darkness"
                    ),
                    correctIndex = 0,
                    explanation = "Living germinating seeds respire aerobically using O₂ and releasing CO₂ (turning limewater milky), whereas boiled seeds have dead/denatured enzymes."
                )
            )
        )
    )
}
