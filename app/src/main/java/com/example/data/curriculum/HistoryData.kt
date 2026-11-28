package com.example.data.curriculum

object HistoryData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "his_s1_t1",
            subjectId = "history",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Sources of History, Origin of Humankind & Early Migrations",
            competency = "Evaluate oral, archaeological, and written sources of East African history and trace early Bantu, Luo, and Nilotic migrations into Uganda.",
            textbookSource = "NCDC History & Political Education Learner's Book 1 (Ch. 1–3); Fountain History of East Africa; Baroque S1 History & Political Education",
            summarySections = listOf(
                SummarySection(
                    heading = "Historical Sources & Human Origins in East Africa",
                    overview = "History reconstructs past human societies using primary evidence—archaeology, oral traditions, historical linguistics, anthropology, and written records—because no single source tells the complete story.",
                    keyPoints = listOf(
                        "Archaeology excavates material remains (artifacts, fossils, iron slag, potsherds) dated via Carbon-14 or Potassium-Argon dating; East Africa's Rift Valley sites include Olduvai Gorge (Louis & Mary Leakey, Zinjanthropus 1959), Koobi Fora, Napak, Ishango, and Nsongezi.",
                        "Oral traditions transmit clan genealogies, migrations, proverbs, and royal praises (like Bunyoro's Abakama lists and Buganda's clan totems); they capture indigenous perspectives though dates can telescope or rulers be glorified.",
                        "Historical linguistics compares cognates (e.g., 'omuntu/muntu/mtu' across Bantu languages) to trace shared origins and dispersal corridors before written records existed.",
                        "Written records in East Africa began with coastal Periplus of the Erythraean Sea (c. 1st century CE), Arab geographers (Al-Mas'udi, Ibn Battuta), and 19th-century missionary/explorer journals (Speke 1862, Stanley 1875).",
                        "Early Ugandan heritage sites—Nyero Rock Paintings (Kumi, Teso), Bigo bya Mugenyi earthworks (Sembabule), and Ntusi—confirm complex Late Stone Age and Iron Age settlements."
                    ),
                    ugandaContext = "Uganda Museum in Kampala and heritage sites like Nyero (Kumi) and Bigo bya Mugenyi preserve material proof of Uganda's deep pre-colonial civilization.",
                    workedExample = "Source Evaluation Comparison:\n• Claim: 'Our clan settled in Busoga 200 years ago because our grandfather sang the clan migration poem.'\n• Cross-verification steps:\n  1. Record the oral genealogy and count average generation lengths (≈25–30 years per generation).\n  2. Check linguistic similarities with neighboring Lusoga/Lulamogi dialects.\n  3. Inspect nearby pottery shards or iron-smelting tuyeres via archaeology.\n• Conclusion: Combining oral + linguistic + archaeological evidence eliminates exaggeration and fixes an approximate century."
                ),
                SummarySection(
                    heading = "Peopling of Uganda: Bantu, Luo & Plains Nilotes",
                    overview = "Between c. 1000 BCE and 1700 CE, four major ethnolinguistic groups—Bantu, River-Lake Nilotes (Luo), Plains Nilotes (Ateker), and Central Sudanic peoples—migrated into Uganda and interacted through trade and intermarriage.",
                    keyPoints = listOf(
                        "Bantu speakers (Niger-Congo origin via Cameroon/Congo basin) entered Western/Southern Uganda c. 500 BCE–1000 CE in waves (Western Bantu: Banyoro, Batooro, Banyankole, Bakiga; Eastern/Interlacustrine Bantu: Baganda, Basoga, Bagisu, Bamasaba), spreading ironworking, banana (matooke), yams, and permanent villages.",
                        "Central Sudanic groups (Lugbara, Madi, Kakwa, Kebu) settled Northwestern Uganda (West Nile) early, practicing mixed grain farming (millet, sorghum, simsim) and livestock keeping.",
                        "River-Lake Nilotes (Luo) migrated south from Bahr-el-Ghazal (South Sudan) under leaders like Olum, Gipir, and Labongo, reaching Pubungu (near Pakwach on the Albert Nile) c. 1450–1500 CE before splitting into Acholi, Alur, Langi, Jopadhola, and the Babiito founders of Bunyoro.",
                        "Plains Nilotes (Ateker: Karamojong, Iteso, Jie, Kumam) migrated from the Ethiopian highlands/Lake Turkana corridor c. 1500–1700 CE bringing Zebu cattle pastoralism, age-set systems, and millet/sorghum farming; Highland Nilotes (Sabiny) settled Mt. Elgon slopes.",
                        "Migration results: cultural fusion (Luo words and royal drums adopted into Bunyoro), new crops/tools, population growth, and occasional cattle/land competition resolved through clan alliances."
                    ),
                    ugandaContext = "At Pakwach (Pubungu), Ugandan learners study the famous Gipir and Labongo spear-and-bead story explaining how related Luo branches separated peacefully.",
                    workedExample = "Migration Matrix (Uganda S1 Textbook Summary):\n1. Bantu (Western/Central Africa → South/West/East Uganda): Iron smelting, matooke, centralized kingdoms.\n2. River-Lake Nilotes / Luo (Bahr-el-Ghazal → Pubungu → North/East/Bunyoro): Cattle + millet, Babiito dynasty, chiefdoms.\n3. Plains Nilotes / Ateker (NE corridor → Karamoja & Teso): Semi-nomadic pastoralism, age-sets, sorghum."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Archaeology", "Scientific study of past human societies through excavated fossils, tools, pottery, and Carbon-14 dating."),
                KeyTerm("Oral Tradition", "Historical information transmitted across generations through clan stories, genealogies, proverbs, and songs."),
                KeyTerm("Bantu Migration", "Gradual movement of Bantu-speaking ironworkers and farmers across Central and East Africa."),
                KeyTerm("Pubungu (Pakwach)", "Historic dispersal site along the Albert Nile where River-Lake Nilotic (Luo) groups divided.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s1_t1_q1",
                    scenario = "During a school heritage trip in Sembabule District, S1 learners discover buried iron-smelting slag, decorated potsherds, and earthen trenches inside Bigo bya Mugenyi, while local elders recite praise poems about ancient Bachwezi rulers.",
                    question = "Why does your History teacher advise combining both the elders' poems and the excavated potsherds to write the site's report?",
                    options = listOf(
                        "Because elders' poems never contain any truth",
                        "Because archaeology provides datable physical evidence that verifies oral accounts and corrects chronological gaps",
                        "Because potsherds automatically name every king who lived there",
                        "Because written colonial books already cover all pre-1500 Ugandan clans"
                    ),
                    correctIndex = 1,
                    explanation = "Cross-checking oral traditions with archaeology combines human memory/cultural meaning with datable material proof."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q2",
                    scenario = "A cultural club in Nebbi and Pakwach is staging a play about two brothers, Gipir and Labongo, whose quarrel over a lost spear and swallowed royal bead caused their people to separate across the Nile.",
                    question = "Which historical event does this Ugandan oral tradition preserve?",
                    options = listOf(
                        "The arrival of Bantu ironworkers from Cameroon",
                        "The River-Lake Nilotic (Luo) dispersal from Pubungu near Pakwach",
                        "The 1900 Buganda Land Agreement",
                        "The migration of Plains Nilotes into Karamoja"
                    ),
                    correctIndex = 1,
                    explanation = "The Gipir–Labongo narrative explains the Luo dispersal at Pubungu (Pakwach), giving rise to Alur, Acholi, and related groups."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q3",
                    scenario = "A linguist studying Ugandan languages records the word for 'person': 'omuntu' in Runyoro, 'omuntu' in Luganda, 'omundu' in Lumasaba, and 'umuntu' in Kinyarwanda, whereas Acholi uses 'dano' and Ateso uses 'itunganan'.",
                    question = "What historical conclusion is best supported by this linguistic evidence?",
                    options = listOf(
                        "Banyoro, Baganda, and Bamasaba share a common Bantu ancestral origin distinct from Nilotic groups",
                        "All Ugandans arrived in 1900 on the same ship",
                        "Acholi and Ateso are dialects of Bantu",
                        "Language has no value in reconstructing history"
                    ),
                    correctIndex = 0,
                    explanation = "Shared root words (cognates) demonstrate common Bantu ancestry, while 'dano' (Luo) and 'itunganan' (Ateker) reflect Nilotic language families."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q4",
                    scenario = "Farmers in Masaka and Busoga clear fertile land using forged iron hoes (enkumbi) and cultivate perennial matooke bananas alongside yams—practices linked to early migrants from the Congo basin.",
                    question = "Which major historical contribution of the Bantu migration does this farming scene illustrate?",
                    options = listOf(
                        "Nomadic camel herding across desert dunes",
                        "Spread of iron-smelting technology and settled perennial agriculture",
                        "Introduction of mechanical combine harvesters",
                        "Exclusive reliance on hunting and gathering"
                    ),
                    correctIndex = 1,
                    explanation = "Bantu migrations introduced ironworking tools and settled farming (especially banana and root-crop cultivation) across southern Uganda."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q5",
                    scenario = "Your district education officer asks learners in Eastern Uganda to identify a prehistoric rock-shelter site in Kumi District famous for red and white geometric concentric circles left by Late Stone Age hunter-gatherers.",
                    question = "Which Ugandan heritage site should your team visit and document?",
                    options = listOf("Kasubi Tombs", "Nyero Rock Paintings", "Mparo Tombs", "Namugongo Shrine"),
                    correctIndex = 1,
                    explanation = "Nyero Rock Paintings in Kumi District date back to Late Stone Age hunter-gatherer communities and are a prized Ugandan heritage site."
                )
            )
        ),
        StudyTopic(
            id = "his_s1_t2",
            subjectId = "history",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Pre-Colonial Kingdoms, Chiefdoms & Long-Distance Trade",
            competency = "Compare governance in centralized kingdoms (Buganda, Bunyoro, Ankole, Tooro) vs decentralized societies, and assess pre-colonial trade impacts.",
            textbookSource = "NCDC History & Political Education Learner's Book 1 (Ch. 4–5); Fountain S1 History; Samwiri Karugire, A Political History of Uganda",
            summarySections = listOf(
                SummarySection(
                    heading = "Centralized Kingdoms vs Decentralized Societies",
                    overview = "Before European rule, Uganda hosted both centralized hereditary kingdoms around the fertile Great Lakes basin and flexible decentralized/segmentary societies in northern, eastern, and southwestern highlands.",
                    keyPoints = listOf(
                        "Bunyoro-Kitara Empire progressed through three dynasties: Batembuzi (semi-mythical), Bachwezi (credited with long-horned Ankole cattle, barkcloth, coffee chewing, royal regalia, and earthworks at Bigo bya Mugenyi), and Babiito (founded by Isingoma Mpuga Rukidi c. 1500 CE).",
                        "Buganda grew from small clans under Kintu into a highly centralized monarchy ruled by the Kabaka, advised by the Katikkiro (Prime Minister), Omulamuzi (Chief Justice), Omuwanika (Treasurer), Saza (county) and Gombolola chiefs, and the Lukiiko council, backed by a standing navy of canoes on Lake Victoria.",
                        "Ankole (Nkore) had the Omugabe (king), Enganzi (Prime Minister), and pastoral Bahima/agricultural Bairu interdependence; Tooro broke away from Bunyoro in 1830 under Prince Kaboyo Olimi I.",
                        "Decentralized societies—Iteso, Karamojong, Langi, Acholi (Rwot chiefdoms with clan councils), Bagisu (Imbalu age-sets), and Bakiga—governed through clan elders, consensus councils (e.g., Akiriket in Karamoja), and age-set solidarity rather than an absolute monarch."
                    ),
                    ugandaContext = "Article 246 of Uganda's 1995 Constitution recognizes cultural leaders (Kabaka, Omukama, Kyabazinga, Emorimor, Rwot) as pillars of unity and heritage.",
                    workedExample = "Comparative Governance Table (UCE Essay Framework):\n• Centralized (Buganda/Bunyoro): Hereditary king (Kabaka/Omukama), royal drum/regalia, appointed/clan chiefs (Saza/Gombolola), standing army/navy, regular tribute taxes.\n• Decentralized (Bakiga/Iteso/Karamojong): No single monarch, elder & clan councils (Akiriket), decisions by consensus, age-set defense & social discipline."
                ),
                SummarySection(
                    heading = "Long-Distance Trade & Indian Ocean Links",
                    overview = "Between c. 1800 and 1885, interior Uganda joined Indian Ocean caravan routes linking Buganda and Bunyoro to Tabora, Ujiji, Bagamoyo, and Zanzibar.",
                    keyPoints = listOf(
                        "Uganda already ran vigorous regional salt and iron trade centered on Lake Katwe (Busongora) and Kibiro (Hoima/Lake Albert), plus Bunyoro iron hoes and Buganda barkcloth.",
                        "Long-distance caravans—led by Swahili/Arab traders (like Ahmed bin Ibrahim reaching Kabaka Ssuuna II's court in 1844) and Yao/Nyamwezi/Baganda middlemen—exchanged ivory and captives for cotton cloth (merikani), beads, brass wire, porcelain, and flintlock/breech-loading guns.",
                        "Positive effects: growth of trading centers (Mengo, Rubaga, Kafuro), spread of Kiswahili and Islam, introduction of new crops (rice, pawpaws, guavas, cloves coastwise), and diplomatic ties with Zanzibar.",
                        "Negative effects: slave raiding devastated border zones, guns intensified inter-kingdom wars (e.g., Buganda–Bunyoro rivalries), elephant herds declined sharply, and coastal penetration weakened indigenous sovereignty before colonialism."
                    ),
                    ugandaContext = "Traditional salt pans at Kibiro and Lake Katwe still operate today using evaporation techniques practiced for over 500 years.",
                    workedExample = "Trade Balance Sheet (1844–1880s):\n• Exports from Interior Uganda: Elephant tusks (ivory), dried fish, Kibiro/Katwe salt, enslaved captives.\n• Imports from Coast/Zanzibar: Firearms & gunpowder, American cotton cloth (Merikani), glass beads, copper/brass wire.\n• Key Cultural Outcome: Kiswahili & Islam first entered Kabaka Ssuuna II's palace in 1844 via Sheikh Ahmed bin Ibrahim."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Bachwezi", "Pre-colonial Kitara dynasty credited with long-horned cattle, royal drums, and Bigo bya Mugenyi earthworks."),
                KeyTerm("Babiito Dynasty", "Luo-origin ruling dynasty of Bunyoro-Kitara founded by Isingoma Mpuga Rukidi."),
                KeyTerm("Saza & Gombolola", "Pre-colonial Buganda county and sub-county administrative divisions later adopted across Uganda."),
                KeyTerm("Long-Distance Trade", "19th-century caravan trade linking interior East African kingdoms with Swahili-Arab ports on the Indian Ocean.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s1_t2_q1",
                    scenario = "A S1 study group in Kabale compares how local Bakiga clans historically settled land disputes without a king against how 19th-century Buganda organized tax collection and military mobilization under Kabaka Mutesa I.",
                    question = "Which structural feature clearly separated Buganda from Bakiga governance?",
                    options = listOf(
                        "Bakiga used a standing naval fleet on Lake Victoria",
                        "Buganda had a hierarchical monarchy with a Kabaka, Katikkiro, Saza chiefs, and Lukiiko council, whereas Bakiga relied on clan elders",
                        "Buganda had no chiefs or taxes",
                        "Bakiga answered to the Sultan of Zanzibar"
                    ),
                    correctIndex = 1,
                    explanation = "Buganda operated a centralized administrative hierarchy under the Kabaka, whereas Bakiga societies practiced decentralized clan-elder consensus."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q2",
                    scenario = "During a museum tour in Hoima, learners examine earthen trenches, royal spears, and oral records telling how a northern Luo-linked prince, Isingoma Mpuga Rukidi, assumed power after the mysterious disappearance of King Wamara.",
                    question = "Which transition in Ugandan history does this account describe?",
                    options = listOf(
                        "From the Batembuzi to the British Protectorate",
                        "From the Bachwezi dynasty to the Babiito dynasty in Bunyoro-Kitara",
                        "From Tooro independence back to Ankole",
                        "From Buganda's Kabaka to the IBEACo"
                    ),
                    correctIndex = 1,
                    explanation = "Isingoma Mpuga Rukidi founded the Babiito dynasty in Bunyoro-Kitara following the decline of the Bachwezi."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q3",
                    scenario = "In 1830, a young prince named Kaboyo Olimi I refused to return tribute from southern pastures to his father Omukama Nyamutukura Kyebambe III of Bunyoro, establishing an independent kingdom near the Rwenzori foothills.",
                    question = "Which Ugandan kingdom emerged directly from this breakaway event?",
                    options = listOf("Busoga", "Tooro Kingdom", "Karagwe", "Buganda"),
                    correctIndex = 1,
                    explanation = "Prince Kaboyo founded the Tooro Kingdom around 1830 after breaking away from Bunyoro-Kitara."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q4",
                    scenario = "Archeological and trader journals from 1844 describe coastal caravan leader Ahmed bin Ibrahim arriving at Kabaka Ssuuna II's capital with merikani cloth, beads, and muskets in exchange for elephant ivory.",
                    question = "Beyond physical goods, what enduring cultural impact did caravans like Ahmed bin Ibrahim's bring to Buganda?",
                    options = listOf(
                        "Construction of the tarmac Kampala–Entebbe Expressway",
                        "Introduction of Islam and the spread of Kiswahili at the royal court",
                        "Abolition of barkcloth wearing",
                        "Establishment of English common law"
                    ),
                    correctIndex = 1,
                    explanation = "19th-century Arab/Swahili long-distance traders introduced Islam and Kiswahili into Uganda decades before European missionaries arrived."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q5",
                    scenario = "Women along the eastern shore of Lake Albert (Kibiro) scrape saline mud, filter water through perforated pots, and boil brine over firewood to supply mineral salt blocks to traders from Bunyoro, Acholi, and DRC.",
                    question = "What does the survival of Kibiro's salt trade prove about pre-colonial Uganda's economy?",
                    options = listOf(
                        "Ugandans never traded until Europeans built railways",
                        "Pre-colonial Ugandan communities possessed specialized local industries and regional trade networks",
                        "Salt only came from Zanzibar",
                        "Only kings were allowed to buy food"
                    ),
                    correctIndex = 1,
                    explanation = "Kibiro and Lake Katwe were thriving pre-colonial industrial centers driving regional interdependence."
                )
            )
        ),
        StudyTopic(
            id = "his_s1_t3",
            subjectId = "history",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "State Formation, Citizenship & Human Rights Foundations",
            competency = "Define Ugandan citizenship, constitutional rights and duties, and uphold democratic values and rule of law in school and community.",
            textbookSource = "NCDC History & Political Education Learner's Book 1 (Ch. 6–8); Constitution of the Republic of Uganda (1995, Chapters 3 & 4)",
            summarySections = listOf(
                SummarySection(
                    heading = "Citizenship & Constitutional Duties in Uganda",
                    overview = "Chapter 3 of the 1995 Constitution of Uganda defines who qualifies as a Ugandan citizen, how dual citizenship works (2005 amendment), and the reciprocal civic duties every citizen owes the republic.",
                    keyPoints = listOf(
                        "Citizenship by birth (Article 10): any person born in Uganda one of whose parents or grandparents belongs to an indigenous community recognized in the Third Schedule, or born anywhere if a parent/grandparent was a citizen by birth.",
                        "Citizenship by registration (Article 12) applies to spouses married to Ugandans for 3+ years or legal residents of 20+ years; Citizenship by naturalization (Article 13) requires 20 years aggregate residence, good character, and knowledge of English or a Ugandan language.",
                        "Foundling rule (Article 11): any abandoned child under 5 years found in Uganda whose parents are unknown is presumed a citizen by birth.",
                        "National duties (Article 17): respect the National Anthem, Flag, and Coat of Arms; defend Uganda; protect public property; pay taxes honestly; protect vulnerable persons; and conserve the environment."
                    ),
                    ugandaContext = "NIRA issues National Identification Numbers (NINs) and National IDs at age 16–18 based on constitutional citizenship verification via LC1 and clan leaders.",
                    workedExample = "Constitutional Case Check (Chapter 3):\n• Case: Amara was born in Gulu in 2010; her mother is Acholi by birth and her father is Kenyan.\n• Legal Rule (Art. 10 & 15): She is automatically a Ugandan citizen by birth through her mother (even if she later holds Kenyan citizenship under Uganda's 2005 dual-citizenship law)."
                ),
                SummarySection(
                    heading = "Human Rights, Children's Rights & Respect for Diversity",
                    overview = "Chapter 4 of the 1995 Constitution ('Bill of Rights') guarantees fundamental human rights as inherent—not granted by the state—and sets up mechanisms to defend dignity and equality.",
                    keyPoints = listOf(
                        "Non-derogable rights (Article 44 — never suspended even in war/emergency): freedom from torture/cruel treatment, freedom from slavery/servitude, right to a fair hearing, and right to an order of habeas corpus.",
                        "Equality & non-discrimination (Article 21): all persons are equal before the law regardless of sex, race, ethnic origin, tribe, religion, disability, or political opinion.",
                        "Children's rights (Article 34 & Children Act Cap 59): right to know and be cared for by parents, basic education, medical care, and protection from economic exploitation (hazardous child labour) or early marriage.",
                        "Redress institutions: Uganda Human Rights Commission (UHRC, Art. 51), Courts of Judicature, Equal Opportunities Commission, Probation & Social Welfare Officers, and Child & Family Protection Unit (CFPU) of Uganda Police."
                    ),
                    ugandaContext = "Uganda's Child Helpline (Sauti 116) allows any student or community member to report child abuse, defilement, or school-exclusion violations confidentially.",
                    workedExample = "Rights vs Responsibilities Balance (UCE Scenario Template):\n• Right (Art. 29): Freedom of speech and expression.\n• Limitation & Responsibility (Art. 43): Cannot be used to spread hate speech, defame peers, or incite violence in school; learners use respectful student councils instead."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1995 Constitution", "Supreme law of the Republic of Uganda governing state power, citizenship (Ch. 3), and human rights (Ch. 4)."),
                KeyTerm("Article 44 Rights", "Four non-derogable human rights (no torture, no slavery, fair hearing, habeas corpus) that can never be suspended."),
                KeyTerm("Naturalization", "Legal grant of citizenship to a qualifying foreign resident after statutory residence, language, and character checks."),
                KeyTerm("UHRC", "Uganda Human Rights Commission, an independent constitutional body investigating abuses and educating citizens.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s1_t3_q1",
                    scenario = "A 3-year-old toddler is found abandoned near Mbale Central Market with no identification or known relatives, and a local children's home seeks legal clarity on the child's nationality for school registration.",
                    question = "Under Article 11 of Uganda's 1995 Constitution, what is the child's citizenship status?",
                    options = listOf(
                        "Stateless until age 18",
                        "A Ugandan citizen by birth",
                        "A refugee requiring UN naturalization",
                        "Citizen only after paying registration fees"
                    ),
                    correctIndex = 1,
                    explanation = "Article 11 presumes any child under 5 years found in Uganda whose parents are unknown to be a citizen of Uganda by birth."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q2",
                    scenario = "During a school debate in Lira, one team argues that during a national security emergency, suspects accused of serious crimes can be detained indefinitely without trial or tortured to extract confessions.",
                    question = "Why is that team's argument unconstitutional under Article 44 of the 1995 Constitution?",
                    options = listOf(
                        "Only Parliament can torture suspects",
                        "Freedom from torture and the right to a fair hearing/habeas corpus are non-derogable rights that can never be suspended",
                        "Article 44 only protects tourists",
                        "Local councils decide fair hearings privately"
                    ),
                    correctIndex = 1,
                    explanation = "Article 44 strictly prohibits suspending freedom from torture, slavery, fair hearing, and habeas corpus under any circumstances."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q3",
                    scenario = "Twelve-year-old Kato in Wakiso is pulled out of Primary 6 by an uncle and forced to carry heavy bricks at a quarry for 10 hours daily instead of attending school.",
                    question = "Which constitutional right and reporting channel apply directly to Kato's situation?",
                    options = listOf(
                        "Right to vote; report to Electoral Commission",
                        "Children's right to education and protection from hazardous labor (Art. 34); report to LC1, Probation Officer, Police CFPU, or Sauti 116",
                        "Right to business licence; report to URSB",
                        "Right to dual citizenship; report to Immigration"
                    ),
                    correctIndex = 1,
                    explanation = "Article 34 protects children from social/economic exploitation and guarantees basic education; CFPU, Probation Officers, and Sauti 116 intervene."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q4",
                    scenario = "A group of prefects campaigns for school office by tearing down a rival's posters, blocking students from different regions from voting, and refusing to accept defeat after secret-ballot counting.",
                    question = "Which foundational constitutional values are these candidates violating?",
                    options = listOf(
                        "Dual citizenship and naturalization",
                        "Rule of law, non-discrimination, tolerance, and peaceful democratic participation",
                        "Indirect rule and Mailo tenure",
                        "Economic self-reliance"
                    ),
                    correctIndex = 1,
                    explanation = "Equal participation (Art. 21), tolerance, and respecting lawful democratic outcomes embody constitutional rule of law."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q5",
                    scenario = "An adult trader born outside East Africa has lived lawfully in Jinja for 22 consecutive years, speaks fluent Lusoga and English, pays taxes faithfully, and now wishes to become a Ugandan citizen.",
                    question = "Through which constitutional pathway should the trader apply at the Ministry of Internal Affairs?",
                    options = listOf(
                        "Citizenship by birth",
                        "Citizenship by naturalization (Article 13)",
                        "Foundling presumption",
                        "Diplomatic immunity"
                    ),
                    correctIndex = 1,
                    explanation = "Foreign nationals meeting the 20-year residence, character, and language criteria apply for citizenship by naturalization under Article 13."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "his_s2_t1",
            subjectId = "history",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Scramble for East Africa, Colonization & Ugandan Resistance",
            competency = "Analyze causes of European colonization of Uganda, the 1900 Buganda Agreement, and African resistance movements.",
            textbookSource = "NCDC History & Political Education Learner's Book 2 (Ch. 1–3); Phares Mutibwa, Uganda Since Independence; Fountain History S2",
            summarySections = listOf(
                SummarySection(
                    heading = "The Scramble, Treaties & 1900 Buganda Agreement",
                    overview = "Following the 1884–1885 Berlin Conference and the 1890 Heligoland (Anglo-German) Treaty, Britain claimed Uganda mainly to control the River Nile source and secure Egypt and the Suez Canal.",
                    keyPoints = listOf(
                        "Steps to British rule: CMS (1877) and White Fathers (1879) missionaries divided Buganda into Fransa/Inglesa factions; Captain Lugard's IBEACo intervened (1890–1892 Battle of Mengo); Sir Gerald Portal hoisted the Union Jack in 1893, declaring the Uganda Protectorate in 1894.",
                        "1900 Buganda Agreement (signed 10 March 1900 by Sir Harry Johnston and Buganda Regents Apollo Kaggwa, Stanislas Mugwanya, and Zakariya Kisingiri for child Kabaka Daudi Chwa II) fixed Buganda's 20 counties and subordinated Buganda to British overrule.",
                        "Land clauses of 1900 Agreement: divided Buganda's ~19,600 sq. miles into Mailo land (~9,000 sq. miles to Kabaka, royals, and ~1,000 chiefs) and Crown land (forests, swamps, uncultivated land vested in the British Crown).",
                        "Taxation & Governance clauses: introduced a 3-rupee annual Hut Tax and Gun Tax; Kabaka kept title 'His Highness' while Lukiiko laws needed Governor approval. Similar agreements followed in Tooro (1900) and Ankole (1901)."
                    ),
                    ugandaContext = "Dual Mailo land rights (landlord title vs bibanja occupant security) remain one of central Uganda's biggest land-law debates today.",
                    workedExample = "Key Clauses of the 1900 Buganda Agreement:\n• Boundaries: Buganda confirmed at 20 Sazas (including 'Lost Counties' Buyaga & Bugangaizi taken from Bunyoro).\n• Land: ~9,000 sq. mi Mailo (private freehold in sq. miles) + ~10,600 sq. mi Crown land.\n• Finance: 3-rupee Hut & Gun Tax forcing peasants into cash-crop cultivation and wage labour."
                ),
                SummarySection(
                    heading = "Collaboration & Primary Resistance: Kabalega, Mwanga & Lamogi",
                    overview = "Ugandan leaders responded strategically: some collaborated for regional leverage (Apollo Kaggwa, Semei Kakungulu, Nuwa Mbaguta), while others waged determined armed resistance to protect sovereignty.",
                    keyPoints = listOf(
                        "Omukama Chwa II Kabalega of Bunyoro built the well-armed Abarusura standing army, fought British-Baganda forces from 1893 using scorched-earth guerrilla tactics, and allied with Kabaka Mwanga II in Lango until both were captured at Kangai (Dokolo) on 9 April 1899 and exiled to the Seychelles.",
                        "Nyangire Rebellion (1907) in Bunyoro ('I refuse') protested British imposition of Baganda chiefs/agents and forced use of Luganda in Bunyoro administration.",
                        "Lamogi Rebellion (1911–1912) led by Chief Awich of Payira (Acholi) used Guru Guru caves to resist forced British gun registration and unpaid colonial road labor.",
                        "Why early resistance failed militarily: superior Maxim machine guns, lack of unity among Ugandan kingdoms, collaboration by rivals, and devastating rinderpest/sleeping sickness epidemics."
                    ),
                    ugandaContext = "Kangai site in Dokolo District commemorates the historic alliance and capture of National Heroes Kabalega and Mwanga II.",
                    workedExample = "Collaborators vs Resistors (UCE Analysis):\n• Collaborators (e.g., Semei Kakungulu in Bukedi/Teso/Bugisu; Nuwa Mbaguta in Ankole): Adopted colonial administration to gain territory or protect kingdom status.\n• Resistors (Kabalega, Mwanga II, Chief Awich): Rejected loss of sovereignty, taxation, and disarmament despite military odds."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1900 Buganda Agreement", "Treaty signed 10 March 1900 by Sir Harry Johnston and Buganda Regents introducing Mailo land, Crown land, and Hut Tax."),
                KeyTerm("Mailo Land", "Square-mile private freehold estates allocated to Buganda's Kabaka, royals, and chiefs under the 1900 Agreement."),
                KeyTerm("Abarusura", "Omukama Kabalega's modernizing, rifle-equipped standing army in Bunyoro-Kitara."),
                KeyTerm("Nyangire Rebellion (1907)", "Bunyoro uprising rejecting imposed Baganda colonial chiefs and forced Luganda administration.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s2_t1_q1",
                    scenario = "A family in Luwero presents a historical land dispute: the title holder claims full ownership under a 1900 square-mile grant, while long-settled farming families claim customary bibanja occupancy rights on the same estate.",
                    question = "Which colonial treaty directly created this dual Mailo land tenure arrangement?",
                    options = listOf(
                        "The 1884 Berlin Act",
                        "The 1900 Buganda Agreement between Sir Harry Johnston and Buganda Regents",
                        "The 1955 Namirembe Agreement",
                        "The 1967 Republican Constitution"
                    ),
                    correctIndex = 1,
                    explanation = "The 1900 Buganda Agreement carved Buganda into private Mailo estates (~9,000 sq. miles) and British Crown land, creating landlord-bibanja tensions."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q2",
                    scenario = "In 1899, British troops backed by Sudanese and Baganda levies encircled a fortified camp at Kangai in Dokolo, capturing two former rival kings who had joined forces in a final guerrilla stand against foreign conquest.",
                    question = "Which two Ugandan leaders were captured together at Kangai and exiled to the Seychelles?",
                    options = listOf(
                        "Apollo Kaggwa and Semei Kakungulu",
                        "Omukama Kabalega of Bunyoro and Kabaka Mwanga II of Buganda",
                        "Chief Awich and Nuwa Mbaguta",
                        "Ignatius Musaazi and Benedicto Kiwanuka"
                    ),
                    correctIndex = 1,
                    explanation = "Kabalega and Mwanga II united in Lango against British conquest until their capture on 9 April 1899."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q3",
                    scenario = "In 1907, citizens across Masindi and Hoima refused to pay taxes or obey orders from chiefs sent from Mengo, demanding that only indigenous Banyoro officials administer their territory.",
                    question = "What was the name and root cause of this 1907 uprising?",
                    options = listOf(
                        "Lamogi Rebellion against railway construction",
                        "Nyangire Rebellion protesting Baganda sub-imperialism under British Indirect Rule",
                        "Bataka Riots against cotton prices",
                        "Mau Mau uprising against white highland settlers"
                    ),
                    correctIndex = 1,
                    explanation = "In the 1907 Nyangire ('I refuse') Rebellion, Banyoro resisted imposed Baganda chiefs and Luganda language policy."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q4",
                    scenario = "During a History seminar in Gulu, learners read how warriors took refuge inside the rocky Guru Guru caves in 1911–1912 after colonial officers ordered every household to surrender or register its hunting firearms.",
                    question = "Which Acholi leader and resistance movement is described in this scenario?",
                    options = listOf(
                        "Semei Kakungulu and the Bukedi campaign",
                        "Chief Awich and the Lamogi Rebellion",
                        "Omukama Kasagama and the Tooro Agreement",
                        "Stanislas Mugwanya and the Regency"
                    ),
                    correctIndex = 1,
                    explanation = "Chief Awich led the Lamogi Rebellion (1911–1912) from Guru Guru caves against forced disarmament and colonial labor."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q5",
                    scenario = "British diplomats in London debate whether to abandon Uganda in 1893 due to IBEACo bankruptcy, until strategic advisers warn that losing Lake Victoria could allow France or Germany to dam or control Egypt's water supply.",
                    question = "Which strategic imperative finally convinced Britain to declare the Uganda Protectorate in 1894?",
                    options = listOf(
                        "Mining gold in Karamoja",
                        "Controlling the headwaters of the River Nile to safeguard Egypt and the Suez Canal route to India",
                        "Establishing white settler ranches on Buganda swamps",
                        "Preventing Portuguese conquest from Angola"
                    ),
                    correctIndex = 1,
                    explanation = "Britain prioritized controlling the Nile basin so rival European powers could not threaten Egypt or the Suez Canal."
                )
            )
        ),
        StudyTopic(
            id = "his_s2_t2",
            subjectId = "history",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Colonial Economy, Uganda Railway & Social Developments",
            competency = "Evaluate the economic and social transformations caused by cash crops, the Uganda Railway, and missionary education.",
            textbookSource = "NCDC History & Political Education Learner's Book 2 (Ch. 4–5); Okoth, A History of Africa Vol. 1; Baroque History S2",
            summarySections = listOf(
                SummarySection(
                    heading = "The Uganda Railway & Peasant Cash Crop Economy",
                    overview = "Unlike Kenya's white-settler highlands, Uganda's colonial economy under Governor Hesketh Bell developed mainly around African peasant cash crops linked to Mombasa by the Uganda Railway.",
                    keyPoints = listOf(
                        "Uganda Railway (1896–1901 from Mombasa to Kisumu/Port Florence, later extended via Tororo–Jinja to Kampala in 1931) used ~32,000 Indian coolies; it ended human porterage, suppressed slave caravans, and slashed freight costs.",
                        "Cotton—distributed in 1903 by Kenneth Borup of the Uganda Company—and Robusta/Arabica coffee (Bugisu, Buganda, Busoga) made Uganda financially self-sustaining by 1914 and compelled peasants to earn cash for Hut/Poll taxes.",
                        "Non-African Asian and European firms dominated cotton ginning and coffee curing, prompting African farmers (led by Ignatius Musaazi and Baganda growers) to form cooperative unions and stage the 1945 & 1949 boycotts for fair prices and ginning rights.",
                        "Colonial infrastructure skewed heavily toward south-central Uganda (Buganda, Busoga, Bugisu) while Northern Uganda was often treated as a labor reserve for police, army, and southern plantations."
                    ),
                    ugandaContext = "Today's Uganda Railways revitalization and Bugisu Arabica Cooperative Union (BCU) trace directly to colonial transport and 1940s farmer mobilization.",
                    workedExample = "Economic Cause–Effect Chain (UCE Exam Skill):\n1. Hut & Poll Tax imposed → Peasants needed rupees/shillings.\n2. K. Borup supplies cotton seeds (1903) → Peasant cotton spreads.\n3. Uganda Railway reaches Kisumu/Jinja/Kampala → Bulk export to Lancashire textile mills becomes profitable.\n4. Monopoly Asian/European ginneries underpay farmers → 1945/1949 cooperative protests ignite early nationalism."
                ),
                SummarySection(
                    heading = "Missionary Education, Healthcare & Social Change",
                    overview = "Christian missionaries (CMS, Mill Hill Fathers, White Fathers, Verona Fathers) and later colonial grants pioneered formal literacy and modern hospitals alongside uneven regional access.",
                    keyPoints = listOf(
                        "Pioneer boarding schools—Namilyango (1902), Mengo High School (1903), Gayaza High School (1905), King's College Budo (1906), St. Mary's Kisubi (1906)—originally educated sons and daughters of chiefs before Makerere opened as a technical college in 1922.",
                        "Curriculum initially emphasized reading, writing, arithmetic (3Rs), religious instruction, and clerical/teaching skills rather than industrial engineering.",
                        "Healthcare milestones: Dr. Sir Albert Cook & Nurse Katharine Timpson opened Mengo Hospital (1897), pioneering midwifery training and combating the 1900–1906 sleeping sickness epidemic around Lake Victoria.",
                        "Social impacts: rise of a salaried African elite (clerks, teachers, doctors), decline in some indigenous crafts, rapid urbanization around Kampala/Jinja/Mbale, and early Muslim education disparities later addressed by Prince Badru Kakungulu (UMEA)."
                    ),
                    ugandaContext = "Mengo Hospital (1897) and Makerere University (1922) stand as century-old institutions shaping Uganda's medical and scholarly leadership.",
                    workedExample = "Evaluation of Colonial Social Services:\n• Strengths: Literacy, modern medicine (reducing sleeping sickness/smallpox), trained teachers and administrators.\n• Limitations: Denominational rivalry (Protestant vs Catholic), neglect of technical/industrial skills, and North–South regional inequality."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Uganda Railway", "Rail line built 1896–1901 (Mombasa–Kisumu) and extended to Kampala in 1931, unlocking Uganda's export economy."),
                KeyTerm("Kenneth Borup", "Uganda Company missionary-industrialist who introduced high-yield American upland cotton seeds in 1903."),
                KeyTerm("Cooperative Movement", "1940s Ugandan farmer unions demanding fair crop prices and African ownership of cotton ginneries."),
                KeyTerm("Sir Albert Cook", "Medical missionary who co-founded Mengo Hospital (1897) and pioneered tropical medicine in Uganda.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s2_t2_q1",
                    scenario = "In 1905, transporting a ton of cotton from Kampala to Mombasa by head-porters took months and cost more than the crop's market value, whereas by 1931 steam trains carried tons of bales straight from Jinja and Kampala to the coast in days.",
                    question = "How did extending the Uganda Railway transform Uganda's colonial economy?",
                    options = listOf(
                        "It ended all peasant cotton and coffee growing",
                        "It drastically lowered bulk transport costs, replaced porterage, and integrated Uganda into global export markets",
                        "It turned Uganda into a white-settler wheat colony",
                        "It stopped trade with Mombasa"
                    ),
                    correctIndex = 1,
                    explanation = "Rail linkage slashed transport costs, boosted cotton and coffee exports, and phased out expensive human caravan porterage."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q2",
                    scenario = "In 1949, cotton growers in Buganda withheld their harvest from private ginneries and petitioned the colonial Governor because middlemen fixed low farm-gate prices while blocking Africans from owning ginneries.",
                    question = "What institutional development grew out of these 1940s farmer protests?",
                    options = listOf(
                        "Abolition of cash crops in Uganda",
                        "Strengthening of African cooperative unions and legalization of African-owned ginneries",
                        "Creation of the 1900 Mailo estates",
                        "Return to cowrie-shell currency"
                    ),
                    correctIndex = 1,
                    explanation = "Farmer boycotts (1945, 1949) forced colonial reforms allowing African cooperatives like Bugisu and Uganda Growers to gin and market crops."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q3",
                    scenario = "Governor Hesketh Bell opposes plans by European settlers to seize huge tracts of Ugandan farmland like in Kenya's White Highlands, instead encouraging smallholders using seeds distributed in 1903.",
                    question = "Which crop became Uganda's earliest nationwide peasant export under this policy?",
                    options = listOf("Wheat", "Cotton (promoted by Kenneth Borup)", "Pyrethrum", "Sisal"),
                    correctIndex = 1,
                    explanation = "Cotton (1903) turned Uganda into a peasant-based cash-crop economy rather than a European settler-plantation colony."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q4",
                    scenario = "While reviewing colonial development maps from 1950, S2 students notice that nearly all major railways, paved roads, secondary boarding schools, and factories lay along the Jinja–Kampala–Entebbe belt.",
                    question = "What long-term national challenge did this colonial investment pattern leave behind?",
                    options = listOf(
                        "Over-industrialization of Karamoja",
                        "Regional socio-economic imbalance between southern Uganda and marginalized northern/northeastern districts",
                        "Too many engineering universities in West Nile",
                        "Shortage of agricultural soils in Buganda"
                    ),
                    correctIndex = 1,
                    explanation = "Concentrating roads, schools, and cash-crop buying centers in the south created enduring regional inequalities."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q5",
                    scenario = "During a medical history project, learners inspect 1902 patient ledgers written by hand on Namirembe Hill recording early sleeping-sickness cases and Uganda's first formal midwifery training.",
                    question = "Which pioneer doctor and hospital are documented in these archives?",
                    options = listOf(
                        "Dr. Sir Albert Cook at Mengo Hospital (1897)",
                        "Captain Frederick Lugard at Fort Edward",
                        "Sir Harry Johnston at Entebbe Botanical Gardens",
                        "Carl Peters at Old Kampala"
                    ),
                    correctIndex = 0,
                    explanation = "Dr. Sir Albert Cook founded Mengo Hospital in 1897 and kept pioneering clinical records of Ugandan diseases."
                )
            )
        ),
        StudyTopic(
            id = "his_s2_t3",
            subjectId = "history",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Structure of Uganda's Government & Local Governance",
            competency = "Explain the separation of powers across Executive, Legislature, and Judiciary, and describe Uganda's decentralized LC1–LC5 structure.",
            textbookSource = "NCDC History & Political Education Learner's Book 2 (Ch. 6–8); Constitution of Uganda (1995, Ch. 6–8 & Ch. 11); Local Governments Act Cap 243",
            summarySections = listOf(
                SummarySection(
                    heading = "Three Arms of Government & Checks and Balances",
                    overview = "Under Chapters 6, 7, and 8 of the 1995 Constitution, state authority in Uganda is separated into Legislature, Executive, and Judiciary so each branch checks the others and prevents dictatorship.",
                    keyPoints = listOf(
                        "Legislature (Parliament of Uganda, Ch. 6): headed by the Speaker; debates and enacts Acts of Parliament, approves national budgets/loans, vets presidential appointees, and oversees ministries via committees (e.g., PAC).",
                        "Executive (Ch. 7): headed by the President (Head of State, Head of Government, Commander-in-Chief), Vice President, Prime Minister, Cabinet Ministers, and civil service/security agencies; implements laws, runs public services, and conducts foreign policy.",
                        "Judiciary (Ch. 8): Supreme Court (highest appellate court led by Chief Justice), Court of Appeal / Constitutional Court, High Court, and Magistrates/Local Council Courts; resolves disputes and strikes down unconstitutional laws.",
                        "Checks & Balances in action: Parliament can override a presidential veto by two-thirds vote or censure a minister; Constitutional Court can annul unlawful Acts of Parliament; President appoints judges on recommendation of the Judicial Service Commission."
                    ),
                    ugandaContext = "Uganda's 11th Parliament includes directly elected constituency MPs, District Woman MPs, and special-interest representatives (UPDF, Youth, Workers, PWDs, Older Persons).",
                    workedExample = "Separation of Powers Scenario Trace:\n• Suppose Parliament passes a Bill restricting peaceful assembly.\n• Step 1 (Executive check): President may return the Bill to Parliament for reconsideration.\n• Step 2 (Judicial check): Even if assented to, citizens can petition the Constitutional Court under Art. 137, which can declare the law null and void."
                ),
                SummarySection(
                    heading = "Decentralization: Local Council (LC1–LC5) System",
                    overview = "Under Chapter 11 of the Constitution and the Local Governments Act (Cap 243), Uganda decentralizes political, administrative, and fiscal power to local councils from village to district/city level.",
                    keyPoints = listOf(
                        "Five-tier structure: LC1 (Village/Cell — Executive Committee of 9 members), LC2 (Parish/Ward — administrative unit), LC3 (Sub-county/Town Council/Municipal Division — lower local government with legislative power), LC4 (County/Municipality), LC5 (District/City Council — highest local government led by District Chairperson).",
                        "Political vs Technical wings at District (LC5): elected District Chairperson & Council set policy and pass ordinances, while appointed Chief Administrative Officer (CAO) is accounting officer heading technical staff (DEO, DHO, District Engineer).",
                        "Services delivered locally: UPE primary schools, Health Centre IIs/IIIs/IVs, feeder roads, safe rural water points, agricultural extension, and local revenue collection.",
                        "Benefits vs Challenges: faster responsiveness, citizen participation, and local accountability; challenges include narrow local tax bases, reliance on central government conditional grants, and occasional corruption."
                    ),
                    ugandaContext = "When students apply for passports, national IDs, or district bursaries, the LC1 Chairperson's stamp verifies local residency and community identity.",
                    workedExample = "District Council Governance Flow:\n• Policy & Ordinances: Elected LC5 Chairperson + Councillors (e.g., sub-county representatives).\n• Financial & Technical Execution: Chief Administrative Officer (CAO) + Sub-county Chiefs.\n• Central Liaison: Resident District Commissioner (RDC) represents the President and monitors central programs & security."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Separation of Powers", "Constitutional division of authority among Legislature, Executive, and Judiciary with mutual checks and balances."),
                KeyTerm("Constitutional Court", "Court of Appeal panel empowered under Article 137 to interpret the Constitution and annul invalid laws."),
                KeyTerm("Decentralization", "Transfer of planning, budgeting, and service delivery functions from central ministries to LC3/LC5 local governments."),
                KeyTerm("CAO", "Chief Administrative Officer, the top civil servant and accounting officer of a Ugandan district.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s2_t3_q1",
                    scenario = "Parliament passes an amendment restricting certain public meetings, and a coalition of Ugandan civil-society citizens believes the new law violates Article 29 of the 1995 Constitution.",
                    question = "Which judicial body has constitutional authority to hear their petition and annul the law if found inconsistent with the Constitution?",
                    options = listOf(
                        "The LC1 Village Court",
                        "The Constitutional Court (sitting as Court of Appeal)",
                        "The Cabinet Secretariat",
                        "The Sub-county LC3 Council"
                    ),
                    correctIndex = 1,
                    explanation = "Under Article 137, the Constitutional Court interprets the Constitution and can declare unconstitutional laws null and void."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q2",
                    scenario = "Residents of a sub-county in Kabarole report that a borehole repair grant sent from Kampala was diverted, and the District Council summons the official legally responsible for district funds and civil-service accounting.",
                    question = "Which district official serves as the technical head and chief accounting officer summoned by the council?",
                    options = listOf(
                        "The Speaker of Parliament",
                        "The Chief Administrative Officer (CAO)",
                        "The Chief Justice",
                        "The LC1 Defence Secretary"
                    ),
                    correctIndex = 1,
                    explanation = "The CAO is the appointed technical head and accounting officer overseeing district budgets and civil servants."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q3",
                    scenario = "During a civic workshop in Mbale City, citizens confuse the roles of the elected LC5/City Mayor, the CAO, and the Resident District/City Commissioner (RDC/RCC).",
                    question = "Which option accurately states the distinct constitutional role of the RDC/RCC?",
                    options = listOf(
                        "Writing Supreme Court judgments",
                        "Representing the President in the district, monitoring government programs, and chairing district security",
                        "Serving as elected chairperson of every LC1 village",
                        "Auditing private bank accounts"
                    ),
                    correctIndex = 1,
                    explanation = "The RDC represents the President at district level, oversees implementation of central government programs, and chairs the District Security Committee."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q4",
                    scenario = "A community in Tororo needs a new local bylaw banning open grazing near town markets, while an individual family needs a residency recommendation letter for a student's NIRA registration.",
                    question = "Which pair of Local Council levels handles the bylaw and the residency letter respectively?",
                    options = listOf(
                        "LC1 makes national Acts; Supreme Court issues letters",
                        "LC3/LC5 Council passes local bylaws/ordinances; LC1 Village Committee issues residency verification",
                        "LC2 passes national taxes; Parliament stamps residency letters",
                        "LC4 runs UPE schools; Cabinet signs ID forms"
                    ),
                    correctIndex = 1,
                    explanation = "LC3/LC5 are corporate local governments empowered to pass bylaws/ordinances, while LC1 village councils verify local residents."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q5",
                    scenario = "After Parliament's Public Accounts Committee (PAC) exposes misappropriation of road funds by a ministry, MPs collect signatures to question and remove the responsible Cabinet Minister.",
                    question = "Which democratic principle is demonstrated by Parliament holding the Executive accountable?",
                    options = listOf(
                        "Indirect Rule",
                        "Checks and balances under Separation of Powers",
                        "Unitary dictatorship",
                        "Customary arbitration"
                    ),
                    correctIndex = 1,
                    explanation = "Parliamentary oversight and ministerial censure demonstrate legislative checks on executive authority."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "his_s3_t1",
            subjectId = "history",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Rise of Nationalism & Uganda's Road to Independence (1962)",
            competency = "Trace factors behind Ugandan nationalism, political parties (UNC, DP, UPC, KY), and the constitutional steps to October 9, 1962.",
            textbookSource = "NCDC History & Political Education Learner's Book 3 (Ch. 1–2); Apolo Nsibambi, National Integration in Uganda; Fountain History S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Catalysts of Nationalism & Political Parties (1945–1960)",
                    overview = "After WWII, returning King's African Rifles veterans, Makerere-educated elites, cooperative farmers, and urban workers challenged colonial exclusion in the Legislative Council (LEGCO).",
                    keyPoints = listOf(
                        "1945 & 1949 Bataka/Farmers' riots demanded African representation in LEGCO, democratic Bataka voice, and end to Asian/British monopoly over cotton ginning; first 3 Africans joined LEGCO in 1945 (Kawalya Kaggwa, Yekonia Zirabamuzaale, Petero Nyangabyaki).",
                        "2 March 1952: Ignatius Kangave Musaazi and Abubakar Kakyama Mayanja founded the Uganda National Congress (UNC), Uganda's first mass national party advocating 'Self-Government Now'.",
                        "1953–1955 Kabaka Crisis: Governor Sir Andrew Cohen deported Kabaka Edward Muteesa II to London (30 Nov 1953) after he opposed the proposed East African Federation and demanded Buganda's separate independence—uniting Ugandans until the 1955 Namirembe Agreement restored him as a constitutional monarch.",
                        "Party evolution: Democratic Party (DP, founded 1954/1956, led by Benedicto Kiwanuka); Uganda People's Congress (UPC, formed 1960 by Milton Obote merging UPC/Obote wing of UNC and UPU); Kabaka Yekka (KY, formed 1961 to safeguard Buganda's throne/federalism)."
                    ),
                    ugandaContext = "Musaazi Hall and Namirembe remain landmarks recalling how organized civic protests and constitutional negotiation won freedom without mass bloodshed.",
                    workedExample = "Timeline of Major Parties (1952–1962):\n• 1952 UNC (I.K. Musaazi) — First nationalist party across regions.\n• 1954/56 DP (M. Mugwanya / B. Kiwanuka) — Strong in Catholic & nationalist constituencies.\n• 1960 UPC (A.M. Obote) — Dominant across northern/eastern/western regions.\n• 1961 KY (Buganda loyalists) — Allied with UPC in 1962 elections."
                ),
                SummarySection(
                    heading = "Constitutional Conferences & Independence (9 October 1962)",
                    overview = "Following the Wild Committee (1959) and Munster Commission (1961), Lancaster House Conferences in London resolved election rules and federal/semi-federal statuses leading to 1962 Independence.",
                    keyPoints = listOf(
                        "March 1961 elections (boycotted by Mengo loyalists) saw DP win; Benedicto Kiwanuka became Uganda's first Chief Minister and led internal self-government on 1 March 1962.",
                        "First & Second Lancaster House Conferences (Sept–Oct 1961 & June 1962) agreed on full federal status for Buganda, semi-federal status for Ankole, Bunyoro, Tooro, and Busoga, and a referendum on the 'Lost Counties'.",
                        "April 1962 general elections: UPC (37 seats) allied with KY (21 indirectly elected Buganda seats) defeating DP (24 seats); Apollo Milton Obote became Prime Minister.",
                        "At midnight on 9 October 1962 at Kololo Ceremonial Grounds, Uganda raised its national flag designed by Grace Ibingira; in October 1963 Sir Edward Muteesa II became Uganda's first non-executive President."
                    ),
                    ugandaContext = "Kololo Independence Grounds hosts Uganda's annual October 9 celebration honoring the peaceful constitutional transfer of power.",
                    workedExample = "Why UPC–KY Alliance Won April 1962:\n• DP held broad national support but faced Buganda Mengo opposition.\n• UPC needed Buganda's 21 parliamentary seats; KY sought guarantees for the Kabakaship and Mailo land.\n• Together UPC (37) + KY (21) = 58/82 seats, forming the Independence government."
                )
            ),
            keyTerms = listOf(
                KeyTerm("UNC (1952)", "Uganda National Congress, founded by Ignatius Musaazi as Uganda's pioneer nationwide political party."),
                KeyTerm("1953–55 Kabaka Crisis", "Deportation of Sir Edward Muteesa II by Governor Andrew Cohen, galvanizing anti-colonial nationalism until the Namirembe Agreement."),
                KeyTerm("Lancaster Conferences", "1961 and 1962 London constitutional talks that drafted Uganda's Independence Constitution."),
                KeyTerm("UPC–KY Alliance", "Coalition between Milton Obote's UPC and Buganda's Kabaka Yekka that won the April 1962 elections.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s3_t1_q1",
                    scenario = "In November 1953, Buganda's Lukiiko rejects plans to merge Uganda into an East African Federation, prompting Governor Sir Andrew Cohen to put Kabaka Muteesa II on a plane to exile in London.",
                    question = "How did this crisis unintentionally strengthen Uganda's broader independence movement?",
                    options = listOf(
                        "It dissolved all Ugandan political parties permanently",
                        "It aroused intense anti-colonial solidarity across Uganda and forced Britain into the 1955 Namirembe constitutional reforms",
                        "It convinced Ugandans to join Kenya as one colony",
                        "It ended cotton farming across Buganda"
                    ),
                    correctIndex = 1,
                    explanation = "Deporting the Kabaka alienated moderates, united nationalist sentiment, and led to the 1955 Namirembe Agreement accelerating self-rule."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q2",
                    scenario = "While organizing a 'Heroes of Independence' exhibition at your school, one group prepares a profile of a lawyer who led the Democratic Party to victory in March 1961 and served as Uganda's first Chief Minister before full independence.",
                    question = "Which Ugandan nationalist belongs on that poster?",
                    options = listOf("Ignatius Musaazi", "Benedicto Kiwanuka", "Grace Ibingira", "Apollo Kaggwa"),
                    correctIndex = 1,
                    explanation = "Benedicto Kiwanuka led DP to win the March 1961 elections and became Uganda's first Chief Minister (internal self-government March 1962)."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q3",
                    scenario = "A retired Ugandan soldier recalls serving with the King's African Rifles in Burma during WWII, watching British soldiers bleed and suffer alongside Indians organizing for independence.",
                    question = "How did WWII service change veterans' political outlook upon returning to Uganda?",
                    options = listOf(
                        "They demanded permanent colonial rule",
                        "It shattered the myth of European invincibility and inspired them to demand freedom and equality at home",
                        "They refused to join cooperatives",
                        "They migrated permanently to Europe"
                    ),
                    correctIndex = 1,
                    explanation = "WWII veterans realized colonial powers were neither invincible nor infallible, energizing post-1945 nationalist movements."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q4",
                    scenario = "Delegates in London in 1961–1962 face a major dilemma: Buganda demands full federal powers, kingdoms like Bunyoro demand return of Buyaga and Bugangaizi ('Lost Counties'), and nationalists want a united sovereign state.",
                    question = "Which compromise enabled Independence on 9 October 1962?",
                    options = listOf(
                        "Abolishing all kingdoms before 1962",
                        "The Lancaster House Constitution granting federal/semi-federal statuses and scheduling a post-independence referendum on the Lost Counties",
                        "Dividing Uganda into four separate countries",
                        "Postponing independence until 1995"
                    ),
                    correctIndex = 1,
                    explanation = "The Lancaster House conferences balanced Buganda's federal status, semi-federal kingdom safeguards, and a future Lost Counties referendum."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q5",
                    scenario = "In April 1962, DP wins 24 parliamentary seats, UPC wins 37, and Buganda's Lukiiko selects 21 Kabaka Yekka representatives.",
                    question = "Which political outcome resulted from this seat distribution?",
                    options = listOf(
                        "DP formed a solo majority government",
                        "UPC and KY formed a coalition government with Apollo Milton Obote as Prime Minister at Independence",
                        "Sir Andrew Cohen became Prime Minister",
                        "Uganda delayed elections until 1966"
                    ),
                    correctIndex = 1,
                    explanation = "The UPC–KY coalition held 58 seats, making Milton Obote Prime Minister when Uganda gained independence on 9 October 1962."
                )
            )
        ),
        StudyTopic(
            id = "his_s3_t2",
            subjectId = "history",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Post-Independence Uganda (1962–1986) & Constitutionalism",
            competency = "Analyze political crises between 1966 and 1985, economic decline in the 1970s, and post-1986 constitutional restoration.",
            textbookSource = "NCDC History & Political Education Learner's Book 3 (Ch. 3–5); A.B.K. Kasozi, The Social Origins of Violence in Uganda; Fountain S3",
            summarySections = listOf(
                SummarySection(
                    heading = "1966 Crisis, 1971 Coup & Liberation Struggles (1962–1986)",
                    overview = "Fragile coalition politics, ethnicized security forces, and constitutional abrogations plunged Uganda into two decades of political turmoil between 1966 and 1986.",
                    keyPoints = listOf(
                        "1964 Lost Counties referendum returned Buyaga & Bugangaizi to Bunyoro, fracturing the UPC–KY alliance; the 1966 Gold Scandal & arrest of five ministers led Prime Minister Obote to suspend the 1962 Constitution, order the May 1966 attack on Mengo Palace, and enact the 1967 Republican Constitution abolishing all kingdoms.",
                        "25 January 1971: Maj. Gen. Idi Amin overthrew Obote while Obote attended a Commonwealth Summit in Singapore; Amin ruled by decree, suspended Parliament, and waged the 1972 'Economic War' expelling ~60,000–80,000 Asians—causing factory collapse, acute scarcity (magendo black market), infrastructure decay, and severe human rights violations.",
                        "April 1979: Combined UNLF and Tanzanian TPDF forces liberated Kampala after Amin invaded Tanzania's Kagera Salient (1978); short-lived governments of Yusuf Lule (68 days), Godfrey Binaisa, and Paul Muwanga's Military Commission followed.",
                        "Disputed December 1980 elections triggered armed liberation struggles (1981–1986 Luwero Triangle war led by Yoweri Museveni's NRA/NRM, alongside Obote II's July 1985 overthrow by Gen. Tito Okello Lutwa), culminating in NRM victory on 26 January 1986."
                    ),
                    ugandaContext = "Studying 1966–1986 highlights why civilian supremacy over the military, respect for term/constitutional limits, and merit-based economic management protect national stability.",
                    workedExample = "Chronology of Crises (1964–1986):\n• 1964: Lost Counties referendum strains UPC–KY.\n• 1966–67: Mengo Crisis → Pigeonhole & 1967 Republican Constitutions.\n• 1971–79: Idi Amin regime; 1972 Asian expulsion → Economic collapse.\n• 1979–85: Liberation → Disputed 1980 vote → Luwero guerrilla war → 1986 NRM reform."
                ),
                SummarySection(
                    heading = "1995 Constitution & National Reconstruction",
                    overview = "Beginning in 1986, Uganda rebuilt physical infrastructure, liberalized trade, introduced Universal Primary Education (1997), and enacted a citizen-driven Constitution in 1995.",
                    keyPoints = listOf(
                        "Justice Benjamin Odoki's Constitutional Commission (1989–1993) gathered over 25,000 citizen memoranda across Uganda before an elected Constituent Assembly (CA, 1994–1995) debated and promulgated the 8 October 1995 Constitution.",
                        "1993 Cultural Leaders Statute and Article 246 restored Buganda, Bunyoro, Tooro, and Busoga cultural institutions strictly as non-partisan heritage bodies forbidden from party politics.",
                        "Constitutional innovations: Independent Uganda Human Rights Commission (UHRC), Inspectorate of Government (IGG) to fight corruption, Decentralization (LC1–LC5), and affirmative action seats for Women, Youth, Workers, and PWDs.",
                        "Economic & social recovery: returning expropriated Asian properties (1990s) restored investor confidence, macroeconomic stability curbed hyperinflation, and UPE (1997)/USE (2007) expanded literacy."
                    ),
                    ugandaContext = "Because citizens directly submitted views to the Odoki Commission, Uganda's 1995 Constitution enjoys deeper popular legitimacy than the imposed 1966 'Pigeonhole' Constitution.",
                    workedExample = "1967 vs 1995 Constitution (UCE Comparison):\n• Drafting: 1967 debated by an un-mandated Parliament after 1966 crisis vs 1995 drafted after nationwide Odoki consultations & elected Constituent Assembly.\n• Kingdoms: Abolished in 1967 vs Restored as non-partisan cultural institutions in 1995 (Art. 246).\n• Rights Protection: Weakly checked vs Protected by Bill of Rights + Art. 44 + UHRC."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1967 Constitution", "Republican Constitution that abolished Uganda's kingdoms and concentrated power in an executive President."),
                KeyTerm("Economic War (1972)", "Idi Amin's expulsion of Asians and confiscation of enterprises, causing severe shortages, inflation, and magendo."),
                KeyTerm("Odoki Commission", "Constitutional Commission (1989–1993) that consulted Ugandans nationwide ahead of the 1995 Constitution."),
                KeyTerm("Article 246", "1995 Constitutional provision restoring traditional/cultural leaders while barring them from partisan politics.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s3_t2_q1",
                    scenario = "Elderly traders in Jinja recall how in 1972 sugar, soap, paraffin, and cooking oil vanished from shelves, factories broke down for lack of spare parts, and people bought basic items secretly at inflated 'magendo' prices.",
                    question = "Which government policy directly triggered this 1970s economic breakdown?",
                    options = listOf(
                        "The 1997 Universal Primary Education program",
                        "Idi Amin's 1972 Economic War expelling skilled Asian industrialists and traders without experienced replacements",
                        "The 1955 Namirembe Agreement",
                        "The creation of the East African e-Passport"
                    ),
                    correctIndex = 1,
                    explanation = "Abruptly expelling ~60,000–80,000 Asians and handing factories to untrained cronies crippled manufacturing, tax revenues, and supply chains."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q2",
                    scenario = "During a parliamentary simulation, S3 students compare Uganda's April 1966 'Pigeonhole Constitution'—which MPs were told to accept before even reading it—with the process used between 1989 and 1995.",
                    question = "Why is the 1995 Constitution regarded as far more participatory and legitimate?",
                    options = listOf(
                        "It was written secretly by foreign diplomats in London",
                        "The Odoki Commission gathered views across Uganda's districts and an elected Constituent Assembly publicly debated every article",
                        "Only army officers were allowed to vote on it",
                        "It banned all local councils"
                    ),
                    correctIndex = 1,
                    explanation = "Nationwide consultations by the Odoki Commission and debate by an elected Constituent Assembly grounded the 1995 Constitution in popular participation."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q3",
                    scenario = "A cultural minister from a restored Ugandan kingdom asks whether the traditional monarch may endorse a parliamentary candidate and campaign on a political party platform during general elections.",
                    question = "How does Article 246 of the 1995 Constitution govern this situation?",
                    options = listOf(
                        "It makes cultural leaders automatic Prime Ministers",
                        "It prohibits traditional or cultural leaders from joining or participating in partisan politics",
                        "It abolishes cultural institutions again",
                        "It orders cultural leaders to run the Electoral Commission"
                    ),
                    correctIndex = 1,
                    explanation = "Article 246 restored cultural institutions to promote heritage and development while strictly forbidding partisan political activity."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q4",
                    scenario = "In 1964, voters in Buyaga and Bugangaizi voted overwhelmingly in a constitutional referendum to leave Buganda and rejoin Bunyoro, triggering fierce political tension inside the ruling coalition.",
                    question = "What political chain reaction followed the 1964 Lost Counties referendum and the 1966 crisis?",
                    options = listOf(
                        "Buganda and Bunyoro merged into one federal state",
                        "The UPC–KY alliance collapsed, troops stormed Mengo in 1966, and the 1967 Republican Constitution abolished kingdoms",
                        "Uganda returned to British rule",
                        "Idi Amin restored Buganda's monarchy in 1966"
                    ),
                    correctIndex = 1,
                    explanation = "The referendum fractured UPC–KY trust, culminating in the 1966 Mengo Crisis and the 1967 abolition of Uganda's kingdoms."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q5",
                    scenario = "A young female graduate with a visual impairment wants to compete for a leadership seat representing marginalized groups under Uganda's post-1995 parliamentary framework.",
                    question = "Which constitutional principle explicitly secures seats in Uganda's Parliament for women, youth, workers, and PWDs?",
                    options = listOf(
                        "Indirect Rule",
                        "Affirmative Action representation",
                        "Tied Foreign Aid",
                        "Single-party military decree"
                    ),
                    correctIndex = 1,
                    explanation = "The 1995 Constitution embeds affirmative action seats for Women, Youth, Workers, Persons with Disabilities, and Older Persons."
                )
            )
        ),
        StudyTopic(
            id = "his_s3_t3",
            subjectId = "history",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Pan-Africanism, African Liberation & Regional Integration (EAC / AU)",
            competency = "Evaluate Pan-Africanism's role in decolonizing Africa and assess successes and challenges of the EAC and African Union.",
            textbookSource = "NCDC History & Political Education Learner's Book 3 (Ch. 6–8); EAC Treaty (1999); AU Constitutive Act (2002)",
            summarySections = listOf(
                SummarySection(
                    heading = "Pan-Africanism, OAU (1963) & African Union (2002)",
                    overview = "Pan-Africanism united Africans on the continent and in the diaspora to defeat colonialism and apartheid and pursue continental economic and political solidarity.",
                    keyPoints = listOf(
                        "Foundational figures & milestones: Henry Sylvester Williams (1900 London Conference), W.E.B. Du Bois, Marcus Garvey, and the landmark 1945 Manchester (5th) Pan-African Congress featuring Kwame Nkrumah and Jomo Kenyatta demanding immediate independence.",
                        "25 May 1963: 32 independent states founded the Organization of African Unity (OAU) in Addis Ababa; its Liberation Committee backed armed/diplomatic liberation of Angola, Mozambique, Zimbabwe, Namibia, and anti-apartheid South Africa (1994).",
                        "OAU limitations: strict 'non-interference in internal affairs' failed to stop civil wars, coups, or the 1994 Rwandan Genocide.",
                        "9 July 2002 (Durban): OAU transformed into the African Union (AU, 55 member states) under a new Constitutive Act permitting AU intervention in grave crimes (genocide, war crimes), backed by the Peace & Security Council, AfCFTA (African Continental Free Trade Area), and Agenda 2063."
                    ),
                    ugandaContext = "Uganda has deployed UPDF peacekeepers under AU missions in Somalia (AMISOM/ATMIS) and supports AfCFTA market integration.",
                    workedExample = "OAU (1963) vs AU (2002) Shift:\n• OAU Mandate: Decolonization + strict non-interference in member states.\n• AU Mandate: Economic integration (AfCFTA), African Peer Review Mechanism (APRM), and 'non-indifference' peacekeeping to halt genocide/atrocities."
                ),
                SummarySection(
                    heading = "The East African Community (EAC): 1967 Collapse & 1999 Revival",
                    overview = "Regional integration pools East Africa's markets, transport corridors, and skilled labour to lower costs for landlocked countries like Uganda.",
                    keyPoints = listOf(
                        "Original EAC (1967–1977: Uganda, Kenya, Tanzania) shared EAA airways, Railways, Harbours, and Posts, but collapsed in 1977 over unequal industrial concentration in Kenya, capitalist vs socialist (Ujamaa) rivalry, and personal hostility between Idi Amin and Julius Nyerere.",
                        "Revived EAC Treaty signed 30 November 1999 (entered force 7 July 2000) has expanded to 8 Partner States: Uganda, Kenya, Tanzania, Rwanda, Burundi, South Sudan, DRC, and Somalia.",
                        "Four pillars of EAC integration: Customs Union (2005 — Common External Tariff), Common Market (2010 — free movement of goods, labour, capital, services, East African e-Passport), Monetary Union (planned), and Political Federation.",
                        "Tangible gains & hurdles: One-Stop Border Posts (Busia, Malaba, Elegu, Mutukula), Single Customs Territory, and EALA legislation in Arusha; persistent challenges include non-tariff barriers (NTBs), overlapping memberships (COMESA/SADC), and intermittent bilateral trade bans."
                    ),
                    ugandaContext = "Because Uganda is landlocked, smooth EAC corridor links to Mombasa and Dar es Salaam directly determine fuel, cement, and coffee export prices.",
                    workedExample = "EAC Integration Ladder (Exam Mnemonic: C-C-M-P):\n1. Customs Union (2005): Zero internal tariffs + shared Common External Tariff.\n2. Common Market (2010): Free movement of workers, students, capital & right of residence.\n3. Monetary Union: Converged inflation/fiscal rules toward a single currency.\n4. Political Federation: Ultimate shared East African governance."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1945 Manchester Congress", "Milestone Pan-African gathering attended by Nkrumah and Kenyatta demanding immediate end to colonial rule."),
                KeyTerm("AfCFTA", "African Continental Free Trade Area spearheaded by the AU to create a single African market for goods and services."),
                KeyTerm("One-Stop Border Post", "Joint border facility (e.g., Busia, Malaba) where two EAC countries clear cargo and travelers in one stop."),
                KeyTerm("Non-Tariff Barrier (NTB)", "Non-tax obstacle—such as extra weighbridges, bans, or slow permits—that impedes cross-border EAC trade.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s3_t3_q1",
                    scenario = "A Ugandan dairy processor in Mbarara exports packed milk across Kenya's border free of import duties, yet Kenyan county inspectors hold the trucks for six days demanding duplicate lab certificates already issued by UNBS.",
                    question = "How do EAC trade economists classify the extra inspection delay hurting this Ugandan exporter?",
                    options = listOf(
                        "A Monetary Union benefit",
                        "A Non-Tariff Barrier (NTB) undermining the EAC Common Market",
                        "An AfCFTA tariff reduction",
                        "A One-Stop Border Post improvement"
                    ),
                    correctIndex = 1,
                    explanation = "Non-tariff barriers—such as duplicate standards tests, sudden bans, or roadblocks—restrict trade even when customs tariffs are 0%."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q2",
                    scenario = "In 1977, East African Airways planes are grounded, shared railway operations split, and border gates between Kenya and Tanzania shut amid accusations that Nairobi hosted most regional factories while Kampala and Dar es Salaam leaders clashed.",
                    question = "Which combination of factors best explains the collapse of the 1967 East African Community?",
                    options = listOf(
                        "Adoption of the East African e-Passport",
                        "Perceived unequal sharing of industrial benefits, ideological divergence (capitalism vs Ujamaa), and Idi Amin–Julius Nyerere hostility",
                        "Joining of Somalia and DRC",
                        "Over-funding of the East African Legislative Assembly"
                    ),
                    correctIndex = 1,
                    explanation = "Uneven industrial gains, ideological clashes, and Amin–Nyerere political tensions fractured the original EAC in 1977."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q3",
                    scenario = "While reviewing why the OAU was replaced in 2002, S3 learners read case studies showing the OAU stood helpless during brutal civil conflicts in the 1970s–1990s because its Charter banned intervening inside sovereign states.",
                    question = "Which crucial reform did the African Union (AU) Constitutive Act introduce to address this weakness?",
                    options = listOf(
                        "Banning peacekeeping forces across Africa",
                        "The right of the AU to intervene in a member state in grave circumstances such as genocide and war crimes ('non-indifference')",
                        "Moving AU headquarters to London",
                        "Ending all diplomatic talks with Europe"
                    ),
                    correctIndex = 1,
                    explanation = "Article 4(h) of the AU Constitutive Act shifted Africa from OAU's non-interference to 'non-indifference' regarding genocide and crimes against humanity."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q4",
                    scenario = "Before 2016, maize traders crossing from Tororo into Kenya queued twice—first for Ugandan customs and immigration, then kilometers away for Kenyan clearance—often taking three days.",
                    question = "Which EAC infrastructure reform at Malaba and Busia cut clearance times to hours?",
                    options = listOf(
                        "Closure of rural feeder roads",
                        "Establishment of joint One-Stop Border Posts (OSBPs)",
                        "Replacing shillings with gold bars",
                        "Banning cross-border trucking"
                    ),
                    correctIndex = 1,
                    explanation = "OSBPs house Ugandan and Kenyan customs, immigration, and standards teams under one roof for single-stop clearance."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q5",
                    scenario = "A Ugandan software engineer is hired by a firm in Kigali and enters Rwanda using her blue East African e-Passport without paying for a work visa under regional labor protocols.",
                    question = "Which pillar of the revived EAC integration framework makes this cross-border employment legal?",
                    options = listOf(
                        "The EAC Common Market Protocol (2010)",
                        "The 1945 Manchester Declaration",
                        "The 1900 Buganda Agreement",
                        "The League of Nations Mandate"
                    ),
                    correctIndex = 0,
                    explanation = "The EAC Common Market Protocol guarantees free movement of labor, persons, services, and capital across partner states."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "his_s4_t1",
            subjectId = "history",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "World History Impacts: World Wars, Cold War & UN",
            competency = "Analyze how World War I, World War II, and the Cold War reshaped Africa and evaluate the United Nations' global peacekeeping role.",
            textbookSource = "NCDC History & Political Education Learner's Book 4 (Ch. 1–3); Fountain Modern World History; UN Charter & Uganda Refugee Act (2006)",
            summarySections = listOf(
                SummarySection(
                    heading = "Impact of WWI (1914–1918) & WWII (1939–1945) on East Africa",
                    overview = "Although triggered in Europe, both World Wars drew East African troops, food supplies, and territories directly into global conflict and reshaped colonial politics.",
                    keyPoints = listOf(
                        "In WWI, Uganda and Kenya became supply bases for Britain's campaign against Paul von Lettow-Vorbeck in German East Africa; over 150,000 East Africans served in the King's African Rifles (KAR) and Carrier Corps, suffering heavy casualties from combat and disease.",
                        "Versailles Settlement (1919): Germany lost all colonies; German East Africa became Tanganyika under British League of Nations Mandate (Ruanda-Urundi went to Belgium).",
                        "In WWII, Ugandan KAR regiments fought in Italian East Africa (Ethiopia), Madagascar, North Africa, and Burma (against Japan); wartime Britain relied heavily on Ugandan cotton/coffee and introduced marketing boards.",
                        "Post-WWII catalytic effect: weakened Britain and France faced U.S./Soviet anti-colonial pressure and the 1941 Atlantic Charter's self-determination clause, empowering returning African veterans to lead nationalism."
                    ),
                    ugandaContext = "The Jinja and Kampala War Memorials honor Ugandan KAR soldiers and Carrier Corps porters whose sacrifices accelerated the end of European empires.",
                    workedExample = "WWI vs WWII Outcomes for East Africa:\n• WWI (1914–18): Changed colonial map (German East Africa → British Tanganyika Mandate), devastated rural labor via Carrier Corps.\n• WWII (1939–45): Exposed European weakness, trained African NCOs/veterans in Burma/Egypt, unleashed unstoppable post-1945 independence movements."
                ),
                SummarySection(
                    heading = "The Cold War (1947–1991), Non-Alignment & United Nations",
                    overview = "After WWII, ideological rivalry between the USA (capitalist democracy) and USSR (communist one-party state) turned Africa into a proxy arena while the United Nations promoted collective peace and humanitarian aid.",
                    keyPoints = listOf(
                        "Cold War impacts in Africa: superpower arms and aid fueled proxy wars (Congo Crisis 1960, Angola, Ethiopia–Somalia Ogaden War) and propped up dictators in exchange for ideological loyalty.",
                        "Non-Aligned Movement (NAM, inspired by 1955 Bandung Conference & founded 1961 in Belgrade by Nehru, Tito, Nasser, Nkrumah, Sukarno): enabled newly independent African nations to guard sovereignty without joining NATO or Warsaw Pact.",
                        "United Nations (founded 24 October 1945, San Francisco Charter): Security Council (5 veto-holding permanent members: USA, UK, France, Russia, China + 10 rotating), General Assembly, ICJ (The Hague), plus specialized agencies: UNHCR, UNICEF, WHO, UNESCO, WFP, FAO.",
                        "Uganda & Global Solidarity: Uganda's Refugee Act (2006) partners with UNHCR/WFP to host over 1.6 million refugees (South Sudan, DRC, Somalia) with land plots, work rights, and access to public schools—and Kampala hosted the 19th NAM & G77+China Summits in January 2024."
                    ),
                    ugandaContext = "Settlements like Bidi Bidi (Yumbe), Nakivale (Isingiro), and Kyangwali exemplify Uganda's globally praised self-reliance refugee model.",
                    workedExample = "Matching UN Agencies to Ugandan Development:\n• UNHCR & WFP: Emergency food, shelter, and livelihood plots at Nakivale & Bidi Bidi.\n• WHO & UNICEF: Malaria/polio immunization campaigns and safe school water.\n• UNESCO: Preserving Kasubi Tombs & Rwenzori Mountains as World Heritage Sites."
                )
            ),
            keyTerms = listOf(
                KeyTerm("League of Nations Mandate", "Post-WWI system transferring German East Africa (Tanganyika) to British administration in 1919."),
                KeyTerm("Atlantic Charter (1941)", "Roosevelt–Churchill declaration affirming the right of all peoples to choose their own government."),
                KeyTerm("Non-Aligned Movement", "Global coalition of post-colonial states refusing military alliances with either USA or USSR during the Cold War."),
                KeyTerm("UNHCR", "United Nations refugee agency partnering with Uganda's Office of the Prime Minister to protect displaced populations.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s4_t1_q1",
                    scenario = "In 1919, delegates in Paris strip defeated Germany of its overseas territories. Tanganyika is placed under British oversight with annual reporting duties to an international body in Geneva, while Ruanda-Urundi goes to Belgium.",
                    question = "Under which international legal arrangement was Tanganyika administered after WWI?",
                    options = listOf(
                        "An EAC Common Market Protocol",
                        "A League of Nations Mandate",
                        "The 1900 Buganda Agreement",
                        "The Non-Aligned Movement"
                    ),
                    correctIndex = 1,
                    explanation = "Under the 1919 Treaty of Versailles, former German East Africa became Tanganyika under a League of Nations Mandate entrusted to Britain."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q2",
                    scenario = "In the 1970s, rival superpowers ship weapons to opposing regimes in the Horn of Africa and Southern Africa, pressuring newly independent African presidents to host foreign military bases in return for loans.",
                    question = "Which Cold War strategy did African leaders adopt following the 1955 Bandung and 1961 Belgrade meetings to safeguard independence?",
                    options = listOf(
                        "Joining the Warsaw Pact permanently",
                        "Non-Alignment (joining the Non-Aligned Movement)",
                        "Re-joining the British Empire",
                        "Abolishing the Organization of African Unity"
                    ),
                    correctIndex = 1,
                    explanation = "The Non-Aligned Movement allowed African states to cooperate economically with both blocs while guarding political sovereignty."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q3",
                    scenario = "Following sudden fire damage at Kampala's historic Kasubi Royal Tombs, Ugandan heritage officials collaborate with an international agency specializing in safeguarding World Heritage sites, science, and education.",
                    question = "Which United Nations specialized agency leads this cultural heritage restoration partnership?",
                    options = listOf("WHO", "UNESCO", "IMF", "NATO"),
                    correctIndex = 1,
                    explanation = "UNESCO (UN Educational, Scientific and Cultural Organization) safeguards listed World Heritage Sites such as Kasubi Tombs."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q4",
                    scenario = "A delegation of foreign diplomats visits Bidi Bidi Settlement in Yumbe District and marvels that refugees from South Sudan receive small farming plots, freedom of movement, and shared Ugandan primary schools rather than closed detention camps.",
                    question = "Which national law and UN partner underpin Uganda's progressive refugee-hosting model?",
                    options = listOf(
                        "The 1900 Crown Land Ordinance and IBEACo",
                        "Uganda's Refugee Act (2006) implemented with UNHCR and WFP",
                        "The 1967 Constitution and League of Nations",
                        "The Berlin Conference Act"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's 2006 Refugee Act and Settlement Transformative Agenda partner with UNHCR and WFP to promote refugee self-reliance."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q5",
                    scenario = "Even when fourteen of fifteen UN Security Council members vote for an urgent resolution to halt a brutal foreign invasion, a single permanent member casts a 'No' vote and stops the resolution from taking legal effect.",
                    question = "Which structural criticism of the United Nations does this scenario expose?",
                    options = listOf(
                        "African countries hold too many permanent seats",
                        "The veto power held by the five permanent Security Council members (USA, UK, France, Russia, China) can paralyze collective action",
                        "The General Assembly controls all armies",
                        "WHO refuses to cooperate with UNICEF"
                    ),
                    correctIndex = 1,
                    explanation = "P5 veto power in the UN Security Council often blocks decisive intervention whenever major powers' interests clash."
                )
            )
        ),
        StudyTopic(
            id = "his_s4_t2",
            subjectId = "history",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Conflict Resolution, Peacebuilding & Patriotism",
            competency = "Apply negotiation, mediation, arbitration, and Ugandan traditional reconciliation mechanisms to resolve community and regional conflicts.",
            textbookSource = "NCDC History & Political Education Learner's Book 4 (Ch. 4–5); Leadership Code Act; Uganda National Patriotism Corps Manual",
            summarySections = listOf(
                SummarySection(
                    heading = "Methods of Peaceful Conflict Resolution & Traditional Justice",
                    overview = "Land boundary disputes, cattle rustling, electoral tensions, and resource competition require structured peaceful resolution rather than retaliatory violence.",
                    keyPoints = listOf(
                        "Negotiation: disputing parties communicate directly to explore win-win compromises without outside interference.",
                        "Mediation: an impartial third party (e.g., LC1 elder, religious leader, IGAD envoy) facilitates dialogue while parties themselves own the final agreement; Arbitration: an agreed neutral arbitrator hears evidence and delivers a binding award; Adjudication: formal court trial.",
                        "Traditional Ugandan restorative justice: Acholi 'Mato Oput' (clans confess truth, pay agreed cattle/financial compensation 'culu kwor', and drink bitter oput root extract together to cleanse bitterness and restore broken harmony), Karimojong 'Akiriket' elder courts, and Buganda/Bagisu clan 'Ssiga' councils.",
                        "Regional peacebuilding: IGAD and AU peace talks, Amnesty Act reintegration in northern Uganda, and disarmament paired with alternative livelihoods in Karamoja."
                    ),
                    ugandaContext = "Northern Uganda's integration of Mato Oput with formal transitional justice is studied globally as a model for healing post-war communities.",
                    workedExample = "Choosing the Right Conflict Tool (UCE Scenario Guide):\n• Two neighbors disagree on a banana-garden boundary → Start with LC1/Elder Mediation (fast, preserves neighborly relations).\n• A contractor refuses to honor a signed building contract → Arbitration or Commercial Court adjudication (needs binding financial enforcement).\n• Two clans suffer a fatal accidental killing → Traditional restorative justice (truth, compensation, Mato Oput reconciliation)."
                ),
                SummarySection(
                    heading = "Patriotism, Integrity, Anti-Corruption & National Symbols",
                    overview = "Patriotism goes beyond slogans—it means ethical public service, defending constitutional integrity, protecting shared infrastructure, and respecting Uganda's diverse citizens.",
                    keyPoints = listOf(
                        "Uganda's National Symbols: Flag (Black = African heritage/people, Yellow = abundant sunshine & vitality, Red = African brotherhood/blood, white circle with Crested Crane raising one leg = gentle nation moving forward); Coat of Arms (shield/spears = readiness to defend, Kob & Crane = wildlife, Nile/Sun, coffee & cotton = agriculture, Motto 'For God and My Country'); Anthem ('Oh Uganda' composed by Prof. George Wilberforce Kakoma).",
                        "Forms of corruption harming Uganda: bribery, embezzlement of UPE/road funds, nepotism/tribalism in recruitment, ghost workers, and procurement kickbacks ('10%').",
                        "Anti-corruption institutions: Inspectorate of Government (IGG), Office of the Auditor General, State House Anti-Corruption Unit, PPDA (public procurement), and the Anti-Corruption Division of the High Court.",
                        "Youth patriotism in action: environmental stewardship (tree planting, refusing wetland dumping), academic honesty at UNEB exams, tax compliance, and peaceful inter-ethnic respect."
                    ),
                    ugandaContext = "Standing respectfully during 'Oh Uganda, May God Uphold Thee' reminds learners of George Kakoma's call to live in peace, liberty, and unity.",
                    workedExample = "Analyzing National Symbols (Coat of Arms):\n• Coffee & Cotton flanking the shield → Agricultural backbone of Uganda.\n• Blue wavy bands at top & bottom → Lake Victoria and the River Nile.\n• Drums & Spears → Traditional culture and defense of sovereignty."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Mediation vs Arbitration", "Mediation facilitates voluntary agreement; arbitration empowers a neutral third party to issue a legally binding decision."),
                KeyTerm("Mato Oput", "Traditional Acholi restorative ceremony uniting estranged clans through truth-telling, compensation, and sharing bitter oput root."),
                KeyTerm("Inspectorate of Government", "Uganda's Ombudsman/anti-corruption constitutional body (IGG) investigating abuse of office and enforcing the Leadership Code."),
                KeyTerm("Prof. George Kakoma", "Ugandan composer of the three-stanza National Anthem 'Oh Uganda, Land of Beauty' adopted in 1962.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s4_t2_q1",
                    scenario = "Two clans in Kitgum have avoided each other for years following an accidental death during a land quarrel. Both clan elders wish to rebuild long-term neighborly trust through truth-telling and agreed compensation rather than lifelong prison hostility.",
                    question = "Which traditional Ugandan reconciliation process fits their community goal?",
                    options = listOf(
                        "Passing a new District Tax Ordinance",
                        "Mato Oput restorative justice (truth, compensation, and sharing the bitter herb)",
                        "Unilateral military siege",
                        "Private commercial arbitration"
                    ),
                    correctIndex = 1,
                    explanation = "Mato Oput centers on truth acknowledgment, compensation ('culu kwor'), and ceremonial reconciliation to heal broken community ties."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q2",
                    scenario = "A school supplier and the Board of Governors fail to agree on a delayed classroom roof contract. Both sign an agreement inviting a retired construction engineer to examine invoices and issue a final decision that both MUST obey.",
                    question = "Which dispute-resolution method have the school and supplier chosen?",
                    options = listOf("Direct Negotiation", "Mediation", "Arbitration", "Vigilantism"),
                    correctIndex = 2,
                    explanation = "Unlike a mediator, an arbitrator listens to evidence and delivers a binding ruling that both sides agreed in advance to accept."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q3",
                    scenario = "A sub-county accountant quietly adds twelve non-existent 'ghost teachers' to the monthly payroll and pockets their salaries while genuine classrooms lack chalk and textbooks.",
                    question = "Which Ugandan constitutional institution should receive the whistleblower's report to prosecute this abuse of public office?",
                    options = listOf(
                        "Uganda National Examinations Board (UNEB)",
                        "Inspectorate of Government (IGG) / Anti-Corruption Division",
                        "National Environment Management Authority (NEMA)",
                        "Uganda Registration Services Bureau (URSB)"
                    ),
                    correctIndex = 1,
                    explanation = "The Inspectorate of Government (IGG) investigates and prosecutes corruption, ghost workers, and Leadership Code breaches."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q4",
                    scenario = "During a national assembly, a primary school choir asks why the Crested Crane at the center of Uganda's flag stands on one leg with the other raised.",
                    question = "What official national meaning does the raised leg communicate?",
                    options = listOf(
                        "Uganda depends on military conquest",
                        "Uganda is not stationary—it is a gentle, peaceful nation moving steadily forward in progress",
                        "Uganda has six major rivers",
                        "Uganda experiences six months of winter"
                    ),
                    correctIndex = 1,
                    explanation = "The Crested Crane's raised leg symbolizes a gentle nation moving forward steadily in development."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q5",
                    scenario = "After cattle raids flare up between neighboring communities in Karamoja, elders convene under sacred trees in an Akiriket assembly alongside local LC leaders to identify perpetrators, return stolen animals, and negotiate grazing corridors.",
                    question = "Why is pairing traditional elder assemblies with local government security more effective than force alone?",
                    options = listOf(
                        "Because traditional assemblies ignore stolen cattle",
                        "It combines local moral legitimacy and root-cause grazing agreements with state law enforcement",
                        "It bans all livestock keeping",
                        "It removes the need for water points"
                    ),
                    correctIndex = 1,
                    explanation = "Sustainable peacebuilding pairs elder legitimacy and resource-sharing agreements with lawful state protection and livelihoods."
                )
            )
        ),
        StudyTopic(
            id = "his_s4_t3",
            subjectId = "history",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Foreign Aid, Globalization & Uganda Vision 2040",
            competency = "Critically evaluate foreign aid vs self-reliance, globalization opportunities, and Uganda's socio-economic transformation goals.",
            textbookSource = "NCDC History & Political Education Learner's Book 4 (Ch. 6–7); National Planning Authority Uganda Vision 2040 & NDP III/IV",
            summarySections = listOf(
                SummarySection(
                    heading = "Foreign Aid, Debt Sustainability & Value Addition",
                    overview = "External aid can fund roads, vaccines, and hydropower dams, yet heavy debt servicing and exporting unprocessed raw materials keep developing nations economically vulnerable.",
                    keyPoints = listOf(
                        "Types of foreign aid: humanitarian/emergency relief (food, medical aid), project/concessional loans (roads, Karuma/Isimba dams), grants (non-repayable), and technical assistance.",
                        "Pitfalls of Tied Aid & High-Interest Debt: tied aid forces recipients to spend loan money buying donor machinery/consultants; heavy external/domestic debt repayments crowd out UPE, health, and agricultural budgets.",
                        "Raw Commodity Trap vs Value Addition: exporting raw green Arabica/Robusta coffee beans or raw cotton forfeits 70–85% of final retail value to foreign roasters and textile mills; agro-industrialization inside Uganda captures factory jobs and higher foreign exchange.",
                        "Self-reliance pillars: widening domestic URA tax base fairly, Parish Development Model (PDM) household enterprise capital, BUBU ('Buy Uganda Build Uganda'), and vocational skilling (UVQF/DIT)."
                    ),
                    ugandaContext = "Ugandan specialty coffee processors, Kiira Motors electric buses in Jinja, and dairy factories in Mbarara show value addition shifting exports up the value chain.",
                    workedExample = "Raw Export vs Value Addition Economics:\n• Raw green coffee exported at ~$2.50–$3.50/kg → Foreign roaster sells packaged ground/instant coffee at ~$15–$25/kg.\n• Local roasting, branding & UNBS certification keeps processing profits, packaging jobs, and foreign exchange inside Uganda."
                ),
                SummarySection(
                    heading = "Globalization & Uganda Vision 2040",
                    overview = "Globalization integrates cross-border trade, digital networks, capital, and migration—creating rapid opportunities alongside cultural and labor challenges that Uganda Vision 2040 seeks to navigate.",
                    keyPoints = listOf(
                        "Opportunities of globalization: instant ICT/remote work, e-commerce access to global buyers, mobile-money financial inclusion, and rapid medical/engineering technology transfer.",
                        "Challenges of globalization: 'Brain Drain' (emigration of Ugandan doctors, nurses, and engineers trained at public expense), dumping of cheap subsidized imports threatening local tailors/farmers, cybercrime, and erosion of indigenous languages/values.",
                        "Uganda Vision 2040 Goal: 'A Transformed Ugandan Society from a Peasant to a Modern and Prosperous Country within 30 years' (targeting upper-middle-income status).",
                        "Core Vision 2040 Fundamentals & Drivers: reliable clean energy (hydropower, solar), standard gauge rail & highways, oil/gas & minerals value addition, ICT/Science-Technology-Innovation (STI), quality human capital, and good governance."
                    ),
                    ugandaContext = "Young Ugandan developers, tourism operators, and organic vanilla/chia exporters leverage digital platforms globally while strengthening local communities.",
                    workedExample = "Vision 2040 Strategy Assessment:\n• Problem: Youth unemployment + raw commodity exports.\n• Vision 2040 Response: 1. Agro-industrialization & industrial parks (Namanve, Mbale, Liao Shen); 2. Vocational/STEM skills; 3. Cheaper electricity & transport corridors; 4. Regional AfCFTA/EAC export markets."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Tied Aid", "Foreign loans or grants conditioned on buying goods, contractors, or consultants from the donor country."),
                KeyTerm("Value Addition", "Processing raw farm or mineral commodities into higher-value packaged finished goods before export."),
                KeyTerm("Brain Drain", "Migration of highly skilled professionals (doctors, engineers, researchers) from developing countries to wealthier economies."),
                KeyTerm("Uganda Vision 2040", "Uganda's 30-year national planning blueprint aiming to transform the peasant economy into a modern upper-middle-income society.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "his_s4_t3_q1",
                    scenario = "A donor country offers Uganda a $100 million water-project loan at market interest, on strict condition that all pipes, pumps, and senior engineers must be imported from the donor's own companies.",
                    question = "Which concept and economic risk best describe this loan condition?",
                    options = listOf(
                        "Value addition creating local factory jobs",
                        "Tied aid, which recycles loan funds back to donor firms while leaving Uganda with full debt-repayment obligations",
                        "Non-Aligned grant support",
                        "Common External Tariff protection"
                    ),
                    correctIndex = 1,
                    explanation = "Tied aid restricts local procurement, transferring much of the loan capital back to donor industries while the borrower repays principal plus interest."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q2",
                    scenario = "A youth cooperative in Mbale stops selling raw unprocessed Arabica parchment to middlemen at UGX 7,500/kg; instead, they hull, roast, grind, and pack certified branded coffee sold regionally at UGX 35,000/kg.",
                    question = "How does this cooperative's shift support Uganda Vision 2040?",
                    options = listOf(
                        "It promotes brain drain",
                        "It applies agro-industrial value addition to raise export earnings and create local non-farm jobs",
                        "It relies on tied humanitarian relief",
                        "It abandons quality standards"
                    ),
                    correctIndex = 1,
                    explanation = "Processing raw crops locally captures industrial profit margins, builds technical skills, and drives Vision 2040 agro-industrialization."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q3",
                    scenario = "Out of 150 medical doctors trained at Ugandan public universities over two years, nearly half relocate to hospitals in Europe and North America seeking higher salaries and better lab equipment.",
                    question = "Which challenge of globalization is Uganda experiencing here, and how can government best respond?",
                    options = listOf(
                        "Tied aid; respond by closing medical schools",
                        "Brain drain; respond by improving local pay, hospital equipment, and specialist career paths",
                        "Tariff barriers; respond by banning passports",
                        "Decentralization; respond by cutting health budgets"
                    ),
                    correctIndex = 1,
                    explanation = "Brain drain drains public investment in training; retaining specialists requires better working conditions, fair pay, and research facilities."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q4",
                    scenario = "Local tailors and shoe makers in Kampala complain that cheap imported second-hand clothes and low-cost imports undercut their workshops, even though Uganda's 'Buy Uganda Build Uganda' (BUBU) policy encourages buying local.",
                    question = "Which practical combination helps Ugandan infant industries compete sustainably under globalization?",
                    options = listOf(
                        "Lowering product quality and raising power tariffs",
                        "Cheaper industrial electricity, vocational design training, UNBS quality standards, and public procurement preference under BUBU",
                        "Stopping internet access nationwide",
                        "Eliminating EAC trade routes"
                    ),
                    correctIndex = 1,
                    explanation = "Affordable power/transport, skilled artisans, certified UNBS quality, and BUBU procurement make Ugandan goods genuinely competitive."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q5",
                    scenario = "A national budget briefing shows 32% of Uganda's annual tax revenue now goes solely to paying interest and principal on past loans, leaving less money for rural health centers and school science labs.",
                    question = "What strategic lesson does this briefing teach about national self-reliance?",
                    options = listOf(
                        "Loans never need to be repaid",
                        "Heavy debt servicing crowds out social services, making domestic revenue mobilization, export value addition, and disciplined borrowing essential",
                        "Uganda should stop collecting domestic taxes",
                        "Only foreign relief can run primary schools"
                    ),
                    correctIndex = 1,
                    explanation = "Sustainable development demands disciplined borrowing for high-return infrastructure, broader domestic taxation, and zero corruption."
                )
            )
        )
    )
}
