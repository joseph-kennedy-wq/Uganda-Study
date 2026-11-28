package com.example.data.curriculum

object EnglishData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "eng_s1_t1",
            subjectId = "english",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Personal Life, Family & School Communication",
            competency = "Communicate effectively in spoken and written English about personal identity, family heritage, and school routines using accurate noun classes, pronouns, present tenses, and informal letter conventions.",
            textbookSource = "NCDC English Language Learner's Book S1 (Ch. 1–2) • Fountain Integrated English S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Nouns, Pronouns & Simple Present Tense",
                    overview = "Standard Uganda Lower Secondary textbooks classify nouns into Common, Proper, Collective, Abstract, Countable, and Uncountable nouns. Accurate subject-verb agreement with third-person singular subjects is foundational for all Senior 1 composition.",
                    keyPoints = listOf(
                        "Proper nouns name specific people, institutions, rivers, and districts (e.g., Makerere University, River Nile, Mbale) and always begin with a capital letter.",
                        "Uncountable nouns common in Ugandan errors—such as advice, information, luggage, equipment, furniture, and chalk—never take plural '-s' or 'a/an' (use 'a piece of advice', 'some equipment').",
                        "Collective nouns take a singular verb when acting as one unit ('The staff is meeting now') and plural when members act individually ('The committee disagree among themselves').",
                        "Simple present tense uses base verb + '-s/-es' for he/she/it ('The bursar opens the office at 8:00 a.m.') and expresses habits, timetables, and scientific truths."
                    ),
                    workedExample = "Incorrect: 'The headteacher gave us good advices and three furnitures for the dormitory.' -> Corrected: 'The headteacher gave us good advice (or pieces of advice) and three pieces of furniture for the dormitory.'",
                    ugandaContext = "In S1 assembly introductions and dormitory inventories across Ugandan boarding schools, distinguishing countable ('mattresses, jerrycans') from uncountable ('luggage, bedding, advice') prevents common UCE grammar errors."
                ),
                SummarySection(
                    heading = "Informal Letters & School Diary Entries",
                    overview = "Informal letters maintain personal bonds with parents, guardians, and peers. Ugandan examination boards assess five structural components plus cohesive paragraphing.",
                    keyPoints = listOf(
                        "Layout: Writer's address (top right, indented or block style, e.g., P.O. Box 142, Lira), Date directly below (12th March, 2026), Salutation on the left ('Dear Auntie Grace,'), Body paragraphs, Complementary close ('Your loving nephew,'), and first name signature.",
                        "Topic sentences open each body paragraph with one clear theme: e.g., Paragraph 1 (greeting & health), Paragraph 2 (academic progress & subjects), Paragraph 3 (co-curricular life & request).",
                        "Use polite modal requests ('Could you kindly send...', 'I would be grateful if...') rather than blunt commands when addressing elders.",
                        "Avoid SMS abbreviations ('u', 'coz', 'pliz') and vernacular code-switching inside formal English compositions."
                    ),
                    workedExample = "Closing check: 'Dear Uncle Peter,' pairs with 'Your affectionate niece, / Namukasa Joy.' Never write 'Yours faithfully,' in a personal family letter, and never put an apostrophe in 'Yours'.",
                    ugandaContext = "Boarding learners in schools from Arua to Kabale write mid-term letters requesting school requirements, explaining club projects, and sharing termly report feedback."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Uncountable Noun", "A noun that cannot be counted individually and takes no plural '-s' (e.g., luggage, advice, equipment, information)."),
                KeyTerm("Collective Noun", "A singular noun naming a group of people, animals, or things (e.g., staff, herd, congregation, fleet)."),
                KeyTerm("Salutation", "The opening greeting of a letter placed on the left margin after the date."),
                KeyTerm("Topic Sentence", "The sentence in a paragraph that states its central controlling idea.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s1_t1_q1",
                    scenario = "During a Senior 1 peer-editing workshop in Gulu, Acheng reads out her opening paragraph for a school newsletter profile: 'Before I boarded the bus from Gulu to Kampala, my father bought three new metal furnitures for my hostel room, packed my heavy luggages, and gave me several useful advices about budgeting.' Three classmates suggest corrections, but two of them mistakenly alter countable nouns or confuse verb and noun forms.",
                    question = "Which revision corrects ALL uncountable noun and verb-noun errors in Acheng's sentence without introducing new grammatical mistakes?",
                    options = listOf(
                        "My father bought three new pieces of furniture for my hostel room, packed my heavy luggage, and gave me some useful advice about budgeting.",
                        "My father bought three new furniture for my hostel room, packed my heavy luggages, and gave me several useful advise about budgeting.",
                        "My father bought three new pieces of furnitures for my hostel room, packed my heavy luggage, and gave me a useful advice about budgeting.",
                        "My father bought three new items of furniture for my hostel room, packed my heavy baggages, and gave me useful advices about budgeting."
                    ),
                    correctIndex = 0,
                    explanation = "'Furniture', 'luggage', 'baggage', and 'advice' are uncountable nouns in standard English: they never take plural '-s' or 'a/an'. Use partitives ('three pieces of furniture') and quantifiers ('some useful advice'); note that 'advise' is a verb, whereas 'advice' is the noun."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q2",
                    scenario = "Kato, an S1 dormitory prefect at a boarding school in Masaka, wants to thank his grandmother for paying his termly fees while politely requesting UGX 45,000 for a geometric set and rubber boots before next week's agriculture practical. He has already placed his school box address and date at the top right, but he is unsure how to balance warmth, respect, and formal layout conventions.",
                    question = "Which combination of salutation, polite request phrasing, and subscription meets all NCDC informal letter standards?",
                    options = listOf(
                        "'Dear Madam,' / 'Send me 45,000 shillings quickly.' / 'Yours faithfully, Kato Brian'",
                        "'Dear Grandmother,' / 'Could you kindly assist me with UGX 45,000 for my practical requirements?' / 'Your loving grandson, Kato'",
                        "'Dear Grandmother,' / 'I command you to send UGX 45,000.' / 'Your's sincerely, Kato'",
                        "'To My Grandmother,' / 'Could you please send UGX 45,000?' / 'Yours affectionate, Kato B.'"
                    ),
                    correctIndex = 1,
                    explanation = "Family letters require a warm personal salutation ('Dear Grandmother,'), respectful modal request ('Could you kindly...'), an affectionate closing without an apostrophe in 'Your/Yours' ('Your loving grandson,'), and a first name."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q3",
                    scenario = "On the Senior 1 noticeboard in Jinja, the class secretary drafted a schedule announcement: 'Every Tuesday at 4:00 p.m., the debating club meet in the main hall while our patron observe the speakers. Afterwards, the executive committee disagree among themselves on which motion goes to the district finals.' Your English teacher notes that one collective noun acts as a single unit while the other acts as divided individuals.",
                    question = "Which edit makes subject-verb agreement accurate across all three clauses?",
                    options = listOf(
                        "Change 'meet' to 'meets', 'observe' to 'observes', and keep 'disagree' as plural because committee members act individually.",
                        "Change 'meet' to 'meets', 'observe' to 'observes', and change 'disagree' to 'disagrees'.",
                        "Keep 'meet' plural, change 'observe' to 'observes', and change 'disagree' to 'disagrees'.",
                        "Change 'meet' to 'meeting', 'observe' to 'observed', and 'disagree' to 'disagreeing'."
                    ),
                    correctIndex = 0,
                    explanation = "'The debating club' acts as a single unified body ('meets'), and 'our patron' is third-person singular ('observes'). However, 'disagree among themselves' explicitly shows individual members acting separately, so plural 'disagree' is correct."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q4",
                    scenario = "During an introductory oral-to-written task on Ugandan heritage, Namono writes: 'my uncle works near lake kyoga in serere district, and every april our entire clan travels east to celebrate at the river mpologoma bridge.' Her deskmate reminds her that common kinship words without a person's name stay lowercase unless they start a sentence, whereas specific geographical and calendar nouns must be capitalized.",
                    question = "Which edited version follows capitalization rules for common versus proper nouns with 100% accuracy?",
                    options = listOf(
                        "My Uncle works near Lake Kyoga in Serere district, and every April our entire Clan travels east to celebrate at the River Mpologoma bridge.",
                        "My uncle works near lake Kyoga in Serere District, and every april our entire clan travels east to celebrate at River Mpologoma Bridge.",
                        "My uncle works near Lake Kyoga in Serere District, and every April our entire clan travels east to celebrate at the River Mpologoma bridge.",
                        "My uncle works near Lake Kyoga in serere District, and every April our entire clan travels East to celebrate at river Mpologoma bridge."
                    ),
                    correctIndex = 2,
                    explanation = "'My' starts the sentence; 'uncle' and 'clan' are common nouns here; specific named places (Lake Kyoga, Serere District, River Mpologoma) and months (April) are proper nouns, while compass direction 'east' and generic 'bridge' remain lowercase."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q5",
                    scenario = "Okello submitted a 140-word mid-term letter to his guardian in Arua. His entire body consists of one unbroken 12-line paragraph jumping from dormitory hygiene to his Mathematics test score, back to a request for soap, and ending with greetings to his cousin. Even though his spelling is accurate, his composition score dropped sharply under organization and paragraphing.",
                    question = "Which restructuring plan best fixes Okello's letter while preserving every piece of information?",
                    options = listOf(
                        "Delete the date and address so the body fits inside three short sentences on one half-page.",
                        "Group related ideas into three distinct body paragraphs—(1) greetings & school adjustment, (2) academic progress, (3) welfare needs & polite request—each opening with a clear topic sentence.",
                        "Join all four subjects with semicolons inside a single long paragraph so no transition words are needed.",
                        "Move greetings to the postscript (P.S.) and replace all nouns with pronouns to shorten the text."
                    ),
                    correctIndex = 1,
                    explanation = "UCE paragraphing marks reward thematic unity: one main topic per paragraph introduced by a clear topic sentence, progressing logically from personal greetings to academics and specific requests."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q6",
                    scenario = "A Senior 1 learner from Kabale writes in a school diary entry: 'Between you and I, the new Science teacher gave Sarah and myself extra specimens to label, though neither Peter nor his brothers was ready for the practical.' Your teacher asks the class to examine pronoun case ('I' vs 'me', reflexive 'myself') and 'neither... nor...' agreement.",
                    question = "Which corrected version eliminates all three grammatical errors in the diary entry?",
                    options = listOf(
                        "Between you and me, the new Science teacher gave Sarah and me extra specimens to label, though neither Peter nor his brothers were ready for the practical.",
                        "Between you and I, the new Science teacher gave Sarah and me extra specimens to label, though neither Peter nor his brothers were ready for the practical.",
                        "Between you and me, the new Science teacher gave Sarah and myself extra specimens to label, though neither Peter nor his brothers was ready for the practical.",
                        "Between you and myself, the new Science teacher gave Sarah and I extra specimens to label, though neither Peter nor his brothers was ready for the practical."
                    ),
                    correctIndex = 0,
                    explanation = "Prepositions ('between') and transitive verbs ('gave') take object pronouns ('me', not 'I' or misused reflexive 'myself'). With 'neither... nor...', the verb agrees with the nearer subject ('his brothers' -> plural 'were')."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q7",
                    scenario = "Compare two S1 personal routine sentences written for a pen-pal exchange with a school in Nairobi: Sentence 1 says, 'Our school assembly always begins at 7:20 a.m., and our headteacher addresses us before lessons start.' Sentence 2 says, 'Right now our headteacher addresses the visiting inspectors in the courtyard while we are waiting quietly.'",
                    question = "How should Sentence 2 be edited to distinguish an immediate ongoing action from a habitual routine?",
                    options = listOf(
                        "Change 'addresses' to 'addressed' and 'are waiting' to 'wait' in Sentence 2.",
                        "Keep Sentence 1 in Simple Present (habitual timetable), and change 'addresses' in Sentence 2 to Present Continuous ('is addressing') to match 'Right now'.",
                        "Change 'begins' in Sentence 1 to 'is beginning' so both sentences use Present Continuous.",
                        "Change 'addresses' in Sentence 2 to 'will address' and remove 'Right now'."
                    ),
                    correctIndex = 1,
                    explanation = "Simple Present ('begins', 'addresses') expresses habitual timetables (Sentence 1), whereas Present Continuous ('is addressing') is required for an action happening at the exact moment of speaking ('Right now')."
                )
            )
        ),
        StudyTopic(
            id = "eng_s1_t2",
            subjectId = "english",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Oral Literature, Storytelling & Reading Comprehension",
            competency = "Analyze Ugandan folktales, proverbs, riddles, and informational texts by applying skimming, scanning, context clues, and inference.",
            textbookSource = "NCDC English Language Learner's Book S1 (Ch. 3–5) • Baroque Secondary English S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Oral Literature Genres, Plot Structure & Literary Devices",
                    overview = "Oral literature (folktales, myths, legends, riddles, songs, and proverbs) forms the bedrock of Ugandan cultural expression and is examined in UNEB comprehension and composition.",
                    keyPoints = listOf(
                        "Plot structure follows five stages: Exposition (characters & setting) -> Rising Action (conflict builds) -> Climax (turning point) -> Falling Action -> Resolution/Denouement.",
                        "Distinguish Myths (sacred stories explaining origins, e.g., Kintu and Nambi) from Legends (historical hero tales mixed with exaggeration, e.g., Kabalega or Labongo and Gipir) and Fables (animal stories teaching morals, e.g., Hare and Hyena).",
                        "Figurative devices: Simile ('brave as a lion' using like/as), Metaphor ('he was a rock' direct comparison), Personification (giving human traits to wind/trees), Ideophones/Onomatopoeia ('splash', 'thud').",
                        "Proverbs convey communal values concisely; interpreting them requires identifying the literal image and applying its social lesson."
                    ),
                    workedExample = "Proverb analysis: 'A single bracelet does not jingle' (Kinyarwanda/Ugandan proverb). Literal meaning: One metal bangle makes no sound alone. Moral application: Individual effort achieves little without community cooperation.",
                    ugandaContext = "Elders in Buganda, Acholi, Ankole, and Busoga pass down stories of Gipir and Labongo (split bead and spear) or Kintu to teach conflict resolution, hospitality, and honesty."
                ),
                SummarySection(
                    heading = "Reading Strategies: Skimming, Scanning & Contextual Inference",
                    overview = "Competency-based comprehension requires selecting the right reading speed and proving answers directly from textual evidence rather than guessing.",
                    keyPoints = listOf(
                        "Skimming: reading title, subheadings, first and last sentences of paragraphs to capture the overall gist in 1–2 minutes.",
                        "Scanning: sweeping the page for keywords, numbers, dates, or proper nouns to locate exact factual answers.",
                        "Context clues for vocabulary: examine synonym clues ('arid, or completely waterless'), antonym/contrast clues ('unlike his generous sister, Musoke was stingy'), and cause-effect clues.",
                        "Inference questions ('Why do you think...', 'What does this suggest?') require combining clues in the passage with logical reasoning without inventing facts."
                    ),
                    workedExample = "Passage sentence: 'Although the road to Bundibugyo was treacherous after the landslides, the ambulance driver navigated every hairpin bend cautiously.' Contrast + cause clue shows 'treacherous' means dangerously unsafe/hazardous.",
                    ugandaContext = "Learners use skimming and scanning when researching agricultural reports from NARO, health bulletins from the Ministry of Health, or newspaper editorials."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Legend", "A traditional narrative rooted in historical events or heroic figures, often containing exaggeration."),
                KeyTerm("Personification", "Giving human feelings, speech, or actions to non-human objects or animals."),
                KeyTerm("Inference", "A logical conclusion drawn from clues in a text rather than stated word-for-word."),
                KeyTerm("Climax", "The point of greatest emotional tension or decisive turning point in a story.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s1_t2_q1",
                    scenario = "During a Cultural Day seminar in Soroti, two Senior 1 teams debate how to classify the oral narrative of Gipir and Labongo—two brothers whose bitter refusal to compromise over a lost spear and a swallowed royal bead permanently divided their descendants across the Nile. Team A calls it a fable because it teaches a moral lesson, while Team B points to its named ancestors and historical migration routes.",
                    question = "Which classification and analytical justification resolves the disagreement accurately?",
                    options = listOf(
                        "It is a fable because every traditional story containing a moral lesson automatically counts as a fable.",
                        "It is a historical migration legend because it centres on named human ancestors and real settlement history mixed with symbolic detail, while teaching the danger of unforgiving conflict.",
                        "It is a sacred creation myth because it explains how the River Nile was originally formed from tears.",
                        "It is an extended riddle because the spear and the bead have double meanings."
                    ),
                    correctIndex = 1,
                    explanation = "Legends centre on named historical or ancestral human figures and community origins (here, the Luo migration split across the Nile), whereas fables typically feature talking animals and myths explain sacred cosmic origins."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q2",
                    scenario = "In a timed UCE comprehension mock test, you are handed a 600-word Ministry of Agriculture report on Lake Victoria fisheries covering four subheadings: 'Historical Stocks', '2023 Export Tonnage', 'Illegal Gear Enforcement', and 'Cold-Chain Storage'. You have 45 seconds left to verify whether Nile perch exports reached 18,400 tonnes in 2023 and to grasp the main recommendation of the final paragraph.",
                    question = "Which two-step reading sequence applies the right strategy to each sub-task?",
                    options = listOf(
                        "Skim the whole report first for the number 18,400, then scan every word of the introduction.",
                        "Scan the '2023 Export Tonnage' section specifically for '18,400', then skim the final paragraph's topic and concluding sentences for the main recommendation.",
                        "Read aloud from paragraph 1 to paragraph 4 at steady speed so you do not miss any adjectives.",
                        "Memorize the dates in 'Historical Stocks' and guess the recommendation from the report title."
                    ),
                    correctIndex = 1,
                    explanation = "Scanning locates exact numerical figures ('18,400') rapidly by sweeping for digits/keywords, whereas skimming captures the main gist/recommendation by checking headings and boundary sentences."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q3",
                    scenario = "Read this literary passage from a Ugandan anthology: 'By November, the drought had gripped Karamoja like a clenched fist. Maize stalks bent in silent defeat, the village borehole coughed dry dust each time women pumped its iron arm, and \"kwa-kwa-kwa\" echoed off the cracked riverbed as crows circled overhead.'",
                    question = "Which complete set of stylistic devices operates in the underlined imagery of the passage?",
                    options = listOf(
                        "Simile ('like a clenched fist'), Personification ('bent in silent defeat' / 'borehole coughed'), and Ideophone/Onomatopoeia ('kwa-kwa-kwa').",
                        "Metaphor ('like a clenched fist'), Hyperbole ('cracked riverbed'), and Irony ('crows circled').",
                        "Simile only, since animals and boreholes cannot speak.",
                        "Alliteration ('maize stalks') and Euphemism ('dry dust')."
                    ),
                    correctIndex = 0,
                    explanation = "'Like a clenched fist' is a simile using 'like'; attributing human defeat and coughing to stalks and a borehole is personification; and 'kwa-kwa-kwa' imitates sound directly as an ideophone/onomatopoeia."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q4",
                    scenario = "In a UCE passage on climate resilience in Katakwi, the writer notes: 'While the ephemeral streams vanish within three hours of a cloudburst, leaving goats nosing dry sand, the new rock-lined valley tanks remain brimming well into February. Yet some farmers remain sceptical of the communal bylaws.'",
                    question = "Using context clues without a dictionary, what do 'ephemeral' and 'sceptical' mean respectively in this passage?",
                    options = listOf(
                        "'Ephemeral' means underground and mineral-rich; 'sceptical' means enthusiastically supportive.",
                        "'Ephemeral' means short-lived or temporary; 'sceptical' means doubtful or unconvinced.",
                        "'Ephemeral' means overflowing year-round; 'sceptical' means angry and violent.",
                        "'Ephemeral' means muddy and polluted; 'sceptical' means completely unaware."
                    ),
                    correctIndex = 1,
                    explanation = "Contrast clues ('vanish within three hours' vs 'remain brimming') prove 'ephemeral' means short-lived, and 'Yet some farmers remain sceptical' contrasts with positive results, showing doubt/hesitation."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q5",
                    scenario = "In a classic East African trickster folktale, Hare tricks Elephant into digging a waterhole during famine, then steals clean water every night. Lion sets guards who fail, Hyena falls for Hare's honey bait, and finally silent Tortoise coats his shell in beeswax inside the well—holding Hare fast until dawn when the animal council arrives to pronounce judgment.",
                    question = "Which plot stage is marked by Tortoise gripping Hare firmly in the beeswax, and why?",
                    options = listOf(
                        "Exposition, because it introduces Hare's appetite for water.",
                        "Rising Action, because Elephant has not yet dug the well.",
                        "Climax, because it is the decisive turning point of maximum tension where the trickster's deception is exposed and reversed.",
                        "Resolution, because it happens before any conflict starts."
                    ),
                    correctIndex = 2,
                    explanation = "Every earlier failed guard builds Rising Action; Tortoise trapping Hare in the beeswax is the decisive turning point (Climax) before the council's final judgment (Falling Action/Resolution)."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q6",
                    scenario = "During a community conflict-resolution dialogue in Mbale, an elder tells two quarrelling neighbours: 'One finger cannot lift a stone, and chasing two antelopes at once leaves the hunter empty-handed.' One listener insists the elder is giving farming instructions about rocks and hunting.",
                    question = "What is the accurate figurative interpretation of the elder's two proverbs applied to the dispute?",
                    options = listOf(
                        "Neighbours should abandon agriculture and organize communal antelope hunts.",
                        "Community tasks require united cooperation ('one finger cannot lift a stone') and focused, realistic priorities rather than divided attention ('chasing two antelopes').",
                        "Heavy stones should never be moved by hand without metal tools.",
                        "A single leader works faster without consulting neighbours."
                    ),
                    correctIndex = 1,
                    explanation = "Proverbs work figuratively: the first teaches solidarity and mutual aid, while the second warns against greed or divided focus that causes failure."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q7",
                    scenario = "Read this short comprehension extract: 'When the district inspector entered the laboratory unannounced, the S1 teacher smiled calmly and handed over the clean apparatus logbook, though three cracked beakers sat hidden behind a carton under the sink.'",
                    question = "What valid inference can a careful reader draw from the text without inventing unstated facts?",
                    options = listOf(
                        "The inspector fired the teacher on the spot for breaking beakers.",
                        "The teacher appeared outwardly confident with organized paperwork, while attempting to conceal damaged glassware from inspection.",
                        "The students deliberately smashed the beakers during break time.",
                        "The school had received brand-new cartons of beakers that very morning."
                    ),
                    correctIndex = 1,
                    explanation = "Evidence ('smiled calmly', 'clean logbook', contrasted with 'cracked beakers sat hidden behind a carton') supports the inference of outward composure paired with concealing damage—without fabricating firing or motives."
                )
            )
        ),
        StudyTopic(
            id = "eng_s1_t3",
            subjectId = "english",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Grammar Foundations: Tenses, Punctuation & Functional Writing",
            competency = "Apply past/future tenses, punctuation conventions, and imperative structures to produce clear school notices, dialogues, and procedural texts.",
            textbookSource = "NCDC English Language Learner's Book S1 (Ch. 6–8) • MK Secondary English S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Past Tenses, Future Time & Imperative Instructions",
                    overview = "Procedural and narrative writing requires switching accurately between completed past events, ongoing background actions, future plans, and imperative commands.",
                    keyPoints = listOf(
                        "Simple Past (V2: 'planted', 'wrote', 'brought') states completed actions at a definite past time ('Last Friday, S1 planted 40 seedlings').",
                        "Past Continuous ('was/were + -ing') sets background action interrupted by a short simple past event ('We were weeding the garden when rain started').",
                        "Future forms: 'will + base verb' (instant decisions/predictions), 'going to + verb' (prior intention), and Present Continuous ('The inspector is visiting tomorrow' for fixed arrangements).",
                        "Procedural texts (recipes, lab guides, first aid steps) use numbered steps, base imperative verbs ('Wash', 'Boil', 'Stir'), and time sequencers ('First', 'Next', 'Finally')."
                    ),
                    workedExample = "Combining tenses: 'While the lab technician WAS PREPARING (past continuous) the Benedict's solution, the students LIT (simple past) the Bunsen burner.'",
                    ugandaContext = "Health clubs write step-by-step handwashing and ORS preparation guides using numbered imperative steps so younger learners can follow safely."
                ),
                SummarySection(
                    heading = "Punctuation Mastery, Direct Speech & School Notices",
                    overview = "Exact punctuation prevents misunderstanding in official school notices, dialogues, and short plays.",
                    keyPoints = listOf(
                        "Direct Speech rules: enclose exact spoken words in quotation marks, capitalize the first spoken word, place comma/question mark/exclamation mark BEFORE the closing quote, and start a new paragraph for each new speaker.",
                        "Apostrophe rules: singular possession -> add 's (Akello's uniform, James's book); plural ending in -s -> add apostrophe after s (the girls' dormitory); irregular plural -> 's (children's ward). Never write 'it's' for possession ('its' = belonging to it).",
                        "Notice format: Clear Institution Header, bold 'NOTICE' title, Date, Audience ('TO ALL S1 LEARNERS'), concise details (What, When, Where, Action required), and Signatory's Name/Title."
                    ),
                    workedExample = "Direct speech punctuation: \"Have you submitted your Geography assignment?\" asked Mr. Okot.\n\"Not yet, sir, I am finishing the sketch map,\" replied Sarah.",
                    ugandaContext = "School prefects and club secretaries publish notices for Inter-House Music, Dance and Drama competitions and science exhibitions."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Past Continuous", "Verb form (was/were + -ing) showing an action in progress at a past moment."),
                KeyTerm("Imperative Mood", "Base verb form used without a written subject to give clear instructions or commands."),
                KeyTerm("Possessive Apostrophe", "Punctuation showing ownership without confusing plural '-s' or contractions."),
                KeyTerm("Direct Speech", "Exact spoken words reproduced inside quotation marks with reporting clauses.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s1_t3_q1",
                    scenario = "During a diarrhoea prevention outreach in Lira District, the Senior 1 Health Club is designing a laminated pocket card for mothers who may only read English quickly in an emergency. One draft uses long passive paragraphs ('Clean water should first have been boiled by the caregiver...'), while another mixes past tense reflections with vague tips.",
                    question = "Which procedural draft best obeys NCDC imperative and sequencing conventions for safe ORS preparation?",
                    options = listOf(
                        "First, the caregiver will have boiled water earlier; then she could maybe add some sugar and salt if available.",
                        "1. Wash your hands thoroughly with soap and safe running water. 2. Boil 1 litre of drinking water and let it cool completely. 3. Stir in 6 level teaspoons of sugar and half a level teaspoon of salt until dissolved.",
                        "Washing hands is advised whenever one thinks about preparing oral rehydration fluids at home.",
                        "Hands were washed, water was boiled, and sugar was stirred carefully into the clean jug."
                    ),
                    correctIndex = 1,
                    explanation = "Effective procedural texts use numbered steps, exact quantities, time order, and direct base imperative verbs ('Wash', 'Boil', 'Stir') for immediate clarity."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q2",
                    scenario = "In a narrative describing a sudden squall on Lake Albert, Musa wants to express three linked past events in strict chronological and aspectual order: (a) the fishermen had already left the landing site before dawn, (b) they were hauling their Nile perch nets mid-morning, and (c) dark storm waves suddenly struck their wooden canoe.",
                    question = "Which sentence sequences all three past tenses accurately?",
                    options = listOf(
                        "The fishermen had left the landing site before dawn, and while they were hauling their nets mid-morning, sudden storm waves struck their canoe.",
                        "The fishermen were leaving the landing site before dawn, and while they hauled their nets, sudden storm waves were striking their canoe.",
                        "The fishermen left before dawn, and while they had hauled their nets, storm waves had struck their canoe.",
                        "The fishermen are leaving before dawn when storm waves were striking their canoe."
                    ),
                    correctIndex = 0,
                    explanation = "Past Perfect ('had left') marks the earliest completed event before dawn; Past Continuous ('were hauling') shows the ongoing background action; Simple Past ('struck') marks the sudden interrupting event."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q3",
                    scenario = "The Senior 1 Drama Club in Mukono is printing its festival script. In Scene 2, the dormitory matron discovers a broken padlock on the dormitory shared by 36 female students and confronts the prefects immediately. The scriptwriter struggled with where to place question marks, capital letters inside dialogue tags, and plural possession.",
                    question = "Which line punctuates direct speech, reporting clauses, and plural possession with zero errors?",
                    options = listOf(
                        "\"Who broke the girl's dormitory padlock last night\"? demanded the matron sharply.",
                        "\"Who broke the girls' dormitory padlock last night?\" Demanded the matron sharply.",
                        "\"Who broke the girls' dormitory padlock last night?\" demanded the matron sharply.",
                        "\"Who broke the girls dormitory padlock last night?\" asked the matron, \"Check the register!\""
                    ),
                    correctIndex = 2,
                    explanation = "'girls'' indicates collective possession by all girls; the question mark belongs inside the closing quote; and the reporting verb 'demanded' starts lowercase after the quotation."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q4",
                    scenario = "Read this lost-and-found school notice carefully: 'A navy-blue sweater lost it's brass button near the childrens' dining hall yesterday. Several student's spotted James's bag beside the bench, and everyone thinks its probably inside.' There are four apostrophe errors hidden across the two sentences.",
                    question = "Which set of corrections fixes ALL four apostrophe mistakes?",
                    options = listOf(
                        "Change 'it's' -> 'its', 'childrens'' -> 'children's', 'student's' -> 'students', and 'its' -> 'it's'.",
                        "Change 'it's' -> 'its'', 'childrens'' -> 'children's', 'James's' -> 'James', and keep 'student's'.",
                        "Remove every apostrophe from the entire notice except 'student's'.",
                        "Change 'childrens'' -> 'childrens' and keep both 'it's' and 'its' unchanged."
                    ),
                    correctIndex = 0,
                    explanation = "'Its' (possessive) takes no apostrophe; irregular plural 'children' takes ''s' ('children's'); plural 'students' takes no apostrophe; and 'it's' (contraction for 'it is') needs an apostrophe."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q5",
                    scenario = "As Publicity Secretary of your school Wildlife Club, you must pin an official notice inviting Senior 1–4 learners to a Saturday wetland restoration drive. Yesterday's draft failed because learners arrived without gumboots, went to the wrong gate, and thought it was only for S1.",
                    question = "Which notice checklist prevents every confusion experienced in yesterday's draft?",
                    options = listOf(
                        "Use only a catchy poem title, omit the target classes, and tell learners to ask around at the main gate.",
                        "Include Institution Header, bold 'NOTICE', Date, Target Audience ('TO ALL S1–S4 LEARNERS'), exact Day/Date/Time, meeting venue, required items (gumboots/gloves), and authorized Signatory.",
                        "Write it as an informal letter starting 'Dear Friends,' and sign 'Your loving classmate'.",
                        "List past achievements of the club in three long paragraphs with no date or venue."
                    ),
                    correctIndex = 1,
                    explanation = "A functional school notice must explicitly supply Who (S1–S4), What (wetland drive), When (day/time), Where (exact venue), Requirements (gumboots/gloves), and Authority (Secretary/Patron)."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q6",
                    scenario = "Three Senior 1 learners plan their weekend revision schedule in Fort Portal. Sarah says: 'Look at those dark clouds—it ______ rain any minute!' Tom replies: 'Yes, I already bought plastic covers yesterday, so I ______ wrap our notebooks tonight.' Finally, Amina checks the official noticeboard and adds: 'Remember, the Science Quiz ______ at 9:00 a.m. tomorrow in Hall B.'",
                    question = "Which sequence of future/scheduled forms matches evidence-based prediction, prior intention, and fixed timetable respectively?",
                    options = listOf(
                        "will ... will ... is starting",
                        "is going to ... am going to ... starts (or is taking place)",
                        "shall ... would ... started",
                        "is going to ... will ... was starting"
                    ),
                    correctIndex = 1,
                    explanation = "Present visible evidence ('dark clouds') uses 'is going to'; a pre-decided prior plan ('already bought covers') uses 'am going to'; and fixed public timetables use Simple Present ('starts')."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q7",
                    scenario = "During a short play dialogue between two prefects, the writer formats both speakers inside a single unbroken paragraph without quotation marks: 'Namono said have you rung the bell Kato replied no the rope snapped ten minutes ago.'",
                    question = "Which dialogue layout and punctuation revision follows standard English composition rules?",
                    options = listOf(
                        "Keep both speakers in one paragraph and add only two commas.",
                        "Start each speaker on a new line, use quotation marks around exact spoken words, capitalize speech openings, and place commas/question marks inside closing quotes.",
                        "Convert the entire dialogue into bulleted imperatives without speaker names.",
                        "Remove all reporting verbs and use parentheses instead of quotation marks."
                    ),
                    correctIndex = 1,
                    explanation = "Standard dialogue requires a new paragraph for every change of speaker, opening capital letters inside quotation marks, and punctuation placed before the closing quote."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "eng_s2_t1",
            subjectId = "english",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Modern Media, Technology & Information Literacy",
            competency = "Evaluate print, radio, and digital media critically, distinguish fact from opinion, and write balanced formal reports and letters to the editor.",
            textbookSource = "NCDC English Language Learner's Book S2 (Ch. 1–3) • Longhorn Secondary English S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Fact, Opinion, Bias & Digital Media Evaluation",
                    overview = "Senior 2 learners engage with newspapers, radio broadcasts, and social media, learning to verify claims before sharing information.",
                    keyPoints = listOf(
                        "A FACT can be objectively verified through records, statistics, or observation ('Uganda's population surpassed 45 million in the 2024 census').",
                        "An OPINION expresses personal judgment, value, or preference, often signalled by modals/adjectives ('should', 'best', 'unfair', 'most exciting').",
                        "Media bias appears through loaded emotional words, one-sided sourcing, or misleading clickbait headlines.",
                        "Verify digital news using the CRAAP/source check: Who published it? Is there dated evidence? Do independent credible outlets report it?"
                    ),
                    workedExample = "Headline comparison:\nFact-based: 'Ministry of Education releases 2025 UCE examination timetable.'\nBiased/Sensational: 'Shocking new exam schedule leaves candidates panicking!'",
                    ugandaContext = "Following UCC guidelines against misinformation on WhatsApp and local FM radio talk shows helps Ugandan youth become responsible digital citizens."
                ),
                SummarySection(
                    heading = "Formal Letters to the Editor & Newspaper Style",
                    overview = "Writing to a newspaper editor or local authority requires formal two-address layout, objective tone, and evidence-backed recommendations.",
                    keyPoints = listOf(
                        "Two addresses: Writer's address + Date (top right), followed by Receiver's Title & Address (left, e.g., The Editor, New Vision, P.O. Box 9815, Kampala).",
                        "Salutation & Subject: 'Dear Sir/Madam,' followed by a clear underlined/capitalized RE: line ('RE: NEED FOR SAFE PEDESTRIAN CROSSINGS NEAR SCHOOLS').",
                        "Body: Paragraph 1 states the issue clearly; Paragraph 2–3 present causes, effects, and factual examples; Final paragraph proposes practical solutions.",
                        "Sign-off: 'Yours faithfully,' (when salutation is Dear Sir/Madam) + signature + printed full name."
                    ),
                    workedExample = "Salutation-Close pairing rule: 'Dear Sir/Madam,' -> 'Yours faithfully,'. If you know the person's name ('Dear Ms. Nabirye,'), end with 'Yours sincerely,'.",
                    ugandaContext = "Students write letters to editors of New Vision, Daily Monitor, or district education officers advocating for solar lamps, library books, or road safety humps."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Bias", "One-sided presentation of an issue that unfairly favours or attacks one viewpoint."),
                KeyTerm("Verifiable Fact", "A statement that can be proven true or false through objective evidence or data."),
                KeyTerm("Formal Register", "Polite, objective language free of slang and contractions used in official correspondence."),
                KeyTerm("Yours Faithfully", "Standard formal letter closing paired specifically with 'Dear Sir/Madam'.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s2_t1_q1",
                    scenario = "At 7:00 a.m. in Mbarara, a WhatsApp screenshot displaying an unverified hospital logo claims the regional referral hospital has permanently closed its maternity ward due to flooding. Five classmates urge you to forward it immediately 'to save lives', while the Ministry of Health website and regional radio bulletin show normal morning operations.",
                    question = "Which sequence of actions best demonstrates responsible digital media literacy under UCC and NCDC standards?",
                    options = listOf(
                        "Forward the screenshot immediately with 'Sent as received' because five people already believe it.",
                        "Pause sharing, verify directly via the hospital's official hotline/website or credible national outlets, and politely share the verified update with your group to stop panic.",
                        "Rewrite the rumour in all capital letters without the logo so it reads more professionally.",
                        "Delete WhatsApp permanently instead of checking whether an actual emergency exists."
                    ),
                    correctIndex = 1,
                    explanation = "Source verification (checking primary official institutions and independent outlets before sharing) stops harmful misinformation while providing accurate public safety guidance."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q2",
                    scenario = "An S2 Journalism Club reviews four draft sentences for a feature on road safety along the Kampala–Jinja highway:\n(1) Uganda Police Force's 2023 Annual Traffic Report recorded 4,179 road crash fatalities nationwide.\n(2) Commercial bus drivers are unquestionably the most reckless citizens in East Africa.\n(3) Raising speed-camera fines by 50% would immediately solve all highway crashes.\n(4) A survey of 200 commuters in Lugazi found that 68% wore safety belts on express coaches.",
                    question = "Which pair contains ONLY objectively verifiable facts rather than value judgments or unproven predictions?",
                    options = listOf(
                        "Sentences (1) and (2)",
                        "Sentences (2) and (3)",
                        "Sentences (1) and (4)",
                        "Sentences (3) and (4)"
                    ),
                    correctIndex = 2,
                    explanation = "Both (1) and (4) cite verifiable statistical records from named dated sources, whereas (2) uses an unprovable superlative judgment ('most reckless') and (3) makes a predictive policy opinion ('would solve')."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q3",
                    scenario = "Namubiru is writing a formal Letter to the Editor of Daily Monitor urging Kampala Capital City Authority (KCCA) to install covered waste skips near her school gate. She places her school P.O. Box and date at the top right, the Editor's address on the left, opens with 'Dear Sir/Madam,', and includes a strong body outlining causes and practical solutions.",
                    question = "Which pair of structural elements is still mandatory to complete her letter according to UNEB layout rules?",
                    options = listOf(
                        "An underlined/capitalized Reference heading ('RE: ...') right after the salutation, and closing with 'Yours faithfully,' + signature + full printed name.",
                        "A personal greeting asking about the editor's family, and closing with 'Your loving citizen,' + first name only.",
                        "A Reference heading placed above her own address, and closing with 'Yours sincerely,' because she knows the newspaper's name.",
                        "An 'A.O.B.' section followed by 'Yours truly,' without any printed full name."
                    ),
                    correctIndex = 0,
                    explanation = "Two-address formal letters require a concise 'RE:' subject heading immediately after 'Dear Sir/Madam,', and must close with 'Yours faithfully,' (since the editor's personal name was not used) plus signature and full name."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q4",
                    scenario = "Two local radio stations cover a fire that destroyed 14 stalls in Mbale Central Market. Station A interviews the Fire Brigade commander, three affected traders, and the Town Clerk, quoting exact arrival times (11:15 p.m.) and damage estimates. Station B broadcasts for ten minutes calling the Town Clerk 'lazy, heartless, and corrupt' based on one angry caller without contacting municipal offices.",
                    question = "Which two journalistic flaws seriously compromise Station B's credibility?",
                    options = listOf(
                        "Lack of background music and overly technical firefighting vocabulary.",
                        "Loaded emotional bias ('lazy, heartless, corrupt') and violation of the right-of-reply/balanced sourcing principle.",
                        "Reporting exact times and interviewing too many market vendors.",
                        "Using formal standard English instead of local idioms."
                    ),
                    correctIndex = 1,
                    explanation = "Ethical reporting avoids inflammatory name-calling and seeks comment from all sides—especially those criticized—before broadcasting serious allegations."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q5",
                    scenario = "Your headteacher rejects an S2 ICT Club report for informal register because it states: 'Kids can't use the lab coz half the PCs got spoilt last term, and the tech guy hasn't fixed stuff yet.' You are tasked with rewriting it for the Board of Governors.",
                    question = "Which revision achieves an objective formal register while keeping every factual detail?",
                    options = listOf(
                        "Students can't enter the ICT room coz computers broke down badly last term and haven't been repaired.",
                        "Learners cannot utilize the computer laboratory because half of the computers became non-functional last term, and the technician has not yet completed repairs.",
                        "The kids are super upset since their PCs got spoilt and nobody fixed stuff quickly.",
                        "ICT machines stopped working so learners shouldn't complain to the Board."
                    ),
                    correctIndex = 1,
                    explanation = "Formal institutional reports avoid contractions ('can't' -> 'cannot', 'hasn't' -> 'has not'), SMS slang ('coz'), and vague colloquialisms ('kids', 'got spoilt', 'stuff'), substituting precise terms."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q6",
                    scenario = "Compare two online headlines linked to the same Ministry of Education circular:\nHeadline X: 'EXAMS CHAOS! Ministry Forces Innocent Learners Into Impossible New Grading Trap!'\nHeadline Y: 'Ministry of Education Publishes Competency Assessment Guidelines for Senior 2 Term 2.'\nYour class is analyzing clickbait and loaded diction.",
                    question = "Which analysis accurately explains how Headline X manipulates readers compared to Headline Y?",
                    options = listOf(
                        "Headline X uses neutral administrative terminology to calm parents down.",
                        "Headline X uses loaded emotional words ('CHAOS', 'Forces', 'Innocent', 'Trap') and sensational punctuation to provoke outrage and clicks before presenting evidence.",
                        "Headline Y is biased because it names the Ministry of Education.",
                        "Headline X is more factual because it uses shorter words and exclamation marks."
                    ),
                    correctIndex = 1,
                    explanation = "Clickbait relies on sensationalized capitalization, exclamation marks, and emotionally charged words ('chaos', 'trap', 'innocent') to trigger fear or anger rather than inform objectively."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q7",
                    scenario = "While writing a formal letter of complaint to the District Water Officer in Soroti about a burst main pipe wasting treated water for five days, Akello finishes her factual evidence paragraph but realizes she has not written a concluding paragraph.",
                    question = "Which closing paragraph best fulfills the purpose of an actionable formal letter?",
                    options = listOf(
                        "Please hurry up or the whole district will blame your office forever!",
                        "I kindly request your engineering team to inspect and repair the pipeline along Soroti–Moroto Road urgently to prevent further water loss and road damage. Thank you for your prompt attention.",
                        "Anyway, let me stop here because the bell for lunch is ringing soon.",
                        "As you know, water is life, and every drop is precious to all living organisms."
                    ),
                    correctIndex = 1,
                    explanation = "Effective formal conclusions state a clear, polite, realistic action request tied to the specific location and close courteously without threats or filler platitudes."
                )
            )
        ),
        StudyTopic(
            id = "eng_s2_t2",
            subjectId = "english",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Debating, Persuasion, Modals & Reported Speech",
            competency = "Construct persuasive debate arguments using modal verbs and connectors, and convert direct statements, questions, and commands into accurate reported speech.",
            textbookSource = "NCDC English Language Learner's Book S2 (Ch. 4–5) • Fountain Integrated English S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Formal Debate Structure, Rebuttal & Modal Verbs",
                    overview = "Structured debating trains learners to defend motions logically with evidence rather than volume, using precise modal auxiliaries and discourse markers.",
                    keyPoints = listOf(
                        "Debate roles: Chairperson (keeps order), Timekeeper, Proposers (support the motion), Opposers (challenge the motion), and Floor speakers.",
                        "PEEL argument structure: Point (claim) -> Explanation (reasoning) -> Evidence (data/Ugandan example) -> Link back to the motion.",
                        "Modal verbs express necessity/obligation ('must', 'have to'), advisability ('should', 'ought to'), and possibility ('might', 'could').",
                        "Contrastive & additive connectors strengthen flow: 'However', 'Nevertheless', 'On the contrary', 'Furthermore', 'Consequently'."
                    ),
                    workedExample = "Rebuttal model: 'While the opposition claims boarding schools isolate families, evidence shows structured prep hours and peer study groups improve UCE readiness—provided parents maintain holiday mentorship.'",
                    ugandaContext = "Regional inter-school debates on motions such as 'Technical education should receive equal funding to academic tracks' sharpen civic articulation across Uganda."
                ),
                SummarySection(
                    heading = "Reported (Indirect) Speech Rules",
                    overview = "Minutes of meetings, witness reports, and journalism frequently convert spoken words into indirect speech using systematic tense, pronoun, and time shifts.",
                    keyPoints = listOf(
                        "Backshift tenses when the reporting verb is past ('said', 'told'): Simple Present -> Simple Past; Present Continuous -> Past Continuous; Simple Past/Present Perfect -> Past Perfect ('had + V3'); will -> would; can -> could.",
                        "Shift time/place words: 'today' -> 'that day'; 'yesterday' -> 'the previous day'; 'tomorrow' -> 'the next/following day'; 'here' -> 'there'; 'this' -> 'that'.",
                        "Reporting Yes/No questions uses 'if' or 'whether' and restores normal Subject + Verb word order ('Do you have a pen?' -> He asked if I had a pen).",
                        "Reporting commands/requests uses 'told/ordered/requested + object + to-infinitive' ('Sit down!' -> The teacher told them to sit down)."
                    ),
                    workedExample = "Direct: Sarah said, \"I will submit my science project here tomorrow.\"\nReported: Sarah said that she would submit her science project there the following day.",
                    ugandaContext = "Secretaries of school clubs and LC1 community meetings convert spoken resolutions into accurate third-person reported minutes."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Rebuttal", "A reasoned response that refutes or weakens an opponent's argument using logic or evidence."),
                KeyTerm("Backshift", "Shifting verb tenses one step further into the past when reporting speech after a past reporting verb."),
                KeyTerm("Modal Auxiliary", "Helping verb (must, should, might, could) showing obligation, ability, or likelihood."),
                KeyTerm("Motion", "The formal proposition debated by opposing sides (e.g., 'This house believes...').")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s2_t2_q1",
                    scenario = "At Monday's morning assembly in Mukono, the Headmistress announced to all S2 candidates: \"We are launching our solar-powered reading room here tomorrow, and every learner must bring a valid library card.\" The school newsletter editor wants to report both clauses accurately inside a past-tense article published three days later.",
                    question = "Which reported-speech sentence handles ALL pronouns, tenses, modals, and place/time shifts correctly?",
                    options = listOf(
                        "The Headmistress said that they are launching their solar-powered reading room here tomorrow, and every learner must bring a valid library card.",
                        "The Headmistress announced that they were launching their solar-powered reading room there the following day, and every learner had to bring a valid library card.",
                        "The Headmistress told that they launched the solar-powered reading room there the next day, and every learner must brought a library card.",
                        "The Headmistress announced that we were launching our solar-powered reading room here the following day, and every learner has to bring a library card."
                    ),
                    correctIndex = 1,
                    explanation = "After past reporting verbs ('announced'), 'we' -> 'they', 'are launching' -> 'were launching', 'here' -> 'there', 'tomorrow' -> 'the following day', and obligation 'must' backshifts naturally to 'had to'."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q2",
                    scenario = "Following a broken microscope objective lens in the Jinja science block, the Senior Lab Technician interviewed Okot and asked two questions: \"Did you lock the cabinet yesterday, and where did you place the spare key?\" Okot's form teacher must submit a formal written incident summary.",
                    question = "Which indirect report preserves standard embedded question word order and tense backshift for BOTH questions?",
                    options = listOf(
                        "The technician asked Okot if did he lock the cabinet yesterday and where did he place the spare key.",
                        "The technician asked Okot whether he had locked the cabinet the previous day and where he had placed the spare key.",
                        "The technician asked Okot that had he locked the cabinet the day before and where was he placing the spare key.",
                        "The technician asked Okot whether he locked the cabinet yesterday and where had he placed the spare key."
                    ),
                    correctIndex = 1,
                    explanation = "Yes/No indirect questions use 'if/whether', Wh- questions keep the Wh-word ('where'), both drop 'did' and restore Subject + Verb order, and Simple Past backshifts to Past Perfect ('had locked', 'had placed'), with 'yesterday' -> 'the previous day'."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q3",
                    scenario = "In the semi-final inter-school debate on the motion 'This House believes single-use plastics should be banned in all Ugandan markets', the first Proposer claimed that cheap polythene bags support low-income roadside vendors. As second Opposer—Wait, actually you are second Proposer defending the ban after the Opposer used that vendor cost argument! Your rebuttal needs evidence, concession, and comparative impact.",
                    question = "Which rebuttal demonstrates the highest debate standard (concession + counter-evidence + link)?",
                    options = listOf(
                        "The opposition speaker clearly failed Science and does not care about Uganda's future!",
                        "While polythene bags cost vendors very little at the stall, Kampala drainage blockages, urban flooding, and livestock losses cost municipalities far more each year—whereas reusable sisal and papyrus baskets employ local artisans sustainably.",
                        "I agree with the opposition that vendors need cheap plastic bags, so maybe we should only ban half of them.",
                        "Plastics are made from petroleum hydrocarbons and take hundreds of years to decompose in soil."
                    ),
                    correctIndex = 1,
                    explanation = "An effective rebuttal avoids personal attacks, concedes the kernel of the opponent's point ('While polythene bags cost vendors very little'), outweighs it with broader economic/environmental costs, and connects to a Ugandan alternative."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q4",
                    scenario = "Before the 5,000-metre Eastern Regional finals in Kapchorwa, the team physician gave two instructions to the runners: \"Drink plenty of clean water tonight, and do not eat heavy greasy meals two hours before the race.\"",
                    question = "How should a sports journalist convert both the positive advice and negative warning into indirect speech?",
                    options = listOf(
                        "The physician advised the runners to drink plenty of clean water that night and warned them not to eat heavy greasy meals two hours before the race.",
                        "The physician advised the runners that they drink clean water tonight and to not eat heavy meals.",
                        "The physician ordered the runners drinking clean water that night and forbade them eating greasy meals.",
                        "The physician told the runners to drank water and not eating greasy meals before the race."
                    ),
                    correctIndex = 0,
                    explanation = "Reported commands/advice use 'verb + object + to-infinitive' for positive instructions ('advised... to drink') and 'not + to-infinitive' for negative commands ('warned them not to eat'), plus 'tonight' -> 'that night'."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q5",
                    scenario = "Read this incomplete PEEL paragraph from an S2 debate speech: 'Expanding rural vocational workshops equips youth with carpentry, tailoring, and solar-repair skills. ______, small-town economies retain skilled artisans instead of losing every graduate to congested Kampala suburbs. ______, critics warn that workshop machinery requires steady electricity—yet off-grid solar inverters now bridge that gap affordably.'",
                    question = "Which pair of discourse markers logically connects the three sentences (cause/result, then concession/contrast)?",
                    options = listOf(
                        "However ... Furthermore",
                        "Consequently ... Admittedly",
                        "Nevertheless ... Therefore",
                        "On the contrary ... Moreover"
                    ),
                    correctIndex = 1,
                    explanation = "The second sentence states a direct result of vocational expansion ('Consequently'), while the third concedes a valid opposing concern before refuting it ('Admittedly')."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q6",
                    scenario = "During a Science Club meeting, four learners debate modal verbs for safety signage next to sulfuric acid bottles:\n- Notice 1: 'Learners might wear safety goggles when pouring concentrated acid.'\n- Notice 2: 'Learners must wear safety goggles at all times when handling concentrated acid.'\n- Notice 3: 'Learners could wear safety goggles if they wish.'",
                    question = "Why is Notice 2 the only acceptable safety wording, and what distinct meaning do Notices 1 and 3 mistakenly convey?",
                    options = listOf(
                        "'Must' expresses non-negotiable mandatory obligation, whereas 'might' and 'could' express weak possibility or optional permission.",
                        "'Must' expresses polite past ability, whereas 'might' is a legal command.",
                        "'Could' is stronger than 'must' in British and Ugandan English.",
                        "All three modals express identical urgency so any notice works."
                    ),
                    correctIndex = 0,
                    explanation = "Modal choice changes legal/safety force: 'must' denotes strict obligation; 'might' and 'could' imply uncertainty or optional choice, which is dangerous in lab safety rules."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q7",
                    scenario = "Our Geography teacher reminded S2 yesterday: \"The Nile flows northwards from Lake Victoria toward the Mediterranean Sea.\" Because the statement expresses a permanent geographical truth rather than a temporary event, your classmate asks whether tense backshift applies.",
                    question = "Which reported form is standard when reporting a permanent universal truth?",
                    options = listOf(
                        "Our teacher reminded us that the Nile flows northwards from Lake Victoria toward the Mediterranean Sea (keeping Present Simple because it remains permanently true).",
                        "Our teacher reminded us that the Nile had been flowing northwards only yesterday.",
                        "Our teacher reminded us if the Nile flowed northwards toward the Mediterranean Sea.",
                        "Our teacher told us that the Nile would flow northwards next year."
                    ),
                    correctIndex = 0,
                    explanation = "Although past reporting verbs normally trigger backshift, timeless scientific or geographical truths retain Simple Present ('flows') to avoid implying the fact is no longer true."
                )
            )
        ),
        StudyTopic(
            id = "eng_s2_t3",
            subjectId = "english",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Passive Voice, Relative Clauses & Summary Writing Skills",
            competency = "Transform active sentences into appropriate passive constructions, combine ideas with relative clauses, and write concise objective summaries within strict word limits.",
            textbookSource = "NCDC English Language Learner's Book S2 (Ch. 6–8) • Baroque Secondary English S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Active vs Passive Voice & Relative Clauses",
                    overview = "Scientific, historical, and formal reports favor the passive voice when the action matters more than the doer, while relative clauses pack clear detail without choppy sentences.",
                    keyPoints = listOf(
                        "Passive structure: Object becomes Subject + appropriate tense of 'to be' + Past Participle (V3): 'Uganda exports coffee' -> 'Coffee is exported by Uganda'.",
                        "Keep tense consistent during conversion: Present Continuous ('is building' -> 'is being built'); Present Perfect ('has built' -> 'has been built'); Simple Past ('built' -> 'was built').",
                        "Relative pronouns: 'who/whom' (people), 'which' (things/animals), 'that' (defining clauses for people/things), 'whose' (possession), 'where' (place).",
                        "Defining relative clauses need NO commas ('The farmer who planted drought-resistant cassava harvested early'); non-defining clauses add extra info inside commas ('Mt. Elgon, which lies on the Kenyan border, has fertile slopes')."
                    ),
                    workedExample = "Active -> Passive: 'The contractors are paving the Mbale–Soroti road.' -> 'The Mbale–Soroti road is being paved by the contractors.'\nRelative clause join: 'The nurse treated the boy. His arm was fractured.' -> 'The nurse treated the boy whose arm was fractured.'",
                    ugandaContext = "Laboratory write-ups in Chemistry and Physics use passive voice ('20 cm³ of acid was pipetted into a conical flask') to keep scientific reports objective."
                ),
                SummarySection(
                    heading = "UNEB Summary Writing Method",
                    overview = "Summary questions in UCE English Paper 1 test whether a candidate can extract strictly relevant points from a passage and rephrase them concisely within a fixed word count.",
                    keyPoints = listOf(
                        "Step 1: Read the summary prompt carefully and underline ONLY what is asked (e.g., 'causes of deforestation'—ignore solutions if not asked!).",
                        "Step 2: Number the relevant points in the passage and strip out examples, adjectives, repetitions, and direct speech.",
                        "Step 3: Draft a Rough Copy combining points smoothly into ONE or TWO connected paragraphs using your own words where natural.",
                        "Step 4: Count every word accurately and write the Fair Copy within the exact word limit (e.g., 'In not more than 80 words'). Cross out the Rough Copy neatly."
                    ),
                    workedExample = "Trimming wordiness: 'In order to ensure that clean water is available, villagers dug deep boreholes, protected natural springs, and harvested rainwater from iron roofs.' (23 words) -> 'Villagers secured clean water by digging boreholes, protecting springs, and harvesting rainwater.' (12 words).",
                    ugandaContext = "Summarizing lengthy district health reports or Ministry of Agriculture briefs into concise executive bullet points is an essential workplace skill."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Passive Voice", "Sentence structure where the subject receives the action (be + past participle)."),
                KeyTerm("Non-defining Clause", "Extra relative clause set off by commas that can be removed without changing who/what is meant."),
                KeyTerm("Rough vs Fair Copy", "Draft and polished versions required in UCE summary writing to ensure word-count compliance."),
                KeyTerm("Word Economy", "Expressing essential meaning accurately in the fewest necessary words.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s2_t3_q1",
                    scenario = "While compiling a Chemistry field report on water quality in Jinja, Peter wrote two active sentences: (1) 'The technicians are testing the borehole samples right now.' (2) 'A local laboratory has already filtered all thirty bottles.' His teacher instructs him to convert both to objective passive voice while preserving each exact aspect.",
                    question = "Which pair of passive transformations keeps both tense-aspect combinations exact?",
                    options = listOf(
                        "(1) The borehole samples were tested by the technicians; (2) All thirty bottles were being filtered by a local laboratory.",
                        "(1) The borehole samples are being tested by the technicians right now; (2) All thirty bottles have already been filtered by a local laboratory.",
                        "(1) The borehole samples are tested by the technicians; (2) All thirty bottles had already been filtered.",
                        "(1) The borehole samples have been tested right now; (2) All thirty bottles are already filtered."
                    ),
                    correctIndex = 1,
                    explanation = "Present Continuous active ('are testing') converts to 'are being tested'; Present Perfect active ('has filtered') converts to Present Perfect passive ('have already been filtered')."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q2",
                    scenario = "In an enterprise profile on Bushenyi beekeepers, Joan wants to combine three choppy sentences into one polished complex sentence: 'Ms. Kiconco exports organic honey. Her apiaries sit beside forest reserves. Those reserves are protected by the community.'",
                    question = "Which synthesis uses relative pronouns and punctuation accurately without ambiguity?",
                    options = listOf(
                        "Ms. Kiconco, which apiaries sit beside forest reserves whom are protected by the community, exports organic honey.",
                        "Ms. Kiconco, whose apiaries sit beside forest reserves that are protected by the community, exports organic honey.",
                        "Ms. Kiconco, who's apiaries sit beside forest reserves which protected by the community, exports organic honey.",
                        "Ms. Kiconco, whom apiaries sit beside forest reserves where are protected, exports organic honey."
                    ),
                    correctIndex = 1,
                    explanation = "'Whose' expresses possession ('her apiaries'); 'that' introduces the defining clause identifying which reserves; 'who's' means 'who is' and is incorrect for possession."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q3",
                    scenario = "A UCE Paper 1 summary prompt instructs: 'In not more than 55 words, summarize the practical measures communities in Kasese used to reduce River Nyamwamba flood damage.' The 300-word passage includes: (A) heavy El Niño rainfall statistics, (B) planting riverbank bamboo, (C) clearing blocked drainage trenches, (D) building gabion stone walls, and (E) vivid descriptions of tourist lodges in Fort Portal.",
                    question = "Which content selection and drafting rule ensures full summary marks without violating the word limit?",
                    options = listOf(
                        "Include A, B, C, D, and E inside three paragraphs totalling 72 words so nothing from the passage is left out.",
                        "Select ONLY B, C, and D, strip examples/adjectives into a concise Rough Copy, then write one smooth Fair Copy under 55 words using your own phrasing where natural and cross out the Rough Copy.",
                        "Copy sentences B, C, and D word-for-word with bullet points and add your personal opinion about Fort Portal lodges.",
                        "Summarize only A (rainfall statistics) because numbers sound academic."
                    ),
                    correctIndex = 1,
                    explanation = "UNEB summary grading awards points strictly for relevant prompt items (flood-reduction measures B, C, D), penalizes exceeding 55 words, and excludes off-topic causes (A) or tourist lodges (E)."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q4",
                    scenario = "Consider an active notice with two objects: 'The District Education Officer awarded Namono a science scholarship last Friday.' You want to emphasize 'Namono' as the passive subject while avoiding tense mismatch with 'last Friday'.",
                    question = "Which passive conversion is both natural and grammatically exact?",
                    options = listOf(
                        "Namono is awarded a science scholarship by the District Education Officer last Friday.",
                        "Namono was awarded a science scholarship by the District Education Officer last Friday.",
                        "Namono has been awarded a science scholarship last Friday.",
                        "Namono was awarding a science scholarship by the District Education Officer last Friday."
                    ),
                    correctIndex = 1,
                    explanation = "With a finished past time marker ('last Friday'), Simple Past active ('awarded') must become Simple Past passive ('was awarded'), not Present Simple or Present Perfect."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q5",
                    scenario = "Compare two sentences written for a Uganda Wildlife Authority brochure:\n(1) 'Tourists who feed wild baboons along roadside stops risk severe scratches and encourage aggressive behaviour.'\n(2) 'Queen Elizabeth National Park, which spans the Kazinga Channel, hosts tree-climbing lions in Ishasha.'\nA classmate removes the commas in (2) and adds commas around 'who feed wild baboons' in (1).",
                    question = "How does your classmate's punctuation swap alter or break the meaning of BOTH sentences?",
                    options = listOf(
                        "Adding commas to (1) falsely implies ALL tourists everywhere feed baboons (turning a defining restriction into extra comment), while removing commas from (2) incorrectly treats a single uniquely named park as one of several.",
                        "Adding commas to (1) makes it passive voice, while removing commas from (2) changes the tense to past.",
                        "Commas never affect meaning in relative clauses; only 'that' vs 'which' matters.",
                        "Sentence (2) needs no commas because 'which' is never used with commas."
                    ),
                    correctIndex = 0,
                    explanation = "Defining clauses (no commas) restrict which subset is meant (ONLY tourists who feed baboons); non-defining clauses (with commas) add supplementary detail about an already unique named noun ('Queen Elizabeth National Park')."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q6",
                    scenario = "A student's 28-word sentence in a UCE Rough Copy reads: 'In order to ensure that safe drinking water is always available in the school compound, the pupils boiled water, covered jerrycans tightly, and washed cups daily.' The Fair Copy limit leaves only 15 words for this point.",
                    question = "Which paraphrase trims wordiness by nearly half while keeping 100% of the factual content?",
                    options = listOf(
                        "To ensure safe water, pupils boiled water, covered jerrycans tightly, and washed cups daily.",
                        "Pupils ensured safe water in the compound by boiling it and doing clean things.",
                        "Safe drinking water is very important for every Ugandan pupil in school.",
                        "Boiling water and washing cups happened in order to ensure water."
                    ),
                    correctIndex = 0,
                    explanation = "Option A (14 words) removes filler ('In order to... is always available in the school compound') while retaining all three distinct actions (boiling, tightly covering jerrycans, daily cup washing)."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q7",
                    scenario = "In a tourism essay on western Uganda, a learner joins two ideas: 'We visited Kibale Forest. Chimpanzees are tracked by researchers there every morning.' She tries to combine them using 'where'.",
                    question = "Which sentence uses 'where' accurately without leaving a redundant 'there' or preposition error?",
                    options = listOf(
                        "We visited Kibale Forest, where chimpanzees are tracked by researchers there every morning.",
                        "We visited Kibale Forest, where chimpanzees are tracked by researchers every morning.",
                        "We visited Kibale Forest, which chimpanzees are tracked by researchers every morning.",
                        "We visited Kibale Forest, in where chimpanzees are tracked every morning."
                    ),
                    correctIndex = 1,
                    explanation = "Relative adverb 'where' already replaces 'in that place / there', so keeping 'there' or adding 'in' before 'where' is redundant and ungrammatical."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "eng_s3_t1",
            subjectId = "english",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Conditionals, Subjunctives & Workplace Writing",
            competency = "Apply conditional clauses (Types 0–3) and formal tone to draft professional job application letters, CVs, and official memoranda.",
            textbookSource = "NCDC English Language Learner's Book S3 (Ch. 1–3) • Fountain Integrated English S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Zero, First, Second & Third Conditionals",
                    overview = "Conditional sentences express cause-and-effect, realistic plans, hypothetical scenarios, and past regrets—heavily tested in UCE sentence-transformation items.",
                    keyPoints = listOf(
                        "Type 0 (General truths): If + Present Simple, Present Simple ('If water reaches 100 °C at sea level, it boils').",
                        "Type 1 (Real future possibility): If + Present Simple, will/can + base verb ('If we conserve wetlands, Kampala floods will decrease').",
                        "Type 2 (Unreal/hypothetical present/future): If + Past Simple (use 'were' for all subjects formally), would/could + base verb ('If I were the Town Clerk, I would expand recycling bins').",
                        "Type 3 (Unreal past/regret): If + Past Perfect ('had + V3'), would/could have + V3 ('If the driver had checked the brakes, the accident would not have happened')."
                    ),
                    workedExample = "Inversion (advanced UCE structure): 'Had the farmer planted drought-tolerant sorghum, he would have harvested well.' (= If the farmer had planted...)",
                    ugandaContext = "Science hypotheses, climate adaptation planning, and accident investigations require choosing the exact conditional type matching reality vs past regret."
                ),
                SummarySection(
                    heading = "Application Letters, Curriculum Vitae (CV) & Memos",
                    overview = "Senior 3 prepares learners for employment and leadership through authentic workplace documents with standardized Ugandan formats.",
                    keyPoints = listOf(
                        "Application Letter: Two addresses, Date, 'RE: APPLICATION FOR THE POST OF...', state post & where advertised, summarize relevant qualifications/experience, mention enclosed CV, close with 'Yours faithfully,' (if Sir/Madam).",
                        "Curriculum Vitae (CV): Structured headings—Personal Details (Name, Contact, Email; avoid irrelevant info like tribe/religion), Career Objective, Education Background (reverse chronological order), Work/Leadership Experience, Skills, and 2–3 Referees.",
                        "Internal Memorandum (Memo): Used WITHIN an organization. Uses TO / FROM / DATE / SUBJECT header instead of postal addresses and needs no salutation or 'Yours faithfully'."
                    ),
                    workedExample = "Memo Header:\nTO: All Heads of Department\nFROM: The Academic Registrar\nDATE: 15th April, 2026\nSUBJECT: SUBMISSION OF S3 PROJECT ASSESSMENT SCORES",
                    ugandaContext = "Youth applying for internship placements at SACCOs, NGOs, or district offices submit concise 1–2 page CVs paired with targeted cover letters."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Third Conditional", "If + Past Perfect, would have + Past Participle; expresses impossible past situations and regrets."),
                KeyTerm("Curriculum Vitae (CV)", "Structured summary of a candidate's education, skills, experience, and referees."),
                KeyTerm("Internal Memo", "Concise official communication circulating inside a single school or organization."),
                KeyTerm("Referee", "A credible person (teacher, employer, mentor) willing to verify an applicant's character and competence.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s3_t1_q1",
                    scenario = "After erratic November rains ruined 80 bags of freshly harvested maize left uncovered in an open compound in Iganga, the sub-county agricultural extension officer met the cooperative members. She wanted to express a past unreal regret—neither blaming today's weather nor implying they can change last month's harvest—while encouraging tarpaulin investment for next season.",
                    question = "Which conditional construction expresses this unfulfilled past condition and consequence with strict grammatical accuracy?",
                    options = listOf(
                        "If the cooperative members covered the maize last month, it would not spoil.",
                        "If the cooperative members had covered the maize with tarpaulins, they would not have lost the harvest.",
                        "If the cooperative members would have covered the maize, they had saved the harvest.",
                        "If the cooperative members cover the maize in November, it would not have spoilt."
                    ),
                    correctIndex = 1,
                    explanation = "Third conditional (Type 3: If + Past Perfect 'had covered', would + have + past participle 'would not have lost') expresses an unreal past condition and its missed past result."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q2",
                    scenario = "The Head Teacher of a public secondary school in Hoima needs to summon all 42 full-time teachers—already working in departments inside the same campus—to an urgent Friday afternoon moderation meeting on S3 project rubrics. The school secretary prepares a draft with two postal addresses, 'Dear Sir/Madam,', and 'Yours faithfully,' at the bottom.",
                    question = "Why should the Head Teacher reject the secretary's format, and what official document format should replace it?",
                    options = listOf(
                        "Reject it because teachers live in Hoima; replace it with an informal family letter starting 'Dear Colleagues,'.",
                        "Reject it because internal institutional notices do not use two postal addresses or external letter closings; replace it with an Internal Memorandum using TO, FROM, DATE, and SUBJECT headers.",
                        "Reject it because it lacks a Curriculum Vitae and two external referees.",
                        "Keep the two postal addresses but change 'Yours faithfully,' to 'Your loving Head Teacher,'."
                    ),
                    correctIndex = 1,
                    explanation = "Communication circulating internally within one school or organization uses a Memorandum (TO / FROM / DATE / SUBJECT), omitting postal addresses, salutations, and 'Yours faithfully'."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q3",
                    scenario = "Kato, an S3 student in Entebbe, is assembling a one-page CV for a holiday internship at a solar distribution enterprise. His draft currently lists: (1) his nursery school from 2012 before his secondary school, (2) his religion and father's clan, (3) his elder brother as his sole referee, and (4) no email address or phone number.",
                    question = "Which comprehensive revision aligns Kato's CV with standard Ugandan employer expectations?",
                    options = listOf(
                        "Put nursery school first to prove longevity, keep clan details for trust, and list three cousins as referees.",
                        "Add clear phone/email contacts, remove irrelevant personal data (religion/clan), list education in reverse chronological order (S1–S3 before PLE), and name 2–3 credible non-relative referees (e.g., headteacher, club patron) with prior permission.",
                        "Delete Education Background entirely and attach a narrative autobiography instead.",
                        "Keep only primary school details and replace referees with a signature."
                    ),
                    correctIndex = 1,
                    explanation = "Modern Ugandan CVs list current phone/email contacts, avoid discriminatory/irrelevant details (clan/religion), order education reverse-chronologically (most recent first), and provide independent credible referees."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q4",
                    scenario = "During a Youth Parliament debate on wetland encroachment in Fort Portal, an S3 delegate wishes to state a purely hypothetical proposal about holding national cabinet office: 'If I ______ the Minister of Water and Environment today, I ______ cancel every illegal sand-mining permit in wetlands immediately.'",
                    question = "Which formal Type 2 conditional verb pair correctly conveys this imaginary present role?",
                    options = listOf(
                        "am ... will",
                        "was being ... would have",
                        "were ... would",
                        "had been ... will"
                    ),
                    correctIndex = 2,
                    explanation = "Formal Standard English uses the subjunctive 'were' for all subjects ('If I were...') paired with 'would + base verb' ('would cancel') in hypothetical Type 2 conditionals."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q5",
                    scenario = "A UCE sentence transformation item reads: 'If the rural health centre had maintained its solar cold-chain fridge properly, the measles vaccines would not have spoiled.' Candidates are instructed to rewrite the sentence beginning with 'Had...' without altering the Type 3 meaning.",
                    question = "Which inverted conditional fulfills the instruction cleanly?",
                    options = listOf(
                        "Had the rural health centre maintained its solar cold-chain fridge properly, the measles vaccines would not have spoiled.",
                        "Had the rural health centre maintain its solar cold-chain fridge properly, the vaccines would not spoil.",
                        "Had maintained the rural health centre its fridge, the vaccines had not spoiled.",
                        "Had the rural health centre had maintained its fridge, the vaccines would not have spoiled."
                    ),
                    correctIndex = 0,
                    explanation = "Third-conditional inversion drops 'if' and fronts 'Had + subject + past participle' ('Had the rural health centre maintained...'), keeping 'would not have spoiled' in the main clause."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q6",
                    scenario = "Compare two conditional statements in an agricultural report from Kapchorwa:\nStatement 1: 'If farmers plant arabica seedlings under shade trees, soil moisture stays higher during dry months.'\nStatement 2: 'If our cooperative secures a hulling machine next quarter, we will sell processed coffee directly in Kampala.'\nStatement 3: 'If we had bought a huller three years ago, we would be earning higher margins right now.'",
                    question = "How do Statements 1, 2, and 3 differ in conditional type and time reference?",
                    options = listOf(
                        "1 is Type 0 (general agricultural fact), 2 is Type 1 (real future plan), and 3 is a Mixed Conditional (unreal past action affecting a present result).",
                        "All three are Type 3 conditionals because they discuss farming.",
                        "1 is Type 2 (imaginary), 2 is Type 0 (past fact), and 3 is Type 1 (future plan).",
                        "Statement 3 is grammatically wrong because 'would be earning' cannot follow 'had bought'."
                    ),
                    correctIndex = 0,
                    explanation = "Type 0 states general scientific/agricultural truth (Present + Present); Type 1 states realistic future cause-effect (Present + will); Mixed Conditional links an unreal past ('had bought') to an ongoing present result ('would be earning right now')."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q7",
                    scenario = "A Senior 3 leaver spots an advert in New Vision for an Accounts Clerk Trainee addressed to 'The Human Resource Manager, Nile Microfinance Ltd, Jinja'. She has never met the manager personally, is enclosing her CV and UCE testimonial, and begins her letter 'Dear Sir/Madam,'.",
                    question = "Which opening sentence, body focus, and complimentary close fit this formal application best?",
                    options = listOf(
                        "Start with 'How are you doing?', talk mainly about family struggles, and sign 'Yours sincerely, Mary'.",
                        "Follow 'Dear Sir/Madam,' with 'RE: APPLICATION FOR THE POST OF ACCOUNTS CLERK TRAINEE', state where she saw the advert, summarize relevant bookkeeping/ICT competencies, mention the enclosed CV, and close 'Yours faithfully,'.",
                        "Omit the RE: line, boast that she needs no training, and sign 'Your loyal servant,' without a signature.",
                        "Address the letter to 'The Editor' and end with 'Warm regards,'."
                    ),
                    correctIndex = 1,
                    explanation = "Formal job applications require a specific RE: subject line, reference to the advertisement source, evidence of relevant skills/enclosures, and 'Yours faithfully,' to match 'Dear Sir/Madam,'."
                )
            )
        ),
        StudyTopic(
            id = "eng_s3_t2",
            subjectId = "english",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Minutes, Official Reports & Complex Sentence Synthesis",
            competency = "Record structured meeting minutes, compile investigation reports with recommendations, and synthesize ideas using complex subordination and inversion.",
            textbookSource = "NCDC English Language Learner's Book S3 (Ch. 4–6) • Baroque Secondary English S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Meeting Minutes & Investigation Reports",
                    overview = "Official reports and minutes are high-frequency Section A functional tasks in UCE English Paper 1.",
                    keyPoints = listOf(
                        "Minutes Format: Title (Organization, Date, Time, Venue), Attendance (Members Present, Absent with Apology, Absent without Apology), Agenda items numbered (MIN 01/05/26: Opening Prayer, MIN 02: Reading & Confirmation of Previous Minutes, Matters Arising, New Business, A.O.B., Adjournment), and Sign-off lines for Chairperson & Secretary.",
                        "Write minutes in objective past tense & reported speech ('The Treasurer reported that UGX 450,000 had been collected').",
                        "Investigation Report Sections: Title, Terms of Reference / Introduction, Methodology (how facts were gathered), Findings (subheadings), Conclusion, and Actionable Recommendations + Writer's signature & title."
                    ),
                    workedExample = "Report Recommendation style: 'It is recommended that the school install three 10,000-litre rainwater harvesting tanks before Term 2 begins.' (Clear, actionable, formal).",
                    ugandaContext = "Prefectorial councils, PTA committees, and school environmental clubs keep formal minutes and write committee reports on cafeteria hygiene or library expansion."
                ),
                SummarySection(
                    heading = "Subordination, Participle Clauses & Correlative Conjunctions",
                    overview = "Sophisticated prose avoids repetitive simple sentences by using adverbial clauses, participle phrases, and balanced correlative pairs.",
                    keyPoints = listOf(
                        "Correlative pairs require parallel grammar: 'Neither... nor...', 'Either... or...', 'Not only... but also...', 'Both... and...'.",
                        "Negative/restrictive adverbials at the start trigger subject-auxiliary inversion: 'Not only did she win the essay prize, but she also led the debate.' 'Scarcely had the bell rung when learners entered.' 'No sooner had... than...'.",
                        "Avoid dangling participles: the subject after a participle phrase must be the true doer ('Walking through the gate, the students saw the notice'—NOT 'Walking through the gate, the notice was seen')."
                    ),
                    workedExample = "Transformation with 'No sooner... than...':\nOriginal: 'As soon as the rain stopped, the farmers resumed planting.'\nInverted: 'No sooner had the rain stopped than the farmers resumed planting.'",
                    ugandaContext = "High-scoring UCE Section B essays demonstrate variety through controlled inversion, parallel structures, and accurate participle clauses."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Matters Arising", "Agenda item reviewing progress on resolutions recorded in the previous meeting's minutes."),
                KeyTerm("A.O.B. (Any Other Business)", "Final agenda slot allowing members to raise brief items not listed earlier."),
                KeyTerm("Inversion", "Placing an auxiliary verb before the subject after front-shifted negative words like 'No sooner' or 'Not only'."),
                KeyTerm("Dangling Participle", "An opening '-ing/-ed' phrase whose implied doer does not match the subject of the main clause.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s3_t2_q1",
                    scenario = "As Secretary of the Kabale Debate Society, you are compiling the formal minutes of yesterday's executive meeting. During Item 4, Treasurer Akankwasa reported collecting UGX 320,000 in subscriptions, and Chairperson Mugisha proposed using UGX 120,000 to buy two Oxford dictionaries, which members unanimously approved. Your initial draft reads: 'Mugisha says we must buy two dictionaries now and Akankwasa has 320k.'",
                    question = "Which minute entry converts your rough notes into accurate official minute style?",
                    options = listOf(
                        "4. Dictionaries: Everyone shouted yes when Mugisha told us to spend part of the 320k.",
                        "MIN 04/05/26: Purchase of Reference Books — The Treasurer reported a balance of UGX 320,000 from member subscriptions. Following the Chairperson's proposal, members unanimously resolved to spend UGX 120,000 on two Oxford dictionaries.",
                        "I asked Mugisha whether he could buy dictionaries tomorrow from the club money.",
                        "Chairperson: Please buy two Oxford dictionaries immediately using UGX 120,000!"
                    ),
                    correctIndex = 1,
                    explanation = "Official minutes use numbered minute codes, third-person objective nouns ('The Treasurer', 'members'), formal past-tense reporting verbs ('reported', 'resolved'), and exact figures."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q2",
                    scenario = "In Mbale, repeated loud music from a neighbouring welding shed disrupted S3 evening prep near the school library. The Head Teacher appointed a three-student fact-finding committee to interview librarians, measure sound levels at 5:00 p.m. and 8:00 p.m., and propose both immediate and long-term remedies within one week.",
                    question = "Which structural sequence organizes their formal investigation report in strict UNEB order?",
                    options = listOf(
                        "Title -> Salutation -> Opening Prayer -> A.O.B. -> Signatures",
                        "Title -> Introduction / Terms of Reference -> Methodology (interviews & timed sound checks) -> Findings (with subheadings) -> Conclusion -> Actionable Recommendations -> Writer's Signature & Title",
                        "Recommendations -> Findings -> Informal Greeting -> Bibliography",
                        "Attendance List -> Matters Arising -> New Business -> Adjournment"
                    ),
                    correctIndex = 1,
                    explanation = "Investigation reports establish their mandate (Terms of Reference) and evidence-gathering steps (Methodology) before presenting Findings, Conclusions, and practical Recommendations."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q3",
                    scenario = "In a feature article about rural health-centre electrification in Yumbe, a candidate wants to emphasize how instantaneously solar power restored lighting to the maternity ward: 'The technician switched on the lithium inverter. Immediately, the delivery room lights shone brightly.' The rubric requires transforming this with 'No sooner...' at the start.",
                    question = "Which inverted synthesis avoids ALL tense, auxiliary, and conjunction traps?",
                    options = listOf(
                        "No sooner did the technician switched on the lithium inverter when the delivery room lights shone brightly.",
                        "No sooner had the technician switched on the lithium inverter than the delivery room lights shone brightly.",
                        "No sooner the technician had switched on the lithium inverter than the delivery room lights shone brightly.",
                        "No sooner had the technician switched on the lithium inverter when the delivery room lights shone brightly."
                    ),
                    correctIndex = 1,
                    explanation = "Fronted 'No sooner' triggers Past Perfect inversion ('had the technician switched') and strictly requires 'than' (not 'when'—'when' pairs with 'Hardly/Scarcely')."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q4",
                    scenario = "Read this opening sentence from an S3 travel essay on Queen Elizabeth National Park: 'Cruising quietly past the papyrus reed-beds at sunrise, a pod of twelve hippos and several pied kingfishers were photographed by our geography group.' Your teacher flags a structural syntax flaw that creates an unintended humorous image.",
                    question = "What syntactic error weakens the sentence, and which revision resolves it cleanly?",
                    options = listOf(
                        "It is a comma splice; replace the comma after 'sunrise' with a semicolon.",
                        "It contains a dangling participle implying the hippos and kingfishers were cruising; revise the main clause subject to the real doer: '...our geography group photographed a pod of twelve hippos and several pied kingfishers.'",
                        "It misuses passive voice because 'were photographed' cannot refer to wildlife.",
                        "It lacks 'Not only' at the beginning of the participle clause."
                    ),
                    correctIndex = 1,
                    explanation = "An introductory participle phrase ('Cruising quietly...') must modify the grammatical subject immediately after the comma; putting 'our geography group' as the subject eliminates the dangling modifier."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q5",
                    scenario = "While drafting a report praising a new community reading hub in Lira, you want to combine two points into one emphatic sentence starting with 'Not only...': (1) The hub lends UCE textbooks free to day scholars; (2) It hosts evening adult-literacy workshops for market mothers.",
                    question = "Which sentence achieves both correct negative-adverbial inversion and parallel clause structure?",
                    options = listOf(
                        "Not only the hub lends UCE textbooks free to day scholars, but also hosts evening adult-literacy workshops.",
                        "Not only does the reading hub lend UCE textbooks free to day scholars, but it also hosts evening adult-literacy workshops for market mothers.",
                        "Not only lends the reading hub UCE textbooks free, but also it hosts evening workshops.",
                        "Not only did the hub lending UCE textbooks free, it hosted evening workshops too."
                    ),
                    correctIndex = 1,
                    explanation = "Fronted 'Not only' requires do-support inversion ('does the reading hub lend'—base verb after 'does') paired with 'but it also hosts...' for grammatical symmetry."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q6",
                    scenario = "A school secretary records attendance at a Science Committee meeting where 9 members exist: 6 attended, 2 sent written apologies (Ms. Achieng and Mr. Twinomujuni), and 1 stayed away without informing anyone (Mr. Bbaale). Later, under 'Matters Arising', Mr. Twinomujuni was wrongly recorded as present, and a brand-new proposal for next term's science fair was filed under 'Matters Arising'.",
                    question = "Which two procedural corrections fix the minutes accurately?",
                    options = listOf(
                        "Move Ms. Achieng and Mr. Twinomujuni to 'Absent with Apology', list Mr. Bbaale under 'Absent without Apology', and move the brand-new science fair proposal to 'New Business' (since 'Matters Arising' only covers follow-up on previous minutes).",
                        "Combine all three absent teachers under 'Present' and put everything under 'A.O.B.'.",
                        "Delete 'Matters Arising' from all school minutes permanently and place apologies at the very bottom.",
                        "Put Mr. Bbaale under 'Absent with Apology' so the committee avoids conflict."
                    ),
                    correctIndex = 0,
                    explanation = "Minutes distinguish Present, Absent with Apology, and Absent without Apology accurately, and restrict 'Matters Arising' strictly to updates from the prior meeting's minutes."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q7",
                    scenario = "In a UCE synthesis task, candidates must join two sentences using 'Neither... nor...' while paying close attention to verb agreement: 'The head girl did not inspect the water tanks. The two dormitory captains did not inspect the water tanks either.' Notice the second subject is plural ('the two dormitory captains').",
                    question = "Which combined sentence obeys 'Neither... nor...' parallelism and proximity verb agreement?",
                    options = listOf(
                        "Neither the head girl nor the two dormitory captains inspected the water tanks (or: has/have — if present, 'have'; if past, 'inspected' without 'did not').",
                        "Neither the head girl nor the two dormitory captains did not inspect the water tanks.",
                        "Neither did the head girl inspect the tanks nor the two dormitory captains didn't.",
                        "Neither the head girl or the two dormitory captains inspected the water tanks."
                    ),
                    correctIndex = 0,
                    explanation = "'Neither... nor...' is already negative (never add 'not'), pairs 'neither' strictly with 'nor' (never 'or'), and in present/auxiliary tenses agrees with the nearer subject ('captains')."
                )
            )
        ),
        StudyTopic(
            id = "eng_s3_t3",
            subjectId = "english",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Critical Reading, Tone, Irony & Speech Writing",
            competency = "Analyze authorial tone, mood, irony, and persuasive rhetoric in texts, and write engaging speeches tailored to specific Ugandan audiences.",
            textbookSource = "NCDC English Language Learner's Book S3 (Ch. 7–8) • Longhorn Secondary English S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Tone, Mood, Attitude & Irony in Comprehension",
                    overview = "UCE comprehension moves beyond surface literal facts to ask about the writer's attitude, tone, irony, and intended effect on readers.",
                    keyPoints = listOf(
                        "Tone reflects the WRITER'S attitude toward the subject (e.g., admiring, critical, sarcastic, empathetic, urgent, cautious), revealed through word choice (diction).",
                        "Mood is the emotional atmosphere experienced by the READER (e.g., tense, hopeful, mournful, celebratory).",
                        "Irony occurs when reality contrasts sharply with expectation or literal words: Verbal irony (saying the opposite for emphasis), Situational irony (a fire station burning down).",
                        "Rhetorical questions engage audiences and provoke reflection without expecting an immediate spoken answer."
                    ),
                    workedExample = "Tone identification: 'While billboards boast of smart cities, commuters still wade knee-deep through uncollected plastic after every shower.' Contrast between 'boast' and 'wade knee-deep' creates an ironic, critical tone.",
                    ugandaContext = "Analyzing newspaper columns on urban waste, youth employment, and conservation reveals how writers blend irony and statistics to persuade policymakers."
                ),
                SummarySection(
                    heading = "Formal Speech Writing & Oral Delivery Techniques",
                    overview = "Speeches blend structured argument with direct human connection, opening with protocol recognition and closing with a memorable call to action.",
                    keyPoints = listOf(
                        "Protocol Salutation: Address dignitaries in descending order of rank ('The Guest of Honour, the District Education Officer, the Head Teacher, Staff, Parents, and Fellow Learners, good morning').",
                        "Hook & Thesis: Open with a striking statistic, brief anecdote, or rhetorical question, then state your clear speech purpose.",
                        "Rhetorical Devices: Repetition/Anaphora ('Together we can plant; together we can protect; together we can prosper'), Rule of Three, inclusive pronouns ('we', 'our'), and signposting ('Turning to my second point...').",
                        "Conclusion: Summarize core message, issue a specific call to action, and thank the audience ('Thank you for listening')."
                    ),
                    workedExample = "Rule of Three in a Health Club speech: 'Safe water is not a luxury; it is the foundation of attendance, the shield against disease, and the promise of a productive community.'",
                    ugandaContext = "Head Prefects, Scouts leaders, and S3 Youth Champions deliver speeches on Independence Day, World Environment Day, and Parent-Teacher Annual General Meetings."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Authorial Tone", "The writer's attitude toward the topic or audience conveyed through diction and imagery."),
                KeyTerm("Situational Irony", "An outcome that turns out the exact opposite of what characters or readers logically expected."),
                KeyTerm("Protocol Order", "Courteous sequence of addressing guests from highest rank down to peers at the start of a speech."),
                KeyTerm("Anaphora", "Deliberate repetition of an opening word or phrase across successive clauses for rhetorical emphasis.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s3_t3_q1",
                    scenario = "You are delivering the keynote youth address at Masindi Secondary School's Tree Planting Day. Seated in the front row are the District Environment Officer (Guest of Honour), the Board Chairperson, the Head Teacher, teaching staff, LC1 community elders, parents, and fellow learners. Your draft currently opens: 'Hi everyone, dear Sir/Madam, I am here to tell you why trees matter!'",
                    question = "Which revised opening satisfies formal speech protocol, audience connection, and purpose framing?",
                    options = listOf(
                        "'Dear Sir/Madam and friends, RE: PLANTING TREES IN MASINDI.'",
                        "'The Guest of Honour, the District Environment Officer, our Board Chairperson, the Head Teacher, staff, respected elders, parents, and fellow learners, good morning. Look around our compound—how many of us remember the shade we lost in last year's windstorm?'",
                        "'Fellow students, parents, teachers, and oh yes the Environment Officer in front, hello guys.'",
                        "'To whom it may concern, minutes of our Tree Planting Day begin now.'"
                    ),
                    correctIndex = 1,
                    explanation = "Formal speeches observe descending protocol order (Guest of Honour down to fellow learners) followed by an engaging rhetorical hook connecting the audience immediately to the local issue."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q2",
                    scenario = "Read this excerpt from a newspaper commentary on municipal sanitation: 'Last quarter, the town council spent UGX 18 million erecting glossy billboards urging citizens to \"Keep Our Streets Spotless,\" yet installed zero public rubbish bins along a three-kilometre market avenue and left burst sewage drains unpatched for six weeks.'",
                    question = "Which combination of literary device and authorial tone best explains how the writer critiques the council?",
                    options = listOf(
                        "Situational irony (contrasting costly slogans with zero practical bins) creating a sharp, critical tone.",
                        "Verbal praise creating an optimistic and celebratory tone toward municipal spending.",
                        "Personification of rubbish bins creating a mournful, nostalgic mood.",
                        "Hyperbole creating an indifferent and detached tone."
                    ),
                    correctIndex = 0,
                    explanation = "Spending UGX 18 million on anti-litter slogans while providing zero bins is textbook situational irony, exposing incompetence with a pointedly critical tone."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q3",
                    scenario = "In a national Youth STEM Forum speech in Kampala, Amina seeks to persuade district leaders to fund practical science kits rather than rote theory. She writes: 'When we equip a school laboratory, we ignite curiosity; when we mentor a young woman, we uplift an entire household; when we invest in practical science, we secure Uganda's industrial future.'",
                    question = "Which two rhetorical devices combine in Amina's sentence to build persuasive climax?",
                    options = listOf(
                        "Passive voice and informal slang reducing distance with officials.",
                        "Anaphora ('When we...') and Tricolon/Rule of Three scaling impact outward from laboratory to household to nation.",
                        "Sarcasm and understatement mocking traditional classrooms.",
                        "Dangling participles and comma splices accelerating pace."
                    ),
                    correctIndex = 1,
                    explanation = "Repeating 'when we...' at the start of three successive parallel clauses (anaphora + tricolon) creates rhythmic climax from micro-level (lab) to macro-level (nation)."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q4",
                    scenario = "Compare two descriptions of the same rural nurse in Dokolo:\nText A: 'For thirty years, Nurse Apio's steady hands have stitched wounds by lantern light, calming anxious mothers with unhurried patience that outlasted every power outage.'\nText B: 'Nurse Apio simply did her routine shifts at the small clinic until retirement.'",
                    question = "How does the writer's diction in Text A establish a completely different tone and mood from Text B?",
                    options = listOf(
                        "Text A uses admiring, appreciative diction ('steady hands', 'unhurried patience', 'outlasted') to create a deeply respectful tone and warm mood, whereas Text B is flat and detached.",
                        "Text A uses sarcastic exaggeration to mock lantern light, while Text B shows deep admiration.",
                        "Both texts convey identical grief and anger toward rural clinics.",
                        "Text A uses technical medical jargon to confuse readers."
                    ),
                    correctIndex = 0,
                    explanation = "Specific evaluative words ('steady', 'calming', 'unhurried patience') reveal authorial reverence and evoke emotional warmth in the reader, unlike Text B's neutral summary."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q5",
                    scenario = "As outgoing Head Prefect addressing the entire school, parents, and teachers at Leavers' Assembly, Nsubuga has already reviewed two academic successes and one discipline challenge. He wants his final 40 words to inspire action without sounding abrupt or slipping into letter-writing habits.",
                    question = "Which closing lines achieve strong speech resonance?",
                    options = listOf(
                        "'So yeah, that's everything I wrote down on my card—bye everyone!'",
                        "'Let every incoming prefect lead with integrity, every candidate study with discipline, and every learner guard the clean name of this school—starting today. Thank you for listening.'",
                        "'Yours faithfully, Nsubuga Ivan, Outgoing Head Prefect.'",
                        "'Wait, let me also add ten new points I forgot to put in my introduction.'"
                    ),
                    correctIndex = 1,
                    explanation = "An effective speech ending uses inclusive parallel appeal ('Let every...'), a concrete call to action ('starting today'), and a courteous closing phrase ('Thank you for listening')—never 'Yours faithfully'."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q6",
                    scenario = "During a debate on youth sports, a speaker notices her opponent frowning while checking a phone, and hears murmuring at the back of the hall. Instead of shouting louder, she pauses briefly and says: 'Ask yourself honestly: would our district lose fewer youth to street idleness if every parish maintained one floodlit pitch?'",
                    question = "Why is this rhetorical question strategically effective at this point in the speech?",
                    options = listOf(
                        "It demands that every audience member shout 'Yes' or 'No' at once to waste time.",
                        "It re-captures wandering attention, shifts listeners into active reflection, and implies its own self-evident answer supporting her argument.",
                        "It admits she does not know the answer and asks the opponent for data.",
                        "It replaces the need for any supporting evidence throughout the rest of the speech."
                    ),
                    correctIndex = 1,
                    explanation = "A well-placed rhetorical question breaks monotony, invites silent mental agreement from listeners, and reinforces the speaker's claim without expecting an oral floor reply."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q7",
                    scenario = "Read this line spoken by a frustrated farmer after a faulty borehole broke down for the fifth time in a month right after the contractor's grand ribbon-cutting ceremony: 'Oh, wonderful! Nothing says engineering excellence quite like carrying jerrycans three kilometres the very next morning!'",
                    question = "Which specific form of irony is the farmer using, and what emotion underlies it?",
                    options = listOf(
                        "Verbal irony (sarcasm), saying 'wonderful' and 'engineering excellence' to mean the exact opposite out of bitter frustration.",
                        "Situational irony only, because the speaker is genuinely celebrating the contractor's skill.",
                        "Simile, comparing jerrycans to engineering excellence.",
                        "Euphemism, hiding the distance to the water source."
                    ),
                    correctIndex = 0,
                    explanation = "When a speaker deliberately praises failure ('wonderful', 'engineering excellence') to express biting criticism and frustration, it is verbal irony (specifically sarcasm)."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "eng_s4_t1",
            subjectId = "english",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Expository, Discursive & Argumentative Essays",
            competency = "Plan, structure, and revise cohesive expository and argumentative essays demonstrating balanced reasoning, evidence, and lexical precision.",
            textbookSource = "NCDC English Language Learner's Book S4 (Ch. 1–3) • UCE Competency English S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Essay Planning: Thesis, Topic Sentences & Counter-Arguments",
                    overview = "UCE Paper 1 Composition rewards well-planned essays where every paragraph develops a distinct point linked clearly to a central thesis.",
                    keyPoints = listOf(
                        "Discursive vs Argumentative: Discursive essays explore both sides neutrally before weighing a conclusion; Argumentative essays take a clear stand in the thesis and refute counter-arguments.",
                        "4–5 Paragraph Blueprint: Introduction (Hook + Context + Clear Thesis) -> Body 1 & 2 (Strongest supporting arguments with concrete evidence) -> Body 3 (Acknowledge strongest counter-argument + Refutation) -> Conclusion (Restate thesis freshly + Future implication).",
                        "Cohesion devices: pronoun reference ('This challenge...'), transitional adverbs ('Consequently', 'Conversely', 'Admittedly'), and varied sentence lengths.",
                        "Word choice: replace vague verbs ('do', 'get', 'make things bad') with exact verbs ('implement', 'acquire', 'undermine')."
                    ),
                    workedExample = "Thesis statement (Argumentative): 'Integrating vocational agriculture and coding into Uganda's secondary schools equips youth with practical self-employment skills, reduces urban unemployment, and accelerates rural innovation.'",
                    ugandaContext = "Common UCE prompts address youth entrepreneurship, climate resilience, rural-urban migration, digital learning, and balancing cultural heritage with modernization."
                ),
                SummarySection(
                    heading = "Proofreading & Eliminating High-Frequency UCE Errors",
                    overview = "Final 5-minute editing protects marks lost to sentence fragments, comma splices, spelling confusion, and tense drift.",
                    keyPoints = listOf(
                        "Fix comma splices ('The rain stopped, the farmers went out') using a semicolon, full stop, or conjunction ('The rain stopped, so the farmers went out').",
                        "Watch commonly confused pairs: affect (verb) vs effect (noun); lose (misplace) vs loose (not tight); principal (head/main) vs principle (rule); practice (noun) vs practise (verb in British/Ugandan standard); stationery (paper) vs stationary (still).",
                        "Avoid run-on sentences and unmatched prepositions: 'discuss about' -> 'discuss' (no 'about'); 'comprise of' -> 'comprise' (or 'consist of'); 'cope up with' -> 'cope with'; 'return back' -> 'return'.",
                        "Maintain British/Ugandan spelling consistency ('programme', 'centre', 'colour', 'behaviour')."
                    ),
                    workedExample = "Error hunt: 'We discussed about how to cope up with loose of soil fertility.' -> Corrected: 'We discussed how to cope with loss of soil fertility.'",
                    ugandaContext = "UNEB examiners specifically penalize East Africanism interference errors such as 'discuss about', 'return back', and 'cope up with'."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Thesis Statement", "The central claim or guiding argument stated clearly at the end of an essay's introduction."),
                KeyTerm("Comma Splice", "Punctuation error of joining two independent clauses with only a comma."),
                KeyTerm("Counter-Argument", "An opposing viewpoint acknowledged and refuted to strengthen credibility."),
                KeyTerm("Cohesion", "Grammatical and lexical linking that holds sentences and paragraphs together smoothly.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s4_t1_q1",
                    scenario = "While peer-reviewing an S4 discursive essay on youth agribusiness in Wakiso, you spot four high-frequency UNEB errors packed into a single sentence: 'Last week the cooperative committee discussed about how youths can cope up with high fuel costs, the farmers returned back home encouraged.' Your teacher asks for one clean edit fixing all East Africanisms and the comma splice.",
                    question = "Which corrected sentence eliminates every preposition/redundancy error and fixes the comma splice?",
                    options = listOf(
                        "Last week the cooperative committee discussed how youths can cope with high fuel costs, and the farmers returned home encouraged.",
                        "Last week the cooperative committee discussed about how youths can cope with high fuel costs; the farmers returned back home encouraged.",
                        "Last week the cooperative committee discussed how youths can cope up with high fuel costs, so the farmers returned home encouraged.",
                        "Last week the cooperative committee discussed how youths can cope with high fuel costs, the farmers returned home encouraged."
                    ),
                    correctIndex = 0,
                    explanation = "'Discuss' takes no 'about', 'cope with' takes no 'up', 'return' takes no 'back', and joining two independent clauses with ', and' (or a semicolon) eliminates the comma splice."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q2",
                    scenario = "A UCE Paper 1 prompt asks: 'Should secondary schools permit controlled use of tablets and smartphones during supervised research lessons?' Candidate A writes an argumentative essay supporting controlled use; in Body Paragraph 3 she wants to handle opposition views without contradicting her own thesis.",
                    question = "Which paragraph design handles a counter-argument most effectively in an argumentative essay?",
                    options = listOf(
                        "Avoid mentioning any risks of smartphones so examiners think there are none.",
                        "Concede the strongest objection fairly ('Admittedly, unmonitored devices risk social-media distraction...'), then refute it using realistic school controls (locked Wi-Fi, teacher-supervised hours, charging lockers) and link back to the thesis.",
                        "Switch sides completely in Paragraph 3 and conclude that devices should be banned altogether.",
                        "Insert a three-sentence personal story about losing a phone in a taxi."
                    ),
                    correctIndex = 1,
                    explanation = "Mature argumentative writing anticipates the strongest opposing objection, grants what is reasonable, and shows why structured safeguards overcome that objection while reinforcing the thesis."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q3",
                    scenario = "An S4 essay analyzing urban transport bottlenecks in Kampala contains four blank slots testing commonly confused homophones/spelling pairs: 'Unplanned roadside vending has a severe ______ on traffic flow; when ______ commuter vans block junctions, passengers ______ productive hours and drivers abandon the ______ of lane discipline.'",
                    question = "Which ordered sequence completes all four blanks in standard Ugandan/British English?",
                    options = listOf(
                        "affect ... stationery ... loose ... principal",
                        "effect ... stationary ... lose ... principle",
                        "effect ... stationery ... loose ... principle",
                        "affect ... stationary ... lose ... principal"
                    ),
                    correctIndex = 1,
                    explanation = "'Effect' is the noun after 'severe'; 'stationary' means motionless/parked ('stationery' is paper); 'lose' is the verb meaning suffer loss ('loose' = untight); and 'principle' means guiding rule ('principal' = main/head)."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q4",
                    scenario = "During final proofreading of an agriculture project report, an S4 learner checks this line: 'Our demonstration farm comprises of four paddocks, and our club members practice rotational grazing to protect the soil.' Under British/Ugandan examination spelling and preposition standards, two subtle errors remain.",
                    question = "Which two edits make the sentence 100% compliant with UNEB British-standard conventions?",
                    options = listOf(
                        "Change 'comprises of' to 'comprises' (or 'consists of'), and change the verb 'practice' to 'practise'.",
                        "Keep 'comprises of', and change 'rotational' to 'rotation'.",
                        "Change 'four paddocks' to 'four paddock', and keep 'practice'.",
                        "Change 'comprises of' to 'comprises', and leave verb 'practice' with a 'c'."
                    ),
                    correctIndex = 0,
                    explanation = "'Comprise' never takes 'of', and British/Ugandan English distinguishes noun 'practice' (with 'c') from verb 'practise' (with 's')."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q5",
                    scenario = "Read this repetitive paragraph from a student essay: 'Solar mini-grids lower kerosene costs. Also, they cut indoor smoke. Also, learners study longer at night. Also, clinics preserve vaccines safely. Also, small shops charge phones locally.' Although every fact is true, the examiner penalizes mechanical style.",
                    question = "Which revision best transforms these five choppy sentences into cohesive, high-scoring prose?",
                    options = listOf(
                        "Replace all four instances of 'Also' with 'Furthermore' so each sentence stays separate.",
                        "Combine related benefits using varied syntax and logical connectors: 'Beyond lowering kerosene costs and reducing indoor smoke, solar mini-grids extend evening study hours; consequently, clinics preserve vaccines reliably while local enterprises expand phone-charging services.'",
                        "Remove all periods and join all five sentences with commas.",
                        "Delete three benefits so only two short sentences remain."
                    ),
                    correctIndex = 1,
                    explanation = "Synthesizing ideas with prepositional openers ('Beyond...'), cause-effect connectors ('consequently'), semicolons, and subordination eliminates monotonous 'Also' repetition."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q6",
                    scenario = "Compare two essay introductions responding to the prompt: 'Discuss the impact of rural-urban migration on Uganda's agricultural sector.'\nIntro 1: 'Rural-urban migration is when people move from villages to towns. In this essay I am going to talk about many points.'\nIntro 2: 'Every year, thousands of energetic youths leave rural districts like Pallisa and Bundibugyo for Kampala, seeking formal wages; yet while urban remittances support families, this departure strains farm labour and ages the rural workforce unless rural agro-processing creates viable local incomes.'",
                    question = "Why does Intro 2 score significantly higher in UNEB UCE composition assessment?",
                    options = listOf(
                        "Intro 2 avoids robotic meta-talk ('In this essay I am going to talk'), anchors the issue in concrete Ugandan reality, balances two perspectives, and closes with a clear analytical thesis.",
                        "Intro 2 is better solely because it contains two district names even though it lacks a thesis.",
                        "Intro 1 is actually stronger because dictionary definitions open every top essay.",
                        "Intro 2 is an argumentative rant that ignores positive effects like remittances."
                    ),
                    correctIndex = 0,
                    explanation = "Strong introductions hook readers with realistic context, eschew mechanical announcement phrases ('I am going to talk about'), and culminate in a nuanced thesis statement."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q7",
                    scenario = "A candidate writing a discursive essay on 'Should Uganda prioritize hydro-electric dams over solar mini-grids?' writes three body paragraphs praising hydro-electricity, zero paragraphs examining solar mini-grids, and ends with 'Therefore dams are best.'",
                    question = "What critical prompt-fulfillment error did the candidate commit?",
                    options = listOf(
                        "Ignoring the comparative/discursive demand to weigh BOTH hydro-electric dams and solar mini-grids fairly before drawing a reasoned conclusion.",
                        "Using formal vocabulary instead of conversational idioms.",
                        "Failing to include two postal addresses at the top of the essay.",
                        "Writing three body paragraphs instead of one long block."
                    ),
                    correctIndex = 0,
                    explanation = "A comparative or discursive prompt ('prioritize X over Y' / 'Discuss') demands balanced evaluation of BOTH options' strengths and limits before justifying a weighed conclusion."
                )
            )
        ),
        StudyTopic(
            id = "eng_s4_t2",
            subjectId = "english",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Integrated Comprehension, Synthesis & Nuanced Vocabulary",
            competency = "Synthesize ideas across multi-paragraph passages, evaluate writer's craft and implicit bias, and choose precise vocabulary, idioms, and phrasal verbs.",
            textbookSource = "NCDC English Language Learner's Book S4 (Ch. 4–5) • MK Secondary English S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Synthesizing Multi-Source Information & Implicit Meaning",
                    overview = "New Lower Secondary UCE assessments require candidates to integrate information across paragraphs or contrasting perspectives and justify recommendations with textual proof.",
                    keyPoints = listOf(
                        "Synthesis means combining ideas from two or more parts of a text (or two texts) to answer a practical problem, rather than lifting isolated lines verbatim.",
                        "When asked to 'use your own words as far as possible', paraphrase key nouns/verbs accurately without altering facts or numbers.",
                        "Evaluate evidence strength: distinguish statistical surveys and expert testimony from anecdotes or emotional exaggeration.",
                        "Track pronoun chains ('this initiative', 'such reluctance', 'the latter') to identify exact antecedents in dense passages."
                    ),
                    workedExample = "Antecedent check: 'Although hydro-power expansion boosted industrial parks, grid losses and rural connection fees slowed household uptake; the latter remained the biggest barrier in villages.' Here 'the latter' refers specifically to 'rural connection fees'.",
                    ugandaContext = "Reading Uganda Vision 2040 briefs, NEMA environmental impact summaries, and East African Community trade articles demands accurate multi-paragraph synthesis."
                ),
                SummarySection(
                    heading = "Phrasal Verbs, Prepositions & Idiomatic Precision",
                    overview = "UCE grammar items frequently test phrasal verbs and exact prepositional collocations that alter meaning completely when misused.",
                    keyPoints = listOf(
                        "High-frequency phrasal verbs: 'put off' (postpone) vs 'put out' (extinguish); 'call off' (cancel) vs 'call on' (visit/appeal); 'look up to' (respect) vs 'look down on' (despise); 'bring about' (cause); 'turn down' (reject).",
                        "Fixed prepositions: 'accused OF', 'charged WITH', 'congratulate ON', 'prefer X TO Y', 'comply WITH', 'abstain FROM', 'capable OF'.",
                        "Question tags: Positive statement -> negative tag ('She passed Mathematics, didn't she?'); Negative/semi-negative statement ('hardly', 'seldom', 'scarcely', 'never') -> positive tag ('He seldom misses class, does he?'). Exception: 'I am right, aren't I?' and 'Let's go, shall we?'."
                    ),
                    workedExample = "Question tag trap: 'Scarcely anyone arrived before 7:00 a.m., did they?' ('Scarcely' makes the main clause negative, so the tag is positive; 'anyone' takes pronoun 'they').",
                    ugandaContext = "Precision with phrasal verbs and prepositions prevents costly miscommunication in legal notices, customer service, and national exams."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Paraphrase", "Restating a writer's meaning accurately in fresh wording without copying sentences word-for-word."),
                KeyTerm("The Latter", "Reference expression pointing back to the second of two previously mentioned items."),
                KeyTerm("Phrasal Verb", "A verb combined with a preposition or adverb creating a distinct idiomatic meaning (e.g., 'call off')."),
                KeyTerm("Question Tag", "Short interrogative ending attached to a statement for confirmation, inverting polarity.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s4_t2_q1",
                    scenario = "Heavy overnight downpours left the Fort Portal stadium pitch waterlogged hours before the regional football semi-final. The tournament secretary announces: 'We are NOT cancelling the match; instead, we must ______ the fixture until next Friday, and all scouts must ______ the floodlights around the changing rooms before leaving.'",
                    question = "Which pair of phrasal verbs conveys 'postpone' and 'extinguish/turn off' accurately?",
                    options = listOf(
                        "call off ... put up",
                        "put off ... put out",
                        "turn down ... call on",
                        "put out ... put off"
                    ),
                    correctIndex = 1,
                    explanation = "'Put off' means postpone to a later date ('call off' means cancel permanently), while 'put out' means extinguish/switch off lights or fires."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q2",
                    scenario = "Read this dense UCE passage sentence carefully: 'Although off-grid solar installations cut household paraffin expenses and reduce respiratory smoke, grid transmission losses and steep initial connection tariffs still slow rural uptake, with the latter forcing low-income families in Napak to rely on shared charging kiosks.'",
                    question = "What specific barrier does 'the latter' refer to, and what practical consequence does the sentence attribute to it?",
                    options = listOf(
                        "Household paraffin expenses, forcing families to buy solar panels.",
                        "Steep initial connection tariffs (the second of the two barriers named), forcing low-income families to use shared charging kiosks.",
                        "Grid transmission losses (the first barrier), eliminating respiratory smoke.",
                        "Off-grid solar installations, cutting kerosene use in towns."
                    ),
                    correctIndex = 1,
                    explanation = "Within the contrasting pair of barriers ('grid transmission losses' and 'steep initial connection tariffs'), 'the latter' points strictly to the second item—steep initial connection tariffs."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q3",
                    scenario = "An S4 prefect writes a formal speech praising her school's robotics team after winning nationals in Kampala: 'I warmly congratulate the team ______ their victory; unlike clubs that complain, they abstained ______ excuses, complied ______ every safety rule, and proved capable ______ solving real community problems.'",
                    question = "Which sequence of fixed prepositions fills all four blanks accurately?",
                    options = listOf(
                        "for ... to ... on ... to",
                        "on ... from ... with ... of",
                        "with ... of ... to ... for",
                        "upon ... against ... by ... in"
                    ),
                    correctIndex = 1,
                    explanation = "Standard English prepositional collocations are strictly: 'congratulate ON', 'abstain FROM', 'comply WITH', and 'capable OF'."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q4",
                    scenario = "Examine three tricky UCE question-tag items from a panel interview:\n(1) 'Hardly any candidates failed the practical, ______?'\n(2) 'Let's verify the attendance sheet before sealing the envelopes, ______?'\n(3) 'I am responsible for storing the specimen jars, ______?'",
                    question = "Which trio of question tags handles negative polarity, 'Let's', and 'I am' exceptions correctly?",
                    options = listOf(
                        "(1) didn't they  (2) will we  (3) amn't I",
                        "(1) did they  (2) shall we  (3) aren't I",
                        "(1) did he  (2) shan't we  (3) isn't it",
                        "(1) didn't they  (2) shall we  (3) aren't I"
                    ),
                    correctIndex = 1,
                    explanation = "'Hardly' makes clause (1) negative so the tag is positive ('did they'); 'Let's' always takes 'shall we'; and positive 'I am' takes the standard irregular tag 'aren't I'."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q5",
                    scenario = "Compare two sentences on study habits: (A) 'I prefer revising Biology at dawn ______ cramming past midnight.' (B) 'I would rather revise Biology at dawn ______ cram past midnight.' Many learners mix up the linking words required after 'prefer' and 'would rather'.",
                    question = "Which pair of linking words fits (A) and (B) respectively?",
                    options = listOf(
                        "(A) than ... (B) to",
                        "(A) to ... (B) than",
                        "(A) over than ... (B) than",
                        "(A) to ... (B) to"
                    ),
                    correctIndex = 1,
                    explanation = "'Prefer [gerund/noun] TO [gerund/noun]' takes 'to', whereas 'would rather [bare infinitive] THAN [bare infinitive]' takes 'than'."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q6",
                    scenario = "A UCE passage cites two sources on youth savings in Soroti: Paragraph 1 quotes a UBOS household survey of 2,400 youth showing SACCO members saved 32% more than non-members; Paragraph 2 quotes a single shopkeeper saying 'Young people today never save anything at all.' A comprehension item asks you to synthesize how reliable both claims are.",
                    question = "Which synthesis evaluates the two pieces of evidence fairly?",
                    options = listOf(
                        "Both claims are equally scientific because both appear inside the same passage.",
                        "The UBOS survey of 2,400 youth provides systematic empirical evidence across the sample, whereas the shopkeeper's remark is an unverified personal generalization contradicted by the survey data.",
                        "The shopkeeper's opinion disproves the UBOS survey because he sees customers every day.",
                        "Neither source contains any factual information about youth savings."
                    ),
                    correctIndex = 1,
                    explanation = "Critical reading weighs large systematic survey data (UBOS, n=2,400) far above sweeping anecdotal generalizations ('never save anything') from a single observer."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q7",
                    scenario = "A UCE candidate is asked to paraphrase this 22-word sentence in her own words without losing meaning: 'Because seasonal feeder roads in Bundibugyo turn impassable during heavy rains, cocoa farmers frequently lose perishable harvests before reaching town markets.'",
                    question = "Which paraphrase changes structure and vocabulary accurately while preserving ALL cause-and-effect details?",
                    options = listOf(
                        "Cocoa farmers in Bundibugyo dislike rainy seasons because town markets charge high fees.",
                        "Flooded rural access roads during downpours often prevent Bundibugyo cocoa growers from transporting their produce before it spoils.",
                        "Because seasonal feeder roads in Bundibugyo turn impassable during heavy rains, cocoa farmers lose harvests.",
                        "All Bundibugyo farmers stopped growing cocoa after heavy rains damaged town roads."
                    ),
                    correctIndex = 1,
                    explanation = "Option B genuinely paraphrases ('turn impassable' -> 'flooded', 'perishable harvests' -> 'before it spoils', 'cocoa farmers' -> 'cocoa growers') while retaining the exact cause, location, and consequence."
                )
            )
        ),
        StudyTopic(
            id = "eng_s4_t3",
            subjectId = "english",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "UCE Competency Synthesis: Scenario Functional & Creative Tasks",
            competency = "Respond to authentic UNEB UCE scenario-based assessment tasks by selecting the appropriate text type, audience register, summary points, and creative voice.",
            textbookSource = "NCDC UCE Specimen Items & English S4 Revision Guide • Baroque / Fountain UCE",
            summarySections = listOf(
                SummarySection(
                    heading = "Decoding UCE Competency-Based Functional Writing Prompts",
                    overview = "Under the New Lower Secondary UCE format, Section A/B tasks present a realistic community problem and ask you to produce a tailored document (article, speech, memo, report, letter, or dialogue) that resolves it.",
                    keyPoints = listOf(
                        "Apply the RAFT check before writing: Role (Who are you—prefect, journalist, youth leader?), Audience (Who reads it—LC5 chairperson, parents, peers?), Format (Notice, Speech, Letter, Report, Article?), Topic & Tone.",
                        "Never skip layout conventions: format marks depend on headings, addresses/TO-FROM headers, salutations, and appropriate sign-offs.",
                        "Anchor recommendations in the scenario's specific facts (do not invent contradictory dates, towns, or figures).",
                        "Allocate time wisely: 10 minutes planning + 35 minutes drafting + 5 minutes editing."
                    ),
                    workedExample = "Scenario check: 'Your community in Wakiso faces frequent cholera outbreaks due to unboiled water and open dumping. As Youth Health Ambassador, write a newspaper article educating residents.' -> Format: Newspaper Article (Catchy Headline, Byline, Hook, Causes/Solutions in accessible persuasive prose—NOT a postal letter!).",
                    ugandaContext = "UNEB UCE items test real-life communication tasks learners encounter as club leaders, community volunteers, interns, and citizens."
                ),
                SummarySection(
                    heading = "Creative Narrative Craft & Descriptive Precision",
                    overview = "Creative story prompts reward 'show, don't tell' sensory writing, believable dialogue, purposeful conflict, and satisfying resolution.",
                    keyPoints = listOf(
                        "Open in media res (mid-action) or with vivid sensory detail rather than 'One day I woke up and brushed my teeth.'",
                        "Reveal character emotion through physical actions and dialogue ('His knuckles tightened around the envelope') instead of flat telling ('He was nervous').",
                        "Keep plot tight: one major conflict across a short time span develops deeper tension than rushing through ten years.",
                        "End with resonance—a realization, ironic twist, or quiet resolution tied back to the opening image."
                    ),
                    workedExample = "Telling: 'Mama was very worried when the rain destroyed the roof.'\nShowing: 'Mama stood in the doorway holding an empty basin, her eyes tracing the jagged patch of grey sky where the iron sheets had torn away.'",
                    ugandaContext = "Storytelling rooted in Ugandan settings—from dawn bus parks to harvest markets—shines when grounded in authentic sensory detail."
                )
            ),
            keyTerms = listOf(
                KeyTerm("RAFT Strategy", "Planning tool checking Role, Audience, Format, and Topic/Tone before writing."),
                KeyTerm("Show Don't Tell", "Conveying emotion and setting through concrete actions, sensory images, and dialogue rather than labels."),
                KeyTerm("Byline", "Line below a newspaper article's headline naming the author (e.g., 'By Nabwire Faith')."),
                KeyTerm("Register", "Level of formality and vocabulary suited to a specific social situation and audience.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "eng_s4_t3_q1",
                    scenario = "UCE Section A Prompt: 'In Kaberamaido District, S2–S4 dropout rates rose by 18% last year due to peer pressure, early marriages, and low awareness of technical trades. As District Youth Chairperson, you have been invited to address parents, LC3 leaders, and teenagers at Saturday's Community Baraza to propose practical solutions.' One candidate writes a two-address letter to the LC5 Chairman instead.",
                    question = "Using the RAFT check, why did that candidate lose format marks, and what response fully matches the scenario?",
                    options = listOf(
                        "A Baraza is a live oral community assembly, so the required format is a Formal Speech with protocol greeting, citation of the 18% dropout problem, and tailored appeals to parents, leaders, and youth.",
                        "A Baraza requires an Internal Memorandum because everyone lives in the same sub-county.",
                        "A Baraza requires a personal diary entry reflecting on the candidate's own weekend.",
                        "A two-address letter works identically to a speech, so no format marks are lost."
                    ),
                    correctIndex = 0,
                    explanation = "Applying RAFT (Role: Youth Chairperson; Audience: parents, LC3 leaders, youth; Format: Spoken Speech at a Baraza) ensures you deliver a structured protocol speech anchored in the prompt's specific facts."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q2",
                    scenario = "UCE Scenario: 'As Chief Editor of the Rwenzori Youth Mirror magazine, write a feature article advising newly admitted Senior 1 learners across your district on balancing laboratory academics with sports, debating, and Environmental Club activities—especially warning against burnout before end-of-year projects.'",
                    question = "Which structural blueprint and tone satisfy ALL elements of this editorial brief?",
                    options = listOf(
                        "Write two postal addresses, 'Dear S1 Student,', and close with 'Yours faithfully,' to sound official.",
                        "Use a catchy Headline, Byline ('By...'), vivid opening hook, short engaging paragraphs/subheadings integrating timetable planning and club benefits, a clear warning on burnout, and a punchy closing takeaway.",
                        "Draft formal meeting minutes listing 'Present', 'Apologies', and 'MIN 01/26'.",
                        "Copy the school timetable grid with no explanatory prose or advice."
                    ),
                    correctIndex = 1,
                    explanation = "Magazine feature articles require a catchy headline, byline, accessible advisory tone, vivid examples, and structured body sections—never postal letter conventions or meeting minutes."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q3",
                    scenario = "In a UCE creative composition ending with '...and that rainy morning taught us never to judge a stranger by appearances', Grace drafted: 'When the new boy entered the classroom, he looked very poor and shy. Everybody mocked him badly, so he felt extremely sad and lonely all morning.' Her teacher notes that Grace tells emotions instead of showing them.",
                    question = "Which revision applies 'show, don't tell' craft with concrete sensory detail and implicit emotion?",
                    options = listOf(
                        "He was very poor, shy, sad, and lonely because his classmates treated him unfairly.",
                        "When the new boy stepped across the threshold clutching a frayed canvas bag held together with sisal twine, sniggers rippled behind cupped hands; he kept his eyes fixed on his scuffed sandals until the morning bell cut through the silence.",
                        "Everyone in the Senior 4 room immediately recognized his poverty and felt sorry later.",
                        "The boy cried loudly for ten minutes and told everyone how sad and lonely he felt."
                    ),
                    correctIndex = 1,
                    explanation = "Specific visual and auditory details ('frayed canvas bag', 'sisal twine', 'sniggers rippled behind cupped hands', 'scuffed sandals') let readers infer poverty, embarrassment, and loneliness directly."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q4",
                    scenario = "UCE Functional Task: 'Illegal small-mesh monofilament nets around Lake Kyoga landing sites have depleted juvenile tilapia stocks by 40%. As Senior District Fisheries Officer, write an official public notice and directive to beach management committees setting a 14-day surrender deadline before enforcement patrols begin.'",
                    question = "Which register, modal verbs, and factual anchors make the directive authoritative and exam-ready?",
                    options = listOf(
                        "Warm begging ('Dear brothers, kindly please think about stopping if you feel like it') with no dates.",
                        "Objective regulatory register using binding modals ('must surrender', 'is strictly prohibited', 'will face prosecution'), citing the 40% tilapia decline and the exact 14-day deadline under official Fisheries Officer heading.",
                        "Humorous slang and exclamation marks warning fishermen that tilapia will get angry.",
                        "A vague story about a fisherman's childhood without mentioning monofilament nets or the 14-day deadline."
                    ),
                    correctIndex = 1,
                    explanation = "Official enforcement directives combine firm institutional register, unambiguous modal obligation ('must', 'prohibited'), and exact factual anchors from the prompt (40% decline, 14-day deadline)."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q5",
                    scenario = "With six minutes remaining in UCE Paper 1, an S4 candidate finishes a 380-word investigation report on school kitchen hygiene. Checking her work quickly, she discovers: (1) she forgot her signatory title at the bottom, (2) she wrote 'The committee comprised of five prefects', (3) she shifted from past tense in Findings to present tense randomly, and (4) one sentence has a comma splice.",
                    question = "Which prioritized proofreading pass recovers the MOST marks within those six minutes?",
                    options = listOf(
                        "Leave those four issues alone and draw decorative borders around the title.",
                        "Fix the missing signatory/format element first, delete 'of' after 'comprised', unify Findings verbs into consistent past tense, and replace the comma splice with a semicolon or ', and'.",
                        "Erase the entire Findings section and rewrite it in poetry form.",
                        "Count total letters per line to make the right margin straight."
                    ),
                    correctIndex = 1,
                    explanation = "Targeted final-minute editing prioritizes layout completeness (signatory/title), high-penalty East Africanisms ('comprise of'), tense consistency, and sentence-boundary punctuation."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q6",
                    scenario = "Compare two narrative openings for the UCE prompt 'Write a story illustrating the proverb: Patience pays':\nOpening A: 'One day I woke up at 6:00 a.m., brushed my teeth, took tea, and walked to school. Now let me tell you about patience.'\nOpening B: 'By the third month of guarding our seedling nursery against stray goats, even my own brothers had mocked my blistered palms—until the first April downpour broke over Bushenyi.'",
                    question = "Why is Opening B far more effective under UNEB creative assessment criteria?",
                    options = listOf(
                        "Opening B drops straight into meaningful conflict (in media res), establishes setting and sensory stakes immediately, and plants tension resolved later.",
                        "Opening A is actually better because examiners require every story to start with waking up and brushing teeth.",
                        "Opening B fails because it does not state the proverb word for word in the first sentence.",
                        "Opening A uses fewer words about agriculture."
                    ),
                    correctIndex = 0,
                    explanation = "Starting in media res with conflict, sensory imagery ('blistered palms'), and specific setting hooks the reader immediately instead of wasting lines on routine morning chores."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q7",
                    scenario = "Read this UCE Item carefully: 'Your school canteen recently experienced food poisoning after leftovers were stored unrefrigerated overnight. As Health Prefect, compile a concise report for the Head Teacher AND draft a short 4-point poster for kitchen staff.' A candidate submits ONLY a friendly letter to the cook.",
                    question = "Why does submitting only a friendly letter fail this dual-deliverable competency scenario?",
                    options = listOf(
                        "It ignores BOTH target audiences and formats—omitting the Head Teacher's formal investigation report (Terms, Findings, Recommendations) and the imperative visual poster for kitchen staff.",
                        "It is fine because cooks prefer friendly letters over posters.",
                        "It fails only because food poisoning requires a Biology diagram instead of English prose.",
                        "It fails solely because it was shorter than 1,000 words."
                    ),
                    correctIndex = 0,
                    explanation = "Competency tasks sometimes require distinct outputs for different audiences: an analytical formal report for decision-makers (Head Teacher) and clear imperative rules for operational staff (kitchen workers)."
                )
            )
        )
    )
}
