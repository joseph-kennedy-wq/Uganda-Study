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
                    scenario = "Saa moja asubuhi katika Shule ya Upili ya Gulu, Mwanafunzi Amina wa Kidato cha Kwanza anaingia langoni na kumwona Mwalimu Mkuu akiwa na Mgeni kutoka Wizara ya Elimu. Amina anataka kuonyesha adabu ya hali ya juu kwa wakubwa hao wote wawili kabla ya kwenda darasani.",
                    question = "Je, Amina anapaswa kuanza na maamkizi gani sahihi, na Mwalimu Mkuu pamoja na Mgeni watamjibu vipi kwa Kiswahili sanifu?",
                    options = listOf(
                        "Amina: 'Mambo vipi wakubwa!' -> Mwalimu na Mgeni: 'Poa sana!'",
                        "Amina: 'Shikamooni walimu!' -> Mwalimu na Mgeni: 'Marahaba!'",
                        "Amina: 'Hamjambo nyote!' -> Mwalimu na Mgeni: 'Sijambo Amina!'",
                        "Amina: 'Shikamoo!' -> Mwalimu na Mgeni: 'Marahabani binti!'"
                    ),
                    correctIndex = 1,
                    explanation = "Unapowasalimia wakubwa zaidi ya mmoja kwa heshima, huongeza '-ni' ('Shikamooni!'), na jibu sanifu daima ni 'Marahaba!' (si 'Marahabani')."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q2",
                    scenario = "Mwalimu wa Kiswahili ameingia darasani mwa S1 baada ya mapumziko mafupi na kuwauliza wanafunzi kuhusu hali zao zote kwa pamoja: 'Hamjambo wanafunzi?' Halafu anaongeza swali la pili akimgeukia kiongozi wa darasa pekee: 'Na dada yako nyumbani hajambo?'",
                    question = "Ni majibu yapi mawili yanayolingana kisarufi kwa maswali hayo mawili mfululizo?",
                    options = listOf(
                        "Wanafunzi: 'Sijambo Mwalimu!' na Kiongozi: 'Hatujambo!'",
                        "Wanafunzi: 'Hatujambo Mwalimu!' na Kiongozi: 'Hajambo!'",
                        "Wanafunzi: 'Hawajambo Mwalimu!' na Kiongozi: 'Sijambo!'",
                        "Wanafunzi: 'Marahaba Mwalimu!' na Kiongozi: 'Nzuri!'"
                    ),
                    correctIndex = 1,
                    explanation = "'Hamjambo?' (wingi, sisi) hujibiwa 'Hatujambo!'; swali la nafsi ya tatu umoja ('dada yako hajambo?') hujibiwa 'Hajambo!'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q3",
                    scenario = "Katika kikao cha klabu ya Kiswahili mjini Jinja, Musa anawaeleza wanachama wapya kuhusu familia yake kubwa. Anataka kutaja kwa sentensi moja mama yake anayefanya kazi sokoni na ndugu zake wawili wanaosoma Mbale, akitumia vimilikishi na vipatanishi sahihi.",
                    question = "Ni sentensi ipi iliyo sahihi kabisa kwa upatanisho wa ngeli ya A-WA na nomino za familia?",
                    options = listOf(
                        "Mama wangu ninauza sokoni, nao ndugu wangu wanasoma Mbale.",
                        "Mama yangu anauza sokoni, nao ndugu zangu wanasoma Mbale.",
                        "Mama changu anauza sokoni, nao ndugu yangu anasoma Mbale.",
                        "Mama zangu wameuza sokoni, nao ndugu zangu anasoma Mbale."
                    ),
                    correctIndex = 1,
                    explanation = "Nomino za ukoo kama 'mama' na 'ndugu' huchukua vimilikishi 'yangu' (umoja) na 'zangu' (wingi), ilhali vitenzi huchukua vipatanishi vya A-WA: 'anauza' na 'wanasoma'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q4",
                    scenario = "Wakati wa kumaliza mkutano wa wazazi na walimu katika Shule ya Upili ya Mbale, kiongozi wa wanafunzi anasimama jukwaani kuwaaga wageni wote na pia kumpa pole mzazi mmoja aliyekuwa mgonjwa wiki iliyopita.",
                    question = "Ni mseto upi wa kauli za kuagana na adabu unaofaa kutumiwa na kiongozi huyo?",
                    options = listOf(
                        "Kwaheri nyote na asante ya chakula.",
                        "Kwaherini nyote, safari njema, na pole kwa ugonjwa uliokupata.",
                        "Shikamooni tena, halafu tutakutana marahaba.",
                        "Karibuni nyote, mimi ninakwenda nyumbani."
                    ),
                    correctIndex = 1,
                    explanation = "Kuagana na hadhira kubwa hutumia 'Kwaherini', na kuonyesha huruma kwa mtu aliyepata tatizo au ugonjwa hutumia neno 'Pole'."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q5",
                    scenario = "Juma na Sarah wametumwa kuwapokea wanafunzi wageni kutoka Tanzania shuleni kwao Masaka. Sarah anatakiwa kujitambulisha yeye na Juma kama wenyeji, kisha kuwauliza wageni walikotoka kwa heshima.",
                    question = "Ni utambulisho na swali gani vinavyotumia viwakilishi nafsi kwa usahihi?",
                    options = listOf(
                        "Sisi ninasoma hapa Masaka; wewe unatoka Tanzania?",
                        "Sisi tunasoma hapa Masaka; je, nyinyi mnatoka mkoa gani wa Tanzania?",
                        "Mimi tunasoma hapa Masaka; wao mnatoka Tanzania?",
                        "Nyinyi tunasoma hapa Masaka; sisi wanatoka Tanzania?"
                    ),
                    correctIndex = 1,
                    explanation = "Nafsi ya kwanza wingi ('Sisi') hupatanishwa na 'tu-' ('tunasoma'), nayo nafsi ya pili wingi ('Nyinyi') hupatanishwa na 'm-' ('mnatoka')."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q6",
                    scenario = "Katika tamasha la kuwakaribisha wanafunzi wa Kidato cha Kwanza wilayani Fort Portal, mwanafunzi mmoja aliulizwa 'Habari za nyumbani?' akajibu tu 'Nzuri sana' na kunyamaza. Mwalimu wake alimshauri aboreshe jibu lake kulingana na utamaduni wa Kiswahili.",
                    question = "Kwa nini jibu la 'Nzuri sana' pekee linachukuliwa kuwa halijakamilika katika adabu ya Kiswahili?",
                    options = listOf(
                        "Kwa sababu neno 'nzuri' halitumiki kwa nyakati za asubuhi.",
                        "Kwa sababu msemaji anapaswa kuongeza shukrani ('asante') na kumuuliza mwenzake hali yake pia au kutumia 'Salama / Njema, asante.'",
                        "Kwa sababu alipaswa kujibu 'Marahaba' hata kwa mwanafunzi mwenzake.",
                        "Kwa sababu 'Habari za nyumbani?' hujibiwa na wazazi pekee."
                    ),
                    correctIndex = 1,
                    explanation = "Utamaduni wa Kiswahili husisitiza kumshukuru aliyekujulia hali ('asante') na mara nyingi kumrudishia salamu ('na wewe je? / za kwako?')."
                ),
                QuizQuestion(
                    id = "kis_s1_t1_q7",
                    scenario = "Soma mazungumzo haya ya simu: 'Hujambo mjomba? Mimi ni Okello, mtoto wa dada yako. Sijui bibi yetu anaendeleaje huko kijijini Soroti?' Mjomba anashangaa kwa kuwa Okello hakumsalimia kwa heshima ya umri mwanzoni.",
                    question = "Okello alipaswa kuanza mazungumzo yake vipi kwa mjomba wake, na neno 'mjomba' lina maana gani halisi katika ukoo?",
                    options = listOf(
                        "Alipaswa kuanza kwa 'Shikamoo mjomba!' — na mjomba ni kaka wa mama yako.",
                        "Alipaswa kuanza kwa 'Mambo mjomba!' — na mjomba ni baba yako mdogo.",
                        "Alipaswa kuanza kwa 'Hamjambo mjomba!' — na mjomba ni dada wa baba yako.",
                        "Alipaswa kuanza kwa 'Kwaheri mjomba!' — na mjomba ni babu yako."
                    ),
                    correctIndex = 0,
                    explanation = "Mjomba ni kaka wa mama (maternal uncle), na kama mkubwa wa ukoo anapaswa kuamkiwa kwa heshima: 'Shikamoo mjomba!'."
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
                    scenario = "Katika orodha ya ukarabati wa maabara ya sayansi shuleni Entebbe, mwalimu anawaagiza wanafunzi wa S1 waripoti hali ya viti vya mbao na meza za chuma zilizoharibika baada ya mvua.",
                    question = "Sentensi 'Kiti kizuri na meza imara vimeletwa' inapogeuzwa yote kuwa WINGI itakuwa ipi?",
                    options = listOf(
                        "Viti mazuri na mameza imara yameletwa.",
                        "Viti vizuri na meza imara zimeletwa (au vimeletwa).",
                        "Viti vizuri na meza zimara zimeletwa.",
                        "Kiti vizuri na meza imara imeletwa."
                    ),
                    correctIndex = 1,
                    explanation = "'Kiti' (KI-VI) huwa 'Viti vizuri', 'meza' (I-ZI) haibadiliki umbo, na kivumishi 'imara' hakichukui kiambishi cha ngeli."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q2",
                    scenario = "Wakati wa kampeni ya kupanda miti katika Wilaya ya Bududa, mwandishi wa gazeti la shule aliandika sentensi yenye makosa matatu ya ngeli: 'Wamkulima hodari walipanda miti mirefu zilizomea haraka karibu na mto marefu.'",
                    question = "Ni marekebisho yapi yanayowiana kisarufi na ngeli za A-WA na M-MI?",
                    options = listOf(
                        "Wakulima hodari walipanda miti mirefu iliyomea haraka karibu na mto mrefu.",
                        "Mkulima hodari walipanda miti marefu yaliyomea haraka karibu na mto kirefu.",
                        "Wakulima wahodari walipanda miti zirefu zilizomea haraka karibu na mto urefu.",
                        "Wakulima hodari walipanda mamiti marefu zimeota haraka karibu na mto mrefu."
                    ),
                    correctIndex = 0,
                    explanation = "A-WA wingi ni 'Wakulima hodari' ('hodari' haibadiliki); M-MI wingi ni 'miti mirefu iliyomea'; M-MI umoja ni 'mto mrefu'."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q3",
                    scenario = "Ratiba ya basi la Kampala–Mbale inaonyesha kuwa basi la kwanza huondoka saa 7:15 a.m., la pili saa 12:30 p.m., na la mwisho hufika saa 8:45 p.m.",
                    question = "Nyakati hizo tatu hutamkwaje kwa mpangilio sahihi katika mfumo wa saa za Kiswahili?",
                    options = listOf(
                        "Saa saba na robo asubuhi; Saa kumi na mbili na nusu mchana; Saa nane kasorobo usiku",
                        "Saa moja na robo asubuhi; Saa sita na nusu mchana; Saa tatu kasorobo usiku",
                        "Saa mbili na robo asubuhi; Saa saba na nusu mchana; Saa mbili kasorobo usiku",
                        "Saa moja kasorobo asubuhi; Saa sita na robo mchana; Saa tatu na robo usiku"
                    ),
                    correctIndex = 1,
                    explanation = "7:15 a.m. = Saa 1 na robo asubuhi (7-6=1); 12:30 p.m. = Saa 6 na nusu mchana (12-6=6); 8:45 p.m. = dakika 15 kabla ya saa 3 usiku ('Saa tatu kasorobo usiku')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q4",
                    scenario = "Mkulima kutoka Masaka alipeleka shambani vikapu vya maembe mabichi na mananasi mabivu. Alipofungua kikapu kimoja nyumbani, aligundua embe moja limeoza lakini mananasi yote yalikuwa mazuri.",
                    question = "Ni sentensi ipi inayoonyesha upatanisho sahihi wa ngeli ya LI-YA kwa matunda hayo mawili?",
                    options = listOf(
                        "Embe moja imeoza, lakini mananasi yote zimebaki mazuri.",
                        "Embe moja limeoza, lakini mananasi yote yamebaki mazuri.",
                        "Maembe moja yameoza, lakini nanasi yote limebaki nzuri.",
                        "Embe moja kimeoza, lakini mananasi yote vimebaki vizuri."
                    ),
                    correctIndex = 1,
                    explanation = "'Embe' (LI-YA umoja) hutumia kipatanishi 'li-' ('limeoza'), ilhali 'mananasi' (LI-YA wingi) hutumia 'ya-' ('yote yamebaki mazuri')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q5",
                    scenario = "Katika orodha ya vifaa vya darasa la S1, kalamu za bluu zilikuwa nyingi lakini nyumba ya mlinzi ilikuwa moja tu. Mwanafunzi aliambiwa atunge sentensi moja inayotumia nomino zote mbili kwa ngeli ya I-ZI (umoja na wingi).",
                    question = "Sentensi ipi haina kosa lolote la upatanisho wa ngeli ya I-ZI?",
                    options = listOf(
                        "Nyumba moja imepakwa rangi, na kalamu zote zimewekwa sandukuni.",
                        "Nyumba moja zimepakwa rangi, na kalamu zote imewekwa sandukuni.",
                        "Manyumba moja yamepakwa rangi, na vikalamu vyote vimewekwa sandukuni.",
                        "Nyumba moja umepakwa rangi, na kalamu zote yamewekwa sandukuni."
                    ),
                    correctIndex = 0,
                    explanation = "Katika ngeli ya I-ZI (N-N), umbo la nomino halibadiliki lakini kipatanishi cha umoja ni 'i-' ('nyumba imepakwa') na cha wingi ni 'zi-' ('kalamu zimewekwa')."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q6",
                    scenario = "Kalenda ya mikutano ya mwezi wa tano shuleni Lira inaanza siku ya Jumamosi na kumalizika siku ya Jumatano ya wiki inayofuata. Mwanafunzi mpya anachanganya 'Jumamosi' na 'Jumatatu' kama siku ya kwanza ya Kiswahili.",
                    question = "Kwa nini siku ya 'Jumatatu' huitwa hivyo ilhali wengi huiita siku ya kwanza ya kazi?",
                    options = listOf(
                        "Kwa sababu katika kalenda ya Kiswahili, Jumamosi ni siku ya kwanza baada ya Ijumaa, Jumapili ya pili, na Jumatatu ni siku ya tatu.",
                        "Kwa sababu Jumatatu huja kabla ya Jumapili katika wiki.",
                        "Kwa sababu Alhamisi ndiyo siku ya kwanza ya wiki.",
                        "Kwa sababu Ijumaa haina jina la tarakimu yoyote."
                    ),
                    correctIndex = 0,
                    explanation = "Katika mfumo wa Kiswahili unaoanza baada ya Ijumaa: Jumamosi (1), Jumapili (2), Jumatatu (3), Jumanne (4), Jumatano (5)."
                ),
                QuizQuestion(
                    id = "kis_s1_t2_q7",
                    scenario = "Soma sentensi hii ya mwanafunzi anayezungumzia wanyama wa Murchison Falls: 'Swala wadogo wanatoka mtoni, ilhali chura mdogo anakaa karibu na mawe makubwa.' Mwalimu anamwuliza kuhusu ngeli ya 'swala' na 'chura'.",
                    question = "Kwa nini 'swala' na 'chura' hutumia vipatanishi 'a-/wa-' badala ya 'i-/zi-' au 'ki-/vi-'?",
                    options = listOf(
                        "Kwa sababu viumbe hai wote (watu, wanyama, ndege, wadudu, samaki) huwekwa katika ngeli ya A-WA hata kama muundo wa neno hauna m-/wa-.",
                        "Kwa sababu majina yote mafupi huwekwa kwenye ngeli ya A-WA.",
                        "Kwa sababu chura huanza na herufi 'ch' kama chakula.",
                        "Kwa sababu swala wanaishi katika maji."
                    ),
                    correctIndex = 0,
                    explanation = "Kanuni ya kisarufi ya A-WA ni ya kimaana: wanyama wote kama 'chura', 'swala', 'simba', na 'samaki' hupatanishwa kwa a-/wa- ('chura mmoja / chura wengi')."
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
                    scenario = "Katika kikao cha kamati ya usafi shuleni Soroti, katibu anarekodi kuwa wanafunzi wa Kidato cha Kwanza walisafisha uwanja wote jana jioni, lakini hawakugusa maabara kwa sababu funguo hazikupatikana. Mwalimu anamtaka akanushe sentensi ya awali: 'Wanafunzi walisafisha maabara na kulima bustani jana.'",
                    question = "Ipi ni njia sahihi ya kukanusha vitenzi vyote viwili katika wakati uliopita?",
                    options = listOf(
                        "Wanafunzi hawalisafisha maabara wala hawakulima bustani jana.",
                        "Wanafunzi hawakusafisha maabara wala hawakulima bustani jana.",
                        "Wanafunzi hawajasafisha maabara wala hawajalima bustani jana.",
                        "Wanafunzi hawasafishi maabara wala hawalimi bustani jana."
                    ),
                    correctIndex = 1,
                    explanation = "Wakati uliopita (-li-) hukanushwa kwa kuondoa '-li-' na kutumia '-ku-' bila kubadilisha kiishio '-a' ('hawakusafisha', 'hawakulima')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q2",
                    scenario = "Mwalimu wa zamu anauliza kama mgeni rasmi tayari amewasili ukumbini na kama chakula kimepakuliwa. Mwanafunzi anajibu kuwa mgeni bado yuko njiani kutoka Kampala, hali kadhalika chakula bado kinapikwa jikoni.",
                    question = "Ni jibu lipi linalotumia ukanusho sahihi wa wakati timilifu (-me-) kwa nomino zote mbili?",
                    options = listOf(
                        "Mgeni hakuwasili na chakula hakikupakuliwa.",
                        "Mgeni hajawasili na chakula hakijapakuliwa.",
                        "Mgeni hawasili na chakula hakipakuliwi.",
                        "Mgeni hatawasili na chakula hakitapakuliwa."
                    ),
                    correctIndex = 1,
                    explanation = "Ukanusho wa wakati timilifu ('amewasili', 'kimepakuliwa') hutumia kiambishi '-ja-' chenye maana ya 'not yet': 'hajawasili' (A-WA) na 'hakijapakuliwa' (KI-VI)."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q3",
                    scenario = "Katika insha kuhusu ratiba ya shule za bweni nchini Uganda, Kato aliandika: 'Kila siku asubuhi wanafunzi wanahuamka mapema, kisha mwalimu mkuu anahutuhutubia.' Mwalimu wa Kiswahili aligundua kosa la kuchanganya viambishi viwili vya nyakati.",
                    question = "Sentensi hiyo inapaswa kusahihishwa vipi ili itumie wakati wa mazoea kwa ufasaha?",
                    options = listOf(
                        "Kila siku asubuhi wanafunzi wahuamka mapema, kisha mwalimu mkuu ahutuhutubia.",
                        "Kila siku asubuhi wanafunzi huamka mapema, kisha mwalimu mkuu hutuhutubia.",
                        "Kila siku asubuhi wanafunzi lihuamka mapema, kisha mwalimu mkuu lihutuhutubia.",
                        "Kila siku asubuhi wanafunzi wanakuamka mapema, kisha mwalimu mkuu anakuhutubia."
                    ),
                    correctIndex = 1,
                    explanation = "Kiambishi cha mazoea 'hu-' hakiruhusu kiambishi cha nafsi wala wakati mwingine ('wanahu-' ni kosa); huandikwa moja kwa moja na mzizi ('huamka', 'hutuhutubia')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q4",
                    scenario = "Daktari wa kituo cha afya cha Iganga anamwambia mwanafunzi aliyepimwa malaria: 'Ninakunywa chai moto asubuhi, je wewe unakunywa dawa yako sasa hivi na unajibu maswali?' Mwanafunzi anajibu kuwa hanywi dawa sasa lakini anajibu maswali.",
                    question = "Ni upi ukanusho sahihi wa 'Ninakunywa dawa' na 'Anajibu maswali' katika wakati uliopo?",
                    options = listOf(
                        "Sikunywa dawa; hajibi maswali.",
                        "Sinywi dawa; hajibu maswali.",
                        "Sinakunywi dawa; hajibiwi maswali.",
                        "Sijanywa dawa; hakujibu maswali."
                    ),
                    correctIndex = 1,
                    explanation = "Kitenzi cha silabi moja 'kunywa' hupoteza 'ku-' na kubadili '-a' kuwa '-i' ('Sinywi'), ilhali kitenzi chenye asili ya Kiarabu kama 'jibu' hakibadili '-u' kuwa '-i' ('hajibu')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q5",
                    scenario = "Bodi ya shule ya Mukono imeamua kuahirisha safari ya michezo hadi muhula ujao kutokana na mafuriko, hivyo wachezaji hawatapanda basi kesho wala hawatacheza fainali wiki hii.",
                    question = "Ikiwa tunageuza maamuzi hayo kuwa sentensi yakinifu (affirmative) katika wakati ujao (-ta-), ipi ni sahihi?",
                    options = listOf(
                        "Wachezaji walipanda basi kesho na walicheza fainali wiki hii.",
                        "Wachezaji watapanda basi kesho na watacheza fainali wiki hii.",
                        "Wachezaji wamepanda basi kesho na wamecheza fainali wiki hii.",
                        "Wachezaji hupanda basi kesho na hucheza fainali wiki hii."
                    ),
                    correctIndex = 1,
                    explanation = "Wakati ujao hutumia kiambishi '-ta-' pamoja na vipatanishi yakinifu vya A-WA wingi ('wa-'): 'watapanda' na 'watacheza'."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q6",
                    scenario = "Katika zoezi la kuchambua vitenzi, mwalimu ameandika ubaoni neno: 'Walitusaidia'. Anawaambia wanafunzi waonyeshe mpangilio halisi wa viambishi vinne vilivyounda neno hilo moja.",
                    question = "Mpangilio sahihi wa vipande vya kitenzi 'Walitusaidia' ni upi?",
                    options = listOf(
                        "Wa- (wakati) + -li- (nafsi) + -tu- (mzizi) + -saidia (kiishio)",
                        "Wa- (nafsi ya 3 wingi) + -li- (wakati uliopita) + -tu- (yambwa/sisi) + -saidia (mzizi na kiishio)",
                        "Wali- (mzizi) + -tu- (wakati) + -saidi- (nafsi) + -a (yambwa)",
                        "Wa- (ngeli ya M-MI) + -li- (mazoea) + -tu- (ukanusho) + -saidia (mzizi)"
                    ),
                    correctIndex = 1,
                    explanation = "Kitenzi cha Kiswahili hufuata utaratibu wa: Kiima/Nafsi ('wa-') + Wakati ('-li-') + Yambwa/Mtendwa ('-tu-') + Mzizi na Kiishio ('-saidia')."
                ),
                QuizQuestion(
                    id = "kis_s1_t3_q7",
                    scenario = "Mzazi mmoja huko Kabale aliwaonya wanawe: 'Msiende mtoni peke yenu jioni!' Katika mtihani, mwanafunzi anaulizwa atambue aina ya ukanusho huo na namna ya kuusema kwa mtu mmoja (umoja).",
                    question = "Amri kanushi kwa mtu mmoja badala ya 'Msiende mtoni' ni ipi?",
                    options = listOf(
                        "Hauendi mtoni!",
                        "Usiende mtoni!",
                        "Hukuenda mtoni!",
                        "Bado hujaenda mtoni!"
                    ),
                    correctIndex = 1,
                    explanation = "Ukanusho wa amri (negative imperative/subjunctive) hutumia '-si-' na kubadili '-a' kuwa '-e': 'Nenda!' -> 'Usiende!' (umoja) / 'Msiende!' (wingi)."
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
                    scenario = "Katika soko la mpakani Busia, mfanyabiashara kutoka Jinja ananunua magunia matatu ya maharagwe yenye bei ya awali UGX 120,000 kila moja. Kwa kuwa amenunua kwa jumla, muuzaji anampa punguzo la jumla la UGX 45,000 kwenye bili yote.",
                    question = "Kiasi cha mwisho anacholipa mfanyabiashara huyo (UGX 315,000) hutamkwaje kwa Kiswahili sanifu?",
                    options = listOf(
                        "Shilingi elfu thelathini na moja na mia tano",
                        "Shilingi laki tatu na elfu kumi na tano",
                        "Shilingi milioni tatu na elfu kumi na tano",
                        "Shilingi laki tatu na mia kumi na tano"
                    ),
                    correctIndex = 1,
                    explanation = "3 x 120,000 = 360,000; ukitoa 45,000 unapata 315,000. 300,000 ni 'laki tatu' na 15,000 ni 'elfu kumi na tano'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q2",
                    scenario = "Mwanafunzi wa S2 ameandika tangazo la duka la ushirika wa shule akiandika: 'Tunauza madaftari ________, mikoba ________, maji ________ ya kunywa, na vitabu kwa bei ________ sana.'",
                    question = "Ni kundi lipi la vivumishi linalokamilisha nafasi hizo nne kwa usahihi kamili wa kisarufi?",
                    options = listOf(
                        "mazuri ... mikubwa ... masafi ... marahisi",
                        "mazuri ... mikubwa ... safi ... rahisi",
                        "vizuri ... wakubwa ... safi ... rahisi",
                        "nzuri ... mkubwa ... msafi ... kirahisi"
                    ),
                    correctIndex = 1,
                    explanation = "'Madaftari' (LI-YA wingi) -> 'mazuri'; 'mikoba' (M-MI wingi) -> 'mikubwa'; ilhali 'safi' na 'rahisi' ni vivumishi visivyochukua viambishi kamwe."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q3",
                    scenario = "Baada ya kununua sare za shule zenye thamani ya UGX 85,000 katika duka la Owino, mteja analipa noti ya UGX 100,000. Muuzaji anamrudishia UGX 15,000 bila kumpa hati yoyote ya malipo, lakini baba yake anadai ushahidi wa maandishi.",
                    question = "Katika msamiati wa biashara, UGX 15,000 na hati ya uthibitisho wa malipo huitwaje mtawalia?",
                    options = listOf(
                        "Hasara na mizani",
                        "Chenji (baki) na risiti",
                        "Faida na punguzo",
                        "Kipimo na deni"
                    ),
                    correctIndex = 1,
                    explanation = "Fedha inayobaki baada ya kutoa noti kubwa ni 'chenji' (baki), na karatasi ya kuthibitisha malipo ni 'risiti'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q4",
                    scenario = "Muuzaji wa matunda sokoni Kalerwe anaulizwa na mnunuzi wa hoteli kuhusu idadi ya bidhaa: 'Una vikapu ________ vya nyanya, mapapai ________ yaliyoiva, na wateja ________ tangu asubuhi?'",
                    question = "Ni mpangilio upi wa kiulizi '-ngapi' unaopatana na nomino hizo tatu?",
                    options = listOf(
                        "vingapi ... mangapi ... wangapi",
                        "wangapi ... vingapi ... mangapi",
                        "mingapi ... yangapi ... wangapi",
                        "vingapi ... mingapi ... ngapi"
                    ),
                    correctIndex = 0,
                    explanation = "'Vikapu' (KI-VI) -> 'vingapi'; 'mapapai' (LI-YA) -> 'mangapi'; 'wateja' (A-WA) -> 'wangapi'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q5",
                    scenario = "Kato alikuwa na akiba ndogo mfukoni, ________ alitaka kununua kamusi mpya ya Kiswahili. Muuzaji alimpunguzia bei ________ mwishoni mwa mwezi walikuwa wakifunga hesabu, ________ Kato alifanikiwa kuinunua kwa furaha.",
                    question = "Ni seti ipi ya viunganishi inayounganisha mawazo hayo matatu kimantiki?",
                    options = listOf(
                        "kwa sababu ... ingawa ... badala ya",
                        "ingawa ... kwa kuwa ... kwa hivyo",
                        "lakini ... kama ... wala",
                        "au ... badala ya ... ingawa"
                    ),
                    correctIndex = 1,
                    explanation = "'Ingawa' huonyesha hali ngumu mwanzoni (au ukinzani), 'kwa kuwa' huonyesha sababu ya kupunguziwa bei, na 'kwa hivyo' huleta matokeo ya kufanikiwa kuinunua."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q6",
                    scenario = "Katika maonyesho ya ujasiriamali shuleni Mbale, kikundi cha wanafunzi kilitumia UGX 40,000 kutengeneza sabuni za maji na kuuza chupa zote kwa UGX 65,000. Mwalimu aliwauliza wafafanue matokeo yao ya kibiashara kwa Kiswahili.",
                    question = "Ni kauli ipi ya kibiashara iliyo sahihi kutokana na hesabu hiyo?",
                    options = listOf(
                        "Kikundi kilipata hasara ya shilingi elfu ishirini na tano.",
                        "Kikundi kilipata faida ya shilingi elfu ishirini na tano.",
                        "Kikundi kilitoa punguzo la shilingi laki moja na elfu tano.",
                        "Kikundi hakikuuza chochote kwa sababu bidhaa zilikuwa ghali."
                    ),
                    correctIndex = 1,
                    explanation = "Mapato (65,000) yakizidi mtaji/gharama (40,000), tofauti ya 25,000 ni 'faida ya shilingi elfu ishirini na tano'."
                ),
                QuizQuestion(
                    id = "kis_s2_t1_q7",
                    scenario = "Mtalii kutoka Nairobi anaingia katika duka la sanaa mjini Kampala na kutaka kupata punguzo la bei kwa heshima badala ya kumfokea muuzaji. Mfanyabiashara mwenzako anakusikia ukimfundisha maneno bora ya kutumia.",
                    question = "Ni ombi lipi la kirafiki na heshima linalofaa zaidi katika mazungumzo ya sokoni?",
                    options = listOf(
                        "Leta haraka! Bei yako ni ya wizi!",
                        "Samahani ndugu, bidhaa hii ni nzuri; unaweza kunipunguzia bei kidogo tafadhali?",
                        "Sitaki risiti, chukua pesa kidogo tu.",
                        "Mimi nina pesa nyingi kuliko duka lako lote."
                    ),
                    correctIndex = 1,
                    explanation = "Lugha ya biashara ya Afrika Mashariki hutanguliza adabu ('Samahani', 'tafadhali') na kusifu ubora kabla ya kuomba punguzo."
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
                    scenario = "Katika ripoti ya Klabu ya Mazingira ya shule ya Mbale kuhusu maporomoko ya ardhi kwenye miteremko ya Mlima Elgon, katibu anaeleza mambo matatu: mahali maalumu palipowekwa pipa la taka langoni, eneo pana la kijiji lenye ukame, na vilivyomo ndani ya mfereji wa maji.",
                    question = "Ni sentensi ipi inayotumia ngeli zote tatu za mahali (PA-KU-MU) katika maeneo hayo mtawalia?",
                    options = listOf(
                        "Hapa langoni pana pipa, kule kijijini kuna ukame, na humo mferejini mna taka.",
                        "Humu langoni mna pipa, hapa kijijini pana ukame, na kule mferejini kuna taka.",
                        "Kule langoni kuna pipa, humo kijijini mna ukame, na hapa mferejini pana taka.",
                        "Hapa langoni pako pipa, kule kijijini mko ukame, na humo mferejini kuna taka."
                    ),
                    correctIndex = 0,
                    explanation = "Ngeli ya mahali: PA- (mahali dhahiri/husika -> 'pana'), KU- (eneo pana -> 'kuna'), na MU- (ndani ya kitu/mfereji -> 'mna')."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q2",
                    scenario = "Mwalimu wa Jiografia anamwagiza Baraka atunge sentensi mbili za ulinganisho: ya kwanza ikilinganisha ukubwa wa Ziwa Viktoria na Ziwa Kyoga, na ya pili ikionyesha kuwa Mlima Rwenzori unazidi milima yote nchini Uganda kwa urefu.",
                    question = "Ni jozi ipi ya sentensi za ulinganisho iliyo sahihi kisarufi?",
                    options = listOf(
                        "Ziwa Viktoria ni kubwa kuliko Ziwa Kyoga; Mlima Rwenzori ni mrefu kuliko milima yote nchini Uganda.",
                        "Ziwa Viktoria ni mkubwa kuliko Ziwa Kyoga; Mlima Rwenzori ni kirefu kuliko milima yote nchini Uganda.",
                        "Ziwa Viktoria ni kubwa kama Ziwa Kyoga; Mlima Rwenzori ni mrefu zaidi kwa milima.",
                        "Ziwa Viktoria ni kubwa zaidi ya Ziwa Kyoga; Mlima Rwenzori ni marefu kuliko milima yote."
                    ),
                    correctIndex = 0,
                    explanation = "'Ziwa' liko ngeli ya LI-YA (kivumishi bila kiambishi: 'kubwa'), 'Mlima' liko ngeli ya M-MI ('mrefu'), na ulinganisho hutumia 'kuliko'."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q3",
                    scenario = "Kijiji cha Nakasongola kimekumbwa na kiangazi kikali baada ya wakazi wengi kukata miti ya asili kwa ajili ya kuchoma mkaa. Baadaye, mvua ya ghafla iliponyesha, udongo wote wenye rutuba ulisombwa bondeni.",
                    question = "Ni dhana zipi mbili za kimazingira zinazojitokeza katika kisa hiki, na suluhu ipi ya pamoja inafaa zaidi?",
                    options = listOf(
                        "Uchafuzi wa hewa na mafuriko — suluhu ni kujenga barabara za lami pekee.",
                        "Ukataji miti na mmomonyoko wa udongo — suluhu ni upandaji miti na matumizi ya majiko sanifu yanayookoa nishati.",
                        "Kuhifadhi maeneo oevu — suluhu ni kuongeza uchomaji wa mkaa wa mawe.",
                        "Kuchakata plastiki — suluhu ni kufyeka nyasi zote kabla ya msimu wa mvua."
                    ),
                    correctIndex = 1,
                    explanation = "Kukata miti ovyo husababisha uharibifu wa ardhi na mmomonyoko wa udongo; kupanda miti na kutumia nishati mbadala/majiko sanifu ni suluhu endelevu."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q4",
                    scenario = "Katika insha ya mazingira, mwanafunzi aliandika: 'Jana tulikwenda Kampalani kwa mkutano wa kutetea msituni wa Mabira, halafu tukarudi Kabaleni jioni.' Mwalimu aliweka alama nyekundu kwenye maneno matatu.",
                    question = "Ni marekebisho yapi yanayozingatia kanuni ya kiambishi '-ni' kwa majina maalumu na nomino za kawaida?",
                    options = listOf(
                        "Jana tulikwenda katika jiji la Kampala kwa mkutano wa kutetea msitu wa Mabira, halafu tukarudi Kabale jioni.",
                        "Jana tulikwenda Kampalani kwa mkutano wa kutetea msitu wa Mabira, halafu tukarudi mjini Kabale jioni.",
                        "Jana tulikwenda Kampala kwa mkutano wa kutetea msituani wa Mabira, halafu tukarudi Kabale jioni.",
                        "Jana tulikwenda mjini Kampala kwa mkutano wa kutetea msituni wa Mabira, halafu tukarudi Kabaleni jioni."
                    ),
                    correctIndex = 0,
                    explanation = "Majina maalumu ya miji/wilaya (Kampala, Kabale) hayapokei '-ni', na nomino yenye kivumishi maalumu ('msitu wa Mabira') hubaki bila '-ni'."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q5",
                    scenario = "Afisa wa NEMA anawashauri wakazi wa kando ya Ziwa Victoria namna ya kuchambua taka za plastiki, kuzikusanya mara kwa mara, na kuziweka nje ya vyanzo vya maji.",
                    question = "Ni sentensi ipi iliyo na vielezi viwili—kielezi cha NAMNA na kielezi cha MARUDIO/WAKATI—kwa usahihi?",
                    options = listOf(
                        "Wakazi huchambua taka kwa uangalifu kila wiki ili kulinda ziwa.",
                        "Wakazi huchambua taka kule mlimani karibu na soko.",
                        "Wakazi huchambua taka chafu na chupa ndefu.",
                        "Wakazi wote walinunua mifuko mikubwa sokoni."
                    ),
                    correctIndex = 0,
                    explanation = "'Kwa uangalifu' ni kielezi cha namna (how), na 'kila wiki' ni kielezi cha marudio/wakati (how often)."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q6",
                    scenario = "Wakati wa ukame mrefu kaskazini mwa Uganda, wafugaji walihama na mifugo yao kutafuta malisho. Mwezi uliofuata, mvua nyingi zilinyesha na kuharibu mashamba yaliyo karibu na mabonde.",
                    question = "Tofauti kati ya majanga hayo mawili kwa Kiswahili ni ipi?",
                    options = listOf(
                        "La kwanza ni mafuriko na la pili ni ukame.",
                        "La kwanza ni ukame (uhaba mrefu wa mvua) na la pili ni mafuriko (kujaa kwa maji kupita kiasi).",
                        "Yote mawili yanaitwa mmomonyoko wa hewa.",
                        "La kwanza ni msimu wa mavuno na la pili ni upepo."
                    ),
                    correctIndex = 1,
                    explanation = "'Ukame' (kiangazi kikali) ni ukosefu wa mvua kwa muda mrefu, ilhali 'mafuriko' ni kujaa na kusambaa kwa maji mengi kupita kiasi."
                ),
                QuizQuestion(
                    id = "kis_s2_t2_q7",
                    scenario = "Katika kikao cha klabu ya mazingira, wanafunzi wanataka kuokoa rasilimali kwa kukusanya chupa za plastiki zilizotupwa na kuzitumia kutengeneza vifaa vipya vya bustani shuleni.",
                    question = "Kitendo cha kubadilisha taka zitumike tena kutengeneza bidhaa mpya huitwaje kwa Kiswahili sanifu?",
                    options = listOf("Kuchoma", "Kuchakata", "Kuchafulia", "Kukatisha"),
                    correctIndex = 1,
                    explanation = "'Kuchakata' ni neno la Kiswahili sanifu lenye maana ya recycling (kutumia tena malighafi za taka kuunda bidhaa mpya)."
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
                    scenario = "Mgeni kutoka Mwanza ameshuka katika kituo cha mabasi cha Mbale na anatafuta hospitali kuu. Mwenyeji anamwambia atembee mita mia mbili kuelekea mbele bila kugeuka, halafu apinde kushoto atakapofika kwenye mzunguko, na ataona hospitali ikiangalia lango la posta upande wa pili wa barabara.",
                    question = "Ni sentensi ipi inayoelezea maelekezo hayo yote kwa Kiswahili sanifu?",
                    options = listOf(
                        "Nenda moja kwa moja hadi mzungukoni, kata kushoto, kisha vuka barabara mkabala wa posta.",
                        "Rudi nyuma hadi kituoni, kata kulia, kisha kaa ndani ya ofisi ya posta.",
                        "Panda mti mrefu uone barabara, kisha uliza nauli kwa kondakta.",
                        "Vuka mzunguko moja kwa moja na ulale kando ya hospitali."
                    ),
                    correctIndex = 0,
                    explanation = "'Nenda moja kwa moja' (go straight), 'kata kushoto' (turn left), na 'mkabala wa' (opposite) ni misemo sahihi ya kuelekeza njia."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q2",
                    scenario = "Katika kituo cha afya cha Wakiso, Sarah anamweleza muuguzi kuwa mdogo wake ana joto jingi mwilini, anakohoa usiku kucha, na anakosa hamu ya kula. Muuguzi anamshauri apimwe damu kwanza kabla ya kupewa vidonge na akumbushe familia kuhusu chanjo ya watoto.",
                    question = "Katika kisa hiki, maneno 'homa kali na kikohozi', 'kipimo cha damu', na 'chanjo' yanahusu nini mtawalia?",
                    options = listOf(
                        "Nauli, mizani, na risiti",
                        "Dalili za ugonjwa, uchunguzi wa maabara, na kinga ya maradhi",
                        "Dawa za usingizi, ajali za barabarani, na barua rasmi",
                        "Kituo cha mabasi, mkanda wa usalama, na ada ya shule"
                    ),
                    correctIndex = 1,
                    explanation = "Homa na kikohozi ni dalili za ugonjwa, kipimo cha damu ni uchunguzi wa kitaalamu wa maabara, na chanjo ni kinga dhidi ya magonjwa."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q3",
                    scenario = "Baraka wa Kidato cha Pili katika Shule ya Upili ya Fort Portal anamwandikia rafiki yake wa karibu Kigozi kumwalika kwenye sikukuu ya michezo. Ameandika tarehe na S.L.P. kulia juu, lakini akafika mwisho akashindwa kuchagua salamu na sahihi zinazoendana na barua ya kirafiki.",
                    question = "Ni mpangilio upi wa mwanzo na mwisho unaofuata kanuni kamili za barua ya kirafiki?",
                    options = listOf(
                        "Mwanzo: 'Ndugu Mkurugenzi,' -> Mwisho: 'Wako mwaminifu, Baraka (Mwanafunzi).'",
                        "Mwanzo: 'Kwa rafiki yangu mpendwa Kigozi,' -> Mwisho: 'Wako mpendwa, Baraka.'",
                        "Mwanzo: 'YAH: SIKUKUU YA MICHEZO' -> Mwisho: 'Kwaherini nyote, S.L.P. 14.'",
                        "Mwanzo: 'Shikamoo Kigozi,' -> Mwisho: 'Wako mtumishi mtiifu.'"
                    ),
                    correctIndex = 1,
                    explanation = "Barua ya kirafiki haina kichwa cha YAH:/KUH: wala cheo rasmi; huanza kwa salamu ya urafiki na kuishia kwa 'Wako mpendwa,' na jina la kwanza."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q4",
                    scenario = "Mwalimu wa usalama barabarani anawaonya abiria wa mabasi na pikipiki za bodaboda wanaosafiri kati ya Kampala na Jinja juu ya mwendo wa kasi usiku.",
                    question = "Ni sentensi zipi mbili za sharti (-ki-) zinazotoa ushauri wa kiusalama na matokeo yake halisi?",
                    options = listOf(
                        "Ukifunga mkanda wa usalama na kuvaa kofia ngumu, utapunguza hatari ya kuumia wakati wa ajali.",
                        "Ukikosa nauli ya basi, dereva atakupa pikipiki bure.",
                        "Ukishuka barabarani bila kuangalia kulia na kushoto, utapona ugonjwa wa malaria.",
                        "Ukiendesha kwa kasi kubwa usiku, basi litajaza mafuta yenyewe."
                    ),
                    correctIndex = 0,
                    explanation = "Kiambishi '-ki-' ('ukifunga', 'kuvaa') huunganisha sharti la kiusalama na matokeo ya kujikinga na majeraha."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q5",
                    scenario = "Katika zoezi la uhariri darasani, mwalimu anawapa wanafunzi anwani hii yenye makosa matatu: 'Arua Secondary School / P.O. Box 45 / Arua / 14/11/2026.' Anawataka waiandike upya yote kwa Kiswahili sanifu upande wa kulia juu wa barua.",
                    question = "Anwani ipi iliyotafsiriwa na kupangwa kwa ufasaha kamili wa Kiswahili?",
                    options = listOf(
                        "Shule ya Upili ya Arua, / K.L.P. 45, / Arua. / 14-11-2026.",
                        "Shule ya Upili ya Arua, / S.L.P. 45, / Arua. / 14 Novemba, 2026.",
                        "Sekondari Arua, / Sanduku la Barua 45, / Aruani. / Novemba 14.",
                        "Mkuu wa Shule Arua, / S.L.P. 45, / Arua. / Mwaka wa 2026."
                    ),
                    correctIndex = 1,
                    explanation = "P.O. Box hutafsiriwa 'S.L.P.' (Sanduku la Posta), na tarehe huandikwa kwa jina la mwezi kwa Kiswahili ('14 Novemba, 2026') bila anwani ya mtu mwingine katika barua ya kirafiki."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q6",
                    scenario = "Amina alipotoka kituo cha mabasi kwenda kwenye kituo cha afya, alipanda basi fupi na kulipa nauli ya shilingi elfu tatu. Kondakta alikataa kumpa chenji yake ya shilingi elfu mbili alipotoa noti ya elfu tano, akidai nauli imeongezeka njiani bila tangazo.",
                    question = "Amina anapaswa kumlalamikia nani kwa upole kisheria na kueleza jambo gani?",
                    options = listOf(
                        "Kumweleza dereva na uongozi wa kituo cha mabasi kuhusu makubaliano ya awali ya nauli na kudai chenji yake.",
                        "Kuruka nje ya basi likiwa linakwenda kwa kasi kubwa.",
                        "Kumwambia daktari wa hospitali ampe vidonge vya kupunguza nauli.",
                        "Kuchana risiti yake ili kondakta asikumbuke safari."
                    ),
                    correctIndex = 0,
                    explanation = "Mzozo wa nauli hutatuliwa kwa kudai risiti au kuzungumza na dereva na uongozi wa kituo cha usafiri kwa utulivu."
                ),
                QuizQuestion(
                    id = "kis_s2_t3_q7",
                    scenario = "Katika barua ya kirafiki, aya ya utangulizi na aya ya hitimisho zina majukumu tofauti na aya za kiini. Mwanafunzi alichanganya ujumbe wa mwaliko na salamu za wazazi ndani ya sentensi moja fupi.",
                    question = "Mpangilio bora wa aya katika kiini na hitimisho la barua ya kirafiki ni upi?",
                    options = listOf(
                        "Utangulizi (kujulia hali na lengo) -> Kiini (maelezo kamili ya tukio katika aya safi) -> Hitimisho (salamu kwa jamaa na kuaga).",
                        "Sahihi kwanza -> Kichwa cha YAH -> Anwani ya rafiki -> Salamu.",
                        "Kiini kirefu bila aya -> Anwani chini kushoto -> Tarehe mwishoni.",
                        "Maswali matano ya mtihani -> Methali -> Anwani ya posta."
                    ),
                    correctIndex = 0,
                    explanation = "Barua ya kirafiki yenye alama za juu hufuata mtiririko wa Utangulizi (hali + lengo), Kiini (aya zenye hoja), na Hitimisho (salamu + kuaga)."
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
                    scenario = "Katika gazeti la jamii mjini Jinja, mwandishi anaripoti kuwa Mwalimu Mkuu amewasaidia wanafunzi watano yatima kupata elimu kwa kuwalipia karo. Mwandishi anataka kutumia kitenzi kimoja chenye kauli ya kutendesha kutokana na 'soma', na kisha kueleza kwamba karo hiyo 'ililipwa' kwa wakati (kauli ya kutendwa).",
                    question = "Ni jozi ipi ya vitenzi vilivyonyambuliwa kwa usahihi wa kauli ya KUTENDESHA na KUTENDWA mtawalia?",
                    options = listOf(
                        "alisomea ... ililipisha",
                        "alisomesha ... ililipwa",
                        "alisomwa ... ililipika",
                        "alisomeka ... ililipana"
                    ),
                    correctIndex = 1,
                    explanation = "Mzizi 'som-' una irabu 'o' hivyo kutendesha huwa 'somesha' (kusababisha/kulipia asome); 'lipa' katika kutendwa huwa 'lipwa' ('ililipwa')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q2",
                    scenario = "Baada ya mvua kubwa ya mawe Wilayani Kasese, afisa wa ujenzi anatoa ripoti mbili fupi: kwanza, kuhusu barabara kuu yenye tope jingi ambapo magari hayawezi kupita bila kutaja mtu aliyesababisha; pili, kuhusu daraja la chuma lililobomolewa na mafuriko ya mto Nyamwamba.",
                    question = "Ni sentensi ipi inayotofautisha kwa usahihi kauli ya KUTENDEKA (hali) na kauli ya KUTENDWA (yenye mtendaji)?",
                    options = listOf(
                        "Barabara haipitwi leo; daraja lilibomoka na mafuriko.",
                        "Barabara haipitiki leo; daraja lilibomolewa na mafuriko.",
                        "Barabara haipitishi leo; daraja lilibomoana na mafuriko.",
                        "Barabara haipitani leo; daraja lilijibomoa na mafuriko."
                    ),
                    correctIndex = 1,
                    explanation = "Kauli ya kutendeka (-ik-) hueleza hali ya kutowezekana kupita ('haipitiki') bila mtendaji, ilhali kutendwa (-w-) hutaja kisababishi ('lilibomolewa na mafuriko')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q3",
                    scenario = "Katika mkutano wa ushirika wa wakulima wa kahawa huko Mbale, mwenyekiti anahimiza wanachama washirikiane kubeba magunia, washauriane juu ya bei, na waache kuibiana mavuno shambani.",
                    question = "Vitenzi 'saidia', 'shauri', na 'iba' vikiwekwa katika kauli ya KUTENDANA (tendo la pande mbili) vitakuwa vipi?",
                    options = listOf(
                        "kusaidiwa, kushauriwa, kuibiwa",
                        "kusaidiana, kushauriana, kuibiana",
                        "kusaidisha, kushaurika, kuibisha",
                        "kusaidika, kushauria, kuibika"
                    ),
                    correctIndex = 1,
                    explanation = "Kauli ya kutendana huongeza kiambishi '-na' kuonyesha ushirikiano au tendo la pande mbili kwa pamoja ('kusaidiana', 'kushauriana', 'kuibiana')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q4",
                    scenario = "Katika barua ya mwanafunzi wa S3, Musa anataka kumweleza rafiki yake wa Kampala kuwa atamwandikia barua ndefu wikendi hii, kisha atamletea vitabu vya kumbukumbu wiki ijayo. Vitenzi vyote viwili vinahitaji kauli ya kutendea.",
                    question = "Kwa kufuata kanuni ya uwiano wa irabu (vowel harmony) kwenye mizizi 'andik-' na 'let-', vitenzi hivyo viwili vitakuwa vipi?",
                    options = listOf(
                        "nitakuandikea ... nitakuletea",
                        "nitakuandikia ... nitakuletea",
                        "nitakuandikisha ... nitakuletia",
                        "nitakuandikia ... nitakuletia"
                    ),
                    correctIndex = 1,
                    explanation = "Mzizi 'andik-' una irabu 'i' -> huchukua '-i-' ('andikia'); mzizi 'let-' una irabu 'e' -> huchukua '-e-' ('letea')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q5",
                    scenario = "Soma sentensi hii ya kutenda katika habari za michezo: 'Serikali ya Uganda na kampuni binafsi zilijenga uwanja mpya wa michezo na kutoa mipira mingi kwa shule za sekondari.' Mhariri anataka uigeuze sentensi yote kuwa kauli ya KUTENDWA.",
                    question = "Sentensi ipi iliyogeuzwa yote kwa upatanisho sahihi wa ngeli za M-MI ('uwanja') na I-ZI ('mipira' ni M-MI)?",
                    options = listOf(
                        "Uwanja mpya ulijengwa na mipira mingi ilitolewa na serikali ya Uganda na kampuni binafsi.",
                        "Uwanja mpya lilijengwa na mipira mingi zilitolewa na serikali ya Uganda.",
                        "Uwanja mpya ulijengea na mipira mingi ilitoesha na serikali ya Uganda.",
                        "Serikali ilijengwa uwanja mpya na mipira ilitoleka."
                    ),
                    correctIndex = 0,
                    explanation = "'Uwanja' (M-MI umoja -> 'ulijengwa'); 'mipira' (M-MI wingi -> 'ilitolewa'). Yambwa za awali zinakuwa viima vya sentensi ya kutendwa."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q6",
                    scenario = "Katika shule ya upili ya Arua, walimu walifurahishwa kuona kuwa wanafunzi wa S3 walianza kujitolea kusafisha maktaba kila Jumamosi na kujifunza msamiati mpya bila kulazimishwa.",
                    question = "Kiambishi '-ji-' katika maneno 'kujitolea' na 'kujifunza' kina dhima gani kisarufi?",
                    options = listOf(
                        "Huonyesha kauli ya kutendeka bila mtendaji.",
                        "Huonyesha mtendaji anajifanyia tendo hilo mwenyewe (kiambishi rejeshi cha kujitendea).",
                        "Huonyesha wakati ujao kanushi.",
                        "Huonyesha wingi wa ngeli ya JI-MA."
                    ),
                    correctIndex = 1,
                    explanation = "Kiambishi '-ji-' huwekwa kabla ya mzizi wa kitenzi ili kuonyesha kuwa kiima kinajielekezea tendo lenyewe ('kujifunza', 'kujitolea', 'kujisaidia')."
                ),
                QuizQuestion(
                    id = "kis_s3_t1_q7",
                    scenario = "Kitenzi chenye asili ya kigeni 'jibu' na kitenzi cha silabi moja 'nywa' mara nyingi huwasumbua wanafunzi wanapovigeuza kuwa kauli ya KUTENDWA katika sentensi: 'Mwalimu alijibu swali' na 'Mtoto alikunywa maziwa.'",
                    question = "Maumbo sahihi ya kauli ya kutendwa kwa sentensi hizo mbili ni yapi?",
                    options = listOf(
                        "Swali lilijibwa; maziwa yalinywa.",
                        "Swali lilijibiwa; maziwa yalinywewa.",
                        "Swali lilijibika; maziwa yalinywesha.",
                        "Swali alijibiwa; maziwa zilinyweka."
                    ),
                    correctIndex = 1,
                    explanation = "Vitenzi vya kigeni vinavyoishia na '-u/-i' huchukua '-iw-' ('jibu' -> 'jibiwa'); kitenzi cha silabi moja 'nywa' huwa 'nywewa' ('yalinywewa')."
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
                    scenario = "Katika Shule ya Upili ya Soroti, Odongo anataka kumwandikia Mkuu wa Shule barua ya kuomba ruhusa ya kwenda kutibiwa hospitalini kwa siku tatu. Katika rasimu yake ya kwanza, aliweka anwani yake moja tu na kuanza kwa 'Kwa mpendwa Mkuu wa Shule'.",
                    question = "Odongo anapaswa kufanya mabadiliko yapi muhimu ili rasimu yake iwe barua rasmi kamili kulingana na kanuni za UNEB?",
                    options = listOf(
                        "Aweke anwani mbili (yake na ya Mkuu wa Shule), maamkizi 'Ndugu/Bwana/Bibi', kichwa cha YAH:/KUH:, lugha sanifu, na hitimisho 'Wako mwaminifu' lenye sahihi.",
                        "Aongeze mashairi mawili ya kirafiki na kumalizia kwa 'Wako mpendwa, Odongo'.",
                        "Aondoe tarehe na S.L.P. ili barua iwe fupi zaidi.",
                        "Aandike kichwa cha YAH chini ya sahihi yake mwishoni mwa ukurasa."
                    ),
                    correctIndex = 0,
                    explanation = "Barua rasmi ina sifa za lazima: anwani mbili, tarehe, salamu ya cheo/heshima ('Ndugu'/'Bwana'/'Bibi'), kichwa kilichoangaziwa (YAH:/KUH:), na 'Wako mwaminifu' + sahihi."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q2",
                    scenario = "Kamati ya Michezo shuleni Masindi ilifanya kikao Ijumaa. Katika orodha ya wanachama kumi na wawili, wanane walihudhuria, wawili walituma taarifa mapema kuwa wako safarini Kampala, na wawili hawakutuma taarifa yoyote wala kufika.",
                    question = "Katibu atawagawa wanachama hao chini ya vichwa vipi vitatu vya mahudhurio katika kumbukumbu za mkutano?",
                    options = listOf(
                        "Waliohudhuria (8), Waliotoa udhuru (2), na Wasiotoa udhuru (2).",
                        "Waliofaulu (8), Mengineyo (2), na Wako waaminifu (2).",
                        "Ajenda kuu (8), Kufunga mkutano (2), na Kumbukumbu (2).",
                        "Waliotoa udhuru (8), Waliohudhuria (2), na Wageni waalikwa (2)."
                    ),
                    correctIndex = 0,
                    explanation = "Kumbukumbu za mkutano hugawa mahudhurio katika makundi matatu rasmi: Waliohudhuria, Waliotoa udhuru, na Wasiotoa udhuru."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q3",
                    scenario = "Umealikwa kutoa hotuba fupi siku ya Uzinduzi wa Maktaba shuleni kwako. Ukumbini wapo Afisa wa Elimu wa Wilaya (Mgeni Rasmi), Mkuu wa Shule, walimu, wazazi, na wanafunzi wenzako. Hotuba yako inalenga kuhimiza usomaji wa vitabu.",
                    question = "Ni mwanzo na mwisho upi unaozingatia itifaki kamili na mtindo wa hotuba yenye ushawishi?",
                    options = listOf(
                        "Mwanzo: 'Wanafunzi wenzangu, shikamooni!' -> Mwisho: 'Asante, nimemaliza haraka.'",
                        "Mwanzo: 'Mheshimiwa Mgeni Rasmi, Mkuu wa Shule, walimu, wazazi, na wanafunzi wenzangu, hamjambo!' -> Mwisho: Mwito wa kuchukua hatua na shukrani.",
                        "Mwanzo: 'YAH: UZINDUZI WA MAKTABA' -> Mwisho: 'Wako mwaminifu.'",
                        "Mwanzo: 'Kwa rafiki yangu mpendwa Mgeni Rasmi,' -> Mwisho: 'Kwaheri ya kuonana.'"
                    ),
                    correctIndex = 1,
                    explanation = "Hotuba hufuata itifaki ya vyeo kuanzia Mgeni Rasmi kushuka hadi rika, na humalizika kwa mwito wa utekelezaji (call to action) na shukrani."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q4",
                    scenario = "Katika kikao cha klabu ya Kiswahili, Mwenyekiti alifuata ajenda rasmi: (1) Kufungua mkutano, (2) Kusoma na kuthibitisha kumbukumbu za kikao kilichopita. Kabla ya kuingia kwenye ajenda mpya ya siku, alitaka kufuatilia iwapo kamusi zilizoagizwa mwezi uliopita zilinunuliwa.",
                    question = "Kipengele hicho cha kufuatilia utekelezaji wa maazimio ya zamani na kile cha mwisho cha mambo yasiyo kwenye ajenda kuu huitwaje mtawalia?",
                    options = listOf(
                        "Kufunga mkutano ... Kufungua mkutano",
                        "Yaliyotokana na kumbukumbu zilizopita ... Mengineyo (AOB)",
                        "Waliotoa udhuru ... Sahihi ya Katibu",
                        "YAH: KAMUSI ... Wako mwaminifu"
                    ),
                    correctIndex = 1,
                    explanation = "Matters Arising ni 'Yaliyotokana na kumbukumbu zilizopita', na Any Other Business (AOB) ni 'Mengineyo'."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q5",
                    scenario = "Mwanafunzi wa S3 anayeomba kazi ya likizo ya ukarani katika benki ya kijiji aliandika kichwa hiki kwenye barua yake: 'yah: ninaomba mnisaidie kazi ya ukarani tafadhali.' Mwalimu alimwambia akirekebishe.",
                    question = "Ni kichwa kipi kinachokidhi viwango vya barua rasmi ya Kiswahili?",
                    options = listOf(
                        "YAH: MAOMBI YA KAZI YA UKARANI",
                        "YAH: MSAADA WA PESA ZA LIKIZO",
                        "KWA: BENKI YETU PENDWA",
                        "KUH: SAMAHANI SANA MKURUGENZI"
                    ),
                    correctIndex = 0,
                    explanation = "Kichwa cha barua rasmi huandikwa kwa herufi kubwa (au kupigiwa mstari), kifupi na cha kitaalamu bila maombi ya hisia zisizo rasmi."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q6",
                    scenario = "Wakati wa kuandika kumbukumbu za mkutano wa bodi ya shule, katibu mpya aliandika sentensi hizi kwa mtindo wa mazungumzo ya moja kwa moja: 'Mweka Hazina akasema: Mimi nitawanunulia vitabu kesho.'",
                    question = "Kwa mujibu wa kanuni za uandishi wa kumbukumbu, mtindo huo una dosari gani na urekebishwe vipi?",
                    options = listOf(
                        "Kumbukumbu hutumia taarifa ya wakati uliopita (reported speech): 'KUMB 04/2026: Mweka Hazina aliahidi kuwa angenunua vitabu.'",
                        "Kumbukumbu lazima ziandikwe zote kwa wakati ujao (-ta-) na mashairi.",
                        "Kumbukumbu hazihitaji namba za KUMB wala majina ya wahusika.",
                        "Kumbukumbu zinapaswa kutiwa sahihi na wanafunzi wa S1 pekee."
                    ),
                    correctIndex = 0,
                    explanation = "Kumbukumbu huandikwa kama taarifa rasmi ya yaliyozungumzwa kwa wakati uliopita (usemi wa taarifa), zikiwa na namba ya KUMB."
                ),
                QuizQuestion(
                    id = "kis_s3_t2_q7",
                    scenario = "Katika hitimisho la kumbukumbu za mkutano wa Baraza la Wanafunzi shuleni Kabale, nafasi mbili za sahihi huachwa chini ya ukurasa wa mwisho ili kumbukumbu hizo ziwe halali kisheria zitakapothibitishwa katika kikao kijacho.",
                    question = "Ni viongozi gani wawili wanaopaswa kutia sahihi na kuandika tarehe mwishoni mwa kumbukumbu?",
                    options = listOf(
                        "Mlinzi wa shule na Dereva",
                        "Mwenyekiti na Katibu",
                        "Mgeni Rasmi na Kiongozi wa michezo",
                        "Mwanafunzi mgeni na Mzazi mmoja"
                    ),
                    correctIndex = 1,
                    explanation = "Kumbukumbu za mkutano huthibitishwa kwa sahihi za Katibu (aliyeandika) na Mwenyekiti (aliyeendesha kikao) pamoja na tarehe."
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
                    scenario = "Kato alikuwa akiweka kando shilingi elfu moja kila wiki kutoka kwa akiba yake ya shule huko Mukono kwa muda wa mwaka mmoja hadi akanunua mbuzi wawili. Wakati huohuo, rafiki yake aliyefanya haraka kujenga banda dhaifu bila mpango alipoteza kuku wake wote baada ya mvua.",
                    question = "Ni jozi ipi ya methali inayowakilisha funzo la Kato na kosa la rafiki yake mtawalia?",
                    options = listOf(
                        "Haraka haraka haina baraka ... Haba na haba hujaza kibaba.",
                        "Haba na haba hujaza kibaba ... Haraka haraka haina baraka.",
                        "Umoja ni nguvu ... Asiyesikia la mkuu huvunjika guu.",
                        "Mtaka cha mvunguni sharti ainame ... Akiba haiozi."
                    ),
                    correctIndex = 1,
                    explanation = "Kato alikusanya kidogo kidogo ('Haba na haba hujaza kibaba'), ilhali rafiki yake alikosea kwa pupa ('Haraka haraka haina baraka')."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q2",
                    scenario = "Katika hadithi fupi ya darasani, baada ya kufeli mtihani wa awali wa Hisabati, Namukasa alikataa kukata tamaa; badala yake alijipa ujasiri mpya na kumwomba msaada babu yake aliyeishi miaka tisini.",
                    question = "Ni nahau zipi tatu zinazoelezea (1) kutokata tamaa, (2) kujipa ujasiri, na (3) kuishi miaka mingi katika kisa hicho?",
                    options = listOf(
                        "Kufa moyo ... kupiga moyo konde ... kula chumvi nyingi",
                        "Kuwa na mkono mrefu ... kuvunja mbavu ... kuwa na ulimi mtamu",
                        "Kupiga moyo konde ... kufa moyo ... kuwa na mkono wa birika",
                        "Kula chumvi nyingi ... kukata tamaa ... kupiga kelele"
                    ),
                    correctIndex = 0,
                    explanation = "'Kufa moyo' ni kukata tamaa, 'kupiga moyo konde' ni kujipa ujasiri, na 'kula chumvi nyingi' ni kuishi umri mrefu."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q3",
                    scenario = "Katika kikao cha jioni cha Fasihi Simulizi wilayani Masaka, bibi anawapa wajukuu vitendawili viwili mfululizo: (a) 'Nyumba yangu kubwa nzuri haina mlango wala dirisha,' na (b) 'Askari wangu wote wamevaa kofia nyekundu.'",
                    question = "Majibu sahihi ya vitendawili hivyo viwili mtawalia ni yapi?",
                    options = listOf(
                        "Darasa na mwavuli",
                        "Yai na njiti za kibiriti",
                        "Nanasi na chungwa",
                        "Gari na paa la nyumba"
                    ),
                    correctIndex = 1,
                    explanation = "Nyumba isiyo na mlango ni 'yai', na askari wenye kofia nyekundu ni 'kibiriti / njiti za kibiriti'."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q4",
                    scenario = "Mwanafunzi wa S3 anachambua mshororo huu wa shairi la kimapokeo (tarbia): 'E-li-mu ni mwa-nga bo-ra, hu-o-ndo-a gi-za lo-te.' Kila ubeti una mishororo minne yenye muundo huu wa vipande viwili.",
                    question = "Kipande cha kwanza ('Elimu ni mwanga bora'), kipande cha pili ('huondoa giza lote'), na idadi ya mizani katika mshororo huu ni vipi?",
                    options = listOf(
                        "Utao ... Ukwapi ... mizani 12",
                        "Ukwapi ... Utao ... mizani 16 (8 + 8)",
                        "Kibwagizo ... Ubeti ... mizani 14 (7 + 7)",
                        "Vina vya kati ... Vina vya mwisho ... mizani 10"
                    ),
                    correctIndex = 1,
                    explanation = "Kipande cha kwanza ni 'ukwapi' (e-li-mu ni mwa-nga bo-ra = 8) na cha pili ni 'utao' (hu-o-ndo-a gi-za lo-te = 8), jumla mizani 16."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q5",
                    scenario = "Katika kijiji kimoja, kulikuwa na wafanyabiashara wawili: wa kwanza alikuwa mchoyo sana asiyependa kumpa hata jirani maji ya kunywa, na wa pili alikuwa na tabia ya kuiba mali za wenzake sokoni.",
                    question = "Wafanyabiashara hao wawili wanaelezewa kwa nahau zipi mtawalia?",
                    options = listOf(
                        "Wa kwanza ana 'mkono mrefu'; wa pili ana 'roho safi'.",
                        "Wa kwanza ana 'mkono wa birika'; wa pili ana 'mkono mrefu'.",
                        "Wa kwanza amepiga moyo konde; wa pili amevunja mbavu.",
                        "Wa kwanza anakula chumvi nyingi; wa pili anakufa moyo."
                    ),
                    correctIndex = 1,
                    explanation = "'Kuwa na mkono wa birika' humaanisha uchoyo/ubakhili, ilhali 'kuwa na mkono mrefu' humaanisha tabia ya wizi."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q6",
                    scenario = "Wakati wa tamasha la Muziki, Ngoma na Drama (MDD) mjini Fort Portal, shule moja iliimba shairi la beti tano ambapo mstari wa nne wa kila ubeti ulirudiwa uleule: 'Tutunze misitu yetu, ndiyo uhai wa kesho.'",
                    question = "Mstari huo unaorudiwarudia mwishoni mwa kila ubeti huitwaje katika uchambuzi wa mashairi, na dhima yake ni ipi?",
                    options = listOf(
                        "Huitwa 'ukwapi' na kazi yake ni kuhesabu silabi tu.",
                        "Huitwa 'kibwagizo / mkarara' na kazi yake ni kusisitiza ujumbe mkuu wa shairi.",
                        "Huitwa 'kitendawili' na kazi yake ni kuuliza swali.",
                        "Huitwa 'nahau' na kazi yake ni kuficha maana ya shairi."
                    ),
                    correctIndex = 1,
                    explanation = "'Kibwagizo' (au mkarara) ni mshororo wa mwisho unaorudiwa katika kila ubeti ili kukazia dhamira kuu ya mshairi."
                ),
                QuizQuestion(
                    id = "kis_s3_t3_q7",
                    scenario = "Mzee mmoja aliwaambia vijana waliogombana wakati wa ujenzi wa daraja la jamii: 'Mkigombana na kuacha kufanya kazi kwa pamoja, mto utachukua vifaa vyenu; lakini mkiungana mtamaliza leo.'",
                    question = "Ni methali ipi inayoendana moja kwa moja na wosia wa mzee huyo?",
                    options = listOf(
                        "Umoja ni nguvu, utengano ni udhaifu.",
                        "Asiyesikia la mkuu huvunjika guu.",
                        "Kuku wangu hutagia mibani.",
                        "Haba na haba hujaza kibaba."
                    ),
                    correctIndex = 0,
                    explanation = "Wosia unasisitiza nguvu ya ushirikiano na madhara ya kutengana, jambo linalobebwa na methali 'Umoja ni nguvu, utengano ni udhaifu'."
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
                    scenario = "Katika mjadala wa Kitaifa wa S4 mjini Kampala, mwanafunzi wa upinzani anadai kuwa Uganda haipaswi kutilia mkazo Kiswahili kwa kuwa Kiingereza kinatosha. Wewe umepewa nafasi ya kutoa hoja nzito za kiuchumi na kidiplomasia zinazoonyesha umuhimu wa Kiswahili katika Jumuiya ya Afrika Mashariki (EAC).",
                    question = "Ni kundi lipi la hoja linalotetea vizuri zaidi nafasi ya Kiswahili katika maendeleo ya Uganda?",
                    options = listOf(
                        "Kinazuia wanafunzi kusoma masomo ya sayansi na historia ya Uganda.",
                        "Kinarahisisha biashara ya mipakani (Busia, Malaba, Mutukula, Mpondwe), huongeza ajira katika utalii, na huimarisha Soko la Pamoja la EAC.",
                        "Kinatumika katika ikulu ya Kampala pekee bila kuwasaidia wananchi wa kawaida.",
                        "Kinafuta kabisa lugha zote za asili za Uganda katika muda wa miaka miwili."
                    ),
                    correctIndex = 1,
                    explanation = "Kiswahili ni lugha rasmi ya EAC inayowezesha mawasiliano ya kibiashara mipakani, ajira za kikanda, na ushirikiano katika Soko la Pamoja."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q2",
                    scenario = "Mwandishi wa kijitabu cha utalii wa Uganda anaboresha sentensi mbili kwa kuunganisha kiambishi rejeshi ('-o-') ndani ya kitenzi badala ya kutumia 'ambao/ambayo': (1) 'Wageni ambao walifika jana waliona masokwe.' (2) 'Hifadhi ya Bwindi ambayo inahifadhi masokwe iko kusini-magharibi.'",
                    question = "Sentensi zote mbili zikiunganishwa kwa '-o-' rejeshi ndani ya vitenzi zitakuwa zipi?",
                    options = listOf(
                        "Wageni waliofika jana waliona masokwe; Hifadhi ya Bwindi inayohifadhi masokwe iko kusini-magharibi.",
                        "Wageni waliowafika jana waliona masokwe; Hifadhi ya Bwindi inachohifadhi masokwe iko kusini-magharibi.",
                        "Wageni waliyefika jana waliona masokwe; Hifadhi ya Bwindi iliyoko hifadhi masokwe iko kusini-magharibi.",
                        "Wageni walichofika jana waliona masokwe; Hifadhi ya Bwindi yanayohifadhi masokwe iko kusini-magharibi."
                    ),
                    correctIndex = 0,
                    explanation = "'Wageni' (A-WA wingi) -> 'waliofika' (-o-); 'Hifadhi' (I-ZI umoja) -> 'inayohifadhi' (-yo-)."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q3",
                    scenario = "Mwongoza watalii huko Kasese anaandika maelezo ya picha tatu katika brosha ya hifadhi: 'Hiki ni kivutio ________ huwavutia watafiti; huu ni mlima ________ una theluji kileleni; na hawa ni wanyamapori ________ tunawalinda.'",
                    question = "Ni mseto upi wa viwakilishi rejeshi vya 'amba-' unaopatana na 'kivutio' (KI-VI), 'mlima' (M-MI), na 'wanyamapori' (A-WA wingi)?",
                    options = listOf(
                        "ambaye ... ambayo ... ambavyo",
                        "ambacho ... ambao ... ambao",
                        "ambayo ... ambacho ... ambao",
                        "ambavyo ... ambao ... ambazo"
                    ),
                    correctIndex = 1,
                    explanation = "'Kivutio' (KI-VI umoja) -> 'ambacho'; 'mlima' (M-MI umoja) -> 'ambao'; 'wanyamapori' (A-WA wingi) -> 'ambao'."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q4",
                    scenario = "Mkutano wa mawaziri wa biashara wa nchi wanachama wanane wa EAC (ikiwemo Uganda, Kenya, Tanzania, Rwanda, Burundi, Sudan Kusini, DRC na Somalia) unajadili mikataba ya Ushuru wa Forodha na sheria za Bunge la Afrika Mashariki (EALA).",
                    question = "Makao Makuu ya EAC na Bunge la EALA yanapatikana katika mji gani, na mipango ya forodha inalenga nini?",
                    options = listOf(
                        "Mombasa — kuweka kodi kali zaidi kati ya nchi wanachama",
                        "Arusha, Tanzania — kurahisisha biashara huru na kuondoa vikwazo vya forodha mipakani",
                        "Goma, DRC — kuzuia usafiri wa mabasi baina ya nchi",
                        "Dodoma, Tanzania — kufunga masoko yote ya mipakani"
                    ),
                    correctIndex = 1,
                    explanation = "Sekretarieti ya EAC na Bunge la EALA ziko Arusha, Tanzania; Ushuru wa Forodha na Soko la Pamoja huondoa vikwazo vya biashara baina ya wanachama."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q5",
                    scenario = "Katika brosha ya utalii ya Murchison Falls, mhariri ameandika: 'Maporomoko ya maji ________ yanapatikana kwenye Mto Nile ni kivutio kikuu, lakini mitumbwi ________ iliyochakaa inahitaji ukarabati.'",
                    question = "Kamilisha nafasi hizo mbili kwa viwakilishi rejeshi sahihi kwa 'maporomoko' (LI-YA wingi) na 'mitumbwi' (M-MI wingi):",
                    options = listOf(
                        "ambayo ... ambayo",
                        "ambazo ... ambavyo",
                        "ambavyo ... ambao",
                        "ambao ... ambazo"
                    ),
                    correctIndex = 0,
                    explanation = "Ngeli ya LI-YA wingi ('ya-') na ngeli ya M-MI wingi ('ya-') zote mbili hutumia kiwakilishi rejeshi 'ambayo'."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q6",
                    scenario = "Shirika la Uhifadhi wa Wanyamapori Uganda (UWA) lilitoa takwimu zinazoonyesha kuwa wageni wanaotembelea masokwe wa milimani huko Bwindi na maporomoko ya Murchison Falls huongeza mapato ya serikali kwa sarafu za kimataifa kama Dola na Yuro.",
                    question = "Kwa Kiswahili sanifu, mapato hayo ya sarafu za kimataifa na manufaa yake kwa jamii za karibu na hifadhi huitwaje?",
                    options = listOf(
                        "Fedha za kigeni — zinazosaidia kujenga shule, barabara, na kuwapa vijana ajira za uongozaji watalii.",
                        "Hasara ya kitaifa — inayozuia kilimo cha kahawa.",
                        "Ushuru wa ndani — unaotolewa na wanafunzi wa S1 pekee.",
                        "Punguzo la bei — linalopunguza wanyamapori msituni."
                    ),
                    correctIndex = 0,
                    explanation = "Utalii huingiza 'fedha za kigeni' (foreign exchange) zinazosaidia maendeleo ya miundombinu na ajira za uongozaji watalii."
                ),
                QuizQuestion(
                    id = "kis_s4_t1_q7",
                    scenario = "Katika mahojiano ya mpakani Mpondwe (kati ya Uganda na DRC) na Malaba (kati ya Uganda na Kenya), waandishi wa habari waliona wafanyabiashara wa nchi zote tatu wakinunua nafaka na matunda bila mkalimani.",
                    question = "Hali hii inathibitisha dhana ipi kuu katika mtaala wa Kiswahili wa S4?",
                    options = listOf(
                        "Kiswahili ni lugha ya mawasiliano ya kikanda (lingua franca) inayovunja mipaka ya kikabila na kitaifa.",
                        "Kiswahili kinafundishwa kwa watalii wa Ulaya pekee.",
                        "Mpakani Malaba hakuna biashara yoyote ya kimataifa.",
                        "Wafanyabiashara wa DRC hawazungumzi Kiswahili kamwe."
                    ),
                    correctIndex = 0,
                    explanation = "Kiswahili hutumika kama daraja la mawasiliano (lingua franca) katika mipaka ya Uganda–Kenya, Uganda–Tanzania, na Uganda–DRC."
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
                    scenario = "Katika mtihani wa UCE, kifungu kinazungumzia faida nne za kilimo cha umwagiliaji maji huko Lira, pia kinataja changamoto tatu za gharama za pampu na mafuta. Swali la Ufupisho linakutaka ufupishe 'faida za kilimo cha umwagiliaji maji pekee' kwa maneno yasiyozidi 40 katika aya moja.",
                    question = "Ni mbinu ipi inayomhakikishia mtahiniwa alama kamili katika swali hilo la ufupisho?",
                    options = listOf(
                        "Kuweka hoja za faida na changamoto zote katika orodha ya nukta za maneno 65.",
                        "Kuchagua hoja nne za faida pekee, kuziunganisha kwa maneno yake mwenyewe katika aya moja safi bila mifano mirefu, na kubaki ndani ya maneno 40.",
                        "Kunakili neno kwa neno aya mbili za kwanza za kifungu cha ufahamu.",
                        "Kuongeza maoni yake binafsi kuhusu bei ya pampu mjini Kampala."
                    ),
                    correctIndex = 1,
                    explanation = "Ufupisho unajibu kipengele kilichoulizwa pekee (faida), kwa aya moja, bila mifano mirefu wala mawazo ya nje, na ndani ya ukomo wa maneno."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q2",
                    scenario = "Mwanafunzi wa S4 anatafsiri bango la maabara ya shule kutoka Kiingereza kwenda Kiswahili: 'Learners who have already completed the science project must submit their reports before Friday.' Lazima ahifadhi rejeshi, wakati timilifu, na maana halisi.",
                    question = "Ni tafsiri ipi iliyo fasaha na sahihi zaidi kisarufi?",
                    options = listOf(
                        "Wanafunzi ambao tayari wamekamilisha mradi wa sayansi lazima wawasilishe ripoti zao kabla ya Ijumaa.",
                        "Wanafunzi wote wanapanda mradi wa sayansi na ripoti zake baada ya Jumamosi.",
                        "Wanafunzi ambao walikosa mradi wa sayansi watachukua basi siku ya Ijumaa.",
                        "Wanafunzi wamekamilika sayansi kabla ya kuwasilisha ripoti zangu."
                    ),
                    correctIndex = 0,
                    explanation = "Tafsiri hii inahifadhi rejeshi ('ambao'), wakati timilifu ('wamekamilisha'), ulazima ('lazima wawasilishe'), umiliki ('ripoti zao'), na siku ('kabla ya Ijumaa')."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q3",
                    scenario = "Soma kifungu hiki kuhusu uvuvi katika Ziwa Kyoga: 'Ingawa maofisa walikuwa wamewaonya mara kadhaa, wavuvi waliokuwa wakitumia nyavu haramu walikiona cha mtema kuni walipokamatwa alfajiri na kutozwa faini kubwa huku nyavu zao zikiteketezwa.'",
                    question = "Kwa kuzingatia muktadha wa aya hiyo, fungu la maneno 'walikiona cha mtema kuni' lina maana gani?",
                    options = listOf(
                        "Walipata zawadi ya kuni bure kutoka kwa maofisa wa ziwa.",
                        "Walikumbana na adhabu kali, taabu, na matokeo mabaya ya uhalifu wao.",
                        "Walivua samaki wakubwa sana kuliko wenzao.",
                        "Walipewa nyavu mpya na ushirika wa wavuvi."
                    ),
                    correctIndex = 1,
                    explanation = "'Kuona cha mtema kuni' ni nahau yenye maana ya kupata taabu au adhabu kali; muktadha wa kutozwa faini na kuchomewa nyavu unathibitisha maana hiyo."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q4",
                    scenario = "Mtafsiri chipukizi alitafsiri sentensi mbili kutoka ripoti ya michezo na afya: (1) 'He broke the school record in 100 metres' kuwa 'Alivunja rekodi kwa jiwe', na (2) 'She took a bus to Mbale' kuwa 'Alichukua basi kwenda Mbale'.",
                    question = "Kosa la kimbinu linalojitokeza katika tafsiri zote mbili ni lipi, na tafsiri sahihi ya pili ni ipi?",
                    options = listOf(
                        "Alitafsiri neno kwa neno (literal translation); tafsiri sahihi ya 'took a bus' ni 'alipanda basi kwenda Mbale' na 'broke the record' ni 'aliweka rekodi mpya'.",
                        "Alitumia wakati ujao badala ya wakati uliopita.",
                        "Alipaswa kutafsiri 'Mbale' kama 'Mbaleni'.",
                        "Neno 'basi' halina maana ya gari la abiria katika Kiswahili."
                    ),
                    correctIndex = 0,
                    explanation = "Tafsiri ya kisemantiki huhamisha maana ya asili ('to take a bus' = 'kupanda basi'; 'to break a record' = 'kuweka rekodi mpya') badala ya kutafsiri neno moja moja."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q5",
                    scenario = "Kifungu cha ufahamu kinajadili jinsi nishati ya jua (sola) inavyowasaidia wanafunzi vijijini kusoma usiku bila moshi wa taa za mafuta ya taa, kupunguza gharama za familia, kuchaji simu za mawasiliano, na kulinda afya ya macho na mapafu.",
                    question = "Ni kichwa kipi kinachokidhi vigezo vyote vya anwani bora ya kifungu (kifupi, chenye herufi kubwa, na kinachojumuisha kiini kizima)?",
                    options = listOf(
                        "Mafuta ya Taa na Moshi Mweusi Usiku",
                        "MANUFAA YA NISHATI YA JUA VIJIJINI",
                        "Historia ya Bei ya Betri Mjini Kampala",
                        "WANAFUNZI WOTE WANASOMA USIKU"
                    ),
                    correctIndex = 1,
                    explanation = "Anwani bora ni fupi (maneno 2–6), ya herufi kubwa, na inabeba wazo kuu la kifungu chote (manufaa mengi ya nishati ya jua vijijini)."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q6",
                    scenario = "Katika swali la ufahamu wa UCE linalouliza: 'Kwa mujibu wa kifungu, kwa nini baadhi ya wakulima wa Nakasongola walikataa kutumia mbolea za kemikali?', mwanafunzi mmoja alijibu kwa kuandika maarifa aliyojifunza katika somo la Kemia ambayo hayakutajwa kabisa kwenye habari aliyosoma.",
                    question = "Kwa nini jibu la mwanafunzi huyo linaweza kukosa alama katika sehemu ya Ufahamu?",
                    options = listOf(
                        "Kwa sababu maswali ya 'Kwa mujibu wa kifungu' hutaka ushahidi na hoja zilizomo ndani ya kifungu husika pekee.",
                        "Kwa sababu somo la Kemia halina uhusiano na kilimo.",
                        "Kwa sababu wakulima hawapendi mbolea zote za asili.",
                        "Kwa sababu alipaswa kuandika jibu lake kwa Kiingereza."
                    ),
                    correctIndex = 0,
                    explanation = "Katika Ufahamu, majibu ya 'Kwa mujibu wa kifungu' yanapaswa kutokana na taarifa zilizo ndani ya kifungu chenyewe, si kukisia kutoka nje."
                ),
                QuizQuestion(
                    id = "kis_s4_t2_q7",
                    scenario = "Tafsiri sentensi hii ya afya ya jamii kwenda Kiswahili sanifu bila kupoteza wakati wala maana: 'Clean water and proper sanitation prevent cholera outbreaks in crowded towns.'",
                    question = "Ni tafsiri ipi inayokidhi ubora wa juu wa kisarufi na kimsamiati?",
                    options = listOf(
                        "Maji safi na usafi bora wa mazingira huzuia milipuko ya kipindupindu katika miji yenye msongamano wa watu.",
                        "Maji mazuri na vyoo vipya vilizuia kipindupindu katika vijiji vikubwa jana.",
                        "Maji ya kunywa na barabara pana hupendeza katika miji ya Uganda.",
                        "Usafi safi wa maji unazuia miji kuwa na watu wengi."
                    ),
                    correctIndex = 0,
                    explanation = "Inahifadhi wakati wa mazoea ('huzuia' kwa 'prevent'), 'cholera outbreaks' ('milipuko ya kipindupindu'), na 'crowded towns' ('miji yenye msongamano wa watu')."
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
                    scenario = "Katika swali la UCE la uandishi wa ubunifu, mtahiniwa amepewa kichwa cha methali: 'Mtaka cha mvunguni sharti ainame.' Mtahiniwa mmoja anafikiria kuandika aya fupi inayofafanua maana ya kamusi pekee, ilhali mwingine anapanga kusimulia kisa kirefu chenye kilele na funzo.",
                    question = "Ni mtindo upi unaokidhi matakwa ya Insha ya Methali na kumpa mtahiniwa alama za juu zaidi?",
                    options = listOf(
                        "Kuandika sentensi mbili za kamusi pekee na kuacha ukurasa wazi.",
                        "Kusimulia kisa halisi chenye mtiririko mzuri wa aya kinachoonyesha mhusika akivumilia juhudi na shida ili afikie mafanikio yake, bila kulazimisha maana kavu.",
                        "Kuorodhesha methali nyingine ishirini zisizohusiana na uvumilivu.",
                        "Kuandika barua rasmi ya kuomba pesa bila kutaja methali."
                    ),
                    correctIndex = 1,
                    explanation = "Insha ya methali hujengwa kwa hadithi au hoja zinazothibitisha ukweli wa methali husika ('mafanikio yanahitaji kujituma na kuvumilia')."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q2",
                    scenario = "Wakati wa kuhariri insha ya S4 kuhusu kilimo cha kisasa huko Wakiso, unaona sentensi mbili zenye dosari: (1) 'Kwa sababu ya mvua haikunyesha mapema, mahindi hayakuota vizuri.' (2) 'Tulipanga kupalilia na kuvuna na kuuza mazao yetu.'",
                    question = "Marekebisho sahihi ya kisarufi na kimtindo kwa sentensi zote mbili ni yapi?",
                    options = listOf(
                        "Ondoa 'ya' baada ya 'kwa sababu' katika sentensi ya 1; na tumia koma badala ya kurudia 'na' katika sentensi ya 2 ('kupalilia, kuvuna, na kuuza').",
                        "Badilisha 'mvua' kuwa 'mamvua' katika sentensi ya 1; na ondoa vitenzi vyote katika sentensi ya 2.",
                        "Badilisha 'hayakuota' kuwa 'hawakuota'; na weka 'na' mara nne zaidi.",
                        "Ongeza 'ya' baada ya 'kwa kuwa' na uache sentensi ya 2 kama ilivyo."
                    ),
                    correctIndex = 0,
                    explanation = "'Kwa sababu' (bila 'ya') hufuatiwa na sentensi nzima ('mvua haikunyesha'), na mfululizo wa vitenzi hutumia koma badala ya kurudia 'na' kila mara."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q3",
                    scenario = "Kundi la wanafunzi wa S4 linajadili ajira kwa vijana. Mmoja aliandika kwa makosa: 'Mimi sinina mtaji leo, na wahitimu wa mwaka jana hawakukuwa na mtaji.' Mwalimu aliwaagiza watumie ukanusho sahihi wa kitenzi 'kuwa na'.",
                    question = "Ni sentensi ipi inayorekebisha makosa yote mawili ya 'kuwa na' katika wakati uliopo na uliopita?",
                    options = listOf(
                        "Mimi sina mtaji leo, na wahitimu wa mwaka jana hawakuwa na mtaji.",
                        "Mimi sinina mtaji leo, na wahitimu wa mwaka jana hawana mtaji.",
                        "Mimi sikuwa na mtaji leo, na wahitimu wa mwaka jana hawajawa na mtaji.",
                        "Mimi hana mtaji leo, na wahitimu wa mwaka jana siwakuwa na mtaji."
                    ),
                    correctIndex = 0,
                    explanation = "Ukanusho wa 'kuwa na' katika wakati uliopo ni 'sina/huna/hana/hatuna/hamna/hawana'; katika wakati uliopita ni 'sikuwa na/hawakuwa na' (si 'hawakukuwa na')."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q4",
                    scenario = "Katika mtihani wa UCE, umepewa mazingira haya: 'Vijana wengi wa kijiji chenu cha Kabale wanahamia mijini wakitafuta kazi za ofisini na kuacha mashamba yenye rutuba yakikaa tupu, ilhali wengi wanakosa ajira mijini.' Umeombwa kuandika insha ya hoja au hotuba ya ushauri.",
                    question = "Mpangilio upi wa hoja unaakisi kiwango cha juu cha ubunifu na uhalisia wa mtaala wa NCDC?",
                    options = listOf(
                        "Kuwalaumu vijana pekee na kuwataka wasisome kabisa.",
                        "Kuwahimiza vijana kubadili kilimo kuwa kilimo-biashara cha kisasa, kuunda vyama vya ushirika (SACCO), na kuongeza thamani ya mazao huku wakijibu hoja kinzani kuhusu uhaba wa mitaji.",
                        "Kushauri wazee wote wahamie mijini pamoja na vijana.",
                        "Kusema kuwa teknolojia ya kilimo haiwezekani katika milima ya Kigezi."
                    ),
                    correctIndex = 1,
                    explanation = "Insha ya hoja ya kiwango cha juu hutambua chanzo (uhaba wa mitaji kama hoja kinzani) na kupendekeza suluhu halisi kama kilimo-biashara, SACCO, na uongezaji thamani."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q5",
                    scenario = "Katika Insha ya Hoja yenye kichwa 'Matumizi ya Simu za Mkononi Shuleni', mwanafunzi anajenga aya zinazotetea faida za utafiti mtandaoni, lakini anakumbuka kuwa wazazi wengi wanapinga wazo hilo kwa kuhofia utovu wa nidhamu.",
                    question = "Katika muundo imara wa insha ya hoja, mwanafunzi anapaswa kushughulikiaje wasiwasi huo wa wazazi?",
                    options = listOf(
                        "Aupuuze kabisa wasiwasi huo ili asiudhi wasomaji.",
                        "Auweke kama 'hoja kinzani' katika aya maalumu, kisha aujibu kwa kupendekeza sheria za matumizi yaliyodhibitiwa katika maabara ya kompyuta.",
                        "Abadilishe msimamo wake katikati ya insha na kupinga matumizi yote ya teknolojia.",
                        "Andike barua ya kirafiki katikati ya aya ya nne."
                    ),
                    correctIndex = 1,
                    explanation = "Kutambua hoja kinzani na kuijibu kwa mantiki ya udhibiti huongeza uzito wa ushawishi na ukomavu wa insha ya hoja."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q6",
                    scenario = "Dakika tano za mwisho za mtihani zimebaki. Mwanafunzi tayari amemaliza kuandika insha yake ya maneno 260 kuhusu elimu ya mtoto wa kike, lakini hajaisoma tangu aanze kuandika kwa kasi.",
                    question = "Ni hatua ipi ya uhariri yenye manufaa makubwa zaidi katika dakika hizo tano za mwisho?",
                    options = listOf(
                        "Kufuta aya tatu za mwanzo na kuanza upya kwa haraka.",
                        "Kusoma insha nzima kwa makini ili kusahihisha upatanisho wa ngeli, uwiano wa nyakati, tahajia, na alama za uandishi kama nukta na koma.",
                        "Kuongeza methali kumi zisizohusiana chini ya karatasi.",
                        "Kubadilisha kichwa cha insha kiwe tofauti kabisa na aya za kiini."
                    ),
                    correctIndex = 1,
                    explanation = "Uhariri wa mwisho huondoa makosa madogo ya kisarufi, tahajia, na alama za uandishi ambayo hupunguza alama katika uandishi wa insha."
                ),
                QuizQuestion(
                    id = "kis_s4_t3_q7",
                    scenario = "Katika kuandaa mpango wa dakika tano kabla ya kuanza kuandika insha ya UCE, mwalimu anawasihi watahiniwa waepuke kuchanganya lugha ya mtaani ('Sheng') au maneno ya Kiingereza bila ulazima ndani ya aya za Kiswahili.",
                    question = "Kwa nini kuchanganya msimbo au maneno ya Kiingereza katikati ya insha rasmi hupunguza alama za mtahiniwa?",
                    options = listOf(
                        "Kwa sababu inaonyesha upungufu wa msamiati sanifu wa Kiswahili na huvunja usafi wa mtindo wa uandishi.",
                        "Kwa sababu maneno ya Kiingereza hayawezi kuandikwa kwa herufi kubwa.",
                        "Kwa sababu insha za UCE zinapaswa kuandikwa bila vitenzi.",
                        "Kwa sababu methali zote zinatoka katika lugha ya Kilatini."
                    ),
                    correctIndex = 0,
                    explanation = "Mtihani wa Kiswahili hupima umilisi wa lugha sanifu; matumizi ya maneno ya kigeni au misimu yasiyo ya lazima hupunguza alama za msamiati na sarufi."
                )
            )
        )
    )
}
