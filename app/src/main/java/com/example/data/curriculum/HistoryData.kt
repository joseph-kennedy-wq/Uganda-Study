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
                    scenario = "During a school heritage expedition in Sembabule District, S1 learners examine deep defensive earthen trenches, iron-smelting slag, and decorated roulette pottery inside Bigo bya Mugenyi, while elderly clan storytellers recite royal praise poems crediting the site to mythical Bachwezi rulers.",
                    question = "Why does a professional Ugandan historian cross-verify BOTH the elders' oral poems and the excavated Carbon-14 pottery evidence rather than trusting either source alone?",
                    options = listOf(
                        "Because oral poems are entirely fictional and contain zero historical clues",
                        "Because pottery shards directly reveal the spoken names of every king",
                        "Because oral traditions preserve indigenous meaning and clan links yet can telescope dates or glorify rulers, whereas archaeology supplies objective datable physical evidence (Carbon-14) to anchor time and material life",
                        "Because 19th-century European explorer journals already documented 14th-century Bigo bya Mugenyi"
                    ),
                    correctIndex = 2,
                    explanation = "Integrating oral traditions with datable archaeological artifacts overcomes bias/chronological telescoping in oral memory while adding human context to silent physical remains."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q2",
                    scenario = "A cultural drama club near Pakwach stages the classic story of brothers Gipir and Labongo—whose dispute over an elephant spear and a swallowed royal bead led them to split across the Nile after marking the separation permanently.",
                    question = "Which major Ugandan population dispersal does this oral tradition preserve, and which communities trace their ancestry through it?",
                    options = listOf(
                        "The early Bantu ironworking wave entering Busoga from Cameroon",
                        "The River-Lake Nilotic (Luo) dispersal from Pubungu near Pakwach, branching into Alur, Acholi, Langi, Jopadhola, and Bunyoro's Babiito founders",
                        "The Plains Nilotic migration into Karamoja and Teso",
                        "The arrival of coastal Swahili traders at Mengo"
                    ),
                    correctIndex = 1,
                    explanation = "The Gipir–Labongo narrative anchors the c. 1450–1500 CE Luo dispersal at Pubungu (Albert Nile) into northern, eastern, and western Ugandan communities."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q3",
                    scenario = "A Makerere historical linguist compares vocabulary tables across Uganda: the word for 'person' is 'omuntu' in Runyoro and Luganda, 'omundu' in Lumasaba, and 'umuntu' in Kinyarwanda—whereas Acholi uses 'dano', Ateso uses 'itunganan', and Lugbara uses 'ba'.",
                    question = "What dual historical insight does this linguistic comparison prove about Uganda's peopling?",
                    options = listOf(
                        "Bantu speakers share a common ancestral language family distinct from River-Lake Nilotic (Acholi), Plains Nilotic (Ateso), and Central Sudanic (Lugbara) migration streams",
                        "All Ugandans spoke identical dialects before 1894",
                        "Acholi and Ateso evolved directly from Lumasaba",
                        "Language comparisons cannot detect pre-colonial migrations"
                    ),
                    correctIndex = 0,
                    explanation = "Cognate root words confirm shared Bantu origin among western/central/eastern groups while highlighting distinct Nilotic and Central Sudanic linguistic roots."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q4",
                    scenario = "Across Masaka, Busoga, and Ankole, early farmers replaced stone flakes with forged iron hoes (enkumbi) and axes, planting perennial matooke bananas and yams along cleared forest margins that supported year-round villages.",
                    question = "How did these technological and agricultural innovations drive state formation in southern Uganda?",
                    options = listOf(
                        "They forced communities to abandon permanent homes for desert nomadism",
                        "They eliminated all trade between neighboring clans",
                        "They allowed European explorers to invent iron smelting in 1862",
                        "Iron tools boosted bush clearing and agricultural food surpluses, supporting denser settled populations, craft specialization, and organized kingdoms"
                    ),
                    correctIndex = 3,
                    explanation = "Ironworking plus reliable perennial food crops like matooke generated surpluses and permanent settlements essential for centralized state growth."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q5",
                    scenario = "Tourists visit a sheltered granite overhang in Kumi District covered in faded red-and-white geometric concentric circles, alongside learners visiting Olduvai Gorge materials at the Uganda Museum showing early hominin stone tools.",
                    question = "Identify the Kumi heritage site and explain why East Africa's Rift Valley sites (such as Olduvai Gorge) hold global significance:",
                    options = listOf(
                        "Mparo Tombs; proves iron guns originated in Kumi",
                        "Nyero Rock Paintings (Late Stone Age art); Rift Valley sites preserve fossils like Zinjanthropus and stone tools proving East Africa is a cradle of humankind",
                        "Kasubi Tombs; dates exclusively to 1962",
                        "Ntusi Earthworks; proves medieval European settlement"
                    ),
                    correctIndex = 1,
                    explanation = "Nyero Rock Paintings preserve ancient hunter-gatherer rock art in Eastern Uganda, while Olduvai Gorge's fossil/artifact beds document early human evolution."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q6",
                    scenario = "Two S1 students read John Hanning Speke's 1862 journal describing Kabaka Muteesa I's palace alongside early coastal Arab writings like the 1st-century Periplus of the Erythraean Sea.",
                    question = "Which critical precaution MUST historians take before accepting 19th-century European explorer journals as complete fact?",
                    options = listOf(
                        "Discard all written documents completely because only oral songs matter",
                        "Assume European visitors understood every Luganda proverb perfectly on arrival",
                        "Check for Eurocentric cultural bias, limited time in the region, and reliance on interpreters—cross-checking against local oral accounts and archaeology",
                        "Trust explorer journals over radiocarbon dates"
                    ),
                    correctIndex = 2,
                    explanation = "While written journals supply exact calendar dates, outsiders frequently misunderstood indigenous customs or projected colonial biases, requiring cross-verification."
                ),
                QuizQuestion(
                    id = "his_s1_t1_q7",
                    scenario = "Between c. 1500 and 1700 CE, groups migrating from the Ethiopian–Turkana borderland moved into northeastern and eastern Uganda bringing Zebu cattle herding, sorghum cultivation, and age-set social leadership.",
                    question = "Which ethnolinguistic group does this migration represent, and what lasting cultural interaction occurred with Bantu and Luo neighbors?",
                    options = listOf(
                        "Plains Nilotes / Ateker (Karamojong, Iteso, Jie, Kumam), who exchanged cattle, ironware, vocabulary, and intermarriage ties with neighboring Luo and Bantu communities",
                        "Central Sudanic groups (Madi and Lugbara) arriving from West Africa",
                        "Bachwezi rulers building Buganda's navy",
                        "Arab caravan traders settling at Mombasa"
                    ),
                    correctIndex = 0,
                    explanation = "The Ateker (Plains Nilotes) settled Karamoja and Teso, blending pastoralism with sorghum farming while trading and intermarrying with neighbors."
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
                    scenario = "An S1 History debate compares pre-colonial Bakiga highlands and Karamojong pastoralists against 19th-century Buganda Kingdom's Saza/Gombolola chiefs, Katikkiro administration, Lukiiko council, and Lake Victoria canoe navy.",
                    question = "Contrast how law, defence, and leadership authority functioned in centralized Buganda versus decentralized Bakiga/Karamojong communities:",
                    options = listOf(
                        "Bakiga ruled through an absolute hereditary emperor while Buganda had no chiefs",
                        "Buganda concentrated executive, judicial, and military authority in a hereditary Kabaka supported by appointed chiefs (Saza/Gombolola) and tribute, whereas decentralized societies governed through consensus of clan elders, Akiriket assemblies, and age-sets",
                        "Karamojong maintained a standing canoe navy on Lake Kyoga",
                        "Neither society had dispute-resolution rules before British rule"
                    ),
                    correctIndex = 1,
                    explanation = "Centralized interlacustrine kingdoms relied on hierarchical royal bureaucracy and standing forces, while segmentary societies upheld order through elder consensus and age-grade discipline."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q2",
                    scenario = "During a museum tour in Hoima, learners examine long-horned cattle motifs, barkcloth garments, royal drums, and oral records telling how Northern Luo-linked leader Isingoma Mpuga Rukidi assumed power after King Wamara's mysterious departure.",
                    question = "Identify BOTH dynasties involved in this Bunyoro-Kitara transition and credit one lasting cultural-economic legacy of the departing dynasty:",
                    options = listOf(
                        "Batembuzi replaced by British Protectorate; railways introduced",
                        "Babiito replaced by Bachwezi; introduced steamships on Lake Albert",
                        "Bachwezi dynasty succeeded by Babiito dynasty (c. 1500 CE); the Bachwezi are credited with long-horned Ankole cattle, barkcloth making, earthworks (Bigo bya Mugenyi), and royal regalia",
                        "Tooro replaced by Buganda; introduced Hut Tax"
                    ),
                    correctIndex = 2,
                    explanation = "Following the decline of the Bachwezi—famous for pastoralism, barkcloth, and earthworks—Isingoma Mpuga Rukidi founded the Babiito dynasty of Bunyoro."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q3",
                    scenario = "In 1830, Prince Kaboyo Olimi I declined to forward cattle tribute from the fertile southern province near the Rwenzori Mountains to his aging father Omukama Nyamutukura Kyebambe III of Bunyoro, winning local backing to form an autonomous court.",
                    question = "Which Ugandan kingdom emerged from Kaboyo's 1830 secession, and what earlier weaknesses in Bunyoro enabled it?",
                    options = listOf(
                        "Tooro Kingdom; enabled by Bunyoro's over-extended vast territory, succession disputes, and distant poorly controlled southern provinces",
                        "Busoga Kyabazingaship; enabled by German railway builders",
                        "Buganda Kingdom; enabled by Kintu's alliance with Zanzibar",
                        "Ankole Kingdom; enabled by Bakiga traders"
                    ),
                    correctIndex = 0,
                    explanation = "Distance from the royal capital and internal Bunyoro succession/administrative strains allowed Prince Kaboyo Olimi I to break away and establish Tooro in 1830."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q4",
                    scenario = "In 1844, Zanzibari trader Sheikh Ahmed bin Ibrahim reached Kabaka Ssuuna II's palace in Buganda carrying merikani cotton cloth, glass beads, brass wire, and firearms—exchanging them for elephant ivory and captives.",
                    question = "Evaluate BOTH a positive economic/cultural outcome and a damaging negative consequence of 19th-century Indian Ocean long-distance trade on interior Ugandan kingdoms:",
                    options = listOf(
                        "Positive: Ended all elephant hunting; Negative: Ended Swahili language",
                        "Positive: Built Jinja steelworks; Negative: Stopped barkcloth wearing permanently",
                        "Positive: Introduced European parliamentary elections; Negative: Ended Kibiro salt",
                        "Positive: Introduced Islam, Kiswahili, new crops, and global goods; Negative: Guns intensified inter-kingdom wars, slave raiding destabilized border communities, and elephant herds plummeted"
                    ),
                    correctIndex = 3,
                    explanation = "Long-distance trade linked Uganda to coastal commerce, Islam, and Kiswahili, while flooding the region with firearms and slave-raiding violence."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q5",
                    scenario = "Along the eastern shore of Lake Albert at Kibiro and inside Lake Katwe crater, specialized communities filtered saline mud and evaporated brine over fires, exchanging wrapped salt blocks for Bunyoro iron hoes, Buganda barkcloth, and Acholi grain.",
                    question = "What does this pre-1800 exchange network disprove about pre-colonial Ugandan economies?",
                    options = listOf(
                        "That African trade only existed where British currency circulated",
                        "That Ugandan societies lived in isolated self-sufficient pockets with no regional specialization before European arrival",
                        "That salt could only be imported from Mombasa",
                        "That iron smelting arrived only after 1900"
                    ),
                    correctIndex = 1,
                    explanation = "Kibiro, Lake Katwe, and Bunyoro ironworks anchored vibrant pre-colonial regional trade based on ecological specialization and complementary resources."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q6",
                    scenario = "In 19th-century Ankole (Nkore), pastoral Bahima herders supplied milk, ghee, hides, and military cattle wealth while agricultural Bairu farmers cultivated millet, bananas, and forged iron spears under the Omugabe and Enganzi.",
                    question = "How did these two livelihood groups maintain economic interdependence within Ankole?",
                    options = listOf(
                        "They lived in completely separate kingdoms that never traded",
                        "Pastoralists exclusively grew millet while farmers mined salt",
                        "Specialized exchange of pastoral dairy/livestock products for agricultural grain, beer, and iron tools created complementary prosperity alongside stratified hierarchy",
                        "Both groups abandoned cattle after 1850"
                    ),
                    correctIndex = 2,
                    explanation = "Ankole combined pastoral Bahima and agricultural/artisan Bairu specializations through regular exchange of livestock products for grain and iron implements."
                ),
                QuizQuestion(
                    id = "his_s1_t2_q7",
                    scenario = "A community elder compares the authority of a pre-colonial Kabaka or Omukama (who commanded armies, collected taxes, and executed justice) with cultural monarchs recognized today under Uganda's 1995 Constitution.",
                    question = "Under Article 246 of the 1995 Constitution, what role are restored cultural leaders expected to play?",
                    options = listOf(
                        "Non-partisan custodians of heritage, culture, moral values, and community development—barred from joining partisan politics or holding coercive state tax power",
                        "Commanders of regional standing armies independent of Uganda",
                        "Exclusive tax collectors replacing URA",
                        "Mandatory members of Cabinet"
                    ),
                    correctIndex = 0,
                    explanation = "Article 246 honours traditional leaders as cultural symbols promoting heritage and unity while prohibiting partisan political campaigning and state military/tax coercion."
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
                    scenario = "A 3-year-old boy is found abandoned at dawn near Mbale Central Market with no identity papers or known relatives, and a local parish council needs NIRA documentation to enroll him into nursery school and healthcare.",
                    question = "Under Articles 10 and 11 of Uganda's 1995 Constitution, what is the child's citizenship status, and what happens if he were age 9 instead?",
                    options = listOf(
                        "Stateless until age 18 regardless of discovery age",
                        "Any abandoned child under age 5 found in Uganda whose parents are unknown is presumed a citizen by BIRTH (Art. 11); older foundlings require inquiry/registration evidence",
                        "He must wait 20 years for naturalization",
                        "Local council elders grant him diplomatic immunity"
                    ),
                    correctIndex = 1,
                    explanation = "Article 11 specifically protects foundlings apparently under 5 years of age by presuming Ugandan citizenship by birth so abandoned infants are not left stateless."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q2",
                    scenario = "During a national constitutional moot court in Lira, one team argues that during severe armed insecurity, security agencies may suspend ALL Bill of Rights clauses—including torturing robbery suspects to extract quick confessions and holding them indefinitely without court hearings.",
                    question = "Refute that team's claim by citing Article 44 of the 1995 Constitution:",
                    options = listOf(
                        "Cabinet ministers can suspend every human right during emergencies",
                        "Only Parliament can authorize torture during war",
                        "Article 44 declares four NON-DEROGABLE rights that can NEVER be suspended under any circumstance: freedom from torture/cruel treatment, freedom from slavery, right to a fair hearing, and right to habeas corpus",
                        "Article 44 protects only elected Members of Parliament"
                    ),
                    correctIndex = 2,
                    explanation = "Even in a declared State of Emergency, Article 44 strictly forbids derogating from protection against torture, slavery, unfair trials, and unlawful detention without habeas corpus."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q3",
                    scenario = "Twelve-year-old Kato in Wakiso is withdrawn from Primary 6 by a relative and forced to break granite stones for 10 hours a day at a quarry without pay or schooling.",
                    question = "Identify the constitutional provision violated AND name the lawful Ugandan child-protection chain that should intervene:",
                    options = listOf(
                        "Violates Article 34 (right to basic education & protection from hazardous/economic exploitation) and the Children Act; report to LC1, Probation & Social Welfare Officer, Police CFPU, or Sauti 116 helpline",
                        "Violates Article 13 naturalization; report to Immigration",
                        "Permitted if the relative feeds Kato once daily; report to URSB",
                        "Violates traffic regulations; report to Electoral Commission"
                    ),
                    correctIndex = 0,
                    explanation = "Article 34 safeguards children from hazardous work interfering with education and development, enforced via Probation Officers, Police CFPU, LC1s, and Sauti 116."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q4",
                    scenario = "During school prefect campaigns, Candidate X spreads fabricated ethnic slurs online claiming classmates from a minority region should be barred from voting, and threatens to beat anyone tearing his posters.",
                    question = "When Candidate X claims 'Article 29 freedom of expression lets me say anything I want,' how does Article 43 of the 1995 Constitution balance rights and duties?",
                    options = listOf(
                        "Freedom of expression allows ethnic slurs during school campaigns",
                        "Only teachers enjoy freedom of speech under Article 29",
                        "Voting rights depend on tribal origin",
                        "Article 43 prohibits exercising personal freedoms in ways that prejudice the equal rights/dignity of others (Art. 21) or public peace—so hate speech and voter intimidation are unlawful"
                    ),
                    correctIndex = 3,
                    explanation = "Every constitutional right carries an equal duty under Article 43 not to infringe others' rights, equality (Art. 21), or public order."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q5",
                    scenario = "Two foreign-born residents in Jinja seek Ugandan citizenship: Resident A married a Ugandan citizen 5 years ago and has lived legally in Uganda ever since; Resident B is unmarried, has resided peacefully in Uganda for 22 years, speaks fluent Lusoga/English, and pays URA taxes.",
                    question = "Match Resident A and Resident B to their exact constitutional pathways under Chapter 3:",
                    options = listOf(
                        "Both must wait 30 years for citizenship by birth",
                        "Resident A applies for citizenship by REGISTRATION (Art. 12 — 3+ years marriage); Resident B applies for citizenship by NATURALIZATION (Art. 13 — 20+ years residence, character, language)",
                        "Resident A gets naturalization; Resident B uses foundling presumption",
                        "Neither qualifies because neither parent was born in Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Article 12 covers registration (e.g., 3+ years legal marriage to a citizen), whereas Article 13 sets the 20-year residence, character, and language route for naturalization."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q6",
                    scenario = "Namukasa, whose parents and grandparents are Baganda born in Mukono, wins an engineering job in Canada and acquires Canadian citizenship. Her cousin claims Namukasa has automatically forfeited her Ugandan citizenship forever.",
                    question = "Explain the true legal position following Uganda's 2005 constitutional amendment on dual citizenship (Article 15):",
                    options = listOf(
                        "Any Ugandan acquiring a second nationality automatically loses Ugandan citizenship",
                        "Only naturalized foreigners can hold dual citizenship",
                        "Under Article 15 (2005 amendment), a Ugandan citizen by birth retains the right to hold DUAL citizenship alongside another nationality upon legal declaration/registration",
                        "Citizenship depends solely on holding land in Kampala"
                    ),
                    correctIndex = 2,
                    explanation = "The 2005 amendment permits Ugandans by birth (and qualifying residents) to hold dual citizenship while restricting certain high state/security offices."
                ),
                QuizQuestion(
                    id = "his_s1_t3_q7",
                    scenario = "A community youth group complains loudly about poor roads and hospitals in their district, yet members routinely break public streetlights, dump plastic into drains, and forge receipts to evade local market dues.",
                    question = "Which Chapter 3 constitutional provision reminds citizens that rights cannot thrive without fulfilling reciprocal national duties?",
                    options = listOf(
                        "Article 17 (Duties of a Citizen: pay taxes, protect public property, conserve environment, defend Uganda, and combat corruption)",
                        "Article 11 (Foundlings)",
                        "Article 246 (Cultural leaders)",
                        "Article 137 (Constitutional Court)"
                    ),
                    correctIndex = 0,
                    explanation = "Article 17 anchors civic patriotism in active duties—honest tax compliance, safeguarding public assets, and environmental stewardship."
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
                    scenario = "In Luwero District, a legal dispute erupts over a 2-square-mile estate: a descendant of a 1900 chief holds a registered Mailo title, while third-generation peasant families farm bananas as bibanja tenants claiming customary security. Meanwhile, tax ledgers from 1901 show peasants were fined unless they paid 3 rupees annually.",
                    question = "Trace BOTH the land-tenure division and the economic purpose of the 3-rupee Hut/Gun Tax imposed by the 1900 Buganda Agreement:",
                    options = listOf(
                        "It handed 100% of Buganda land to Britain and banned all farming",
                        "It created a federation of all 4 Ugandan kingdoms under Bunyoro",
                        "It split ~19,600 sq. miles into Mailo (~9,000 sq. mi to royals/chiefs) and British Crown land (~10,600 sq. mi), while the 3-rupee tax forced peasants into cash-crop cotton growing and wage labour to fund colonial administration",
                        "It abolished chiefs and introduced universal suffrage in 1900"
                    ),
                    correctIndex = 2,
                    explanation = "Sir Harry Johnston and the Regents created private Mailo landlordism alongside Crown land, and used the 3-rupee tax to monetize peasant labour and make the protectorate self-financing."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q2",
                    scenario = "In 1899 at Kangai in Dokolo (Lango), British-led Sudanese and Baganda levies surrounded a fortified camp housing two former rivals—one who had built the modernizing rifle-armed Abarusura army and waged scorched-earth resistance from 1893, and another who had fled Mengo after the 1897 rebellion.",
                    question = "Identify the two Ugandan monarchs captured together at Kangai and explain the strategic significance of their alliance:",
                    options = listOf(
                        "Apollo Kaggwa and Semei Kakungulu; signed the 1900 Agreement",
                        "Omukama Chwa II Kabalega of Bunyoro and Kabaka Mwanga II of Buganda; overcoming historic kingdom rivalry, they united in anti-colonial armed resistance until capture and Seychelles exile",
                        "Chief Awich and Nuwa Mbaguta; built the Uganda Railway",
                        "Daudi Chwa II and Kaboyo Olimi I; established Tooro"
                    ),
                    correctIndex = 1,
                    explanation = "Kabalega (commander of Abarusura) and Mwanga II forged a remarkable cross-kingdom alliance in Lango before their 9 April 1899 capture and exile."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q3",
                    scenario = "In 1907 across Hoima and Masindi, Banyoro citizens boycotted colonial courts, drove out chiefs sent from Buganda, and chanted 'Nyangire' ('I refuse') when administrators insisted on conducting Bunyoro official business exclusively in Luganda.",
                    question = "What specific British colonial policy sparked the 1907 Nyangire Rebellion, and what compromise followed?",
                    options = listOf(
                        "British Indirect Rule used Baganda chiefs as sub-imperial agents inside Bunyoro and privileged Luganda; after suppressing unrest, Britain gradually replaced Baganda agents with local Banyoro chiefs",
                        "British forced construction of Kilembe copper mines; resolved by lowering Hut Tax to zero",
                        "German troops invaded Masindi; resolved by the Heligoland Treaty",
                        "Farmers protested low vanilla prices; resolved by forming UNC"
                    ),
                    correctIndex = 0,
                    explanation = "Banyoro resented double subordination—to British rule and imposed Baganda agents ('sub-imperialism')—forcing Britain to appoint indigenous Banyoro administrators afterwards."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q4",
                    scenario = "Between 1911 and 1912 in Acholi, Chief Awich of Payira rallied fighters inside the fortified rocky Guru Guru caves after colonial officers ordered mandatory gun confiscation/registration and unpaid forced road labour.",
                    question = "What was this movement called, and how did geography aid the defenders before artillery and dynamite forced surrender?",
                    options = listOf(
                        "Maji Maji Rebellion; dense coastal mangroves",
                        "Mau Mau Uprising; Mt. Kenya snowfields",
                        "Nyangire Uprising; Lake Albert islands",
                        "Lamogi Rebellion; Guru Guru's elevated caves, narrow rock passages, and natural springs sheltered resistors against initial rifle assaults"
                    ),
                    correctIndex = 3,
                    explanation = "Chief Awich's Lamogi Rebellion leveraged natural cave fortifications in Amuru/Gulu until superior British firepower and siege tactics ended resistance in 1912."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q5",
                    scenario = "In 1893, Britain's Treasury balked at funding IBEACo's expensive administration in Uganda until Captain Lugard and Sir Gerald Portal warned Parliament that withdrawing would allow France or Germany to enter the Upper Nile valley.",
                    question = "Why was Uganda's Nile geography considered vital to Britain's global empire?",
                    options = listOf(
                        "Uganda held Europe's richest coal reserves",
                        "Controlling Lake Victoria's Nile headwaters safeguarded Egypt's agricultural lifeline and Britain's strategic Suez Canal sea route to India",
                        "Britain needed empty desert for naval shipyards",
                        "Karamoja gold funded the entire British Navy"
                    ),
                    correctIndex = 1,
                    explanation = "Under the 1890 Anglo-German (Heligoland) Treaty and 1894 Protectorate, Britain secured the Nile source to protect Egypt and the Suez Canal corridor."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q6",
                    scenario = "History students compare Muganda general Semei Kakungulu (who extended colonial roads, county courts, and planted mvule trees across Bukedi, Teso, and Bugisu) and Ankole Enganzi Nuwa Mbaguta with Omukama Kabalega.",
                    question = "Evaluate the motives and mixed legacy of African collaborators during Uganda's colonial conquest:",
                    options = listOf(
                        "Collaborators opposed all European roads, hospitals, and schools",
                        "Collaborators aimed solely to unite with Germany",
                        "Collaborators partnered with Britain to gain regional power, protect rival kingdoms (like Tooro/Ankole) from Bunyoro/Baganda rivals, and introduce Buganda-style county admin—though ultimately subordinating Uganda to foreign rule",
                        "Kabalega collaborated peacefully from 1894 while Kakungulu fled to Seychelles"
                    ),
                    correctIndex = 2,
                    explanation = "Collaborators sought tactical advantage, autonomy from rivals, or modernization, inadvertently helping Britain conquer resistant regions cheaply."
                ),
                QuizQuestion(
                    id = "his_s2_t1_q7",
                    scenario = "Despite heroic guerrilla resistance by Kabalega's Abarusura, Mwanga II's loyalists, and Chief Awich's Lamogi warriors, all primary armed uprisings in Uganda had been suppressed by 1912.",
                    question = "Identify the decisive structural factor explaining why early military resistance failed across Uganda:",
                    options = listOf(
                        "Lack of unified cross-kingdom coordination (some rivals actively fought on Britain's side), combined with superior British Maxim machine guns/artillery and rinderpest/sleeping sickness devastation",
                        "Ugandans possessed zero iron weapons or military organization",
                        "All resistors surrendered without firing a shot",
                        "World War II had already ended colonialism"
                    ),
                    correctIndex = 0,
                    explanation = "Internal rivalries exploited by divide-and-rule tactics, modern Maxim machine guns, and catastrophic 1890s livestock/human epidemics tipped the military balance to Britain."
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
                    scenario = "Before 1901, moving a single tonne of Ugandan ivory or cotton to Mombasa by human head-porterage took over 3 months and cost more than £150/tonne. Once the Uganda Railway reached Kisumu (1901), crossed Lake Victoria via steamer, and later connected to Jinja/Kampala (1931), freight time fell to days and Uganda balanced its budget by 1914.",
                    question = "Evaluate TWO transformative socio-economic impacts of the Uganda Railway alongside ONE unintended colonial consequence:",
                    options = listOf(
                        "It ended cotton exports and forced Buganda to import cassava",
                        "Impacts: slashed bulk export costs and killed off slave-caravan porterage; Consequence: imported ~32,000 Indian workers (shaping East Africa's urban trade class) while bypassing Northern Uganda, deepening regional inequality",
                        "It immediately trained African locomotive engineers to run national mines",
                        "It turned Kenya into a peasant-only economy while Uganda became a white settler colony"
                    ),
                    correctIndex = 1,
                    explanation = "The railway unlocked peasant cotton/coffee exports and crushed caravan slavery, while anchoring Asian commercial towns along the southern rail belt."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q2",
                    scenario = "In 1945 and 1949, angry Ugandan farmers led by Ignatius Musaazi and the Bataka Party staged cotton boycotts in Buganda—refusing to sell raw seed cotton to Asian/European-owned ginneries that fixed low prices and barred Africans from ginning their own crop.",
                    question = "How did colonial authorities respond to the 1945–1949 unrest, and how did it feed into independence politics?",
                    options = listOf(
                        "Britain banned cotton farming nationwide until 1962",
                        "Britain deported all farmers to Tanganyika",
                        "Colonial reforms legalized African-owned ginneries and empowered cooperative unions (like Bugisu & Uganda Growers), while organizing rural peasants directly into nationalist parties like UNC (1952)",
                        "Governor Cohen restored the 1900 Hut Tax"
                    ),
                    correctIndex = 2,
                    explanation = "The 1949 grievances broke the non-African ginnery monopoly, catalyzed strong farmer cooperatives, and forged the grassroots base for Ignatius Musaazi's 1952 UNC."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q3",
                    scenario = "Around 1908–1915, white planters lobbied hard for Uganda to confiscate African land for vast European rubber and coffee estates like Kenya's White Highlands—yet Governor Sir Hesketh Bell and Chief Justice William Morris Carter favored smallholder cotton distributed by Kenneth Borup in 1903.",
                    question = "Why did Uganda develop primarily as a peasant cash-crop economy rather than a white settler plantation colony?",
                    options = listOf(
                        "Strong centralized Buganda/Mailo land agreements, malaria risks to Europeans, and phenomenal peasant cotton output made peasant agriculture cheaper and more stable for Britain than settler land seizures",
                        "Uganda had zero fertile soils for agriculture",
                        "Kenneth Borup banned all coffee and tea growing",
                        "The Uganda Railway bypassed Nairobi"
                    ),
                    correctIndex = 0,
                    explanation = "Buganda's entrenched Mailo tenure, rapid peasant cotton adoption (exceeding estate profitability), and climate kept Uganda a peasant-driven export economy."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q4",
                    scenario = "Comparing 1950 Protectorate expenditure maps, S2 students observe paved roads, railways, hydroelectric works (Owen Falls 1954), cash-crop processing, and elite boarding schools clustered along the Kampala–Jinja–Mbale arc, while Acholi, Lango, and West Nile served primarily as recruitment pools for army/police and southern sugar estates.",
                    question = "What structural post-independence challenge did this colonial 'North–South division of labour' leave behind?",
                    options = listOf(
                        "Excess industrial pollution in Moroto",
                        "Too many university hospitals in Karamoja",
                        "Complete equality in secondary school enrollment across every district",
                        "Sharp regional socio-economic disparity in infrastructure, commercial capital, and education that fuelled post-1962 political tensions"
                    ),
                    correctIndex = 3,
                    explanation = "Directing capital investment south while extracting administrative/military labour from the north entrenched regional grievances after 1962."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q5",
                    scenario = "In 1897, Dr. Sir Albert Cook and Nurse Katharine Timpson opened Mengo Hospital—treating devastating sleeping sickness along Lake Victoria shores, training Uganda's first certified midwives, and keeping detailed medical registers.",
                    question = "Alongside missionary healthcare's achievements, what key limitation characterized missionary-run schools and services between 1900 and 1945?",
                    options = listOf(
                        "Missionaries refused to teach reading and writing",
                        "Denominational rivalry (Protestant vs Catholic) fragmented communities, technical/industrial skills were neglected for clerical 3Rs, and Muslim education lagged until Prince Badru Kakungulu's UMEA reforms",
                        "Mengo Hospital rejected all African patients",
                        "Makerere taught only agriculture in Luganda"
                    ),
                    correctIndex = 1,
                    explanation = "Mission schools pioneered literacy and healthcare yet reinforced religious divisions, favoured white-collar clerical training, and under-served Muslims until UMEA mobilized."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q6",
                    scenario = "Between 1902 and 1922, Namilyango (1902), Mengo (1903), Gayaza (1905), King's College Budo (1906), St. Mary's Kisubi (1906), and Makerere Technical College (1922) educated the children of chiefs and emerging professionals.",
                    question = "How did these institutions unintentionally accelerate Uganda's anti-colonial movement by the 1950s?",
                    options = listOf(
                        "They forced graduates to work solely as railway porters",
                        "They taught exclusively Latin and banned English",
                        "They trained an educated African elite (lawyers, doctors, teachers, journalists) equipped with English fluency, constitutional knowledge, and cross-regional networks to challenge colonial rule",
                        "They closed down before 1940"
                    ),
                    correctIndex = 2,
                    explanation = "Elite schools and Makerere forged an articulate cross-ethnic African intelligentsia that later led UNC, DP, and UPC."
                ),
                QuizQuestion(
                    id = "his_s2_t2_q7",
                    scenario = "An S2 essay states: 'Ugandan peasants grew cotton in 1910 solely because they loved fashion.' A teacher notes the student missed the decisive fiscal lever introduced in the 1900 Agreements.",
                    question = "Explain how colonial taxation transformed subsistence homesteads into cash-crop growers:",
                    options = listOf(
                        "Because Hut and Poll taxes had to be paid strictly in colonial cash (rupees/shillings) under penalty of imprisonment or forced labour, households were compelled to grow export cotton/coffee or seek paid wages",
                        "Tax collectors accepted only banana leaves and clay pots",
                        "Cotton seeds were illegal unless peasants refused to pay taxes",
                        "Peasants received free shillings from London every Christmas"
                    ),
                    correctIndex = 0,
                    explanation = "Cash taxation forced self-sufficient farmers into the colonial cash economy—either cultivating cash crops like cotton or migrating for wage labour."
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
                    scenario = "Parliament passes a Bill restricting peaceful public rallies, the President signs it into law, and Uganda's Law Society petitions the court arguing the Act violates Article 29 of the 1995 Constitution.",
                    question = "Which judicial body exercises constitutional power under Article 137 to review and annul that Act, and how does this protect citizens?",
                    options = listOf(
                        "The LC1 Village Court; imposes local market fines",
                        "The Constitutional Court (panel of Court of Appeal Justices); prevents legislative/executive majorities from overriding fundamental constitutional rights",
                        "The Cabinet Secretariat; rewrites the Bill privately",
                        "The Speaker's Office; arrests petitioners"
                    ),
                    correctIndex = 1,
                    explanation = "Under Separation of Powers (Ch. 8, Art. 137), an independent Constitutional Court can strike down any Act of Parliament inconsistent with the Constitution."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q2",
                    scenario = "In Kabarole District, funds earmarked for Health Centre III medicines go missing. When councillors investigate, they distinguish between the elected LC5 Chairperson (who chairs council policy) and the appointed civil servant legally responsible as the district's chief accounting officer.",
                    question = "Identify this chief accounting officer AND state who represents the central President on district security matters:",
                    options = listOf(
                        "Chief Justice is accounting officer; Speaker chairs security",
                        "LC3 Mayor is accounting officer; MP chairs security",
                        "Chief Administrative Officer (CAO) is technical head & accounting officer; Resident District Commissioner (RDC) represents the President and chairs the District Security Committee",
                        "Parish Chief (LC2) audits Parliament"
                    ),
                    correctIndex = 2,
                    explanation = "Local Governments Act Cap 243 separates elected policy leadership (LC5 Chairperson), technical financial accountability (CAO), and central oversight/security (RDC)."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q3",
                    scenario = "During a civic education session in Mbale City, youths debate whether the Resident City Commissioner (RCC) can personally fire an elected City Mayor or pass municipal tax bylaws alone.",
                    question = "Clarify the constitutional boundary separating the RCC from the elected Mayor and City Council:",
                    options = listOf(
                        "The RCC monitors central government programs and chairs security without legislative ordinance power or authority to overturn elected council votes; the elected Council passes city ordinances/budgets",
                        "The RCC doubles as Speaker of Parliament",
                        "The Mayor commands national UPDF battalions",
                        "Neither office has any statutory duties"
                    ),
                    correctIndex = 0,
                    explanation = "Councils legislate local ordinances and approve district/city budgets, whereas RDCs/RCCs oversee central program delivery and security without replacing elected councils."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q4",
                    scenario = "A rural community in Tororo handles three civic needs simultaneously: (1) a student needs a residency verification letter for a NIRA National ID; (2) villagers want to settle a minor chicken-damage dispute quickly; (3) the sub-county wants a legally binding bylaw banning stray goats from crop fields.",
                    question = "Assign each task accurately across Uganda's LC1–LC5 tiers:",
                    options = listOf(
                        "LC5 issues ID letters; Supreme Court handles stray goats",
                        "LC2 passes national Acts of Parliament",
                        "LC4 runs UPE schools and prints passports",
                        "LC1 Executive issues residency verification; LC1/LC2 Village Courts mediate minor civil claims; LC3/LC5 Corporate Councils enact enforceable local bylaws/ordinances"
                    ),
                    correctIndex = 3,
                    explanation = "Under Cap 243, LC1/LC2 are administrative units (handling verification and minor LC courts), whereas LC3 and LC5 are corporate local governments with legislative and budgeting authority."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q5",
                    scenario = "After the Auditor General flags inflated borehole contracts in a ministry, Parliament's Public Accounts Committee (PAC) grills the Permanent Secretary and MPs gather signatures to censure the responsible Cabinet Minister.",
                    question = "Which core democratic principle is illustrated here, and why must MPs exercise oversight independently?",
                    options = listOf(
                        "Executive supremacy over courts",
                        "Checks and balances under Separation of Powers—ensuring the Executive answers to elected representatives for public tax money",
                        "Indirect Rule through Buganda Regents",
                        "Single-party decree governance"
                    ),
                    correctIndex = 1,
                    explanation = "Legislative oversight (PAC audits, ministerial vetting, censure) checks executive corruption and enforces accountability for public funds."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q6",
                    scenario = "A District Chairperson in Eastern Uganda complains that 85% of the district's budget arrives from Kampala as 'conditional grants' strictly pre-assigned to salaries and UPE capitation, leaving almost zero flexible cash to fix a broken village bridge.",
                    question = "Which recurring structural challenge of Uganda's decentralization does this budget crisis highlight?",
                    options = listOf(
                        "Excessive local tax surpluses sitting unused in LC1 accounts",
                        "Complete abolition of central ministries",
                        "Weak local revenue bases causing heavy fiscal dependence on central government conditional grants, limiting genuine local priority autonomy",
                        "Judges refusing to pass local budgets"
                    ),
                    correctIndex = 2,
                    explanation = "While decentralization brings services closer to citizens, heavy reliance on earmarked central grants restricts districts' discretionary local problem-solving."
                ),
                QuizQuestion(
                    id = "his_s2_t3_q7",
                    scenario = "A landowner unhappy with a High Court judgment on a commercial contract in Mbarara wants to appeal first, and if still dissatisfied, take the case to Uganda's final court of appeal.",
                    question = "Trace the exact appellate ladder in Chapter 8 of Uganda's Constitution:",
                    options = listOf(
                        "High Court -> Court of Appeal -> Supreme Court (headed by the Chief Justice, whose decisions are final)",
                        "High Court -> LC3 Court -> Parliament",
                        "Magistrate Court -> RDC -> Cabinet",
                        "High Court -> Constitutional Commission -> UHRC"
                    ),
                    correctIndex = 0,
                    explanation = "Uganda's formal judicial appeal ladder runs from Magistrates/High Court up through the Court of Appeal to the Supreme Court as highest final court."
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
                    scenario = "In November 1953, Buganda's Lukiiko refuses to nominate representatives for a proposed British-backed East African Federation, fearing loss of Buganda's 1900 treaty autonomy. Governor Sir Andrew Cohen abruptly withdraws recognition and flies Kabaka Muteesa II to exile in London.",
                    question = "How did Cohen's deportation decision unintentionally transform Ugandan nationalism and constitutional politics?",
                    options = listOf(
                        "It ended all Ugandan political parties permanently",
                        "It sparked nationwide anti-colonial solidarity, forged demands for democratic representative rule, and led to the 1955 Namirembe Agreement making the Kabaka a constitutional monarch",
                        "It merged Uganda permanently with Tanganyika",
                        "It halted cotton and coffee growing across Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Exiling Muteesa II turned a Baganda grievance into a unifying anti-colonial cause, producing the 1955 Namirembe reforms and accelerating self-government."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q2",
                    scenario = "While designing a Kampala Independence Museum gallery, S3 students compare two pioneer 1950s–1960s nationalist leaders: Leader A co-founded the Uganda National Congress (UNC) in 1952 as Uganda's first mass nationwide party; Leader B led the Democratic Party to victory in March 1961 to become Uganda's first Chief Minister.",
                    question = "Which pair of historical leaders accurately matches Leader A and Leader B?",
                    options = listOf(
                        "Leader A = Apollo Kaggwa; Leader B = Semei Kakungulu",
                        "Leader A = Ignatius Kangave Musaazi; Leader B = Benedicto Kiwanuka",
                        "Leader A = Milton Obote; Leader B = Sir Andrew Cohen",
                        "Leader A = Kabaka Mwanga; Leader B = Nuwa Mbaguta"
                    ),
                    correctIndex = 1,
                    explanation = "Ignatius Musaazi pioneered UNC in 1952, while Benedicto Kiwanuka led DP to win the 1961 Legislative Council elections and became first Chief Minister."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q3",
                    scenario = "In 1945, Ugandan King's African Rifles (KAR) veterans returning from WWII campaigns in Burma, Egypt, and Madagascar sit under mango trees in Soroti and Masaka recounting how they fought side-by-side with Indian nationalists and witnessed British colonial weaknesses.",
                    question = "How did WWII veteran experiences and post-war marketing-board price grievances fuel the 1945 and 1949 Uganda protests?",
                    options = listOf(
                        "Veterans demanded longer colonial taxation without elections",
                        "War exposure shattered the myth of European invincibility while returning farmers protested Asian/colonial ginning monopolies and low fixed cotton prices",
                        "Veterans banned cooperative societies across Uganda",
                        "Britain immediately granted Uganda independence in 1945"
                    ),
                    correctIndex = 1,
                    explanation = "Politicized veterans allied with frustrated farmers (Bataka/African Farmers Union) in the 1945 and 1949 uprisings demanding ginnery ownership and fair representation."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q4",
                    scenario = "At the 1961–1962 Lancaster House Constitutional Conferences in London, negotiators face three colliding demands: Buganda insists on federal autonomy, Bunyoro demands immediate return of Buyaga and Bugangaizi ('Lost Counties'), and national delegates demand a unified sovereign republic-ready state.",
                    question = "Which constitutional compromise resolved these deadlocks so Independence could proceed on 9 October 1962?",
                    options = listOf(
                        "Abolishing all Ugandan kingdoms prior to October 1962",
                        "Granting Buganda federal status (with indirect Lukiiko MPs), Ankole/Bunyoro/Tooro/Busoga semi-federal safeguards, and scheduling a post-independence referendum on the Lost Counties",
                        "Splitting Uganda into two separate states at Karuma",
                        "Postponing Ugandan independence until 1975"
                    ),
                    correctIndex = 1,
                    explanation = "Lancaster House balanced federal/semi-federal kingdom safeguards with a central Westminster parliament and a binding future referendum over the Lost Counties."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q5",
                    scenario = "In the decisive April 1962 National Assembly elections, Benedicto Kiwanuka's DP wins 24 seats, Apollo Milton Obote's UPC wins 37 directly elected seats, and Buganda's Lukiiko selects 21 Kabaka Yekka (KY) MPs.",
                    question = "Which parliamentary coalition formed Uganda's Independence Government on 9 October 1962, and why was that alliance fragile?",
                    options = listOf(
                        "DP formed a solo majority government under Kiwanuka",
                        "UPC and KY formed a 58-seat coalition with Obote as Prime Minister (and Muteesa II later ceremonial President in 1963)—fragile because socialist-republican UPC clashed with royalist federalist KY",
                        "KY ruled alone with Sir Walter Coutts",
                        "Elections were cancelled indefinitely until 1967"
                    ),
                    correctIndex = 1,
                    explanation = "Though ideologically mismatched, the tactical UPC–KY coalition secured parliamentary majority at Independence, later fracturing over the 1964 Lost Counties referendum."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q6",
                    scenario = "Following the 1949 farmer protests against colonial price controls and Asian-only cotton ginnery monopolies, Ugandan growers formed the Uganda Growers' Cooperative Union and Busoga/Bugisu cooperative societies.",
                    question = "How did African agricultural cooperatives serve as training grounds for political independence?",
                    options = listOf(
                        "They banned Ugandans from growing Arabica coffee",
                        "They won ginnery ownership reforms under Governor Cohen, pooled rural African economic power, and trained grassroots leaders who entered UNC and UPC/DP",
                        "They imported cotton lint from Liverpool",
                        "They collected poll tax exclusively for chiefs"
                    ),
                    correctIndex = 1,
                    explanation = "Cooperatives broke colonial processing monopolies, educated rural farmers in democratic governance, and funded early nationalist mobilization."
                ),
                QuizQuestion(
                    id = "his_s3_t1_q7",
                    scenario = "Unlike Kenya's Mau Mau armed forest uprising, Uganda achieved sovereign independence in October 1962 largely through constitutional conferences, party mobilization, and boycotts (such as the 1959 Uganda National Movement trade boycott).",
                    question = "Why did Uganda experience less armed anti-colonial settler war than Kenya, yet still face tough regional negotiations?",
                    options = listOf(
                        "Uganda had zero cash crops or taxes",
                        "Uganda had very few permanent European settlers seizing peasant highlands (remaining a Protectorate with indigenous African smallholder farming), making internal kingdom/federal balance—not white settler land—the main hurdle",
                        "Britain fought a 10-year guerrilla war across Teso",
                        "Uganda never joined British rule until 1950"
                    ),
                    correctIndex = 1,
                    explanation = "Without a dominant white settler highland lobby like Kenya's White Highlands, Uganda's decolonization pivoted on constitutional talks balancing Buganda, other kingdoms, and unitary nationalists."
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
                    scenario = "Elderly factory workers in Jinja remember how after August 1972 sugar, soap, salt, and hoe blades vanished from shelves, textile mills halted without spare parts, and desperate citizens paid tenfold 'magendo' black-market prices.",
                    question = "Which government decree directly triggered this 1970s industrial and supply-chain collapse?",
                    options = listOf(
                        "The 1997 Universal Primary Education reform",
                        "Idi Amin's 1972 'Economic War' expelling ~60,000–80,000 Asian industrialists and traders and allocating firms to untrained managers",
                        "The 1955 Namirembe Agreement",
                        "Creation of the East African e-Passport"
                    ),
                    correctIndex = 1,
                    explanation = "Expelling skilled entrepreneurs, technicians, and taxpayers crippled factories, agriculture processing, and tax revenues, fueling inflation and magendo."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q2",
                    scenario = "In a History class debate, S3 learners compare the April 1966 'Pigeonhole Constitution'—dropped into MPs' mail boxes to vote on unread under armed guard—with the 1989–1995 constitutional process.",
                    question = "Why is the 1995 Constitution regarded as far more democratic and enduring than the 1966/1967 documents?",
                    options = listOf(
                        "It was drafted privately by colonial governors",
                        "Justice Benjamin Odoki's Commission collected 25,000+ citizen memoranda across Uganda before a directly elected Constituent Assembly publicly debated and adopted it",
                        "Only army officers were allowed to vote on it",
                        "It abolished all local councils and courts"
                    ),
                    correctIndex = 1,
                    explanation = "Broad public consultation under the Odoki Commission and open Constituent Assembly debate anchored the 1995 Constitution in citizen ownership."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q3",
                    scenario = "After Parliament enacted the 1993 Cultural Leaders Statute and Article 246 of the 1995 Constitution restoring Buganda, Bunyoro, Tooro, and Busoga kingdoms, a kingdom minister asks whether the monarch may endorse a political party candidate during national elections.",
                    question = "How does Article 246 of the 1995 Constitution restrict cultural/traditional leaders?",
                    options = listOf(
                        "It appoints monarchs as regional governors",
                        "It restores cultural institutions solely for heritage and non-partisan community development while strictly barring them from joining or participating in partisan politics",
                        "It bans all cultural dances and languages",
                        "It obliges kings to chair the Electoral Commission"
                    ),
                    correctIndex = 1,
                    explanation = "Article 246 shields cultural unity by banning traditional leaders from partisan political campaigns or exercising coercive state power."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q4",
                    scenario = "In November 1964, voters in Buyaga and Bugangaizi overwhelmingly chose in a referendum to return from Buganda to Bunyoro. Soon afterward, Gold Scandal allegations rocked Parliament, five cabinet ministers were arrested in 1966, and federal troops stormed Mengo Lubiri.",
                    question = "What constitutional transformation resulted directly from this 1964–1967 escalation?",
                    options = listOf(
                        "Uganda formed a loose five-kingdom confederation",
                        "The UPC–KY alliance fractured, the 1962 Constitution was abrogated, and the 1967 Republican Constitution abolished all kingdoms and centralized presidential power",
                        "Britain re-colonized Uganda peacefully",
                        "Milton Obote resigned in favor of Kabaka Muteesa II"
                    ),
                    correctIndex = 1,
                    explanation = "The Lost Counties rift destroyed the UPC–KY coalition, culminating in the 1966 Mengo Crisis and the unitary 1967 Republican Constitution."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q5",
                    scenario = "A university graduate who uses a wheelchair wants to advocate in Uganda's Parliament for accessible school ramps and assistive technology alongside women and youth representatives.",
                    question = "Which specific constitutional mechanism introduced in 1995 guarantees parliamentary voice for historically marginalized groups?",
                    options = listOf(
                        "Colonial Indirect Rule",
                        "Affirmative Action representation reserving special parliamentary and LC seats for Women, Youth, Workers, and Persons with Disabilities",
                        "Property-based voting restrictions",
                        "Military decrees"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's 1995 Constitution embedded affirmative action quotas to guarantee representation for women, youth, workers, and PWDs."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q6",
                    scenario = "Between April 1979 (after UNLF and Tanzanian TPDF forces toppled Amin) and January 1986, Uganda cycled rapidly through Yusuf Lule (68 days), Godfrey Binaisa, the Military Commission, Obote II (1980–85), and Tito Okello—while civil war raged in the Luwero Triangle.",
                    question = "What underlying institutional failure caused such destructive political instability across 1979–1986?",
                    options = listOf(
                        "Excessive independence of the judiciary and Electoral Commission",
                        "Politicization of the military, disputed 1980 electoral processes, and absence of respected constitutional mechanisms for peaceful power transfer",
                        "Too many secondary schools in Luwero",
                        "Returning expropriated Asian properties too early"
                    ),
                    correctIndex = 1,
                    explanation = "When factions lacked trust in impartial elections and neutral security institutions, political disputes repeatedly turned into coups and armed insurgency."
                ),
                QuizQuestion(
                    id = "his_s3_t2_q7",
                    scenario = "In the 1990s, Uganda's government returned confiscated properties to returning Asian families, abolished fixed crop price controls, privatized loss-making parastatals, and launched Universal Primary Education (UPE, 1997).",
                    question = "What combined economic and social effects did these post-1986 recovery reforms achieve?",
                    options = listOf(
                        "Hyperinflation tripled and primary enrollment fell by half",
                        "Investor confidence and tax revenues rebounded, consumer goods returned to open shops, and primary school enrollment surged dramatically under UPE",
                        "Coffee and tea factories were shut permanently",
                        "Uganda abandoned all international trade"
                    ),
                    correctIndex = 1,
                    explanation = "Returning expropriated properties and liberalizing trade revived production and revenue, funding expanded public education (UPE 1997 / USE 2007)."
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
                    scenario = "A Mbarara dairy cooperative ships UHT milk into Kenya at 0% customs duty under the EAC Customs Union, yet border county inspectors hold its refrigerated trucks for six days demanding duplicate lab fees despite valid UNBS certificates.",
                    question = "How do regional economists classify this regulatory obstacle, and which EAC institution resolves such trade disputes?",
                    options = listOf(
                        "A Monetary Union benefit handled by UNESCO",
                        "A Non-Tariff Barrier (NTB) violating the EAC Common Market/Customs Union—appealable through EAC ministerial committees and the East African Court of Justice",
                        "An AfCFTA tariff increase imposed by UNRA",
                        "A One-Stop Border Post improvement"
                    ),
                    correctIndex = 1,
                    explanation = "Duplicate testing, sudden import bans, and extra roadblocks act as Non-Tariff Barriers eroding zero-tariff EAC trade integration."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q2",
                    scenario = "In 1977, East African Airways grounds its fleet, shared railway assets split bitterly, and Kenya closes its border with Tanzania after years of tension over where regional factories locate and sharp personal rivalry between Kampala and Dar es Salaam.",
                    question = "Which combined factors caused the collapse of the original 1967 East African Community?",
                    options = listOf(
                        "Introduction of the East African e-Passport",
                        "Perceived unequal industrial gains favoring Kenya, capitalist vs Ujamaa socialist ideological rivalry, and Idi Amin–Julius Nyerere political hostility",
                        "Admission of DRC and Somalia in 1976",
                        "Excessive funding of the East African Legislative Assembly"
                    ),
                    correctIndex = 1,
                    explanation = "Asymmetric industrial concentration, Cold War ideological differences, and Amin–Nyerere antagonism fractured the first EAC in 1977."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q3",
                    scenario = "Evaluating why Africa dissolved the Organization of African Unity (OAU, 1963) in 2002, S3 students note that while the OAU Liberation Committee helped end colonialism and apartheid, its Charter forbade interfering in internal crises like the 1994 Rwandan Genocide.",
                    question = "Which decisive shift in Article 4(h) of the African Union (AU) Constitutive Act fixed that OAU weakness?",
                    options = listOf(
                        "Banning all African peacekeeping missions",
                        "Replacing strict non-interference with 'non-indifference'—granting the AU authority to intervene in a member state during genocide, war crimes, and crimes against humanity",
                        "Moving AU headquarters out of Addis Ababa to London",
                        "Disbanding the African Peace and Security Council"
                    ),
                    correctIndex = 1,
                    explanation = "While honoring OAU's decolonization legacy, the AU added Peace & Security intervention powers to prevent mass atrocities."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q4",
                    scenario = "Previously, maize trucks crossing from Tororo into Kenya queued twice at separate national customs compounds miles apart—losing 2–3 days and spoiling perishable cargo; today officers from both states sit side-by-side in one terminal.",
                    question = "What EAC trade-facilitation facility cut Malaba, Busia, and Mutukula border delays so sharply?",
                    options = listOf(
                        "Abolishing all cross-border roads",
                        "Joint One-Stop Border Posts (OSBPs) integrated with the Single Customs Territory",
                        "Replacing bank transfers with barter trade",
                        "Mandatory 30-day truck quarantine"
                    ),
                    correctIndex = 1,
                    explanation = "OSBPs house Uganda and neighboring customs, immigration, and standards agencies in one shared complex for single-stop clearance."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q5",
                    scenario = "A Ugandan software engineer hired by a fintech firm in Kigali travels through Gatuna using her blue East African e-Passport and receives a zero-fee partner-state work permit, while Uganda and Rwanda also debate a future single currency.",
                    question = "Which EAC integration pillar currently enables her free labor mobility, and which step still lies ahead on the C-C-M-P ladder?",
                    options = listOf(
                        "She is using Political Federation; Customs Union lies ahead",
                        "She is exercising the 2010 Common Market Protocol; the single currency Monetary Union and Political Federation still lie ahead",
                        "She relies on the 1945 Manchester Congress",
                        "She relies on the 1900 Buganda Agreement"
                    ),
                    correctIndex = 1,
                    explanation = "EAC's four stages run Customs Union (2005) -> Common Market (2010, labor/goods mobility) -> Monetary Union -> Political Federation."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q6",
                    scenario = "At the 1945 Fifth Pan-African Congress in Manchester, delegates including Kwame Nkrumah (Ghana) and Jomo Kenyatta (Kenya) shifted away from polite petitions for mild colonial reforms toward mass strikes, boycotts, and immediate independence.",
                    question = "How did the 1945 Manchester Congress differ from earlier 1900–1927 Pan-African gatherings led by diaspora intellectuals?",
                    options = listOf(
                        "It asked European empires to rule Africa for another century",
                        "Continental African leaders took charge, uniting trade unions, farmers, and students behind uncompromising immediate decolonization",
                        "It opposed universal adult suffrage",
                        "It excluded West and East African delegates"
                    ),
                    correctIndex = 1,
                    explanation = "Manchester 1945 localized Pan-Africanism inside Africa, mobilizing grassroots workers and youth for direct independence struggles."
                ),
                QuizQuestion(
                    id = "his_s3_t3_q7",
                    scenario = "Currently, African countries conduct only ~15% of their total trade with one another compared to >60% inside Europe, partly because colonial railways ran strictly from mines to seaports rather than linking neighboring African cities.",
                    question = "How does the African Continental Free Trade Area (AfCFTA) aim to fix this post-colonial trade bottleneck?",
                    options = listOf(
                        "By raising tariffs to 50% between neighboring African capitals",
                        "By progressively eliminating intra-African tariffs across 50+ states while investing in cross-border corridors, digital payments, and regional value chains",
                        "By exporting only raw unprocessed minerals to Europe",
                        "By dissolving the East African Community"
                    ),
                    correctIndex = 1,
                    explanation = "AfCFTA creates the world's largest free-trade area by country count, incentivizing cross-border infrastructure and intra-African manufacturing."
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
                    scenario = "Following the 1919 Treaty of Versailles, defeated Germany forfeits all African colonies. Former German East Africa is divided: Tanganyika passes to British oversight with mandatory annual reports to Geneva, while Ruanda-Urundi goes to Belgium.",
                    question = "Under which specific international legal arrangement did Britain govern Tanganyika between the two World Wars?",
                    options = listOf(
                        "An EAC Common Market Protocol",
                        "A League of Nations Mandate (Class B Mandate)",
                        "The 1900 Buganda Agreement",
                        "The Non-Aligned Movement Charter"
                    ),
                    correctIndex = 1,
                    explanation = "Under Versailles (1919), German colonies became League of Nations Mandates requiring administering powers to report on welfare and non-fortification."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q2",
                    scenario = "During the 1970s Cold War, both Washington and Moscow rush weapons and conditional loans into the Horn of Africa and Southern Africa, pressuring young African presidents to sign exclusive military-base pacts against the rival superpower.",
                    question = "Which collective foreign-policy doctrine traced to 1955 Bandung and 1961 Belgrade allowed African states to resist bloc domination?",
                    options = listOf(
                        "Joining the Warsaw Pact permanently",
                        "Positive Non-Alignment through the Non-Aligned Movement (NAM)",
                        "Requesting immediate return to British colonial rule",
                        "Dissolving the Organization of African Unity"
                    ),
                    correctIndex = 1,
                    explanation = "NAM protected post-colonial sovereignty by engaging both capitalist and socialist nations without joining military alliances."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q3",
                    scenario = "After fire damages Kampala's historic Kasubi Royal Tombs, Ugandan heritage architects partner with an international UN body to restore traditional barkcloth-and-reed architecture and preserve World Heritage conservation records.",
                    question = "Which UN specialized agency coordinates global World Heritage Sites, science, and education partnerships?",
                    options = listOf("WHO", "UNESCO", "IMF", "WTO"),
                    correctIndex = 1,
                    explanation = "UNESCO safeguards designated World Heritage monuments globally, including Kasubi Tombs, Bwindi, and Rwenzori Mountains National Park."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q4",
                    scenario = "A European delegation touring Bidi Bidi (Yumbe) and Nakivale (Isingiro) notes that refugees from South Sudan and DRC receive arable land plots, free movement, right to work, and integration into local Ugandan public schools.",
                    question = "Which Ugandan statute and pair of UN agencies anchor this progressive self-reliance refugee response?",
                    options = listOf(
                        "The 1900 Crown Land Ordinance and IBEACo",
                        "Uganda's Refugee Act (2006) partnered with UNHCR and the World Food Programme (WFP)",
                        "The 1967 Constitution and League of Nations",
                        "The 1884 Berlin Act"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's 2006 Refugee Act grants movement and livelihood rights, operationalized alongside UNHCR shelter/protection and WFP food support."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q5",
                    scenario = "During an emergency UN crisis session over an armed cross-border invasion, fourteen of fifteen Security Council members vote for decisive intervention—yet one permanent member casts a single 'No' vote, instantly blocking the binding resolution.",
                    question = "Which structural flaw of the 1945 UN Charter explains this deadlock, and why do African leaders demand Security Council reform?",
                    options = listOf(
                        "African countries hold too many permanent veto seats",
                        "The P5 veto power (USA, UK, France, Russia, China) lets any one permanent member paralyze enforcement, while Africa lacks a permanent seat despite hosting most peacekeeping missions",
                        "The General Assembly forbids peace resolutions",
                        "WHO refuses to cooperate with the Secretary-General"
                    ),
                    correctIndex = 1,
                    explanation = "P5 veto power stalls action whenever major powers clash, fueling Africa's Ezulwini Consensus demand for permanent Security Council seats."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q6",
                    scenario = "In 1941, British Prime Minister Winston Churchill and U.S. President Franklin Roosevelt sign the Atlantic Charter declaring 'the right of all peoples to choose the form of government under which they will live'—only for Churchill to claim later it applied to Nazi-occupied Europe, not colonies.",
                    question = "How did African nationalist leaders in Uganda and across the continent turn the 1941 Atlantic Charter against colonialism?",
                    options = listOf(
                        "They agreed Africans were excluded from Clause 3",
                        "They cited the Charter's universal anti-tyranny language alongside WWII KAR sacrifices to prove British hypocrisy and mobilize UN/global support for independence",
                        "They burned all copies of the Charter",
                        "They asked Axis powers to colonize East Africa"
                    ),
                    correctIndex = 1,
                    explanation = "African intellectuals seized upon the Atlantic Charter's self-determination promise to challenge colonial legitimacy globally after 1945."
                ),
                QuizQuestion(
                    id = "his_s4_t1_q7",
                    scenario = "During WWI (1914–1918), over 150,000 East Africans—including thousands of Ugandan Carrier Corps porters—hauling heavy ammunition on foot across swampy Tanganyika suffered higher death rates from dysentery, malaria, and exhaustion than from bullets.",
                    question = "What profound socio-economic consequences did WWI Carrier Corps mobilization inflict on rural Uganda?",
                    options = listOf(
                        "Rural homesteads instantly gained motorized tractors",
                        "Severe loss of able-bodied young male farm labor caused food shortages, family hardship, and spread epidemic diseases (like the 1918 influenza) along returning routes",
                        "Britain canceled all poll taxes in 1918",
                        "Buganda gained coastal ports on the Indian Ocean"
                    ),
                    correctIndex = 1,
                    explanation = "Forced wartime conscription disrupted peasant farming, left high mortality from disease, and strained colonial societies even far from European trenches."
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
                    scenario = "Two neighboring clans in Kitgum have shunned each other for years after an accidental death during a land dispute. Rather than prolonged prison hostility that leaves families bitter, elders convene both sides to confess full truth, agree cattle compensation ('culu kwor'), and share a cup together.",
                    question = "Which traditional Acholi restorative justice mechanism restores social harmony here, and how does it differ from purely punitive jail?",
                    options = listOf(
                        "Passing a new District Tax Ordinance",
                        "Mato Oput restorative justice—centering on truth-telling, symbolic compensation, and drinking bitter oput root to heal clan relationships rather than retributive isolation alone",
                        "Unilateral military siege",
                        "Secret commercial arbitration"
                    ),
                    correctIndex = 1,
                    explanation = "Mato Oput prioritizes community healing, restitution, and reconciliation so broken neighborly ties mend durably."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q2",
                    scenario = "After a classroom construction firm delays roofing by four months, the School Board and contractor fail to reach a voluntary compromise. Both sign a formal clause inviting a neutral retired structural engineer to hear invoices and issue a decision that both are legally bound to obey.",
                    question = "How does this third-party process (Arbitration) differ from Mediation?",
                    options = listOf(
                        "Arbitration has no third party",
                        "Unlike a mediator who facilitates voluntary compromise, an arbitrator hears evidence and delivers a binding award enforceable against both parties",
                        "Mediation always sends contractors to prison",
                        "Arbitration forbids looking at contracts"
                    ),
                    correctIndex = 1,
                    explanation = "Mediation empowers disputants to craft a voluntary deal; arbitration empowers an agreed third party to hand down a binding ruling."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q3",
                    scenario = "An audit reveals a sub-county official secretly inserted 12 non-existent 'ghost teachers' onto the payroll and split procurement kickbacks ('10%') with a road contractor whose culverts collapsed after two rains.",
                    question = "Which constitutional accountability bodies in Uganda investigate abuse of office, audit public funds, and prosecute procurement theft?",
                    options = listOf(
                        "UNEB and URSB",
                        "Inspectorate of Government (IGG), Office of the Auditor General, PPDA, and the Anti-Corruption Division of the High Court",
                        "NEMA and Uganda Wildlife Authority",
                        "Civil Aviation Authority"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Constitution and Leadership Code empower the IGG, Auditor General, PPDA, and Anti-Corruption Court to expose and prosecute graft."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q4",
                    scenario = "Preparing for Uganda's 9 October Independence Day parade, S4 learners examine the national symbols: the Crested Crane standing on one leg on the Flag's black-yellow-red stripes, and the Coffee, Cotton, Kob, Sun, and Nile on the Coat of Arms.",
                    question = "What do the raised crane leg, black-yellow-red bands, and agricultural border symbols collectively signify?",
                    options = listOf(
                        "Conquest and endless winter",
                        "A gentle peaceful nation moving forward (raised crane leg), African people/abundant sunshine/African brotherhood (flag colours), and agricultural wealth watered by Nile/Victoria (Coat of Arms)",
                        "Six political parties and foreign aid",
                        "Banning all export farming"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Flag and Coat of Arms celebrate African identity, sunshine, brotherhood, peaceful progress, rich wildlife, and agrarian strength."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q5",
                    scenario = "After cattle rustling erupts between neighboring grazing corridors in Karamoja, local officials pair Akiriket elder assemblies under sacred trees with LC peace committees and UPDF community-policing patrols.",
                    question = "Why does combining traditional Akiriket elder mediation with state policing build deeper peace than force alone?",
                    options = listOf(
                        "Elders encourage midnight raids",
                        "Elder assemblies wield local moral authority to name raiders, return stolen cattle, and negotiate dry-season grazing access backed by lawful state security",
                        "It abolishes all livestock keeping",
                        "It removes boreholes from pastures"
                    ),
                    correctIndex = 1,
                    explanation = "Pairing traditional legitimacy and resource-sharing diplomacy with fair law enforcement tackles both immediate theft and root drought pressures."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q6",
                    scenario = "Two secondary schools argue fiercely over an inter-school football replay: captains sit down face-to-face over soda with zero outsiders, listen calmly to match logs, and agree on a neutral replay date.",
                    question = "Which peaceful conflict-resolution method did the two school captains use, and why did it preserve friendship?",
                    options = listOf(
                        "Adjudication in the Supreme Court",
                        "Direct Negotiation—saving cost, time, and pride because both parties owned the win-win solution voluntarily",
                        "Hostile boycotts",
                        "Mob intimidation"
                    ),
                    correctIndex = 1,
                    explanation = "Negotiation relies on direct respectful communication between parties to craft mutually acceptable terms quickly."
                ),
                QuizQuestion(
                    id = "his_s4_t2_q7",
                    scenario = "While a student club celebrates Independence Day wearing national colors, one prefect regularly dumps plastic bottles into school storm drains, steals library pages, and whispers ethnic slurs against new S1 students.",
                    question = "Why does true Ugandan patriotism reject that prefect's behavior?",
                    options = listOf(
                        "Patriotism applies only to soldiers",
                        "Genuine patriotism means ethical citizenship—protecting shared public infrastructure, guarding nature, upholding integrity, and treating every Ugandan across ethnicities with dignity",
                        "Wearing flag badges excuses vandalism",
                        "Patriotism forbids planting trees"
                    ),
                    correctIndex = 1,
                    explanation = "True patriotism translates national pride into daily honesty, environmental care, tax integrity, and inter-ethnic solidarity."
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
                    scenario = "A foreign lender offers Uganda a $120 million highway loan at commercial interest on strict condition that all asphalt, bulldozers, steel bridges, and lead engineers must be procured exclusively from companies based in the donor country.",
                    question = "What economic trap does this 'Tied Aid' condition create for a developing nation?",
                    options = listOf(
                        "It transfers maximum factory technology to local SMEs",
                        "Most borrowed capital flows immediately back to donor-country suppliers rather than building Ugandan industrial jobs, while Uganda still repays full principal and interest",
                        "It converts loans automatically into non-repayable grants",
                        "It eliminates Uganda's external debt service ratio"
                    ),
                    correctIndex = 1,
                    explanation = "Tied aid inflates procurement costs and denies local contractors contracts, reducing domestic multiplier gains while leaving full debt obligations."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q2",
                    scenario = "Previously, a cooperative in Mbale sold raw green Arabica beans abroad at $3/kg while European buyers roasted and sold packaged bags for $20/kg. After installing solar dryers, roasters, and UNBS-certified packaging, the cooperative exports finished branded Ugandan coffee across East Africa at $11/kg.",
                    question = "How does this cooperative's strategy advance Uganda Vision 2040?",
                    options = listOf(
                        "It promotes medical brain drain",
                        "It executes agro-industrial value addition—capturing higher foreign exchange, industrial jobs, and peasant-to-modern transformation",
                        "It depends on emergency food relief",
                        "It abandons regional EAC markets"
                    ),
                    correctIndex = 1,
                    explanation = "Agro-processing retains processing profits and factory employment inside Uganda, directly fulfilling Vision 2040 transformation goals."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q3",
                    scenario = "Over three years, nearly half of a Ugandan public university's newly graduated specialist nurses and doctors emigrate to hospitals in Europe and the Middle East seeking higher wages and modern diagnostic equipment.",
                    question = "Which globalization challenge does this trend illustrate, and what balanced domestic policy best slows it?",
                    options = listOf(
                        "Tied aid; respond by closing nursing schools",
                        "Brain Drain; respond by improving domestic health-worker pay, upgrading regional hospital equipment, and offering career/research incentives",
                        "Cultural imperialism; ban foreign languages",
                        "Tariff walls; confiscate citizens' passports"
                    ),
                    correctIndex = 1,
                    explanation = "Brain drain exports publicly subsidized human capital; retaining professionals requires competitive conditions, equipment, and career growth at home."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q4",
                    scenario = "Kampala garment cooperatives struggle against ultra-cheap subsidized foreign imports despite Uganda's 'Buy Uganda Build Uganda' (BUBU) policy, citing costly electricity tariffs and inconsistent seam finishing.",
                    question = "Which comprehensive industrial strategy equips Ugandan manufacturers to win buyers under globalization?",
                    options = listOf(
                        "Lowering product quality and raising factory power rates",
                        "Reliable affordable hydro/industrial-park power, vocational skilling, strict UNBS quality certification, and BUBU public procurement preference",
                        "Shutting down Uganda's internet gateways",
                        "Closing border posts to all raw spare parts"
                    ),
                    correctIndex = 1,
                    explanation = "Competitiveness demands lower energy/transport costs, skilled artisans, consistent UNBS standards, and supportive local procurement."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q5",
                    scenario = "In a national treasury review, analysts warn that 32% of Uganda's domestic tax collections now go purely to paying debt interest and principal, squeezing budgets for rural health centres and science laboratories.",
                    question = "What strategic fiscal lesson does this debt-service crunch highlight for national self-reliance?",
                    options = listOf(
                        "Sovereign debts never require repayment",
                        "Excessive non-concessional borrowing crowds out social services—requiring domestic URA tax expansion, zero corruption, and borrowing strictly for high-return infrastructure",
                        "Uganda should abolish domestic revenue collection",
                        "Foreign grants should fund 100% of civil-servant salaries"
                    ),
                    correctIndex = 1,
                    explanation = "Disciplined borrowing paired with broad fair domestic taxation and export earnings protects social investments from debt distress."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q6",
                    scenario = "Sitting in Soroti, a young software developer builds mobile accounting apps for Kenyan pharmacies and earns foreign currency via digital transfers, while simultaneously her elderly neighbors worry youths abandon indigenous songs and languages for foreign social-media trends.",
                    question = "What balanced assessment of Globalization does this pair of observations reveal?",
                    options = listOf(
                        "Globalization is 100% harmful with zero benefits",
                        "Globalization unlocks borderless remote work, technology transfer, and e-commerce alongside cultural homogenization risks requiring intentional preservation of local heritage",
                        "Digital apps work only inside Kampala",
                        "Indigenous languages cannot exist alongside ICT"
                    ),
                    correctIndex = 1,
                    explanation = "Globalization brings both economic/ICT opportunity and cultural pressure, calling nations to harness digital markets while safeguarding heritage."
                ),
                QuizQuestion(
                    id = "his_s4_t3_q7",
                    scenario = "Under Uganda Vision 2040 and the Parish Development Model (PDM), planners seek to lift 39% of households stuck in subsistence farming ('working only for the stomach') into commercial production, industrial parks, and ICT services.",
                    question = "Which core Vision 2040 drivers must work together so rural households graduate sustainably into the money economy?",
                    options = listOf(
                        "Unpaved seasonal tracks and raw maize exports",
                        "Parish enterprise capital (PDM) + reliable energy/transport corridors + agro-processing/industrial parks + vocational STEM/entrepreneurship education",
                        "Subsidized imported snacks and betting kiosks",
                        "Abolishing cooperatives and rural banking"
                    ),
                    correctIndex = 1,
                    explanation = "Combining accessible parish finance, infrastructure (power/rail/roads), value-adding markets, and skilled human capital transforms subsistence livelihoods."
                )
            )
        )
    )
}
