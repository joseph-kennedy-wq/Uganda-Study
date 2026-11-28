package com.example.data.curriculum

object KiswahiliData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "kis_s1_t1",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Maamkizi, Adabu na Utambulisho (Greetings & Introductions)",
            competency = "Greet peers, elders, and teachers politely at different times of day and introduce oneself, family members, and origins accurately in Kiswahili.",
            textbookSource = "NCDC Kiswahili Learner's Book S1 (Sura ya 1–2) • MK Kiswahili Sekondari S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Maamkizi ya Heshima na Nyakati za Siku",
                    overview = "Katika utamaduni wa Kiswahili na Afrika Mashariki, maamkizi huonyesha heshima kwa umri na cheo. Mwanafunzi lazima atofautishe maamkizi ya rika na ya wazee.",
                    keyPoints = listOf(
                        "Shikamoo! (kwa wakubwa/walimu/wazazi) -> Jibu: Marahaba! (kwa mmoja au wengi; au 'Marahabani' si sanifu—sema 'Marahaba!').",
                        "Maamkizi ya kawaida: Habari za asubuhi / mchana / jioni / nyumbani? -> Jibu: Nzuri / Njema / Salama (si 'nzuri sana' tu bila kujibu adabu 'Asante').",
                        "Hujambo? (kwa mtu mmoja) -> Sijambo! Hamjambo? (kwa watu wengi) -> Hatujambo! Hawajambo? -> Hawajambo!",
                        "Maamkizi ya kirafiki/marika: Mambo? -> Poa/Safi; Vipi? -> Safi; Hali gani? -> Nzuri/Salama."
                    ),
                    workedExample = "Mazungumzo mafupi:\nMwanafunzi: Shikamoo Mwalimu!\nMwalimu: Marahaba Amina! Habari za asubuhi?\nMwanafunzi: Nzuri sana Mwalimu, asante.",
                    ugandaContext = "Katika shule za Uganda na mipakani mwa Busia au Malaba, kutumia 'Shikamoo' kwa wakubwa na 'Hamjambo' darasani hujenga heshima na mawasiliano bora."
                ),
                SummarySection(
                    heading = "Kujitambulisha na Familia (Viwakilishi Nafsi & Vimilikishi)",
                    overview = "Kujitambulisha kwa ufasaha hutumia viwakilishi nafsi (mimi, wewe, yeye, sisi, nyinyi, wao) na viambishi vya nafsi katika vitenzi.",
                    keyPoints = listOf(
                        "Viwakilishi nafsi: Mimi (ni-), Wewe (u-), Yeye (a-), Sisi (tu-), Nyinyi (m-), Wao (wa-). Mfano: 'Mimi ninatoka Mbale; sisi tunaishi Jinja.'",
                        "Majina ya familia: Baba, Mama, Kaka (brother), Dada (sister), Babu (grandfather), Bibi/Nyanya (grandmother), Mjomba (maternal uncle), Shangazi (paternal aunt).",
                        "Vimilikishi vya ngeli A-WA: -angu (my), -ako (your), -ake (his/her), -etu (our), -enu (your pl.), -ao (their). Kwa umoja wa ngeli ya M-WA tumia w-: 'rafiki wangu / rafiki zangu', lakini familia hutumia y-/z- kwa baadhi ('baba yangu', 'ndugu zangu').",
                        "Kutoa shukrani na maagano: Asante sana -> Karibu / Starehe; Kwaheri (umoja) / Kwaherini (wingi)."
                    ),
                    workedExample = "Utambulisho kamili: 'Jina langu ni Okello Brian. Nina miaka kumi na mitatu. Ninatoka Wilaya ya Lira, nami ninasoma Kidato cha Kwanza.'",
                    ugandaContext = "Wanafunzi wa Kidato cha Kwanza (S1) wanapokutana na wenzao kutoka wilaya mbalimbali za Uganda na Jumuiya ya Afrika Mashariki hutumia Kiswahili kujenga urafiki."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Shikamoo", "Salamu ya heshima kutoka kwa mdogo kwenda kwa mkubwa; hujibiwa 'Marahaba'."),
                KeyTerm("Hamjambo / Hatujambo", "Maamkizi ya wingi ('How are you all?' / 'We are fine')."),
                KeyTerm("Viwakilishi Nafsi", "Maneno na viambishi vinavyowakilisha nafsi: mimi (ni-), wewe (u-), yeye (a-), sisi (tu-), nyinyi (m-), wao (wa-)."),
                KeyTerm("Kwaherini", "Tamko la kuagana na watu zaidi ya mmoja.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s1_t1_q1",
                    scenario = "Asubuhi mapema shuleni Gulu, Mwanafunzi Amina anakutana na Mwalimu Mkuu langoni akiingia ofisini.",
                    question = "Ni maamkizi gani ya heshima ambayo Amina anapaswa kuanza nayo, na Mwalimu Mkuu atamjibu vipi?",
                    options = listOf(
                        "Amina: 'Mambo!' -> Mwalimu: 'Poa!'",
                        "Amina: 'Shikamoo Mwalimu!' -> Mwalimu: 'Marahaba!'",
                        "Amina: 'Hamjambo!' -> Mwalimu: 'Sijambo!'",
                        "Amina: 'Kwaheri!' -> Mwalimu: 'Asante!'"
                    ),
                    correctIndex = 1,
                    explanation = "Mtoto au mwanafunzi akimsalimia mkubwa au mwalimu kwa heshima husema 'Shikamoo!' na mkubwa hujibu 'Marahaba!'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q2",
                    scenario = "Mwalimu wa Kiswahili ameingia darasani mwa S1 na kuwasalimia wanafunzi wote kwa pamoja: 'Hamjambo wanafunzi?'",
                    question = "Wanafunzi wote wanapaswa kujibu kwa pamoja kwa maneno gani sanifu?",
                    options = listOf(
                        "Sijambo Mwalimu!",
                        "Hatujambo Mwalimu!",
                        "Hawajambo Mwalimu!",
                        "Marahaba Mwalimu!"
                    ),
                    correctIndex = 1,
                    explanation = "'Hamjambo?' huuliza wingi ('nyinyi'), hivyo jibu la nafsi ya kwanza wingi ('sisi') ni 'Hatujambo!'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q3",
                    scenario = "Katika kikao cha klabu ya Kiswahili mjini Jinja, Musa anawaeleza wenzake kuhusu mama yake anayefanya kazi sokoni.",
                    question = "Ni sentensi ipi inayotumia kimilikishi na kiambishi nafsi kwa usahihi?",
                    options = listOf(
                        "Mama yangu anauza matunda sokoni.",
                        "Mama wangu ninauza matunda sokoni.",
                        "Mama changu anauza matunda sokoni.",
                        "Mama zangu wanauza matunda sokoni."
                    ),
                    correctIndex = 0,
                    explanation = "Nomino za familia kama 'mama' na 'baba' huchukua kimilikishi 'yangu' (umoja) na kiambishi kipatanishi cha ngeli ya A-WA katika kitenzi ('anauza')."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q4",
                    scenario = "Wakati wa kumaliza hotuba yake mbele ya wazazi na wanafunzi wa Kidato cha Kwanza, kiongozi wa wanafunzi anataka kuagana na hadhira nzima.",
                    question = "Je, atumie tamko lipi la kuagana na umati huo?",
                    options = listOf(
                        "Kwaheri",
                        "Kwaherini",
                        "Sijambo",
                        "Habari za asubuhi"
                    ),
                    correctIndex = 1,
                    explanation = "Kwa kuwa anaagana na watu wengi, kiambishi cha wingi '-ni' huongezwa na kuwa 'Kwaherini!'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q5",
                    scenario = "Juma na Sarah wametumwa kuwapokea wageni kutoka Tanzania shuleni kwao Masaka. Sarah anajitambulisha yeye na Juma kwa pamoja.",
                    question = "Ni sentensi ipi sahihi kwa umoja wa nafsi ya kwanza wingi ('Sisi')?",
                    options = listOf(
                        "Sisi tunasoma Kidato cha Kwanza hapa Masaka.",
                        "Sisi ninasoma Kidato cha Kwanza hapa Masaka.",
                        "Sisi wanasoma Kidato cha Kwanza hapa Masaka.",
                        "Sisi unasoma Kidato cha Kwanza hapa Masaka."
                    ),
                    correctIndex = 0,
                    explanation = "Kiwakilishi nafsi 'Sisi' hupatanishwa na kiambishi 'tu-' katika kitenzi ('tunasoma')."
                )
            )
        ),
        StudyTopic(
            id = "kis_s1_t2",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Ngeli za Nomino (A-WA, KI-VI, M-MI, JI-MA, N-N)",
            competency = "Classify Kiswahili nouns into standard noun classes and apply accurate subject concords (vipatanishi) in singular and plural sentences.",
            textbookSource = "NCDC Kiswahili Learner's Book S1 (Sura ya 3–5) • Baroque Kiswahili Sekondari",
            summarySections = listOf(
                SummarySection(
                    heading = "Misingi ya Ngeli za Nomino na Upatanisho wa Kisarufi",
                    overview = "Kila nomino ya Kiswahili iko katika ngeli (noun class) maalum inayoamua umbo la wingi, vivumishi, na kiambishi cha kitenzi (kipatanishi).",
                    keyPoints = listOf(
                        "Ngeli ya A-WA (viumbe hai — watu, wanyama, ndege, wadudu): Mtu/Watu, Mwalimu/Walimu, Mbuzi/Mbuzi -> Kipatanishi: a- (umoja) / wa- (wingi). Mfano: 'Ng'ombe anakula' -> 'Ng'ombe wanakula.'",
                        "Ngeli ya KI-VI (vitu na baadhi ya sehemu za mwili): Kiti/Viti, Kitabu/Vitabu, Chakula/Vyakula -> Kipatanishi: ki- / vi-. Mfano: 'Kitabu kimepotea' -> 'Vitabu vimepotea.'",
                        "Ngeli ya M-MI (miti, mimea, vitu asilia na sehemu za mwili): Mti/Miti, Mto/Mito, Mlango/Milango, Mkono/Mikono -> Kipatanishi: u- / i-. Mfano: 'Mti umeanguka' -> 'Miti imeanguka.'",
                        "Ngeli ya LI-YA / JI-MA (matunda, mawe, sehemu kubwa): Jicho/Macho, Embe/Maembe, Shamba/Mashamba -> Kipatanishi: li- / ya-. Mfano: 'Embe limeiva' -> 'Maembe yameiva.'",
                        "Ngeli ya I-ZI / N-N (nomino zisizobadilika kati ya umoja na wingi): Nyumba, Kalamu, Meza, Barabara, Siku -> Kipatanishi: i- / zi-. Mfano: 'Meza imevunjika' -> 'Meza zimevunjika.'"
                    ),
                    workedExample = "Mabadiliko ya Umoja -> Wingi:\nUmoja: 'Mkulima mzuri alipanda mti mmoja shambani.'\nWingi: 'Wakulima wazuri walipanda miti mingi mashambani.'",
                    ugandaContext = "Kuepuka makosa ya ngeli ('vitu mingi' badala ya 'vitu vingi', au 'kalamu zangu imepotea' badala ya 'imepotea/zimepotea') ni msingi wa ufaulu katika mitihani ya UNEB."
                ),
                SummarySection(
                    heading = "Tarakimu, Saa za Afrika Mashariki na Siku za Wiki",
                    overview = "Mfumo wa saa wa Kiswahili huanza kuhesabu kuanzia mawio (Saa 1 asubuhi = 7:00 a.m.) na machweo (Saa 1 jioni = 7:00 p.m.), tofauti na saa ya Kiingereza.",
                    keyPoints = listOf(
                        "Kanuni ya Saa ya Kiswahili: Ongeza au toa saa 6! Mfano: 8:00 a.m. = Saa mbili asubuhi (8 - 6 = 2); 1:00 p.m. = Saa saba mchana (1 + 6 = 7); 9:00 p.m. = Saa tatu usiku.",
                        "Dakika: 'na dakika...' (past) au 'kasoro dakika...' (to), 'na nusu' (half past), 'na robo' (quarter past), 'kasorobo' (quarter to).",
                        "Siku za wiki: Jumamosi (Saturday - siku ya kwanza), Jumapili, Jumatatu, Jumanne, Jumatano, Alhamisi, Ijumaa.",
                        "Miezi: Januari hadi Desemba au Mwezi wa Kwanza hadi wa Kumi na Mbili."
                    ),
                    workedExample = "8:15 a.m. -> Saa mbili na robo asubuhi.\n3:45 p.m. -> Saa kumi kasorobo alasiri (au Saa tisa na dakika arobaini na tano).",
                    ugandaContext = "Vipindi vya redio kama UBC na ratiba za mabasi Kampala–Mbale hutumia mfumo wa saa wa Kiswahili ambao mara nyingi huwachanganya wanafunzi wapya."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Ngeli", "Kundi la nomino lenye upatanisho sawa wa kisarufi katika umoja na wingi."),
                KeyTerm("Kipatanishi", "Kiambishi katika kitenzi au kivumishi kinachowiana na ngeli ya nomino (k.m. ki-/vi-, u-/i-)."),
                KeyTerm("Ngeli ya A-WA", "Ngeli inayohusu viumbe hai wote wakiwemo watu, wanyama, ndege, na samaki."),
                KeyTerm("Saa za Kiswahili", "Mtindo wa kuhesabu saa kuanzia 6:00 a.m. (alfajiri) na 6:00 p.m. (jioni).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s1_t2_q1",
                    scenario = "Katika maabara ya shule mjini Entebbe, mwalimu anawaagiza wanafunzi wa S1 kuandika taarifa kuhusu viti na meza zilizowekwa nje. Kiti kimoja kilikuwa kimevunjika.",
                    question = "Sentensi 'Kiti kizuri kimevunjika' ikigeuzwa kuwa WINGI itakuwa ipi?",
                    options = listOf(
                        "Viti mazuri yamevunjika.",
                        "Viti vizuri vimevunjika.",
                        "Kiti vizuri vimevunjika.",
                        "Viti mizuri imevunjika."
                    ),
                    correctIndex = 1,
                    explanation = "'Kiti' kiko katika ngeli ya KI-VI; wingi wake ni 'Viti' na kipatanishi chake katika kivumishi na kitenzi ni 'vi-' ('vizuri vimevunjika')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q2",
                    scenario = "Wakati wa mradi wa kupanda miti Wilayani Bududa, mwandishi wa habari za shule aliandika kuhusu mti wa mkuyu uliokua haraka.",
                    question = "Ni sentensi ipi inayoonyesha upatanisho sahihi wa ngeli ya M-MI katika wingi wa 'Mti mrefu umeota'?",
                    options = listOf(
                        "Miti mirefu imeota.",
                        "Miti marefu yameota.",
                        "Miti mirefu zimeota.",
                        "Wamiti warefu wameota."
                    ),
                    correctIndex = 0,
                    explanation = "Ngeli ya M-MI huchukua kiambishi 'mi-' kwa nomino na kivumishi ('miti mirefu') na kipatanishi 'i-' kwenye kitenzi ('imeota')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q3",
                    scenario = "Ratiba ya mtihani wa Kiswahili katika shule ya upili ya Mbarara inaonyesha mtihani utaanza saa 9:30 a.m. asubuhi.",
                    question = "Saa 9:30 a.m. hutamkwaje kwa usahihi katika saa za Kiswahili?",
                    options = listOf(
                        "Saa tisa na nusu asubuhi",
                        "Saa tatu na nusu asubuhi",
                        "Saa nne na nusu asubuhi",
                        "Saa mbili na nusu asubuhi"
                    ),
                    correctIndex = 1,
                    explanation = "Kuanzia saa 6:00 a.m., saa 9:30 a.m. ni saa 3 na dakika 30 baada ya alfajiri, yaani 'Saa tatu na nusu asubuhi'."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q4",
                    scenario = "Mkulima kutoka Mbale amebeba maembe mengi sokoni. Embe moja limeanguka na kupasuka.",
                    question = "Ikiwa maembe matano yote yameiva, ni sentensi ipi sahihi kwa ngeli ya LI-YA?",
                    options = listOf(
                        "Maembe matano zimeiva.",
                        "Maembe matano yameiva.",
                        "Maembe matano wameiva.",
                        "Maembe matano imeiva."
                    ),
                    correctIndex = 1,
                    explanation = "'Embe/Maembe' iko katika ngeli ya LI-YA; wingi hutumia kipatanishi 'ya-' ('Maembe yameiva')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q5",
                    scenario = "Katika orodha ya vifaa vya darasa, wanafunzi wameandika: 'Kalamu zote ziko mezani.' Mgeni anauliza kuhusu kalamu moja nyekundu iliyopotea.",
                    question = "Sentensi sahihi ya umoja wa ngeli ya I-ZI kwa kalamu hiyo ni ipi?",
                    options = listOf(
                        "Kalamu nyekundu kimepotea.",
                        "Kalamu nyekundu imepotea.",
                        "Kalamu nyekundu limepotea.",
                        "Kalamu nyekundu umepotea."
                    ),
                    correctIndex = 1,
                    explanation = "'Kalamu' iko katika ngeli ya I-ZI (N-N); umoja hutumia kipatanishi 'i-' ('imepotea') na wingi hutumia 'zi-' ('zimepotea')."
                )
            )
        ),
        StudyTopic(
            id = "kis_s1_t3",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Nyakati za Vitenzi na Ukanusho (Tenses & Negation)",
            competency = "Form affirmative and negative verbs accurately across past, present, future, and perfect tenses to narrate events and school rules.",
            textbookSource = "NCDC Kiswahili Learner's Book S1 (Sura ya 6–8) • Fountain Kiswahili S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Viambishi vya Nyakati (NA, LI, TA, ME, HU)",
                    overview = "Kitenzi cha Kiswahili hubeba taarifa nne ndani ya neno moja: Nafsi/Ngeli + Wakati + (Yambwa) + Mzizi wa kitenzi.",
                    keyPoints = listOf(
                        "-na- (Wakati uliopo / sasa): 'Anasoma kitabu' (He/She is reading).",
                        "-li- (Wakati uliopita): 'Tulisafiri kwenda Arua jana' (We travelled yesterday).",
                        "-ta- (Wakati ujao): 'Watafanya mtihani kesho' (They will do the exam tomorrow).",
                        "-me- (Wakati timilifu — kitendo kimekamilika hivi punde): 'Mgeni amefika' (The guest has arrived).",
                        "hu- (Wakati wa mazoea — bila kiambishi nafsi!): 'Jua huchomoza mashariki' / 'Wanafunzi huamka mapema' (never write 'wanahuamka'!)."
                    ),
                    workedExample = "Uchambuzi wa kitenzi 'Waliimba': Wa- (nafsi ya 3 wingi) + -li- (wakati uliopita) + -imb- (mzizi) + -a (kiishio).",
                    ugandaContext = "Kuandika ripoti za shughuli za kilimo shuleni kunahitaji kubadilisha kwa usahihi kati ya '-li-' (tulipanda), '-na-' (tunapalilia), na '-ta-' (tutavuna)."
                ),
                SummarySection(
                    heading = "Kanuni za Ukanusho wa Nyakati (Negation Rules)",
                    overview = "Kukanusha sentensi za Kiswahili hakubadilishi kiambishi kimoja tu—huondoa viambishi vya wakati na kubadilisha mwisho wa kitenzi kwa wakati uliopo!",
                    keyPoints = listOf(
                        "Wakati uliopo (-na-): Ondoa -na-, badilisha kiambishi nafsi (ni->si-, u->hu-, a->ha-, tu->hatu-, m->ham-, wa->hawa-), na badilisha '-a' ya mwisho kuwa '-i'! Mfano: 'Ninasoma' -> 'Sisomi'; 'Anacheza' -> 'Hachezi'. (Vitenzi vya kigeni kama 'jibu', 'ishi' havibadiliki mwisho: 'Hajibu').",
                        "Wakati uliopita (-li-): Tumia '-ku-' badala ya '-li-' (bila kubadili '-a' ya mwisho!): 'Tulisoma' -> 'Hatukusoma'; 'Alifika' -> 'Hakufika'.",
                        "Wakati ujao (-ta-): Baki na '-ta-' lakini tumia nafsi kanushi: 'Nitaenda' -> 'Sitaenda'; 'Watakuja' -> 'Hawatakuja'.",
                        "Wakati timilifu (-me-): Tumia '-ja-' ('not yet'): 'Amekula' -> 'Hajakula'; 'Wamefika' -> 'Hawajafika'."
                    ),
                    workedExample = "Jedwali la Ukanusho wa 'Anapika' (She cooks):\nUliopo: Hapiki\nUliopita ('Alipika'): Hakupika\nUjao ('Atapika'): Hatapika\nTimilifu ('Amepika'): Hajapika",
                    ugandaContext = "Sheria za shule na matangazo ya afya ('Usitupe taka hapa', 'Hawakufika kwa wakati') hutegemea ukanusho sahihi."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Wakati Timilifu (-me-)", "Hali ya kitenzi kinachoonyesha kitendo kimekamilika hivi karibuni; hukanushwa kwa '-ja-'."),
                KeyTerm("Wakati wa Mazoea (hu-)", "Kiambishi kinachoonyesha jambo linalotendeka mara kwa mara bila kutumia kiambishi cha nafsi."),
                KeyTerm("Ukanusho wa -li-", "Kugeuza wakati uliopita kuwa kanushi kwa kuweka '-ku-' (k.m. 'walisema' -> 'hawakusema')."),
                KeyTerm("Mzizi wa Kitenzi", "Sehemu kuu ya kitenzi isiyobadilika inayobeba maana ya msingi (k.m. -som-, -lim-).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s1_t3_q1",
                    scenario = "Katika kikao cha kamati ya usafi shuleni Soroti, katibu anarekodi kuwa wanafunzi wa Kidato cha Kwanza walisafisha uwanja wote jana, lakini hawakugusa maabara.",
                    question = "Kama unakanusha sentensi 'Wanafunzi walisafisha maabara jana', ipi ni sahihi?",
                    options = listOf(
                        "Wanafunzi hawalisafisha maabara jana.",
                        "Wanafunzi hawakusafisha maabara jana.",
                        "Wanafunzi hawajasafisha maabara jana.",
                        "Wanafunzi hawasafishi maabara jana."
                    ),
                    correctIndex = 1,
                    explanation = "Katika wakati uliopita (-li-), ukanusho huondoa '-li-' na kutumia '-ku-' pamoja na kiambishi kanushi 'hawa-' -> 'hawakusafisha'."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q2",
                    scenario = "Mwalimu wa zamu anauliza kama mgeni rasmi tayari amewasili ukumbini. Mwanafunzi anajibu kuwa mgeni bado yuko njiani.",
                    question = "Jibu sahihi la kukanusha 'Mgeni amewasili' ('ame-' wakati timilifu) ni lipi?",
                    options = listOf(
                        "Mgeni hakuwasili.",
                        "Mgeni hajawasili.",
                        "Mgeni hawasili.",
                        "Mgeni hatawasili."
                    ),
                    correctIndex = 1,
                    explanation = "Wakati timilifu (-me-) hukanushwa kwa kiambishi '-ja-' chenye maana ya 'not yet' ('hajawasili')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q3",
                    scenario = "Katika insha fupi kuhusu utaratibu wa shule za Uganda, Kato anataka kueleza tabia ya kila siku kwamba wanafunzi wote huamka saa kumi na mbili alfajiri.",
                    question = "Ni sentensi ipi inayotumia wakati wa mazoea (hu-) kwa usahihi wa kisarufi?",
                    options = listOf(
                        "Wanafunzi wanahuamka mapema kila siku.",
                        "Wanafunzi huamka mapema kila siku.",
                        "Wanafunzi wahuamka mapema kila siku.",
                        "Wanafunzi lihuamka mapema kila siku."
                    ),
                    correctIndex = 1,
                    explanation = "Kiambishi cha mazoea 'hu-' hakitumii kiambishi cha nafsi wala ngeli mbele yake ('huamka', si 'wahuamka')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q4",
                    scenario = "Daktari wa shule anamwambia mwanafunzi aliyepimwa malaria: 'Unakunywa maji ya kuchemsha kila siku?' Mwanafunzi anakiri kuwa bado hafanyi hivyo.",
                    question = "Mwanafunzi atakanushaje sentensi 'Ninakunywa dawa sasa' kwa wakati uliopo?",
                    options = listOf(
                        "Sikunywa dawa sasa.",
                        "Sinywi dawa sasa.",
                        "Sinakunywi dawa sasa.",
                        "Sijanywa dawa sasa."
                    ),
                    correctIndex = 1,
                    explanation = "Kitenzi chenye silabi moja 'nywa' (kunywa) katika wakati uliopo kanushi hupoteza 'ku-', huchukua 'si-' na hubadilisha '-a' kuwa '-i': 'Sinywi'."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q5",
                    scenario = "Bodi ya shule imeamua kuahirisha safari ya michezo hadi muhula ujao kutokana na mvua nyingi Wilayani Kabale.",
                    question = "Ipi ni tafsiri sahihi ya ukanusho wa wakati ujao: 'Timu yetu itasafiri kesho'?",
                    options = listOf(
                        "Timu yetu haikusafiri kesho.",
                        "Timu yetu haitasafiri kesho.",
                        "Timu yetu haijasafiri kesho.",
                        "Timu yetu haisafiri kesho."
                    ),
                    correctIndex = 1,
                    explanation = "Wakati ujao (-ta-) huhifadhi '-ta-' yake na kuongeza kiambishi kanushi cha ngeli ya I-ZI ('hai-') -> 'haitasafiri'."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "kis_s2_t1",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Biashara, Masoko, Pesa na Vivumishi (Commerce & Adjectives)",
            competency = "Conduct polite buying-and-selling dialogues using Ugandan currency, quantifiers, and grammatically agreed adjectives.",
            textbookSource = "NCDC Kiswahili Learner's Book S2 (Sura ya 1–3) • Longhorn Kiswahili Sekondari S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Lugha ya Biashara, Bei na Pesa za Uganda",
                    overview = "Katika mazingira ya kibiashara ya Afrika Mashariki, ujuzi wa kuuliza bei, kupatana bei kwa heshima, na kutaja fedha kwa ufasaha ni muhimu.",
                    keyPoints = listOf(
                        "Maswali muhimu sokoni: 'Bei gani?', 'Unauza shilingi ngapi?', 'Unaweza kupunguza bei kidogo?', 'Chukua shilingi elfu tano.'",
                        "Msamiati wa soko: Mteja (customer), Muuzaji (seller), Risiti (receipt), Faida (profit), Hasara (loss), Punguzo (discount), Kipimo/Mizani (scale), Chenji (change/balance).",
                        "Tarakimu kubwa: 100 = mia moja; 1,000 = elfu moja; 10,000 = elfu kumi; 50,000 = elfu hamsini; 100,000 = laki moja (au elfu mia moja); 1,000,000 = milioni moja.",
                        "Matumizi ya 'kwa': 'Shilingi elfu tatu kwa kilo moja' (per kilogram)."
                    ),
                    workedExample = "Kujadiliana sokoni:\nMteja: Hujambo mama? Samahani, unauza ndizi hizi shilingi ngapi?\nMuuzaji: Sijambo mwanangu. Shilingi elfu kumi na mbili.\nMteja: Tafadhali nipunguzie hadi elfu kumi.\nMuuzaji: Haya, chukua kwa elfu kumi na mia tano.",
                    ugandaContext = "Katika masoko kama Owino (St. Balikuddembe), Mbale Central Market, na mipaka ya Busia, Kiswahili ni lugha kuu ya biashara kati ya Waganda, Wakenya, na Watanzania."
                ),
                SummarySection(
                    heading = "Vivumishi vya Sifa, Idadi na Viunganishi (Ngeli kwa Ngeli)",
                    overview = "Vivumishi hubadilika viambishi kulingana na ngeli ya nomino vinavyovielezea, isipokuwa vivumishi vya mkopo kama 'safi', 'bora', 'ghali', 'rahisi', 'tele'.",
                    keyPoints = listOf(
                        "Vivumishi vinavyochukua viambishi (-zuri, -kubwa, -dogo, -refu, -pya, -ngapi?): A-WA (m-/wa-: 'mteja mzuri / wateja wazuri'); KI-VI (ki-/vi-: 'kiatu kipya / viatu vipya'); M-MI (m-/mi-: 'mkoba mkubwa / mikoba mikubwa'); LI-YA (ø/ma-: 'nanasi kubwa / mananasi makubwa').",
                        "Vivumishi vya kigeni/kipekee HAVICHUKUI viambishi: 'maji safi', 'nguo ghali', 'bei rahisi', 'elimu bora' (kamwe usiandike 'masafi' au 'maghali'!).",
                        "Viunganishi vya kuunganisha mawazo: 'lakini' (but), 'ingawa' (although), 'kwa sababu / kwa kuwa' (because), 'hivyo / kwa hivyo' (therefore), 'badala ya' (instead of)."
                    ),
                    workedExample = "Tahadhari ya mtihani: 'Tulikula matunda safi na kunywa maziwa mazuri.' ('safi' haibadiliki, lakini '-zuri' inachukua 'ma-' kwa 'maziwa').",
                    ugandaContext = "Maandishi ya matangazo ya biashara na mazungumzo ya watalii katika hifadhi za taifa za Uganda huhitaji matumizi sahihi ya vivumishi vya bei na ubora."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Laki Moja", "Kiwango cha fedha sawa na elfu mia moja (100,000)."),
                KeyTerm("Kivumishi Kisichobadilika", "Kivumishi kama 'safi', 'bora', 'ghali', au 'rahisi' kisichoongezewa kiambishi cha ngeli."),
                KeyTerm("Punguzo la Bei", "Kiwango kinachopunguzwa kutoka kwenye bei ya awali ili kumvutia mteja."),
                KeyTerm("Risiti", "Karatasi au hati rasmi inayothibitisha malipo yamefanyika.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s2_t1_q1",
                    scenario = "Katika soko la mpakani Busia, mfanyabiashara kutoka Jinja ananunua gunia la maharagwe lenye bei ya UGX 150,000 na kupewa punguzo la UGX 25,000.",
                    question = "Bei mpya anayolipa (UGX 125,000) hutamkwaje kwa Kiswahili sanifu?",
                    options = listOf(
                        "Shilingi elfu kumi na mbili na mia tano",
                        "Shilingi laki moja na elfu ishirini na tano",
                        "Shilingi milioni moja na elfu ishirini na tano",
                        "Shilingi elfu mia mbili na hamsini"
                    ),
                    correctIndex = 1,
                    explanation = "100,000 ni 'laki moja' (au elfu mia moja) na 25,000 ni 'elfu ishirini na tano', hivyo 125,000 ni 'laki moja na elfu ishirini na tano'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q2",
                    scenario = "Mwanafunzi wa S2 ameandika tangazo la duka la shule akisifia bidhaa zao: 'Tunauza vitabu ________ na chaki ________ kwa bei ________.'",
                    question = "Ni kundi lipi la vivumishi linalokamilisha tangazo hilo kwa usahihi wa kisarufi?",
                    options = listOf(
                        "vizuri ... masafi ... marahisi",
                        "vizuri ... safi ... rahisi",
                        "mazuri ... safi ... rahisi",
                        "zuri ... msafi ... kirahisi"
                    ),
                    correctIndex = 1,
                    explanation = "'Vitabu' (ngeli ya KI-VI) huchukua 'vizuri', ilhali 'safi' na 'rahisi' ni vivumishi visivyobadilika kamwe kwa viambishi vya ngeli."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q3",
                    scenario = "Mteja amemaliza kulipia sare za shule katika duka la Kampala na anataka uthibitisho wa maandishi ili amwonyeshe mzazi wake nyumbani.",
                    question = "Anapaswa kumwomba muuzaji kitu gani?",
                    options = listOf(
                        "Tafadhali nipe hasara.",
                        "Tafadhali nipe risiti.",
                        "Tafadhali nipe mizani.",
                        "Tafadhali nipe faida."
                    ),
                    correctIndex = 1,
                    explanation = "'Risiti' ni hati ya uthibitisho wa malipo; 'mizani' ni kifaa cha kupimia uzito."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q4",
                    scenario = "Muuzaji wa matunda sokoni Kalerwe anaulizwa na mgeni kutoka Arusha: 'Una vikapu ________ vya nyanya?'",
                    question = "Kiambishi sahihi cha neno '-ngapi' kwa nomino 'vikapu' ni kipi?",
                    options = listOf("wangapi", "mingapi", "vingapi", "mangapi"),
                    correctIndex = 2,
                    explanation = "'Vikapu' iko katika ngeli ya KI-VI (wingi), hivyo kivumishi cha idadi '-ngapi' huchukua 'vi-' na kuwa 'vingapi'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q5",
                    scenario = "Kato alitaka kununua viatu vipya, ________ bei yake ilikuwa juu sana ________ hakununua siku hiyo.",
                    question = "Ni jozi ipi ya viunganishi inayoleta mantiki sahihi katika sentensi ya Kato?",
                    options = listOf(
                        "kwa sababu ... ingawa",
                        "lakini ... kwa hivyo",
                        "pia ... badala ya",
                        "ingawa ... lakini"
                    ),
                    correctIndex = 1,
                    explanation = "Sehemu ya pili inaonyesha ukinzani ('lakini bei ilikuwa juu'), na sehemu ya tatu inaonyesha matokeo ('kwa hivyo hakununua')."
                )
            )
        ),
        StudyTopic(
            id = "kis_s2_t2",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Mazingira, Hali ya Hewa na Vielezi (Environment & Adverbs)",
            competency = "Describe Ugandan environmental issues, weather patterns, and conservation actions using accurate adverbs, locatives (-ni), and comparative structures.",
            textbookSource = "NCDC Kiswahili Learner's Book S2 (Sura ya 4–6) • MK Kiswahili Sekondari S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Msamiati wa Mazingira, Hali ya Hewa na Mahali (-ni)",
                    overview = "Kutunza mazingira ni mada kuu katika mtaala wa NCDC. Wanafunzi hujifunza kueleza vyanzo vya uharibifu na hatua za uhifadhi kwa kutumia viambishi vya mahali.",
                    keyPoints = listOf(
                        "Msamiati muhimu: Misitu (forests), Ukataji miti (deforestation), Mmomonyoko wa udongo (soil erosion), Uchafuzi wa maji/hewa (pollution), Mabwawa/Maeneo oevu (wetlands), Ukame (drought), Mafuriko (floods).",
                        "Ngeli ya Mahali (PA-KU-MU): 'pa-' (mahali maalumu/dhahiri: 'Hapa pana mti'), 'ku-' (eneo pana au upande: 'Kule kuna milima'), 'mu-' (ndani ya kitu: 'Mle darasani mna wanafunzi').",
                        "Kuongeza '-ni' mwishoni mwa nomino huifanya ionyeshe mahali: shamba -> shambani; mto -> mtoni; msitu -> msituni; hospitali -> hospitalini. (Usiweke '-ni' kwenye majina ya miji au nchi: sema 'Katika Kampala / mjini Kampala', si 'Kampalani'!).",
                        "Vitenzi vya uhifadhi: kupanda miti (plant trees), kulinda (protect), kusafisha (clean), kutunza (conserve), kuchakata (recycle)."
                    ),
                    workedExample = "Tofauti ya PA-KU-MU:\n'Hapa mezani pana daftari.' (juu/mahali husika)\n'Kule kijijini kuna visima safi.' (eneo kubwa)\n'Humo sandukuni mna vitabu.' (ndani ya sanduku).",
                    ugandaContext = "Kulinda maeneo oevu kama Mabira na Lwera, na kuzuia mmomonyoko wa udongo katika milima ya Elgon na Kigezi ni mifano hai ya mada hii."
                ),
                SummarySection(
                    heading = "Vielezi (Adverbs) na Ulinganisho (Comparatives)",
                    overview = "Vielezi hueleza namna, wakati, mahali, au kiasi cha kitendo, nayo miundo ya ulinganisho hupima ukubwa au ubora wa mambo mawili.",
                    keyPoints = listOf(
                        "Vielezi vya namna: 'kwa haraka' (quickly), 'polepole' (slowly), 'vizuri' (well), 'vibaya' (badly), 'kwa uangalifu' (carefully).",
                        "Vielezi vya wakati na marudio: 'mapema' (early), 'baadaye' (later), 'mara kwa mara' (often), 'kila mwaka' (annually), 'zamani' (long ago).",
                        "Ulinganisho (Comparison): 'kuliko' / 'zaidi ya' (more than): 'Ziwa Viktoria ni kubwa kuliko Ziwa Kyoga.'",
                        "Ulinganisho wa kiwango cha juu (Superlative): 'kuliko yote / kupita wote / zaidi ya vyote': 'Mlima Rwenzori ni mrefu kuliko milima yote nchini Uganda.'"
                    ),
                    workedExample = "Sentensi ya ulinganisho: 'Kupanda miti ya asili ni bora zaidi kuliko kuchoma mkaa kwa maendeleo ya kudumu.'",
                    ugandaContext = "Katika mijadala ya klabu za mazingira, wanafunzi hulinganisha vyanzo vya nishati safi kama umeme wa jua na kuni au mkaa."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Mmomonyoko wa Udongo", "Kuondolewa kwa udongo wenye rutuba na maji au upepo kutokana na ukataji miti."),
                KeyTerm("Kiambishi '-ni'", "Kiambishi cha mwisho wa nomino kinachobadilisha nomino kuonyesha mahali (k.m. mtoni)."),
                KeyTerm("Ngeli ya PA-KU-MU", "Ngeli tatu za mahali: pa- (mahali husika), ku- (eneo pana), mu- (ndani)."),
                KeyTerm("Kuliko", "Kiunganishi cha kulinganisha vitu viwili au zaidi ('than').")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s2_t2_q1",
                    scenario = "Katika ripoti ya Klabu ya Mazingira ya shule ya Mbale kuhusu maporomoko ya ardhi kwenye miteremko ya Mlima Elgon, katibu anaeleza kilicho ndani ya mfereji wa maji.",
                    question = "Ni sentensi ipi inayotumia kipatanishi sahihi cha mahali 'NDANI ya mfereji' (ngeli ya MU-)?",
                    options = listOf(
                        "Ndani ya mfereji pana takataka nyingi.",
                        "Ndani ya mfereji mna takataka nyingi.",
                        "Ndani ya mfereji kuna mti mmoja.",
                        "Ndani ya mfereji zina takataka nyingi."
                    ),
                    correctIndex = 1,
                    explanation = "Kuonyesha kilicho ndani ya eneo au chombo hutumia ngeli ya MU- yenye kipatanishi 'm-' ('mna')."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q2",
                    scenario = "Mwalimu wa Jiografia anamwagiza Baraka atunge sentensi inayoonyesha kuwa mto Nile una urefu mkubwa zaidi ya mito mingine yote barani Afrika.",
                    question = "Ni sentensi ipi iliyo sahihi kisarufi?",
                    options = listOf(
                        "Mto Nile ni mrefu kuliko mito yote barani Afrika.",
                        "Mto Nile ni kirefu kuliko mito yote barani Afrika.",
                        "Mto Nile ni mrefu kama mito yote barani Afrika.",
                        "Mto Nile ni mrefu sana kwa mito."
                    ),
                    correctIndex = 0,
                    explanation = "'Mto' iko ngeli ya M-MI (umoja: 'mrefu'), na ulinganisho wa kiwango cha juu hutumia 'kuliko mito yote'."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q3",
                    scenario = "Kijiji cha Nakasongola kimekumbwa na kiangazi kikali baada ya wakazi wengi kukata miti kwa ajili ya kuchoma mkaa.",
                    question = "Ni kundi lipi la hatua linaloelezwa kwa Kiswahili sanifu kama suluhu ya kudumu?",
                    options = listOf(
                        "Kupanda miti kwa wingi na kutumia majiko sanifu yanayookoa nishati.",
                        "Kuchoma nyasi zote kabla ya msimu wa mvua.",
                        "Kutupa plastiki mtoni ili kuongeza maji.",
                        "Kuvunja mabwawa ya jamii wakati wa kiangazi."
                    ),
                    correctIndex = 0,
                    explanation = "Kupanda miti (upandaji miti) na kutumia majiko banifu hupunguza ukataji miti na kurejesha rutuba na mvua."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q4",
                    scenario = "Katika insha ya mazingira, mwanafunzi aliandika: 'Jana tulikwenda Kampalani kwa mkutano wa mazingira msituni.' Mwalimu aliweka alama nyekundu kwenye neno moja.",
                    question = "Kwa nini neno 'Kampalani' si sahihi kisarufi, na lirekebishwe vipi?",
                    options = listOf(
                        "Majina ya miji na nchi hayapokei '-ni'; tumia 'mjini Kampala' au 'katika jiji la Kampala'.",
                        "'Msituni' ndilo lisilo sahihi na liwe 'msituani'.",
                        "Neno 'jana' halitumiki pamoja na wakati uliopita.",
                        "Kampala linapaswa kuandikwa kwa herufi ndogo."
                    ),
                    correctIndex = 0,
                    explanation = "Majina maalumu ya miji, wilaya, na nchi (Kampala, Jinja, Uganda) hayavikwi kiambishi '-ni'."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q5",
                    scenario = "Afisa wa NEMA anawashauri wakazi wa kando ya Ziwa Victoria namna ya kuondoa taka ngumu karibu na fukwe.",
                    question = "Ni kielezi kipi cha namna kinachoonyesha uangalifu na umakini katika kazi hiyo?",
                    options = listOf(
                        "Tuchambue taka kwa uangalifu kabla ya kuzichakata.",
                        "Tuchambue taka kwa uvivu mwingi.",
                        "Tuchambue taka kesho kutwa.",
                        "Tuchambue taka kule mlimani."
                    ),
                    correctIndex = 0,
                    explanation = "'Kwa uangalifu' ni kielezi cha namna kinachoonyesha umakini wa ufanyaji wa kitendo."
                )
            )
        ),
        StudyTopic(
            id = "kis_s2_t3",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Usafiri, Afya na Mawasiliano ya Barua (Transport, Health & Letters)",
            competency = "Navigate public transport and clinic consultations in Kiswahili and compose structured friendly letters (barua za kirafiki).",
            textbookSource = "NCDC Kiswahili Learner's Book S2 (Sura ya 7–8) • Baroque Kiswahili S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Usafiri, Maelekezo ya Njia na Huduma za Afya",
                    overview = "Uwezo wa kuelekeza njia, kusoma alama za barabarani, na kueleza dalili za ugonjwa hospitalini huongeza ufasaha wa matumizi halisi ya Kiswahili.",
                    keyPoints = listOf(
                        "Maelekezo ya njia: 'Nenda moja kwa moja' (go straight), 'Kata kulia / kushoto' (turn right/left), 'Vuka barabara' (cross the road), 'Karibu na / kando ya / mkabala wa' (near / beside / opposite).",
                        "Usafiri na usalama: Dereva, Kondakta, Abiria, Nauli (fare), Kituo cha mabasi, Mkanda wa usalama (seatbelt), Kofia ya usalama (helmet kwa bodaboda).",
                        "Hospitalini: Daktari, Muuguzi (nurse), Mgonjwa, Dalili (symptoms — homa, kikohozi, maumivu ya tumbo/kichwa), Kipimo cha damu, Dawa/Vidonge, Chanjo (vaccination).",
                        "Sentensi za masharti mepesi ('Uki-', 'Kama'): 'Ukivaa kofia ya usalama, utapunguza hatari ya kuumia kichwa.'"
                    ),
                    workedExample = "Kueleza dalili kwa daktari:\n'Shikamoo Daktari. Tangu jana jioni nina homa kali, maumivu ya viungo, na baridi mwilini. Ningependa kupimwa malaria.'",
                    ugandaContext = "Wasafiri wanaotumia mabasi kati ya Kampala, Nairobi, na Kigali au vituo vya afya vya umma hutegemea misamiati hii kila siku."
                ),
                SummarySection(
                    heading = "Muundo wa Barua ya Kirafiki (Friendly Letter Format)",
                    overview = "Barua ya kirafiki huandikwa kwa jamaa au marafiki ikifuata mpangilio rasmi wa Kiswahili katika mitihani ya UNEB.",
                    keyPoints = listOf(
                        "Sehemu 6 kuu: (1) Anwani ya mwandishi + Tarehe (upande wa kulia juu, k.m. Shule ya Upili ya Lira, S.L.P. 210, Lira. 18 Oktoba, 2026), (2) Mwanzo/Maamkizi (upande wa kushoto: 'Kwa rafiki yangu mpendwa Kigozi,'), (3) Utangulizi (hali na lengo), (4) Kiini (aya zenye ujumbe mkuu), (5) Mwisho/Hitimisho (salamu kwa wengine), (6) Sahihi ya kirafiki ('Wako mpendwa, / Amina').",
                        "S.L.P. maana yake ni 'Sanduku la Posta' (P.O. Box).",
                        "Epuka maneno ya kibiashara kama 'Ndugu Mkurugenzi' au 'Wako mwaminifu' katika barua ya kirafiki.",
                        "Tumia wakati sahihi kulingana na maudhui (matukio yaliyopita: '-li-'; mipango ijayo: '-ta-')."
                    ),
                    workedExample = "Kichwa cha anwani kulia:\nShule ya Upili ya Tororo,\nS.L.P. 84,\nTororo.\n14 Novemba, 2026.",
                    ugandaContext = "Wanafunzi huandikiana barua kuhusu likizo, safari za kielimu kwenda Jinja au Ziwa Mburo, na maandalizi ya michezo ya shule."
                )
            ),
            keyTerms = listOf(
                KeyTerm("S.L.P.", "Ufupisho wa 'Sanduku la Posta', sawa na P.O. Box katika anwani ya barua."),
                KeyTerm("Nauli", "Malipo anayotozwa abiria kwa safari ya gari, basi, au pikipiki."),
                KeyTerm("Mkabala wa", "Kielezi cha mahali kinachomaanisha 'upande wa pili / ukiangalia' (opposite)."),
                KeyTerm("Dalili za Ugonjwa", "Ishara za mwilini zinazoonyesha mtu anaumwa (k.m. homa, kizunguzungu, kikohozi).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s2_t3_q1",
                    scenario = "Mgeni kutoka Mwanza ameshuka katika kituo cha mabasi cha Mbale na anatafuta hospitali kuu iliyoko upande wa pili wa barabara kuu, nyuma ya posta.",
                    question = "Ni maelekezo yapi yanayomwelekeza mgeni huyo kwa Kiswahili sanifu?",
                    options = listOf(
                        "Vuka barabara na uende mkabala wa kituo, nyuma ya ofisi ya posta.",
                        "Kula barabara na uruke juu ya ofisi ya posta.",
                        "Kaa hapa na usiende hospitalini kabisa.",
                        "Lala barabarani karibu na kondakta."
                    ),
                    correctIndex = 0,
                    explanation = "'Vuka barabara' (cross the road) na 'mkabala wa' (opposite) ni maneno sahihi ya maelekezo ya njia."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q2",
                    scenario = "Katika kituo cha afya cha Wakiso, Sarah anamweleza muuguzi kuwa mdogo wake ana joto jingi mwilini, anakohoa sana, na anakosa hamu ya kula.",
                    question = "Muuguzi anaorodhesha vitu hivyo katika fomu ya mgonjwa chini ya kipengele gani?",
                    options = listOf(
                        "Nauli ya safari",
                        "Dalili za ugonjwa",
                        "Sanduku la Posta",
                        "Matokeo ya mtihani"
                    ),
                    correctIndex = 1,
                    explanation = "Homa (joto jingi), kikohozi, na kukosa hamu ya chakula ni dalili za ugonjwa."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q3",
                    scenario = "Baraka wa Kidato cha Pili anamwandikia rafiki yake wa karibu anayeishi Fort Portal kumwalika kwenye sikukuu ya michezo shuleni. Ameweka anwani yake juu kulia.",
                    question = "Ni hitimisho lipi linalofaa kumalizia barua hiyo ya kirafiki?",
                    options = listOf(
                        "Wako mwaminifu, / Saini: Baraka T. (Katibu)",
                        "Wako mpendwa, / Baraka",
                        "Kwa Mheshimiwa Mhariri, / Kwaheri",
                        "Shikamoo sana, / S.L.P. 12"
                    ),
                    correctIndex = 1,
                    explanation = "Barua ya kirafiki huhitimishwa kwa maneno ya ukaribu kama 'Wako mpendwa,' au 'Rafiki yako,' ikifuatiwa na jina la kwanza bila cheo rasmi."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q4",
                    scenario = "Mwalimu wa usalama barabarani anawaonya wanafunzi wanaotumia pikipiki za bodaboda kwenda shuleni juu ya matumizi ya kofia ngumu.",
                    question = "Sentensi ipi ya sharti (-ki-) inaeleza faida ya kufuata sheria hiyo?",
                    options = listOf(
                        "Ukivaa kofia ya usalama, utalinda kichwa chako wakati wa ajali.",
                        "Ukivua kofia ya usalama, basi litaenda haraka zaidi.",
                        "Ukishuka pikipiki, utapata homa ya malaria.",
                        "Ukikosa nauli, kofia italipa pesa."
                    ),
                    correctIndex = 0,
                    explanation = "Kiambishi cha sharti '-ki-' katika 'Ukivaa' huonyesha matokeo chanya katika wakati ujao ('utalinda')."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q5",
                    scenario = "Katika anwani ya barua ya kirafiki iliyoandikwa na mwanafunzi wa shule ya upili ya Arua, aliandika: 'P.O. Box 45, Arua.' Mwalimu alimwomba aandike ufupisho huo kwa Kiswahili.",
                    question = "Ufupisho sanifu wa Kiswahili badala ya 'P.O. Box' ni upi?",
                    options = listOf("K.L.P.", "S.L.P.", "B.K.R.", "M.N.O."),
                    correctIndex = 1,
                    explanation = "'S.L.P.' ni ufupisho rasmi wa 'Sanduku la Posta' sawa na P.O. Box."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "kis_s3_t1",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Mnyambuliko wa Vitenzi na Kauli (Verb Extensions & Voices)",
            competency = "Apply Kiswahili verb derivations (kutenda, kutendea, kutendwa, kutendesha, kutendana) accurately in formal narratives and workplace communication.",
            textbookSource = "NCDC Kiswahili Learner's Book S3 (Sura ya 1–3) • Fountain Kiswahili Sekondari S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Kauli Tano Muhimu za Vitenzi vya Kiswahili",
                    overview = "Mnyambuliko wa vitenzi huongeza viambishi awali vya mwisho (extensions) kwenye mzizi wa kitenzi ili kubadili maana kutoka kutenda mwenyewe hadi kutendea mwingine, kutendwa, kusababisha, au kushirikiana.",
                    keyPoints = listOf(
                        "Kauli ya Kutenda (Active): mzizi wa kawaida — 'pika', 'soma', 'andika', 'jenga'.",
                        "Kauli ya Kutendea (Prepositional/Applied: -i-/-e-/-li-/-le-): kufanya kwa niaba ya mtu mwingine ('pikia', 'andikia', 'somea', 'letea'). Kanuni ya irabu: mizizi yenye a/i/u huchukua -i- ('limia'); mizizi yenye e/o huchukua -e- ('somea', 'letea')!",
                        "Kauli ya Kutendwa (Passive: -w-/-lw-/-liw-/-lew-): mtendwa huwa kiima — 'Barua iliandikwa na Amina'; 'Chakula kilipikwa'; 'Maji yalinywewa' (vitenzi vya kigeni kama 'jibu' -> 'jibiwa').",
                        "Kauli ya Kutendesha (Causative: -sh-/-z-/-ish-/-esh-): kusababisha au kuwezesha jambo litendeke — 'soma' -> 'somesha' (teach/sponsor education); 'fika' -> 'fikisha'; 'pungua' -> 'punguza'; 'kimbia' -> 'kimbiza'.",
                        "Kauli ya Kutendana (Reciprocal: -na): kufanyiana jambo kwa ushirikiano — 'saidia' -> 'saidiana'; 'andika' -> 'andikiana'; 'penda' -> 'pendana'."
                    ),
                    workedExample = "Kanuni ya Harmoniki ya Irabu (Vowel Harmony):\nMzizi 'som-' una irabu 'o' -> chukua 'e': soma -> somea -> somesha.\nMzizi 'andik-' una irabu 'i' -> chukua 'i': andika -> andikia -> andikisha.",
                    ugandaContext = "Katika maandishi ya biashara, kisheria, na habari za magazeti ('Wakulima walisaidiana', 'Barabara ilijengwa na serikali'), kauli za vitenzi hurahisisha mawasiliano mafupi na fasaha."
                ),
                SummarySection(
                    heading = "Kauli ya Kutendeka (Stative: -ik-/-ek-) na Kujitendea (-ji-)",
                    overview = "Kauli ya kutendeka huonyesha hali au uwezekano wa kitu kutendeka bila kumtaja mtendaji, ilhali '-ji-' huonyesha mtendaji anajifanyia mwenyewe.",
                    keyPoints = listOf(
                        "Kauli ya Kutendeka (-ik-/-ek-/-lik-/-lek-): 'Kikombe kimevunjika' (broken—bila kusema nani alikivunja); 'Barabara haipitiki' (impassable); 'Maandishi haya hayasomiki' (illegible).",
                        "Tofauti na Kutendwa (-w-): 'Mlango ulifungwa NA mlinzi' (ina mtendaji); 'Mlango umefungika' (hali ya kufungika bila mtendaji).",
                        "Kiambishi rejeshi cha kujitendea (-ji-): huwekwa kabla ya mzizi — 'kujisaidia' (help oneself), 'kujifunza' (learn), 'kujiandaa' (prepare oneself), 'kujitolea' (volunteer)."
                    ),
                    workedExample = "Tofauti katika ripoti:\n'Daraja lilivunjwa na mafuriko.' (Kutendwa — taja kisababishi).\n'Daraja halipitiki kwa sasa.' (Kutendeka — hali ya kutowezekana kupita).",
                    ugandaContext = "Taarifa za hali ya barabara vijijini ('Barabara ya kwenda Bududa haipitiki wakati wa mvua') hutumia kauli ya kutendeka mara kwa mara."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Kauli ya Kutendea", "Mnyambuliko unaoonyesha tendo linafanywa kwa faida au niaba ya mwingine (-ia/-ea)."),
                KeyTerm("Kauli ya Kutendwa", "Ugeuzaji wa sentensi ambapo yambwa huwa kiima kwa kuongeza '-w-' (k.m. 'alipigwa')."),
                KeyTerm("Kauli ya Kutendesha", "Mnyambuliko unaoonyesha kusababisha tendo lifanyike (-isha/-esha/-za)."),
                KeyTerm("Kauli ya Kutendeka", "Hali ya kitu kuweza kutendeka au kuwa katika hali fulani bila kutaja mtendaji (-ika/-eka).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s3_t1_q1",
                    scenario = "Katika gazeti la jamii mjini Jinja, mwandishi anaripoti kuwa Mwalimu Mkuu amesaidia wanafunzi watano yatima kupata elimu ya sekondari kwa kuwalipia karo.",
                    question = "Ni kitenzi kipi cha kauli ya KUTENDESHA kinachoeleza kitendo cha kuwezesha mtu mwingine asome?",
                    options = listOf("alisomea", "alisomesha", "alisomwa", "alisomeka"),
                    correctIndex = 1,
                    explanation = "Kitenzi 'soma' chenye irabu 'o' kinaponyambuliwa katika kauli ya kutendesha (causative) huchukua '-esh-' na kuwa 'somesha' (kusababisha/kulipia mtu asome)."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q2",
                    scenario = "Baada ya mvua kubwa Wilayani Kasese, afisa wa ujenzi anatoa ripoti kuwa barabara moja yenye tope jingi haiwezi kutumiwa na magari kabisa.",
                    question = "Ni kitenzi kipi cha kauli ya KUTENDEKA kinachokamilisha sentensi: 'Barabara hiyo ________ leo'?",
                    options = listOf("haipitwi", "haipitiki", "haipitishi", "haipitani"),
                    correctIndex = 1,
                    explanation = "Kauli ya kutendeka ya kitenzi 'pita' hutumia '-ik-' kuonyesha hali/uwezekano -> 'haipitiki' (is impassable)."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q3",
                    scenario = "Katika mkutano wa ushirika wa wakulima wa kahawa huko Mbale, mwenyekiti anahimiza wanachama washirikiane kubeba magunia na kusaidiana kuvuna.",
                    question = "Kitenzi 'saidia' kikiwekwa katika kauli ya KUTENDANA (ushirikiano) kitakuwa kipi?",
                    options = listOf("kusaidiwa", "kusaidiana", "kusaidisha", "kusaidika"),
                    correctIndex = 1,
                    explanation = "Kauli ya kutendana huongeza kiambishi '-na' kuonyesha tendo la pamoja/pande zote mbili ('kusaidiana')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q4",
                    scenario = "Katika barua ya klabu, Musa anataka kumweleza rafiki yake wa Kampala kuwa atamwandikia barua ndefu wikendi hii kwa niaba yake.",
                    question = "Kitenzi 'andika' katika kauli ya KUTENDEA ('write to/for someone') kinafuata kanuni ipi?",
                    options = listOf("andikea", "andikia", "andikwa", "andikisha"),
                    correctIndex = 1,
                    explanation = "Mzizi 'andik-' una irabu ya mwisho 'i', hivyo kulingana na kanuni ya irabu huchukua '-i-' -> 'andikia' ('Nitakuandikia')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q5",
                    scenario = "Geuza sentensi hii ya kutenda kuwa kauli ya KUTENDWA (passive): 'Mhandisi alijenga daraja jipya mwaka jana.'",
                    question = "Sentensi ipi iliyo sahihi katika kauli ya kutendwa?",
                    options = listOf(
                        "Daraja jipya lilijengwa na mhandisi mwaka jana.",
                        "Daraja jipya lilijengea mhandisi mwaka jana.",
                        "Daraja jipya alijengwa na mhandisi mwaka jana.",
                        "Mhandisi alijengeka daraja jipya mwaka jana."
                    ),
                    correctIndex = 0,
                    explanation = "'Daraja' liko ngeli ya LI-YA (kipatanishi 'li-'), na kitenzi 'jenga' katika kauli ya kutendwa huwa 'jengwa' ('lilijengwa na mhandisi')."
                )
            )
        ),
        StudyTopic(
            id = "kis_s3_t2",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Barua Rasmi, Kumbukumbu za Mkutano na Hotuba (Formal Writing)",
            competency = "Draft official job/permission letters (barua rasmi), meeting minutes (kumbukumbu), and persuasive speeches (hotuba) following Ugandan exam formats.",
            textbookSource = "NCDC Kiswahili Learner's Book S3 (Sura ya 4–6) • Baroque Kiswahili S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Muundo wa Barua Rasmi (Official Letter Conventions)",
                    overview = "Barua rasmi hutumika kuomba kazi, kuomba ruhusa, au kutoa malalamiko kwa mamlaka. Tofauti na barua ya kirafiki, ina anwani mbili na KICHWA (YAH:/KUH:).",
                    keyPoints = listOf(
                        "Anwani ya mwandishi + Tarehe (juu kulia); Anwani ya mwandikiwa yenye CHEO (kushoto chini ya tarehe, k.m. 'Mkuu wa Shule, Shule ya Upili ya Lira, S.L.P. 10, Lira').",
                        "Maamkizi rasmi: 'Ndugu,' au 'Bwana/Bibi,' (usiandike 'Kwa mpendwa Mkuu wa Shule'!).",
                        "Kichwa cha barua (Kimetolewa mstari / herufi kubwa): 'YAH: OMBI LA RUHUSA YA KUHUDHURIA MKUTANO' au 'KUH: MAOMBI YA KAZI YA UKARANI'.",
                        "Maudhui ya moja kwa moja, lugha sanifu bila vichekesho, na hitimisho la heshima: 'Wako mwaminifu,' + Sahihi + Jina kamili + (Cheo ikiwa lipo)."
                    ),
                    workedExample = "Kichwa na Hitimisho sahihi:\nYAH: MAOMBI YA NAFASI YA KUFUNDISHA KISWAHILI\n...\nWako mwaminifu,\n[Sahihi]\nNamono Grace.",
                    ugandaContext = "Wanafunzi wa S3 na S4 hutumia muundo huu kuomba nafasi za mafunzo kwa vitendo, mikopo ya masomo ya wilaya, au ruhusa za klabu."
                ),
                SummarySection(
                    heading = "Kumbukumbu za Mkutano na Hotuba Rasmi",
                    overview = "Kumbukumbu huhifadhi maamuzi ya vikao kwa mpangilio wa ajenda, ilhali hotuba huzungumza moja kwa moja na hadhira kwa utaratibu wa itifaki.",
                    keyPoints = listOf(
                        "Kumbukumbu za Mkutano: Kichwa (Kikao cha..., Tarehe, Mahali, Saa), Mahudhurio (Waliohudhuria, Waliotoa udhuru, Wasiotoa udhuru), Ajenda zenye namba (KUMB 1/2026: Kufungua mkutano, KUMB 2: Kusoma na kuthibitisha kumbukumbu zilizopita, Yaliyotokana na kikao kilichopita, Ajenda kuu, Mengineyo [AOB], Kufunga mkutano), na Saini ya Mwenyekiti na Katibu.",
                        "Hotuba: Huanza kwa itifaki kuanzia mgeni rasmi hadi hadhira ('Mgeni Rasmi, Mkuu wa Shule, Walimu, Wazazi, na Wanafunzi wenzangu, hamjambo!').",
                        "Tumia lugha ya ushawishi, mifano halisi, na mwito wa kuchukua hatua (call to action) mwishoni."
                    ),
                    workedExample = "Mtindo wa Kumbukumbu (wakati uliopita & taarifa): 'KUMB 03/2026: Mweka Hazina aliripoti kuwa klabu ilikusanya shilingi laki tatu kwa ajili ya ununuzi wa kamusi.'",
                    ugandaContext = "Mikutano ya viongozi wa wanafunzi, kamati za wazazi (PTA), na hotuba za Siku ya Lugha ya Kiswahili Duniani (7 Julai) hufuata mifumo hii."
                )
            ),
            keyTerms = listOf(
                KeyTerm("YAH / KUH", "Ufupisho wa 'Yahusu' au 'Kuhusu' unaowekwa mwanzoni mwa barua rasmi kuonyesha mada kuu."),
                KeyTerm("Wako Mwaminifu", "Hitimisho sanifu la barua rasmi linalolingana na 'Yours faithfully'."),
                KeyTerm("Kumbukumbu (KUMB)", "Maandishi rasmi yanayorekodi hoja na maazimio ya mkutano kwa mpangilio wa namba."),
                KeyTerm("Itifaki ya Hotuba", "Utaratibu wa kuwasalimia viongozi na wageni kwa kufuata vyeo kuanzia juu.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s3_t2_q1",
                    scenario = "Katika shule ya upili ya Soroti, Odongo anamwandikia Mkuu wa Shule barua ya kuomba ruhusa ya kwenda kutibiwa hospitalini.",
                    question = "Tofauti kuu za kimuundo zinazotofautisha barua ya Odongo (barua rasmi) na barua ya kirafiki ni zipi?",
                    options = listOf(
                        "Ina anwani moja tu na inaisha kwa 'Wako mpendwa'",
                        "Ina anwani mbili, kichwa (YAH:/KUH:), lugha ya heshima isiyo na utani, na inaisha kwa 'Wako mwaminifu'",
                        "Ina picha ya familia na mashairi mawili",
                        "Haihitaji tarehe wala sahihi ya mwandishi"
                    ),
                    correctIndex = 1,
                    explanation = "Barua rasmi lazima iwe na anwani mbili (mwandishi na mwandikiwa), kichwa cha mada (YAH:/KUH:), na hitimisho 'Wako mwaminifu' pamoja na sahihi na jina kamili."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q2",
                    scenario = "Kamati ya Michezo shuleni Masindi ilifanya kikao Ijumaa. Katibu aliandika orodha ya wanachama waliofika na wale waliotuma taarifa kuwa wako safarini.",
                    question = "Wanachama waliotuma taarifa kabla ya mkutano kuwa hawataweza kufika huandikwa chini ya kichwa gani katika kumbukumbu?",
                    options = listOf(
                        "Waliohudhuria",
                        "Waliotoa udhuru",
                        "Mengineyo (AOB)",
                        "Kufunga mkutano"
                    ),
                    correctIndex = 1,
                    explanation = "Katika kumbukumbu za mkutano, mahudhurio hugawanywa katika: Waliohudhuria, Waliotoa udhuru (absent with apology), na Wasiotoa udhuru."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q3",
                    scenario = "Umealikwa kutoa hotuba fupi siku ya Uzinduzi wa Maktaba shuleni kwako. Mgeni rasmi ni Afisa wa Elimu wa Wilaya, pia wapo Mkuu wa Shule, walimu, na wanafunzi.",
                    question = "Ni mwanzo upi unaozingatia itifaki sahihi ya hotuba ya Kiswahili?",
                    options = listOf(
                        "Wanafunzi wenzangu na Mgeni Rasmi, habari zenu!",
                        "Mheshimiwa Mgeni Rasmi, Mkuu wa Shule, walimu wapendwa, na wanafunzi wenzangu, hamjambo!",
                        "YAH: HOTUBA YA MAKTABA. Wako mwaminifu,",
                        "Shikamoo nyote, mimi ninaenda haraka."
                    ),
                    correctIndex = 1,
                    explanation = "Hotuba rasmi huanza kwa kutambua vyeo vya wageni kuanzia kiongozi mkuu kabisa (Mgeni Rasmi) kushuka chini hadi rika."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q4",
                    scenario = "Katika ajenda za mkutano wa klabu, baada ya kusoma kumbukumbu za kikao kilichopita, mwenyekiti anataka wanachama wajadili yale waliyoyapanga mwezi uliopita kama yamefanyika.",
                    question = "Kipengele hiki cha ajenda huitwaje?",
                    options = listOf(
                        "Yaliyotokana na kumbukumbu zilizopita",
                        "Kufungua mkutano kwa maombi",
                        "Uchaguzi wa mwaka ujao",
                        "Mapokezi ya wageni"
                    ),
                    correctIndex = 0,
                    explanation = "'Yaliyotokana na kumbukumbu zilizopita' (Matters Arising) hufuatilia utekelezaji wa maazimio ya kikao kilichotangulia."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q5",
                    scenario = "Mwandishi wa barua rasmi ya kuomba kazi aliandika kichwa hiki: 'yah: nataka kazi kwenu tafadhali sana.'",
                    question = "Ni kichwa kipi kinachoboresha sentensi hiyo kiwe sanifu na rasmi?",
                    options = listOf(
                        "YAH: MAOMBI YA NAFASI YA KAZI",
                        "YAH: NINAOMBA MNISAIDIE PESA",
                        "KWA: RAFIKI YANGU MKUU",
                        "S.L.P.: KAZI NZURI"
                    ),
                    correctIndex = 0,
                    explanation = "Kichwa cha barua rasmi kinapaswa kuwa kifupi, wazi, kwa herufi kubwa (au kupigiwa mstari), bila ombi la hisia zisizo rasmi."
                )
            )
        ),
        StudyTopic(
            id = "kis_s3_t3",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Fasihi Simulizi: Methali, Nahau, Vitendawili na Ushairi",
            competency = "Interpret Ugandan and East African proverbs (methali), idioms (nahau), riddles (vitendawili), and basic Swahili poetry (mashairi) in context.",
            textbookSource = "NCDC Kiswahili Learner's Book S3 (Sura ya 7–8) • Longhorn Fasihi ya Kiswahili",
            summarySections = listOf(
                SummarySection(
                    heading = "Methali, Nahau na Vitendawili",
                    overview = "Fasihi simulizi ni hazina ya hekima ya jamii. Katika mitihani ya UCE, wanafunzi hutakiwa kueleza maana ya ndani na matumizi halisi ya methali na nahau katika matukio ya maisha.",
                    keyPoints = listOf(
                        "Methali (Proverbs): Kauli fupi yenye hekima na pande mbili mara nyingi — 'Haraka haraka haina baraka' (kufanya mambo kwa pupa huleta makosa); 'Asiyesikia la mkuu huvunjika guu' (kutokutii ushauri wa wazee huleta majuto); 'Umoja ni nguvu, utengano ni udhaifu'; 'Haba na haba hujaza kibaba' (akiba ndogo ndogo huleta mali kubwa).",
                        "Nahau (Idioms): Mafungu ya maneno yenye maana fiche isiyotokana na neno mojamoja — 'kupiga moyo konde' (kujipa ujasiri); 'kuwa na mkono mrefu' (kuwa mwizi); 'kufa moyo' (kukata tamaa); 'kuvunja mbavu' (kuchekesha sana); 'kula chumvi nyingi' (kuishi miaka mingi).",
                        "Vitendawili (Riddles): Mchezo wa fumbo unaochezwa na vijana na wazee kuimarisha fikra — 'Kuku wangu hutagia mibani' (Nanasi); 'Askari wangu wamevaa kofia nyekundu' (Kibiriti); 'Nyumba yangu haina mlango' (Yai)."
                    ),
                    workedExample = "Matumizi ya Methali:\nTukio: Wanafunzi watatu walishirikiana kulima bustani ya shule wakavuna gunia tano za kabichi.\nMethali inayofaa: 'Kidole kimoja hakivunji chawa' au 'Umoja ni nguvu, utengano ni udhaifu.'",
                    ugandaContext = "Methali nyingi za Kiswahili zinalingana moja kwa moja na hekima ya methali za Luganda, Runyankole, Lusoga, na Luo zinazohimiza bidii, uaminifu, na ushirikiano."
                ),
                SummarySection(
                    heading = "Misingi ya Ushairi wa Kiswahili (Shairi la Arudhi)",
                    overview = "Ushairi wa kimapokeo wa Kiswahili hufuata sheria maalum za mistari (mishororo), vina (rhymes), na mizani (syllables) zinazomwezesha mshairi kuimba ujumbe kwa mvuto.",
                    keyPoints = listOf(
                        "Ubeti (Stanza): Kifungu kimoja cha shairi. Tarbia ni shairi lenye mishororo minne kwa kila ubeti.",
                        "Mshororo (Line): Mstari mmoja wa ubeti. Mara nyingi hugawanyika katika vipande viwili: Ukwapi (kipande cha kwanza) na Utao (kipande cha pili).",
                        "Mizani (Meter/Syllables): Idadi ya silabi katika mshororo. Shairi la tarbia mara nyingi lina mizani 16 (8 ukwapi + 8 utao).",
                        "Vina (Rhymes): Silabi zinazofanana katikati (vina vya kati) na mwishoni (vina vya mwisho) mwa mishororo.",
                        "Kibwagizo/Mkarara: Mshororo wa mwisho unaojirudiarudia katika kila ubeti kubeba ujumbe mkuu."
                    ),
                    workedExample = "Kuhesabu mizani ya neno 'ma-zi-n-gi-ra': ma (1) + zi (2) + ngi (3) + ra (4) = mizani 4 (kumbuka 'ngi' ni silabi moja ya sauti ya pamoja).",
                    ugandaContext = "Mashindano ya Muziki, Ngoma na Drama (MDD) katika shule za Uganda mara nyingi hujumuisha ukariri wa mashairi ya Kiswahili kuhusu amani na afya."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Methali", "Semi fupi ya hekima yenye mafunzo ya kimaadili au kijamii."),
                KeyTerm("Nahau", "Fungu la maneno lenye maana ya ndani iliyo tofauti na maana ya juu juu (k.m. 'mkono mrefu')."),
                KeyTerm("Mizani", "Idadi ya silabi zinazounda mshororo mmoja katika shairi la arudhi."),
                KeyTerm("Kibwagizo", "Mstari wa mwisho katika ubeti wa shairi unaorudiwa katika beti zote kusisitiza wazo kuu.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s3_t3_q1",
                    scenario = "Kato alikuwa akimweka kando shilingi elfu moja kila wiki kutoka kwa pesa za matumizi ya nyumbani huko Mukono. Mwisho wa mwaka alinunua mbuzi wawili wa ufugaji.",
                    question = "Ni methali ipi inayoeleza kwa ufasaha mafanikio ya hatua ndogondogo za Kato?",
                    options = listOf(
                        "Haraka haraka haina baraka.",
                        "Haba na haba hujaza kibaba.",
                        "Asiyesikia la mkuu huvunjika guu.",
                        "Mwenda pole hajikwai."
                    ),
                    correctIndex = 1,
                    explanation = "'Haba na haba hujaza kibaba' humaanisha akiba au juhudi ndogondogo zikikusanywa kwa uvumilivu huleta mafanikio makubwa."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q2",
                    scenario = "Katika hadithi fupi ya darasani, baada ya kufeli mtihani wa awali wa Hisabati, Namukasa aliamua kutokata tamaa bali alijipa ujasiri mpya na kuomba msaada kwa walimu.",
                    question = "Ni nahau ipi inayoeleza hatua ya Namukasa ya kujipa ujasiri?",
                    options = listOf(
                        "Alikufa moyo.",
                        "Alipiga moyo konde.",
                        "Alikuwa na mkono mrefu.",
                        "Alikula chumvi nyingi."
                    ),
                    correctIndex = 1,
                    explanation = "'Kupiga moyo konde' ni nahau yenye maana ya kujikaza au kujipa ujasiri licha ya magumu; 'kufa moyo' ni kukata tamaa."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q3",
                    scenario = "Katika kikao cha jioni cha Fasihi Simulizi, bibi anawapa wajukuu kitendawili hiki: 'Nyumba yangu kubwa nzuri haina mlango wala dirisha.'",
                    question = "Jibu sahihi la kitendawili hiki ni lipi?",
                    options = listOf("Chumba cha kulala", "Yai", "Darasa", "Gari la abiria"),
                    correctIndex = 1,
                    explanation = "Yai limezungukwa na ganda zima lisilo na mlango wala dirisha lakini lina uhai ndani."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q4",
                    scenario = "Mwanafunzi wa S3 anachambua mshororo huu wa shairi: 'Elimu ni mwanga bora, huondoa giza lote.' Anaulizwa kutambua mwisho wa kipande cha kwanza na cha pili.",
                    question = "Kipande cha kwanza ('Elimu ni mwanga bora') huitwaje katika uchambuzi wa mashairi?",
                    options = listOf("Mkarara", "Ukwapi", "Ubeti", "Mtindo huru"),
                    correctIndex = 1,
                    explanation = "Kipande cha kwanza cha mshororo mrefu wa shairi la kimapokeo huitwa 'ukwapi' na cha pili huitwa 'utao'."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q5",
                    scenario = "Mwalimu wa nidhamu anawashauri wanafunzi waepuke kutumia maneno ya kashfa dhidi ya mwanafunzi aliyesaidiwa na wenzake. Anasema mtu mwenye tabia ya wizi huleta aibu shuleni.",
                    question = "Katika Kiswahili, mtu mwizi huelezwa kwa nahau gani?",
                    options = listOf(
                        "Ana mkono wa birika",
                        "Ana mkono mrefu",
                        "Ana roho safi",
                        "Ana ulimi mtamu"
                    ),
                    correctIndex = 1,
                    explanation = "'Kuwa na mkono mrefu' humaanisha tabia ya wizi; ilhali 'mkono wa birika' humaanisha uchoyo/ubakhili."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "kis_s4_t1",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Umoja wa Afrika Mashariki, Utalii na Uraia (EAC & Tourism)",
            competency = "Analyze the role of Kiswahili as an official East African Community (EAC) language in regional trade, tourism, diplomacy, and Uganda's heritage.",
            textbookSource = "NCDC Kiswahili Learner's Book S4 (Sura ya 1–3) • MK Kiswahili Sekondari S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Kiswahili katika Jumuiya ya Afrika Mashariki (EAC) na Biashara",
                    overview = "Kiswahili ni lugha rasmi ya Jumuiya ya Afrika Mashariki (EAC) na Umoja wa Afrika (AU), na Uganda ilikiidhinisha kama lugha ya pili rasmi kitaifa na somo la lazima katika Kidato cha 1–2.",
                    keyPoints = listOf(
                        "Nchi wanachama wa EAC: Uganda, Kenya, Tanzania, Rwanda, Burundi, Sudan Kusini, Jamhuri ya Kidemokrasia ya Kongo (DRC), na Somalia.",
                        "Makao Makuu ya EAC yako Arusha, Tanzania; Bunge la Afrika Mashariki ni EALA.",
                        "Faida za Kiswahili kwa Uganda: kurahisisha biashara ya mipakani (Busia, Malaba, Mutukula, Elegu, Mpondwe), kuongeza ajira katika sekta ya utalii na usafiri, kuimarisha udugu na amani ya kikanda.",
                        "Neno la msingi la Umoja wa Kikanda: Utangamano wa kikanda (regional integration), Soko la Pamoja (Common Market), Ushuru wa Forodha (Customs Union)."
                    ),
                    workedExample = "Hoja ya Insha: 'Kuidhinishwa kwa Kiswahili shuleni kunawaandaa vijana wa Uganda kushindana katika Soko la Pamoja la EAC bila kizuizi cha lugha.'",
                    ugandaContext = "Waongoza watalii katika Hifadhi ya Murchison Falls, Bwindi, na wafanyabiashara wa mpaka wa Mpondwe (DRC) na Mutukula (Tanzania) hutegemea Kiswahili kila siku."
                ),
                SummarySection(
                    heading = "Utalii, Uhifadhi na Viambishi Rejeshi (-o-)",
                    overview = "Kuelezea vivutio vya utalii na maisha ya jamii kwa kiwango cha S4 hutumia viambishi rejeshi ('ambaye', 'ambao', 'amba-') na '-o-' ya kitenzi.",
                    keyPoints = listOf(
                        "Matumizi ya 'amba-': A-WA -> ambaye (umoja), ambao (wingi): 'Mtali ambaye alitembelea Bwindi'; 'Watalii ambao walikuja'. KI-VI -> ambacho/ambavyo ('Kivutio ambacho...'); M-MI -> ambao/ambayo ('Mto ambao...'); I-ZI -> ambayo/ambazo ('Hifadhi ambayo...').",
                        "Kiambishi rejeshi ndani ya kitenzi: 'Mtalii aliyepanda Mlima Elgon' = 'Mtalii ambaye alipanda...'; 'Hifadhi iliyoko magharibi' = 'Hifadhi ambayo iko...'.",
                        "Msamiati wa utalii: Hifadhi ya Taifa (National Park), Wanyamapori (wildlife), Masokwe wa milimani (mountain gorillas), Maporomoko ya maji (waterfalls), Mapato ya fedha za kigeni (foreign exchange)."
                    ),
                    workedExample = "Kugeuza 'amba-' kuwa '-o-' kitenzi:\n'Hifadhi ya Murchison ambayo inavutia wageni wengi...' -> 'Hifadhi ya Murchison inayovutia wageni wengi...'",
                    ugandaContext = "Utalii ni mojawapo ya sekta zinazoingizia Uganda fedha nyingi za kigeni huku ukiunda ajira kwa vijana."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Utangamano wa Kikanda", "Ushirikiano wa kisiasa, kiuchumi, na kijamii kati ya nchi jirani kama wana-EAC."),
                KeyTerm("Kiwakilishi Rejeshi (-o- / amba-)", "Kiambishi kinachorejelea nomino iliyotajwa awali (sawa na who/which/that)."),
                KeyTerm("Fedha za Kigeni", "Sarafu za kimataifa (k.m. Dola, Yuro) zinazoingizwa nchini kupitia utalii na mauzo ya nje."),
                KeyTerm("EALA", "Bunge la Afrika Mashariki (East African Legislative Assembly).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s4_t1_q1",
                    scenario = "Katika mjadala wa Kitaifa wa S4 mjini Kampala, mwanafunzi anatoa hoja juu ya manufaa ya Uganda kuendeleza Kiswahili katika nchi za Jumuiya ya Afrika Mashariki.",
                    question = "Ni hoja ipi inayotetea vizuri zaidi umuhimu wa Kiswahili katika utangamano wa EAC?",
                    options = listOf(
                        "Kinazuia wanafunzi kujifunza masomo ya Sayansi",
                        "Kinaunganisha wananchi na wafanyabiashara wa Uganda na nchi jirani kama Kenya, Tanzania, na DRC katika Soko la Pamoja",
                        "Kinatumika katika jiji la Kampala pekee",
                        "Kinafuta lugha zote za asili za Uganda"
                    ),
                    correctIndex = 1,
                    explanation = "Kiswahili ni lugha ya mawasiliano ya pamoja kote EAC, kikikuza biashara ya mipakani, utalii, na ushirikiano wa kikanda."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q2",
                    scenario = "Mwandishi wa kijitabu cha utalii wa Uganda anaboresha sentensi hii kwa Kiswahili fasaha: 'Wageni ambao walifika jana walipiga picha za masokwe katika msitu wa Bwindi.'",
                    question = "Kiambishi rejeshi kikiunganishwa ndani ya kitenzi ('walifika'), sentensi ipi ni sahihi?",
                    options = listOf(
                        "Wageni waliofika jana walipiga picha za masokwe.",
                        "Wageni waliowafika jana walipiga picha za masokwe.",
                        "Wageni waliyefika jana walipiga picha za masokwe.",
                        "Wageni walichofika jana walipiga picha za masokwe."
                    ),
                    correctIndex = 0,
                    explanation = "Kwa ngeli ya A-WA (wingi), kiambishi rejeshi ni '-o-' -> 'waliofika' (wa + li + o + fika)."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q3",
                    scenario = "Mwongoza watalii huko Kasese anawaeleza wageni kuhusu hifadhi yenye ziwa la chumvi (Katwe): 'Hiki ni kivutio ________ huwavutia watafiti wa Jiografia.'",
                    question = "Ni neno lipi sahihi la 'amba-' linalowiana na nomino 'kivutio' (ngeli ya KI-VI)?",
                    options = listOf("ambaye", "ambacho", "ambao", "ambayo"),
                    correctIndex = 1,
                    explanation = "'Kivutio' iko katika ngeli ya KI-VI (umoja), hivyo huchukua kiwakilishi rejeshi 'ambacho' (au ndani ya kitenzi: 'kinachowavutia')."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q4",
                    scenario = "Mkutano wa viongozi wa biashara wa mpaka wa Mutukula unajadili makao makuu ya Jumuiya ya Afrika Mashariki yanayoratibu sera za ushuru.",
                    question = "Makao Makuu ya Jumuiya ya Afrika Mashariki (EAC) yanapatikana katika mji gani?",
                    options = listOf("Mombasa", "Arusha", "Goma", "Dodoma"),
                    correctIndex = 1,
                    explanation = "Makao Makuu ya Sekretarieti ya EAC na EALA yapo Arusha, Tanzania."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q5",
                    scenario = "Katika brosha ya utalii ya Murchison Falls, mhariri ameandika: 'Maporomoko ya maji ________ yanapatikana kaskazini mwa Uganda ni ya kupendeza.'",
                    question = "Kamilisha nafasi hiyo kwa neno sahihi la rejeshi kwa 'maporomoko' (LI-YA wingi):",
                    options = listOf("ambayo", "ambazo", "ambavyo", "ambao"),
                    correctIndex = 0,
                    explanation = "'Maporomoko' ni wingi wa ngeli ya LI-YA ('ya-'), hivyo rejeshi lake ni 'ambayo'."
                )
            )
        ),
        StudyTopic(
            id = "kis_s4_t2",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Ufahamu wa Kina, Ufupisho na Tafsiri (Comprehension & Summary)",
            competency = "Extract explicit and implied arguments from complex Swahili texts, write accurate concise summaries (ufupisho), and translate functional texts between English and Kiswahili.",
            textbookSource = "NCDC Kiswahili Learner's Book S4 (Sura ya 4–6) • Baroque UCE Kiswahili",
            summarySections = listOf(
                SummarySection(
                    heading = "Mbinu za Ufahamu wa Kina na Ufupisho (Muhtasari)",
                    overview = "Katika mtihani wa UCE, kifungu cha ufahamu hupima uwezo wa kuelewa hoja kuu, kufafanua maana ya maneno kimuktadha, na kufupisha mawazo bila kupoteza maana.",
                    keyPoints = listOf(
                        "Soma maswali kwanza kabla ya kusoma kifungu mara ya pili ili ubaini taarifa zinazotafutwa.",
                        "Maswali ya 'Kwa mujibu wa kifungu...' yanataka hoja kutoka ndani ya habari pekee—usijaze mawazo ya nje!",
                        "Kanuni za Ufupisho (Muhtasari): (1) Zingatia hoja zinazojibu swali husika pekee, (2) Ondoa mifano mirefu, maneno ya kurudiarudia, na kauli za moja kwa moja, (3) Andika katika aya moja yenye mtiririko mzuri kwa kutumia maneno yako mwenyewe, (4) Usivuke idadi ya maneno uliyopewa!",
                        "Kichwa cha habari (Anwani) kinapaswa kuwa kifupi (maneno 2–6), chenye herufi kubwa, na kinachobeba kiini kizima cha kifungu."
                    ),
                    workedExample = "Kufupisha sentensi (maneno 18 -> 9):\nAsili: 'Kwa sababu ya uhaba wa mvua na ukataji wa miti ovyo, wakulima walipata mavuno kidogo sana mwaka huu.'\nUfupisho: 'Ukame na ukataji miti vilisababisha mavuno hafifu mwaka huu.'",
                    ugandaContext = "Wafanyakazi wa mashirika ya kijamii na waandishi wa habari Uganda hufupisha ripoti za lugha mbili kwa wanakijiji ili maamuzi yaeleweke haraka."
                ),
                SummarySection(
                    heading = "Tafsiri Sahihi kati ya Kiingereza na Kiswahili",
                    overview = "Tafsiri bora haifuatilii neno kwa neno (literal translation), bali huhamisha maana kamili, wakati wa kitenzi, na muundo wa asili wa lugha lengwa.",
                    keyPoints = listOf(
                        "Tafsiri ya neno kwa neno huleta makosa mabaya: 'Don't joke with fire' si 'Usichekeshe na moto' bali 'Usicheze na moto'; 'She took a bus' si 'Alichukua basi' bali 'Alipanda basi'.",
                        "Hifadhi wakati wa kitenzi: 'They have already planted' -> 'Tayari wamepanda' (-me-).",
                        "Tafsiri nahau kwa maana au nahau inayolingana: 'To kick the bucket' -> 'Kufariki dunia / kuaga dunia' (kamwe si 'kupiga ndoo teke'!).",
                        "Hakikisha upatanisho wa ngeli na alama za uandishi zimezingatiwa katika sentensi iliyotafsiriwa."
                    ),
                    workedExample = "Tafsiri fasaha:\nKiingereza: 'Clean water and proper sanitation prevent cholera outbreaks in crowded towns.'\nKiswahili: 'Maji safi na usafi bora wa mazingira huzuia milipuko ya kipindupindu katika miji yenye msongamano wa watu.'",
                    ugandaContext = "Vipeperushi vya afya vya Wizara ya Afya na mabango ya uchaguzi nchini Uganda hutafsiriwa kati ya Kiingereza, Kiswahili, na lugha za kienyeji."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Ufupisho / Muhtasari", "Kuwasilisha kiini cha habari kwa maneno machache yaliyoandikwa kwa mtiririko wa aya bila kupotosha maana."),
                KeyTerm("Maana Kimuktadha", "Maana ya neno au fungu la maneno kutokana na matumizi yake ndani ya sentensi husika."),
                KeyTerm("Tafsiri ya Kisemantiki", "Kutafsiri kwa kuzingatia maana halisi na mtindo wa kiasili badala ya neno kwa neno."),
                KeyTerm("Hoja Kuu", "Wazo la msingi linalotawala aya au kifungu kizima.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s4_t2_q1",
                    scenario = "Katika mtihani wa UCE, kifungu kinazungumzia faida za kilimo cha umwagiliaji maji huko Lira, pia kinataja changamoto mbili za gharama ya pampu. Swali linakutaka ufupishe 'faida za kilimo hicho' kwa maneno yasiyozidi 40.",
                    question = "Ni hatua ipi ambayo mtahiniwa anapaswa KUEPUKA kabisa katika ufupisho wake?",
                    options = listOf(
                        "Kuweka hoja za faida katika aya moja kwa maneno yake mwenyewe",
                        "Kuingiza maelezo marefu ya gharama ya pampu ambazo hazikuulizwa na kuvuka maneno 40",
                        "Kutumia viunganishi vifupi kuunganisha hoja mbili za faida",
                        "Kuhesabu maneno yote ya nakala safi kabla ya kuwasilisha"
                    ),
                    correctIndex = 1,
                    explanation = "Ufupisho unajibu swali lililoulizwa pekee (faida) ndani ya ukomo wa maneno; maelezo ya ziada hupoteza alama."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q2",
                    scenario = "Mwanafunzi wa S4 anatafsiri bango la shule kutoka Kiingereza kwenda Kiswahili: 'Learners who have already completed the science project must submit their reports tomorrow.'",
                    question = "Ni tafsiri ipi iliyo fasaha na sahihi zaidi?",
                    options = listOf(
                        "Wanafunzi ambao tayari wamekamilisha mradi wa sayansi lazima wawasilishe ripoti zao kesho.",
                        "Wanafunzi wote wanapanda mradi wa sayansi na ripoti jana.",
                        "Wanafunzi ambao walikosa mradi wa sayansi watachukua basi kesho.",
                        "Wanafunzi wamekamilisha sayansi bila ripoti kesho."
                    ),
                    correctIndex = 0,
                    explanation = "Inahifadhi rejeshi ('ambao'), wakati timilifu ('wamekamilisha'), ulazima ('lazima wawasilishe'), na umiliki ('ripoti zao')."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q3",
                    scenario = "Soma sentensi hii kutoka makala kuhusu uvuvi katika Ziwa Kyoga: 'Wavuvi waliokuwa wakitumia nyavu haramu walikiona cha mtema kuni walipokamatwa na walinzi wa ziwa.'",
                    question = "Kwa kutumia muktadha wa sentensi, fungu la maneno 'walikiona cha mtema kuni' lina maana gani?",
                    options = listOf(
                        "Walipata zawadi ya kuni bure",
                        "Walipata adhabu kali na mateso makubwa",
                        "Walivua samaki wakubwa sana",
                        "Walipewa nyavu mpya na serikali"
                    ),
                    correctIndex = 1,
                    explanation = "'Kuona cha mtema kuni' ni msemo/nahau ya Kiswahili yenye maana ya kupata taabu au adhabu kali kutokana na kosa."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q4",
                    scenario = "Mtafsiri chipukizi alitafsiri sentensi 'He broke the school record in 100 metres' kuwa 'Alivunja rekodi ya shule kwa jiwe katika mita mia.'",
                    question = "Kosa kubwa katika tafsiri yake ni lipi?",
                    options = listOf(
                        "Alitafsiri nahau ya Kiingereza neno kwa neno na kuongeza neno lisilokuwepo ('kwa jiwe')",
                        "Alitumia wakati uliopita badala ya wakati ujao",
                        "Alipaswa kutafsiri '100 metres' kama 'kilomita mia'",
                        "Neno 'shule' halipo katika Kiswahili"
                    ),
                    correctIndex = 0,
                    explanation = "'To break a record' ni msemo wa kimichezo unaomaanisha kuweka rekodi mpya bora zaidi—siyo kuvunja kitu kwa jiwe."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q5",
                    scenario = "Kifungu cha ufahamu kinajadili jinsi nishati ya jua (sola) inavyowasaidia wanafunzi vijijini kusoma usiku bila moshi wa taa za mafuta ya taa, kupunguza gharama za familia, na kulinda afya ya macho.",
                    question = "Ni kichwa kipi kinachofaa zaidi kwa kifungu hicho?",
                    options = listOf(
                        "Mafuta ya Taa na Moshi",
                        "Manufaa ya Nishati ya Jua Vijijini",
                        "Historia ya Kampala",
                        "Bei ya Betri Sokoni"
                    ),
                    correctIndex = 1,
                    explanation = "Kichwa bora ni kifupi na kinajumuisha kiini kizima cha kifungu (manufaa ya nishati ya jua katika elimu, uchumi, na afya vijijini)."
                )
            )
        ),
        StudyTopic(
            id = "kis_s4_t3",
            subjectId = "kiswahili",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Insha ya Hoja, Uhariri wa Lugha na Mazoezi ya UCE",
            competency = "Plan and compose cohesive argumentative essays (insha za hoja) and tackle UNEB UCE competency scenarios using accurate grammar, proverbs, and formal register.",
            textbookSource = "NCDC UCE Specimen Kiswahili & S4 Revision Guide • Fountain UCE Kiswahili",
            summarySections = listOf(
                SummarySection(
                    heading = "Uandishi wa Insha ya Hoja na Ubunifu (UCE Paper 1/2)",
                    overview = "Insha ya kiwango cha UCE hupima mpangilio wa aya, uhalisia wa hoja za kijamii nchini Uganda, utajiri wa msamiati, na usafi wa sarufi.",
                    keyPoints = listOf(
                        "Aina kuu za insha: (1) Insha ya Hoja/Mjadala (kujadili pande zote au kutetea msimamo), (2) Insha ya Masimulizi (hadithi yenye kilele na funzo), (3) Insha ya Maelezo (kuelezea hali au tukio), (4) Insha ya Methali (hadithi au hoja inayothibitisha methali iliyotolewa).",
                        "Mpangilio wa Insha ya Hoja: Anwani/Kichwa -> Utangulizi (fafanua mada na msimamo) -> Aya za Kiini (hoja 3–4 zilizo na mifano halisi ya Uganda) -> Hoja Kinzani na majibu yake -> Hitimisho (muhtasari + mapendekezo).",
                        "Kumbuka: Kwa Insha ya Methali (k.m. 'Mtaka cha mvunguni sharti ainame'), USIWEKE maana kavu tu—simulia kisa au hoja zinazoonyesha ukweli wa methali hiyo!",
                        "Pamba insha kwa methali 1–2 na nahau zinazolingana kwa uhalisia bila kulazimisha."
                    ),
                    workedExample = "Utangulizi wa Insha ya Hoja ('Teknolojia ya Simu Shuleni'):\n'Katika karne ya ishirini na moja, matumizi ya teknolojia yamebadilisha namna elimu inavyotolewa ulimwenguni. Ingawa baadhi ya wazazi wana hofu kuwa simu hupotosha nidhamu, matumizi yake yakidhibitiwa huimarisha utafiti na ubunifu wa wanafunzi.'",
                    ugandaContext = "Mada za UCE hulenga ajira kwa vijana, uhifadhi wa mazingira, elimu ya mtoto wa kike, matumizi bora ya intaneti, na kilimo biashara."
                ),
                SummarySection(
                    heading = "Uhariri wa Makosa ya Kawaida ya Mtihani wa UCE",
                    overview = "Kujiepusha na makosa ya mara kwa mara ya watahiniwa wa Uganda kunainua alama za insha na sarufi kwa kiasi kikubwa.",
                    keyPoints = listOf(
                        "Kosa la 'na' + kitenzi: Usiseme 'Ninakwenda kusoma na kuandika na kufanya mtihani'; tumia koma: 'kusoma, kuandika, na kufanya mtihani'.",
                        "Kosa la 'kwa sababu ya' vs 'kwa sababu': 'Kwa sababu ya + nomino' ('Kwa sababu ya mvua'); 'Kwa sababu + sentensi' ('Kwa sababu mvua ilinyesha').",
                        "Kosa la 'kuwa na' katika ukanusho: 'Nina kitabu' -> 'Sina kitabu' (si 'sinina'); 'Alikuwa na pesa' -> 'Hakuwa na pesa'.",
                        "Hakikisha usawa wa nyakati katika aya moja na epuka kuchanganya maneno ya Kiingereza au lugha za kienyeji bila sababu."
                    ),
                    workedExample = "Kurekebisha kosa:\nKosa: 'Hatukuweza kusafiri kwa sababu ilinyesha mvua ya mawe.' (Sawa) vs 'Kwa sababu ya ilinyesha mvua' (SI SAWA — ondoa 'ya'!).",
                    ugandaContext = "Mafanikio katika karatasi ya mwisho ya UCE yanatokana na kupanga hoja kwa dakika 5 na kuhakiki sarufi kwa dakika 5 za mwisho."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Insha ya Hoja", "Insha inayojadili suala la kijamii kwa kutumia ushahidi na sababu za kimantiki."),
                KeyTerm("Insha ya Methali", "Insha inayojenga kisa au mjadala unaothibitisha ukweli wa methali fulani."),
                KeyTerm("Hoja Kinzani", "Msimamo wa upande pinzani unaotambuliwa na kujibiwa kwa hoja imara zaidi."),
                KeyTerm("Uhariri", "Hatua ya mwisho ya kusoma na kusahihisha tahajia, sarufi, na alama za uandishi.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "kis_s4_t3_q1",
                    scenario = "Katika swali la UCE la uandishi wa ubunifu, mtahiniwa amepewa kichwa cha methali: 'Mtaka cha mvunguni sharti ainame.'",
                    question = "Mtahiniwa anapaswa kujenga insha yake kwa mtindo upi ili apate alama za juu?",
                    options = listOf(
                        "Kuandika sentensi moja tu ikieleza maana ya methali na kuacha ukurasa wazi",
                        "Kusimulia kisa halisi chenye mtiririko wa matukio kinachoonyesha mhusika akifanya bidii na kuvumilia shida ili afanikiwe",
                        "Kuorodhesha methali nyingine ishirini zisizohusiana",
                        "Kuandika barua ya kirafiki isiyotaja bidii yoyote"
                    ),
                    correctIndex = 1,
                    explanation = "Insha ya methali hutumia kisa au maelezo yanayoonyesha matokeo ya kufuata (au kupuuza) funzo la methali husika—'uvumilivu na bidii huleta mafanikio'."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q2",
                    scenario = "Wakati wa kuhariri insha ya S4 kuhusu kilimo cha kisasa huko Wakiso, unaona sentensi hii: 'Kwa sababu ya mvua haikunyesha mapema, mahindi hayakuota vizuri.'",
                    question = "Kwa nini sentensi hii ina kosa dogo la kisarufi na irekebishwe vipi?",
                    options = listOf(
                        "Ondoa 'ya' baada ya 'kwa sababu', kwa kuwa kinachofuata ni kishazi kizima ('mvua haikunyesha...') wala si nomino pekee",
                        "Badilisha 'mvua' kuwa 'mamvua'",
                        "Badilisha 'hayakuota' kuwa 'hawakuota'",
                        "Ongeza 'na' mbele ya 'kwa sababu'"
                    ),
                    correctIndex = 0,
                    explanation = "'Kwa sababu ya' hufuatiwa na nomino ('Kwa sababu ya ukame...'), ilhali 'Kwa sababu' (bila 'ya') hufuatiwa na kitenzi/sentensi nzima."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q3",
                    scenario = "Kundi la wanafunzi wa S4 linajadili ajira kwa vijana. Mmoja anaandika: 'Mwanafunzi aliyemaliza S4 leo hana mtaji wa kuanzisha biashara, lakini mafunzo ya ufundi yanamsaidia.'",
                    question = "Ikiwa tunasema wanafunzi hao ni wengi katika wakati uliopita ('hawakuwa na mtaji'), ni sentensi ipi iliyo sahihi?",
                    options = listOf(
                        "Wanafunzi waliomaliza S4 hawakuwa na mtaji wa kuanzisha biashara.",
                        "Wanafunzi waliomaliza S4 hawana mtaji mwaka jana.",
                        "Wanafunzi waliomaliza S4 hawakukuwa na mtaji.",
                        "Wanafunzi waliomaliza S4 siwakuwa na mtaji."
                    ),
                    correctIndex = 0,
                    explanation = "Ukanusho wa wakati uliopita wa kitenzi 'kuwa na' kwa wingi ni 'hawakuwa na' (kiambishi 'hawa-' + '-ku-' + mzizi '-wa' + 'na')."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q4",
                    scenario = "Katika UCE, umepewa mazingira haya: 'Vijana wengi wa kijiji chenu cha Kabale wanahamia mijini wakitafuta kazi za ofisini na kuacha mashamba ya kilimo yakikaa tupu.' Umeombwa kutoa hotuba au insha ya ushauri.",
                    question = "Ni hoja ipi iliyo na nguvu na uhalisia zaidi katika muktadha wa Uganda wa leo?",
                    options = listOf(
                        "Kuwahimiza vijana kubadili kilimo kuwa kilimo-biashara cha kisasa, kuunda vyama vya ushirika (SACCO), na kuongeza thamani ya mazao vijijini",
                        "Kuwataka vijana wote wachome mashamba na kuhamia mijini haraka",
                        "Kusema kuwa elimu haina umuhimu wowote kwa wakulima",
                        "Kuwazuia watu wote kusafiri kwa basi kwenda mijini"
                    ),
                    correctIndex = 0,
                    explanation = "Mtaala wa NCDC na mitihani ya UCE huthamini suluhu bunifu na halisi kama kilimo-biashara, ushirika, na kuongeza thamani ya mazao."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q5",
                    scenario = "Dakika tano za mwisho za mtihani zimebaki. Mwanafunzi tayari amemaliza kuandika insha yake ya maneno 250.",
                    question = "Ni hatua ipi yenye manufaa makubwa zaidi katika dakika hizo tano?",
                    options = listOf(
                        "Kufuta insha yote na kuanza upya kwa wino mwingine",
                        "Kusoma insha polepole ili kusahihisha upatanisho wa ngeli, nyakati, alama za uandishi, na mpangilio wa aya",
                        "Kuongeza methali kumi zisizohusiana chini ya ukurasa",
                        "Kubadilisha kichwa cha insha kiwe tofauti na ujumbe wote"
                    ),
                    correctIndex = 1,
                    explanation = "Kuhariri na kusahihisha sarufi, tahajia, upatanisho wa ngeli, na vituo/koma ndani ya dakika za mwisho huokoa alama nyingi muhimu."
                )
            )
        )
    )
}
