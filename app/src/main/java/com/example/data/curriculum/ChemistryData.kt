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
                    scenario = "At a food-safety inspection in Kampala, an analyst suspects a street drink contains a banned synthetic red dye alongside permitted mango flavouring. She spots the drink onto filter paper with a line drawn 2 cm from the bottom and dips the bottom edge into ethanol.",
                    question = "Which writing tool MUST she use for the baseline, and what happens if the baseline sits below the ethanol surface?",
                    options = listOf(
                        "Blue ballpoint pen; dyes separate twice as fast",
                        "Graphite pencil; if submerged, the sample spots wash directly into the ethanol beaker instead of rising up the paper",
                        "Permanent marker; ethanol turns blue",
                        "Chalk; solvent evaporates instantly"
                    ),
                    correctIndex = 1,
                    explanation = "Pencil graphite is insoluble in ethanol so it will not smear, and the baseline must stay above the solvent pool so capillary flow carries spots upward cleanly."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q2",
                    scenario = "A community distillery in Soroti needs to separate fermented ethanol (b.p. 78 °C) from water (b.p. 100 °C) to produce medical-grade sanitizer.",
                    question = "Which apparatus setup achieves the highest purity ethanol?",
                    options = listOf(
                        "Separating funnel, because ethanol and water are immiscible",
                        "Fractional distillation with a fractionating column and Liebig condenser (water entering at the lowest inlet)",
                        "Filtration through sand and charcoal",
                        "Heating to complete dryness in an open dish"
                    ),
                    correctIndex = 1,
                    explanation = "Ethanol and water are miscible with a 22 °C boiling gap; fractional distillation condenses rising water vapour back down the column while ethanol distils at 78 °C."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q3",
                    scenario = "During an S1 practical in Gulu, a student closes the Bunsen burner air hole completely before heating a beaker of water.",
                    question = "What problems will the student observe on the beaker?",
                    options = listOf(
                        "A silent blue flame heats the water twice as fast",
                        "A cool luminous yellow flame coats the bottom of the beaker with black carbon soot due to incomplete combustion",
                        "Pure oxygen bubbles out of the burner",
                        "Water freezes inside the beaker"
                    ),
                    correctIndex = 1,
                    explanation = "Closing the air hole starves the gas of oxygen, giving incomplete combustion (sooty yellow luminous flame)."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q4",
                    scenario = "A learner accidentally spills copper(II) sulphate crystals into dry white beach sand and sawdust.",
                    question = "Which sequence of steps recovers pure blue copper(II) sulphate crystals?",
                    options = listOf(
                        "Add water and stir -> filter off sand/sawdust -> partially evaporate filtrate and cool to crystallize",
                        "Use a magnet to attract copper crystals",
                        "Heat the dry mixture directly until sand melts",
                        "Use a separating funnel"
                    ),
                    correctIndex = 0,
                    explanation = "CuSO₄ is soluble while sand/sawdust are insoluble; filtering removes solids, and crystallization preserves hydrated CuSO₄·5H₂O crystals."
                ),
                QuizQuestion(
                    id = "chem_s1_t1_q5",
                    scenario = "A student drops a crystal of iodine into a dry warm flask and notices purple vapour filling the flask without any liquid forming.",
                    question = "What process occurred, and is it a physical or chemical change?",
                    options = listOf(
                        "Sublimation; physical change (reversible on cooling)",
                        "Combustion; chemical change",
                        "Neutralization; chemical change",
                        "Precipitation; physical change"
                    ),
                    correctIndex = 0,
                    explanation = "Iodine transitions directly from solid to purple vapour (sublimation) and re-deposits as solid crystals upon cooling—a reversible physical change."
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
                    scenario = "A community near Tororo pumps borehole water that fails to lather well with bar soap and forms grey scum. After boiling a sample and cooling it, the water STILL forms scum with soap.",
                    question = "Which dissolved ions cause this water hardness, and what affordable chemical softens it?",
                    options = listOf(
                        "Temporary hardness from Ca(HCO₃)₂; add common table salt (NaCl)",
                        "Permanent hardness from CaSO₄/MgSO₄; add washing soda (Na₂CO₃) to precipitate insoluble CaCO₃/MgCO₃",
                        "Pure distilled water; cool it in a fridge",
                        "Dissolved oxygen gas; shake with sand"
                    ),
                    correctIndex = 1,
                    explanation = "Hardness surviving boiling is permanent hardness (CaSO₄/MgSO₄). Adding sodium carbonate (Na₂CO₃) precipitates Ca²⁺/Mg²⁺ as insoluble carbonates."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q2",
                    scenario = "Four iron nails are placed in test tubes: Tube A (air + dry calcium chloride), Tube B (boiled water covered with oil layer), Tube C (tap water + air), Tube D (salt water + air).",
                    question = "After one week, which tube shows NO rusting at all, and which shows the FASTEST rusting?",
                    options = listOf(
                        "No rust in A & B; fastest rust in D (salt water + air)",
                        "No rust in C; fastest rust in A",
                        "No rust in D; fastest rust in B",
                        "All four tubes rust equally"
                    ),
                    correctIndex = 0,
                    explanation = "Tube A lacks water (CaCl₂ dries air) and Tube B lacks oxygen (boiled water sealed by oil), so neither rusts. Tube D has water, oxygen, and salt ions that speed up corrosion."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q3",
                    scenario = "During a school lab test in Jinja, an S1 group passes 100 cm³ of dry air slowly over red-hot copper powder in a combustion tube until volume stops shrinking, then lets it cool back to room temperature (read: 79 cm³ left).",
                    question = "What chemical reaction occurred, and what gas makes up most of the remaining 79 cm³?",
                    options = listOf(
                        "Copper reacted with Nitrogen; Oxygen remained",
                        "Copper reacted with Oxygen forming black copper(II) oxide (2Cu + O₂ -> 2CuO); Nitrogen (~78%) remained",
                        "Copper dissolved in Carbon dioxide; Hydrogen remained",
                        "Copper melted into liquid bronze"
                    ),
                    correctIndex = 1,
                    explanation = "Hot copper removes the ~21% oxygen from air as black CuO, leaving roughly 79% unreactive Nitrogen + argon."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q4",
                    scenario = "At an NWSC water treatment plant drawing raw murky water from Lake Victoria, engineers add aluminium sulphate (alum) in settling tanks, filter through sand, and then bubble chlorine gas before pumping to homes.",
                    question = "What is the exact role of chlorine gas in the final stage?",
                    options = listOf(
                        "To settle mud particles to the bottom",
                        "To kill harmful waterborne bacteria such as cholera and typhoid pathogens",
                        "To remove temporary hardness",
                        "To turn water bright blue"
                    ),
                    correctIndex = 1,
                    explanation = "Alum coagulates suspended silt, sand filters fine particles, and chlorination disinfects the water by killing pathogens."
                ),
                QuizQuestion(
                    id = "chem_s1_t2_q5",
                    scenario = "A hardware builder notices two roof sheets: a painted steel sheet with a deep scratch and a zinc-galvanized mabati sheet with an identical scratch. After one rainy season, only the painted sheet rusts badly at the scratch.",
                    question = "Why did the scratched galvanized sheet resist rusting?",
                    options = listOf(
                        "Zinc is more reactive than iron and corrodes sacrificially to protect exposed steel",
                        "Zinc melts over scratches in sunlight",
                        "Zinc prevents water from falling on the roof",
                        "Painted steel lacks carbon"
                    ),
                    correctIndex = 0,
                    explanation = "Because zinc lies above iron in the reactivity series, zinc oxidizes preferentially (sacrificial protection) even where the coating is scratched."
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
                    scenario = "In a laboratory materials test, Solid X melts at 801 °C, does NOT conduct electricity when dry solid, but conducts strongly when dissolved in water. Solid Y melts at 115 °C and fails to conduct in both solid and molten states.",
                    question = "Which bonding types explain the properties of Solid X and Solid Y?",
                    options = listOf(
                        "X is simple covalent; Y is metallic",
                        "X is ionic (ions locked in solid, mobile in aqueous solution); Y is simple molecular covalent",
                        "X is giant covalent; Y is ionic",
                        "Both X and Y are metals"
                    ),
                    correctIndex = 1,
                    explanation = "High melting point + conduction ONLY when molten/aqueous identifies ionic bonding (X); low melting point + non-conduction identifies simple molecular covalent (Y)."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q2",
                    scenario = "A chemistry teacher demonstrates dropping small equal pieces of Lithium (2:1), Sodium (2:8:1), and Potassium (2:8:8:1) into troughs of cold water behind a safety shield.",
                    question = "Which metal reacts MOST vigorously with water, and why?",
                    options = listOf(
                        "Lithium, because it has the smallest atom",
                        "Potassium, because its outer valence electron is farthest from the nucleus and most shielded, making it easiest to lose",
                        "Sodium, because it is in Period 3",
                        "All three react identically"
                    ),
                    correctIndex = 1,
                    explanation = "Down Group I, atomic radius and inner-shell shielding increase, weakening nuclear attraction on the outer electron so Potassium loses its electron fastest."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q3",
                    scenario = "A sample of chlorine gas used to treat Kampala's water consists of 75% Chlorine-35 (³⁵₁₇Cl) and 25% Chlorine-37 (³⁷₁₇Cl).",
                    question = "What is the relative atomic mass (Ar) of this natural chlorine sample?",
                    options = listOf("35.0", "35.5", "36.0", "36.5"),
                    correctIndex = 1,
                    explanation = "Ar = (75×35 + 25×37) / 100 = (2,625 + 925) / 100 = 3,550 / 100 = 35.5."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q4",
                    scenario = "An S1 learner checks two carbon allotropes in a kit: Diamond (used in glass cutters) and Graphite (used in dry-cell battery electrodes).",
                    question = "Why does Graphite conduct electricity while Diamond does not?",
                    options = listOf(
                        "Graphite is a metal containing iron",
                        "Each carbon atom in Graphite uses only 3 of its 4 valence electrons in bonding, leaving 1 delocalized electron per atom free to move between layers",
                        "Diamond has weaker covalent bonds",
                        "Graphite dissolves in water to release ions"
                    ),
                    correctIndex = 1,
                    explanation = "Diamond bonds all 4 valence electrons tetrahedrally (no free electrons); graphite's 3-bond hexagonal sheets leave delocalized electrons that conduct charge."
                ),
                QuizQuestion(
                    id = "chem_s1_t3_q5",
                    scenario = "Element M has electron configuration 2:8:3 (Aluminium) and Element Z has configuration 2:6 (Oxygen).",
                    question = "What is the correct chemical formula of the oxide formed between M and Z?",
                    options = listOf("MZ", "M₂Z", "M₂Z₃", "M₃Z₂"),
                    correctIndex = 2,
                    explanation = "M forms M³⁺ (valency 3); Z forms Z²⁻ (valency 2). Balancing charges gives M₂Z₃ (Al₂O₃)."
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
                    scenario = "A coffee farmer in Mbale collects soil samples that test at pH 4.3, causing stunted bean growth. The district agricultural officer advises treating the soil before planting.",
                    question = "Which substance should the farmer apply to raise soil pH safely, and what type of reaction occurs?",
                    options = listOf(
                        "Dilute sulphuric acid; oxidation",
                        "Agricultural lime (CaO or powdered limestone CaCO₃); neutralization of excess H⁺ ions",
                        "Common salt (NaCl); precipitation",
                        "Ammonium sulphate fertilizer; electrolysis"
                    ),
                    correctIndex = 1,
                    explanation = "Soil at pH 4.3 is overly acidic; basic calcium oxide/carbonate neutralizes soil acidity toward pH 6.5–7.0."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q2",
                    scenario = "In a UCE Chemistry practical, a learner needs to prepare pure dry crystals of Copper(II) sulphate (CuSO₄·5H₂O, soluble) starting from dilute sulphuric acid and insoluble black Copper(II) oxide powder.",
                    question = "Why MUST the learner add Copper(II) oxide in EXCESS to warm sulphuric acid?",
                    options = listOf(
                        "To ensure every drop of sulphuric acid is completely neutralized so the crystallized salt is not contaminated with acid",
                        "To precipitate copper metal at the bottom",
                        "Because copper(II) oxide is soluble in water",
                        "To speed up freezing"
                    ),
                    correctIndex = 0,
                    explanation = "Adding excess insoluble CuO consumes 100% of the H₂SO₄; unreacted solid CuO is then cleanly filtered off, leaving pure CuSO₄(aq)."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q3",
                    scenario = "A laboratory technician must synthesize insoluble Lead(II) iodide (bright yellow PbI₂) for a demonstration.",
                    question = "Which pair of aqueous reagents and separation step produces pure PbI₂?",
                    options = listOf(
                        "Lead(II) metal + dilute iodine water -> evaporate to dryness",
                        "Lead(II) nitrate solution + Potassium iodide solution -> filter off yellow PbI₂ precipitate, wash with distilled water, and dry",
                        "Lead(II) carbonate + dilute HCl -> crystallize",
                        "Lead(II) oxide + NaOH -> distil"
                    ),
                    correctIndex = 1,
                    explanation = "Insoluble salts require two soluble salts containing each ion (all nitrates and K⁺ salts are soluble) followed by filtration and washing."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q4",
                    scenario = "Four local household liquids are tested with Universal Indicator: Lemon juice (pH 2), Rainwater (pH 6), Pure water (pH 7), Wood-ash solution (pH 10).",
                    question = "Which liquid turns phenolphthalein indicator PINK?",
                    options = listOf("Lemon juice", "Rainwater", "Pure water", "Wood-ash solution"),
                    correctIndex = 3,
                    explanation = "Phenolphthalein is colourless in acidic/neutral solutions (pH ≤ 7) and turns bright pink in alkaline solutions (pH > 8.2, like wood-ash K₂CO₃)."
                ),
                QuizQuestion(
                    id = "chem_s2_t1_q5",
                    scenario = "When stung by a red ant (which injects acidic methanoic acid), a village elder immediately rubs crushed baking soda paste (NaHCO₃) or wood ash on the skin rather than vinegar.",
                    question = "Why does baking soda relieve the sting while vinegar worsens it?",
                    options = listOf(
                        "Baking soda is a mild base that neutralizes methanoic acid, whereas vinegar is another acid",
                        "Baking soda freezes the ant venom",
                        "Vinegar is a strong alkali",
                        "Baking soda dissolves skin cells"
                    ),
                    correctIndex = 0,
                    explanation = "Weak bases like NaHCO₃ neutralize acidic insect stings safely (while acidic vinegar would treat alkaline wasp stings)."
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
                    scenario = "During a UCE Chemistry titration in Mbarara, 25.0 cm³ of 0.20 M sodium hydroxide (NaOH) solution is completely neutralized by 20.0 cm³ of dilute sulphuric acid (H₂SO₄): 2NaOH + H₂SO₄ -> Na₂SO₄ + 2H₂O.",
                    question = "What is the molarity (mol/dm³) of the sulphuric acid?",
                    options = listOf("0.125 M", "0.250 M", "0.500 M", "0.100 M"),
                    correctIndex = 0,
                    explanation = "Moles NaOH = 0.20 × (25/1000) = 0.005 mol. From 2:1 ratio, moles H₂SO₄ = 0.0025 mol. Molarity = 0.0025 / (20/1000) = 0.125 M."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q2",
                    scenario = "A limestone kiln in Tororo heats 25 g of pure calcium carbonate (CaCO₃, M_r = 100) strongly: CaCO₃(s) -> CaO(s) + CO₂(g). Assume 1 mole of gas = 24 dm³ at r.t.p.",
                    question = "What volume of carbon dioxide gas is produced at room temperature and pressure?",
                    options = listOf("3.0 dm³", "6.0 dm³", "12.0 dm³", "24.0 dm³"),
                    correctIndex = 1,
                    explanation = "Moles CaCO₃ = 25 / 100 = 0.25 mol -> Moles CO₂ = 0.25 mol -> Volume = 0.25 × 24 = 6.0 dm³."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q3",
                    scenario = "A chemistry lab assistant places a clean iron nail into a beaker of blue copper(II) sulphate solution and leaves it for 20 minutes.",
                    question = "What colour changes occur, and why?",
                    options = listOf(
                        "Blue solution turns pale green and reddish-brown copper coats the nail because iron is more reactive than copper",
                        "No change occurs because copper is more reactive than iron",
                        "The solution turns colourless and hydrogen bubbles violently",
                        "A white precipitate of iron(III) chloride forms"
                    ),
                    correctIndex = 0,
                    explanation = "Fe displaces Cu²⁺ (Fe + Cu²⁺ -> Fe²⁺ + Cu), turning blue Cu²⁺ into pale green Fe²⁺ and depositing brown copper metal."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q4",
                    scenario = "A mineral ore sample discovered in Western Uganda contains 70% iron and 30% oxygen by mass (Fe = 56, O = 16).",
                    question = "What is the empirical formula of this iron oxide ore?",
                    options = listOf("FeO", "Fe₂O₃", "Fe₃O₄", "FeO₂"),
                    correctIndex = 1,
                    explanation = "Moles Fe = 70/56 = 1.25; Moles O = 30/16 = 1.875. Divide by 1.25 -> Fe = 1, O = 1.5 -> multiply by 2 -> Fe₂O₃."
                ),
                QuizQuestion(
                    id = "chem_s2_t2_q5",
                    scenario = "An S2 learner heats two white nitrates separately in dry test tubes: Tube 1 holds Sodium nitrate (NaNO₃); Tube 2 holds Lead(II) nitrate Pb(NO₃)₂.",
                    question = "Which tube releases reddish-brown nitrogen dioxide fumes alongside oxygen?",
                    options = listOf(
                        "Tube 1 (NaNO₃) only",
                        "Tube 2 (Pb(NO₃)₂) only, leaving yellow PbO solid when cold",
                        "Both Tube 1 and Tube 2",
                        "Neither tube produces any gas"
                    ),
                    correctIndex = 1,
                    explanation = "Na/K nitrates decompose to nitrite + O₂ (no brown fumes); moderately reactive metal nitrates like Pb(NO₃)₂ give metal oxide + brown NO₂ + O₂."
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
                    scenario = "During a cold rainy night in Kabale, a family locks all windows and brings a lit charcoal sigiri stove inside to warm the room, putting everyone at risk of collapse.",
                    question = "Which toxic gas accumulates due to limited oxygen, and how does it harm the body?",
                    options = listOf(
                        "Nitrogen gas; it freezes blood plasma",
                        "Carbon monoxide (CO); it binds irreversibly to haemoglobin, blocking oxygen transport to cells",
                        "Argon gas; it irritates the skin",
                        "Hydrogen gas; it turns blood acidic"
                    ),
                    correctIndex = 1,
                    explanation = "Incomplete combustion in poor ventilation produces colourless, odourless CO, which binds haemoglobin ~200× more strongly than O₂."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q2",
                    scenario = "At a proposed fertilizer factory in Tororo using the Haber Process (N₂ + 3H₂ ⇌ 2NH₃, ΔH < 0), engineers discuss why they run the reactor at 450 °C instead of 100 °C.",
                    question = "Why is 450 °C chosen as an industrial compromise temperature?",
                    options = listOf(
                        "At 100 °C the reaction rate is far too slow to be economical, so 450 °C gives a fast practical rate with iron catalyst",
                        "Nitrogen freezes at 300 °C",
                        "Higher temperature increases equilibrium yield of exothermic reactions",
                        "Iron melts at 200 °C"
                    ),
                    correctIndex = 0,
                    explanation = "Although lower temperature favours exothermic NH₃ yield at equilibrium, the reaction rate at 100 °C is uneconomically slow; 450 °C balances rate and yield."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q3",
                    scenario = "In a Blast Furnace extracting iron from haematite (Fe₂O₃), limestone (CaCO₃) is fed in alongside coke (carbon).",
                    question = "What is the primary chemical function of limestone in the Blast Furnace?",
                    options = listOf(
                        "To cool down the furnace below 100 °C",
                        "To decompose into CaO which reacts with sandy silica impurity (SiO₂) to form removable molten calcium silicate slag",
                        "To turn iron into copper",
                        "To absorb nitrogen gas"
                    ),
                    correctIndex = 1,
                    explanation = "CaCO₃ -> CaO + CO₂; basic CaO neutralizes acidic SiO₂ impurity into liquid slag (CaSiO₃) tapped off separately."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q4",
                    scenario = "In a lab demo, a student pours concentrated sulphuric acid onto white table sugar (sucrose, C₁₂H₂₂O₁₁) in a beaker inside a fume cupboard; the mixture turns black, steams, and swells.",
                    question = "Which property of concentrated sulphuric acid does this reaction demonstrate?",
                    options = listOf(
                        "Powerful dehydrating agent removing hydrogen and oxygen elements as water to leave black carbon",
                        "Neutralization of an alkali",
                        "Bleaching via chlorine",
                        "Sublimation of carbon"
                    ),
                    correctIndex = 0,
                    explanation = "Conc. H₂SO₄ strips H and O in a 2:1 ratio as H₂O from carbohydrates, leaving porous black carbon."
                ),
                QuizQuestion(
                    id = "chem_s2_t3_q5",
                    scenario = "When testing a gas from an unknown mineral, bubbling it briefly through limewater turns it milky, but continuing to bubble excess gas makes the solution clear again.",
                    question = "Identify the gas and explain why the milkiness disappears in excess gas:",
                    options = listOf(
                        "SO₂; forms soluble calcium sulphate",
                        "CO₂; insoluble CaCO₃ reacts with excess CO₂ and water to form soluble Ca(HCO₃)₂",
                        "NH₃; dissolves calcium oxide",
                        "H₂; reduces calcium to metal"
                    ),
                    correctIndex = 1,
                    explanation = "CO₂ forms milky CaCO₃(s) initially, which reacts further with H₂O + CO₂ to form clear aqueous Ca(HCO₃)₂."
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
                    scenario = "A small-scale Kampala workshop wants to coat iron bicycle handlebars with a shiny corrosion-resistant layer of pure nickel using electrolysis.",
                    question = "How must the technician wire the electrolytic tank?",
                    options = listOf(
                        "Handlebars as Anode (+), carbon rod as Cathode (-), pure water as electrolyte",
                        "Handlebars as Cathode (-), pure nickel bar as Anode (+), and aqueous nickel(II) sulphate as electrolyte",
                        "Handlebars as Anode (+), pure nickel as Cathode (-), and NaCl as electrolyte",
                        "Connect AC mains directly without electrodes"
                    ),
                    correctIndex = 1,
                    explanation = "For electroplating, the target object MUST be the Cathode (-) where Ni²⁺ ions reduce and deposit as solid metal, while the pure nickel Anode (+) replenishes Ni²⁺ in solution."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q2",
                    scenario = "In a UCE practical, a learner electrolyzes blue aqueous copper(II) sulphate using two inert CARBON (graphite) electrodes vs two active COPPER electrodes.",
                    question = "How does the final colour of the blue CuSO₄ solution differ between the two experiments?",
                    options = listOf(
                        "With carbon electrodes the blue colour fades as Cu²⁺ is depleted; with copper electrodes the blue colour stays constant because the copper anode dissolves to replace Cu²⁺",
                        "Both turn bright red",
                        "With copper electrodes the blue fades fastest",
                        "Neither solution changes at all"
                    ),
                    correctIndex = 0,
                    explanation = "Inert carbon forces OH⁻ to discharge O₂ while Cu²⁺ deposits, fading the blue colour; active copper anode oxidizes (Cu -> Cu²⁺ + 2e⁻) keeping [Cu²⁺] constant."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q3",
                    scenario = "A soap-making factory electrolyzes concentrated aqueous sodium chloride (brine) in a diaphragm cell.",
                    question = "Which products form at the cathode, at the anode, and in the remaining solution?",
                    options = listOf(
                        "Sodium metal at cathode; Oxygen at anode; HCl in solution",
                        "Hydrogen gas at cathode; Chlorine gas at anode; Sodium hydroxide (NaOH) remains in solution",
                        "Chlorine at cathode; Hydrogen at anode; pure water left",
                        "Oxygen at cathode; Sodium at anode"
                    ),
                    correctIndex = 1,
                    explanation = "H⁺ discharges before Na⁺ giving H₂(g) at cathode; high Cl⁻ concentration discharges Cl₂(g) at anode; Na⁺ and OH⁻ remain as NaOH(aq)."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q4",
                    scenario = "A steady current of 2.0 A flows through molten lead(II) bromide for 965 seconds (Pb = 207, 1 F = 96,500 C; Pb²⁺ + 2e⁻ -> Pb).",
                    question = "What mass of metallic lead is deposited at the cathode?",
                    options = listOf("1.035 g", "2.07 g", "4.14 g", "0.518 g"),
                    correctIndex = 1,
                    explanation = "Charge Q = 2.0 × 965 = 1,930 C -> Moles e⁻ = 1,930 / 96,500 = 0.02 mol. Since 2 mol e⁻ deposit 1 mol Pb -> Moles Pb = 0.01 mol -> Mass = 0.01 × 207 = 2.07 g."
                ),
                QuizQuestion(
                    id = "chem_s3_t1_q5",
                    scenario = "During a chemical water test, an analyst adds acidified potassium manganate(VII) (KMnO₄) to a water sample suspected of containing iron(II) ions; the purple colour turns colourless.",
                    question = "What does the colour change prove about iron(II) ions in the water?",
                    options = listOf(
                        "Fe²⁺ acted as a reducing agent (oxidized to Fe³⁺), reducing purple MnO₄⁻ to colourless Mn²⁺",
                        "Fe²⁺ acted as an oxidizing agent",
                        "Water boiled at room temperature",
                        "KMnO₄ decomposed by sunlight only"
                    ),
                    correctIndex = 0,
                    explanation = "Purple MnO₄⁻ is reduced to nearly colourless Mn²⁺ only in the presence of a reducing agent such as Fe²⁺."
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
                    scenario = "In a fuel efficiency test in Wakiso, burning 0.80 g of ethanol (C₂H₅OH, M_r = 46) heats 200 g of water in a copper calorimeter from 22 °C to 47 °C (c_water = 4.2 J/g K).",
                    question = "Calculate the heat transferred to the water and the experimental molar enthalpy of combustion of ethanol (approx.):",
                    options = listOf(
                        "Q = 21.0 kJ; ΔH ≈ -1,208 kJ/mol",
                        "Q = 42.0 kJ; ΔH ≈ -2,415 kJ/mol",
                        "Q = 21.0 kJ; ΔH ≈ -525 kJ/mol",
                        "Q = 10.5 kJ; ΔH ≈ -604 kJ/mol"
                    ),
                    correctIndex = 0,
                    explanation = "Q = 200 × 4.2 × (47 - 22) = 21,000 J = 21.0 kJ. Moles ethanol = 0.80 / 46 ≈ 0.01739 mol -> ΔH = -21.0 / 0.01739 ≈ -1,208 kJ/mol."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q2",
                    scenario = "Two S3 groups react excess marble chips (CaCO₃) with acid: Group A uses 25 cm³ of 2.0 M HCl with large chips; Group B uses 25 cm³ of 2.0 M HCl with finely powdered CaCO₃ at the same temperature.",
                    question = "How do the gas-volume vs time curves of Group A and Group B compare?",
                    options = listOf(
                        "Group B rises steeper initially (faster rate) and finishes earlier, but BOTH reach the exact same final volume of CO₂",
                        "Group B produces double the final volume of CO₂",
                        "Group A finishes first",
                        "Both curves have identical slope throughout"
                    ),
                    correctIndex = 0,
                    explanation = "Powdered CaCO₃ exposes larger surface area for faster collisions (steeper slope), while the limiting reactant (25 cm³ of 2.0 M HCl) fixes the same final CO₂ yield."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q3",
                    scenario = "To prepare cold-packs for a school sports first-aid kit, a learner tests dissolving Ammonium nitrate (NH₄NO₃) in water and notices the beaker feels icy cold as temperature drops from 25 °C to 16 °C.",
                    question = "What kind of enthalpy change occurred, and why did the water get colder?",
                    options = listOf(
                        "Exothermic (ΔH < 0); heat flowed out into the air",
                        "Endothermic (ΔH > 0); dissolving absorbed thermal energy from the surrounding water",
                        "Nuclear decay; neutrons escaped",
                        "Neutralization; acid reacted with glass"
                    ),
                    correctIndex = 1,
                    explanation = "An endothermic process (ΔH > 0) draws heat energy from the water to break the ionic lattice, lowering solution temperature."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q4",
                    scenario = "In the reversible equilibrium 2SO₂(g) + O₂(g) ⇌ 2SO₃(g) (forward reaction exothermic, 3 gas moles -> 2 gas moles), an engineer increases total pressure.",
                    question = "How does the equilibrium position shift according to Le Chatelier's Principle?",
                    options = listOf(
                        "Shifts left toward SO₂ and O₂",
                        "Shifts right toward SO₃ (fewer gas molecules) to relieve the extra pressure",
                        "No shift occurs",
                        "Catalyst V₂O₅ stops working"
                    ),
                    correctIndex = 1,
                    explanation = "Increasing pressure favours the side with fewer moles of gas (3 moles -> 2 moles), shifting equilibrium right to produce more SO₃."
                ),
                QuizQuestion(
                    id = "chem_s3_t2_q5",
                    scenario = "When grain dust accumulates inside an enclosed maize-milling room in Lira, even a tiny electrical spark can trigger a dangerous dust explosion.",
                    question = "Using collision theory, why does fine flour dust burn explosively whereas a solid pile of whole maize kernels smoulders slowly?",
                    options = listOf(
                        "Fine dust has an enormous surface area exposed to oxygen, causing extremely rapid collision frequency",
                        "Maize flour lowers oxygen percentage",
                        "Dust particles contain gunpowder",
                        "Temperature drops inside flour dust"
                    ),
                    correctIndex = 0,
                    explanation = "Subdividing a solid into fine suspended powder multiplies surface area dramatically, accelerating reaction rate explosively."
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
                    scenario = "A chemical storehouse in Jinja has two unlabelled gas cylinders: Cylinder 1 holds Ethane (C₂H₆) and Cylinder 2 holds Ethene (C₂H₄). A technician bubbles each gas through reddish-brown bromine water in the dark.",
                    question = "How does the technician tell the two gases apart immediately?",
                    options = listOf(
                        "Cylinder 1 (Ethane) decolourizes bromine water rapidly",
                        "Cylinder 2 (Ethene) rapidly turns bromine water from reddish-brown to colourless via an addition reaction across its C=C bond",
                        "Both gases form a white precipitate",
                        "Ethene turns bromine water purple"
                    ),
                    correctIndex = 1,
                    explanation = "Unsaturated alkenes (C=C) undergo rapid electrophilic addition with Br₂(aq), turning it colourless without UV light."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q2",
                    scenario = "In a school entrepreneurship project in Masaka, S3 learners boil refined sunflower oil with concentrated sodium hydroxide solution, then stir in solid common salt (NaCl).",
                    question = "What chemical process occurred, and why was common salt added at the end?",
                    options = listOf(
                        "Esterification; salt cools the mixture",
                        "Saponification; adding NaCl ('salting out') lowers soap solubility so solid soap precipitates cleanly for collection",
                        "Fermentation; salt feeds yeast",
                        "Polymerization; salt forms polyethene"
                    ),
                    correctIndex = 1,
                    explanation = "Boiling oil with NaOH hydrolyzes esters into soap + glycerol (saponification), and NaCl precipitates the soap out of solution."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q3",
                    scenario = "A learner sets up a glucose-yeast fermentation flask in a warm water bath at 32 °C connected via a delivery tube to limewater. However, another learner boils the yeast mixture at 90 °C.",
                    question = "Why does the 90 °C flask fail to produce ethanol and turn limewater milky?",
                    options = listOf(
                        "Glucose freezes at 90 °C",
                        "High heat (90 °C) denatures the yeast enzymes (zymase) that catalyze fermentation",
                        "Ethanol boils below 0 °C",
                        "Limewater evaporates at 32 °C"
                    ),
                    correctIndex = 1,
                    explanation = "Fermentation relies on temperature-sensitive yeast enzymes (~25–37 °C); boiling denatures the enzymes permanently."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q4",
                    scenario = "During a laundry trial in a hard-water district, Soap A forms grey scum and wastes half the bar, while Detergent B produces rich foam immediately.",
                    question = "What chemical difference explains Detergent B's performance in hard water?",
                    options = listOf(
                        "Detergent B is a soapless detergent whose calcium/magnesium salts remain soluble in water without forming scum",
                        "Detergent B contains pure NaCl",
                        "Soap A lacks carbon atoms",
                        "Detergent B removes oxygen from water"
                    ),
                    correctIndex = 0,
                    explanation = "Soapless detergents do not form insoluble precipitates with Ca²⁺ or Mg²⁺ ions, avoiding scum."
                ),
                QuizQuestion(
                    id = "chem_s3_t3_q5",
                    scenario = "A plastics factory manufactures durable water pipes made of PVC (poly(chloroethene)), whose repeating unit is -[-CH₂-CH(Cl)-]ₙ-.",
                    question = "Which monomer formula builds PVC via addition polymerization?",
                    options = listOf("CH₃-CH₂Cl", "CH₂=CHCl", "CH₂=CH₂", "CH₃COOH"),
                    correctIndex = 1,
                    explanation = "Restoring the C=C double bond between the two backbone carbons gives chloroethene: CH₂=CHCl."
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
                    scenario = "In a UCE qualitative practical, Salt X forms a pale blue aqueous solution. Adding a few drops of NH₃(aq) produces a pale blue precipitate, which dissolves upon adding excess NH₃(aq) to form a deep royal-blue solution. Acidifying X with HNO₃ and adding Ba(NO₃)₂(aq) gives a white precipitate.",
                    question = "Identify the cation and anion present in Salt X:",
                    options = listOf(
                        "Fe²⁺ and Cl⁻",
                        "Cu²⁺ and SO₄²⁻",
                        "Zn²⁺ and CO₃²⁻",
                        "Pb²⁺ and NO₃⁻"
                    ),
                    correctIndex = 1,
                    explanation = "Blue solution + pale blue ppt dissolving to deep blue in excess NH₃ confirms Cu²⁺; white ppt with Ba(NO₃)₂ after HNO₃ confirms SO₄²⁻."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q2",
                    scenario = "A water analyst tests two colourless solutions, Sample 1 and Sample 2, suspected of containing Zinc (Zn²⁺) or Lead (Pb²⁺) ions. Both give white precipitates that dissolve in excess NaOH(aq).",
                    question = "Which reagent reliably distinguishes Zn²⁺ from Pb²⁺?",
                    options = listOf(
                        "Add excess NH₃(aq): Zn²⁺ precipitate dissolves to a colourless solution, whereas Pb²⁺ stays as an insoluble white precipitate (and turns yellow with KI)",
                        "Add distilled water to both tubes",
                        "Add phenolphthalein indicator",
                        "Heat both solutions with NaCl"
                    ),
                    correctIndex = 0,
                    explanation = "Zn(OH)₂ dissolves in excess NH₃(aq) forming [Zn(NH₃)₄]²⁺, whereas Pb(OH)₂ and Al(OH)₃ remain insoluble in excess NH₃(aq)."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q3",
                    scenario = "An S4 candidate is testing an unknown salt solution for Chloride (Cl⁻) ions. Before adding silver nitrate (AgNO₃), she forgets to add dilute nitric acid first.",
                    question = "Why could omitting dilute HNO₃ cause a false positive white precipitate?",
                    options = listOf(
                        "Silver nitrate reacts with any Carbonate (CO₃²⁻) ions present to form white Ag₂CO₃ unless acid destroys the carbonate first",
                        "Nitric acid turns silver nitrate blue",
                        "Silver chloride only forms in alkaline solutions",
                        "Chloride ions evaporate without acid"
                    ),
                    correctIndex = 0,
                    explanation = "Dilute HNO₃ decomposes interfering CO₃²⁻/SO₃²⁻ ions so any remaining white precipitate with Ag⁺ must be AgCl."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q4",
                    scenario = "When warming fertilizer crystals with aqueous NaOH, no precipitate forms, but a sharp pungent gas evolves that turns damp red litmus paper blue.",
                    question = "Which cation is confirmed in the fertilizer?",
                    options = listOf("Ca²⁺", "NH₄⁺ (Ammonium)", "Fe³⁺", "Mg²⁺"),
                    correctIndex = 1,
                    explanation = "NH₄⁺ + OH⁻ -> NH₃(g) + H₂O; ammonia is the only common alkaline gas turning damp red litmus blue."
                ),
                QuizQuestion(
                    id = "chem_s4_t1_q5",
                    scenario = "A student adds dilute FeSO₄(aq) to an unknown solution, then carefully pours concentrated sulphuric acid down the inside wall of the slanted test tube. A dark brown ring forms at the liquid boundary.",
                    question = "Which anion is confirmed by this Brown Ring test?",
                    options = listOf("Sulphate (SO₄²⁻)", "Nitrate (NO₃⁻)", "Chloride (Cl⁻)", "Carbonate (CO₃²⁻)"),
                    correctIndex = 1,
                    explanation = "Nitrate ions reduce in the presence of Fe²⁺ and conc. H₂SO₄ to form the nitrosoiron(II) complex ([Fe(H₂O)₅NO]²⁺), visible as a brown ring."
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
                    scenario = "Residents near a shallow bay of Lake Victoria notice thick green algal mats spreading after heavy rains washed NPK fertilizer off lakeside farms, followed days later by dozens of dead fish floating.",
                    question = "What biochemical sequence caused the fish to die?",
                    options = listOf(
                        "Fertilizer poisoned the fish directly with lead",
                        "Excess nitrates/phosphates caused an algal bloom; when algae died and decayed via aerobic bacteria, dissolved oxygen dropped sharply, suffocating fish",
                        "Algae absorbed all the lake water leaving dry mud",
                        "Fertilizer froze the water surface"
                    ),
                    correctIndex = 1,
                    explanation = "Eutrophication stimulates algal overgrowth; bacterial decomposition of dead algae consumes dissolved oxygen (BOD spike), asphyxiating fish."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q2",
                    scenario = "A Ugandan boarding school installs an underground anaerobic biogas digester fed daily with kitchen vegetable peelings and cow dung from the school zero-grazing unit.",
                    question = "Which flammable gas makes up the useful fuel component of biogas, and what secondary benefit does the leftover slurry offer?",
                    options = listOf(
                        "Carbon dioxide; acts as pesticide",
                        "Methane (CH₄); leftover bioslurry serves as rich organic fertilizer for school crops",
                        "Chlorine; bleaches school uniforms",
                        "Nitrogen; rusts kitchen pots"
                    ),
                    correctIndex = 1,
                    explanation = "Anaerobic methanogens produce ~60% CH₄ for clean cooking while retaining nitrogen/mineral nutrients in the odourless bioslurry."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q3",
                    scenario = "At Hima Cement plant in Kasese, roasted clinker is ground with about 3% gypsum before bagging.",
                    question = "What problem would occur on Ugandan building sites if gypsum were left out of the cement?",
                    options = listOf(
                        "Concrete would set too fast ('flash set') before masons can mix and pour it properly",
                        "Cement would stay liquid permanently",
                        "Cement would turn into chalk",
                        "Limestone would not decompose"
                    ),
                    correctIndex = 0,
                    explanation = "Gypsum (CaSO₄·2H₂O) retards hydration of tricalcium aluminate so builders have workable time."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q4",
                    scenario = "A modern car exhaust contains platinum-rhodium honeycomb catalysts converting harmful engine gases before release in Kampala traffic.",
                    question = "Which overall redox reaction occurs inside the catalytic converter?",
                    options = listOf(
                        "2CO + 2NO -> 2CO₂ + N₂",
                        "CO₂ + N₂ -> 2CO + 2NO",
                        "SO₂ + H₂O -> H₂SO₄",
                        "N₂ + 3H₂ -> 2NH₃"
                    ),
                    correctIndex = 0,
                    explanation = "The catalytic converter oxidizes toxic CO to CO₂ while reducing smog-forming NO to harmless N₂."
                ),
                QuizQuestion(
                    id = "chem_s4_t2_q5",
                    scenario = "A builder pours water onto white quicklime lumps (CaO) in a mixing pit; the mixture hisses, steams, and becomes very hot as white paste forms.",
                    question = "Write the chemical equation and name of the white paste formed:",
                    options = listOf(
                        "CaO + H₂O -> Ca(OH)₂ (Slaked lime / Calcium hydroxide)",
                        "CaO + H₂O -> CaCO₃ + H₂",
                        "CaO + H₂O -> Ca + H₂O₂",
                        "CaCO₃ + H₂O -> CaO"
                    ),
                    correctIndex = 0,
                    explanation = "Slaking quicklime (CaO + H₂O -> Ca(OH)₂) is strongly exothermic and yields calcium hydroxide (slaked lime)."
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
                    scenario = "A UNBS chemist checks a batch of hydrated washing soda (Na₂CO₃·xH₂O) by dissolving 14.3 g in 500 cm³ of water. On titration, 25.0 cm³ of this solution neutralizes 25.0 cm³ of 0.20 M HCl (Na₂CO₃ + 2HCl -> 2NaCl + H₂O + CO₂; Na=23, C=12, O=16, H=1).",
                    question = "What is the value of x (water of crystallization) in the sample?",
                    options = listOf("x = 5", "x = 7", "x = 10", "x = 12"),
                    correctIndex = 2,
                    explanation = "Conc = 14.3 g / 0.5 dm³ = 28.6 g/dm³. Moles HCl = 0.005 -> Moles Na₂CO₃ in 25 cm³ = 0.0025 -> Molarity = 0.10 M. M_r = 28.6 / 0.10 = 286. Water = 286 - 106 = 180 -> x = 180/18 = 10."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q2",
                    scenario = "During a UCE Chemistry practical, a candidate records four burette titres of HCl against 25.0 cm³ of NaOH: Rough = 23.20 cm³, Run 1 = 22.40 cm³, Run 2 = 22.50 cm³, Run 3 = 22.45 cm³.",
                    question = "Which titres should the candidate average, and what is the accurate mean volume?",
                    options = listOf(
                        "Average all four -> 22.64 cm³",
                        "Average concordant Runs 1, 2, and 3 -> 22.45 cm³",
                        "Use only the Rough titre -> 23.20 cm³",
                        "Average Rough and Run 1 -> 22.80 cm³"
                    ),
                    correctIndex = 1,
                    explanation = "Exclude the rough estimate; Runs 1, 2, and 3 lie within 0.10 cm³ (concordant), averaging (22.40 + 22.50 + 22.45)/3 = 22.45 cm³."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q3",
                    scenario = "A sample of impure limestone (CaCO₃, M_r = 100) weighing 5.0 g reacts completely with 80.0 cm³ of 1.0 M HCl (CaCO₃ + 2HCl -> CaCl₂ + H₂O + CO₂). Assume impurities do not react with acid.",
                    question = "What is the percentage purity of CaCO₃ in the limestone sample?",
                    options = listOf("60%", "75%", "80%", "90%"),
                    correctIndex = 2,
                    explanation = "Moles HCl = 1.0 × 0.080 = 0.080 mol -> Moles CaCO₃ = 0.080 / 2 = 0.040 mol -> Mass pure CaCO₃ = 0.040 × 100 = 4.0 g -> % Purity = (4.0 / 5.0) × 100% = 80%."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q4",
                    scenario = "An S4 candidate is titrating sodium carbonate solution (Na₂CO₃, weak base) against dilute hydrochloric acid (HCl, strong acid) and has Phenolphthalein and Methyl Orange on the bench.",
                    question = "Which indicator gives the sharp colour change at the complete stoichiometric endpoint?",
                    options = listOf(
                        "Methyl Orange (yellow -> orange/pink at acidic pH)",
                        "Universal paper dipped once",
                        "Litmus solution only",
                        "Phenolphthalein, because CO₂ turns it bright blue"
                    ),
                    correctIndex = 0,
                    explanation = "Strong acid + carbonate endpoint lies around pH 3.5–4.5 because dissolved CO₂ is mildly acidic; Methyl Orange changes cleanly in this range."
                ),
                QuizQuestion(
                    id = "chem_s4_t3_q5",
                    scenario = "A district investor proposes building a small factory near a wetland in Wakiso that produces copper(II) sulphate crystals by reacting scrap copper waste with acid, discharging acidic rinse water into the swamp.",
                    question = "Which two chemistry corrections MUST be made to make the process both chemically viable and environmentally compliant?",
                    options = listOf(
                        "Copper does NOT react directly with dilute H₂SO₄ (oxidize to CuO first or use CuCO₃); neutralize acidic effluent with lime before disposal and recycle wash water",
                        "Add cold water to scrap copper and dump acid into the swamp at night",
                        "Use concentrated NaCl instead of sulphuric acid",
                        "Heat copper with charcoal in the swamp"
                    ),
                    correctIndex = 0,
                    explanation = "Copper sits below Hydrogen so Cu + dil. H₂SO₄ gives no reaction (must use CuO/CuCO₃); acidic copper effluent poisons aquatic life unless neutralized and precipitated."
                )
            )
        )
    )
}
