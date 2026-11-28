package com.example.data.curriculum

object ChemistryData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "chem_s1_t1",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Laboratory Safety, Matter & Separation of Mixtures",
            competency = "Practice laboratory safety, compare states of matter and physical vs chemical changes, and select appropriate separation methods for real Ugandan mixtures.",
            textbookSource = "NCDC Chemistry Learner's Book S1 (Ch. 1–3) • Fountain Secondary Chemistry S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Laboratory Apparatus, Bunsen Flames & States of Matter",
                    overview = "Chemistry explores matter, its properties, and transformations. Safe laboratory conduct and heating technique prevent accidents and ensure valid experimental results.",
                    keyPoints = listOf(
                        "Bunsen burner flames: Air hole OPEN -> Non-luminous blue flame (complete combustion, ~1,500 °C, clean, no soot — used for heating); Air hole CLOSED -> Luminous yellow flame (incomplete combustion, soot deposits, cooler, visible safety flame).",
                        "Volumetric apparatus: Burette (delivers variable volumes to 0.05 cm³), Pipette (fixed 20.0 or 25.0 cm³), Volumetric flask (exact solution prep), Measuring cylinder (approximate volumes).",
                        "Physical change (reversible, NO new substance formed, e.g., melting candle wax, dissolving salt, sublimation of iodine/NH₄Cl) vs Chemical change (irreversible, NEW substance formed with energy change, e.g., burning charcoal, rusting iron).",
                        "Sublimation solids: Iodine (I₂), Ammonium chloride (NH₄Cl), Solid CO₂ (dry ice), and Naphthalene pass directly from solid to vapour."
                    ),
                    workedExample = "Heating a mixture of sand, common salt (NaCl), and ammonium chloride (NH₄Cl):\n1. Heat gently in an evaporating dish with an inverted funnel -> NH₄Cl sublimes and re-solidifies on the cool funnel walls.\n2. Add water & stir -> NaCl dissolves; filter out insoluble sand.\n3. Evaporate filtrate -> Pure NaCl crystals remain.",
                    ugandaContext = "Blacksmiths, brick-kiln operators, and school lab technicians control air supply to achieve clean blue-flame complete combustion and avoid toxic carbon monoxide soot."
                ),
                SummarySection(
                    heading = "Separation Techniques for Pure Substances",
                    overview = "Each separation method exploits a specific physical property difference—solubility, boiling point, density, magnetism, or adsorption affinity.",
                    keyPoints = listOf(
                        "Filtration: separates insoluble solid (residue) from liquid (filtrate). Crystallization (slow evaporation + cooling) yields pure hydrated crystals without decomposing heat-sensitive salts (unlike heating to dryness!).",
                        "Simple Distillation: recovers pure solvent from a dissolved solid (e.g., pure water from salty Lake Katwe brine); Liebig condenser water enters at BOTTOM and exits at TOP.",
                        "Fractional Distillation: separates miscible liquids with close boiling points using a fractionating column of glass beads (e.g., ethanol 78 °C + water 100 °C; liquid air N₂ -196 °C & O₂ -183 °C).",
                        "Separating Funnel: separates immiscible liquids of different densities (cooking oil + water). Paper Chromatography: separates dissolved dyes by differing solubility & paper adsorption (R_f = distance moved by dye ÷ distance moved by solvent front)."
                    ),
                    workedExample = "In paper chromatography, the baseline MUST be drawn in pencil (graphite is insoluble in solvents, unlike pen ink!) and kept ABOVE the solvent level so dyes don't dissolve straight into the beaker.",
                    ugandaContext = "Oil refining in Albertine Graben separates crude petroleum by fractional distillation; UNBS detects banned food dyes using chromatography; Lake Katwe salt pans apply solar evaporation."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Non-Luminous Flame", "Hot, soot-free blue Bunsen flame formed when the air hole is open for complete combustion."),
                KeyTerm("Fractional Distillation", "Separating miscible liquids with different boiling points using a fractionating column."),
                KeyTerm("Sublimation", "Direct transition from solid to gas (or gas to solid) without passing through liquid state."),
                KeyTerm("R_f Value", "Retention factor in chromatography: Distance moved by spot ÷ Distance moved by solvent front.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s1_t1_q1",
                    scenario = "During a UNBS market inspection in Owino, Kampala, an analyst suspects a bright red passion-fruit soda contains a banned synthetic dye (reference R_f = 0.60 in ethanol) alongside permitted hibiscus colouring (R_f = 0.25). She spots both the drink and pure reference dyes on chromatography paper, draws the baseline in ballpoint pen 1.5 cm from the bottom, and places the paper into a beaker containing ethanol 2.0 cm deep.",
                    question = "Identify TWO procedural errors in her setup, and calculate the R_f value if a spot travels 5.4 cm while the ethanol solvent front rises 9.0 cm:",
                    options = listOf(
                        "She used ethanol instead of water and forgot a lid; R_f = 1.67",
                        "Ballpoint ink dissolves and contaminates the spots, and the submerged baseline washes the dyes directly into the ethanol; R_f = 0.40",
                        "Ballpoint ink dissolves in ethanol and submerging the baseline (1.5 cm < 2.0 cm) washes samples into the solvent pool—she must use graphite pencil above 2.0 cm; correct R_f = 5.4 / 9.0 = 0.60",
                        "Filter paper absorbs dyes permanently unless heated first; R_f = 0.25"
                    ),
                    correctIndex = 2,
                    explanation = "Pencil graphite is insoluble in ethanol, and the baseline must always sit ABOVE the solvent surface (e.g., 2.5 cm > 2.0 cm) so capillary action moves spots upward. R_f = 5.4 ÷ 9.0 = 0.60, matching the banned dye."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q2",
                    scenario = "A youth enterprise in Soroti ferments cassava starch into a crude aqueous ethanol mixture (ethanol b.p. 78 °C, water b.p. 100 °C) to make medical hand sanitizer. Their first simple distillation setup yields a weak distillate of only 35% ethanol because water vapour escapes with ethanol.",
                    question = "Which apparatus upgrade and condenser water flow direction will raise distillate purity close to 95%?",
                    options = listOf(
                        "Add a separating funnel and connect condenser water at the top inlet",
                        "Insert a glass-bead fractionating column between the flask and still-head (thermometer at 78 °C), with cooling water entering the Liebig condenser at the LOWEST inlet and exiting at the TOP",
                        "Filter the warm mixture through activated charcoal and boil in an open evaporating basin",
                        "Freeze the mixture at 0 °C and decant the bottom water layer"
                    ),
                    correctIndex = 1,
                    explanation = "A fractionating column provides large cool surface area where higher-boiling water vapour (100 °C) condenses and drips back while ethanol (78 °C) passes into the condenser; counter-current bottom-to-top water keeps the condenser filled and coldest near the exit."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q3",
                    scenario = "In a Senior 1 lab practical in Gulu, two groups boil 100 cm³ of water in identical glass beakers: Group A opens the Bunsen burner air hole fully; Group B keeps the air hole completely shut. After 3 minutes, Group A's water boils cleanly while Group B's water is lukewarm and the beaker base is coated with thick black soot.",
                    question = "Explain the combustion chemistry difference between the two flames and identify the extra toxic gas risk posed by Group B's flame in a poorly ventilated room:",
                    options = listOf(
                        "Group A burns oxygen only; Group B produces pure harmless water vapour",
                        "Group A undergoes incomplete combustion; Group B burns nitrogen gas from air",
                        "Group B's flame is hotter because carbon particles glow yellow",
                        "Group A achieves complete combustion (hot, soot-free blue flame forming CO₂ + H₂O), whereas Group B suffers incomplete combustion producing unburnt carbon soot and toxic carbon monoxide (CO)"
                    ),
                    correctIndex = 3,
                    explanation = "Closing the air hole limits air mixing, causing incomplete combustion with a cool luminous yellow flame, carbon soot deposits, and poisonous CO gas."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q4",
                    scenario = "During storehouse cleaning at a secondary school in Mbarara, a jar breaks and mixes dry sand, iron filings, ammonium chloride powder (NH₄Cl), and blue copper(II) sulphate crystals (CuSO₄·5H₂O) on a tray.",
                    question = "Which exact sequence of physical steps recovers ALL FOUR pure dry solids without decomposing the hydrated copper(II) sulphate?",
                    options = listOf(
                        "Pass a magnet to remove iron -> heat gently under an inverted funnel to sublime and collect NH₄Cl -> add water, stir, and filter off insoluble sand -> partially evaporate filtrate and cool to crystallize CuSO₄·5H₂O",
                        "Add water first -> filter off iron and sand together -> heat filtrate to complete dryness",
                        "Heat strongly in an open dish to burn off sand -> use a separating funnel",
                        "Wash with ethanol to dissolve sand -> sublime copper(II) sulphate"
                    ),
                    correctIndex = 0,
                    explanation = "Magnet extracts Fe first; gentle heating sublimes NH₄Cl before water dissolves it; filtration separates sand from soluble CuSO₄(aq); slow crystallization (not heating to dryness) preserves hydrated blue CuSO₄·5H₂O crystals."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q5",
                    scenario = "A learner warms crushed solid naphthalene in a water bath from 25 °C while recording temperature every 30 seconds. Temperature climbs steadily to 80 °C, stays flat at 80 °C for 3 minutes until all solid melts, then rises again to 95 °C.",
                    question = "Why does the thermometer stop rising at 80 °C despite continuous heating, and what does the sharp plateau prove about the naphthalene sample?",
                    options = listOf(
                        "The thermometer broke at 80 °C; the sample is an impure mixture",
                        "Water stopped boiling; naphthalene underwent combustion",
                        "Heat supplied at 80 °C is absorbed as latent heat of fusion to overcome intermolecular forces without raising kinetic energy; a sharp constant melting point proves the sample is PURE",
                        "Naphthalene sublimed directly into carbon dioxide"
                    ),
                    correctIndex = 2,
                    explanation = "Pure substances melt at a sharp constant temperature because absorbed thermal energy breaks intermolecular attractions (latent heat) rather than increasing average particle kinetic energy."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q6",
                    scenario = "Before a Senior 2 volumetric practical, a lab prefect must prepare exactly 250.0 cm³ of standard 0.10 M NaOH solution, transfer exact 25.0 cm³ portions into conical flasks, and add dilute HCl dropwise until a sharp endpoint.",
                    question = "Which trio of volumetric glassware gives the highest analytical precision for these three tasks in order?",
                    options = listOf(
                        "250 cm³ beaker -> 50 cm³ measuring cylinder -> 25 cm³ pipette",
                        "250.0 cm³ volumetric flask -> 25.0 cm³ pipette -> 50.0 cm³ burette (read to 0.05 cm³)",
                        "500 cm³ conical flask -> 100 cm³ measuring cylinder -> dropper bottle",
                        "Evaporating dish -> 250 cm³ beaker -> filter funnel"
                    ),
                    correctIndex = 1,
                    explanation = "Volumetric flasks make exact total solution volumes, pipettes deliver fixed 25.0 cm³ aliquots accurately, and burettes dispense variable acid volumes to 0.05 cm³."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q7",
                    scenario = "An accidental spill at a Mukono edible-oil mill mixes refined cooking oil (density 0.91 g/cm³), muddy borehole water (density 1.00 g/cm³), and fine insoluble clay silt in a holding tank.",
                    question = "How should plant engineers separate clean cooking oil and pure water from the clay silt?",
                    options = listOf(
                        "Boil off the cooking oil first using fractional distillation",
                        "Use a magnet to extract clay, then crystallize the cooking oil",
                        "Add ethanol so oil and water mix into one layer, then filter",
                        "Filter off insoluble clay silt first (or settle/decant), pour the two-layer filtrate into a separating funnel, drain the denser bottom water layer first, then distil water for purity"
                    ),
                    correctIndex = 3,
                    explanation = "Removing solid clay first prevents clogging the separating funnel tap; because oil (0.91 g/cm³) floats on immiscible water (1.00 g/cm³), the denser water drains from the bottom tap cleanly."
                )
            )
        ),
        StudyTopic(
            id = "chem_s1_t2",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Air, Combustion, Rusting & Water Chemistry",
            competency = "Determine the composition of air experimentally, balance combustion equations, prevent iron rusting, and treat hard or contaminated water for safe Ugandan use.",
            textbookSource = "NCDC Chemistry Learner's Book S1 (Ch. 4–5) • Baroque Secondary Chemistry S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Composition of Air, Oxygen Prep, Combustion & Rusting",
                    overview = "Dry air is a mixture of Nitrogen (78%), Oxygen (21%), Argon/Noble gases (~0.9%), and Carbon dioxide (0.04%), plus variable water vapour.",
                    keyPoints = listOf(
                        "Determining % Oxygen in air: Pass 100 cm³ of air back and forth over heated copper turnings (2Cu + O₂ -> 2CuO) or burn phosphorus -> ~21% volume decreases; gas left is mainly Nitrogen.",
                        "Lab preparation of Oxygen: Catalytic decomposition of Hydrogen Peroxide using Manganese(IV) oxide: 2H₂O₂(aq) --(MnO₂)--> 2H₂O(l) + O₂(g). Test: relights a glowing wooden splint.",
                        "Rusting of Iron (4Fe + 3O₂ + 2xH₂O -> 2Fe₂O₃·xH₂O): requires BOTH Oxygen AND Water (accelerated by salt/acid!).",
                        "Rust prevention: Barrier (painting, oiling/greasing, plastic coating), Galvanizing (zinc coating—even if scratched, zinc is more reactive and sacrifices itself!), Alloying (stainless steel with Cr/Ni)."
                    ),
                    workedExample = "Gas syringe test for % O₂: Initial air = 80 cm³. After passing over hot copper turnings until constant volume and cooling, final volume = 63.2 cm³.\nO₂ used = 80 - 63.2 = 16.8 cm³ -> % O₂ = (16.8 / 80) × 100% = 21.0%.",
                    ugandaContext = "Corrugated mabati roofing sheets across Uganda are galvanized with zinc so rainwater does not rust the underlying steel sheets."
                ),
                SummarySection(
                    heading = "Water Treatment & Hard vs Soft Water",
                    overview = "Safe water undergoes screening, sedimentation/coagulation, sand filtration, and chlorination, while water hardness affects soap efficiency and kettle scaling.",
                    keyPoints = listOf(
                        "Test for pure water: Turns anhydrous white copper(II) sulphate BLUE (CuSO₄ + 5H₂O -> CuSO₄·5H₂O), or blue cobalt(II) chloride paper PINK; pure water boils at 100 °C and freezes at 0 °C.",
                        "NWSC treatment steps: Screening (twigs) -> Coagulation/Sedimentation (alum clumps fine clay) -> Sand Filtration -> Chlorination (kills cholera/typhoid microbes) -> pH adjustment.",
                        "Hard water contains dissolved Ca²⁺ and Mg²⁺ ions that react with soap to form insoluble SCUM instead of lather.",
                        "Temporary hardness (Ca(HCO₃)₂ / Mg(HCO₃)₂): removed by BOILING (Ca(HCO₃)₂ -> CaCO₃↓ + H₂O + CO₂) or adding slaked lime Ca(OH)₂. Permanent hardness (CaSO₄ / MgSO₄): CANNOT be removed by boiling; removed by adding Washing Soda (Na₂CO₃: Ca²⁺ + CO₃²⁻ -> CaCO₃↓), ion-exchange resin, or distillation."
                    ),
                    workedExample = "Why boiling removes temporary hardness: Heat decomposes soluble calcium hydrogencarbonate into insoluble calcium carbonate (white kettle fur/scale), water, and CO₂.",
                    ugandaContext = "Borehole water in limestone areas like Tororo and Kasese is often hard; households use washing soda (sodium carbonate) or boiled water to save laundry soap."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Galvanizing", "Coating iron or steel with zinc for barrier and sacrificial rust protection."),
                KeyTerm("Catalyst (MnO₂)", "Substance that speeds up H₂O₂ decomposition to O₂ without being chemically consumed."),
                KeyTerm("Temporary Hardness", "Water hardness due to dissolved Ca(HCO₃)₂ or Mg(HCO₃)₂, removable by boiling."),
                KeyTerm("Scum", "Insoluble calcium/magnesium stearate precipitate formed when soap reacts with hard water.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s1_t2_q1",
                    scenario = "A boarding school in Tororo tests 50 cm³ samples of borehole water with soap solution: raw water needs 24 cm³ of soap to form lather, boiled-and-cooled water STILL needs 24 cm³ (compared to 2 cm³ for rainwater), and adding 0.5 g of washing soda drops soap needed to 3 cm³ while forming a white precipitate.",
                    question = "Identify the type of hardness, the dissolved ions responsible, and the balanced precipitation reaction with washing soda:",
                    options = listOf(
                        "Temporary hardness from Ca(HCO₃)₂; boiling failed because soap was expired",
                        "Pure distilled water; washing soda added extra bubbles",
                        "Permanent hardness from dissolved CaSO₄/MgSO₄; washing soda (Na₂CO₃) removes Ca²⁺/Mg²⁺ as insoluble CaCO₃/MgCO₃ precipitates (Ca²⁺(aq) + CO₃²⁻(aq) -> CaCO₃(s)↓)",
                        "Chlorine contamination; sodium carbonate neutralized hydrochloric acid"
                    ),
                    correctIndex = 2,
                    explanation = "Because boiling caused zero reduction in soap needed, hardness is permanent (sulphates/chlorides of Ca²⁺/Mg²⁺). Washing soda (Na₂CO₃) precipitates Ca²⁺ and Mg²⁺ as insoluble carbonates."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q2",
                    scenario = "Four clean weighed iron nails are sealed in test tubes for 10 days: Tube A (dry air + anhydrous CaCl₂), Tube B (freshly boiled distilled water + 1 cm olive oil seal), Tube C (ordinary tap water + air), Tube D (concentrated Lake Katwe brine + air).",
                    question = "Which tubes show ZERO mass gain from rusting, and why does Tube D gain the MOST reddish-brown rust mass?",
                    options = listOf(
                        "Tubes A (no water) and B (no dissolved oxygen) do not rust; Tube D rusts fastest because dissolved Na⁺ and Cl⁻ electrolytes accelerate electron transfer between Fe, O₂, and H₂O",
                        "Tubes C and D show zero rust; Tube A rusts fastest due to CaCl₂",
                        "Only Tube B rusts because oil reacts with iron",
                        "All four tubes lose mass equally"
                    ),
                    correctIndex = 0,
                    explanation = "Rusting requires both O₂ and H₂O; CaCl₂ removes moisture in A and boiling + oil seal removes O₂ in B. Dissolved salts in D conduct ions rapidly, accelerating electrochemical corrosion."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q3",
                    scenario = "In a Jinja lab experiment to find % oxygen in air, an S1 group traps 90.0 cm³ of dry air in a gas syringe and passes it repeatedly over strongly heated copper powder in a silica tube until the volume stops decreasing. While still hot, the syringe reads 78.0 cm³; after cooling back to room temperature, it settles at 71.1 cm³.",
                    question = "Calculate the percentage of oxygen in the dry air sample and explain why reading the syringe before cooling would give an inaccurate result:",
                    options = listOf(
                        "13.3%; cooling causes nitrogen to liquefy",
                        "21.0% [(90.0 − 71.1)/90.0 × 100%]; hot gases expand so reading before cooling underestimates the oxygen consumed",
                        "79.0%; copper reacted with nitrogen to form Cu₃N₂",
                        "29.0%; carbon dioxide expanded inside the copper tube"
                    ),
                    correctIndex = 1,
                    explanation = "Oxygen reacted = 90.0 − 71.1 = 18.9 cm³; % O₂ = (18.9 ÷ 90.0) × 100% = 21.0%. Gases expand with temperature, so measurements must be taken after cooling to original room temperature."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q4",
                    scenario = "Following heavy rains, raw water pumped from Murchison Bay into an NWSC plant is brown with colloidal clay and contaminated with faecal bacteria. An operator proposes pumping raw water straight through chlorination and skipping alum coagulation and sand filtration to save time.",
                    question = "Why would skipping alum coagulation and rapid sand filtration endanger Kampala consumers even if chlorine is added?",
                    options = listOf(
                        "Alum turns water alkaline without filtration",
                        "Chlorine turns clay particles into dissolved nitrates",
                        "Sand filtration removes permanent CaSO₄ hardness completely",
                        "Without alum coagulation and sand filtration, suspended clay silt remains in the water, shielding bacteria inside mud particles from chlorine disinfection and clogging distribution pipes"
                    ),
                    correctIndex = 3,
                    explanation = "Alum clumps fine charged clay into heavy flocs that settle, and sand filtration clears remaining turbidity so chlorine can effectively contact and kill pathogens."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q5",
                    scenario = "A hardware store compares three roof/container metals after a deep scratch exposes bare steel to rain: Sheet X is zinc-galvanized steel (mabati), Sheet Y is tin-plated steel, and Sheet Z is painted mild steel.",
                    question = "Rank the sheets from BEST to WORST rust resistance at the scratch site after 6 months, based on the reactivity series (Zn > Fe > Sn):",
                    options = listOf(
                        "Best: Sheet X (zinc is more reactive than iron and sacrifices itself electrochemically); Worst: Sheet Y (tin is less reactive than iron, accelerating iron rusting at the scratch)",
                        "Best: Sheet Y (tin sacrifices itself); Worst: Sheet X",
                        "Best: Sheet Z (paint heals scratches automatically); Worst: Sheet X",
                        "All three rust at identical rates once scratched"
                    ),
                    correctIndex = 0,
                    explanation = "Zinc oxidizes preferentially to protect exposed iron (sacrificial protection). Conversely, tin is less reactive than iron, so once scratched, iron becomes the anode and rusts even faster than bare steel!"
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q6",
                    scenario = "Two unlabelled clear colourless liquids are on a lab bench: Bottle 1 contains 70% aqueous medical ethanol and Bottle 2 contains pure distilled water.",
                    question = "Why is testing with anhydrous white copper(II) sulphate ALONE insufficient to identify Bottle 2, and which physical measurement confirms pure water?",
                    options = listOf(
                        "Anhydrous CuSO₄ stays white in 70% ethanol; add universal indicator",
                        "Pure water turns cobalt(II) chloride paper blue while ethanol turns it pink",
                        "70% aqueous ethanol still contains 30% water so BOTH turn white CuSO₄ blue; measuring a sharp boiling point of 100.0 °C (at 1 atm) confirms pure water",
                        "Pure water burns with a blue flame while ethanol puts out a splint"
                    ),
                    correctIndex = 2,
                    explanation = "Chemical tests (white CuSO₄ -> blue; blue CoCl₂ -> pink) only show the PRESENCE of water; boiling point (sharp 100 °C) proves PURITY (aqueous ethanol boils lower around ~81 °C)."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q7",
                    scenario = "In preparing oxygen from hydrogen peroxide (2H₂O₂(aq) -> 2H₂O(l) + O₂(g)), Flask 1 uses 50 cm³ of 1.0 M H₂O₂ + 1.0 g MnO₂, while Flask 2 uses 50 cm³ of 1.0 M H₂O₂ + 2.0 g MnO₂ at the same temperature.",
                    question = "How do the initial bubbling rates and final total oxygen volumes compare between Flask 1 and Flask 2?",
                    options = listOf(
                        "Flask 2 bubbles faster initially (more catalyst surface area), yet BOTH flasks yield the EXACT SAME final volume of oxygen gas because H₂O₂ moles are equal",
                        "Flask 2 produces double the final volume of oxygen",
                        "Flask 1 finishes faster than Flask 2",
                        "MnO₂ decomposes into oxygen gas so Flask 2 yields 2 g more O₂"
                    ),
                    correctIndex = 0,
                    explanation = "A catalyst speeds up reaction rate (more active surface area with 2.0 g MnO₂), but is not a reactant—total O₂ yield is fixed strictly by the 0.05 mol of H₂O₂ present in both flasks."
                )
            )
        ),
        StudyTopic(
            id = "chem_s1_t3",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Atomic Structure, Elements, Periodic Table & Bonding",
            competency = "Write electron configurations for the first 20 elements, relate Periodic Table groups/periods to chemical reactivity, and distinguish ionic, covalent, and metallic bonding.",
            textbookSource = "NCDC Chemistry Learner's Book S1 (Ch. 6–8) • MK Secondary Chemistry S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Subatomic Particles, Isotopes & Electron Configuration",
                    overview = "Atoms consist of a tiny dense nucleus (protons + neutrons) surrounded by electrons in energy shells (2, 8, 8, 2 for elements 1–20).",
                    keyPoints = listOf(
                        "Subatomic particles: Proton (+1 charge, mass 1), Neutron (0 charge, mass 1), Electron (-1 charge, negligible mass ~1/1840).",
                        "Atomic Number (Z) = protons (= electrons in neutral atom). Mass Number (A) = protons + neutrons.",
                        "Isotopes: atoms of the SAME element with same atomic number (protons) but DIFFERENT mass numbers (neutrons), e.g., ³⁵₁₇Cl and ³⁷₁₇Cl -> identical chemical reactions!",
                        "Relative Atomic Mass (Ar): Weighted average of isotopes: Ar = [(%₁ × m₁) + (%₂ × m₂)] / 100 (e.g., Cl: 75% ³⁵Cl + 25% ³⁷Cl -> Ar = 35.5)."
                    ),
                    workedExample = "Element X has Z = 12, A = 24 (Magnesium): Protons = 12, Neutrons = 24 - 12 = 12, Electrons = 12 -> Configuration: 2:8:2 (2 valence electrons -> Group II, Period 3 -> forms Mg²⁺ ion).",
                    ugandaContext = "Understanding atomic structure explains why mineral ores in Kilembe (copper, cobalt) and Sukulu Hills (phosphates) form specific crystalline compounds."
                ),
                SummarySection(
                    heading = "Periodic Table Trends & Chemical Bonding",
                    overview = "Atoms bond by transferring or sharing valence electrons to achieve stable noble-gas octets (or duplet for H/He).",
                    keyPoints = listOf(
                        "Periodic Table: Period = number of electron shells; Group = number of valence electrons. Reactivity INCREASES down Group I (Li < Na < K — easier to lose outer electron) and DECREASES down Group VII (F > Cl > Br > I — harder to attract electron).",
                        "Ionic Bonding (Metal + Non-metal): Electron transfer forms oppositely charged ions held by strong electrostatic attraction (high m.p./b.p., soluble in water, conduct electricity ONLY when molten or aqueous!).",
                        "Covalent Bonding (Non-metal + Non-metal): Electron sharing forms molecules (low m.p./b.p. simple molecular like CO₂, H₂O, CH₄, do NOT conduct electricity) OR Giant Covalent structures (Diamond: 4 bonds, hardest; Graphite: 3 bonds in layers + delocalized e⁻ -> conducts electricity & slippery).",
                        "Metallic Bonding: Lattice of positive metal ions in a 'sea' of delocalized electrons -> malleable, ductile, high m.p., conducts electricity solid or liquid."
                    ),
                    workedExample = "Formula of Magnesium Nitride (Mg is 2:8:2 -> Mg²⁺; N is 2:5 -> N³⁻): Cross-multiply valencies (2 and 3) -> Mg₃N₂.",
                    ugandaContext = "Graphite pencils, diamond cutting tips in mining drills, and copper electrical wiring demonstrate giant covalent vs metallic structures directly."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Isotopes", "Atoms of the same element having equal protons (atomic number) but different neutron counts (mass number)."),
                KeyTerm("Ionic Bond", "Electrostatic attraction between positive metal cations and negative non-metal anions formed by electron transfer."),
                KeyTerm("Delocalized Electrons", "Mobile valence electrons free to move through metallic lattices or graphite layers, enabling electrical conduction."),
                KeyTerm("Valency", "Combining capacity of an atom/radical determined by electrons lost, gained, or shared.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s1_t3_q1",
                    scenario = "A materials engineer tests four unknown solids: Solid W (m.p. 801 °C, soluble in water, conducts electricity ONLY when molten or dissolved); Solid X (m.p. 115 °C, insoluble in water, never conducts); Solid Y (m.p. 1,085 °C, malleable, conducts solid and molten); Solid Z (m.p. 3,600 °C, insoluble, conducts electricity when solid).",
                    question = "Classify the structure and bonding type of Solids W, X, Y, and Z accurately:",
                    options = listOf(
                        "W = metallic, X = ionic, Y = giant covalent, Z = simple molecular",
                        "W = simple covalent, X = ionic, Y = metallic, Z = diamond",
                        "W = giant ionic, X = simple molecular covalent, Y = metallic, Z = giant covalent (graphite)",
                        "W = giant covalent, X = metallic, Y = ionic, Z = simple molecular"
                    ),
                    correctIndex = 2,
                    explanation = "High m.p. + molten/aqueous-only conduction identifies ionic (W); low m.p. + non-conduction is simple molecular (X); malleable + solid/liquid conduction is metallic (Y); extreme m.p. + solid conduction is graphite (Z)."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q2",
                    scenario = "An S1 teacher demonstrates periodic reactivity trends: dropping equal pieces of Lithium (2:1) and Potassium (2:8:8:1) into water shows Potassium ignites violently while Lithium fizzes gently; yet bubbling Chlorine (2:8:7) through colourless potassium bromide turns it orange, whereas bubbling Iodine vapour does nothing.",
                    question = "Why do reactivity trends move in OPPOSITE directions down Group I (metals) versus Group VII (halogens)?",
                    options = listOf(
                        "Group I metals gain electrons while halogens lose electrons",
                        "Down Group I, larger radius and stronger inner-shell shielding weaken nuclear pull so the outer electron is LOST more easily (K > Li); down Group VII, weaker nuclear pull makes GAINING an incoming electron harder (Cl > Br > I)",
                        "Potassium has fewer electron shells than Lithium",
                        "Chlorine is heavier than Iodine so it sinks faster"
                    ),
                    correctIndex = 1,
                    explanation = "As atomic radius and shielding increase down a group, nuclear attraction on the valence shell decreases—making electron LOSS easier (metals more reactive) but electron GAIN harder (non-metals less reactive)."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q3",
                    scenario = "Mass spectrometry of natural Gallium mined alongside bauxite ores reveals two isotopes: 60.0% Gallium-69 (⁶⁹₃₁Ga) and 40.0% Gallium-71 (⁷¹₃₁Ga).",
                    question = "Calculate the Relative Atomic Mass (Ar) of Gallium and state how their chemical reactions with chlorine compare:",
                    options = listOf(
                        "Ar = 70.0; Gallium-71 reacts faster because it has two extra neutrons",
                        "Ar = 69.2; Gallium-69 does not react with chlorine",
                        "Ar = 70.2; isotopes form different ionic charges",
                        "Ar = 69.8 [(60×69 + 40×71)/100]; BOTH isotopes react identically because they have the exact same proton count (31) and electron configuration"
                    ),
                    correctIndex = 3,
                    explanation = "Ar = (4,140 + 2,840) ÷ 100 = 69.8. Isotopes differ only in neutron number (physical mass/density) while sharing identical valence electrons and therefore identical chemical behaviour."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q4",
                    scenario = "In mining and electronics workshops in Kampala, Diamond tips cut granite rock without scratching, whereas Graphite rods serve as dry-cell battery electrodes and high-temperature lubricants.",
                    question = "Relate BOTH the electrical conductivity and mechanical hardness differences of Diamond and Graphite directly to their carbon bonding:",
                    options = listOf(
                        "Diamond forms a rigid 3D tetrahedral network using all 4 valence electrons (ultra-hard, insulator); Graphite bonds each C to 3 others in flat hexagonal sheets with weak interlayer forces (slippery lubricant) and 1 delocalized electron per atom (conducts)",
                        "Diamond contains metallic bonds; Graphite has weak ionic bonds",
                        "Graphite has 4 covalent bonds per carbon plus free protons",
                        "Diamond melts below 100 °C while Graphite sublimes at room temperature"
                    ),
                    correctIndex = 0,
                    explanation = "Four strong directional covalent bonds per C make diamond rigid and electrically insulating; 3-bonded planar sheets allow sliding and free delocalized electrons between layers in graphite."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q5",
                    scenario = "Four elements have atomic numbers: P (Z = 13), Q (Z = 8), R (Z = 12), and S (Z = 7).",
                    question = "Deduce their electron configurations, Periodic Table groups, and the chemical formulas of the binary compounds formed between (P & Q) and (R & S):",
                    options = listOf(
                        "PQ and RS",
                        "P₃Q₂ and R₂S₃",
                        "P (2:8:3, Group III -> P³⁺) with Q (2:6, Group VI -> Q²⁻) gives P₂Q₃; R (2:8:2 -> R²⁺) with S (2:5 -> S³⁻) gives R₃S₂",
                        "P₂Q and RS₂"
                    ),
                    correctIndex = 2,
                    explanation = "Balancing ion charges: 2 × (+3) + 3 × (-2) = 0 -> P₂Q₃ (Al₂O₃); 3 × (+2) + 2 × (-3) = 0 -> R₃S₂ (Mg₃N₂)."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q6",
                    scenario = "An S1 learner wires a 6 V bulb and two carbon electrodes into a beaker of dry solid sodium chloride crystals—the bulb stays dark. When she pours distilled water in and stirs until dissolved, the bulb glows brightly and bubbles appear at both electrodes.",
                    question = "Which charged particles carry electric current through the aqueous solution (and in what directions), vs why did dry solid NaCl fail to light the bulb?",
                    options = listOf(
                        "Delocalized electrons swim through the water; solid NaCl has no electrons",
                        "In dry solid, Na⁺ and Cl⁻ ions are locked in a rigid crystal lattice and cannot move; when dissolved, mobile cations (Na⁺/H⁺) migrate to the cathode (-) and anions (Cl⁻/OH⁻) migrate to the anode (+)",
                        "Water molecules carry electrons directly",
                        "Solid NaCl is a simple covalent gas"
                    ),
                    correctIndex = 1,
                    explanation = "Ionic solids have ions fixed in lattice positions; dissolving or melting frees the ions to migrate toward oppositely charged electrodes and complete the circuit."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q7",
                    scenario = "Magnesium oxide (MgO) melts at 2,852 °C and is used to line blast-furnace bricks, whereas carbon dioxide (CO₂) sublimes at -78.5 °C despite C=O covalent bonds inside each molecule being very strong.",
                    question = "Why does melting MgO require vastly more heat energy than vaporizing solid CO₂?",
                    options = listOf(
                        "CO₂ molecules contain ionic bonds",
                        "C=O bonds break completely when dry ice turns into CO₂ gas",
                        "MgO has weaker bonds than CO₂",
                        "Vaporizing CO₂ only overcomes weak intermolecular forces between discrete CO₂ molecules (leaving strong C=O bonds intact), whereas melting MgO must break strong electrostatic attractions across a 3D Mg²⁺/O²⁻ ionic lattice"
                    ),
                    correctIndex = 3,
                    explanation = "Simple molecular solids like dry ice (CO₂) have strong intramolecular covalent bonds but very weak intermolecular attractions, giving very low sublimation/boiling points."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "chem_s2_t1",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Acids, Bases, Indicators, Salts & Soil pH",
            competency = "Classify acids and alkalis by pH and ionic dissociation, balance neutralization equations, choose salt preparation methods (titration vs precipitation), and treat acidic farm soils.",
            textbookSource = "NCDC Chemistry Learner's Book S2 (Ch. 1–3) • Fountain Secondary Chemistry S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Acids, Bases, pH Scale & Neutralization Equations",
                    overview = "Acids produce hydrogen ions (H⁺) in water while bases/alkalis react with acids to form a salt and water only.",
                    keyPoints = listOf(
                        "pH scale (0–14): 0–6 acidic (strong acid pH 1–2: HCl, H₂SO₄, HNO₃ completely ionized; weak acid pH 4–6: ethanoic/citric acid partially ionized); 7 neutral (pure water); 8–14 alkaline (strong alkali NaOH, KOH pH 13–14; weak NH₃(aq) pH 9–11).",
                        "Indicators: Litmus (Acid RED, Alkali BLUE), Methyl Orange (Acid RED/PINK, Alkali YELLOW), Phenolphthalein (Acid COLOURLESS, Alkali PINK).",
                        "Core Acid Reactions: Acid + Base -> Salt + Water; Acid + Metal (above H) -> Salt + H₂(g) [pop test]; Acid + Carbonate -> Salt + H₂O + CO₂(g) [turns limewater Ca(OH)₂ milky].",
                        "Ionic equation for ALL strong acid + alkali neutralizations: H⁺(aq) + OH⁻(aq) -> H₂O(l)."
                    ),
                    workedExample = "Balanced carbonate neutralization:\nCaCO₃(s) + 2HCl(aq) -> CaCl₂(aq) + H₂O(l) + CO₂(g).\nAgricultural liming neutralizes acidic soil (rich in H⁺) using agricultural lime CaO or CaCO₃.",
                    ugandaContext = "Agronomists in Masaka and Mukono test soil pH (optimal 6.0–7.0 for beans/maize) and apply crushed limestone (CaCO₃) or wood ash to raise overly acidic soils."
                ),
                SummarySection(
                    heading = "Solubility Rules & Salt Preparation Methods",
                    overview = "Choosing the right lab synthesis route depends entirely on whether the target salt and its starting reagents are soluble or insoluble.",
                    keyPoints = listOf(
                        "Solubility Rules: ALL Nitrates (NO₃⁻), Ammonium (NH₄⁺), Sodium (Na⁺), Potassium (K⁺) salts are SOLUBLE! Chlorides soluble EXCEPT AgCl, PbCl₂ (hot only); Sulphates soluble EXCEPT BaSO₄, PbSO₄, CaSO₄ (sparingly); Carbonates insoluble EXCEPT Na₂CO₃, K₂CO₃, (NH₄)₂CO₃.",
                        "Method 1 — Titration (Soluble Na⁺/K⁺/NH₄⁺ salt): React Acid + Alkali using indicator (e.g., HCl + NaOH -> NaCl + H₂O), repeat without indicator or decolorize with charcoal, then crystallize.",
                        "Method 2 — Excess Insoluble Solid + Acid (Soluble CuSO₄, ZnSO₄, MgCl₂): Warm dilute acid + EXCESS metal/oxide/carbonate until no more dissolves, FILTER off excess solid, evaporate & crystallize.",
                        "Method 3 — Double Decomposition / Precipitation (Insoluble salts like BaSO₄, PbI₂, AgCl): Mix two soluble solutions containing the required ions -> FILTER precipitate -> wash with distilled water -> dry between filter papers."
                    ),
                    workedExample = "To prepare pure dry Lead(II) sulphate (insoluble PbSO₄): Mix aqueous Lead(II) nitrate Pb(NO₃)₂(aq) + aqueous Sodium sulphate Na₂SO₄(aq) -> Pb²⁺(aq) + SO₄²⁻(aq) -> PbSO₄(s)↓. Filter, wash, dry!",
                    ugandaContext = "Oral antacids (Mg(OH)₂ / Al(OH)₃) neutralize excess stomach HCl, and barium sulphate (BaSO₄) suspensions are used in hospital X-ray barium meals because BaSO₄ is insoluble and non-toxic."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Neutralization", "Reaction of an acid with a base/alkali yielding salt and water only: H⁺ + OH⁻ -> H₂O."),
                KeyTerm("Precipitation", "Mixing two soluble salt solutions to form an insoluble solid salt separated by filtration."),
                KeyTerm("Titration", "Volumetric neutralization of an acid and soluble alkali using a burette, pipette, and indicator."),
                KeyTerm("pH Scale", "Logarithmic 0–14 measure of H⁺ concentration (<7 acidic, 7 neutral, >7 alkaline).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s2_t1_q1",
                    scenario = "A coffee and bean farmer in Mbale finds soil testing at pH 4.3, producing stunted yellow plants. One neighbour suggests pouring ammonium sulphate fertilizer directly around roots, while the sub-county extension officer recommends applying agricultural lime (CaO / CaCO₃).",
                    question = "Why is agricultural lime scientifically correct while ammonium sulphate worsens the soil condition?",
                    options = listOf(
                        "Lime freezes soil bacteria while ammonium sulphate adds alkalinity",
                        "CaO/CaCO₃ acts as a base that neutralizes excess soil H⁺ ions toward pH 6.5 (CaCO₃ + 2H⁺ -> Ca²⁺ + H₂O + CO₂), whereas ammonium sulphate hydrolyzes acidically and drops pH even lower",
                        "Common salt (NaCl) neutralizes soil faster than limestone",
                        "Coffee requires pH 2.0 for root nodulation"
                    ),
                    correctIndex = 1,
                    explanation = "Basic calcium oxide/carbonate raises acidic pH by neutralizing H⁺, whereas ammonium fertilizers release H⁺ during nitrification and acidify soil further."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q2",
                    scenario = "In a UCE practical, a candidate prepares pure dry hydrated Copper(II) sulphate crystals (CuSO₄·5H₂O) from 50 cm³ of dilute H₂SO₄ and insoluble black Copper(II) oxide powder. After adding excess CuO to warm acid and filtering, her partner proposes boiling the blue filtrate completely dry over a roaring Bunsen flame.",
                    question = "Explain BOTH why CuO is added in EXCESS and why boiling the filtrate to complete dryness ruins the target product:",
                    options = listOf(
                        "Excess CuO ensures 100% of H₂SO₄ reacts before unreacted solid is filtered off; boiling to dryness drives off water of crystallization turning blue CuSO₄·5H₂O into white anhydrous CuSO₄ (and risks decomposing it)",
                        "Excess CuO dissolves in water to colour the crystals; boiling to dryness makes larger crystals",
                        "Excess CuO stops copper metal precipitating; boiling prevents oxidation",
                        "Acid evaporates cleanly so only excess CuO needs heating to dryness"
                    ),
                    correctIndex = 0,
                    explanation = "Insoluble excess CuO guarantees neutral acid-free filtrate after filtration; partial evaporation to saturation point followed by slow cooling yields intact blue hydrated CuSO₄·5H₂O crystals."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q3",
                    scenario = "A hospital pharmacy technician needs a pure sample of insoluble Barium sulphate (BaSO₄) for X-ray contrast imaging. She mixes aqueous Barium chloride (BaCl₂) with aqueous Sodium sulphate (Na₂SO₄), filters the thick white solid, and prepares to dry it immediately.",
                    question = "Which essential step did she skip before drying, and what soluble impurity would otherwise remain on the BaSO₄?",
                    options = listOf(
                        "She forgot to add hydrochloric acid to dissolve BaSO₄",
                        "She should have heated dry BaCO₃ with sulphur",
                        "She must wash the BaSO₄ residue thoroughly with distilled water on the filter paper to remove clinging soluble Sodium chloride (NaCl) before drying",
                        "She must titrate with phenolphthalein first"
                    ),
                    correctIndex = 2,
                    explanation = "BaCl₂(aq) + Na₂SO₄(aq) -> BaSO₄(s)↓ + 2NaCl(aq). Residual NaCl(aq) stays trapped in wet filter cake unless washed off with distilled water."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q4",
                    scenario = "Four liquids from a Ugandan home are tested: Liquid 1 (lemon juice, pH 2.2), Liquid 2 (fresh rainwater, pH 5.8), Liquid 3 (table salt solution, pH 7.0), and Liquid 4 (filtered wood-ash extract K₂CO₃, pH 10.5).",
                    question = "Which indicator colour profile accurately distinguishes Liquid 1 from Liquid 4 across Methyl Orange AND Phenolphthalein?",
                    options = listOf(
                        "Methyl orange turns yellow in Liquid 1 and red in Liquid 4",
                        "Phenolphthalein turns pink in Liquid 2 and colourless in Liquid 4",
                        "Both Methyl orange and Phenolphthalein turn blue in Liquid 3",
                        "Liquid 1 turns Methyl Orange red/pink and leaves Phenolphthalein colourless; Liquid 4 turns Methyl Orange yellow and Phenolphthalein bright pink"
                    ),
                    correctIndex = 3,
                    explanation = "Acidic pH 2.2 gives red Methyl Orange & colourless Phenolphthalein; alkaline wood-ash pH 10.5 gives yellow Methyl Orange & pink Phenolphthalein."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q5",
                    scenario = "An S2 learner drops equal excess 1.0 g strips of clean magnesium ribbon into two flasks: Flask A holds 50 cm³ of 1.0 M HCl (strong acid, pH 0.5); Flask B holds 50 cm³ of 1.0 M ethanoic acid CH₃COOH (weak acid, pH 2.9).",
                    question = "How do the initial bubbling rate and the FINAL total volume of hydrogen gas compare between Flask A and Flask B?",
                    options = listOf(
                        "Flask A bubbles much faster and stops sooner, while Flask B yields half the gas volume",
                        "Flask A bubbles much faster initially (higher free [H⁺] from complete ionization), YET BOTH flasks eventually release the EXACT SAME total volume of H₂ because both contain 0.05 moles of acid",
                        "Flask B bubbles faster because CH₃COOH has more hydrogen atoms per molecule",
                        "Neither flask produces hydrogen gas without heating"
                    ),
                    correctIndex = 1,
                    explanation = "Strong vs weak acid differs in % ionization (rate depends on immediate [H⁺]), NOT in total moles of replaceable H⁺ (both supply 0.05 mol H⁺ -> 0.025 mol H₂ total as CH₃COOH shifts to ionize completely)."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q6",
                    scenario = "While clearing bush in Mukono, two farmworkers are stung: Worker 1 by red safari ants (venom contains acidic methanoic acid), Worker 2 by a paper wasp (venom is alkaline). A medic carries vinegar (dilute ethanoic acid) and baking soda paste (NaHCO₃).",
                    question = "Which remedy treats each worker safely, and why must strong NaOH NEVER be rubbed onto either sting?",
                    options = listOf(
                        "Apply NaHCO₃ paste to the acidic ant sting and vinegar to the alkaline wasp sting; strong NaOH is corrosive and causes severe chemical burns to skin",
                        "Apply vinegar to the ant sting and NaHCO₃ to the wasp sting",
                        "Apply NaOH to both because it neutralizes faster",
                        "Rub ethanol on both to precipitate venom salts"
                    ),
                    correctIndex = 0,
                    explanation = "Mild bases (NaHCO₃) neutralize acidic ant venom safely, while mild acid (vinegar) neutralizes alkaline wasp venom; strong alkalis/acids burn living tissue."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q7",
                    scenario = "To prepare pure dry Sodium nitrate (NaNO₃) crystals via titration, a learner titrates 25.0 cm³ of NaOH(aq) with HNO₃(aq) using 2 drops of methyl orange indicator and finds the endpoint requires 22.50 cm³ of acid.",
                    question = "Why should the learner repeat mixing 25.0 cm³ NaOH + 22.50 cm³ HNO₃ WITHOUT adding methyl orange before crystallizing?",
                    options = listOf(
                        "Methyl orange prevents sodium ions dissolving",
                        "Indicator dyes dissolve with NaNO₃ and contaminate the white crystals with orange impurity (unless removed with activated charcoal or omitted in a repeat run)",
                        "HNO₃ reacts violently with methyl orange on cooling",
                        "Without indicator, NaNO₃ precipitates straight from cold solution"
                    ),
                    correctIndex = 1,
                    explanation = "Once exact titration volumes are known, repeating without indicator yields pure colourless NaNO₃(aq) ready for evaporation and crystallization."
                )
            )
        ),
        StudyTopic(
            id = "chem_s2_t2",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Chemical Equations, Reactivity Series & Mole Stoichiometry",
            competency = "Write balanced chemical and ionic equations, rank metals in the reactivity series, and solve mole calculations involving mass, solution molarity, and gas volumes.",
            textbookSource = "NCDC Chemistry Learner's Book S2 (Ch. 4–5) • Baroque Secondary Chemistry S2",
            summarySections = listOf(
                SummarySection(
                    heading = "The Mole Concept, Molar Mass & Solution Stoichiometry",
                    overview = "The mole (6.02 × 10²³ particles, Avogadro constant) is Chemistry's counting unit linking laboratory grams, solution litres, and gas volumes to balanced equations.",
                    keyPoints = listOf(
                        "Moles (solid/mass): n = mass (g) ÷ Molar Mass M_r (g/mol). Empirical Formula: divide % or mass by Ar -> divide all by smallest ratio -> round/scale to whole numbers. Molecular Formula = (Empirical) × n, where n = M_r / Empirical mass.",
                        "Molarity (Concentration): C (mol/dm³ or M) = moles (n) ÷ Volume (dm³), where 1 dm³ = 1,000 cm³ -> n = C × V(cm³) / 1,000.",
                        "Titration equation: (C_a × V_a) / (C_b × V_b) = a / b (mole ratio from balanced equation).",
                        "Molar Gas Volume: 1 mole of ANY gas occupies 24.0 dm³ (24,000 cm³) at r.t.p. (25 °C, 1 atm) and 22.4 dm³ at s.t.p. (0 °C, 1 atm)."
                    ),
                    workedExample = "25.0 cm³ of 0.1 M Na₂CO₃ neutralizes 20.0 cm³ of HCl (Na₂CO₃ + 2HCl -> 2NaCl + H₂O + CO₂):\nMoles Na₂CO₃ = 0.1 × (25/1000) = 0.0025 mol.\nMole ratio 1:2 -> Moles HCl = 2 × 0.0025 = 0.005 mol.\nMolarity HCl = 0.005 / (20/1000) = 0.25 M.",
                    ugandaContext = "Cement works in Tororo/Hima calculate exact limestone-to-clay ratios using mole stoichiometry, and quality labs titrate vinegar and water hardness."
                ),
                SummarySection(
                    heading = "Metal Reactivity Series & Displacement Reactions",
                    overview = "Metals compete for oxygen, water, acids, and salt solutions in a predictable hierarchy: K > Na > Ca > Mg > Al > (C) > Zn > Fe > Pb > (H) > Cu > Ag > Au.",
                    keyPoints = listOf(
                        "Reaction with Water: K, Na, Ca react with COLD water -> Metal Hydroxide + H₂(g); Mg, Zn, Fe react only with STEAM -> Metal Oxide + H₂(g); Cu, Ag do not react.",
                        "Metal Displacement: A MORE reactive metal displaces a LESS reactive metal from its aqueous salt (e.g., Fe(s) + CuSO₄(aq) [blue] -> FeSO₄(aq) [pale green] + Cu(s) [brown deposit]).",
                        "Thermal decomposition of Carbonates & Nitrates: K/Na carbonates do NOT decompose on heating; Ca–Cu carbonates -> Oxide + CO₂. K/Na nitrates -> Nitrite + O₂ (2NaNO₃ -> 2NaNO₂ + O₂); Ca–Cu nitrates -> Oxide + NO₂ (brown fumes) + O₂."
                    ),
                    workedExample = "Ionic equation for Zinc displacing Copper(II) ions:\nZn(s) + Cu²⁺(aq) -> Zn²⁺(aq) + Cu(s) (Zinc is oxidized; Cu²⁺ is reduced).",
                    ugandaContext = "Kilembe Mines copper recovery and Uganda's iron-ore smelting (Kabale/Tororo) depend directly on carbon's position above iron and zinc in the reactivity series."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Mole", "Amount of substance containing 6.02 × 10²³ particles; mass ÷ molar mass."),
                KeyTerm("Molarity (M)", "Concentration expressed in moles of solute per cubic decimetre (1,000 cm³) of solution."),
                KeyTerm("Empirical Formula", "Simplest whole-number ratio of atoms of each element in a compound."),
                KeyTerm("Displacement Reaction", "More reactive metal pushing a less reactive metal ion out of solution.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s2_t2_q1",
                    scenario = "During a UCE volumetric practical in Mbarara, 25.0 cm³ of 0.16 M sodium carbonate (Na₂CO₃) solution completely neutralizes a mean concordant titre of 20.0 cm³ of dilute hydrochloric acid according to: Na₂CO₃(aq) + 2HCl(aq) -> 2NaCl(aq) + H₂O(l) + CO₂(g).",
                    question = "Calculate the number of moles of Na₂CO₃ used and the exact molarity (mol/dm³) of the hydrochloric acid:",
                    options = listOf(
                        "0.0040 mol Na₂CO₃; 0.10 M HCl",
                        "0.0020 mol Na₂CO₃; 0.20 M HCl",
                        "0.0040 mol Na₂CO₃; 0.40 M HCl",
                        "0.0080 mol Na₂CO₃; 0.80 M HCl"
                    ),
                    correctIndex = 2,
                    explanation = "Moles Na₂CO₃ = 0.16 × (25.0/1,000) = 0.0040 mol. By 1:2 stoichiometry, moles HCl = 2 × 0.0040 = 0.0080 mol. Molarity HCl = 0.0080 ÷ (20.0/1,000) = 0.40 mol/dm³."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q2",
                    scenario = "A limestone kiln in Tororo heats 25.0 g of impure limestone rock containing 80% pure calcium carbonate (CaCO₃, M_r = 100) and 20% inert sandy rock until thermal decomposition finishes: CaCO₃(s) -> CaO(s) + CO₂(g). Assume 1 mole of any gas occupies 24.0 dm³ at r.t.p.",
                    question = "What volume of carbon dioxide gas is released at r.t.p., and what mass of pure quicklime (CaO, M_r = 56) is produced?",
                    options = listOf(
                        "6.0 dm³ CO₂ and 14.0 g CaO",
                        "4.8 dm³ CO₂ and 11.2 g CaO",
                        "4.8 dm³ CO₂ and 14.0 g CaO",
                        "24.0 dm³ CO₂ and 20.0 g CaO"
                    ),
                    correctIndex = 1,
                    explanation = "Pure CaCO₃ = 80% of 25.0 g = 20.0 g -> Moles = 20.0/100 = 0.20 mol. Moles CO₂ = 0.20 -> Volume = 0.20 × 24.0 = 4.8 dm³. Moles CaO = 0.20 -> Mass = 0.20 × 56 = 11.2 g."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q3",
                    scenario = "Four unknown metals (P, Q, R, S) are tested separately: Metal P bubbles violently with cold water; Metal Q displaces Fe from FeSO₄(aq) but does not react with cold water; Metal R fails to displace H₂ from dilute HCl; Metal S reacts slowly with dilute HCl and leaves FeSO₄ unchanged.",
                    question = "Arrange metals P, Q, R, and S in order from MOST reactive to LEAST reactive:",
                    options = listOf(
                        "P > Q > S > R",
                        "Q > P > R > S",
                        "P > S > Q > R",
                        "R > S > Q > P"
                    ),
                    correctIndex = 0,
                    explanation = "P reacts with cold water (highest, Group I/II); Q is above Fe; S is above H but below Fe; R is below H (lowest, like Cu/Ag)."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q4",
                    scenario = "Analysis of a sugar extracted from Ugandan sweet sorghum shows 40.0% Carbon, 6.7% Hydrogen, and 53.3% Oxygen by mass, and mass spectrometry gives a relative molecular mass M_r = 180 (C = 12, H = 1, O = 16).",
                    question = "Determine BOTH its empirical formula and its true molecular formula:",
                    options = listOf(
                        "Empirical CH₂O; Molecular C₂H₄O₂",
                        "Empirical CHO; Molecular C₆H₆O₆",
                        "Empirical CH₃O; Molecular C₃H₉O₃",
                        "Empirical CH₂O (mass 30); Molecular C₆H₁₂O₆ (glucose)"
                    ),
                    correctIndex = 3,
                    explanation = "Moles ratio C:H:O = 40/12 : 6.7/1 : 53.3/16 = 3.33 : 6.7 : 3.33 -> 1 : 2 : 1 (CH₂O, formula mass = 30). Multiplier n = 180 / 30 = 6 -> C₆H₁₂O₆."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q5",
                    scenario = "In a dry-tube heating practical, a student heats four white solids separately until no further change: Solid 1 (K₂CO₃), Solid 2 (NaNO₃), Solid 3 (ZnCO₃), Solid 4 (Pb(NO₃)₂).",
                    question = "Which tube(s) release brown fumes of NO₂ alongside O₂, and which tube shows NO decomposition at Bunsen temperature?",
                    options = listOf(
                        "Brown fumes in Tube 2 only; no decomposition in Tube 3",
                        "Brown fumes in Tube 4 (Pb(NO₃)₂) only; NO decomposition in Tube 1 (K₂CO₃)",
                        "Brown fumes in both Tube 2 and Tube 4; no decomposition in Tube 1",
                        "All four decompose giving brown nitrogen dioxide"
                    ),
                    correctIndex = 1,
                    explanation = "Group I carbonates (K₂CO₃, Na₂CO₃) are thermally stable to Bunsen heat. Group I nitrates (NaNO₃) yield nitrite + O₂ only (no NO₂), while Pb(NO₃)₂ yields yellow PbO + brown NO₂ + O₂."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q6",
                    scenario = "A student drops 6.5 g of zinc granules (Ar = 65) into 100 cm³ of 1.0 M HCl: Zn(s) + 2HCl(aq) -> ZnCl₂(aq) + H₂(g). Assume 1 mole of gas = 24.0 dm³ at r.t.p.",
                    question = "Identify the limiting reactant and calculate the maximum volume of hydrogen gas collected:",
                    options = listOf(
                        "Zinc is limiting; 2.4 dm³ H₂",
                        "Both react completely; 4.8 dm³ H₂",
                        "HCl is limiting (0.10 mol HCl needs only 0.05 mol = 3.25 g Zn); 0.05 mol H₂ = 1.2 dm³ collected with 3.25 g Zn left unreacted",
                        "HCl is in excess; 0.6 dm³ H₂"
                    ),
                    correctIndex = 2,
                    explanation = "Moles Zn = 6.5/65 = 0.10 mol; Moles HCl = 1.0 × 0.10 = 0.10 mol. 1:2 ratio means 0.10 mol HCl consumes only 0.05 mol Zn, yielding 0.05 mol H₂ = 1.2 dm³."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q7",
                    scenario = "When aqueous Lead(II) nitrate reacts with aqueous Potassium iodide, bright yellow Lead(II) iodide precipitates: Pb(NO₃)₂(aq) + 2KI(aq) -> PbI₂(s) + 2KNO₃(aq).",
                    question = "Which spectator ions cancel out, and what is the balanced NET IONIC equation?",
                    options = listOf(
                        "K⁺ and NO₃⁻ cancel; Pb²⁺(aq) + 2I⁻(aq) -> PbI₂(s)",
                        "Pb²⁺ and I⁻ cancel; K⁺(aq) + NO₃⁻(aq) -> KNO₃(s)",
                        "Only NO₃⁻ cancels; Pb²⁺(aq) + 2KI(aq) -> PbI₂(s) + 2K⁺(aq)",
                        "No ions cancel because all species are solids"
                    ),
                    correctIndex = 0,
                    explanation = "K⁺ and NO₃⁻ remain aqueous unchanged on both sides (spectator ions); only Pb²⁺ and 2I⁻ react to form solid yellow PbI₂."
                )
            )
        ),
        StudyTopic(
            id = "chem_s2_t3",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Carbon, Nitrogen, Sulphur & Industrial Chemistry",
            competency = "Compare allotropes of carbon and nitrogen/sulphur oxides, and evaluate industrial processes (Haber, Contact, Iron Extraction) with environmental mitigation.",
            textbookSource = "NCDC Chemistry Learner's Book S2 (Ch. 6–8) • MK Secondary Chemistry S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Carbon Oxides, Carbonates & Extraction of Iron",
                    overview = "Carbon dioxide causes greenhouse warming and drives photosynthesis, while carbon monoxide is a silent toxic killer AND the key reducing agent in the Blast Furnace.",
                    keyPoints = listOf(
                        "CO₂ test: Turns limewater Ca(OH)₂(aq) MILKY due to insoluble CaCO₃; EXCESS CO₂ re-dissolves precipitate forming clear soluble Ca(HCO₃)₂!",
                        "CO (Carbon monoxide): colourless, odourless, forms during incomplete charcoal burning in closed rooms -> binds tightly to haemoglobin (carboxyhaemoglobin), blocking O₂ transport!",
                        "Blast Furnace (Iron extraction from Haematite Fe₂O₃ + Coke C + Limestone CaCO₃): C + O₂ -> CO₂; CO₂ + C -> 2CO; Fe₂O₃ + 3CO -> 2Fe(l) + 3CO₂. Limestone removes sandy SiO₂ impurity as molten slag (CaO + SiO₂ -> CaSiO₃).",
                        "Alloys (brass = Cu+Zn, bronze = Cu+Sn, steel = Fe+C) are harder than pure metals because differently sized atoms disrupt sliding layers."
                    ),
                    workedExample = "Slag formation equations in Blast Furnace:\nCaCO₃(s) -> CaO(s) + CO₂(g)\nCaO(s) + SiO₂(s) -> CaSiO₃(l) (floats on molten iron, protecting it from re-oxidizing!).",
                    ugandaContext = "Keeping windows ventilated when cooking on sigiri charcoal stoves prevents fatal CO poisoning; iron smelting in Kabale/Tororo echoes ancient Bunyoro ironworking."
                ),
                SummarySection(
                    heading = "Ammonia (Haber Process) & Sulphuric Acid (Contact Process)",
                    overview = "Industrial synthesis of ammonia and sulphuric acid produces fertilizers, detergents, paints, and battery acid—balancing reaction rate against equilibrium yield.",
                    keyPoints = listOf(
                        "Haber Process: N₂(g) + 3H₂(g) ⇌ 2NH₃(g) (ΔH = -92 kJ/mol). Conditions: Finely divided Iron catalyst, 450 °C (compromise for speed vs yield), 200 atm pressure. Test for NH₃: pungent alkaline gas turning damp red litmus BLUE and forming dense white fumes with HCl gas.",
                        "Contact Process (H₂SO₄): S + O₂ -> SO₂; 2SO₂(g) + O₂(g) ⇌ 2SO₃(g) using Vanadium(V) oxide (V₂O₅) catalyst at 450 °C, 1–2 atm. Dissolve SO₃ in conc. H₂SO₄ -> Oleum (H₂S₂O₇), then dilute safely with water -> H₂SO₄ (never add SO₃ straight to water—causes violent acid mist!).",
                        "Conc. H₂SO₄ acts as a dehydrating agent (turns sugar C₁₂H₂₂O₁₁ into black carbon foam + steam) and drying agent for acidic/neutral gases (NOT NH₃!).",
                        "Acid Rain: SO₂ and NOₓ dissolve in rain forming H₂SO₃/H₂SO₄/HNO₃, corroding limestone buildings and acidifying lakes."
                    ),
                    workedExample = "Why not absorb SO₃ directly in water during Contact Process? Reaction SO₃ + H₂O -> H₂SO₄ is intensely exothermic and creates dangerous choking acid mist; absorbing into 98% H₂SO₄ forms controllable oleum.",
                    ugandaContext = "Phosphate and nitrogen fertilizers like NPK, DAP, and ammonium sulphate boost maize and tea yields across Uganda, though runoff must be managed to prevent algal eutrophication."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Haber Process", "Catalytic synthesis of ammonia from N₂ and H₂ over iron at ~450 °C and 200 atm."),
                KeyTerm("Contact Process", "Manufacture of sulphuric acid via V₂O₅-catalyzed oxidation of SO₂ to SO₃ and oleum."),
                KeyTerm("Carboxyhaemoglobin", "Stable compound formed when toxic CO binds haemoglobin, preventing oxygen delivery."),
                KeyTerm("Alloy", "Mixture of a metal with other elements whose irregular atoms prevent layer slip, increasing hardness.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s2_t3_q1",
                    scenario = "During a chilly rainy night in Kabale, a family closes every window and door and brings a glowing charcoal sigiri inside to keep warm. By midnight, two family members experience severe headache and dizziness without smelling any smoke or odour.",
                    question = "Identify the silent gas produced, explain its toxic mechanism in blood, and state the immediate emergency response:",
                    options = listOf(
                        "Sulphur dioxide; dissolves lungs in sulphuric acid -> feed warm milk",
                        "Carbon monoxide (CO) from incomplete combustion in scarce O₂; CO binds haemoglobin ~200× tighter than O₂ forming carboxyhaemoglobin -> immediately extinguish stove, open windows, and move people into fresh air",
                        "Pure nitrogen gas; cools blood cells -> close windows tighter to retain heat",
                        "Carbon dioxide; forms chalk crystals in veins -> splash cold water"
                    ),
                    correctIndex = 1,
                    explanation = "Restricted air causes incomplete combustion to odourless toxic CO, which blocks O₂ transport by forming carboxyhaemoglobin; ventilation and fresh air restore O₂ supply."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q2",
                    scenario = "Design engineers at a proposed nitrogen-fertilizer plant in Tororo review the Haber equilibrium: N₂(g) + 3H₂(g) ⇌ 2NH₃(g) (ΔH = -92 kJ/mol). An intern argues the reactor should operate at 100 °C and 5 atm to save heating fuel and get higher exothermic yield.",
                    question = "Why do chemical engineers reject 100 °C and 5 atm in favour of ~450 °C, 200 atm, and an iron catalyst?",
                    options = listOf(
                        "At 100 °C nitrogen solidifies and 5 atm explodes the iron catalyst",
                        "Higher temperature increases exothermic equilibrium yield while catalyst raises % conversion",
                        "At 100 °C the rate is far too slow even with iron catalyst, and 5 atm gives poor equilibrium yield (4 gas moles -> 2 gas moles); 450 °C balances fast kinetic rate against reasonable yield while 200 atm pushes equilibrium toward NH₃",
                        "Iron catalyst shifts the equilibrium position right at low pressure"
                    ),
                    correctIndex = 2,
                    explanation = "Although lower T favours exothermic yield, 450 °C provides viable industrial rate with Fe catalyst, while 200 atm increases both rate and equilibrium yield (4 mol gas -> 2 mol NH₃)."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q3",
                    scenario = "In a Blast Furnace extracting iron from Kabale haematite (Fe₂O₃) mixed with sandy silica (SiO₂), coke (carbon) and limestone (CaCO₃) are charged from the top while hot air blasts in near the base.",
                    question = "Write the TWO key chemical steps by which limestone removes silica impurity, and explain why molten slag floats above molten iron:",
                    options = listOf(
                        "CaCO₃ -> CaO + CO₂, then CaO + SiO₂ -> CaSiO₃(l); less-dense molten slag floats atop molten iron, protecting the hot iron from re-oxidizing in the air blast",
                        "CaCO₃ + Fe₂O₃ -> FeCO₃; slag sinks below iron to cool the base",
                        "SiO₂ + C -> SiC; slag evaporates out of the top chimney",
                        "CaO + CO -> Ca + CO₂; slag reacts with nitrogen"
                    ),
                    correctIndex = 0,
                    explanation = "Thermal decomposition produces basic CaO, which neutralizes acidic SiO₂ into liquid calcium silicate slag (CaSiO₃) that floats cleanly on denser molten iron."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q4",
                    scenario = "During Contact Process manufacture of H₂SO₄ (2SO₂ + O₂ ⇌ 2SO₃ over V₂O₅ at 450 °C), a junior engineer suggests bubbling SO₃ gas straight into cold water tanks instead of absorbing it into 98% sulphuric acid first.",
                    question = "Why is bubbling SO₃ directly into water strictly avoided in industrial plants?",
                    options = listOf(
                        "SO₃ does not dissolve in water at all",
                        "Water turns SO₃ back into solid yellow sulphur",
                        "Vanadium(V) oxide dissolves in the cold water tank",
                        "SO₃ + H₂O -> H₂SO₄ is intensely exothermic and vaporizes water into a dense, corrosive acid mist that is nearly impossible to condense; absorbing into 98% H₂SO₄ forms controllable oleum (H₂S₂O₇)"
                    ),
                    correctIndex = 3,
                    explanation = "Dissolving SO₃ into concentrated H₂SO₄ avoids dangerous choking sulphuric acid mist by forming oleum (H₂S₂O₇), which is then safely diluted with measured water."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q5",
                    scenario = "A student collects CO₂ gas from limestone + dilute HCl and bubbles it into clear limewater (Ca(OH)₂). After 10 seconds a white precipitate turns the tube milky; after bubbling for 2 more minutes, the solution becomes crystal clear again—then turns milky once more upon boiling.",
                    question = "Account chemically for ALL THREE observations (milky -> clear -> milky on boiling):",
                    options = listOf(
                        "HCl gas dissolved calcium oxide",
                        "Initially Ca(OH)₂ + CO₂ -> insoluble CaCO₃↓ (milky); excess CO₂ + H₂O converts CaCO₃ into soluble Ca(HCO₃)₂ (clear); boiling decomposes Ca(HCO₃)₂ back into insoluble CaCO₃↓ + H₂O + CO₂ (milky)",
                        "Oxygen oxidized calcium into white CaO, then CO₂ evaporated",
                        "Water boiled off leaving solid NaOH"
                    ),
                    correctIndex = 1,
                    explanation = "This sequence mirrors temporary water hardness: excess CO₂ solubilizes CaCO₃ as Ca(HCO₃)₂, and heating reverses the reaction to re-precipitate white CaCO₃."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q6",
                    scenario = "In a lab preparation of dry Ammonia gas (NH₃) by warming NH₄Cl with Ca(OH)₂, a learner attempts to dry the moist NH₃ by bubbling it through a wash bottle of concentrated sulphuric acid.",
                    question = "Why does no ammonia emerge from the wash bottle, and which drying agent MUST replace concentrated H₂SO₄?",
                    options = listOf(
                        "NH₃ freezes in H₂SO₄; use silica gel heated to 200 °C",
                        "Water in NH₃ neutralizes H₂SO₄ to H₂; use anhydrous copper(II) sulphate",
                        "Alkaline NH₃ reacts chemically with acidic H₂SO₄ to form solid ammonium sulphate (2NH₃ + H₂SO₄ -> (NH₄)₂SO₄); dry NH₃ through basic Calcium oxide (quicklime, CaO) instead",
                        "Conc. H₂SO₄ oxidizes NH₃ into chlorine gas; use NaCl"
                    ),
                    correctIndex = 2,
                    explanation = "A drying agent must never react with the gas being dried: basic NH₃ requires basic/neutral drying agent CaO (quicklime), whereas acidic/neutral gases like CO₂ or SO₂ use conc. H₂SO₄."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q7",
                    scenario = "Blacksmiths in Katwe blend molten iron with 0.5% carbon to make structural steel and blend copper with tin to cast bronze bearings, noticing both alloys withstand far heavier loads without bending than pure iron or copper.",
                    question = "Using atomic metallic structure, explain why adding small percentages of different-sized atoms makes steel and bronze harder than pure metals:",
                    options = listOf(
                        "Differently sized foreign atoms distort regular layers of metal cations, preventing atomic planes from sliding easily over one another under stress",
                        "Alloying turns metallic bonding into simple covalent gas molecules",
                        "Added carbon destroys all delocalized electrons so electricity stops flowing",
                        "Foreign atoms react with oxygen to form liquid rust inside the alloy"
                    ),
                    correctIndex = 0,
                    explanation = "Pure metals have uniform atom layers that slide easily (malleable/soft); alloying introduces atoms of different radii that key/lock layers against slip."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "chem_s3_t1",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Electrolysis, Electroplating & Redox Reactions",
            competency = "Predict electrode products using selective discharge rules, calculate Faraday mass/charge relationships, write half-equations, and design electroplating cells.",
            textbookSource = "NCDC Chemistry Learner's Book S3 (Ch. 1–2) • Fountain Secondary Chemistry S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Electrolysis Rules, Half-Equations & Industrial Cells",
                    overview = "Electrolysis uses electrical energy to drive non-spontaneous redox decomposition of molten or aqueous electrolytes.",
                    keyPoints = listOf(
                        "Electrodes: ANODE (+) attracts ANIONS -> OXIDATION (loss of electrons, OIL); CATHODE (-) attracts CATIONS -> REDUCTION (gain of electrons, RIG).",
                        "Selective Discharge in Aqueous Solutions: (1) Electrochemical series (lower ion discharges easier: Ag⁺ > Cu²⁺ > H⁺ > Pb²⁺ > Zn²⁺ > Na⁺ > K⁺; at anode: OH⁻ usually discharges giving O₂: 4OH⁻ -> 2H₂O + O₂ + 4e⁻); (2) Concentration effect (concentrated brine Cl⁻ discharges Cl₂ instead of OH⁻!); (3) Active electrodes (Copper anode in CuSO₄(aq) DISSOLVES: Cu -> Cu²⁺ + 2e⁻ instead of making O₂!).",
                        "Electroplating: Make the object to be plated the CATHODE (-), pure plating metal (e.g., Ag or Cu) the ANODE (+), and use a soluble salt of the plating metal as electrolyte.",
                        "Quantitative Electrolysis: Q = I × t (Coulombs); 1 mole of e⁻ = 1 Faraday (96,500 C)."
                    ),
                    workedExample = "Electrolysis of concentrated NaCl(aq) (brine) with inert graphite electrodes:\nCathode: 2H⁺ + 2e⁻ -> H₂(g)\nAnode: 2Cl⁻ -> Cl₂(g) + 2e⁻\nSolution left behind becomes NaOH(aq) (used for soap making!).",
                    ugandaContext = "Refining blister copper from Kilembe Mines to 99.99% pure copper for electrical cables uses active-copper electrolysis; electroplating bicycle parts prevents rust."
                ),
                SummarySection(
                    heading = "Redox Electron Transfer & Oxidation Numbers",
                    overview = "Oxidation and reduction always happen simultaneously (REDOX). Oxidation numbers track electron shifts in both ionic and covalent reactions.",
                    keyPoints = listOf(
                        "OIL RIG: Oxidation Is Loss of electrons (oxidation number INCREASES); Reduction Is Gain of electrons (oxidation number DECREASES).",
                        "Oxidizing agent gets REDUCED (common: KMnO₄ [purple -> colourless], K₂Cr₂O₇ [orange -> green], Cl₂, H₂O₂). Reducing agent gets OXIDIZED (common: Fe²⁺ -> Fe³⁺, KI [colourless -> brown I₂], CO, H₂S).",
                        "Oxidation number rules: Free elements = 0; Group I = +1; Group II = +2; O = -2 (except peroxides -1); H = +1; sum in neutral compound = 0."
                    ),
                    workedExample = "Find oxidation state of Mn in KMnO₄:\n(+1) + Mn + 4(-2) = 0 -> Mn - 7 = 0 -> Mn = +7. When purple MnO₄⁻ turns colourless Mn²⁺, Mn drops from +7 to +2 (reduction!).",
                    ugandaContext = "Breathalyzers detect ethanol vapour using orange potassium dichromate(VI) turning green as Cr(VI) reduces to Cr(III)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Anode vs Cathode", "Positive electrode where oxidation occurs vs negative electrode where reduction occurs during electrolysis."),
                KeyTerm("Selective Discharge", "Preferential reaction of one ion over competing ions based on reactivity series, concentration, and electrode material."),
                KeyTerm("Faraday Constant", "Electric charge carried by 1 mole of electrons (~96,500 C/mol)."),
                KeyTerm("Redox Reaction", "Simultaneous electron loss (oxidation) and electron gain (reduction).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s3_t1_q1",
                    scenario = "A metalworking cooperative in Kampala wants to electroplate iron bicycle handlebars with an even, rust-resistant coat of pure nickel. An apprentice connects the handlebars to the positive terminal of an AC transformer and dips them into hydrochloric acid.",
                    question = "Correct ALL FOUR errors in the apprentice's setup to achieve smooth, firmly bonded nickel plating:",
                    options = listOf(
                        "Increase AC voltage and add NaCl crystals to hydrochloric acid",
                        "Use a steady DC power supply, degrease/sand the iron handlebars and wire them as the CATHODE (-), wire a pure nickel bar as the ANODE (+), and use aqueous nickel(II) sulphate as the electrolyte",
                        "Wire pure nickel as the cathode (-) and iron handlebars as the anode (+)",
                        "Use pure distilled water with carbon electrodes"
                    ),
                    correctIndex = 1,
                    explanation = "Electroplating requires DC current, a clean target metal at the Cathode (-) where Ni²⁺ reduces to metallic Ni, pure Ni at the Anode (+), and aqueous Ni²⁺ salt electrolyte."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q2",
                    scenario = "Two UCE practical groups electrolyze identical blue 1.0 M CuSO₄(aq) solutions using DC current: Group 1 uses inert graphite (carbon) electrodes; Group 2 uses weighed pure copper electrodes.",
                    question = "Compare the anode observation and final blue solution colour in Group 1 vs Group 2:",
                    options = listOf(
                        "Group 1 evolves O₂ bubbles at the anode (4OH⁻ -> 2H₂O + O₂ + 4e⁻) and the blue colour fades as Cu²⁺ depletes; Group 2's copper anode loses mass dissolving as Cu²⁺ (Cu -> Cu²⁺ + 2e⁻), keeping the blue [Cu²⁺] constant",
                        "Group 1 keeps blue colour constant while Group 2 turns colourless",
                        "Both groups evolve hydrogen gas at the anode",
                        "Group 2 precipitates black carbon at the cathode"
                    ),
                    correctIndex = 0,
                    explanation = "Inert anodes oxidize OH⁻ to O₂ while Cu²⁺ deposits at cathode (fading blue); active copper anodes oxidize preferentially to replenish Cu²⁺ at the exact rate it deposits."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q3",
                    scenario = "A Ugandan soap and disinfectant plant electrolyzes concentrated aqueous sodium chloride (brine) using titanium anodes and steel cathodes separated by a porous diaphragm.",
                    question = "Identify the cathodic gas, the anodic gas, and the valuable alkaline chemical remaining in the diaphragm cell liquor:",
                    options = listOf(
                        "Sodium metal at cathode; Oxygen at anode; Hydrochloric acid left",
                        "Chlorine at cathode; Hydrogen at anode; Sodium carbonate left",
                        "Hydrogen gas (2H⁺ + 2e⁻ -> H₂) at cathode; Chlorine gas (2Cl⁻ -> Cl₂ + 2e⁻) at anode; Sodium hydroxide (NaOH) remains in solution",
                        "Oxygen at cathode; Chlorine at anode; pure water left"
                    ),
                    correctIndex = 2,
                    explanation = "H⁺ discharges more easily than Na⁺ giving H₂ at cathode; high [Cl⁻] overrides OH⁻ giving Cl₂ at anode; remaining Na⁺ and OH⁻ form commercial NaOH(aq)."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q4",
                    scenario = "During an electro-refining experiment for Kilembe copper, a steady current of 2.50 A is passed through aqueous copper(II) sulphate for 3,860 seconds (Cu = 64, 1 F = 96,500 C/mol; Cu²⁺ + 2e⁻ -> Cu).",
                    question = "Calculate the total electric charge passed and the exact mass of pure copper deposited on the cathode:",
                    options = listOf(
                        "9,650 C; 6.40 g Cu",
                        "3,860 C; 1.60 g Cu",
                        "9,650 C; 1.28 g Cu",
                        "9,650 C; 3.20 g Cu"
                    ),
                    correctIndex = 3,
                    explanation = "Q = I × t = 2.50 × 3,860 = 9,650 C. Moles e⁻ = 9,650 ÷ 96,500 = 0.10 mol. Since 2 mol e⁻ deposit 1 mol Cu -> moles Cu = 0.05 mol -> Mass = 0.05 × 64 = 3.20 g."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q5",
                    scenario = "An analyst adds acidified purple potassium manganate(VII) (KMnO₄) to borehole water containing pale green iron(II) ions (Fe²⁺). Instantly the purple colour disappears and the solution turns pale yellow-brown.",
                    question = "Write the electron-transfer diagnosis of what got oxidized, what got reduced, and which species acted as the reducing agent:",
                    options = listOf(
                        "Fe²⁺ lost electrons (oxidized to Fe³⁺) acting as the reducing agent; purple MnO₄⁻ (+7) gained electrons and reduced to colourless Mn²⁺ (+2)",
                        "MnO₄⁻ lost electrons (oxidized); Fe²⁺ gained electrons",
                        "Fe²⁺ acted as an oxidizing agent turning water purple",
                        "No redox reaction occurred—acid simply diluted KMnO₄"
                    ),
                    correctIndex = 0,
                    explanation = "OIL RIG: Fe²⁺ -> Fe³⁺ + e⁻ (oxidation, so Fe²⁺ is the reducing agent), reducing purple Mn(+7) in MnO₄⁻ down to nearly colourless Mn²⁺(+2)."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q6",
                    scenario = "Traffic police use an alcohol breathalyzer tube packed with orange potassium dichromate(VI) (K₂Cr₂O₇) acidified with H₂SO₄. When an intoxicated driver exhales ethanol vapour, the crystals turn green (Cr³⁺) as ethanol oxidizes to ethanoic acid.",
                    question = "Calculate the change in oxidation state of Chromium in Cr₂O₇²⁻ -> Cr³⁺ and confirm whether K₂Cr₂O₇ acts as an oxidizing or reducing agent:",
                    options = listOf(
                        "Cr changes from +3 to +6; K₂Cr₂O₇ is a reducing agent",
                        "Cr changes from +6 to +3 (gaining electrons -> reduced); K₂Cr₂O₇ acts as an OXIDIZING agent",
                        "Cr changes from +7 to +2; K₂Cr₂O₇ is a dehydrating agent",
                        "Cr stays +6 unchanged throughout"
                    ),
                    correctIndex = 1,
                    explanation = "In Cr₂O₇²⁻: 2Cr + 7(-2) = -2 -> 2Cr = +12 -> Cr = +6. Dropping from +6 to +3 is reduction, so dichromate(VI) oxidizes ethanol."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q7",
                    scenario = "Two cells run side by side using graphite electrodes: Cell A contains MOLTEN lead(II) bromide (PbBr₂(l)); Cell B contains DILUTE aqueous H₂SO₄.",
                    question = "Predict the visible cathode and anode observations in Cell A vs Cell B:",
                    options = listOf(
                        "Cell A gives H₂ at cathode; Cell B gives silvery Pb at cathode",
                        "Both cells produce bromine vapour at the anode",
                        "Cell A deposits molten grey lead at cathode and reddish-brown bromine vapour at anode; Cell B evolves 2 volumes H₂ at cathode and 1 volume O₂ at anode (electrolysis of water)",
                        "Cell A produces O₂ gas and Cell B produces metallic sulphur"
                    ),
                    correctIndex = 2,
                    explanation = "Molten PbBr₂ has only Pb²⁺ and Br⁻ (yielding Pb + Br₂); dilute H₂SO₄ discharges H⁺ (2H⁺ + 2e⁻ -> H₂) and OH⁻ (4OH⁻ -> 2H₂O + O₂ + 4e⁻) in a 2:1 gas volume ratio."
                )
            )
        ),
        StudyTopic(
            id = "chem_s3_t2",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Reaction Rates, Reversible Equilibria & Thermochemistry",
            competency = "Measure and explain factors affecting reaction rates via collision theory, apply Le Chatelier's Principle to industrial equilibria, and compute enthalpy changes (ΔH).",
            textbookSource = "NCDC Chemistry Learner's Book S3 (Ch. 3–5) • Baroque Secondary Chemistry S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Rates of Reaction & Collision Theory",
                    overview = "Chemical reactions occur only when reactant particles collide with sufficient energy (≥ Activation Energy E_a) and proper orientation.",
                    keyPoints = listOf(
                        "5 Rate Factors: (1) Surface Area (powdered CaCO₃ reacts faster than marble lumps), (2) Concentration (more particles per unit volume -> more frequent collisions), (3) Temperature (higher kinetic energy -> more particles exceed E_a AND collide faster), (4) Catalyst (lowers E_a via alternative pathway without altering ΔH!), (5) Gas Pressure.",
                        "Measuring Rate: Volume of gas syringe vs time; Mass loss on balance as CO₂ escapes; Cross disappearance time (Na₂S₂O₃ + 2HCl -> S↓).",
                        "Graphical clue: Steeper initial gradient = faster rate; final plateau height = total product yield (doubling acid concentration when solid is in excess doubles BOTH initial gradient AND final gas volume!).",
                        "Le Chatelier's Principle (Equilibrium): Shifting temperature, pressure, or concentration causes equilibrium to shift to OPPOSE the imposed change."
                    ),
                    workedExample = "Marble chips (CaCO₃) in excess + 50 cm³ of 1.0 M HCl vs 50 cm³ of 2.0 M HCl:\n2.0 M HCl gives BOTH a steeper curve (twice as fast) AND twice the final volume of CO₂ gas because HCl is the limiting reagent.",
                    ugandaContext = "Keeping milk chilled in solar coolers slows bacterial enzyme reactions, while crushing limestone finely before kilning speeds up cement manufacture."
                ),
                SummarySection(
                    heading = "Exothermic vs Endothermic Reactions & Molar Enthalpy (ΔH)",
                    overview = "Breaking chemical bonds absorbs energy (endothermic), while forming new bonds releases energy (exothermic). Net ΔH determines heating/cooling applications.",
                    keyPoints = listOf(
                        "Exothermic (ΔH negative, heat released to surroundings, thermometer temperature RISES): combustion, neutralization, respiration, adding CaO to water.",
                        "Endothermic (ΔH positive, heat absorbed from surroundings, thermometer temperature DROPS): photosynthesis, thermal decomposition, dissolving NH₄NO₃.",
                        "Calorimetry formula: Heat Q = m × c × ΔT (mass of solution in g × 4.2 J/g K × ΔT). Molar Enthalpy ΔH = ± Q / moles (in kJ/mol).",
                        "Always divide by the LIMITING reactant's moles when calculating molar enthalpy of neutralization or combustion!"
                    ),
                    workedExample = "50 cm³ of 1.0 M HCl + 50 cm³ of 1.0 M NaOH (total 100 g water, c = 4.2 J/g K) rises by ΔT = 6.8 °C:\nQ = 100 × 4.2 × 6.8 = 2,856 J = 2.856 kJ. Moles H₂O formed = 0.05 mol -> ΔH = -2.856 / 0.05 = -57.1 kJ/mol.",
                    ugandaContext = "Calorimetry compares the fuel value (kJ/g) of eucalyptus firewood, briquettes, charcoal, and LPG cooking gas to guide sustainable household energy choices."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Activation Energy (E_a)", "Minimum kinetic energy colliding particles must possess for a reaction to succeed."),
                KeyTerm("Catalyst", "Substance increasing reaction rate by providing an alternative pathway with lower activation energy."),
                KeyTerm("Exothermic (ΔH < 0)", "Reaction releasing heat into surroundings, causing measured temperature to rise."),
                KeyTerm("Le Chatelier's Principle", "A dynamic equilibrium shifts in the direction that counteracts any change in temperature, pressure, or concentration.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s3_t2_q1",
                    scenario = "In a Wakiso biofuel practical, burning 1.15 g of pure ethanol (C₂H₅OH, M_r = 46) heats 250 g of water in an unshielded copper can from 21.0 °C to 46.0 °C (c_water = 4.2 J/g K). The standard textbook value is -1,367 kJ/mol.",
                    question = "Calculate the experimental molar enthalpy of combustion of ethanol AND state the main reason it is less negative than -1,367 kJ/mol:",
                    options = listOf(
                        "ΔH = -525 kJ/mol; water evaporated too slowly",
                        "ΔH = -1,050 kJ/mol (Q = 26.25 kJ for 0.025 mol); heat loss to surrounding air/copper can and incomplete soot combustion make the measured value lower in magnitude",
                        "ΔH = +1,050 kJ/mol; combustion is endothermic",
                        "ΔH = -2,100 kJ/mol; ethanol absorbed heat from the can"
                    ),
                    correctIndex = 1,
                    explanation = "Q = 250 × 4.2 × 25.0 = 26,250 J = 26.25 kJ. Moles ethanol = 1.15/46 = 0.025 mol -> ΔH = -26.25 ÷ 0.025 = -1,050 kJ/mol. Unshielded air heat loss lowers captured Q."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q2",
                    scenario = "Three groups react excess marble chips (CaCO₃) with acid at 25 °C: Run 1 uses 50 cm³ of 1.0 M HCl + large chips; Run 2 uses 50 cm³ of 1.0 M HCl + powdered CaCO₃; Run 3 uses 50 cm³ of 2.0 M HCl + large chips.",
                    question = "Compare BOTH the initial slopes (rates) and the FINAL CO₂ gas plateaus of Run 2 and Run 3 against Run 1:",
                    options = listOf(
                        "Run 2 yields double CO₂ volume; Run 3 finishes slowest",
                        "Run 2 and Run 3 both reach the exact same plateau height as Run 1",
                        "Run 2 rises steeper than Run 1 (powder surface area) yet levels at the SAME CO₂ volume; Run 3 rises steeper AND reaches DOUBLE the final CO₂ volume (twice as many limiting HCl moles)",
                        "Run 1 yields the highest CO₂ volume overall"
                    ),
                    correctIndex = 2,
                    explanation = "Powder speeds rate without changing limiting HCl moles (same yield as Run 1), whereas doubling HCl molarity doubles both collision rate AND total moles of H⁺ limiting reactant (2× CO₂)."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q3",
                    scenario = "A school sports medic dissolves ammonium nitrate crystals (NH₄NO₃) in a sealed water pouch; temperature plunges from 25 °C to 11 °C, creating an instant cold pack for sprained ankles.",
                    question = "Describe the enthalpy change (ΔH sign) and compare bond/lattice energy breaking vs hydration energy release:",
                    options = listOf(
                        "Endothermic (ΔH > 0); energy absorbed to break the NH₄NO₃ ionic lattice exceeds hydration energy released, drawing heat from surrounding water",
                        "Exothermic (ΔH < 0); products have lower enthalpy than reactants",
                        "Activation energy dropped to zero",
                        "Combustion reaction released cold nitrogen"
                    ),
                    correctIndex = 0,
                    explanation = "Temperature drops because endothermic dissolution absorbs more thermal energy separating lattice ions than is released when ions hydrate."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q4",
                    scenario = "In the Contact Process equilibrium 2SO₂(g) + O₂(g) ⇌ 2SO₃(g) (ΔH = -197 kJ/mol, 3 gas moles -> 2 gas moles), an operator raises pressure slightly and cools the catalyst bed from 650 °C down to 450 °C while keeping V₂O₅ catalyst.",
                    question = "Predict how BOTH equilibrium yield of SO₃ and reaction rate respond to cooling from 650 °C -> 450 °C, and explain why V₂O₅ catalyst alone never shifts yield:",
                    options = listOf(
                        "Cooling lowers SO₃ yield; V₂O₅ increases equilibrium % conversion",
                        "Reaction stops at 450 °C; V₂O₅ absorbs SO₂",
                        "Cooling shifts equilibrium left toward SO₂ and raises rate",
                        "Because forward reaction is exothermic, lowering T to 450 °C shifts equilibrium RIGHT (increasing SO₃ yield), while V₂O₅ lowers E_a equally for both forward and reverse reactions to keep rate high without changing equilibrium position"
                    ),
                    correctIndex = 3,
                    explanation = "Exothermic equilibrium shifts toward products when cooled; catalysts speed attainment of equilibrium by lowering E_a equally in both directions without altering equilibrium composition."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q5",
                    scenario = "Inside a poorly ventilated maize-flour mill in Lira, fine suspended flour dust ignites into a violent explosion from a tiny motor spark—even though throwing a lit match onto a solid pile of whole maize grains barely chars them.",
                    question = "Apply collision theory to explain the explosive reaction rate of suspended flour dust:",
                    options = listOf(
                        "Maize flour lowers oxygen gas concentration",
                        "Grinding creates an enormous total surface area mixed intimately with air O₂, causing an extreme frequency of successful collisions and rapid exothermic chain heat buildup",
                        "Dust particles have zero activation energy",
                        "Whole maize grains contain water that creates hydrogen"
                    ),
                    correctIndex = 1,
                    explanation = "Multiplying solid surface area exposes countless fuel particles directly to O₂ simultaneously, multiplying collision frequency explosively."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q6",
                    scenario = "In a calorimetry experiment, 50.0 cm³ of 1.0 M HCl is mixed with 50.0 cm³ of 1.0 M NaOH (100 g solution, c = 4.2 J/g K); temperature rises by 6.8 °C. A second student mixes 100.0 cm³ of 1.0 M HCl with 100.0 cm³ of 1.0 M NaOH (200 g solution).",
                    question = "Calculate Q (kJ) and molar ΔH for Experiment 1, and predict the temperature rise ΔT for Experiment 2:",
                    options = listOf(
                        "Q = 2.856 kJ, ΔH = -57.1 kJ/mol; Experiment 2 gives the SAME ΔT = 6.8 °C because doubling heat released is spread across double the solution mass",
                        "Q = 2.856 kJ, ΔH = -28.6 kJ/mol; Experiment 2 doubles ΔT to 13.6 °C",
                        "Q = 5.712 kJ, ΔH = -114.2 kJ/mol; ΔT drops to 3.4 °C",
                        "Q = 1.428 kJ, ΔH = -57.1 kJ/mol; ΔT = 13.6 °C"
                    ),
                    correctIndex = 0,
                    explanation = "Q = 100 × 4.2 × 6.8 = 2,856 J = 2.856 kJ; 0.050 mol H₂O formed -> ΔH = -2.856/0.050 = -57.1 kJ/mol. Doubling both volumes doubles Q and mass proportionally, leaving ΔT identical!"
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q7",
                    scenario = "On an energy-profile diagram for decomposition of H₂O₂, Pathway X shows Activation Energy E_a = +75 kJ/mol and enthalpy change ΔH = -98 kJ/mol. After adding MnO₂ catalyst (Pathway Y), the peak height drops substantially.",
                    question = "Which values on the reaction profile change vs remain UNCHANGED in Pathway Y?",
                    options = listOf(
                        "Both E_a and ΔH drop by half",
                        "E_a increases while ΔH becomes positive",
                        "Activation energy E_a DECREASES (alternative lower-energy pathway, speeding reaction), while overall ΔH stays strictly UNCHANGED at -98 kJ/mol",
                        "Product energy increases above reactants"
                    ),
                    correctIndex = 2,
                    explanation = "A catalyst lowers the activation barrier E_a without altering the starting energy of reactants or ending energy of products, so ΔH remains identical."
                )
            )
        ),
        StudyTopic(
            id = "chem_s3_t3",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Organic Chemistry: Hydrocarbons, Alcohols & Polymers",
            competency = "Name and draw alkanes, alkenes, alcohols, and carboxylic acids (C1–C4), distinguish saturated vs unsaturated hydrocarbons, and evaluate soap/detergent and polymer sustainability.",
            textbookSource = "NCDC Chemistry Learner's Book S3 (Ch. 6–8) • Fountain Secondary Chemistry S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Homologous Series: Alkanes, Alkenes, Alcohols & Carboxylic Acids",
                    overview = "Organic carbon compounds form families (homologous series) sharing a general formula, functional group, and gradual boiling-point trend.",
                    keyPoints = listOf(
                        "Alkanes (CₙH₂ₙ₊₂, saturated single C–C bonds): Methane, Ethane, Propane, Butane. Undergo combustion and UV-light SUBSTITUTION with Cl₂ (CH₄ + Cl₂ -> CH₃Cl + HCl).",
                        "Alkenes (CₙH₂ₙ, unsaturated C=C double bond): Ethene, Propene, Butene. Undergo ADDITION reactions — DECOLOURIZE reddish-brown Bromine water rapidly (standard test for unsaturation!) and hydrogenate (Ni, 180 °C) to alkanes/margarine.",
                        "Alcohols (CₙH₂ₙ₊₁OH, -OH group): Ethanol produced by glucose fermentation (C₆H₁₂O₆ --(yeast, 30 °C, anaerobic)--> 2C₂H₅OH + 2CO₂) or hydration of ethene (C₂H₄ + H₂O -> C₂H₅OH). Oxidized by KMnO₄/K₂Cr₂O₇ to ethanoic acid.",
                        "Carboxylic Acids (CₙH₂ₙ₊₁COOH) + Alcohol --(conc. H₂SO₄, heat)--> Ester + Water (sweet fruity scent, reversible esterification)."
                    ),
                    workedExample = "Esterification:\nCH₃COOH (Ethanoic acid) + C₂H₅OH (Ethanol) ⇌ CH₃COOC₂H₅ (Ethyl ethanoate) + H₂O (fruity aroma used in flavourings).",
                    ugandaContext = "Uganda's sugar-belt distilleries (Lugazi, Kakira) ferment molasses into ethanol for industrial solvents, bio-fuel blending, and medical sanitizer."
                ),
                SummarySection(
                    heading = "Soaps, Soapless Detergents & Polymers (Plastics)",
                    overview = "Saponification converts vegetable oils into biodegradable soap, while polymerization links thousands of monomers into plastics and fibres.",
                    keyPoints = listOf(
                        "Saponification: Vegetable oil/fat (palm/simsim/sunflower oil) boiled with conc. NaOH -> Soap (Sodium stearate, RCOO⁻Na⁺) + Glycerol; 'salting out' with NaCl precipitates solid soap.",
                        "Soap vs Soapless Detergents: Soap forms scum in hard water (Ca²⁺/Mg²⁺) but is 100% biodegradable; Soapless detergents (e.g., Omo/Nomi alkylbenzenesulphonates) lather even in hard water without scum!",
                        "Addition Polymerization: n(CH₂=CH₂) -> [-CH₂-CH₂-]ₙ (Polyethene — bags/jerrycans); PVC (pipes); Polystyrene. Non-biodegradable -> causes Kampala drainage clogs -> recycle/reuse!",
                        "Condensation Polymerization (eliminates H₂O): Nylon (polyamide), Terylene (polyester), and natural proteins/starch."
                    ),
                    workedExample = "Monomer from polymer: Given repeating unit -[-CH₂-CH(Cl)-]ₙ-, restore the double bond between the two backbone carbons -> CH₂=CHCl (chloroethene / vinyl chloride).",
                    ugandaContext = "Youth enterprises in Uganda manufacture liquid and bar soaps using local sunflower/palm oil and NaOH, while NEMA promotes plastic recycling."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Unsaturated Hydrocarbon", "Hydrocarbon containing at least one C=C double or triple bond (e.g., ethene) that decolourizes bromine water."),
                KeyTerm("Fermentation", "Anaerobic yeast-enzyme conversion of sugars into ethanol and CO₂ at ~30–37 °C."),
                KeyTerm("Saponification", "Alkaline hydrolysis of fats/oils with NaOH or KOH to manufacture soap and glycerol."),
                KeyTerm("Addition Polymerization", "Joining many unsaturated alkene monomers by opening double bonds with no by-product lost.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s3_t3_q1",
                    scenario = "A chemical store in Jinja has two unlabelled gas cylinders: Cylinder 1 holds Ethane (C₂H₆) and Cylinder 2 holds Ethene (C₂H₄). A technician bubbles each gas through reddish-brown bromine water in a dark cupboard.",
                    question = "Identify the expected colour result, the reaction type, and the chemical formula of the organic product formed by Cylinder 2:",
                    options = listOf(
                        "Cylinder 1 decolourizes bromine water rapidly via addition to C₂H₅Br",
                        "Cylinder 2 rapidly turns bromine water colourless by ADDITION across the C=C double bond, forming colourless 1,2-dibromoethane (CH₂Br-CH₂Br)",
                        "Both form white precipitates of carbon",
                        "Cylinder 2 reacts only under bright sunlight via substitution"
                    ),
                    correctIndex = 1,
                    explanation = "Unsaturated alkenes (C=C) undergo rapid addition with Br₂(aq) in the dark to form dibromoethane, turning brown bromine colourless; saturated alkanes require UV light for slow substitution."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q2",
                    scenario = "In a Masaka entrepreneurship lab, S3 students boil 50 cm³ of refined sunflower oil with concentrated NaOH solution for 20 minutes while stirring, then pour the hot paste into saturated NaCl brine and skim off solid soap curds.",
                    question = "Name the chemical reaction, the useful liquid by-product remaining in the brine, and why saturated NaCl was added:",
                    options = listOf(
                        "Esterification; ethanol remains; NaCl cools soap",
                        "Polymerization; water remains; NaCl bleaches oil",
                        "Saponification (alkaline hydrolysis of fat esters); GLYCEROL remains in brine; NaCl ('salting out') reduces soap solubility so solid soap precipitates cleanly",
                        "Dehydration; sulphuric acid remains; NaCl dissolves soap"
                    ),
                    correctIndex = 2,
                    explanation = "Hydrolyzing vegetable triglycerides with NaOH yields sodium stearate soap + glycerol; common salt precipitates soap curds by common-ion effect."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q3",
                    scenario = "At a biofuel pilot near Kakira Sugar Works, Group A ferments molasses with yeast at 32 °C under a water airlock; Group B runs a flask at 85 °C; Group C runs at 32 °C in an open wide beaker exposed to air for two weeks.",
                    question = "Predict what happens in Group B (85 °C) and Group C (open to air for 2 weeks) compared to Group A:",
                    options = listOf(
                        "Group B fails because 85 °C denatures yeast zymase enzymes; Group C turns sour because oxygen allows aerobic bacteria to oxidize ethanol into ethanoic acid (vinegar)",
                        "Group B yields ethanol 3× faster; Group C yields pure methane",
                        "Both Group B and Group C yield pure ethanoic acid immediately",
                        "Airlock stops Group A from producing carbon dioxide"
                    ),
                    correctIndex = 0,
                    explanation = "Yeast fermentation requires ~30–37 °C and anaerobic sealing: >50 °C denatures zymase, and open air lets Acetobacter oxidize ethanol to sour ethanoic acid."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q4",
                    scenario = "Washers in a hard-water zone compare traditional palm-oil bar soap against modern alkylbenzenesulphonate detergent powder. Detergent powder lathers instantly without scum, yet local environmentalists warn against dumping untreated factory waste into swamps.",
                    question = "Contrast soap vs soapless detergent regarding hard-water Ca²⁺/Mg²⁺ ions AND environmental biodegradability:",
                    options = listOf(
                        "Soap forms soluble calcium salts; detergent is 100% made of table salt",
                        "Detergent turns hard water into temporary hardness",
                        "Both soap and detergent form equal insoluble scum",
                        "Soap forms insoluble calcium/magnesium stearate SCUM with Ca²⁺/Mg²⁺ yet is readily biodegradable; soapless detergent stays soluble (no scum, lathers cleanly) though non-biodegradable branched chains can foam and pollute rivers"
                    ),
                    correctIndex = 3,
                    explanation = "Soapless detergents eliminate hard-water scum because their Ca²⁺/Mg²⁺ salts dissolve, whereas traditional soaps biodegrade rapidly without persistent river foam."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q5",
                    scenario = "A Ugandan pipe manufacturer produces polypropylene water fittings whose polymer chain shows the repeating unit -[-CH₂-CH(CH₃)-]ₙ-.",
                    question = "Identify the monomer formula, monomer IUPAC name, and polymerization type:",
                    options = listOf(
                        "CH₃-CH₂-CH₃ (propane); condensation polymerization",
                        "CH₂=CH-CH₃ (propene); addition polymerization",
                        "CH₂=CHCl (chloroethene); addition polymerization",
                        "CH₃COOH (ethanoic acid); saponification"
                    ),
                    correctIndex = 1,
                    explanation = "Restoring the C=C double bond across the two backbone carbons of -CH₂-CH(CH₃)- yields propene (CH₂=CHCH₃) reacting via addition polymerization."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q6",
                    scenario = "A learner warms glacial ethanoic acid (CH₃COOH) with ethanol (C₂H₅OH) and 3 drops of concentrated H₂SO₄ in a boiling-water bath, then pours the mixture into dilute Na₂CO₃ solution—releasing a sweet fruity pineapple/pear scent.",
                    question = "Write the name/formula of the sweet-smelling ester formed, explain why conc. H₂SO₄ was added, and explain why the water bath is essential:",
                    options = listOf(
                        "Ethyl ethanoate (CH₃COOC₂H₅); conc. H₂SO₄ acts as catalyst and dehydrating agent shifting equilibrium right; water bath prevents volatile ethanol vapour catching fire",
                        "Methyl propanoate; H₂SO₄ neutralizes ethanol",
                        "Polyethene; H₂SO₄ freezes the alcohol",
                        "Sodium ethanoate; water bath decomposes ethanoic acid"
                    ),
                    correctIndex = 0,
                    explanation = "CH₃COOH + C₂H₅OH ⇌ CH₃COOC₂H₅ + H₂O. Conc. H₂SO₄ catalyzes esterification and removes H₂O to raise yield; indirect heating prevents ethanol flame hazards."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q7",
                    scenario = "Crude petroleum fractions from the Albertine Graben contain excess heavy hydrocarbons like decane (C₁₀H₂₂), whereas demand for petrol/alkene monomers is much higher. Engineers heat decane vapour over hot broken-pottery (Al₂O₃/SiO₂) catalyst at 500 °C to obtain hexane (C₆H₁₄) plus one alkene gas.",
                    question = "Name this industrial refinery process and balance the hydrocarbon cracking equation:",
                    options = listOf(
                        "Hydrogenation: C₁₀H₂₂ + H₂ -> C₁₁H₂₄",
                        "Fermentation: C₁₀H₂₂ -> 5C₂H₄ + H₂",
                        "Catalytic cracking: C₁₀H₂₂ -> C₆H₁₄ + 2C₂H₄ (or C₄H₈)",
                        "Saponification: C₁₀H₂₂ + NaOH -> C₁₀H₂₁ONa"
                    ),
                    correctIndex = 2,
                    explanation = "Catalytic cracking breaks large less-useful alkanes into smaller high-demand alkanes (fuel) and unsaturated alkenes (C₂H₄ for plastics), balancing 10 C and 22 H atoms."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "chem_s4_t1",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Qualitative Analysis: Identifying Cations, Anions & Gases",
            competency = "Systematically identify unknown inorganic salts using flame tests, NaOH(aq) / NH₃(aq) cation precipitates, anion reagents, and standard gas tests for UNEB UCE practicals.",
            textbookSource = "NCDC Chemistry Learner's Book S4 (Ch. 1–2) • UNEB UCE Qualitative Analysis Guide",
            summarySections = listOf(
                SummarySection(
                    heading = "Cation Tests with NaOH(aq) and NH₃(aq)",
                    overview = "Qualitative analysis is tested directly in UNEB Chemistry practicals. Observing precipitate colour AND solubility in excess NaOH(aq) vs excess NH₃(aq) distinguishes every UCE cation.",
                    keyPoints = listOf(
                        "Cu²⁺ (Blue solution): Blue ppt with NaOH (insoluble in excess); Blue ppt with NH₃ -> dissolves in excess to DEEP BLUE solution!",
                        "Fe²⁺ (Pale green): Dirty green ppt with both NaOH and NH₃ (insoluble in excess; turns brown on standing in air).",
                        "Fe³⁺ (Yellow/brown): Reddish-brown ppt with both NaOH and NH₃ (insoluble in excess).",
                        "Ca²⁺: White ppt with NaOH (insoluble in excess), NO ppt with NH₃(aq). Mg²⁺: White ppt with both NaOH and NH₃ (insoluble in excess).",
                        "Amphoteric white ppts (Zn²⁺, Pb²⁺, Al³⁺): ALL THREE dissolve in EXCESS NaOH(aq) forming colourless solutions! Distinguish using NH₃(aq): ONLY Zn²⁺ dissolves in excess NH₃(aq); Pb²⁺ vs Al³⁺ -> add KI(aq) or dilute HCl/H₂SO₄ (Pb²⁺ gives bright YELLOW PbI₂ or white PbCl₂/PbSO₄; Al³⁺ gives no ppt!).",
                        "NH₄⁺: Warm with NaOH(aq) -> NO ppt, evolves pungent NH₃ gas turning damp red litmus BLUE."
                    ),
                    workedExample = "Unknown Salt S gives a white ppt soluble in excess NaOH(aq), white ppt INSOLUBLE in excess NH₃(aq), and a bright yellow ppt with KI(aq):\nWhite ppt soluble in excess NaOH -> Zn²⁺/Pb²⁺/Al³⁺.\nInsoluble in excess NH₃ -> Pb²⁺ or Al³⁺.\nYellow ppt with KI(aq) -> Confirms Pb²⁺ (PbI₂)!",
                    ugandaContext = "District water quality and soil laboratories use rapid ion reagent tests to screen for heavy-metal Pb²⁺ contamination or iron content in borehole supplies."
                ),
                SummarySection(
                    heading = "Anion & Gas Identification Tests",
                    overview = "Acidifying first eliminates interfering carbonate/sulphite ions before precipitating halides or sulphates.",
                    keyPoints = listOf(
                        "CO₃²⁻ / HCO₃⁻: Add dilute acid -> effervescence of CO₂ turning limewater milky.",
                        "SO₄²⁻: Acidify with dilute HNO₃ (or HCl) + Ba(NO₃)₂(aq) / BaCl₂(aq) -> thick WHITE ppt of BaSO₄ (insoluble in excess acid). (Note: SO₃²⁻ gives white ppt that DISSOLVES in dilute acid + evolves SO₂!).",
                        "Cl⁻: Acidify with dilute HNO₃ + AgNO₃(aq) -> WHITE curdy ppt (AgCl) that dissolves in NH₃(aq) and turns violet-grey in sunlight. (Br⁻ -> cream ppt; I⁻ -> yellow ppt).",
                        "NO₃⁻ (Brown Ring Test / Devarda's test): Add freshly prepared FeSO₄(aq) then slant tube and pour conc. H₂SO₄ slowly down the side -> BROWN RING at junction (or warm with Al/NaOH -> NH₃ gas)."
                    ),
                    workedExample = "Why acidify with dilute HNO₃ before adding AgNO₃ for Cl⁻ test? To destroy any CO₃²⁻ ions present, which would otherwise form a false white Ag₂CO₃ precipitate!",
                    ugandaContext = "Environmental chemists verify chloride and sulphate safety limits in bottled water plants across Kampala and Mukono using AgNO₃ and BaCl₂ tests."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Amphoteric Hydroxide", "Metal hydroxide (Zn(OH)₂, Pb(OH)₂, Al(OH)₃) that reacts with both acids and excess strong alkalis (NaOH)."),
                KeyTerm("Confirmatory Test", "Specific reagent reaction (e.g., KI for Pb²⁺, BaCl₂+HNO₃ for SO₄²⁻) proving a single ion uniquely."),
                KeyTerm("Deep Blue Complex", "Characteristic tetraamminecopper(II) solution formed when Cu(OH)₂ dissolves in excess aqueous ammonia."),
                KeyTerm("Effervescence", "Rapid bubbling of gas (e.g., CO₂ or H₂) from a liquid during reaction.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s4_t1_q1",
                    scenario = "In a UCE qualitative practical, Salt X dissolves in water to give a pale blue solution. Adding aqueous NH₃ dropwise gives a pale blue precipitate that dissolves in excess NH₃(aq) to form a deep royal-blue solution. Acidifying X with dilute HNO₃ and adding Ba(NO₃)₂(aq) gives a thick white precipitate.",
                    question = "Identify BOTH the cation and anion in Salt X and explain the chemical nature of the deep blue solution:",
                    options = listOf(
                        "Fe²⁺ and Cl⁻; green complex",
                        "Cu²⁺ and SO₄²⁻; excess ammonia forms the soluble deep-blue tetraamminecopper(II) complex ion [Cu(NH₃)₄]²⁺, while Ba²⁺ precipitates insoluble BaSO₄",
                        "Zn²⁺ and CO₃²⁻; zincate ion",
                        "Pb²⁺ and NO₃⁻; barium carbonate"
                    ),
                    correctIndex = 1,
                    explanation = "Blue ppt soluble in excess NH₃ forming royal blue confirms Cu²⁺; white ppt with Ba(NO₃)₂ after HNO₃ acidification confirms SO₄²⁻."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q2",
                    scenario = "Three unlabelled colourless test solutions (P, Q, R) each contain one cation from {Zn²⁺, Pb²⁺, Al³⁺}. All three give white precipitates with NaOH(aq) that dissolve completely in excess NaOH(aq). With excess NH₃(aq), only Solution P dissolves; adding KI(aq) turns Solution Q bright yellow while Solution R stays colourless.",
                    question = "Identify the cations in P, Q, and R cleanly:",
                    options = listOf(
                        "P = Pb²⁺, Q = Al³⁺, R = Zn²⁺",
                        "P = Al³⁺, Q = Zn²⁺, R = Pb²⁺",
                        "P = Zn²⁺ (soluble in excess NH₃), Q = Pb²⁺ (yellow PbI₂ ppt with KI), R = Al³⁺ (insoluble in excess NH₃ and no yellow ppt with KI)",
                        "P = Ca²⁺, Q = Mg²⁺, R = NH₄⁺"
                    ),
                    correctIndex = 2,
                    explanation = "All three hydroxides are amphoteric (soluble in excess NaOH), ONLY Zn(OH)₂ dissolves in excess NH₃, and KI precipitates yellow PbI₂ uniquely for Pb²⁺."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q3",
                    scenario = "While testing two clear industrial brines (Sample 1 and Sample 2) for halide ions, a student omits dilute HNO₃ before adding AgNO₃(aq) and gets a white precipitate in Sample 1 (which actually contains CO₃²⁻). Sample 2 acidified with HNO₃ gives a white curdy AgNO₃ precipitate that dissolves in NH₃(aq) and darkens grey-violet in sunlight.",
                    question = "Explain BOTH why omitting HNO₃ caused a false positive in Sample 1 and which ion is confirmed in Sample 2:",
                    options = listOf(
                        "Without HNO₃, carbonate forms false white Ag₂CO₃; in Sample 2, HNO₃ destroys carbonates so soluble AgCl dissolving in NH₃(aq) confirms Chloride (Cl⁻)",
                        "HNO₃ precipitates silver carbonate directly; Sample 2 has I⁻",
                        "Sample 2 contains SO₄²⁻ because Ag₂SO₄ turns violet",
                        "Chloride precipitates only in alkaline solution"
                    ),
                    correctIndex = 0,
                    explanation = "Acidifying with HNO₃ eliminates CO₃²⁻/SO₃²⁻ interference; white AgCl dissolves in NH₃(aq) (unlike yellow AgI, which is insoluble in NH₃)."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q4",
                    scenario = "Warming crystalline fertilizer W with NaOH(aq) produces NO precipitate, yet releases a sharp pungent gas that turns damp red litmus blue and forms dense white fumes with an HCl-dipped glass rod. A separate soil wash S gives a dirty-green precipitate with NaOH(aq) that slowly turns reddish-brown on standing in air.",
                    question = "Identify the cation in W and the two oxidation states of iron observed in S:",
                    options = listOf(
                        "W = Ca²⁺; S = Cu²⁺ oxidizing to Zn²⁺",
                        "W = Na⁺; S = Fe³⁺ reducing to Fe²⁺",
                        "W = Mg²⁺; S = Pb²⁺ turning brown",
                        "W = Ammonium (NH₄⁺ -> NH₃ gas + NH₄Cl white fumes); S = Fe²⁺ (dirty green Fe(OH)₂) oxidizing in air to reddish-brown Fe³⁺ (Fe(OH)₃)"
                    ),
                    correctIndex = 3,
                    explanation = "Pungent alkaline NH₃ on warming with NaOH confirms NH₄⁺; dirty-green Fe(OH)₂ oxidizes at the surface on exposure to atmospheric O₂ into brown Fe(OH)₃."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q5",
                    scenario = "To test an unknown liquid for Nitrate (NO₃⁻), a learner adds freshly prepared FeSO₄(aq), tilts the test tube, and slowly trickles concentrated H₂SO₄ down the glass wall—producing a dark brown ring at the liquid interface. Heating another portion with NaOH + aluminium foil also yields alkaline NH₃ gas.",
                    question = "Why MUST the FeSO₄ be freshly prepared, and why is conc. H₂SO₄ poured carefully down the tilted tube wall?",
                    options = listOf(
                        "Old FeSO₄ evaporates completely; H₂SO₄ freezes the tube",
                        "Old FeSO₄ oxidizes to Fe³⁺ in air (preventing [Fe(H₂O)₅NO]²⁺ formation); pouring dense conc. H₂SO₄ gently down the wall minimizes turbulent mixing/splashing so a sharp unmixed brown-ring boundary forms safely",
                        "H₂SO₄ must react with glass first to release NO₃⁻",
                        "Aluminium foil turns brown in cold water"
                    ),
                    correctIndex = 1,
                    explanation = "Fe²⁺ slowly air-oxidizes to Fe³⁺ on storage, ruining the Brown Ring complex; dense conc. H₂SO₄ settles cleanly as a lower layer when poured slowly along the tilted wall."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q6",
                    scenario = "Two white sodium salts (T and U) are tested: both give a thick white precipitate upon adding BaCl₂(aq). However, when dilute HCl is subsequently poured into each tube, Tube T's precipitate dissolves completely with a choking gas that turns orange K₂Cr₂O₇ paper green, whereas Tube U's white precipitate remains completely insoluble.",
                    question = "Identify the anions in T and U accurately:",
                    options = listOf(
                        "T = Sulphate (SO₄²⁻); U = Chloride (Cl⁻)",
                        "T = Carbonate (CO₃²⁻); U = Nitrate (NO₃⁻)",
                        "T = Sulphite (SO₃²⁻, giving soluble salt + reducing SO₂ gas); U = Sulphate (SO₄²⁻, insoluble BaSO₄ in acid)",
                        "Both T and U are Bromides"
                    ),
                    correctIndex = 2,
                    explanation = "BaSO₃ dissolves in dilute HCl evolving reducing SO₂ gas (turns K₂Cr₂O₇ orange->green), whereas BaSO₄ is completely insoluble in dilute HCl/HNO₃."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q7",
                    scenario = "An unknown pale-green crystalline solid Q is heated strongly in a dry ignition tube: water vapour condenses near the cool mouth, a reddish-brown Fe₂O₃ residue remains, and acidic choking fumes turn wet blue litmus red and orange K₂Cr₂O₇ paper green. Aqueous Q gives a dirty-green precipitate insoluble in excess NaOH.",
                    question = "Deduce the full chemical identity of hydrated salt Q:",
                    options = listOf(
                        "Hydrated Iron(II) sulphate (FeSO₄·7H₂O)",
                        "Hydrated Copper(II) nitrate (Cu(NO₃)₂·3H₂O)",
                        "Anhydrous Zinc chloride (ZnCl₂)",
                        "Ammonium carbonate ((NH₄)₂CO₃)"
                    ),
                    correctIndex = 0,
                    explanation = "Water droplets = water of crystallization; dirty-green ppt = Fe²⁺; choking reducing SO₂ gas + Fe₂O₃ residue = thermal decomposition of FeSO₄·7H₂O."
                )
            )
        ),
        StudyTopic(
            id = "chem_s4_t2",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Industrial Electrochemistry, Nuclear & Environmental Chemistry",
            competency = "Evaluate industrial chemical production in Uganda (cement, lime, biogas, water, chlorine), assess pollutant chemistry, and apply green chemistry principles.",
            textbookSource = "NCDC Chemistry Learner's Book S4 (Ch. 3–5) • Baroque Secondary Chemistry S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Uganda's Chemical Industries: Cement, Lime, Soap & Biogas",
                    overview = "Chemistry drives Ugandan manufacturing—converting limestone, biomass waste, salt brine, and phosphates into essential construction and household products.",
                    keyPoints = listOf(
                        "Cement Production (Hima/Tororo): Limestone (CaCO₃) + Clay/Shale (silicates/aluminates) roasted in rotary kiln at ~1,450 °C -> Clinker (calcium silicates/aluminates), ground with ~3% Gypsum (CaSO₄·2H₂O) to control setting speed!",
                        "Lime Cycle: CaCO₃ (limestone) --(heat)--> CaO (quicklime) + CO₂; CaO + H₂O -> Ca(OH)₂ (slaked lime, exothermic!); Ca(OH)₂ + CO₂ -> CaCO₃ + H₂O.",
                        "Biogas Digester: Anaerobic bacterial breakdown of cow dung/organic waste in airtight tank -> ~60% Methane (CH₄) + ~35% CO₂ -> clean cooking fuel + nutrient-rich bioslurry fertilizer.",
                        "Chlor-alkali & Sodium Carbonate (Solvay/Lake Magadi-style extraction): Brine + NH₃ + CO₂ -> NaHCO₃↓ -> 2NaHCO₃ --(heat)--> Na₂CO₃ + H₂O + CO₂."
                    ),
                    workedExample = "Why add Gypsum (CaSO₄·2H₂O) when grinding hot cement clinker? Without gypsum, cement sets instantaneously upon touching water ('flash set'), making concrete pouring impossible.",
                    ugandaContext = "Tororo Cement, Hima Cement, and school biogas plants at rural boarding schools convert local limestone and kitchen/farm waste into vital infrastructure and clean energy."
                ),
                SummarySection(
                    heading = "Environmental Chemistry, Eutrophication & Green Chemistry",
                    overview = "Evaluating industrial processes requires balancing economic output against air, water, and soil pollution controls.",
                    keyPoints = listOf(
                        "Eutrophication: Excess NO₃⁻ and PO₄³⁻ from fertilizers/sewage wash into lakes -> rapid algal bloom blocks sunlight -> aquatic plants die -> aerobic bacteria decompose dead algae, depleting dissolved O₂ -> fish suffocate!",
                        "Greenhouse Gases (CO₂, CH₄, N₂O): trap outgoing infrared radiation; mitigated by afforestation, solar/hydro energy, and biogas capture.",
                        "Catalytic Converters in car exhausts: 2CO + 2NO --(Pt/Pd/Rh)--> 2CO₂ + N₂ (converts toxic CO & NO into harmless CO₂ and N₂).",
                        "12 Principles of Green Chemistry: Atom economy, non-toxic solvents, catalytic efficiency, energy conservation, and biodegradable products."
                    ),
                    workedExample = "Sewage & fertilizer impact chain in Lake Victoria bays: High N/P -> Algal bloom -> Sunlight blocked -> Decay by aerobic bacteria -> Dissolved Oxygen crash (anoxia) -> Fish kills.",
                    ugandaContext = "Protecting Lake Victoria's Murchison Bay from industrial effluent and wetland encroachment preserves clean drinking water for Kampala."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Eutrophication", "Nutrient enrichment (NO₃⁻/PO₄³⁻) of water bodies triggering algal blooms, oxygen depletion, and aquatic death."),
                KeyTerm("Gypsum", "Hydrated calcium sulphate added to cement clinker to slow down setting time."),
                KeyTerm("Biogas", "Renewable fuel mixture (~60% CH₄) produced by anaerobic fermentation of animal/food waste."),
                KeyTerm("Catalytic Converter", "Exhaust device converting toxic CO and NOₓ into harmless CO₂ and N₂ over Pt/Rh catalysts.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s4_t2_q1",
                    scenario = "After heavy storms wash NPK fertilizers and untreated dairy effluent into a shallow Lake Victoria bay near Entebbe, thick green algal mats blanket the surface. Ten days later, the algae die off and hundreds of Nile tilapia float dead along the shoreline.",
                    question = "Trace the exact step-by-step biochemical eutrophication chain linking fertilizer runoff to fish death:",
                    options = listOf(
                        "Potassium ions froze the fish gills immediately",
                        "Algae released toxic chlorine gas into the bay",
                        "Excess NO₃⁻/PO₄³⁻ triggered rapid algal bloom blocking sunlight to submerged weeds -> dead algae/plants decomposed via aerobic bacteria -> surging BOD depleted dissolved O₂ (anoxia), suffocating fish",
                        "Fertilizers lowered water temperature below 0 °C"
                    ),
                    correctIndex = 2,
                    explanation = "Algal overgrowth shuts out light; aerobic bacterial decay consumes dissolved O₂ rapidly (high Biological Oxygen Demand), causing fish hypoxia/death."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q2",
                    scenario = "A rural boarding school builds a 30 m³ underground biogas dome fed with cow dung and food peelings. However, during Week 1 a builder leaves the slurry inlet unsealed to air and mixes acidic citrus waste heavily, so no flammable gas lights the kitchen stove.",
                    question = "Identify the TWO chemical/microbial failures stopping methane (CH₄) production and explain how the leftover digestate still benefits the school farm:",
                    options = listOf(
                        "Methanogens need sunlight and strong acid to produce CO₂",
                        "Methanogenic bacteria require STRICTLY ANAEROBIC conditions (oxygen kills/halts methane generation) and near-neutral pH (~6.5–7.5); once sealed and neutralized, it produces ~60% CH₄ fuel plus odourless nutrient-rich bioslurry fertilizer",
                        "Cow dung produces pure hydrogen gas only above 500 °C",
                        "Bioslurry acts as toxic herbicide killing all maize"
                    ),
                    correctIndex = 1,
                    explanation = "Methanogenesis is an anaerobic process (~pH 7, 30–37 °C); air leakage or excessive acidity inhibits methanogens. Anaerobic slurry retains N/P/K nutrients safely."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q3",
                    scenario = "At Hima and Tororo Cement plants, limestone (CaCO₃) and clay (aluminosilicates) are roasted at 1,450 °C in a rotary kiln to form dark clinker nodules, which are then ground into grey powder together with ~3% gypsum (CaSO₄·2H₂O).",
                    question = "Explain the chemical purpose of roasting limestone + clay AND what construction disaster occurs if the 3% gypsum additive is omitted:",
                    options = listOf(
                        "Kiln heat decomposes CaCO₃ -> CaO + CO₂ and fuses CaO with clay silicates/aluminates into hydraulic clinker; omitting gypsum causes instantaneous 'flash set' on adding water, ruining mixing and pouring",
                        "Gypsum makes concrete explode when exposed to oxygen",
                        "Limestone is added only for white colour while gypsum provides nitrogen",
                        "Without gypsum, cement never hardens even after 10 years"
                    ),
                    correctIndex = 0,
                    explanation = "Gypsum retards rapid hydration of tricalcium aluminate in clinker, giving masons practical working time before concrete hardens."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q4",
                    scenario = "A mechanic services a Kampala delivery van fitted with a platinum-rhodium honeycomb catalytic converter (2CO + 2NO -> 2CO₂ + N₂). Later, the driver fills the tank with cheap smuggled leaded petrol, and emissions testing shows deadly CO and NOx levels skyrocket.",
                    question = "Identify the catalyst's redox job AND explain chemically why leaded fuel destroyed the converter:",
                    options = listOf(
                        "The converter converts CO₂ + N₂ back into petrol",
                        "Lead improves platinum surface area by reacting with CO₂",
                        "Platinum reduces CO₂ into methane",
                        "The converter oxidizes toxic CO to CO₂ while reducing NO to harmless N₂; lead deposits permanently coat/poison the active Pt/Rh catalytic sites so pollutant gases pass out unreacted"
                    ),
                    correctIndex = 3,
                    explanation = "Heavy metals like lead bind irreversibly to active sites on Pt/Pd/Rh catalysts ('catalyst poisoning'), disabling emission cleanup."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q5",
                    scenario = "A mason mixes white quicklime (CaO) with water—the pit steams intensely—then blends the resulting paste with sand as mortar between bricks. Over weeks exposed to air, the soft mortar sets rock-hard.",
                    question = "Trace BOTH balanced equations across the Lime Cycle explaining the steaming pit and the gradual air-hardening of mortar:",
                    options = listOf(
                        "CaCO₃ -> CaO + CO₂ (pit); CaO + N₂ -> CaN (wall)",
                        "Slaking: CaO(s) + H₂O(l) -> Ca(OH)₂(s) (strongly exothermic); Hardening: Ca(OH)₂ + CO₂(air) -> CaCO₃(s) + H₂O (re-forms hard limestone binder)",
                        "CaO + H₂O -> Ca + H₂O₂ (pit); Ca + O₂ -> CaO",
                        "Ca(OH)₂ + O₂ -> CaSO₄ (wall)"
                    ),
                    correctIndex = 1,
                    explanation = "Exothermic slaking yields Ca(OH)₂, which slowly absorbs atmospheric CO₂ to crystallize back into hard interlocking CaCO₃."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q6",
                    scenario = "An industrial glass and soap plant examines the Solvay Process converting cheap limestone (CaCO₃) and brine (NaCl) into washing soda (Na₂CO₃) using recycled ammonia (NH₃) and CO₂.",
                    question = "Why is Solvay manufacturing more sustainable than open-waste processes, and which single by-product cannot be recycled inside the main loop?",
                    options = listOf(
                        "NH₃ and part of CO₂ are continuously recovered and recycled; only aqueous Calcium chloride (CaCl₂) exits as a major by-product (used in road de-icing/desiccants)",
                        "NaCl is vented into the air as chlorine gas",
                        "Ammonia is burned to heat the ocean",
                        "Limestone is discarded unheated"
                    ),
                    correctIndex = 0,
                    explanation = "NH₄Cl + Ca(OH)₂ regenerates NH₃ gas, and 2NaHCO₃ -> Na₂CO₃ + H₂O + CO₂ recycles half the CO₂, leaving CaCl₂ as the primary net waste/by-product."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q7",
                    scenario = "Two Kampala packaging firms pitch alternatives for takeaway food boxes: Firm A uses expanded polystyrene/polyethene disposed by open burning; Firm B manufactures biodegradable cassava-starch trays.",
                    question = "Using Green Chemistry principles, evaluate why Firm B's process outperforms Firm A's open burning:",
                    options = listOf(
                        "Open burning of PVC/polystyrene produces pure oxygen gas",
                        "Polystyrene dissolves instantly in cold Lake Victoria rainwater",
                        "Open plastic burning emits toxic dioxins, soot, and fossil CO₂, whereas cassava starch uses renewable agricultural feedstock and microbially biodegrades safely without persistent microplastics",
                        "Cassava trays have zero carbon atoms"
                    ),
                    correctIndex = 2,
                    explanation = "Green Chemistry favours renewable feedstocks and benign biodegradation over persistent petroleum plastics and toxic combustion fumes."
                )
            )
        ),
        StudyTopic(
            id = "chem_s4_t3",
            subjectId = "chemistry",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Volumetric Analysis & UCE Competency Chemistry Synthesis",
            competency = "Solve multi-step UCE volumetric titration calculations (back titration, percentage purity, water of crystallization) and design scenario-based chemical investigations.",
            textbookSource = "NCDC Chemistry Learner's Book S4 (Ch. 6) • UNEB UCE Competency Chemistry",
            summarySections = listOf(
                SummarySection(
                    heading = "Advanced Titration Calculations: % Purity & Water of Crystallization",
                    overview = "UCE Chemistry Paper 1 & 2 scenario questions connect titration burette readings to real product quality (% purity of limestone/bleach, x in Na₂CO₃·xH₂O).",
                    keyPoints = listOf(
                        "Percentage Purity = (Mass of pure reacting substance from titration ÷ Total impure sample mass) × 100%.",
                        "Water of Crystallization (finding x in Salt·xH₂O): Find molarity from titration -> calculate Molar Mass of hydrated salt (Mass in g/dm³ ÷ Molarity) -> subtract anhydrous M_r -> divide remaining mass by 18 (M_r of H₂O) = x!",
                        "Burette reading rules: Record to 2 decimal places ending in .00 or .05 (e.g., 24.50 cm³); average ONLY concordant titres differing by ≤ 0.20 cm³ (ignore rough titre!).",
                        "Indicator choice: Strong acid + Weak base (e.g., HCl + Na₂CO₃) -> Methyl Orange (sharp colour change in acidic pH 3–4); Weak acid + Strong base (CH₃COOH + NaOH) -> Phenolphthalein."
                    ),
                    workedExample = "28.6 g of hydrated washing soda Na₂CO₃·xH₂O is dissolved in 1.0 dm³. 25.0 cm³ neutralizes 25.0 cm³ of 0.20 M HCl (ratio 1:2):\nMoles HCl = 0.20 × 0.025 = 0.005 -> Moles Na₂CO₃ in 25 cm³ = 0.0025 -> Molarity = 0.0025/0.025 = 0.10 M.\nM_r(hydrated) = 28.6 / 0.10 = 286 g/mol. Anhydrous Na₂CO₃ = 106 -> 18x = 286 - 106 = 180 -> x = 10 (Na₂CO₃·10H₂O).",
                    ugandaContext = "UNBS chemists verify active ingredient purity in agricultural lime, commercial vinegar, and household bleach using concordant titrations."
                ),
                SummarySection(
                    heading = "Solving UNEB UCE Scenario Chemistry Problems",
                    overview = "UNEB competency items ask candidates to advise a farmer, manufacturer, or hospital team by selecting chemical processes, writing equations, and weighing environmental trade-offs.",
                    keyPoints = listOf(
                        "Structure every UCE scenario response around: (1) Chemical identity/principle, (2) Balanced equation or observable colour/gas change, (3) Practical step-by-step action, (4) Environmental/safety mitigation.",
                        "Always state exact reagent names and observations—never write vague phrases like 'add chemical and it changes colour'!",
                        "Double-check stoichiometry ratios (1:1 vs 1:2 vs 2:3) and convert all cm³ volumes to dm³ (÷ 1,000) before multiplying by molarity."
                    ),
                    workedExample = "Burette titres: Rough 25.10, Run 1 = 24.40, Run 2 = 24.50, Run 3 = 24.45 cm³ -> Concordant runs are 1, 2, 3 (within 0.10 cm³) -> Average = (24.40 + 24.50 + 24.45)/3 = 24.45 cm³.",
                    ugandaContext = "Integrating stoichiometry, qualitative analysis, and environmental chemistry prepares S4 candidates to excel in both written UCE scenarios and practical laboratory exams."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Concordant Titres", "Repeat titration volumes agreeing within ±0.20 cm³, averaged for high accuracy."),
                KeyTerm("Water of Crystallization", "Fixed number of water molecules bound inside a salt's crystal lattice (e.g., CuSO₄·5H₂O)."),
                KeyTerm("Percentage Purity", "(Pure substance mass ÷ Impure sample mass) × 100%."),
                KeyTerm("Methyl Orange", "Acid-base indicator suited to carbonate/strong-acid titrations (yellow in alkali, orange at endpoint, red in acid).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "chem_s4_t3_q1",
                    scenario = "A UNBS analyst dissolves 12.6 g of hydrated ethanedioic (oxalic) acid crystals (H₂C₂O₄·xH₂O, anhydrous M_r = 90) in distilled water and makes the volume up to 1.00 dm³. In concordant titrations, 25.0 cm³ of this acid neutralizes 25.0 cm³ of 0.20 M NaOH (H₂C₂O₄ + 2NaOH -> Na₂C₂O₄ + 2H₂O; H=1, O=16).",
                    question = "Determine the molarity of the acid and calculate the value of x (water of crystallization):",
                    options = listOf(
                        "0.20 M; x = 1",
                        "0.10 M; x = 2 (H₂C₂O₄·2H₂O)",
                        "0.10 M; x = 5",
                        "0.40 M; x = 7"
                    ),
                    correctIndex = 1,
                    explanation = "Moles NaOH = 0.20 × 0.025 = 0.0050 mol -> Moles acid (1:2) = 0.0025 mol -> Acid molarity = 0.0025/0.025 = 0.10 M. M_r(hydrated) = 12.6 / 0.10 = 126. Water = 126 − 90 = 36 -> x = 36/18 = 2."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q2",
                    scenario = "During a UCE Chemistry practical, a candidate records burette readings of HCl titrated against 25.0 cm³ of NaOH: Rough = 23.30 cm³; Titre 1 = 22.40 cm³; Titre 2 = 22.50 cm³; Titre 3 = 22.45 cm³. A friend insists on averaging all four values to avoid wasting data.",
                    question = "State the correct concordancy rule and calculate the true mean titre:",
                    options = listOf(
                        "Average all four values -> 22.66 cm³",
                        "Keep only the lowest titre -> 22.40 cm³",
                        "Exclude the Rough estimate and average ONLY concordant titres agreeing within ±0.20 cm³ (Titres 1, 2, 3) -> 22.45 cm³",
                        "Average Rough and Titre 2 -> 22.90 cm³"
                    ),
                    correctIndex = 2,
                    explanation = "The rough titre intentionally overshoots to locate the endpoint region; Titres 1, 2, and 3 fall within 0.10 cm³, averaging (22.40 + 22.50 + 22.45)/3 = 22.45 cm³."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q3",
                    scenario = "To find the % purity of Tororo limestone (impure CaCO₃, M_r = 100), a chemist adds 4.00 g of crushed rock to an excess 100.0 cm³ of 1.00 M HCl (0.100 mol). After fizzing stops, back-titration shows the leftover unreacted HCl needs 40.0 cm³ of 1.00 M NaOH (0.040 mol) to neutralize.",
                    question = "Calculate the moles of HCl consumed by CaCO₃ and the percentage purity of CaCO₃ in the rock:",
                    options = listOf(
                        "0.040 mol HCl; 50.0% pure",
                        "0.060 mol HCl; 100% pure",
                        "0.030 mol HCl; 60.0% pure",
                        "0.060 mol HCl reacted -> 0.030 mol CaCO₃ (3.00 g) -> 75.0% purity"
                    ),
                    correctIndex = 3,
                    explanation = "Total HCl = 0.100 mol; Excess HCl = 0.040 mol -> HCl reacted with CaCO₃ = 0.060 mol. By CaCO₃ + 2HCl ratio (1:2), moles CaCO₃ = 0.030 mol -> 3.00 g -> (3.00/4.00)×100% = 75.0%."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q4",
                    scenario = "A lab technician prepares two titrations: Titration A uses strong HCl(aq) against weak Na₂CO₃(aq); Titration B uses weak vinegar ethanoic acid CH₃COOH(aq) against strong NaOH(aq). Both Methyl Orange (changes pH 3.1–4.4) and Phenolphthalein (changes pH 8.3–10.0) are available.",
                    question = "Select the scientifically accurate indicator for Titration A and Titration B respectively:",
                    options = listOf(
                        "Titration A -> Methyl Orange (endpoint lies acidic near pH 3.5–4.5 due to dissolved CO₂); Titration B -> Phenolphthalein (weak acid + strong base equivalence point is alkaline ~pH 8.8)",
                        "Titration A -> Phenolphthalein; Titration B -> Methyl Orange",
                        "Use Universal Indicator paper for both",
                        "Methyl Orange works sharply for all weak acid + strong alkali titrations"
                    ),
                    correctIndex = 0,
                    explanation = "Match the indicator's pH transition zone to the equivalence-point pH: acidic endpoint (strong acid + carbonate) requires Methyl Orange; alkaline endpoint (weak acid + strong alkali) requires Phenolphthalein."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q5",
                    scenario = "A small enterprise near a Wakiso swamp proposes making CuSO₄ crystals by boiling scrap copper wires directly in dilute sulphuric acid and pouring blue-green copper wash water straight into the swamp.",
                    question = "Explain BOTH why direct reaction fails chemically AND how to fix both synthesis and effluent disposal:",
                    options = listOf(
                        "Copper reacts explosively with cold dilute H₂SO₄ -> use concentrated HCl instead",
                        "Copper sits below Hydrogen in the reactivity series so Cu + dil. H₂SO₄ gives NO reaction (must roast scrap to black CuO or dissolve CuCO₃ in warm acid); precipitate/neutralize toxic Cu²⁺ effluent with lime and recycle rinse water instead of polluting the wetland",
                        "Dilute H₂SO₄ turns copper into sodium hydroxide",
                        "Swamp reeds absorb unlimited heavy copper safely"
                    ),
                    correctIndex = 1,
                    explanation = "Unreactive copper cannot displace H₂ from dilute H₂SO₄—it must first oxidize to CuO. Heavy-metal copper wastewater poisons aquatic life unless precipitated and recycled."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q6",
                    scenario = "For a titration practical, a teacher starts with 50.0 cm³ of concentrated 2.00 M H₂SO₄ stock solution and needs to dilute ALL of it down to an exact working concentration of 0.25 M.",
                    question = "What final total solution volume is needed, and how much distilled water must be ADDED to the 50.0 cm³ stock? (Remember: always add acid slowly to water!)",
                    options = listOf(
                        "Final volume 200 cm³; add 150 cm³ water",
                        "Final volume 400 cm³; add 400 cm³ water",
                        "Final volume 400 cm³ (C₁V₁ = C₂V₂ -> 2.00×50 = 0.25×V₂); add 350 cm³ of distilled water (400 − 50)",
                        "Final volume 100 cm³; add 50 cm³ water"
                    ),
                    correctIndex = 2,
                    explanation = "V₂ = (2.00 × 50.0) ÷ 0.25 = 400.0 cm³ total volume; since 50.0 cm³ is already present, volume of distilled water to add = 400.0 − 50.0 = 350.0 cm³."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q7",
                    scenario = "Before titrating, a candidate washes a 25.0 cm³ pipette with distilled water only (without rinsing with NaOH) and washes the conical flask with NaOH solution instead of distilled water before pipetting 25.0 cm³ of NaOH into it.",
                    question = "How does each rinsing mistake affect the number of moles of NaOH inside the conical flask and the resulting HCl titre?",
                    options = listOf(
                        "Water left in the pipette dilutes the transferred NaOH (fewer moles -> smaller HCl titre), whereas rinsing the conical flask with NaOH leaves EXTRA unmeasured NaOH clinging inside (more moles -> artificially large HCl titre)",
                        "Both mistakes give zero error",
                        "Rinsing the conical flask with distilled water ruins the moles of NaOH",
                        "Washing the pipette with distilled water doubles NaOH molarity"
                    ),
                    correctIndex = 0,
                    explanation = "Pipettes and burettes must be rinsed with the solution they will dispense (so remaining water doesn't dilute it), while the conical flask must ONLY be rinsed with distilled water (leftover water doesn't alter pipetted moles)."
                )
            )
        )
    )
}
