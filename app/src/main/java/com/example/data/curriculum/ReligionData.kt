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
                    scenario = "In a mixed-faith boarding school in Jinja, a student leader proposes scheduling mandatory compound slashing every Friday at 1:30 PM, sparking complaints from Muslim students who attend Jumu'ah congregational prayers.",
                    question = "How should the school council resolve this while upholding Uganda's religious freedom principles?",
                    options = listOf(
                        "Force Muslim students to skip Jumu'ah",
                        "Reschedule general manual work to a neutral afternoon so Muslim (Jumu'ah), SDA (Saturday), and Sunday worshippers all observe their sacred duties peacefully",
                        "Ban all religious clubs in school",
                        "Exempt one group from all school duties permanently"
                    ),
                    correctIndex = 1,
                    explanation = "Respecting Friday Jumu'ah, Saturday Sabbath, and Sunday worship reflects Article 29 freedom of religion and interfaith harmony."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q2",
                    scenario = "During a CRE/IRE seminar in Mbarara, a student claims pre-colonial Ugandans had no concept of God until European and Arab arrivals introduced religion in the 19th century.",
                    question = "Which evidence from African Traditional Heritage refutes that claim?",
                    options = listOf(
                        "Pre-colonial kingdoms had no languages",
                        "Indigenous Ugandan communities already worshipped a Supreme Creator (Katonda, Ruhanga, Rubanga, Akuj) through thanksgiving and moral customs",
                        "Only kings knew how to pray",
                        "ATR worshipped only European statues"
                    ),
                    correctIndex = 1,
                    explanation = "African Traditional Religion deeply acknowledged one Supreme Creator above ancestors and spirits long before 1844."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q3",
                    scenario = "A Senior 1 pupil always sits in the front row at chapel or mosque singing loudly, yet secretly steals classmates' pens and mocks weaker peers in the dormitory.",
                    question = "What teaching from Amos 5:21–24 and Qur'an 107 (Al-Ma'un) directly confronts this behavior?",
                    options = listOf(
                        "Ritual prayers automatically excuse theft",
                        "God rejects outward worship divorced from justice, truthfulness, and kindness to the vulnerable",
                        "Only elders need to be honest",
                        "Songs matter more than character"
                    ),
                    correctIndex = 1,
                    explanation = "Both Prophet Amos and Surah Al-Ma'un warn that ritual acts are meaningless if accompanied by dishonesty and mistreating others."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q4",
                    scenario = "A new student preparing for her first IRE lesson asks which collection records the actual sayings and lived example of Prophet Muhammad (PBUH) to explain how to perform Salah and Zakat.",
                    question = "Which Islamic source works alongside the Holy Qur'an to guide daily practice?",
                    options = listOf("The Psalms", "The Hadith / Sunnah", "The Apocrypha", "The Lukiiko minutes"),
                    correctIndex = 1,
                    explanation = "While the Qur'an is Allah's revealed word, the Hadith/Sunnah preserves Prophet Muhammad's practices explaining how to perform worship."
                ),
                QuizQuestion(
                    id = "rel_s1_t1_q5",
                    scenario = "Before stepping onto the prayer mat for Dhuhr prayer in Mbale, Bilal washes his hands, mouth, nose, face, arms, head, and feet with clean tap water.",
                    question = "What is the religious purpose of performing Wudu before Salah?",
                    options = listOf(
                        "Physical cooling only",
                        "Ritual purification symbolizing inner cleanliness and readiness to stand respectfully before Allah",
                        "Paying Zakat charity",
                        "Ending Ramadan fasting"
                    ),
                    correctIndex = 1,
                    explanation = "Wudu is obligatory ritual ablution preparing body and mind in purity before Salah."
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
                    scenario = "During dry season in Lira, a group of youths sets bushfires along a shared stream bank to flush out edible rats, burning young mango seedlings and drying up the community spring.",
                    question = "Which pair of Christian and Islamic teachings directly challenges this environmental destruction?",
                    options = listOf(
                        "Human dominion means total destruction",
                        "Genesis 2:15 (caring for the garden) and Qur'an 30:41 / 2:30 (Khalifah trusteeship forbidding corruption on Earth)",
                        "Only desert plants matter",
                        "Stewardship forbids planting trees"
                    ),
                    correctIndex = 1,
                    explanation = "Both Genesis 2:15 and Qur'an 2:30/30:41 call humans responsible caretakers—not reckless destroyers—of ecosystems."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q2",
                    scenario = "In a Wakiso school, older students tease a refugee newcomer from South Sudan because of her accent and refuse to share lab benches with a boy who uses crutches.",
                    question = "Which scriptural principles condemn this exclusion and call for welcoming both learners?",
                    options = listOf(
                        "Galatians 3:28 and Qur'an 49:13 (equality across tribes/nations, condemning mockery in 49:11)",
                        "The Parable of the Lost Coin only",
                        "Laws banning refugees from school",
                        "Traditional warfare customs"
                    ),
                    correctIndex = 0,
                    explanation = "Galatians 3:28 and Surah Al-Hujurat (49:11–13) forbid ethnic mockery and affirm universal human equality."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q3",
                    scenario = "To honor her late grandfather, a S1 student joins her local mosque and church environmental drive to plant 50 avocado and Markhamia trees along the school compound.",
                    question = "In Islamic teaching, why is planting useful shade and fruit trees praised as 'Sadaqah Jariyah'?",
                    options = listOf(
                        "Trees earn tax refunds",
                        "It acts as continuous charity bringing spiritual reward whenever people, birds, or animals eat fruit or rest in its shade",
                        "It replaces daily Salah",
                        "Only rich people can plant trees"
                    ),
                    correctIndex = 1,
                    explanation = "Prophetic Hadith teaches that whenever humans or creatures benefit from a planted tree, it counts as ongoing charity (Sadaqah Jariyah)."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q4",
                    scenario = "A student argues that Genesis 1:28 ('subdue the earth and have dominion') gives factory owners permission to dump untreated dye waste straight into Lake Victoria.",
                    question = "How does proper biblical theology correct this misreading of 'dominion'?",
                    options = listOf(
                        "Lakes are not part of Earth",
                        "Biblical dominion means loving, responsible royal stewardship (like Genesis 2:15 'keep/protect'), not selfish exploitation",
                        "Factories have no moral rules",
                        "Fish do not matter in creation"
                    ),
                    correctIndex = 1,
                    explanation = "Dominion reflects God's caring governance ('tilling and keeping' in Gen 2:15), holding humans accountable for polluting water."
                ),
                QuizQuestion(
                    id = "rel_s1_t2_q5",
                    scenario = "Across pre-colonial Buganda and Bunyoro, clan members strictly refused to hunt or eat their specific clan totem animal (e.g., Lungfish, Colobus Monkey, Bushbuck) and protected ancestral sacred groves.",
                    question = "What positive environmental role did these African Traditional totems and taboos serve?",
                    options = listOf(
                        "Extinction of wildlife",
                        "Indigenous biodiversity conservation preventing over-hunting and protecting endangered habitats",
                        "Deforestation of all hills",
                        "Exporting ivory to Europe"
                    ),
                    correctIndex = 1,
                    explanation = "Clan totems and sacred-grove taboos functioned as effective traditional wildlife and forest conservation mechanisms."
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
                    scenario = "Sixteen-year-old Samuel shouts angrily at his elderly grandmother when she asks him to fetch water while he is scrolling on his phone, muttering impatiently that old people are slow.",
                    question = "Which specific Christian and Islamic scriptural injunctions does Samuel's impatience violate?",
                    options = listOf(
                        "Zakat and Baptism",
                        "Exodus 20:12 (Honor your father and mother) and Qur'an 17:23 (do not even say 'Uff' to parents/elders, speak graciously)",
                        "The Parable of the Mustard Seed",
                        "Rules on dietary fasting"
                    ),
                    correctIndex = 1,
                    explanation = "Exodus 20:12 and Surah Al-Isra (17:23–24) forbid even impatient sighs toward parents and elders, commanding gentle respect."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q2",
                    scenario = "Your best friend hands you a leaked Chemistry test paper inside the toilet ten minutes before class, whispering: 'If you are really my friend, copy these answers with me so we both pass.'",
                    question = "Based on religious friendship ethics (David & Jonathan / Abu Bakr's truthfulness), what should you do?",
                    options = listOf(
                        "Cheat together to prove loyalty",
                        "Refuse kindly, remind your friend that true friendship never destroys integrity, and urge them to return or ignore the leaked paper",
                        "Sell the leaked paper to classmates",
                        "Copy only half the answers"
                    ),
                    correctIndex = 1,
                    explanation = "Authentic friendship encourages righteousness and honesty rather than partnering in deceit."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q3",
                    scenario = "Two S1 girls stop speaking for three weeks after a false rumor spreads in the dormitory, and their clique urges one girl to pour cold water on the other's mattress at night.",
                    question = "Which practical step aligns with Matthew 5:23–24 and Qur'an 49:10 ('believers are siblings, so make peace')?",
                    options = listOf(
                        "Pour the cold water silently",
                        "Reject retaliation, meet calmly with a neutral peer mediator or matron, verify facts, and reconcile",
                        "Transfer schools immediately",
                        "Spread another rumor online"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture commands active peacemaking and refusing gossip or revenge so broken harmony is healed."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q4",
                    scenario = "In Luqman 31:18–19, a wise father counsels his teenage son on everyday manners while walking through town and talking to classmates.",
                    question = "Which personal character traits does Prophet/Sage Luqman emphasize for young people?",
                    options = listOf(
                        "Loud boasting and proud strutting",
                        "Humility—do not turn your cheek in arrogance, walk moderately, and lower your voice politely",
                        "Ignoring neighbors completely",
                        "Arguing aggressively with teachers"
                    ),
                    correctIndex = 1,
                    explanation = "Surah Luqman (31:18–19) specifically teaches youth humility, modesty in walking, and gentle, respectful speech."
                ),
                QuizQuestion(
                    id = "rel_s1_t3_q5",
                    scenario = "A Senior 1 boarder feels lonely because his parents live upcountry and cannot afford expensive snacks, making him tempted to join an older gang that shares stolen canteen money.",
                    question = "How should a school mentor advise him using Proverbs 13:20 and Islamic companionship Hadith?",
                    options = listOf(
                        "Join the gang temporarily until S2",
                        "Avoid corrupt companions ('he who walks with the wise grows wise') and join supportive Scripture Union/UMSA, sports, or study peers",
                        "Steal books instead of money",
                        "Quit school"
                    ),
                    correctIndex = 1,
                    explanation = "Companions shape destiny; choosing trustworthy study/faith clubs protects integrity through hard times."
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
                    scenario = "Eighteen-year-old Denis wins UGX 40,000 once at a neighborhood sports-betting shop and starts skipping afternoon vocational carpentry lessons, borrowing lunch fees from classmates to stake daily bets.",
                    question = "Which specific Christian and Islamic principles expose the danger of Denis's habit?",
                    options = listOf(
                        "Gambling builds carpentry skills",
                        "Proverbs 28:20 / 2 Thess 3:10 (patient honest work vs hasty wealth) and Qur'an 5:90 prohibiting Maysir (gambling)",
                        "The Parable of the Mustard Seed",
                        "Zakat requires betting"
                    ),
                    correctIndex = 1,
                    explanation = "Scripture promotes patient, skillful labor (2 Thess 3:10; Prov 28:20) and Islam explicitly forbids gambling/Maysir (Qur'an 5:90)."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q2",
                    scenario = "A hardware shop owner in Kampala delays paying his teenage casual loader for three months while using the shop's profits to buy a new luxury car, telling the worker to 'be patient forever.'",
                    question = "How do James 5:4 and Prophet Muhammad's Hadith evaluate the employer's delay?",
                    options = listOf(
                        "Employers owe workers nothing",
                        "Withholding earned wages cries out against injustice; Islam commands paying workers promptly ('before their sweat dries')",
                        "Wages are optional charity",
                        "Only civil servants get paid on time"
                    ),
                    correctIndex = 1,
                    explanation = "James 5:4 condemns defrauding laborers of wages, and Hadith teaches paying workers promptly before their sweat dries."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q3",
                    scenario = "A village maize-mill buyer secretly adjusts his weighing scale so every 100 kg sack brought by widows reads 92 kg, while selling the same sacks outward at full 100 kg.",
                    question = "Which two sacred passages directly condemn this market fraud?",
                    options = listOf(
                        "Psalm 23 and Surah Al-Fatihah",
                        "Proverbs 11:1 ('dishonest scales are an abomination') and Qur'an 83:1–3 (Surah Al-Mutaffifin condemning fraud in weights)",
                        "Matthew 14 and Surah Al-Fil",
                        "Genesis 1 and Acts 1"
                    ),
                    correctIndex = 1,
                    explanation = "Both Proverbs 11:1 and Surah Al-Mutaffifin (83:1–3) explicitly condemn falsifying weights and measures in trade."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q4",
                    scenario = "A successful Muslim businesswoman in Mbale calculates her net qualifying business savings held for one full lunar year at UGX 20,000,000 and sets aside 2.5% (UGX 500,000) to pay school fees for orphaned girls.",
                    question = "Which religious duty is she fulfilling, and what broader purpose does it serve?",
                    options = listOf(
                        "Riba; enriching banks",
                        "Zakat; purifying wealth and circulating resources to uplift vulnerable members of society",
                        "Sawm; fasting during Ramadan",
                        "Sabotage; hiding profits"
                    ),
                    correctIndex = 1,
                    explanation = "Paying 2.5% Zakat fulfills a core Islamic pillar while systematically uplifting the poor and orphans."
                ),
                QuizQuestion(
                    id = "rel_s2_t1_q5",
                    scenario = "A Senior 2 girl excels at tailoring and drawing dresses, but hides her sketchbook out of fear that classmates might laugh at vocational skills instead of office jobs.",
                    question = "What lesson from the Parable of the Talents (Matthew 25:14–30) should encourage her?",
                    options = listOf(
                        "Hide skills safely until retirement",
                        "Every skill—creative, technical, or academic—is entrusted by God to be practiced, developed, and used productively",
                        "Only academic lawyers have talents",
                        "Tailoring has no dignity"
                    ),
                    correctIndex = 1,
                    explanation = "Burying a gift in fear brings rebuke; developing practical talents with diligence honors God and serves society."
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
                    scenario = "A cultural historian preparing a museum timeline on Kampala's hills wants to place the three pioneer religious arrivals in exact chronological order from earliest to latest.",
                    question = "Which timeline order is historically accurate?",
                    options = listOf(
                        "White Fathers (1879) → CMS Anglicans (1877) → Islam (1844)",
                        "Islam via Sheikh Ahmed bin Ibrahim (1844) → CMS Anglicans (1877) → Catholic White Fathers (1879)",
                        "CMS Anglicans (1844) → Islam (1877) → White Fathers (1895)",
                        "All three arrived together in 1900"
                    ),
                    correctIndex = 1,
                    explanation = "Islam reached Buganda first in 1844, followed by CMS Anglican missionaries in 1877 and Catholic White Fathers in 1879."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q2",
                    scenario = "While touring Namugongo Martyrs' Shrine, S2 learners see a memorial monument to ~70 young Baganda converts who died in 1876 over refusing food slaughtered by non-Muslims and demanding Islamic purity, alongside the 1886 Christian Martyrs' Basilica.",
                    question = "What historical truth does honoring both 1876 and 1886 events demonstrate?",
                    options = listOf(
                        "Only one group ever faced persecution",
                        "Both early Muslim converts (1876) and Christian pages (1885–1887) courageously defended faith conscience over royal coercion",
                        "Kabaka Muteesa I invited White Fathers in 1844",
                        "Namugongo was built in 1995"
                    ),
                    correctIndex = 1,
                    explanation = "Both 1876 Muslim martyrs under Muteesa I and 1885–87 Christian martyrs under Mwanga II chose moral integrity over survival."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q3",
                    scenario = "In November 1885, royal head page Joseph Mukasa Balikuddembe bravely confronts Kabaka Mwanga II for ordering the murder of Bishop James Hannington in Busoga and warns the king against mistreating young pages.",
                    question = "What moral virtue exemplified by St. Joseph Mukasa Balikuddembe challenges modern Ugandan youth leaders?",
                    options = listOf(
                        "Silent flattery of corrupt bosses",
                        "Speaking truth to power courageously and protecting vulnerable youth regardless of personal risk",
                        "Fleeing the palace without warning anyone",
                        "Destroying printing presses"
                    ),
                    correctIndex = 1,
                    explanation = "Balikuddembe modeled prophetic moral courage—defending justice and protecting younger boys even at the cost of his life."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q4",
                    scenario = "In the 1940s, Ugandan Muslim families worried their children lacked modern secondary schools because most colonial schools were Christian-mission founded, prompting a prince on Kibuli Hill to unite Islamic education with science and English.",
                    question = "Who founded the Uganda Muslim Education Association (UMEA) in 1944 to bridge that gap?",
                    options = listOf("Alexander Mackay", "Prince Badru Kakungulu", "Apolo Kivebulaya", "Father Simeon Lourdel"),
                    correctIndex = 1,
                    explanation = "Prince Badru Kakungulu championed UMEA (1944) and Kibuli schools so Ugandan Muslims gained both secular and Islamic education."
                ),
                QuizQuestion(
                    id = "rel_s2_t2_q5",
                    scenario = "Apart from preaching sermons, Scottish missionary Alexander Mackay operated hand-printing presses producing Luganda reading primers and taught Baganda youths metalwork and carpentry at Natete.",
                    question = "How did missionary practical skills reshape Ugandan society long-term?",
                    options = listOf(
                        "They prevented writing in Luganda",
                        "They sparked mass literacy ('Abasomi'), indigenous Bible/book publishing, and modern artisanal trades",
                        "They closed Mengo Hospital",
                        "They banned carpentry"
                    ),
                    correctIndex = 1,
                    explanation = "Printing and technical training empowered Ugandans to read, write, translate scriptures, and enter skilled trades."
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
                    scenario = "At a busy taxi park in Masaka, an angry crowd surrounds a young man accused of snatching a phone and begins gathering dry grass and car tyres to set him ablaze before police arrive.",
                    question = "Which moral and legal principles demand halting the crowd immediately?",
                    options = listOf(
                        "Mob justice is faster than courts",
                        "Sanctity of life (Exodus 20:13 / Qur'an 5:32) and the non-derogable constitutional right to a fair court hearing (Art. 28/44)",
                        "Tyres help police investigate",
                        "Amos 5 encourages mob violence"
                    ),
                    correctIndex = 1,
                    explanation = "Every suspect deserves a fair trial; killing on suspicion violates divine law against murder and Uganda's Constitution."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q2",
                    scenario = "During a school disciplinary hearing, the Head Prefect's younger cousin is caught breaking the exact same dining-hall rule for which another S2 boy was suspended last week, and the prefect begs the committee to hide his cousin's name.",
                    question = "Which specific Qur'anic and Biblical standards does hiding his cousin's offense violate?",
                    options = listOf(
                        "Quarrying laws",
                        "Qur'an 4:135 (stand firmly for justice even against close kin) and Micah 6:8 / Exodus 23:2–3 (impartial justice without favoritism)",
                        "Genesis 1 stewardship",
                        "Fasting rules"
                    ),
                    correctIndex = 1,
                    explanation = "Both Surah An-Nisa (4:135) and Old Testament law prohibit bending justice to favor relatives or powerful friends."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q3",
                    scenario = "Newly elected school prefects in Gulu debate their powers: one suggests punishing S1 students with midnight frog-jumps to show authority, while another proposes listening sessions, joint compound clean-ups, and clear fair rules.",
                    question = "Whose approach reflects Jesus' model in Mark 10:42–45 and the Islamic Hadith 'leader as servant'?",
                    options = listOf(
                        "The midnight frog-jump proposal",
                        "The listening, fair-rule, and participatory service approach",
                        "Confiscating junior students' sugar",
                        "Refusing to meet S1 learners"
                    ),
                    correctIndex = 1,
                    explanation = "Servant leaders avoid harsh tyranny and build trust through fairness, respect, and example."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q4",
                    scenario = "In a neighborhood where wealthy landowners attend church and mosque weekly while underpaying poor farm casuals and encroaching on widows' boundary lines, an RE teacher reads Amos 5:11–24.",
                    question = "What central prophetic message from Amos applies directly to this neighborhood?",
                    options = listOf(
                        "Increase choir volume to cover injustice",
                        "God despises worship offered by oppressors unless justice rolls like a river and fair treatment reaches the poor",
                        "Poor people should never own land",
                        "Prayer replaces paying workers"
                    ),
                    correctIndex = 1,
                    explanation = "Amos confronted Israel's elites for empty religious ritual paired with exploiting the poor and corrupting courts."
                ),
                QuizQuestion(
                    id = "rel_s2_t3_q5",
                    scenario = "Your school's faith-based community club has one Saturday afternoon free and wants to model Matthew 25:35–40 ('whatever you did for one of the least of these...') in the surrounding parish.",
                    question = "Which activity best expresses selfless community service?",
                    options = listOf(
                        "Holding a private party only for club officials",
                        "Slashing tall grass around an elderly widow's home, clearing the public borehole drain, and collecting spare clothes for needy pupils",
                        "Posting selfies criticizing village roads",
                        "Charging neighbors to enter church"
                    ),
                    correctIndex = 1,
                    explanation = "Practical compassion for vulnerable neighbors directly fulfills Matthew 25 and Islamic Sadaqah service."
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
                    scenario = "In a rural district, a father pressures his 15-year-old Senior 2 daughter to drop out and marry an older trader who offered eight cows, arguing that culture allows early marriage once a girl reaches puberty.",
                    question = "Which legal and religious principles must community elders and faith leaders invoke to stop this marriage?",
                    options = listOf(
                        "Eight cows make any marriage valid",
                        "Uganda's Constitution (Art. 31 minimum age 18 & free adult consent) alongside religious teachings protecting children's education, health, and unforced consent",
                        "Girls should stop school at 14",
                        "Fathers decide without consulting the daughter"
                    ),
                    correctIndex = 1,
                    explanation = "Both Article 31 of Uganda's Constitution (minimum age 18, free consent) and religious ethics forbid coerced child marriage."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q2",
                    scenario = "After three years of marriage, an argument turns violent and a husband tells his wife: 'I paid cows to your father at the Kuhingira, so I bought you and can beat you whenever I want!'",
                    question = "How do religious ethics and Ugandan constitutional jurisprudence refute his claim?",
                    options = listOf(
                        "Bridewealth gives unlimited ownership",
                        "Christian (Eph 5:25) and Islamic (Qur'an 4:19) ethics demand loving kindness and forbid cruelty, while traditional gifts honor family alliance—never human purchase",
                        "Only civil marriages prohibit beating",
                        "Parents must refund cows immediately"
                    ),
                    correctIndex = 1,
                    explanation = "Neither scripture nor lawful Ugandan custom turns marriage gifts into ownership; both faiths and Ugandan law condemn domestic violence."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q3",
                    scenario = "Before finalizing a Nikah ceremony in Iganga, the Sheikh stops to privately ask the bride if anyone forced her to accept the marriage and verifies that the Mahr agreed in the contract goes directly to her—not her uncle.",
                    question = "Why are these two checks essential in Islamic marriage law?",
                    options = listOf(
                        "Because uncles receive all Mahr",
                        "Because Islam requires the bride's free consent for a valid Nikah and assigns Mahr strictly to her as personal honor and security (Qur'an 4:4)",
                        "To delay wedding meals",
                        "To eliminate witnesses"
                    ),
                    correctIndex = 1,
                    explanation = "Islamic law invalidates coerced marriages and guarantees Mahr as the bride's exclusive right under Surah An-Nisa 4:4."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q4",
                    scenario = "Before announcing an engagement, two university graduates in Kampala visit a health clinic together for HIV, Hepatitis B, and sickle-cell trait testing alongside attending church/mosque pre-marital counseling.",
                    question = "What responsible marriage principle does their preparation demonstrate?",
                    options = listOf(
                        "Lack of trust in God",
                        "Prudent stewardship—protecting future spouse and children's health while building open communication before marriage",
                        "Violating traditional privacy",
                        "Replacing wedding vows"
                    ),
                    correctIndex = 1,
                    explanation = "Medical transparency and counseling reflect genuine love, honesty, and protection of future family well-being."
                ),
                QuizQuestion(
                    id = "rel_s3_t1_q5",
                    scenario = "Whenever small financial disagreements arise between Peter and Sarah, Sarah's elders advise calling neutral respected relatives/pastors from both sides early rather than filing immediate divorce or fighting.",
                    question = "Which specific scriptural conflict-resolution approach does this mirror?",
                    options = listOf(
                        "Total isolation",
                        "Qur'an 4:35 (appointing one arbitrator from his family and one from hers to seek reconciliation) and Matthew 18 peaceful mediation",
                        "Publicly insulting the spouse on social media",
                        "Abandoning the children"
                    ),
                    correctIndex = 1,
                    explanation = "Surah An-Nisa 4:35 prescribes calm family mediation from both sides to heal marital disputes early."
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
                    scenario = "Sixteen-year-old Grace learns she was born with HIV after missing clinic visits; fearful of ridicule at her boarding school, she considers throwing away her ART pills so nobody sees her taking them.",
                    question = "How should a compassionate Christian or Muslim peer mentor counsel Grace?",
                    options = listOf(
                        "Tell her prayer alone replaces medicine",
                        "Reassure her that HIV is no shame or curse (John 9:3), encourage strict daily ART adherence for a healthy future, and help arrange confidential school-nurse storage",
                        "Announce her status during assembly",
                        "Advise her to stop schooling"
                    ),
                    correctIndex = 1,
                    explanation = "Rejecting stigma and combining spiritual comfort with confidential daily ART adherence saves life and preserves education."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q2",
                    scenario = "At an end-of-term party near town, older cousins pass around fruit-flavored shisha and local gin, insisting: 'Scripture only bans getting roaring drunk—one shisha puff relaxes you before exams.'",
                    question = "Which scriptural and health truths refute their claim?",
                    options = listOf(
                        "Shisha improves lung oxygen capacity",
                        "Proverbs 23:29–35 and Qur'an 2:195 / 5:90 warn against self-harm and intoxicants that addict and impair reason; shisha delivers concentrated toxins and nicotine",
                        "Scripture encourages teenage drinking",
                        "Exams require alcohol"
                    ),
                    correctIndex = 1,
                    explanation = "Intoxicants and addictive tobacco/shisha damage organs and self-control, contradicting both biblical stewardship of the body and Islamic prohibition of Khamr."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q3",
                    scenario = "An older wealthy motorist frequently waits outside a girls' school gate offering free rides, expensive smartphones, and pocket money to S3 girls in exchange for 'private weekend visits.'",
                    question = "Which moral and legal response best protects the learners?",
                    options = listOf(
                        "Accepting the gifts discreetly",
                        "Firmly refusing grooming ('flee sexual immorality' 1 Cor 6:18 / Qur'an 17:32) and reporting the adult predator to school administration and Police CFPU / Sauti 116",
                        "Using the phone only during holidays",
                        "Blaming the targeted girls"
                    ),
                    correctIndex = 1,
                    explanation = "Transactional grooming exploits minors (defilement under Ugandan law) and violates both biblical and Qur'anic sexual boundaries."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q4",
                    scenario = "Two weeks before UCE mocks, a Senior 4 student feels panic attacks and insomnia; a friend suggests smoking marijuana ('njaga') at night 'to stay calm and memorize faster.'",
                    question = "What healthy, faith-aligned stress strategy actually helps exam readiness?",
                    options = listOf(
                        "Smoking marijuana every evening",
                        "Structured revision breaks, brisk exercise, 7–8 hours sleep, prayer/dhikr, and talking to a school counselor",
                        "Drinking strong local spirits",
                        "Skipping meals completely"
                    ),
                    correctIndex = 1,
                    explanation = "Cannabis impairs short-term memory needed for exams; balanced rest, physical exercise, mentorship, and prayer restore focus safely."
                ),
                QuizQuestion(
                    id = "rel_s3_t2_q5",
                    scenario = "During a village sensitization meeting in Bushenyi, a speaker falsely claims that HIV spreads when church or mosque members share benches or shake hands.",
                    question = "How does combining basic Biology with religious compassion counter this dangerous myth?",
                    options = listOf(
                        "Ban handshakes permanently",
                        "Clarify HIV only transmits via specific body fluids (unprotected sex, unscreened blood, mother-to-child without EMTCT) while upholding Galatians 6:2 compassionate fellowship",
                        "Build separate churches for patients",
                        "Stop HIV testing"
                    ),
                    correctIndex = 1,
                    explanation = "Accurate medical education destroys irrational fear so communities welcome and support people living with HIV."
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
                    scenario = "During a local council election in a Ugandan town, a candidate urges his congregation: 'Never vote for or buy food from anyone belonging to the rival denomination—they are enemies of God!'",
                    question = "Which painful chapter of Ugandan history warns against mixing partisan politics with religious hatred like this?",
                    options = listOf(
                        "The 1955 Namirembe Agreement",
                        "The 1888–1892 Buganda Religious Wars between Wa-Fransa, Wa-Inglesa, and Muslim factions",
                        "The 1997 UPE launch",
                        "The 1903 cotton introduction"
                    ),
                    correctIndex = 1,
                    explanation = "Between 1888 and 1892, politicized religious factions fought destructive civil wars in Buganda, teaching Uganda to reject sectarian division."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q2",
                    scenario = "A school kitchen ensures pork and non-halal meat are never mixed with vegetarian or halal-slaughtered meals, while Christian clubs adjust choir rehearsal times so Muslim friends join community tree planting.",
                    question = "Which Islamic and Christian teachings support this everyday school accommodation?",
                    options = listOf(
                        "Forced uniformity",
                        "Qur'an 5:48 ('compete in good deeds') and Romans 12:18 / Luke 10:25–37 (living peaceably and caring practically across religious lines)",
                        "Stopping community projects",
                        "Closing dining halls"
                    ),
                    correctIndex = 1,
                    explanation = "Respecting dietary conscience while collaborating on common good turns scriptural tolerance into real friendship."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q3",
                    scenario = "An online preacher recruits S3 teenagers by telling them to burn their textbooks, cut off parents of different denominations, and obey only his secret compound rules.",
                    question = "How should trained RE students recognize and respond to this dangerous group?",
                    options = listOf(
                        "Obey without asking parents",
                        "Identify hallmarks of destructive cultism/extremism (isolation from family, anti-education, hate), seek counsel from mainstream IRCU clergy/parents, and stay in school",
                        "Invite classmates to drop out too",
                        "Avoid reading actual scripture"
                    ),
                    correctIndex = 1,
                    explanation = "Mainstream Christianity and Islam honor parents, seek knowledge, and engage openly—never trapping youth in isolated cults."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q4",
                    scenario = "Ahead of tense national elections, Archbishop, Mufti, Cardinal, and Born-Again leaders stand together on national television urging youth to reject violence and demand peaceful dialogue.",
                    question = "Which Ugandan interfaith umbrella body brings these diverse faith heads together?",
                    options = listOf("UNEB", "Inter-Religious Council of Uganda (IRCU)", "NEMA", "KCCA"),
                    correctIndex = 1,
                    explanation = "IRCU unites major Ugandan Christian and Muslim institutions to promote peace, health, and national unity."
                ),
                QuizQuestion(
                    id = "rel_s3_t3_q5",
                    scenario = "A Senior 3 pupil asks whether a Christian or Muslim student must compromise their core beliefs to participate peacefully in an interfaith school debate.",
                    question = "What does authentic Interfaith Dialogue actually ask of participants?",
                    options = listOf(
                        "Abandoning your own sacred books",
                        "Holding your faith sincerely while listening respectfully to others, seeking shared moral action without coercion (Qur'an 2:256)",
                        "Debating only to mock rivals",
                        "Banning prayer altogether"
                    ),
                    correctIndex = 1,
                    explanation = "Dialogue does not erase differences; it fosters honest mutual respect and cooperation for the common good."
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
                    scenario = "During a village council debate in Soroti, a parliamentary aspirant distributes bars of soap and UGX 5,000 notes at night, while a devout Christian and Muslim youth group holds a civic literacy session urging voters to examine candidates' honesty and community track records.",
                    question = "Which religious principles justify the youth group's stand against vote-buying?",
                    options = listOf(
                        "Soap is forbidden in scripture",
                        "Exodus 23:8 & Hadith cursing bribery (both giver and taker), plus Amanah (public leadership is a sacred trust, not for sale)",
                        "Romans 13 forbids voting",
                        "Shura means accepting small cash gifts"
                    ),
                    correctIndex = 1,
                    explanation = "Vote-buying is a bribe that blinds judgment (Ex 23:8) and betrays public trust (Amanah), harming future clinics and schools."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q2",
                    scenario = "A young accountant at a Ugandan district office is ordered by her boss to sign a payment voucher for a bridge that was never built, with threats of firing if she refuses.",
                    question = "Which specific Christian and Islamic principles empower her ethical refusal?",
                    options = listOf(
                        "Mark 12:17 requires obeying corrupt bosses silently",
                        "Acts 5:29 ('obey God rather than human beings' when ordered to sin) and Qur'an 4:58 / 4:135 (upholding Amanah trust and truth regardless of pressure)",
                        "The Parable of the Sower",
                        "Zakat exemption"
                    ),
                    correctIndex = 1,
                    explanation = "Civic respect never excuses fraud; Acts 5:29 and Surah An-Nisa 4:58 require refusing unlawful embezzlement and alerting oversight bodies."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q3",
                    scenario = "When planning how to spend the Student Council's annual levy, the newly elected Head Boy locks himself in an office and decides alone to buy luxury blazers for prefects while classrooms lack drinking-water tanks.",
                    question = "Which Islamic and servant-leadership standard has the Head Boy ignored?",
                    options = listOf(
                        "Wudu ablution",
                        "Shura (mutual consultation with elected student representatives, Qur'an 3:159 & 42:38) and servant accountability",
                        "Monogamy",
                        "Tithing"
                    ),
                    correctIndex = 1,
                    explanation = "Shura obliges leaders to consult citizens/students transparently rather than acting selfishly behind closed doors."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q4",
                    scenario = "A Christian shopkeeper in Fort Portal keeps two separate sales books: a real book for himself and a fake under-reported book to evade URA income taxes, claiming 'tax money is for Caesar, not believers.'",
                    question = "How does Jesus' teaching in Mark 12:17 and Paul's letter in Romans 13:6–7 directly correct his excuse?",
                    options = listOf(
                        "Shopkeepers are exempt from taxes",
                        "Believers are explicitly commanded to pay lawful civic taxes honestly ('Give to Caesar what is Caesar's') to fund shared roads and clinics",
                        "Only non-believers pay VAT",
                        "Tax evasion is a form of tithing"
                    ),
                    correctIndex = 1,
                    explanation = "Mark 12:17 and Romans 13:6–7 uphold honest tax compliance as a moral civic duty alongside devotion to God."
                ),
                QuizQuestion(
                    id = "rel_s4_t1_q5",
                    scenario = "A Head Teacher interviewing three candidates for a vacant Chemistry post hires his unqualified nephew instead of a top-scoring applicant from another region.",
                    question = "Why do religious ethics condemn nepotism in public and school recruitment?",
                    options = listOf(
                        "Relatives should never teach",
                        "It breaks Amanah (entrusting duties to the most qualified — Qur'an 4:58) and violates fairness/equality (Leviticus 19:15; Art. 21)",
                        "Chemistry needs no qualifications",
                        "Nepotism improves exam scores"
                    ),
                    correctIndex = 1,
                    explanation = "Both Qur'an 4:58 and Biblical justice require appointing qualified merit-based candidates without tribal or family bias."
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
                    scenario = "A panicked message circulates on a Kampala parents' WhatsApp group claiming without proof that a rival school's science teacher poisoned canteen water, and one parent urges everyone to forward it immediately.",
                    question = "Which specific Qur'anic and Biblical rules govern how a responsible learner or parent must react?",
                    options = listOf(
                        "Forward first so police see it",
                        "Qur'an 49:6 (verify news before spreading it lest innocent people suffer) and Exodus 20:16 (do not bear false witness)",
                        "Add extra rumors to scare pupils",
                        "Close all school taps forever"
                    ),
                    correctIndex = 1,
                    explanation = "Surah Al-Hujurat 49:6 and the Ninth Commandment prohibit spreading unverified claims that injure reputations and spark panic."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q2",
                    scenario = "A teenage diabetic patient in Mbale is told by a self-styled prophet to throw away her hospital insulin injections and rely solely on buying 'blessed water,' putting her life in critical coma danger.",
                    question = "How does sound Christian and Islamic theology view hospital medicine alongside prayer?",
                    options = listOf(
                        "Medicine shows lack of faith",
                        "God grants healing both through prayer and medical science (Ecclesiasticus 38; Hadith 'Seek medical treatment, for Allah created a cure'); abandoning vital medicine is reckless",
                        "Doctors are enemies of God",
                        "Insulin violates dietary laws"
                    ),
                    correctIndex = 1,
                    explanation = "Both faith traditions honor medical science as God's instrument for healing alongside sincere prayer."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q3",
                    scenario = "During a school blood-donation drive organized with Uganda Blood Transfusion Services, S4 students debate whether donating a pint of blood or voluntarily donating a kidney to a dying sibling violates body integrity.",
                    question = "How do mainstream bioethics, John 15:13, and Qur'an 5:32 evaluate safe, voluntary non-commercial donation?",
                    options = listOf(
                        "As forbidden mutilation",
                        "As a noble act of compassion ('whoever saves one life saves all humanity' / sacrificial neighborly love) provided consent is free and donor health is protected",
                        "Only legal if sold for high cash",
                        "Only permitted for doctors"
                    ),
                    correctIndex = 1,
                    explanation = "Voluntary, non-commercial blood and medically safe organ donation uphold the sanctity of saving human life, while selling organs is condemned."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q4",
                    scenario = "A group of S4 students creates an anonymous social-media meme page mocking a teacher's clothing and posting embarrassing photos of a classmate without consent.",
                    question = "Which moral concepts condemn this online behavior even if the creators hide behind fake usernames?",
                    options = listOf(
                        "Digital citizenship and entrepreneurship",
                        "Cyberbullying, backbiting (Gheebah, Qur'an 49:12), and violating human dignity—accountable before God even when anonymous",
                        "Freedom of education",
                        "Shura consultation"
                    ),
                    correctIndex = 1,
                    explanation = "Anonymity never removes moral accountability; mocking others violates Gheebah prohibitions and Christian love of neighbor."
                ),
                QuizQuestion(
                    id = "rel_s4_t2_q5",
                    scenario = "Instead of writing his own History essay, a learner uses an AI chatbot to generate the entire assignment and submits it under his name without reading or citing it.",
                    question = "Why does submitting unacknowledged AI-generated work violate religious study ethics?",
                    options = listOf(
                        "Computers are morally sinful",
                        "It is academic dishonesty (stealing unearned credit) and wastes the opportunity to develop one's God-given intellect (Mat 25)",
                        "History cannot be typed",
                        "AI only works for Mathematics"
                    ),
                    correctIndex = 1,
                    explanation = "Honesty and stewardship of one's mind demand genuine personal effort rather than deceptive shortcuts."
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
                    scenario = "Two weeks after losing his mother, a Senior 4 candidate in Kabale still breaks into tears during prep, and an insensitive prefect scolds him: 'Real believers never cry—stop acting weak or God will punish you!'",
                    question = "Which scriptural truths correct the prefect's harsh rebuke and support healthy grieving?",
                    options = listOf(
                        "Grieving is always sinful",
                        "John 11:35 ('Jesus wept' at Lazarus' tomb) and Prophet Muhammad weeping at his son Ibrahim's death—proving tears reflect love, not weak faith",
                        "Orphans should leave boarding school",
                        "Ignore bereaved friends completely"
                    ),
                    correctIndex = 1,
                    explanation = "Both Jesus and Prophet Muhammad wept openly in bereavement, validating compassionate grief alongside hopeful endurance (Sabr)."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q2",
                    scenario = "After poor Senior 4 mock marks in Physics, Kato becomes deeply depressed, tells his roommate 'my life is finished', and stops eating for three days.",
                    question = "What immediate ethical and practical duty does Kato's roommate have?",
                    options = listOf(
                        "Keep Kato's hopeless words a total secret",
                        "Stay close supportively, remind him that one exam never defines his God-given worth (Jer 29:11 / Qur'an 94:5), and alert the school matron, chaplain/imam, or counselor immediately",
                        "Laugh at his mock grade",
                        "Advise him to run away from school"
                    ),
                    correctIndex = 1,
                    explanation = "Signs of severe despair require immediate compassionate presence, hopeful affirmation, and adult/counselor intervention to protect life."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q3",
                    scenario = "Senior 4 leaver Namukasa scores top marks in Agriculture and Fine Art and dreams of launching an eco-friendly organic farming and packaging business, but relatives mock her: 'Why not force Medicine or Law like your cousin?'",
                    question = "How does the religious concept of 'Vocation' help Namukasa make a wise career decision?",
                    options = listOf(
                        "Only medicine and law glorify God",
                        "Vocation honors every honest skill (Hadith: 'best people are most beneficial to others'; Col 3:23), guiding her to align genuine talents with community need",
                        "Relatives must pick every career",
                        "Farming lacks moral dignity"
                    ),
                    correctIndex = 1,
                    explanation = "True vocation matches personal strengths with meaningful service across agriculture, crafts, engineering, health, or teaching."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q4",
                    scenario = "In a UCE Religious Education exam scenario about two brothers fighting over their deceased father's small plot of land, one candidate writes only three lines of Bible verses without explaining how the brothers should settle the land dispute.",
                    question = "Why will that answer lose high-level UCE competency marks?",
                    options = listOf(
                        "Bible verses are not allowed in CRE",
                        "UCE competency questions require applying religious principles directly to analyze the dilemma and propose practical, lawful, reconciliatory solutions",
                        "Essays must copy whole chapters",
                        "Land disputes have no moral aspect"
                    ),
                    correctIndex = 1,
                    explanation = "UCE competency assessment tests applied ethical reasoning—connecting sacred teachings to realistic local action."
                ),
                QuizQuestion(
                    id = "rel_s4_t3_q5",
                    scenario = "A family in Arua loses its small shop in an electrical fire, leaving the parents anxious about next term's fees, yet neighbors bring food and encourage them with Qur'an 94:5–6 and Romans 8:28.",
                    question = "What combined message of hope and community action sustains the family through this crisis?",
                    options = listOf(
                        "Fire proves neighbors are cursed",
                        "Spiritual assurance that 'with hardship comes ease' paired with practical neighborly solidarity ('Munno Mukabi') to rebuild step by step",
                        "Waiting passively without planning",
                        "Blaming school teachers"
                    ),
                    correctIndex = 1,
                    explanation = "Authentic faith pairs resilient trust in God's comfort with generous, practical community assistance."
                )
            )
        )
    )
}
