package com.example.data.curriculum

object ReligionData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "rel_s1_t1",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Worship, Sacred Texts & Reverence for God",
            competency = "Explain the meaning of worship in Christianity (CRE), Islam (IRE), and African Traditional Heritage, showing respect across faiths.",
            textbookSource = "NCDC CRE & IRE Learner's Books 1 (Ch. 1–2); Fountain Lower Secondary CRE/IRE; Uganda Martyrs & Interfaith Readers",
            summarySections = listOf(
                SummarySection(
                    heading = "Forms of Worship & Sacred Scriptures (CRE, IRE & ATR)",
                    overview = "Religious Education in Uganda builds spiritual grounding and mutual respect across Christian, Islamic, and African Traditional heritage.",
                    keyPoints = listOf(
                        "Christian Worship (CRE): rooted in the 66-book Bible (39 Old Testament, 27 New Testament) — expressed through liturgical prayer, Eucharist/Holy Communion, baptism, Psalms/hymnody, Sunday worship (or Saturday Sabbath for SDAs), and fellowship (Acts 2:42; John 4:24).",
                        "Islamic Worship (IRE): guided by the 114-Surah Holy Qur'an and Hadith/Sunnah — anchored on the Five Pillars: Shahadah (monotheism), Salah (5 daily prayers: Fajr, Dhuhr, Asr, Maghrib, Isha facing Qiblah after Wudu ablution), Zakat, Sawm (Ramadan), and Hajj; weekly Jumu'ah congregation on Friday.",
                        "African Traditional Religion (ATR): honored one Supreme Creator (Katonda in Buganda, Ruhanga in Ankole/Bunyoro, Rubanga in Acholi, Akuj in Karamoja) through harvest thanksgiving, sacred groves/shrines, libations, and mediation via ancestors.",
                        "Common core: all three traditions emphasize awe toward the Creator, gratitude, repentance, and community solidarity."
                    ),
                    ugandaContext = "Article 29(1)(c) of Uganda's 1995 Constitution protects freedom to practice any religion, seen respectfully across faith-founded Ugandan schools.",
                    workedExample = "Comparative Worship Matrix (S1 CRE/IRE Textbook):\n• Sacred Authority: CRE = Bible (OT + NT); IRE = Qur'an + Hadith/Sunnah; ATR = Oral proverbs, rituals & elders.\n• Weekly Congregation: CRE = Sunday (or Saturday SDA); IRE = Friday Jumu'ah; ATR = Seasonal harvest & clan ceremonies.\n• Shared Moral Fruit: Honesty, hospitality, and reverence."
                ),
                SummarySection(
                    heading = "Authentic Prayer, Moral Conduct & School Harmony",
                    overview = "Both Jesus (Matthew 6:5–15, Amos 5:21–24) and the Qur'an (2:177) insist that outward ritual without inward integrity, charity, and kindness is hollow.",
                    keyPoints = listOf(
                        "Private devotion builds personal self-discipline and humility; corporate worship unites believers across social class and ethnicity.",
                        "True worship transforms behavior: returning lost property, speaking truth, forgiving rivals, and sharing meals with needy peers.",
                        "School accommodation: timetable respect for Friday Jumu'ah prayers, Saturday Sabbath, and Sunday services prevents religious friction in Ugandan boarding schools.",
                        "Condemning hypocrisy: showing off long prayers while bullying juniors or cheating in exams contradicts both Biblical and Qur'anic teaching."
                    ),
                    ugandaContext = "School Scripture Unions, Catholic YCS clubs, and Uganda Muslim Students Association (UMSA) chapters unite to visit orphanages and clean town markets.",
                    workedExample = "Distinguishing Genuine Worship from Hypocrisy:\n• Hypocrisy (Matthew 6:5 / Qur'an 107:1–7): Praying loudly to win praise while ignoring an orphan or cheating a classmate.\n• Genuine Worship (James 1:27 / Qur'an 2:177): Humility before God paired with visiting the sick, honesty, and protecting orphans."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Salah & Wudu", "The five obligatory daily Islamic prayers preceded by ritual ablution (washing with clean water)."),
                KeyTerm("Bible (OT & NT)", "Christian sacred scripture uniting 39 Old Testament books and 27 New Testament books."),
                KeyTerm("Supreme Being (ATR)", "Single Creator acknowledged in Ugandan traditional beliefs (e.g., Katonda, Ruhanga, Rubanga, Akuj)."),
                KeyTerm("Hypocrisy", "Outward display of religious ritual while practicing dishonesty, cruelty, or pride toward others.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s1_t1_q1",
                    scenario = "At a mixed-faith boarding school in Jinja, a student prefect proposes scheduling compulsory compound slashing every Friday at 1:30 PM, sparking frustration among Muslim learners preparing for Jumu'ah prayers, while Seventh-day Adventist students earlier raised concerns about Saturday morning cleaning.",
                    question = "How should the school council resolve this timetabling conflict while upholding Uganda's constitutional and interfaith principles?",
                    options = listOf(
                        "Force all learners to work Friday afternoon regardless of worship schedules",
                        "Shift general manual work to a neutral weekday afternoon so Muslim (Friday Jumu'ah), SDA (Saturday Sabbath), and Sunday worshippers all observe worship peacefully",
                        "Disband every religious club on campus permanently",
                        "Exempt religious students from all compound duties altogether"
                    ),
                    correctIndex = 1,
                    explanation = "Neutral scheduling lets all learners fulfill shared school duties while respecting Article 29 freedom of conscience and worship."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q2",
                    scenario = "During a Senior 1 CRE/IRE seminar in Mbarara, a debater asserts that pre-colonial Ugandan societies possessed no awareness of a Supreme Creator or moral law until nineteenth-century missionaries and traders arrived.",
                    question = "Which concrete evidence from Uganda's African Traditional Heritage refutes that claim?",
                    options = listOf(
                        "Pre-colonial kingdoms lacked organized spoken languages",
                        "Indigenous communities worshipped one Supreme Creator (Katonda, Ruhanga, Rubanga, Akuj) above ancestors, expressed through thanksgiving, naming, and moral taboos",
                        "Only royal chiefs were permitted to pray or offer harvest thanks",
                        "Traditional societies imported European stone cathedrals before 1800"
                    ),
                    correctIndex = 1,
                    explanation = "African Traditional Religion recognized one Supreme Creator across Uganda's ethnic groups long before 1844."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q3",
                    scenario = "A Senior 1 learner consistently sits in the front row at chapel or mosque leading loud prayers, yet secretly steals classmates' mathematical sets and bullies younger boarders behind the dormitory.",
                    question = "Which combined teaching from Amos 5:21–24 and Surah Al-Ma'un (Qur'an 107) confronts this contradiction directly?",
                    options = listOf(
                        "Frequent ritual participation automatically cancels theft against peers",
                        "God rejects outward worship divorced from justice, truthfulness, and compassion toward vulnerable people (hypocrisy)",
                        "Moral honesty applies only to adult clergy and teachers",
                        "Singing hymns loudly outweighs daily conduct"
                    ),
                    correctIndex = 1,
                    explanation = "Both Amos 5 and Qur'an 107 warn that outward devotion without honesty and neighborly mercy is empty hypocrisy."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q4",
                    scenario = "Preparing for her first IRE revision quiz, Aisha reads the Holy Qur'an's command to establish Salah and give Zakat, then wonders which authoritative Islamic record details how Prophet Muhammad (PBUH) actually prayed and calculated charity.",
                    question = "Which primary Islamic source works alongside the Qur'an to clarify practical daily worship?",
                    options = listOf(
                        "The Book of Psalms",
                        "The Hadith and Sunnah (sayings and lived example of Prophet Muhammad PBUH)",
                        "Colonial District Ordinances",
                        "Only oral poetry without chain of narration"
                    ),
                    correctIndex = 1,
                    explanation = "While the Qur'an is Allah's revealed word, the Hadith/Sunnah preserves the Prophet's actions explaining exactly how rituals are performed."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q5",
                    scenario = "Before stepping onto the prayer mat for Dhuhr prayer in Mbale, Bilal washes his hands, mouth, nose, face, arms up to the elbows, wipes his head, and washes his feet with clean water while a classmate rushes straight onto the mat in muddy sports shoes.",
                    question = "What spiritual significance does Wudu carry before Salah compared with ordinary washing?",
                    options = listOf(
                        "Cooling body temperature after afternoon PE",
                        "Prescribed ritual purification (Taharah) symbolizing inner cleanliness, discipline, and humility before standing in prayer",
                        "Fulfilling annual Zakat al-Fitr obligations",
                        "Replacing the requirement to face Qiblah"
                    ),
                    correctIndex = 1,
                    explanation = "Wudu is mandatory ritual ablution signifying bodily and spiritual readiness to stand before Allah."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q6",
                    scenario = "During a weekend cultural festival in Gulu, two students argue whether an elder pouring a small sip of millet brew before harvest feasting constitutes 'worshipping demons' rather than acknowledging the Creator and ancestors.",
                    question = "Using NCDC ATR-Christian-Muslim comparative guidelines, how should a respectful learner interpret traditional libation and harvest thanksgiving?",
                    options = listOf(
                        "Condemn every ancestral cultural expression without listening",
                        "Recognize ATR's grateful memory of departed ancestors under the Supreme Creator while respectfully distinguishing personal Christian/Islamic faith commitments",
                        "Claim ATR banned all thanksgiving feasts",
                        "Assert all three faiths teach identical rituals in every detail"
                    ),
                    correctIndex = 1,
                    explanation = "Comparative religious study distinguishes ATR's ancestral mediation from Christian/Islamic monotheism while honoring shared values of gratitude and respect."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q7",
                    scenario = "On Sunday morning in Kabale, Christian students gather for Holy Communion while remembering Jesus' command in John 13:14–15, whereas later in the term Muslim peers prepare for Eid al-Adha recalling Prophet Ibrahim's obedience.",
                    question = "Which shared spiritual disposition links authentic Christian Communion/service and Islamic devotion?",
                    options = listOf(
                        "Self-centered competition over festival clothing",
                        "Humble obedience to God expressed through sacrificial love, service to neighbors, and sharing with the needy",
                        "Isolating believers from community welfare",
                        "Replacing moral character with holiday feasting"
                    ),
                    correctIndex = 1,
                    explanation = "True worship in both traditions unites heartfelt submission to God with humble service and generosity toward others."
                )
            )
        ),
        StudyTopic(
            id = "rel_s1_t2",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Creation, Environmental Stewardship & Human Dignity",
            competency = "Articulate religious teachings on creation and human dignity, and practice responsible environmental care.",
            textbookSource = "NCDC CRE & IRE Learner's Books 1 (Ch. 3–4); Genesis 1–2; Qur'an 2:30, 6:165, 30:41; Laudato Si & Green Faith Africa",
            summarySections = listOf(
                SummarySection(
                    heading = "Stewardship of Creation (Genesis 1–2 & Khalifah)",
                    overview = "Sacred scriptures teach that Earth belongs to God (Psalm 24:1), who entrusted humans as accountable caretakers (stewards / Khalifah), not destructive owners.",
                    keyPoints = listOf(
                        "CRE Creation Mandate (Genesis 1:26–28; 2:15): God created everything 'good', made humans in God's image (Imago Dei), and placed Adam in Eden 'to till it and keep/care for it'.",
                        "IRE Trusteeship (Qur'an 2:30; 7:31; 30:41): Allah appointed humankind as Khalifah (vicegerent/trustee), warned against waste (Israf) and corruption on land and sea (Fasad), while Hadith praises planting a tree as ongoing charity (Sadaqah Jariyah).",
                        "ATR Ecological Taboos: sacred totems (clan animals/plants like Lungfish/Ngabi/Nkima), sacred forests, and protected springs historically preserved biodiversity across Uganda.",
                        "Practical green stewardship: stopping plastic dumping in school drains, planting shade/fruit trees, conserving water taps, and defending wetlands."
                    ),
                    ugandaContext = "The Inter-Religious Council and Faith Communities in Uganda run tree-planting campaigns protecting Mabira Forest and Lake Victoria catchments.",
                    workedExample = "Scriptural Environmental Audit (UCE Scenario Response):\n• Issue: Plastic bottles clogging Kampala drainage channels and illegal charcoal burning.\n• CRE Principle: Genesis 2:15 (cultivate AND protect) + Psalm 24:1 (Earth is the Lord's).\n• IRE Principle: Qur'an 2:30 (Khalifah trusteeship) + Qur'an 7:31 (do not waste) + Hadith on planting trees.\n• Action: Campus waste sorting, compost pits, briquettes, and tree nursery."
                ),
                SummarySection(
                    heading = "Sanctity of Human Life, Imago Dei & Inclusion",
                    overview = "Because every human bears God's sacred imprint and life is an inviolable trust (Genesis 1:27; Qur'an 5:32, 17:70, 49:13), discrimination, bullying, and violence violate divine order.",
                    keyPoints = listOf(
                        "Qur'an 49:13 teaches nations and tribes were made so people know one another, and honor lies in righteousness (Taqwa), not tribe, wealth, or skin color; Galatians 3:28 affirms all are one without ethnic/class superiority.",
                        "Sanctity of Life (Exodus 20:13; Qur'an 5:32): saving one innocent life is like saving all humanity; murder, suicide, mob justice, and hazardous child abuse are grave sins.",
                        "Disability & Refugee Inclusion: Jesus healed and restored outcasts (Luke 17; Mark 10); Prophet Muhammad appointed Bilal ibn Rabah (a former enslaved African) as first Mu'adhin and honored marginalized elders.",
                        "Everyday school action: greeting classmates of every region kindly, sharing Braille/ramp access with learners with disabilities, and stopping tribal jokes or bullying."
                    ),
                    ugandaContext = "Faith-run inclusive schools such as St. Francis School for the Blind (Soroti) and refugee ministries in West Nile embody human dignity in action.",
                    workedExample = "Applying Human Dignity to Bullying:\n• Scenario: Senior 3 boys mock a S1 student with a limp and ethnic accent.\n• Moral Evaluation: Violates Imago Dei (Gen 1:27), Galatians 3:28, and Qur'an 49:11 ('let not one group ridicule another').\n• Action: Intervene peacefully, report bullying to teacher/patron, and befriend the victim."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Imago Dei", "Biblical doctrine (Genesis 1:27) that every human being is created in God's image and possesses equal worth."),
                KeyTerm("Khalifah", "Islamic teaching (Qur'an 2:30) appointing humans as Allah's accountable trustees/stewards of the Earth."),
                KeyTerm("Sadaqah Jariyah", "Ongoing charity in Islam—including planting trees or digging clean wells—whose blessing continues after death."),
                KeyTerm("Sanctity of Life", "Moral conviction that all human life is sacred and protected against murder, abuse, and neglect.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s1_t2_q1",
                    scenario = "During the February dry season in Lira District, several youths set uncontrolled bushfires along a community stream bank to flush out edible rats. Within hours the flames burn newly planted mango seedlings, scorch wetland reeds, and silt up the village drinking spring.",
                    question = "Which pair of Christian and Islamic stewardship teachings directly challenges this ecological destruction?",
                    options = listOf(
                        "Human authority permits reckless burning of natural vegetation",
                        "Genesis 2:15 (cultivating AND guarding Eden) and Qur'an 2:30 / 30:41 (Khalifah trusteeship forbidding corruption/fasad on land and water)",
                        "Creation scriptures concern only domestic livestock",
                        "Stewardship prohibits planting fruit trees near water"
                    ),
                    correctIndex = 1,
                    explanation = "Genesis 2:15 and Qur'an 2:30/30:41 appoint humans accountable caretakers—forbidding reckless degradation of ecosystems."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q2",
                    scenario = "In a Wakiso secondary school, older students mock a newly enrolled refugee girl from South Sudan for her accent during roll call and refuse to let a boy who uses elbow crutches sit at their front laboratory bench.",
                    question = "Which scriptural principles condemn both forms of exclusion and mandate equal welcome?",
                    options = listOf(
                        "Galatians 3:28 (oneness without ethnic/status barriers) and Qur'an 49:11–13 (forbidding mockery and judging honor solely by righteousness)",
                        "Laws restricting laboratory benches to senior students",
                        "Dietary separation rules in the Old Testament",
                        "Inter-clan grazing customs"
                    ),
                    correctIndex = 0,
                    explanation = "Galatians 3:28 and Surah Al-Hujurat (49:11–13) forbid ethnic/physical ridicule and affirm universal human dignity."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q3",
                    scenario = "To honor her late grandfather, a Senior 1 student joins her mosque and church Eco-Faith committee to plant 50 avocado and Markhamia trees along the eroded school compound perimeter and water them twice a week.",
                    question = "In Islamic teaching, why is planting useful shade and fruit trees praised as 'Sadaqah Jariyah'?",
                    options = listOf(
                        "Trees waive annual local government taxes for mosques",
                        "It acts as ongoing charity bringing continuous spiritual reward whenever people, birds, or animals eat fruit or shelter in its shade",
                        "Planting trees exempts Muslims from Friday Jumu'ah prayer",
                        "Only landowners are permitted to plant trees"
                    ),
                    correctIndex = 1,
                    explanation = "Prophetic Hadith teaches that whenever humans or wildlife benefit from a planted tree, the planter earns continuous reward (Sadaqah Jariyah)."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q4",
                    scenario = "During a debate on industrial pollution around Murchison Bay, a speaker quotes Genesis 1:28 ('subdue the earth and have dominion') to argue that textile factories have divine permission to dump untreated chemical dyes directly into Lake Victoria.",
                    question = "How does authentic biblical theology refute this distortion of 'dominion'?",
                    options = listOf(
                        "Freshwater lakes lie outside earthly creation",
                        "Biblical dominion reflects God's caring stewardship ('to till and keep/protect' in Genesis 2:15), holding humans accountable under Psalm 24:1",
                        "Industrial owners operate outside moral ethics",
                        "Aquatic creatures carry no value in Genesis 1"
                    ),
                    correctIndex = 1,
                    explanation = "Genesis 2:15 and Psalm 24:1 clarify that the Earth remains God's property entrusted to humans for nurturing care, never toxic exploitation."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q5",
                    scenario = "Across pre-colonial Buganda and Bunyoro, clan elders taught children never to kill or eat their clan totem (such as Ngabi/Bushbuck or Mamba/Lungfish) and strictly barred cutting firewood or grazing cattle inside sacred ancestral groves and springs.",
                    question = "What positive environmental function did these African Traditional totems and sacred-grove taboos fulfill?",
                    options = listOf(
                        "Accelerating local wildlife extinction",
                        "Indigenous biodiversity conservation that prevented over-hunting and protected fragile watersheds and breeding habitats",
                        "Clearing natural forests for colonial cash crops",
                        "Exporting wild species overseas"
                    ),
                    correctIndex = 1,
                    explanation = "Totemic prohibitions and sacred-grove taboos served as community-enforced conservation laws preserving Ugandan biodiversity."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q6",
                    scenario = "At a boarding school in Mbale, learners routinely discard half-eaten posho, leave courtyard water taps dripping overnight, and burn single-use plastic water bottles in open heaps behind the kitchen.",
                    question = "Which specific Qur'anic and Christian stewardship remedies should the school's Eco-Club propose?",
                    options = listOf(
                        "Ignore waste because municipal trucks exist",
                        "Cite Qur'an 7:31 (forbidding Israf/wastefulness) and Christian stewardship—fixing leaking taps, serving exact food portions, composting scraps, and sorting plastics",
                        "Dig a trench straight into the nearest swamp for plastics",
                        "Ban drinking water after sunset"
                    ),
                    correctIndex = 1,
                    explanation = "Qur'an 7:31 forbids wasteful excess (Israf), aligning with practical school stewardship of water, food, and waste sorting."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q7",
                    scenario = "After a motorcycle rider knocks down an unconscious pedestrian near a Jinja market, an angry crowd surrounds the fallen victim arguing over money instead of helping, while someone suggests mob justice against the rider.",
                    question = "Applying Exodus 20:13, Qur'an 5:32 ('saving one life is like saving all humanity'), and the Good Samaritan (Luke 10), what must witnesses prioritize first?",
                    options = listOf(
                        "Beat the rider before checking the injured pedestrian",
                        "Reject mob violence, call emergency medical transport, protect the injured person's life immediately, and hand traffic facts to police",
                        "Record videos to post online without assisting",
                        "Walk away because the victim is a stranger"
                    ),
                    correctIndex = 1,
                    explanation = "Sanctity of life (Qur'an 5:32; Exodus 20:13; Luke 10) demands urgent life-saving mercy and rejects unlawful mob violence."
                )
            )
        ),
        StudyTopic(
            id = "rel_s1_t3",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Christian & Islamic Values in Family and Peer Relationships",
            competency = "Apply moral values of honesty, filial respect, forgiveness, and healthy peer boundaries in family and school life.",
            textbookSource = "NCDC CRE & IRE Learner's Books 1 (Ch. 5–7); Exodus 20:12, Ephesians 6:1–4, Matthew 18:21–35; Qur'an 17:23–24, 31:14, 42:40",
            summarySections = listOf(
                SummarySection(
                    heading = "Filial Respect, Family Duties & Navigating Peer Pressure",
                    overview = "Scripture places honoring parents right alongside worshipping God, while warning adolescents to choose upright friends carefully.",
                    keyPoints = listOf(
                        "CRE Family Ethics: Fifth Commandment ('Honor your father and mother', Exodus 20:12; Ephesians 6:1–3) promises blessing; parents in turn must nurture patiently without harsh provocation (Ephesians 6:4); Jesus' parable of the Prodigal Son (Luke 15) shows parental forgiveness and responsibility.",
                        "IRE Family Ethics: Qur'an 17:23–24 commands worshiping Allah alone and showing kindness (Ihsan) to parents—never saying even 'Uff' (impatient sigh) when they grow old, and praying mercy for them; Luqman 31:13–19 guides youths toward humility, prayer, and polite voice.",
                        "Navigating Peer Pressure: Proverbs 13:20 ('Walk with the wise and become wise') & Hadith ('A person follows the religion/character of his close friend') warn against sneaking out, substance abuse, theft, or exam malpractice.",
                        "Assertive boundaries: refuse wrong firmly without insulting, propose safe alternatives, and consult matrons, patrons, or parents early."
                    ),
                    ugandaContext = "Ugandan family solidarity ('obuntu bulamu' / extended clan mentorship) complements school guidance counselors in protecting teens.",
                    workedExample = "4-Step Assertive Refusal Strategy (UCE Life-Skills):\n• Situation: Friends invite you after prep to climb the school fence for a night disco.\n• Step 1: State clear refusal ('No, I'm not climbing the fence').\n• Step 2: Give brief reason ('I value my safety and exam goals').\n• Step 3: Suggest safe alternative ('Let's revise past papers or play football tomorrow').\n• Step 4: Leave the risky group immediately."
                ),
                SummarySection(
                    heading = "Forgiveness, Conflict Resolution & Healthy Friendships",
                    overview = "In crowded boarding dormitories and classrooms, quarrels over property, rumors, or competition require mercy and dialogue rather than revenge.",
                    keyPoints = listOf(
                        "Jesus' teaching on forgiveness: Matthew 18:21–35 ('seventy-seven times' / Parable of the Unforgiving Servant) and Matthew 5:23–24 (reconcile with your brother before offering worship).",
                        "Islamic teaching on mercy: Qur'an 42:40 ('whoever pardons and makes reconciliation, their reward is with Allah') & Prophet Muhammad pardoning former enemies upon entering Makkah.",
                        "Healthy conflict steps: cool off before reacting, use 'I feel...' statements rather than insults, listen to the other side, apologize when wrong, and involve neutral peer mediators or wardens for serious disputes.",
                        "Qualities of true friends (Ruth & Naomi; Jonathan & David; Prophet Muhammad & Abu Bakr): loyalty in trouble, honest correction, academic encouragement, and respect for personal dignity."
                    ),
                    ugandaContext = "Peer-mediation clubs in Ugandan secondary schools resolve dormitory misunderstandings before they escalate into strikes or fights.",
                    workedExample = "Applying Matthew 18 & Qur'an 42:40 to Dormitory Conflict:\n• Problem: A roommate accidentally spills ink on your Biology notes and everyone urges you to tear his blanket in revenge.\n• Ethical Choice: Refuse revenge (which doubles harm); express disappointment calmly, accept his apology, and rewrite notes together—practicing forgiving mercy."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Filial Respect (Ihsan)", "Obedience, polite speech ('never say Uff', Qur'an 17:23), and practical care owed to parents and elders."),
                KeyTerm("Proverbs 13:20", "Wisdom principle warning that peer companions directly shape one's character and future."),
                KeyTerm("Forgiveness & Reconciliation", "Choosing to let go of vengeance (Matthew 18; Qur'an 42:40) and restore peaceful relationships."),
                KeyTerm("Assertive Boundaries", "Communicating 'No' calmly and firmly to risky peer pressure without aggression.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s1_t3_q1",
                    scenario = "Sixteen-year-old Samuel returns home from a boarding school in Wakiso and sits on the sofa scrolling videos. When his 74-year-old grandmother asks him gently to fetch a small jerrycan of drinking water from the kitchen, Samuel sighs impatiently, raises his voice, and complains that elders always interrupt young people's rest.",
                    question = "Which specific Christian and Islamic scriptural injunctions confront Samuel's impatience toward his grandmother?",
                    options = listOf(
                        "Exodus 20:12 (honoring parents/elders) and Qur'an 17:23–24 (forbidding even saying 'Uff'—an impatient sigh—and commanding gentle, respectful speech)",
                        "Zakat alms distribution and water baptism",
                        "Dietary fasting regulations during Lent and Ramadan",
                        "Parables concerning agricultural wages"
                    ),
                    correctIndex = 0,
                    explanation = "Both the Fifth Commandment (Exodus 20:12) and Surah Al-Isra (17:23–24) forbid even a disrespectful sigh toward parents and elders, demanding patient care."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q2",
                    scenario = "Ten minutes before an end-of-term Chemistry assessment in Lira, your closest friend slips a folded page of leaked marking-guide answers under your desk in the washroom corridor. He whispers, 'If you are truly loyal to our friendship, memorize these with me now so neither of us scores below average.'",
                    question = "Applying scriptural models of true friendship (David and Jonathan; Abu Bakr's truthfulness) and integrity, what is the wisest response?",
                    options = listOf(
                        "Copy half of the answers quietly so your friend feels supported without getting full marks",
                        "Decline firmly yet kindly, explain that authentic friendship protects mutual honesty and future competence, and urge turning the paper in",
                        "Sell copies of the leaked paper to classmates to raise club funds",
                        "Memorize the answers without telling anyone so friendship remains peaceful"
                    ),
                    correctIndex = 1,
                    explanation = "True biblical and Islamic friendship encourages moral uprightness and courage, never conspiring in academic deceit."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q3",
                    scenario = "Two Senior 1 girls in a Jinja dormitory stop speaking for three weeks after an unverified rumor circulates about a missing cardigan. Several peers pressure one of the girls to pour cold basin water onto her roommate's mattress during evening preps as payback.",
                    question = "Which constructive peace-building response fulfills Matthew 5:23–24 and Qur'an 49:10 ('believers are siblings, so make peace between them')?",
                    options = listOf(
                        "Pour water silently only on the pillow so damage stays small",
                        "Refuse retaliation, request a calm mediated meeting with a trusted peer mediator or dormitory matron, verify facts directly, and forgive",
                        "Spread an equally embarrassing counter-rumor in the dining hall",
                        "Refuse to speak until Senior 4 graduation"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture commands active, truthful reconciliation and forbids rumor-driven revenge that escalates hostility."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q4",
                    scenario = "In Surah Luqman (31:18–19), a wise father advises his teenage son on everyday manners while walking down crowded town streets and conversing with schoolmates, teachers, and market vendors.",
                    question = "Which specific personal character traits does Sage Luqman urge young people to cultivate?",
                    options = listOf(
                        "Boasting loudly about family wealth so peers respect them",
                        "Humility—refusing to turn one's cheek in pride, walking at a balanced modest pace, and lowering one's voice respectfully",
                        "Avoiding greeting neighbors who earn lower incomes",
                        "Debating elders aggressively in public"
                    ),
                    correctIndex = 1,
                    explanation = "Surah Luqman (31:18–19) teaches adolescent humility, restrained posture in public, and gentle, respectful speech."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q5",
                    scenario = "A Senior 1 boarder whose family farms upcountry feels isolated because he cannot afford expensive canteen snacks. Older boys invite him into a dormitory clique that sneaks out at night to steal from neighboring shops, promising him free sodas and protection if he keeps watch.",
                    question = "How should a school guidance patron counsel him using Proverbs 13:20 and Islamic companionship ethics?",
                    options = listOf(
                        "Join briefly only until Senior 2 when family harvests improve",
                        "Reject the clique early using assertive refusal—warning that companions shape character (Proverbs 13:20)—and join positive faith, study, or sports groups",
                        "Accept stolen snacks without going outside the fence himself",
                        "Drop out of boarding school immediately"
                    ),
                    correctIndex = 1,
                    explanation = "Proverbs 13:20 and Hadith warn that close companions mold moral habits; constructive peer clubs provide belonging without crime."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q6",
                    scenario = "When two Senior 1 brothers accidentally break a shared glass flask during evening revision in Mbarara, the older brother blames the younger one in front of their father, echoing how the Elder Brother in Luke 15 resented his returning sibling while refusing mercy.",
                    question = "Which combined lesson from the Parable of the Prodigal Son (Luke 15) and Qur'an 42:40 guides family restoration after mistakes?",
                    options = listOf(
                        "Parents must permanently disown children who make costly errors",
                        "Honest confession, humble accountability, and generous parental/sibling forgiveness heal broken household trust instead of self-righteous bitterness",
                        "Younger siblings should never be corrected",
                        "Hiding broken property avoids responsibility"
                    ),
                    correctIndex = 1,
                    explanation = "Luke 15 contrasts repentant humility and fatherly mercy with the elder brother's resentment, matching Qur'an 42:40 on pardoning and reconciliation."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q7",
                    scenario = "After school on Friday, peers corner Sarah outside the trading centre urging her to try flavored shisha and skip her family curfew, mocking her as 'childish' when she hesitates.",
                    question = "Using the 4-Step Assertive Refusal Strategy from NCDC CRE/IRE life-skills lessons, what is Sarah's strongest response?",
                    options = listOf(
                        "Insult her peers back loudly and start a physical push",
                        "State a clear 'No' calmly, give a brief personal reason (health and home trust), suggest a safe alternative or state her curfew, and walk away immediately",
                        "Pretend to agree and take one puff so mocking stops",
                        "Stay quiet and wait until nightfall"
                    ),
                    correctIndex = 1,
                    explanation = "Assertive boundaries protect personal dignity and safety without aggression or caving into risky peer pressure."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "rel_s2_t1",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Work, Leisure, Talents & Responsible Use of Wealth",
            competency = "Evaluate religious attitudes toward honest work, rest/leisure, developing talents, and avoiding greed or corruption.",
            textbookSource = "NCDC CRE & IRE Learner's Books 2 (Ch. 1–3); Matthew 25:14–30, 2 Thessalonians 3:10, Proverbs 6:6–11; Qur'an 62:10, 2:275, 9:60",
            summarySections = listOf(
                SummarySection(
                    heading = "Dignity of Work, Talents & Wholesome Leisure",
                    overview = "Work is a divine blessing—not a curse—ordained before the Fall (Genesis 2:15) and honored in Islam when Prophet Dawud made armor and Prophet Muhammad mended his clothes and traded honestly.",
                    keyPoints = listOf(
                        "Biblical Work Ethic: 2 Thessalonians 3:10 ('If anyone is unwilling to work, let him not eat'); Parable of the Talents (Matthew 25:14–30) condemns sloth and rewards diligent multiplication of abilities; Colossians 3:23 ('work heartily as for the Lord').",
                        "Islamic Work Ethic: Qur'an 62:10 commands dispersing after Jumu'ah prayer to 'seek the bounty of Allah'; Hadith states no food is better than what a person earns with their own hands; forbids exploitation, hoarding, and delaying wages ('Pay the laborer before his sweat dries' — Ibn Majah).",
                        "Wholesome Leisure vs Idleness/Abuse: Genesis 2:2–3 and Sabbath/Jumu'ah teach rest, family fellowship, sports, reading, and music—warning against sports betting, alcoholism, pornography, and gambling (Qur'an 5:90 forbids intoxicants and Maysir gambling).",
                        "Developing Vocational & Academic Talents: carpentry, tailoring, ICT, farming, art, and engineering all glorify God when pursued excellently."
                    ),
                    ugandaContext = "Youth betting kiosks and get-rich-quick fraud trap thousands of Ugandan teenagers; faith fellowships promote skilling, savings groups, and athletics.",
                    workedExample = "Talents & Wage Justice Analysis:\n• Worker side (Mat 25 & Hadith): Show punctuality, skill, and zero 'ghost hours' or sloppy shortcuts.\n• Employer side (James 5:4 & Ibn Majah): Pay full agreed salary on time without cheating casual helpers."
                ),
                SummarySection(
                    heading = "Wealth Stewardship, Zakat, Tithing & Rejecting Greed",
                    overview = "Scriptures warn against loving money greedily (1 Timothy 6:10; Qur'an 102 At-Takathur) while praising wealth earned honestly and shared to uplift the vulnerable.",
                    keyPoints = listOf(
                        "Christian Stewardship: Tithes (10% principle, Malachi 3:10), generous almsgiving (2 Corinthians 9:7 'cheerful giver'), and the Rich Fool (Luke 12:13–21) warning against hoarding wealth while spiritually bankrupt.",
                        "Islamic Financial Ethics: Zakat (2.5% obligatory annual levy above Nisab distributed to 8 categories in Qur'an 9:60 — poor, needy, debtors, etc.), voluntary Sadaqah, strict prohibition of Riba (usurious interest, Qur'an 2:275), fraud in weights/measures (Qur'an 83 Al-Mutaffifin), and bribery.",
                        "Rejecting Corruption & Exploitation: stealing school lab gear, tampering with weighing scales at village coffee stores, or embezzling bursary funds violates divine justice.",
                        "Personal Financial Wisdom: saving steadily, distinguishing needs from wants, avoiding predatory mobile loans."
                    ),
                    ugandaContext = "Uganda's House of Zakat and Church-of-Uganda/Caritas cooperatives channel tithing and Zakat into student scholarships and clean boreholes.",
                    workedExample = "Islamic Weights & Zakat Check:\n• Honest Trade (Qur'an 83:1–3): A coffee buyer in Masaka calibrates digital scales honestly rather than shaving 2 kg off every farmer's sack.\n• Zakat Calculation: If a trader holds qualifying net savings of UGX 10,000,000 for one lunar year (above Nisab), Zakat = 2.5% × 10,000,000 = UGX 250,000 to uplift the poor."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Parable of the Talents", "Matthew 25:14–30 teaching accountability to invest and multiply one's abilities rather than burying them in laziness."),
                KeyTerm("Zakat (2.5%)", "Obligatory Islamic annual purification charity (Qur'an 9:60) supporting the poor, needy, and debt-burdened."),
                KeyTerm("Riba & Maysir", "Islamic prohibitions on exploitative usury/interest (Riba) and gambling/betting (Maysir)."),
                KeyTerm("Surah Al-Mutaffifin", "Qur'an Chapter 83 condemning traders who cheat buyers using dishonest weights and measures.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s2_t1_q1",
                    scenario = "Eighteen-year-old Denis wins UGX 40,000 once at a neighborhood sports-betting shop and immediately drops out of afternoon vocational carpentry classes, borrowing lunch money from classmates to stake daily accumulators while sinking into debt.",
                    question = "Which specific Christian and Islamic economic teachings expose the moral and practical danger of Denis's habit?",
                    options = listOf(
                        "Gambling sharpens carpentry precision and patience",
                        "Proverbs 28:20 / 2 Thessalonians 3:10 (patient honest labor vs chasing hasty riches) and Qur'an 5:90 explicitly prohibiting Maysir (gambling/betting) alongside intoxicants",
                        "The Parable of the Talents encourages betting money",
                        "Zakat requires staking savings on sports"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture calls youth to disciplined productive skill (2 Thess 3:10) and Islam explicitly prohibits Maysir gambling (Qur'an 5:90) as destructive greed."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q2",
                    scenario = "A hardware merchant in Kampala withholds three months of wages from his teenage casual loader while purchasing a brand-new SUV, brushing off the worker's plea for school-fee arrears by saying 'wait until business improves.'",
                    question = "How do James 5:4 and Prophet Muhammad's labor Hadith directly evaluate the employer's conduct?",
                    options = listOf(
                        "Casual loaders have no moral claim to timely pay",
                        "Withholding earned wages cries out to God as grave oppression (James 5:4), and Islamic labor ethics command paying workers promptly 'before their sweat dries'",
                        "Employers may keep wages indefinitely as Zakat",
                        "Only government ministries must pay on time"
                    ),
                    correctIndex = 1,
                    explanation = "Both James 5:4 and Prophetic Hadith treat delayed or unpaid wages as serious economic injustice."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q3",
                    scenario = "A village maize-mill trader secretly loosens his digital weighing scale spring so every 100 kg sack brought by widows reads 91 kg when buying, then tightens the bolt back so the exact same sack reads 100 kg when selling to town wholesalers.",
                    question = "Which two sacred passages explicitly condemn this market fraud?",
                    options = listOf(
                        "Psalm 23 and Surah Al-Fatihah",
                        "Proverbs 11:1 ('dishonest scales are an abomination to the Lord') and Qur'an 83:1–3 (Surah Al-Mutaffifin pronouncing woe on defrauders in weights and measures)",
                        "Matthew 14 and Surah Al-Fil",
                        "Genesis 1 and Acts 1"
                    ),
                    correctIndex = 1,
                    explanation = "Proverbs 11:1 and Surah Al-Mutaffifin (83:1–3) strictly outlaw tampering with trade scales and measures."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q4",
                    scenario = "A devout Muslim businesswoman in Mbale audits her net qualifying business savings held for one full lunar year at UGX 24,000,000 (well above Nisab) and distributes 2.5% (UGX 600,000) to pay secondary tuition for orphaned girls.",
                    question = "Which obligatory religious duty is she fulfilling, and how does Qur'an 9:60 regulate its social purpose?",
                    options = listOf(
                        "Riba; enriching commercial lenders",
                        "Zakat; purifying wealth and circulating funds systematically to eight deserving categories including the poor, needy, and debt-burdened",
                        "Sawm; fasting during Ramadan",
                        "Maysir; speculative investment"
                    ),
                    correctIndex = 1,
                    explanation = "Paying 2.5% Zakat fulfills Islam's third pillar while channeling economic relief to vulnerable community members under Qur'an 9:60."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q5",
                    scenario = "A Senior 2 girl excels at tailoring, basket-weaving, and garment sketching, yet hides her work out of embarrassment because peers tease her that 'tailoring is for school dropouts, not smart students.'",
                    question = "Which teaching from Jesus' Parable of the Talents (Matthew 25:14–30) and prophetic handiwork examples challenges her peers' snobbery?",
                    options = listOf(
                        "Bury practical skills until old age",
                        "Every skill—artisanal, agricultural, creative, or academic—is entrusted by God to be cultivated diligently without fear; Prophet Dawud and Paul (tentmaking) honored skilled manual work",
                        "Only courtroom lawyers hold God-given talents",
                        "Vocational trades lack human dignity"
                    ),
                    correctIndex = 1,
                    explanation = "Burying gifts out of shame draws rebuke in Matthew 25; Paul's tentmaking and Prophet Dawud's metalwork show manual crafts carry high spiritual dignity."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q6",
                    scenario = "Strapped for pocket money, a boarding student borrows UGX 50,000 from an unlicensed mobile-phone loan shark charging 40% interest per week ('Riba'), forcing him to pawn his uniform and skip prep to pay soaring penalties.",
                    question = "How do Islamic prohibitions of Riba (Qur'an 2:275) and Biblical warnings against oppressive usury (Exodus 22:25; Proverbs 22:7) protect youth?",
                    options = listOf(
                        "They force students never to save in banks",
                        "They forbid predatory exploitative interest that traps the poor in debt bondage, encouraging transparent interest-free cooperatives, budgeting needs vs wants, and honest saving",
                        "They encourage borrowing more to pay old loans",
                        "They allow charging 40% weekly interest to classmates"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture forbids usurious exploitation of vulnerable borrowers and promotes disciplined saving, mutual aid, and fair finance."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q7",
                    scenario = "After intense UCE mock exams, Senior 4 students debate how to spend Sunday/weekend leisure: one group visits a noisy pub drinking waragi, while another plays inter-house volleyball, reads biographies, and visits an elderly neighbor.",
                    question = "Which principle distinguishes restorative, faith-aligned leisure from harmful leisure?",
                    options = listOf(
                        "Leisure means abandoning all moral boundaries",
                        "Wholesome leisure (modelled by Sabbath rest and prophetic recreation) refreshes mind, body, and fellowship safely without self-harm, addiction, or harming neighbors",
                        "Rest is sinful for hardworking students",
                        "Alcohol is required to relax after exams"
                    ),
                    correctIndex = 1,
                    explanation = "True leisure renews physical, social, and spiritual strength rather than breeding addiction, quarrels, or wasted health."
                )
            )
        ),
        StudyTopic(
            id = "rel_s2_t2",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Christian & Islamic Spread in Uganda & Faith Pioneers",
            competency = "Trace the arrival of Islam and Christianity in Uganda, honor the Uganda Martyrs' courage, and assess faith contributions to society.",
            textbookSource = "NCDC CRE & IRE Learner's Books 2 (Ch. 4–5); J.F. Faupel, African Holocaust; Abdu Kasozi, Spread of Islam in Uganda",
            summarySections = listOf(
                SummarySection(
                    heading = "Arrival of Islam (1844) & Christianity (1877–1879) in Uganda",
                    overview = "Buganda's royal court became the crossroads of East African faith transformation under Kabaka Ssuuna II, Kabaka Muteesa I, and Kabaka Mwanga II.",
                    keyPoints = listOf(
                        "Islam in Uganda (1844): introduced by Swahili/Arab trader Sheikh Ahmed bin Ibrahim at Kabaka Ssuuna II's palace; expanded under Kabaka Muteesa I (who observed Ramadan, built mosques, and used Kiswahili/Arabic script) until 1876 clashes over circumcision and royal authority saw ~70 young Muslim converts executed at Namugongo.",
                        "Later Islamic revival & education: Nuwa Mbogo organized displaced Baganda Muslims peacefully after 1893, and Prince Badru Kakungulu founded UMEA (1944) and Kibuli schools/mosque to advance secular + Islamic education.",
                        "Anglican CMS (30 June 1877): spurred by Henry Morton Stanley's 1875 Daily Telegraph letter, Lt. Shergold Smith and Rev. C.T. Wilson arrived, joined by Alexander Mackay (printing press, carpentry, Luganda scripture translation) and Apolo Kivebulaya (pioneer Ugandan evangelist to Tooro & eastern Congo).",
                        "Roman Catholic White Fathers (February 1879): Father Simeon Lourdel ('Mapeera') and Brother Amans arrived at Entebbe; later Mill Hill Fathers (1895), Verona/Comboni Fathers in northern Uganda (Gulu/Arua), and Mother Kevin (schools/Nsambya Hospital) expanded literacy and healthcare nationwide."
                    ),
                    ugandaContext = "Kibuli Hill, Namirembe Cathedral, Rubaga Cathedral, and Nsambya stand in Kampala as enduring monuments of Ugandan Christian and Islamic education and health.",
                    workedExample = "Timeline of Ugandan Faith Pioneers (1844–1944):\n• 1844: Sheikh Ahmed bin Ibrahim introduces Islam at Ssuuna II's court.\n• 1876: Muslim martyrs executed at Namugongo under Muteesa I.\n• 1877: CMS Anglicans (Wilson, Smith, Mackay) arrive.\n• 1879: Catholic White Fathers (Mapeera & Amans) arrive.\n• 1885–87: Christian Uganda Martyrs (Oct 1885 Bishop Hannington; Nov 1885 Balikuddembe; 3 June 1886 Namugongo).\n• 1944: Prince Badru Kakungulu forms UMEA uniting Muslim schools."
                ),
                SummarySection(
                    heading = "The Uganda Martyrs (1885–1887) & Faith Contributions",
                    overview = "Between 1885 and 1887, young Catholic and Anglican pages chose moral conscience and faithfulness over royal compromise—igniting rapid grassroots faith growth.",
                    keyPoints = listOf(
                        "Key Martyrs: Joseph Mukasa Balikuddembe (challenged Kabaka Mwanga II over killing Bishop James Hannington and exploiting pages, beheaded Nov 1885); St. Charles Lwanga, St. Kizito (youngest, ~14 years), Mathias Mulumba, Andrea Kaggwa, Noah Mawaggali, and 22 Catholic + 23 Anglican martyrs burned mainly at Namugongo on 3 June 1886.",
                        "Reasons for execution: political fear of foreign invasion after Hannington's eastern route, royal anger at pages refusing immoral royal demands, and pages prioritizing God's authority above absolute royal decrees.",
                        "Enduring Impact: rather than extinguishing Christianity, martyrdom inspired thousands across Buganda, Busoga, Ankole, Tooro, and northern Uganda to seek baptism and literacy ('Readers' / Abasomi); June 3rd is Uganda's national Martyrs' Day.",
                        "Societal Contributions of Faiths: pioneer literacy/books (Luganda Bible), modern schools (Mengo, Gayaza, Namilyango, Kisubi, Kibuli), hospitals (Mengo 1897, Nsambya, Rubaga, Kibuli, Lacor), and women's empowerment."
                    ),
                    ugandaContext = "Every June 3rd, millions walk in pilgrimage from Kenya, Tanzania, DRC, and all Ugandan districts to Namugongo Catholic and Anglican Shrines.",
                    workedExample = "Historical Moral Lesson of Joseph Balikuddembe & Kizito:\n• Why honored: Not seeking politics or violence, but refusing moral compromise, abuse of youth, and falsehood despite facing death.\n• Modern Application: Standing up against exam cheating, corruption, and peer immorality."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Sheikh Ahmed bin Ibrahim", "Arab/Swahili trader who first introduced Islam to Kabaka Ssuuna II's Buganda court in 1844."),
                KeyTerm("Mapeera (Simeon Lourdel)", "Pioneer White Fathers Catholic missionary who landed in Buganda alongside Brother Amans in February 1879."),
                KeyTerm("Uganda Martyrs (June 3, 1886)", "Young Anglican and Catholic converts executed for moral conscience at Namugongo and Mityana under Mwanga II."),
                KeyTerm("Prince Badru Kakungulu", "Leader who founded UMEA (1944) and donated Kibuli Hill to expand Muslim education in Uganda.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s2_t2_q1",
                    scenario = "A heritage curator preparing a permanent display on Kampala's historic hills (Kibuli, Namirembe, and Rubaga) must arrange the arrivals of the three pioneer world religious missions to Buganda in exact chronological sequence alongside their pioneering leaders.",
                    question = "Which chronological sequence and missionary attribution is historically exact?",
                    options = listOf(
                        "Catholic White Fathers (1879) → CMS Anglicans (1877) → Islam (1844)",
                        "Islam via Sheikh Ahmed bin Ibrahim under Kabaka Ssuuna II (1844) → CMS Anglicans Lt. Smith & Rev. Wilson under Muteesa I (1877) → Catholic White Fathers Mapeera & Brother Amans (1879)",
                        "CMS Anglicans (1844) → Islam (1877) → Mill Hill Fathers (1879)",
                        "Verona Fathers, CMS, and Islam all arrived together in 1895"
                    ),
                    correctIndex = 1,
                    explanation = "Islam arrived first at Ssuuna II's palace in 1844, followed by CMS Anglicans in June 1877 and White Fathers in February 1879."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q2",
                    scenario = "Visiting Namugongo on a school study trip, learners examine both the 1876 memorial honoring ~70 young Baganda Muslim converts executed under Kabaka Muteesa I and the Catholic/Anglican shrines honoring the 45+ Christian pages martyred in 1885–1887 under Kabaka Mwanga II.",
                    question = "What shared moral conviction unites the 1876 Muslim martyrs and the 1885–1887 Christian Uganda Martyrs?",
                    options = listOf(
                        "Both groups launched armed coups to seize Buganda's throne",
                        "Both stood firm on religious conscience, moral purity, and obedience to God above absolute royal coercion even when facing death",
                        "Kabaka Muteesa I invited White Fathers to burn Namugongo in 1844",
                        "Both events occurred after Uganda gained Independence in 1962"
                    ),
                    correctIndex = 1,
                    explanation = "Both the 1876 Muslim converts and 1885–87 Christian pages prioritized faithful conscience over royal pressure."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q3",
                    scenario = "In November 1885, royal head page Joseph Mukasa Balikuddembe courageously confronts Kabaka Mwanga II for ordering the execution of Bishop James Hannington in Busoga and shields younger royal pages from sexual and moral exploitation at court.",
                    question = "Which enduring leadership example from St. Joseph Mukasa Balikuddembe challenges modern Ugandan prefects and public officials?",
                    options = listOf(
                        "Silent flattery of powerful leaders committing abuse",
                        "Moral courage to speak truth to power respectfully and defend vulnerable subordinates regardless of personal cost",
                        "Abandoning younger learners when danger threatens",
                        "Destroying literacy books to please elders"
                    ),
                    correctIndex = 1,
                    explanation = "Balikuddembe combined loyal administrative service with unyielding prophetic integrity protecting younger youths."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q4",
                    scenario = "In 1944, Ugandan Muslim leaders worried their children lagged behind in Western science and English literacy because most secondary schools were run by Christian missions—prompting a respected Buganda prince on Kibuli Hill to donate land and mobilize funds for modern Muslim schools.",
                    question = "Who championed that educational movement, and which enduring association did he establish in 1944?",
                    options = listOf(
                        "Alexander Mackay; CMS Printing Association",
                        "Prince Badru Kakungulu; Uganda Muslim Education Association (UMEA), uniting Islamic values with modern secular education",
                        "Apolo Kivebulaya; East African Revival",
                        "Simeon Lourdel; Mill Hill Mission"
                    ),
                    correctIndex = 1,
                    explanation = "Prince Badru Kakungulu founded UMEA (1944) and donated Kibuli Hill to expand modern academic + Islamic schooling across Uganda."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q5",
                    scenario = "Beyond preaching at Mengo, Scottish missionary engineer Alexander Mackay operated a hand printing press at Natete producing Luganda alphabet charts and scriptures while training young Baganda in carpentry, masonry, and metalwork.",
                    question = "How did combining scripture translation with technical vocational training reshape Uganda's social development?",
                    options = listOf(
                        "It discouraged Baganda converts from reading in their mother tongue",
                        "It ignited the grassroots 'Abasomi' (Readers) literacy movement, preserved Luganda in print, and seeded Uganda's early printing, carpentry, and medical institutions",
                        "It closed Mengo Hospital permanently",
                        "It banned all girls from primary education"
                    ),
                    correctIndex = 1,
                    explanation = "Literacy primers, indigenous Bible translations, and vocational workshops empowered Ugandans intellectually and economically."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q6",
                    scenario = "Instead of remaining solely inside Buganda's capital, indigenous Muganda Anglican evangelist Canon Apolo Kivebulaya walked across western Uganda into Mboga (eastern DRC), enduring imprisonment and harsh terrain to plant churches and schools, while Mother Kevin and Verona/Comboni missionaries built hospitals in Nsambya and northern Uganda.",
                    question = "What does the ministry of Apolo Kivebulaya and pioneer women/northern missionaries prove about Uganda's religious heritage?",
                    options = listOf(
                        "Christianity and Islam remained permanently confined inside Kampala",
                        "Ugandans themselves became primary agents spreading literacy, healthcare (Mengo, Nsambya, Lacor), and faith courageously across East and Central Africa",
                        "Missionaries avoided opening girls' schools and hospitals",
                        "Northern Uganda received schools before Buganda in 1844"
                    ),
                    correctIndex = 1,
                    explanation = "Indigenous African evangelists like Kivebulaya and medical pioneers like Mother Kevin built nationwide schools and hospitals still serving Uganda today."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q7",
                    scenario = "Historians note that when Kabaka Mwanga II burned the pages at Namugongo on 3 June 1886, he expected fear to stamp out Christianity overnight—yet within ten years church attendance across Buganda, Busoga, Tooro, and Ankole multiplied dramatically.",
                    question = "Why did martyrdom fail to crush the fledgling Ugandan church?",
                    options = listOf(
                        "Pages bribed executioners to escape abroad",
                        "The peaceful joy, courage of young boys like Kizito, and refusal to hate executioners deeply moved onlookers—persuading thousands that their faith held authentic spiritual power",
                        "Colonial troops arrived in May 1886",
                        "Islam forced everyone to attend church"
                    ),
                    correctIndex = 1,
                    explanation = "Quiet faithfulness without bitterness in the face of death inspired mass curiosity and conversion across Uganda ('the blood of martyrs is seed')."
                )
            )
        ),
        StudyTopic(
            id = "rel_s2_t3",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Justice, Law, Order & Community Service",
            competency = "Compare religious concepts of justice and mercy with civic laws, and engage in selfless community service.",
            textbookSource = "NCDC CRE & IRE Learner's Books 2 (Ch. 6–8); Amos 5:11–24, Mark 10:42–45, Micah 6:8; Qur'an 4:135, 5:8, 16:90",
            summarySections = listOf(
                SummarySection(
                    heading = "Biblical, Qur'anic & Civic Justice vs Mob Violence",
                    overview = "Divine justice demands fair hearings, protection of the weak, and impartial truth—directly opposing mob justice, selective prosecution, and bribery.",
                    keyPoints = listOf(
                        "Old Testament Prophetic Justice: Amos 5:11–24 condemns trampling the poor and taking bribes at the gate, calling for 'justice to roll down like waters'; Micah 6:8 summarizes God's demand: 'act justly, love mercy, walk humbly'.",
                        "Islamic Justice (Adl): Qur'an 4:135 commands believers to stand firmly as witnesses for Allah even against themselves, parents, or kin, without bias toward rich or poor; Qur'an 5:8 warns never let hatred of a group tempt you into unfairness.",
                        "Why Mob Justice Violates Both Faith & Law: kills suspects before evidence is tested (violating Art. 28 fair hearing & Exodus 20:13 'Do not murder' / Qur'an 5:32), traumatizes children, and frequently burns innocent travelers.",
                        "Right civic response: arrest suspects peacefully using minimal necessary force, hand them over to Uganda Police / LC1, and testify truthfully in court."
                    ),
                    ugandaContext = "IRCU, Justice & Peace Commissions, and Uganda Police Community Policing teach parishes to hand suspected thieves to law courts instead of lynching.",
                    workedExample = "Responding to a Suspected Theft at a Trading Centre:\n• Wrongful Mob Reaction: Beating or burning the suspect with petrol → Murder, sin, zero proof.\n• Just Civic/Religious Action: Secure the suspect safely without torture, call LC1/Police, preserve stolen evidence, and appear as an honest witness."
                ),
                SummarySection(
                    heading = "Servant Leadership & Active Community Service",
                    overview = "Jesus' washing of disciples' feet (John 13; Mark 10:45) and Prophet Muhammad's Hadith ('The leader of a people is their servant') redefine authority as humble service.",
                    keyPoints = listOf(
                        "Secular domination vs Servant Leadership: domineering leaders bully, hoard allowances, and rule by fear; servant leaders listen, share burdens, inspect dormitories kindly, and stay accountable.",
                        "Compassion in Action (Matthew 25:35–40; Hadith on removing harmful obstacles from the road): feeding hungry classmates, tutoring struggling S1 learners, clearing community wells, and donating blood.",
                        "Preventing abuse of student leadership: prefects must never beat juniors (corporal abuse), confiscate personal food selfishly, or shield friends from discipline.",
                        "Civic solidarity: faith clubs cleaning health centres, planting hospital shade trees, and comforting vulnerable elderly citizens."
                    ),
                    ugandaContext = "Caritas Uganda, Uganda Red Cross school links, and Islamic Relief partner with student clubs in blood donation and community hygiene drives.",
                    workedExample = "Evaluating Prefect Conduct (UCE Scenario):\n• Prefect A demands money from S1 newcomers to grant dormitory bed space → Corrupt abuse of trust (Amanah).\n• Prefect B helps newcomers settle bags, enforces quiet prep fairly without favouritism, and reports bullying → Authentic Servant Leadership."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Micah 6:8", "Biblical summary of ethical living: 'To act justly and to love mercy and to walk humbly with your God.'"),
                KeyTerm("Adl (Qur'an 4:135)", "Uncompromising Islamic standard of impartial justice even against one's own relatives or friends."),
                KeyTerm("Mob Justice", "Unlawful street violence punishing suspects without trial, violating both divine sanctity of life and Art. 28 fair hearing."),
                KeyTerm("Servant Leadership", "Authority exercised through humility, fairness, and practical service to community welfare (Mark 10:45).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s2_t3_q1",
                    scenario = "At a crowded taxi park in Masaka, an angry mob traps a teenager accused of snatching a handbag, strips his shirt, and begins piling dry grass and old tyres with petrol to burn him alive before police arrive.",
                    question = "Which combined religious commandments and Ugandan constitutional safeguards demand stopping the mob immediately?",
                    options = listOf(
                        "Street mob justice saves court resources cleanly",
                        "Sanctity of life (Exodus 20:13 / Qur'an 5:32 condemning unlawful killing) and Article 28/44 constitutional right to presumption of innocence and a fair court trial—restraining safely until Uganda Police take custody",
                        "Amos 5 encourages crowds to punish thieves directly",
                        "Petty phone theft cancels human rights"
                    ),
                    correctIndex = 1,
                    explanation = "Mob lynching murders unproven suspects, frequently kills innocent victims, and violates both divine sanctity of life and constitutional due process."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q2",
                    scenario = "During a secondary school disciplinary committee hearing, the Head Prefect's younger cousin is caught breaking the exact same dining-hall rule for which another Senior 2 boy was suspended last week. The Head Prefect quietly asks the patron to omit his cousin's name from the report.",
                    question = "Which specific Qur'anic and Biblical standards does shielding his cousin violate?",
                    options = listOf(
                        "Sabbath rest rules",
                        "Qur'an 4:135 ('stand firmly for justice as witnesses for Allah even against yourselves or close kin') and Micah 6:8 / Exodus 23:2–3 impartial justice without partiality",
                        "Genesis 1 ecological stewardship",
                        "Rules on voluntary charity"
                    ),
                    correctIndex = 1,
                    explanation = "Surah An-Nisa 4:135 and Biblical law forbid bending justice to protect relatives, wealthy patrons, or close friends."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q3",
                    scenario = "Newly inducted prefects in Gulu debate leadership style: one urges forcing Senior 1 newcomers to do midnight frog-jumps to command fear, whereas another proposes orientation buddies, fair dormitory rules, and leading compound clean-ups side by side.",
                    question = "Whose model aligns with Jesus washing disciples' feet (John 13 / Mark 10:42–45) and the Islamic Hadith 'the leader of a people is their servant'?",
                    options = listOf(
                        "Midnight frog-jumps to instill terror",
                        "Orientation buddies, transparent rules, and shared service exemplifying Servant Leadership",
                        "Confiscating junior learners' pocket sugar",
                        "Refusing to meet younger students"
                    ),
                    correctIndex = 1,
                    explanation = "Servant leadership builds trust through humble example, fairness, and protection of juniors rather than bullying."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q4",
                    scenario = "In a parish where wealthy landlords fill front pews and mosque rows weekly while paying farm casuals starvation wages and bribing local clerks to grab widows' boundary land, a Religious Education teacher reads Amos 5:11–24 aloud.",
                    question = "What uncompromising prophetic indictment from Amos confronts this community?",
                    options = listOf(
                        "Louder choirs erase social exploitation",
                        "God rejects outward songs and feasts from oppressors unless genuine justice rolls down like waters and fair wages reach the poor",
                        "Widows have no legal claim to land",
                        "Charity replaces honest wages"
                    ),
                    correctIndex = 1,
                    explanation = "Prophet Amos denounced empty ritualism paired with economic exploitation and bribed court gates."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q5",
                    scenario = "A school Scripture Union and UMSA service team has one Saturday afternoon free and wants to apply Matthew 25:35–40 and the Islamic Hadith on removing harmful obstacles from the road in their neighboring trading centre.",
                    question = "Which practical project genuinely fulfills selfless community service?",
                    options = listOf(
                        "Hosting a private soda party exclusively for club executives",
                        "Clearing choked drainage around the shared borehole, slashing compound grass for an elderly disabled widow, and collecting spare textbooks for needy pupils",
                        "Posting angry complaints online about village youth",
                        "Charging neighbors to attend school choir practice"
                    ),
                    correctIndex = 1,
                    explanation = "Hands-on relief for vulnerable elders and shared sanitation directly expresses Matthew 25 compassion and Islamic Sadaqah service."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q6",
                    scenario = "After witnessing a boda-boda rider knock down a schoolchild and speed away, two bystanders memorize the motorcycle registration plate, yet hesitate to give a witness statement to traffic police out of fear of 'wasting time in court.'",
                    question = "Why do both civic duty and religious justice (Qur'an 2:283; Proverbs 24:24–25) call witnesses to testify truthfully?",
                    options = listOf(
                        "Concealing witness truth protects reckless riders from fines",
                        "Withholding truthful testimony obstructs justice for the injured victim; honest witness safeguards community roads and upholds moral truth",
                        "Only police officers may witness road accidents",
                        "Courts ignore civilian eyewitness evidence"
                    ),
                    correctIndex = 1,
                    explanation = "Qur'an 2:283 ('do not conceal testimony') and Biblical justice affirm that honest witnesses protect victims and deter reckless harm."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q7",
                    scenario = "During a debate on school discipline, a prefect argues that expelling a first-time petty rule-breaker permanently without counseling is the only 'just' response, citing strict punishment.",
                    question = "How does Micah 6:8 ('act justly AND love mercy') balance accountability with restorative justice in schools?",
                    options = listOf(
                        "Mercy means never holding anyone accountable for theft",
                        "Hold wrongdoers fairly accountable for harm (restitution/community work) while mentoring and restoring repentant students back into honest belonging rather than destroying their future",
                        "Punish classmates harshly based on tribe",
                        "Ignore repeated bullying completely"
                    ),
                    correctIndex = 1,
                    explanation = "Restorative justice pairs clear consequences and repair of harm with mercy and guidance so young people reform and grow."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "rel_s3_t1",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Christian & Islamic Marriage, Family Life & Parenting",
            competency = "Evaluate religious foundations of marriage, responsible courtship, fidelity, and peaceful resolution of family challenges.",
            textbookSource = "NCDC CRE & IRE Learner's Books 3 (Ch. 1–3); Genesis 2:24, Mark 10:6–9, Ephesians 5:21–33; Qur'an 30:21, 4:4, 4:19; Constitution Art. 31",
            summarySections = listOf(
                SummarySection(
                    heading = "Sacred Purpose of Marriage, Courtship & Ugandan Marriage Laws",
                    overview = "Christianity views marriage as a lifelong covenant/sacrament (Genesis 2:24; Mark 10:9), while Islam establishes Nikah as a solemn sacred contract ('Mithaqan Ghaliza', Qur'an 4:21) fostering tranquility, love, and mercy (Qur'an 30:21).",
                    keyPoints = listOf(
                        "Responsible Courtship & Readiness: age 18+ minimum (Constitution Art. 31), emotional maturity, free unforced consent of both partners (never forced or child marriage!), compatibility in faith/values, pre-marital HIV/sickle-cell health screening, and parental blessing.",
                        "Ugandan Legal Marriage Forms (registered via URSB / religious bodies): Church/Christian Marriage (monogamous), Islamic Nikah (validates Mahr gift to the bride, guardian/Wali, two witnesses, allows strictly conditional polygyny up to 4 ONLY if complete justice is maintained — Qur'an 4:3/129), Civil Marriage (Chief Administrative Officer/URSB), and Customary Marriage.",
                        "Ethical meaning of Bridewealth / Kuhingira / Mahr: traditional African gifts thank the bride's family for nurturing her, while Islamic Mahr belongs exclusively to the bride for honor and security—neither ever makes a spouse bought property!",
                        "Condemning Child Marriage & Elopement: early marriage destroys girls' education, risks maternal fistula, and violates children's statutory rights."
                    ),
                    ugandaContext = "Uganda's Constitutional Court (Mifumi case) ruled that demanding refund of bridewealth upon divorce is unconstitutional because marriage is not a commercial sale.",
                    workedExample = "Christian vs Islamic Marriage Pillars (S3 Essay Comparison):\n• Shared Core: Free mutual consent, divine witness, companionship (Gen 2:18 / Qur'an 30:21), lifelong commitment, parental care.\n• Key Distinction: Christianity teaches strict monogamy (Mark 10:8–9) with no dowry requirement; Islam requires Mahr paid directly to the bride and permits conditional polygyny solely under strict equity (Qur'an 4:3)."
                ),
                SummarySection(
                    heading = "Marital Fidelity, Responsible Parenting & Domestic Peace",
                    overview = "Sustaining a joyful Ugandan home requires faithfulness, mutual respect (Ephesians 5:21 'submit to one another'), transparent budgeting, and zero domestic violence.",
                    keyPoints = listOf(
                        "Fidelity & Respect: Seventh Commandment ('Do not commit adultery', Exodus 20:14) & Qur'an 17:32 ('Do not come near adultery') guard trust, emotional safety, and STI-free homes.",
                        "Gentle Partnership: Qur'an 4:19 commands husbands to 'live with wives in kindness and equity'; Ephesians 5:25 calls husbands to love sacrificially as Christ loved the Church—condemning wife-beating, emotional cruelty, and financial neglect.",
                        "Responsible Parenting: balancing provision (school fees, nutrition, shelter), moral/faith formation (Proverbs 22:6), listening warmly to teens, and avoiding harsh abusive beatings.",
                        "Resolving marital strain constructively: direct private dialogue, involving elders/religious counselors early (Qur'an 4:35 mediation), rather than public shaming or violence."
                    ),
                    ugandaContext = "Faith marriage-preparation classes (Pre-Cana / Muslim pre-Nikah workshops) lower domestic conflict by teaching financial transparency and anger control.",
                    workedExample = "Addressing Domestic Tension Ethically:\n• Conflict: Husband hides salary from wife while quarreling over children's school fees.\n• Religious Remedy: Mutual consultation (Shura in family) + Ephesians 5:21 mutual accountability + counselor mediation → joint transparent household budget prioritizing school fees."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Nikah & Mahr", "Solemn Islamic marriage covenant (Qur'an 4:21) requiring consent, witnesses, and obligatory Mahr gift owned solely by the bride."),
                KeyTerm("Qur'an 30:21", "Verse teaching that Allah created spouses so humans find tranquility (Sakinah), affection (Mawaddah), and mercy (Rahmah)."),
                KeyTerm("Mark 10:8–9", "Jesus' teaching affirming monogamous lifelong marriage ('the two become one flesh; what God joined let no one separate')."),
                KeyTerm("Article 31 (1995 Const.)", "Ugandan constitutional guarantee setting 18 years as minimum marriage age with free consent and equal rights in marriage.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s3_t1_q1",
                    scenario = "In a rural sub-county of Pallisa, a father withdraws his 15-year-old Senior 2 daughter from school after receiving eight cattle from a 38-year-old trader, insisting that traditional puberty rites permit immediate marriage regardless of her tears.",
                    question = "Which combined Ugandan constitutional provisions and Christian/Islamic moral teachings empower community leaders to halt this union?",
                    options = listOf(
                        "Eight head of cattle automatically validate customary marriage under age 16",
                        "Article 31 of Uganda's 1995 Constitution (minimum age 18 and free consent of both adults) alongside Christian protection of children's flourishing and Islamic marriage law invalidating coerced Nikah without genuine mature consent",
                        "Girls only need secondary schooling if fathers cannot pay bridewealth",
                        "Customary elders hold sole authority to override statutory age limits"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Constitution (Art. 31) sets marriage age at 18 with free consent, while Christian and Islamic ethics condemn forced child marriage and protect education and health."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q2",
                    scenario = "Three years after a celebratory Kuhingira in Mbarara, a financial quarrel turns abusive and the husband tells his wife: 'I delivered ten Ankole cattle to your father's kraal—you are my bought property and must endure beatings quietly!'",
                    question = "How do Ugandan constitutional jurisprudence and Biblical/Qur'anic marital ethics directly refute this dangerous distortion?",
                    options = listOf(
                        "Traditional bridewealth grants a husband unlimited ownership over his wife's body",
                        "Ephesians 5:25 (husbands must love sacrificially, never batter) and Qur'an 4:19 ('live with wives in kindness'), reinforced by Uganda's Constitutional Court (Mifumi ruling) affirming bridewealth is a token of gratitude—never human purchase or license for domestic violence",
                        "Only civil marriages registered at URSB prohibit physical battery",
                        "Refunding bridewealth solves domestic cruelty while keeping marriage valid"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture mandates tender sacrificial partnership, and Ugandan law affirms marriage gifts honor family bonds rather than buying human rights or excusing abuse."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q3",
                    scenario = "Moments before officiating a Nikah ceremony in Iganga, the Sheikh invites the bride into a side room with two witnesses to confirm nobody pressured her into the marriage, and verifies the written contract transfers Mahr directly into her personal account rather than her uncle's.",
                    question = "Why are these two procedural safeguards non-negotiable in authentic Islamic family ethics?",
                    options = listOf(
                        "Because uncles hold Islamic legal ownership over every bride's Mahr",
                        "Because free, uncoerced consent of the bride validates the sacred Mithaqan Ghaliza covenant (Qur'an 4:21) and Qur'an 4:4 grants Mahr exclusively to the bride as personal dignity and security",
                        "To delay wedding celebrations unnecessarily",
                        "To replace the requirement of two adult witnesses"
                    ),
                    correctIndex = 1,
                    explanation = "Islamic jurisprudence requires unforced consent and safeguards Mahr strictly as the wife's rightful property under Surah An-Nisa 4:4."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q4",
                    scenario = "Before fixing their wedding date in Kampala, engaged graduates Daniel and Aisha visit Mulago together for voluntary HIV, Hepatitis B, and sickle-cell trait carrier screening, and attend six weeks of pre-marital counseling covering budgeting, in-law boundaries, and parenting.",
                    question = "Which enduring foundations of responsible courtship and Christian/Islamic marriage does their preparation model?",
                    options = listOf(
                        "Suspicion showing weak spiritual faith in divine protection",
                        "Transparent stewardship—protecting partner and future children's genetic/physical health while building honest financial and conflict-resolution communication before lifelong vows",
                        "Replacing religious vows with hospital laboratory certificates",
                        "Violating traditional African courtship privacy"
                    ),
                    correctIndex = 1,
                    explanation = "Medical honesty and structured counseling replace blind infatuation with informed commitment, truthfulness, and care for future children."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q5",
                    scenario = "Whenever recurring misunderstandings arise between Peter and Sarah over supporting aging parents and household savings, Sarah's elders recommend inviting one wise, calm mentor from Peter's clan and one from Sarah's clan (or their parish counselor) early rather than trading insults on social media.",
                    question = "Which specific scriptural conflict-resolution model does this early family mediation reflect?",
                    options = listOf(
                        "Immediate unilateral divorce at the first disagreement",
                        "Qur'an 4:35 (appointing one arbitrator from his family and one from hers to seek reconciliation) alongside Matthew 18:15–16 calm, confidential step-by-step mediation",
                        "Publicly shaming the spouse before neighbors to force obedience",
                        "Abandoning joint household responsibilities silently"
                    ),
                    correctIndex = 1,
                    explanation = "Surah An-Nisa 4:35 and Matthew 18 emphasize private, respectful mediation with trusted neutral elders before bitterness hardens."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q6",
                    scenario = "During a debate on polygyny vs monogamy in Uganda, a S3 student claims: 'Islam encourages Muslim men to marry four wives freely without any conditions or financial obligations.'",
                    question = "How does accurate Islamic teaching from Surah An-Nisa (Qur'an 4:3 and 4:129) correct this common misconception?",
                    options = listOf(
                        "Islam compels every Muslim man to marry four wives immediately",
                        "Islam restricted unlimited pre-Islamic polygyny to at most four AND strictly conditioned it upon complete justice in housing, provision, and care—explicitly advising monogamy ('one only') if a man fears he cannot be completely fair",
                        "Christian Mark 10:8–9 permits polygyny under customary rules",
                        "Husbands owe wives equal housing only during Ramadan"
                    ),
                    correctIndex = 1,
                    explanation = "Qur'an 4:3 permits conditional polygyny solely with strict material and time equity—warning 'if you fear you will not be just, then marry only one'."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q7",
                    scenario = "A hardworking father in Wakiso pays all school fees on time yet never speaks gently to his teenage sons, insults them publicly when they miss a math sum, and ignores his daughters' study needs while spoiling his favorite child.",
                    question = "Which Biblical and Islamic parenting instructions expose the flaws in his parenting style?",
                    options = listOf(
                        "Paying school fees alone fulfills every parental spiritual duty",
                        "Ephesians 6:4 ('fathers, do not provoke your children to anger, bring them up in loving discipline') and Hadith commanding strict fairness among all children plus prophetic tenderness toward daughters",
                        "Proverbs 22:6 encourages harsh public humiliation",
                        "Parents owe moral guidance only to eldest sons"
                    ),
                    correctIndex = 1,
                    explanation = "Balanced parenting pairs provision with patience, impartial love across boys and girls, and gentle moral mentorship."
                )
            )
        ),
        StudyTopic(
            id = "rel_s3_t2",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Human Sexuality, Health, HIV/AIDS & Substance Abuse",
            competency = "Make informed moral decisions regarding adolescent sexuality, HIV/AIDS compassion and prevention, and avoiding drug/alcohol abuse.",
            textbookSource = "NCDC CRE & IRE Learner's Books 3 (Ch. 4–5); 1 Corinthians 6:18–20, John 9:1–3, Galatians 6:2; Qur'an 17:32, 5:90–91",
            summarySections = listOf(
                SummarySection(
                    heading = "Adolescent Sexuality, Body Dignity & Zero HIV Stigma",
                    overview = "Faith views human sexuality as a good God-given gift reserved for committed marriage (Hebrews 13:4; Qur'an 17:32), while calling believers to unconditional compassion—not stigma—toward people living with HIV.",
                    keyPoints = listOf(
                        "1 Corinthians 6:19–20 teaches the human body is a sacred temple of the Holy Spirit; Qur'an 17:32 ('Do not even approach Zina') sets preventative boundaries guarding teens from exploitation, teenage pregnancy, school dropout, and STIs.",
                        "Resisting 'Sugar Daddy/Mummy' transactional abuse: rejecting gifts conditioned on sexual favors and reporting adult grooming via Sauti 116 or school counselors.",
                        "Theology vs HIV Stigma (John 9:1–3): just as Jesus rejected blaming blindness on sin, HIV is a viral infection—NOT divine punishment. Faith hospitals (Mildmay, Mengo, Nsambya, Kibuli, Lacor) pioneer free ART care and prevention of mother-to-child transmission (EMTCT).",
                        "Living positively on Antiretroviral Therapy (ART): daily ART suppresses viral load to undetectable levels (U=U), restoring immunity for normal study, marriage, and career."
                    ),
                    ugandaContext = "Uganda's faith leaders joined TASO and Ministry of Health to replace fear and shame with compassionate HIV counseling, testing, and ART adherence.",
                    workedExample = "Responding to HIV Stigma in School:\n• Situation: Classmates refuse to sit near or share desks with a student rumored to take daily ART pills.\n• Scientific + Faith Truth: HIV NEVER spreads through sitting together, handshakes, or sharing air; John 9 & Gal 6:2 call us to bear burdens in love, never cruel exclusion."
                ),
                SummarySection(
                    heading = "Rejecting Alcohol, Tobacco, Kuber, Shisha & Narcotics",
                    overview = "Protecting the God-given mind and body requires rejecting addictive depressants, stimulants, and peer-pressured substances.",
                    keyPoints = listOf(
                        "Scriptural Prohibition: Qur'an 5:90–91 explicitly bans Khamr (all intoxicants that cloud reason), warning they spark enmity and distract from prayer; Ephesians 5:18, Proverbs 20:1, and Proverbs 23:29–35 warn that alcohol/wine deceives, harms judgment, and brings sorrow.",
                        "Emerging Youth Risks in Uganda: flavored shisha pipes, smokeless tobacco/kuber sachets, cheap sachet waragi/gin, marijuana (njaga), and khat (mairungi)—all damaging lungs, liver, mental focus, and school discipline.",
                        "Healthy Coping Mechanisms for Exam Stress & Trauma: exercise, prayer/dhikr, talking openly to counselors/chaplains/imams, steady study timetables, and positive peer clubs.",
                        "Rehabilitation Compassion: support addicted peers to access medical detox and mentorship rather than abandoning them."
                    ),
                    ugandaContext = "School anti-narcotics clubs educate students that 'harmless-looking' flavored shisha carries heavy carbon monoxide and nicotine addiction.",
                    workedExample = "Fact-Checking Peer Substance Myths:\n• Myth: 'Shisha has fruit flavor, so it cleans the lungs.'\n• Fact: One shisha session inhales smoke equivalent to dozens of cigarettes; paired with Ephesians 5:18 / Qur'an 2:195 ('do not throw yourselves into destruction'), guarding lungs and mind is both medical and spiritual wisdom."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1 Corinthians 6:19", "Biblical teaching that the human body is the sacred temple of God, demanding sexual integrity and health care."),
                KeyTerm("Khamr (Qur'an 5:90)", "All alcoholic drinks and mind-clouding intoxicants prohibited in Islam to protect intellect, faith, and social peace."),
                KeyTerm("HIV Stigma", "Harmful prejudice and exclusion against people living with HIV—condemned by both science and compassionate faith."),
                KeyTerm("ART Adherence", "Taking prescribed Antiretroviral medicines daily as directed to suppress HIV and maintain full health.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s3_t2_q1",
                    scenario = "Sixteen-year-old Grace learns she acquired HIV perinatally after noticing daily clinic visits; terrified that dormitory roommates will mock her if they spot her pill bottle, she hides her ART medicine under her mattress and skips doses for two weeks.",
                    question = "How should a compassionate Christian or Muslim peer mentor and school nurse support Grace?",
                    options = listOf(
                        "Advise her to rely solely on fasting and prayer while throwing away ART tablets",
                        "Reassure her from John 9:1–3 that HIV is a medical condition—never a moral curse—urge uninterrupted daily ART adherence to suppress viral load, and arrange confidential nurse storage",
                        "Reveal her HIV status at morning assembly to normalize it publicly",
                        "Encourage her to transfer out of boarding school quietly"
                    ),
                    correctIndex = 1,
                    explanation = "Combating false guilt (John 9:3) with confidential compassionate care and strict ART adherence preserves full health and schooling."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q2",
                    scenario = "At an end-of-term gathering near Mukono, older youths pass around pineapple-flavored shisha hoses and cheap plastic-packaged gin, insisting: 'Scripture only condemns passing out drunk—one sweet shisha puff just relaxes exam nerves.'",
                    question = "Which combined scriptural and medical facts expose the deception in their claim?",
                    options = listOf(
                        "Fruit flavoring neutralizes nicotine and carbon monoxide inside shisha water",
                        "Proverbs 23:29–35, Ephesians 5:18, and Qur'an 2:195 / 5:90 forbid self-harm and Khamr intoxicants clouding reason, while medical science shows one shisha session delivers heavy carbon monoxide, carcinogens, and addictive nicotine",
                        "Religious prohibitions apply exclusively to adults over age 30",
                        "Alcohol sharpens short-term memory retention during UCE revision"
                    ),
                    correctIndex = 1,
                    explanation = "Shisha smoke is toxic and addictive, and intoxicants impair self-control—contradicting bodily stewardship (1 Cor 6:19) and Islamic prohibition of Khamr."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q3",
                    scenario = "An affluent businessman frequently parks outside a secondary school gate offering free evening lifts, expensive smartphones, and pocket money to Senior 3 girls in exchange for 'private weekend visits' at a roadside lodge.",
                    question = "Which moral and statutory child-protection response properly defends the learners?",
                    options = listOf(
                        "Accepting gifts quietly while promising only to text him during holidays",
                        "Firmly refusing transactional grooming ('flee sexual immorality' 1 Cor 6:18 / Qur'an 17:32 banning even approaching Zina) and reporting the adult predator promptly to school administrators, Police CFPU, or Sauti 116",
                        "Blaming the targeted girls for walking near the school gate",
                        "Keeping quiet unless he threatens exam grades"
                    ),
                    correctIndex = 1,
                    explanation = "Adult sexual grooming of minors is statutory defilement in Uganda and violates sacred sexual boundaries guarding youth dignity."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q4",
                    scenario = "Ten days before UCE mock examinations, a Senior 4 candidate struggles with insomnia and trembling anxiety; a friend offers rolled marijuana ('njaga') behind the latrines claiming it 'calms nerves and unlocks genius recall.'",
                    question = "Which healthy, faith-grounded coping plan actually protects brain recall and peace of mind?",
                    options = listOf(
                        "Smoking small cannabis doses solely before Science papers",
                        "Replacing panic with paced 45-minute study blocks, brisk evening sport, 7–8 hours sleep, calming prayer/dhikr, and honest conversation with a teacher or counselor",
                        "Taking strong black coffee paired with gin at midnight",
                        "Studying nonstop for 48 hours without resting or eating"
                    ),
                    correctIndex = 1,
                    explanation = "Cannabis impairs working memory and triggers paranoia; disciplined rest, exercise, prayer, and guidance restore genuine cognitive clarity."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q5",
                    scenario = "During a rural parish health meeting in Bushenyi, a vocal elder warns congregation members not to share church benches, cups, or handshakes with a family living with HIV.",
                    question = "How does uniting accurate Ugandan biology with Galatians 6:2 / Islamic mercy dismantle this stigma?",
                    options = listOf(
                        "Designating separate backyard benches for ART patients",
                        "Teaching clearly that HIV never transmits via casual touch, shared air, utensils, or seats—only via specific body fluids (unprotected sex, unscreened blood, preventable MTCT)—while calling believers to bear burdens in love",
                        "Suspending communion and community meals indefinitely",
                        "Requiring public health certificates before entering prayer halls"
                    ),
                    correctIndex = 1,
                    explanation = "Scientific clarity ends irrational fear while Galatians 6:2 and prophetic compassion mobilize practical support for affected families."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q6",
                    scenario = "A Senior 3 boy secretly chews crushed kuber tobacco sachets tucked beneath his lip during prep so teachers smell no cigarette smoke, believing smokeless sachets carry zero health risk.",
                    question = "Why do both medical ethics and 1 Corinthians 6:19–20 ('your body is a temple') warn against hidden smokeless stimulants like kuber and mairungi?",
                    options = listOf(
                        "Chewing tobacco acts safely like vitamin supplements when hidden",
                        "Smokeless kuber and khat deliver high addictive nicotine/stimulants causing oral cancers, hypertension, sleep loss, and academic decline—harming the sacred body entrusted by God",
                        "Only smoked tobacco is unhealthy",
                        "Teachers ban kuber purely for uniform tidiness"
                    ),
                    correctIndex = 1,
                    explanation = "Avoiding smoke does not remove toxicity; kuber causes severe oral addiction/disease and violates stewardship of the human body."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q7",
                    scenario = "In a UCE debate on adolescent relationships, one team argues that delaying sexual activity until mature marriage ('Abstinence') is outdated when condoms exist everywhere.",
                    question = "How do CRE and IRE ethics articulate the positive spiritual and holistic value of youthful self-control?",
                    options = listOf(
                        "Scripture treats human sexuality as shameful even inside marriage",
                        "Faith honors sexuality as a sacred lifelong bond within marriage (Hebrews 13:4; Qur'an 30:21), so youthful self-control guards emotional peace, prevents teen pregnancy/dropout, and builds character for future fidelity",
                        "Abstinence eliminates the need for accurate reproductive health education",
                        "Self-control applies only to girls, not boys"
                    ),
                    correctIndex = 1,
                    explanation = "Both boys and girls are called to equal sexual responsibility, valuing chastity as protection for education, health, and future covenant love."
                )
            )
        ),
        StudyTopic(
            id = "rel_s3_t3",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Peace, Dialogue & Religious Diversity in East Africa",
            competency = "Analyze causes of religious intolerance and apply interfaith dialogue skills to promote unity in diverse Ugandan communities.",
            textbookSource = "NCDC CRE & IRE Learner's Books 3 (Ch. 6–8); Luke 10:25–37, Romans 12:18; Qur'an 2:256, 3:64, 5:48, 109:6; IRCU Charter",
            summarySections = listOf(
                SummarySection(
                    heading = "Lessons from 1888–1892 Buganda Wars & Interfaith Dialogue",
                    overview = "Buganda's tragic 1888–1892 religious wars among Wa-Fransa (Catholics), Wa-Inglesa (Protestants), and Muslims proved how weaponizing faith for political power tears society apart.",
                    keyPoints = listOf(
                        "Roots of intolerance: selective literalism out of context, stereotyping unfamiliar neighbors, colonial denominational rivalry, and politicians exploiting religious labels for votes.",
                        "Shared Abrahamic & African ground: belief in One Creator, sacredness of truth/life, care for orphans/widows, fasting/prayer, and golden-rule compassion.",
                        "Scriptural Mandates for Peaceful Coexistence: Qur'an 2:256 ('There is no compulsion in religion'), Qur'an 109:6 ('To you your religion, and to me mine'), Qur'an 5:48 ('Compete with one another in good deeds'); Luke 10:25–37 (Good Samaritan loving across religious/ethnic divide), Romans 12:18 ('As far as it depends on you, live at peace with everyone').",
                        "Inter-Religious Council of Uganda (IRCU, formed 2001): brings together Roman Catholic, Church of Uganda (Anglican), Uganda Muslim Supreme Council (UMSC), Orthodox, SDA, and Born-Again Pentecostals for peace mediation, HIV care, and anti-corruption."
                    ),
                    ugandaContext = "IRCU mediated national political dialogue ahead of elections and coordinates joint faith vaccination and climate campaigns across Uganda.",
                    workedExample = "4 Principles of Effective Interfaith Dialogue:\n1. Active listening without interrupting or mocking sacred symbols.\n2. Speaking honestly about your own faith without attacking others.\n3. Focusing on shared ethical action ('competing in good deeds' — Qur'an 5:48) like building boreholes or school peace clubs.\n4. Rejecting hate speech on social media and pulpits."
                ),
                SummarySection(
                    heading = "Countering Extremism & Guarding Freedom of Conscience",
                    overview = "Both mainstream Christian and Islamic scholars reject violent extremism, forced conversions, and cult manipulation that prey on vulnerable youths.",
                    keyPoints = listOf(
                        "Warning signs of destructive cults/extremism: isolating youths from parents and school, claiming 'only our small group is saved—hate everyone else', demanding blind obedience without scripture context, or justifying violence.",
                        "True conversion comes strictly through sincere conscience and peaceful persuasion—never threats, bribery, or school coercion.",
                        "Daily peacebuilders: sharing Eid meat and Christmas meals peacefully, respecting dietary rules (halal meals in school kitchens), and defending minority classmates from teasing."
                    ),
                    ugandaContext = "Joint Muslim-Christian school peace clubs in Mbale, Kampala, and Gulu showcase practical national cohesion.",
                    workedExample = "Evaluating Coerced Conversion in School:\n• Scenario: A student leader refuses to pass exam notes to a classmate unless she changes her church/religion.\n• Evaluation: Violates Qur'an 2:256 ('no compulsion in religion') and Jesus' loving service (Good Samaritan never demanded conversion before bandaging wounds)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1888–1892 Religious Wars", "Conflict in Buganda among Catholic, Protestant, and Muslim political factions warning against politicizing faith."),
                KeyTerm("IRCU (2001)", "Inter-Religious Council of Uganda uniting Catholic, Anglican, Muslim, Orthodox, SDA, and Evangelical bodies."),
                KeyTerm("Qur'an 2:256", "Foundational verse declaring 'There is no compulsion in religion'—affirming free conscience."),
                KeyTerm("Good Samaritan", "Jesus' parable (Luke 10:25–37) redefining neighborly love across deep ethnic and religious divides.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s3_t3_q1",
                    scenario = "During a heated local council campaign in a multi-faith Ugandan town, a candidate warns his congregation: 'Never buy food from shops or vote for candidates belonging to the rival religion—they are spiritual enemies!'",
                    question = "Which tragic chapter of Uganda's own religious history serves as an urgent warning against politicizing faith divisions like this?",
                    options = listOf(
                        "The 1955 Namirembe Agreement",
                        "The 1888–1892 Buganda Religious Wars among Wa-Fransa (Catholics), Wa-Inglesa (Protestants), and Muslims—which shattered unity and invited colonial divide-and-rule",
                        "The 1997 Universal Primary Education launch",
                        "The 1903 introduction of cotton"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's 1888–1892 religious wars demonstrated the bloodshed and social ruin caused when factions weaponize faith for political power."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q2",
                    scenario = "A mixed boarding school in Mbale ensures halal-slaughtered meat and vegetarian beans are cooked cleanly in dedicated pots, while Christian Scripture Union students reschedule choir practice so Muslim classmates can join Saturday morning community spring clean-ups.",
                    question = "Which combined Qur'anic and Biblical standards does this practical campus accommodation embody?",
                    options = listOf(
                        "Forced religious uniformity erasing dietary rules",
                        "Qur'an 5:48 ('compete with one another in good deeds') and Romans 12:18 / Luke 10:25–37 (living peaceably and practicing Good-Samaritan care across religious boundaries)",
                        "Banning all religious clubs from public service",
                        "Ending boarding dining halls completely"
                    ),
                    correctIndex = 1,
                    explanation = "Honoring dietary conscience while collaborating on neighborhood service turns scriptural tolerance into active friendship."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q3",
                    scenario = "An online self-proclaimed apostle recruits S3 students via secret voice notes urging them to burn school textbooks, cut ties with parents of other churches/faiths, and relocate to an isolated forest compound to await 'immediate doom.'",
                    question = "How should trained RE students diagnose and respond to this dangerous recruitment?",
                    options = listOf(
                        "Obey secretly without telling parents or school chaplains",
                        "Recognize clear signs of destructive cultism/extremism (family isolation, anti-education manipulation, exclusivity hate), verify against true scripture, and seek immediate guidance from parents and mainstream IRCU clergy",
                        "Invite dorm roommates to drop out together",
                        "Stop questioning leaders using sacred texts"
                    ),
                    correctIndex = 1,
                    explanation = "Mainstream Christianity and Islam honor parents, champion education, and build open communities—never isolating youth inside manipulative cults."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q4",
                    scenario = "Ahead of tense national general elections, the Anglican Archbishop, Catholic Archbishop, Grand Mufti, Orthodox Metropolitan, SDA Union President, and Pentecostal leaders appear jointly on Ugandan media calling citizens to reject hate speech and protect peace.",
                    question = "Which Ugandan interfaith institution coordinates this unified national moral voice?",
                    options = listOf(
                        "Uganda National Examinations Board (UNEB)",
                        "The Inter-Religious Council of Uganda (IRCU, established 2001)",
                        "National Environment Management Authority (NEMA)",
                        "Uganda Revenue Authority (URA)"
                    ),
                    correctIndex = 1,
                    explanation = "IRCU brings major Ugandan Christian and Muslim bodies together for peace mediation, electoral dialogue, and public health partnerships."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q5",
                    scenario = "During a Senior 3 interfaith workshop, a hesitant student asks: 'Does respecting my classmate's religion and joining interfaith peace projects mean watering down or abandoning my own sacred beliefs?'",
                    question = "What does authentic Interfaith Dialogue actually ask of committed believers?",
                    options = listOf(
                        "Mixing all doctrines randomly and stopping personal prayer",
                        "Remaining sincerely rooted in your own faith while listening respectfully without mockery or coercion (Qur'an 2:256; 1 Peter 3:15), and uniting on shared justice, honesty, and neighborly service",
                        "Attending dialogue only to shout down rival speakers",
                        "Replacing Bible and Qur'an with secular laws"
                    ),
                    correctIndex = 1,
                    explanation = "Genuine dialogue combines faithful conviction with humility, non-coercion, and shared service for the common good."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q6",
                    scenario = "A Christian class captain refuses to lend shared laboratory revision notes to a Muslim classmate unless she first agrees to attend his Sunday fellowship, claiming he is 'saving her soul.'",
                    question = "Why do both Islam and authentic Christianity condemn making material favors conditional on religious conversion?",
                    options = listOf(
                        "Sharing notes violates laboratory rules",
                        "Qur'an 2:256 explicitly declares 'There is no compulsion in religion,' and Jesus' Good Samaritan (Luke 10:25–37) helped a wounded religious outsider unconditionally without demanding conversion first",
                        "Only friends of identical denominations should revise together",
                        "Conversion requires financial payment"
                    ),
                    correctIndex = 1,
                    explanation = "True faith respects freedom of conscience and serves every neighbor unconditionally rather than bribing or coercing belief."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q7",
                    scenario = "In a multi-ethnic Ugandan school, students mock a classmate's traditional Karimojong or Lugbara cultural naming ceremony as 'demonic' without understanding its family thanksgiving meaning.",
                    question = "How does balanced Religious Education evaluate African Traditional Heritage alongside Christianity and Islam?",
                    options = listOf(
                        "All African cultural practices are evil without exception",
                        "Distinguish carefully: reject harmful practices (such as witchcraft curses or forced child marriage), while affirming wholesome traditional values—reverence for the Creator, hospitality, Ubuntu ('obuntu bulamu'), and community solidarity",
                        "Replace all scripture exclusively with clan rituals",
                        "Mock unfamiliar rural traditions publicly"
                    ),
                    correctIndex = 1,
                    explanation = "Thoughtful inculturation appreciates life-giving African values of hospitality, family respect, and Creator awe while rejecting harmful superstitions."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "rel_s4_t1",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Christian & Islamic Ethics on Governance, Politics & Citizenship",
            competency = "Apply religious teachings on righteous leadership, civic participation, taxation, and peaceful accountability to modern Uganda.",
            textbookSource = "NCDC CRE & IRE Learner's Books 4 (Ch. 1–3); Mark 12:17, Romans 13:1–7, Exodus 23:8, Acts 5:29; Qur'an 3:159, 4:58, 42:38",
            summarySections = listOf(
                SummarySection(
                    heading = "Civic Obedience, Taxation & Prophetic Accountability",
                    overview = "Faith engages public life actively—supporting honest taxes and lawful order while courageously challenging oppression and corruption.",
                    keyPoints = listOf(
                        "Civic Duties & Taxes: Jesus' 'Give to Caesar what belongs to Caesar, and to God what belongs to God' (Mark 12:17) and Paul (Romans 13:1–7) affirm paying lawful taxes and respecting public order; Acts 5:29 ('We must obey God rather than human beings') defines limits when human rulers command sin or injustice.",
                        "Islamic Governance Principles: Shura (mandatory consultation — Qur'an 3:159, 42:38), Amanah (public office as sacred trust — Qur'an 4:58), and Caliph Umar's standard of accountability ('even if a mule stumbles on the road for lack of paving, I fear Allah will question me').",
                        "Clean Elections & Democracy: voting on merit, integrity, and service manifesto—not selling votes for salt, sugar, or UGX 5,000 handouts.",
                        "Praying for leaders and engaging respectfully through petitions, LC meetings, and lawful oversight."
                    ),
                    ugandaContext = "Faith groups join civil society in anti-bribery voter education ('Your Vote is Not for Sale') ahead of Ugandan local and national polls.",
                    workedExample = "Balancing Mark 12:17 & Acts 5:29 in Public Life:\n• Mark 12:17 / Romans 13: Pay URA VAT/income tax honestly and obey traffic speed limits.\n• Acts 5:29 / Qur'an 4:135: Refuse an order from a corrupt supervisor to falsify school exam marks or sign a fake road-repair receipt."
                ),
                SummarySection(
                    heading = "Fighting Corruption, Nepotism & Guarding Public Trust (Amanah)",
                    overview = "Bribery, embezzlement, and tribal nepotism rob Ugandan clinics of drugs and rural schools of desks—constituting grave moral theft.",
                    keyPoints = listOf(
                        "Anti-Bribery Condemnations: Exodus 23:8 ('a bribe blinds the clear-sighted and twists the words of the righteous'); Prophet Muhammad's Hadith ('Allah curses both the one who gives a bribe and the one who accepts it' — Abu Dawud).",
                        "Public Trust (Amanah): Qur'an 4:58 commands rendering trusts to whom they are due and judging justly; school treasurers and procurement officers handle public coins transparently with signed receipts.",
                        "Rejecting Nepotism/Sectarianism: hiring qualified teachers, nurses, and engineers fairly regardless of clan, religion, or region.",
                        "Whistleblowing with courage: reporting ghost workers or extortion to the IGG and school governors safely."
                    ),
                    ugandaContext = "Public hospitals lacking essential medicine because procurement officers inflated costs demonstrate why Amanah saves literal lives.",
                    workedExample = "School Club Financial Amanah Checklist:\n1. Issue numbered receipts for every club fee collected.\n2. Require two signatories (Treasurer + Patron) before withdrawing cash.\n3. Pin audited termly expense breakdown on the school noticeboard."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Mark 12:17 & Acts 5:29", "Dual Christian civic ethic: pay lawful civic obligations honestly, yet obey God above corrupt human commands."),
                KeyTerm("Shura (Qur'an 42:38)", "Islamic governance principle requiring leaders to govern through sincere consultation rather than arbitrary tyranny."),
                KeyTerm("Amanah (Qur'an 4:58)", "Fiduciary sacred trust holding public officials and student treasurers accountable for shared resources."),
                KeyTerm("Exodus 23:8 / Hadith on Bribery", "Scriptural condemnation warning that bribes blind justice and curse both giver and taker.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s4_t1_q1",
                    scenario = "Three weeks before parliamentary polling in Soroti, an aspirant's campaign team distributes bars of washing soap and UGX 5,000 notes at midnight while threatening youth leaders not to attend rival debates. In response, an interfaith youth coalition organizes community workshops on integrity in voting.",
                    question = "Which concrete Christian and Islamic ethical teachings validate the youth coalition's opposition to vote-buying?",
                    options = listOf(
                        "Romans 13 prohibits citizens from voting in local elections",
                        "Exodus 23:8 ('a bribe blinds the clear-sighted') and Prophet Muhammad's Hadith cursing both giver and taker of bribes, alongside Amanah (public leadership as a sacred trust accountable to God and citizens)",
                        "Shura permits secret cash handouts during campaign season",
                        "Mark 12:17 commands voters to accept gifts before casting ballots"
                    ),
                    correctIndex = 1,
                    explanation = "Vote-buying is political bribery that blinds voter judgment (Ex 23:8), carries divine condemnation in Hadith, and betrays public Amanah."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q2",
                    scenario = "A newly hired accounts assistant at a Ugandan sub-county office discovers a payment voucher for UGX 18 million labeled 'completed wooden footbridge' even though no bridge exists. Her immediate supervisor orders her to co-sign the receipt or risk losing her probation contract.",
                    question = "How should a principled believer resolve the tension between workplace obedience and higher moral accountability?",
                    options = listOf(
                        "Co-sign silently because Romans 13 demands blind obedience to every supervisor",
                        "Invoke Acts 5:29 ('We must obey God rather than human beings' when ordered to sin) and Qur'an 4:58 / 4:135 (guarding Amanah and truthful witness even against superiors), refuse to sign, document evidence, and alert oversight authorities",
                        "Sign only half of the voucher amount to compromise peacefully",
                        "Resign quietly without informing internal auditors or the IGG"
                    ),
                    correctIndex = 1,
                    explanation = "Respect for lawful authority never extends to embezzlement; Acts 5:29 and Surah An-Nisa 4:58/135 oblige believers to refuse fraud and protect public funds."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q3",
                    scenario = "After winning the Student Council presidency, the Head Boy locks himself in an office and unilaterally redirects the termly student welfare levy toward luxury embroidered blazers for prefects, ignoring class captains who requested clean drinking-water filters and library chairs.",
                    question = "Which Islamic governance principle and Christian leadership standard did the Head Boy violate?",
                    options = listOf(
                        "Zakat al-Fitr and ritual ablution rules",
                        "Shura (mandatory mutual consultation with representative leaders, Qur'an 3:159 & 42:38) and Christ's Servant Leadership model (Mark 10:42–45) placing community welfare above elite privilege",
                        "Dietary halāl slaughter regulations",
                        "Monogamous marriage covenants"
                    ),
                    correctIndex = 1,
                    explanation = "Qur'anic Shura requires participatory consultation in shared affairs, and Mark 10:45 demands leaders serve community needs rather than pampering themselves."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q4",
                    scenario = "A hardware merchant in Fort Portal maintains two ledgers: a private notebook showing real profits and a falsified ledger submitted to URA to avoid income tax and VAT, arguing that 'scripture says believers serve God's kingdom, not secular tax collectors.'",
                    question = "How do Jesus' response in Mark 12:17 and Paul's civic instruction in Romans 13:6–7 directly dismantle his argument?",
                    options = listOf(
                        "They exempt religious shopkeepers from all national VAT and income taxes",
                        "They explicitly uphold honest tax payment ('Give to Caesar what is Caesar's' and pay taxes as civic duty) because lawful revenues fund shared hospitals, roads, and schools while honest accounts reflect truthfulness",
                        "They classify tax evasion as equivalent to paying Zakat",
                        "They forbid believers from owning retail shops"
                    ),
                    correctIndex = 1,
                    explanation = "Mark 12:17 and Romans 13:6–7 instruct believers to fulfill lawful tax duties honestly alongside wholehearted devotion to God."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q5",
                    scenario = "A district interview panel evaluating three applicants for a secondary Chemistry teaching vacancy bypasses two highly qualified candidates from different regions and appoints the chairperson's underqualified nephew.",
                    question = "Why do both religious ethics and constitutional law condemn nepotism in public and school recruitment?",
                    options = listOf(
                        "Qualified relatives are legally banned from ever applying for jobs",
                        "Nepotism betrays Amanah (Qur'an 4:58 requiring entrusting offices to competent trustworthy persons), violates Biblical impartiality (Leviticus 19:15; James 2:1–9), and harms learners deprived of competent teaching",
                        "Science teaching requires family loyalty rather than subject mastery",
                        "Regional diversity reduces exam performance"
                    ),
                    correctIndex = 1,
                    explanation = "Assigning public trust based on kinship over competence breaks Amanah, violates impartiality, and harms the community served."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q6",
                    scenario = "A rural community frustrated by uncollected clinic drugs and broken boreholes debates two courses of action: burning the sub-county headquarters with petrol at night, or organizing a signed petition backed by faith leaders for an open baraza accountability meeting with district officials.",
                    question = "Which democratic and religious reasoning favors the signed petition and open accountability baraza?",
                    options = listOf(
                        "Violent arson builds new medicines faster than petitions",
                        "Prophetic courage (Amos 5:15) and Islamic Naseehah (sincere peaceful counsel) pursue justice through constructive, non-violent civic dialogue without destroying public property needed by the poor",
                        "Citizens have no right to question elected officials once sworn in",
                        "Faith forbids citizens from attending public accountability meetings"
                    ),
                    correctIndex = 1,
                    explanation = "Peaceful petitioning, transparent audits, and public barazas uphold civic order while holding leaders accountable without harming community assets."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q7",
                    scenario = "During a school treasury audit in Lira, the Scripture Union and UMSA student treasurers present numbered receipt books, dual-signed withdrawal vouchers, and a pinned noticeboard report detailing every shilling collected and spent on orphanage blankets.",
                    question = "Which theological ideal of leadership modeled by Caliph Umar and Nehemiah (Neh 5:14–19) are these student treasurers practicing?",
                    options = listOf(
                        "Secretive hoarding of charitable levies",
                        "Transparent fiduciary stewardship (Amanah), proving moral integrity in handling collective resources so public confidence flourishes",
                        "Using club funds for personal exam fees",
                        "Refusing external financial audits"
                    ),
                    correctIndex = 1,
                    explanation = "Open receipting, dual verification, and public reporting mirror Nehemiah's and Caliph Umar's strict accountability over public funds."
                )
            )
        ),
        StudyTopic(
            id = "rel_s4_t2",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Science, Technology, Media Ethics & Bioethics",
            competency = "Evaluate modern digital media, artificial intelligence, medical ethics, and environmental science through balanced religious reasoning.",
            textbookSource = "NCDC CRE & IRE Learner's Books 4 (Ch. 4–5); Exodus 20:16, Proverbs 1:7, Ecclesiasticus 38; Qur'an 96:1–5, 49:6, 49:12, 5:32",
            summarySections = listOf(
                SummarySection(
                    heading = "Faith, Medical Science & Bioethical Boundaries",
                    overview = "Discovering natural laws through science glorifies the Creator (Psalm 19:1; Qur'an 96:1–5 'Read!'), while religious bioethics protects human dignity in medicine.",
                    keyPoints = listOf(
                        "Harmony of Faith & Science: medieval Muslim scholars (Ibn Sina's Canon of Medicine, Al-Khwarizmi's algebra) and Christian pioneers (Gregor Mendel, Louis Pasteur) studied creation out of reverence; Uganda's faith hospitals (Mengo, Rubaga, Nsambya, Kibuli, Lacor) deliver modern surgery, vaccines, and oncology alongside prayer.",
                        "Life-Saving Interventions: vaccines, blood transfusions, and voluntary non-commercial organ donation (e.g., kidney donation to save a dying relative) reflect Christ's sacrificial love (John 15:13) and Qur'an 5:32 ('whoever saves a life saves all humanity').",
                        "Bioethical Red Lines: protecting the unborn and maternal life (condemning reckless commercial abortion), rejecting euthanasia/assisted suicide, forbidding commercial sale of organs or exploitation of poor patients in unsafe trials.",
                        "Dangers of Quackery: abandoning insulin, antibiotics, or malaria drugs solely due to deceptive cult 'miracle' claims costs lives—true faith thanks God for doctors and medicines."
                    ),
                    ugandaContext = "Dr. Matthew Lukwiya's heroic sacrifice at Lacor Hospital (Gulu, 2000 Ebola outbreak) modeled faith-inspired medical courage.",
                    workedExample = "Applying Bioethics to Voluntary Blood/Organ Donation:\n• Medical Check: Donor gives free informed consent without coercion and remains safe.\n• Faith Reasoning: John 15:13 (laying down love for neighbors) & Qur'an 5:32 (saving one life = saving all humankind) affirm life-saving donation—while condemning organ trafficking."
                ),
                SummarySection(
                    heading = "Digital Citizenship, Truthfulness & AI Ethics",
                    overview = "Smartphones, social media, and generative AI require moral restraint—governing thumbs on keyboards with the same holiness as spoken words.",
                    keyPoints = listOf(
                        "Fact-Checking vs Rumors: Exodus 20:16 ('Do not bear false witness') & Qur'an 49:6 ('O believers, if a wicked person brings you news, verify it carefully lest you harm people in ignorance') ban forwarding unverified WhatsApp rumors or edited deepfakes.",
                        "Banning Cyberbullying & Backbiting (Gheebah): Qur'an 49:12 compares malicious gossip/backbiting to 'eating the flesh of your dead brother'; Matthew 12:36 reminds believers we account for every careless word.",
                        "Rejecting Cyber-Sins & Addiction: avoiding pornography, online sports betting, exam leak groups, and plagiarizing AI essays without honest learning.",
                        "Positive Digital Stewardship: using e-learning apps, digital skills, mobile money accountability, and uplifting community forums."
                    ),
                    ugandaContext = "False WhatsApp forwards during health outbreaks or school strikes show why Qur'an 49:6 verification saves reputations and lives.",
                    workedExample = "Before You Forward Test (Qur'an 49:6 + Exodus 20:16):\n1. Is it verified from a credible primary source? (If no → Delete, do not forward!)\n2. Is it kind, truthful, and constructive—or mocking backbiting (Gheebah)?\n3. Does it protect privacy and student dignity?"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Qur'an 49:6 (Tabayyun)", "Divine command to verify news and evidence before acting or forwarding claims—anchor of digital literacy."),
                KeyTerm("Bioethics", "Moral evaluation of medical and scientific choices (vaccines, blood/organ donation, end-of-life care) to safeguard human dignity."),
                KeyTerm("Gheebah (Backbiting)", "Malicious gossip or cyber-slander condemned in Qur'an 49:12 and Exodus 20:16."),
                KeyTerm("Ibn Sina & Faith Hospitals", "Tradition uniting deep religious faith with rigorous empirical medical science (e.g., Mengo, Lacor, Kibuli).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s4_t2_q1",
                    scenario = "During evening prep, an alarmist message spreads across a Kampala parents' WhatsApp chat claiming without evidence that a neighboring school's laboratory assistant contaminated drinking tanks. One parent presses classmates and relatives to forward the screenshot immediately 'just to be safe.'",
                    question = "Which specific Qur'anic and Biblical rules govern how a responsible believer must handle unverified social-media alerts?",
                    options = listOf(
                        "Forward first rapidly so rumors alert everyone before verification",
                        "Apply Qur'an 49:6 (Tabayyun—carefully verify news before acting or sharing lest innocent people be harmed in ignorance) and Exodus 20:16 (do not bear false witness)",
                        "Add emotional commentary to frighten students out of school",
                        "Ban all science laboratory water tanks permanently"
                    ),
                    correctIndex = 1,
                    explanation = "Surah Al-Hujurat 49:6 mandates verification (Tabayyun) before spreading reports, aligning with Exodus 20:16 against false witness."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q2",
                    scenario = "A seventeen-year-old student with Type 1 diabetes in Mbale is persuaded by a self-proclaimed miracle healer to throw away her hospital insulin pens and drink costly 'anointed spring water' instead, leaving her unconscious in diabetic ketoacidosis.",
                    question = "How does balanced Christian and Islamic theology view evidence-based medical science alongside sincere prayer?",
                    options = listOf(
                        "Taking prescribed medicine shows a sinful distrust in divine healing",
                        "Medical wisdom and life-saving treatment are gifts from the Creator (Ecclesiasticus 38:1–8; Hadith 'Seek medical treatment, for Allah created a cure for every illness'); rejecting essential medicine recklessly endangers the sanctity of life",
                        "Doctors and vaccines oppose spiritual faith",
                        "Prayer works only when patients refuse clinics"
                    ),
                    correctIndex = 1,
                    explanation = "Both traditions teach praying earnestly while gratefully using God-given medical science, exemplified by Uganda's Mengo, Lacor, Nsambya, and Kibuli hospitals."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q3",
                    scenario = "During a school sensitization seminar with Uganda Blood Transfusion Services, S4 students debate two medical cases: donating a pint of blood to accident victims, and an adult voluntarily donating one healthy kidney to save a sibling versus a broker offering UGX 15 million to buy a poor youth's kidney.",
                    question = "Which bioethical distinction aligns with John 15:13 and Qur'an 5:32 ('saving one life equals saving all humanity')?",
                    options = listOf(
                        "All blood and organ transfers violate bodily integrity equally",
                        "Voluntary, medically safe, uncoerced altruistic blood/organ donation honors life-saving compassion, whereas commercial organ trafficking exploits poverty and commodifies the sacred human body",
                        "Selling organs for profit is praised as entrepreneurship",
                        "Only wealthy citizens may receive donated blood"
                    ),
                    correctIndex = 1,
                    explanation = "Altruistic consent-based blood/organ donation saves human life honorably, while buying/selling human organs degrades Imago Dei and exploits the poor."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q4",
                    scenario = "Using an anonymous Instagram handle, four S4 students circulate humiliating edited stickers of a teacher's accent and leak private dormitory photos of a shy peer, laughing that nobody can trace their real identities.",
                    question = "Which moral teachings challenge their assumption that online anonymity escapes accountability?",
                    options = listOf(
                        "Digital platforms operate outside moral or civic rules",
                        "Cyberbullying and spreading humiliating talk constitute Gheebah (backbiting, Qur'an 49:12), slander (Ex 20:16), and breach Jesus' Golden Rule—fully seen and judged by an all-knowing God (Matthew 12:36)",
                        "Anonymous humor builds school leadership skills",
                        "Only face-to-face insults count as sin"
                    ),
                    correctIndex = 1,
                    explanation = "Online cruelty remains Gheebah and neighbor-harm; believers remain accountable before God and Ugandan cyber-harassment laws for every digital post."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q5",
                    scenario = "Pressed for time before a History coursework deadline, a candidate feeds the prompt into an AI chatbot, copies the entire 800-word essay word-for-word without checking sources, and submits it claiming original authorship.",
                    question = "Why does unacknowledged AI plagiarism conflict with Christian and Islamic stewardship of learning?",
                    options = listOf(
                        "Using computers or internet libraries is inherently sinful",
                        "Submitting another's or an AI's work as one's own is academic deceit (dishonesty) and neglects the duty to cultivate one's own God-given intellect (Qur'an 96:1–5; Mat 25)",
                        "History essays do not require truthful citations",
                        "AI removes the need for honesty in education"
                    ),
                    correctIndex = 1,
                    explanation = "Technology is a tool to aid research—never a mask for academic dishonesty or intellectual laziness."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q6",
                    scenario = "During a community vaccination campaign in northern Uganda against measles and polio, a rumor spreads claiming vaccines are unreligious, causing anxious parents to hide infants at home.",
                    question = "How do faith-based health leaders respond using both scripture and historical precedent?",
                    options = listOf(
                        "Confirm the rumor and close mission clinic cold-chains",
                        "Emphasize preventative preservation of life (Qur'an 2:195; Proverbs 27:12; care of children in Mark 10), highlighting how Muslim and Christian medical pioneers pioneered immunization to protect infants from deadly plagues",
                        "Allow outbreaks to spread unopposed",
                        "Replace oral vaccines with unboiled stream water"
                    ),
                    correctIndex = 1,
                    explanation = "Preventative medicine protects vulnerable children; faith health networks (UMSC, IRCU, UCMB, UPMB) actively champion safe childhood immunization."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q7",
                    scenario = "A Senior 4 candidate builds a revision timetable on her smartphone, yet ends up losing three nightly hours to short-form video reels and online betting pop-ups—waking exhausted for morning lessons.",
                    question = "Which ethical principle of 'digital temperance' restores healthy technology stewardship?",
                    options = listOf(
                        "Throwing away all educational apps forever",
                        "Exercising self-control (Galatians 5:23; Qur'an 25:63) by disabling betting/distraction alerts, setting strict prep offline study blocks, and prioritizing sleep and real fellowship",
                        "Betting small amounts while reading notes",
                        "Studying only past midnight on social feeds"
                    ),
                    correctIndex = 1,
                    explanation = "Responsible technology use keeps devices as servants of learning and service rather than addictive masters stealing sleep, focus, and money."
                )
            )
        ),
        StudyTopic(
            id = "rel_s4_t3",
            subjectId = "religion",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Hope, Resilience, Vocation & UCE Moral Decision-Making",
            competency = "Apply religious wisdom to cope with grief/setbacks, discern career vocations, and resolve complex UCE ethical scenarios.",
            textbookSource = "NCDC CRE & IRE Learner's Books 4 (Ch. 6–8); Job, Psalm 23, Romans 8:28, Jeremiah 29:11; Qur'an 2:153–156, 94:5–6",
            summarySections = listOf(
                SummarySection(
                    heading = "Resilience, Grief Comfort & Coping Without Despair",
                    overview = "Adolescence brings exam failure fear, family poverty, illness, and bereavement—faith builds emotional resilience (Sabr and Christian hope) grounded in loving community support.",
                    keyPoints = listOf(
                        "Facing Suffering Without False Guilt: Book of Job and John 9 refute the cruel myth that tragedy means God hates you; Qur'an 94:5–6 ('Verily, with hardship comes ease') and Qur'an 2:153–156 ('Inna lillahi wa inna ilayhi raji'un' — To Allah we belong and to Him we return) anchor patience (Sabr) and prayer.",
                        "Healthy Grieving & Community Solidarity: weeping honestly (Jesus wept at Lazarus' tomb, John 11:35), attending funeral vigils ('okuziika'), bringing food/fees support to bereaved peers, and checking on friends weeks after burial.",
                        "Suicide & Despair Prevention: hopelessness is never the end—every life remains precious; reach out immediately to school chaplains, imams, parents, matrons, or mental-health counselors when overwhelmed by exam anxiety or depression.",
                        "Learning from failure: redoing missed topics, adjusting revision strategies, and trusting steady progress."
                    ),
                    ugandaContext = "Ugandan bereavement solidarity groups ('Munno Mukabi' — 'A friend in need') mirror faith-mandated care for grieving households.",
                    workedExample = "Supporting a Bereaved Friend (3-Month Care Plan):\n1. Week 1: Attend burial/prayers, offer quiet presence without insensitive clichés ('Stop crying').\n2. Weeks 2–4: Share neat copied class notes and help them catch up gently on missed assignments.\n3. Months 2–3: Check in regularly during prep and connect them with a chaplain/imam or counselor if lingering sadness disrupts sleep."
                ),
                SummarySection(
                    heading = "Career Vocation & Structuring UCE Competency Responses",
                    overview = "After Senior 4, choosing A-Level combinations, technical/nursing diplomas, or apprenticeships is best guided by matching personal God-given gifts with society's needs ('Vocation').",
                    keyPoints = listOf(
                        "Vocation vs Pure Paycheck: viewing medicine, teaching, plumbing, agribusiness, law, or software engineering as service to humanity (Colossians 3:23; Hadith 'The best of people are those most beneficial to people').",
                        "Discerning post-UCE pathways wisely: evaluate genuine strengths and UCE scores, seek guidance from career masters and parents without succumbing blindly to prestige peer pressure.",
                        "Mastering UNEB UCE Scenario Structure (4-Part Winning Formula): (1) Identify the exact moral/social issue in the scenario; (2) Cite relevant Christian (Bible) and/or Islamic (Qur'an/Hadith) and ATR principles; (3) Weigh real-world consequences; (4) Recommend specific, compassionate, lawful, practical actions.",
                        "Lifelong Integrity: small daily faithfulness in school prepares graduates for trusted national leadership."
                    ),
                    ugandaContext = "Whether entering Makerere, Mulago School of Nursing, Nakawa Vocational Institute, or agro-enterprise, ethical character makes graduates indispensable.",
                    workedExample = "UNEB UCE 4-Step Scenario Answer Blueprint:\n• Prompt: 'A S4 friend wants to drop out and join illegal smuggling after failing mock exams.'\n• 1. Issue: Despair over failure tempting unlawful shortcuts.\n• 2. Principles: Qur'an 94:5–6 (with hardship comes ease), Proverbs 24:16 (righteous falls seven times and rises), dignity of honest work.\n• 3. Practical Plan: Meet subject teachers to target weak topics, use peer study groups, and explore lawful technical/vocational routes alongside UCE retakes."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Sabr (Qur'an 2:153)", "Steadfast patience, inner composure, and hopeful perseverance supported by prayer during life's trials."),
                KeyTerm("Vocation", "Meaningful calling to use one's skills in a career or trade to serve neighbors and honor God."),
                KeyTerm("Munno Mukabi", "Ugandan tradition of community solidarity supporting grieving or crisis-stricken neighbors."),
                KeyTerm("John 11:35", "'Jesus wept'—affirming that grief and tears are human, honest, and shared by a compassionate God.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "rel_s4_t3_q1",
                    scenario = "Two weeks after his mother's burial in Kabale, a Senior 4 candidate breaks into quiet tears during evening prep. An insensitive dorm prefect scolds him publicly: 'Strong Christians and Muslims never cry—your tears prove weak faith and invite punishment!'",
                    question = "Which scriptural precedents refute the prefect's cruel rebuke and guide compassionate bereavement care?",
                    options = listOf(
                        "Crying over a loved one's death is forbidden in both Bible and Qur'an",
                        "Jesus openly wept at Lazarus' tomb (John 11:35) and Prophet Muhammad wept tenderly when his son Ibrahim died—proving tears express natural human love, paired with hopeful Sabr and community comfort",
                        "Grieving students should be suspended from boarding school immediately",
                        "Friends should avoid mentioning the deceased parent for five years"
                    ),
                    correctIndex = 1,
                    explanation = "Both Jesus (John 11:35) and Prophet Muhammad modeled honest compassionate grief alongside quiet trust in God (Sabr)."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q2",
                    scenario = "After scoring low mock marks in Physics and Chemistry, Kato isolates himself in the dormitory, skips three meals, gives away his favorite revision books, and whispers to his roommate: 'Everything is dark—my life is finished.'",
                    question = "What immediate, loving, life-protecting responsibility does Kato's roommate hold?",
                    options = listOf(
                        "Promise total secrecy so Kato does not feel embarrassed",
                        "Stay calmly with Kato without leaving him alone, affirm his sacred worth beyond exam grades (Jer 29:11 / Qur'an 94:5–6), and alert the school matron, chaplain/imam, or senior counselor immediately",
                        "Tell him to work harder at midnight without disturbing adults",
                        "Mock him so he toughens up before UNEB finals"
                    ),
                    correctIndex = 1,
                    explanation = "Warning signs of severe depression or suicidal despair supersede secrecy; immediate warm accompaniment and adult mental-health intervention save life."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q3",
                    scenario = "Senior 4 leaver Namukasa scores top distinctions in Agriculture, Entrepreneurship, and Fine Art and wants to pursue agribusiness food-processing and eco-packaging, yet relatives pressure her to repeat S4 or force Law purely for social prestige.",
                    question = "How does the religious theology of 'Vocation' help Namukasa discern her post-UCE pathway wisely?",
                    options = listOf(
                        "Only courtroom law and surgery hold spiritual value before God",
                        "Vocation honors every honest trade and profession (Col 3:23; Hadith 'The best of people are those most beneficial to others'), guiding learners to align genuine God-given aptitudes with community needs",
                        "Relatives' prestige always overrides a student's proven talents",
                        "Farming and design lack moral dignity"
                    ),
                    correctIndex = 1,
                    explanation = "True vocation matches personal strengths with meaningful service—whether in sustainable agribusiness, engineering, nursing, teaching, or law."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q4",
                    scenario = "In a UCE Religious Education scenario paper about two brothers quarreling fiercely over their late father's two-acre banana shamba in Mbarara, a candidate writes four lines reciting Bible and Qur'an verses from memory without analyzing the dispute or suggesting how the brothers should settle peaceably.",
                    question = "Why will that answer score poorly on the UNEB UCE competency rubric?",
                    options = listOf(
                        "Sacred verses are penalized in Religious Education essays",
                        "Competency assessment tests applied ethical problem-solving—candidates must identify the core conflict, interpret relevant religious principles, evaluate consequences, and propose realistic, lawful, reconciliatory solutions",
                        "Candidates are expected to copy entire chapters word-for-word",
                        "Land inheritance falls outside religious ethics"
                    ),
                    correctIndex = 1,
                    explanation = "UCE scenario items award top marks for applying sacred principles constructively to real-life moral and community dilemmas."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q5",
                    scenario = "An accidental short-circuit fire destroys a family's small retail kiosk in Arua right before S4 registration fees fall due. Though deeply shaken, neighbors in their church and mosque 'Munno Mukabi' group deliver food, temporarily host their goods, and encourage them with Qur'an 94:5–6 and Romans 8:28.",
                    question = "What balanced model of resilience and faith community shines through this response?",
                    options = listOf(
                        "Passive fatalism waiting at home without seeking repairs",
                        "Spiritual hope ('with hardship comes ease', Qur'an 94:5–6) anchored in practical neighborly solidarity ('Munno Mukabi') and structured step-by-step rebuilding",
                        "Blaming innocent neighbors for spiritual curses",
                        "Withdrawing the S4 candidate permanently from school"
                    ),
                    correctIndex = 1,
                    explanation = "Authentic faith pairs resilient trust in God's comfort with practical community compassion and organized recovery steps."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q6",
                    scenario = "Having completed UCE exams, four friends face a three-month Senior 4 vacation before results release. One suggests spending every night at bars and sports-betting halls, whereas another proposes volunteering at a parish health center, helping family gardens, and learning tailoring or coding.",
                    question = "Which ethical values guide purposeful stewardship of post-UCE vacation time?",
                    options = listOf(
                        "Vacation means three months of reckless idleness",
                        "Redeeming time wisely (Ephesians 5:15–16; Hadith valuing youth and free time before old age/busyness) through community service, family support, and practical vocational skilling",
                        "Borrowing betting stakes until results arrive",
                        "Avoiding all household chores"
                    ),
                    correctIndex = 1,
                    explanation = "Both scripture and Hadith urge youths to guard free time productively through service, skill building, and moral vigilance."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q7",
                    scenario = "Comparing two prominent alumni from a Ugandan secondary school—one who rose rapidly via embezzling project funds before facing prison shame, and another who steadily built a modest, debt-free rural clinic trusted by three sub-counties—S4 leavers reflect on lasting success.",
                    question = "Which shared wisdom from Proverbs 22:1 / Matthew 7:24–27 and Qur'an 102 (At-Takathur) summarizes their reflection?",
                    options = listOf(
                        "Fast wealth regardless of method defines lifelong honor",
                        "A good name built on integrity, patient service, and clean conscience outlasts greedy accumulation—standing firm like a house built on rock",
                        "Public clinics cannot succeed without bribery",
                        "Moral character matters only after retirement"
                    ),
                    correctIndex = 1,
                    explanation = "True success rests on enduring integrity, truthful service, and clean conscience rather than hollow, short-lived illicit gain."
                )
            )
        )
    )
}
