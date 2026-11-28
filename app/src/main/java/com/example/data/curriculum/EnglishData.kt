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
                    scenario = "During a Senior 1 peer-editing exercise in Gulu, Acheng wrote in her notebook: 'My father bought new equipments and gave me useful advices before I travelled to Kampala.'",
                    question = "Which revision corrects Acheng's noun usage according to standard grammar rules?",
                    options = listOf(
                        "My father bought new equipment and gave me useful advice before I travelled to Kampala.",
                        "My father bought a new equipments and gave me useful advise before I travelled to Kampala.",
                        "My father bought new equipment and gave me useful advices before I travelled to Kampala.",
                        "My father bought many equipments and gave me an advice before I travelled to Kampala."
                    ),
                    correctIndex = 0,
                    explanation = "'Equipment' and 'advice' are uncountable nouns in English; they never take '-s' or 'an'. ('Advise' is a verb, whereas 'advice' is the noun.)"
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q2",
                    scenario = "Kato, an S1 prefect at a boarding school in Masaka, is drafting an informal letter to his grandmother thanking her for paying his termly fees.",
                    question = "Which combination of salutation and subscription follows the correct UCE informal letter convention?",
                    options = listOf(
                        "'Dear Madam,' and 'Yours faithfully, Kato'",
                        "'Dear Grandmother,' and 'Your's sincerely, Kato'",
                        "'Dear Grandmother,' and 'Your loving grandson, Kato'",
                        "'To Grandmother,' and 'Yours truly, Kato Brian'"
                    ),
                    correctIndex = 2,
                    explanation = "Informal letters to relatives use a warm personal salutation ('Dear Grandmother,') and an affectionate close without an apostrophe in 'Your/Yours' ('Your loving grandson,') followed by first name."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q3",
                    scenario = "On the school noticeboard in Jinja, the Senior 1 class secretary posted: 'The debating club meet every Tuesday at 4:00 p.m., and our patron always attend all sessions.'",
                    question = "How should the secretary edit this notice for accurate present-tense subject-verb agreement?",
                    options = listOf(
                        "Change 'meet' to 'meets' and 'attend' to 'attends'",
                        "Change 'meet' to 'meeting' and 'attend' to 'attended'",
                        "Change 'clubs' to 'club' and keep 'attend'",
                        "Change 'always' to 'yesterday' and keep 'meet'"
                    ),
                    correctIndex = 0,
                    explanation = "Both 'The debating club' (singular collective noun acting as a unit) and 'our patron' (singular third-person noun) require singular simple present verbs: 'meets' and 'attends'."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q4",
                    scenario = "While introducing her home area in an oral skills lesson, Namono writes: 'my uncle works near lake kyoga in serere district every april.'",
                    question = "Which version capitalizes all proper nouns accurately?",
                    options = listOf(
                        "My uncle works near Lake Kyoga in serere district every April.",
                        "My uncle works near Lake Kyoga in Serere District every April.",
                        "My Uncle works near lake Kyoga in Serere District every april.",
                        "My uncle works near Lake kyoga in Serere district every April."
                    ),
                    correctIndex = 1,
                    explanation = "Specific geographical features (Lake Kyoga), administrative districts (Serere District), and months (April) are proper nouns and must be capitalized, whereas 'uncle' without a name is common."
                ),
                QuizQuestion(
                    id = "eng_s1_t1_q5",
                    scenario = "Okello's first paragraph in his letter to his guardian mixes his dormitory mattress problem, his Mathematics test score, and greetings to his baby sister in one long block of text.",
                    question = "Which paragraphing advice best improves Okello's composition?",
                    options = listOf(
                        "Remove all dates and addresses so the letter fits on half a page",
                        "Separate each distinct subject into its own paragraph introduced by a clear topic sentence",
                        "Join every sentence using 'and' so the reader does not pause",
                        "Replace nouns with pronouns throughout so nothing is named"
                    ),
                    correctIndex = 1,
                    explanation = "Effective letter writing dedicates one focused idea per paragraph, led by a clear topic sentence and supported by relevant details."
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
                    scenario = "During a Cultural Day rehearsal in Soroti, your literature group presents the story of Gipir and Labongo, explaining how two brothers quarrelled over a spear and a bead, leading to the division of their people near the Nile.",
                    question = "Which oral literature category best describes this narrative, and what central theme does it emphasize?",
                    options = listOf(
                        "A riddle emphasizing speed of thought",
                        "A migration legend highlighting the painful cost of unforgiving conflict",
                        "A scientific report about iron smelting",
                        "A lyric poem praising cattle keeping"
                    ),
                    correctIndex = 1,
                    explanation = "The Gipir and Labongo narrative is a famous Ugandan legend tied to historical migration and teaches how minor disputes escalate when forgiveness fails."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q2",
                    scenario = "In a UCE reading passage about Lake Victoria fisheries, you have 30 seconds to find the exact tonnage of Nile perch exported in 2023.",
                    question = "Which reading strategy should you apply first to locate that figure quickly?",
                    options = listOf(
                        "Read every word aloud from the first sentence",
                        "Scan the passage visually for the number '2023' and tonnage figures",
                        "Memorize the concluding paragraph word for word",
                        "Rewrite the title in your own words"
                    ),
                    correctIndex = 1,
                    explanation = "Scanning rapidly sweeps the text for specific numbers, dates, or proper nouns without reading every surrounding word."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q3",
                    scenario = "Read this excerpt from a school story: 'The drought dragged on for four months; the maize leaves curled like dry parchment, and the village borehole groaned whenever children pumped its dry handle.'",
                    question = "Which pair of literary devices appears in the excerpt?",
                    options = listOf(
                        "Simile ('like dry parchment') and Personification ('borehole groaned')",
                        "Metaphor and Alliteration only",
                        "Hyperbole and Irony only",
                        "Rhyme and Rhetorical question"
                    ),
                    correctIndex = 0,
                    explanation = "'Curled like dry parchment' compares using 'like' (simile), while 'borehole groaned' attributes a human sound/action to a pump (personification)."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q4",
                    scenario = "In a comprehension text on Karamoja water conservation, the author writes: 'Unlike the ephemeral streams that vanish within hours of a storm, the lined valley dams retain water throughout the dry season.'",
                    question = "Using the contrast clue ('Unlike... retain water throughout the dry season'), what does 'ephemeral' mean?",
                    options = listOf(
                        "Underground and salty",
                        "Lasting only for a very short time",
                        "Deep enough for boats",
                        "Frozen during cool nights"
                    ),
                    correctIndex = 1,
                    explanation = "The contrast between 'vanish within hours' and 'retain water throughout the dry season' establishes that 'ephemeral' means short-lived or temporary."
                ),
                QuizQuestion(
                    id = "eng_s1_t2_q5",
                    scenario = "After reading a story where Hare tricks Elephant into digging a well and then steals the water until Tortoise traps him with beeswax, your teacher asks you to identify the climax.",
                    question = "Which moment represents the climax of the story?",
                    options = listOf(
                        "The opening description of the dry savannah forest",
                        "The decisive moment Tortoise captures Hare stuck fast to the beeswax trap",
                        "The animals singing peacefully months before the drought",
                        "The narrator stating the title of the story"
                    ),
                    correctIndex = 1,
                    explanation = "The climax is the turning point where the central conflict peaks and the trickster's fate is decided."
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
                    scenario = "During a school cleanliness campaign in Lira, the Health Prefect writes a notice explaining how to make Oral Rehydration Solution (ORS) safely at home.",
                    question = "Which opening instruction uses the correct procedural imperative style?",
                    options = listOf(
                        "Firstly, you should be washing your hands with clean water and soap.",
                        "1. Wash your hands thoroughly with soap and safe running water.",
                        "Hands are washed first before touching the boiled water.",
                        "Washing hands is very important when making ORS at home."
                    ),
                    correctIndex = 1,
                    explanation = "Procedural instructions should be numbered, concise, and begin directly with a base imperative verb ('Wash')."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q2",
                    scenario = "In a story set on Lake Albert, Musa wants to show that a sudden storm interrupted the fishermen while they were still pulling in their nets.",
                    question = "Which sentence combines Past Continuous and Simple Past accurately?",
                    options = listOf(
                        "The fishermen were pulling in their nets when a sudden storm struck the boat.",
                        "The fishermen pulled in their nets while a sudden storm was striking.",
                        "The fishermen were pull their nets when a sudden storm was struck.",
                        "The fishermen had pulling their nets when a sudden storm strike."
                    ),
                    correctIndex = 0,
                    explanation = "The longer background action takes Past Continuous ('were pulling'), and the sudden interrupting event takes Simple Past ('struck')."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q3",
                    scenario = "The Senior 1 Drama Club is printing a script. One line shows the matron questioning the girls about their dormitory key.",
                    question = "Which sentence punctuates direct speech and possessive apostrophes correctly?",
                    options = listOf(
                        "\"Who left the girl's dormitory door unlocked\" asked the matron?",
                        "\"Who left the girls' dormitory door unlocked?\" asked the matron.",
                        "\"Who left the girls dormitory door unlocked?\" Asked the matron.",
                        "Who left the girls' dormitory door unlocked? \"asked the matron.\""
                    ),
                    correctIndex = 1,
                    explanation = "The question mark belongs inside the closing quotation mark, 'asked' remains lowercase after the quote, and 'girls'' shows plural possession for all girls."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q4",
                    scenario = "A school noticeboard advertisement for a lost sweater says: 'The sweater lost it's button near the boys' football pitch, and several student's saw it.'",
                    question = "How should those two apostrophe errors be corrected?",
                    options = listOf(
                        "Change 'it's' to 'its' and 'student's' to 'students'",
                        "Change 'boys'' to 'boy's' and keep 'it's'",
                        "Change 'it's' to 'its'' and 'student's' to 'students''",
                        "Remove the apostrophe from 'boys'' only"
                    ),
                    correctIndex = 0,
                    explanation = "'Its' (no apostrophe) is the possessive pronoun; 'it's' means 'it is'. 'Students' is a simple plural noun and takes no apostrophe."
                ),
                QuizQuestion(
                    id = "eng_s1_t3_q5",
                    scenario = "As Publicity Secretary of the Wildlife Club, you must draft a notice inviting S1–S4 learners to a Saturday clean-up at the school wetland.",
                    question = "Which set of details is essential so the notice achieves its functional purpose?",
                    options = listOf(
                        "A two-page poem about wetlands without any date or time",
                        "Clear heading ('NOTICE'), date, target audience, event purpose, day/time, venue, items to bring, and sender's title",
                        "Only the sender's nickname and a greeting to guardians",
                        "Past-tense reflections on last year's sports day"
                    ),
                    correctIndex = 1,
                    explanation = "Effective functional notices answer Who, What, When, Where, What to bring, and identify the authorized sender clearly."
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
                    scenario = "A viral WhatsApp post claims that a regional hospital in Mbarara has closed permanently, causing panic among expectant mothers, even though no official Ministry of Health notice exists.",
                    question = "Which step demonstrates sound information literacy before forwarding the post?",
                    options = listOf(
                        "Forward it immediately with 'Sent as received' so friends are warned",
                        "Cross-check the hospital's official communication channels or credible national media outlets first",
                        "Rewrite the post in all capital letters to make it look urgent",
                        "Assume it is true because three classmates shared the same screenshot"
                    ),
                    correctIndex = 1,
                    explanation = "Responsible media literacy requires verifying claims against primary official sources or established newsrooms rather than relying on viral shares."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q2",
                    scenario = "During an S2 Journalism Club review of an article on road accidents along the Kampala–Jinja highway, four sentences are highlighted for classification.",
                    question = "Which sentence is a verifiable FACT rather than an opinion?",
                    options = listOf(
                        "Commercial drivers are the most careless road users in East Africa.",
                        "Traffic police should ban all night buses immediately.",
                        "The Uganda Police 2023 report recorded speed-limit violations on major highways.",
                        "Travelling by train is always far more enjoyable than travelling by taxi."
                    ),
                    correctIndex = 2,
                    explanation = "Official recorded figures in a dated police report can be checked objectively; judgments like 'most careless', 'should', and 'more enjoyable' are opinions."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q3",
                    scenario = "Namubiru is writing a formal letter to the Editor of Daily Monitor about plastic bottle littering in her municipality. She starts her letter with 'Dear Sir/Madam,'.",
                    question = "Which element MUST appear between her salutation and opening paragraph, and which closing matches her salutation?",
                    options = listOf(
                        "A nickname; 'Your loving reader,'",
                        "A clear Reference/Subject heading (RE:...); 'Yours faithfully,'",
                        "Her favorite proverb; 'Yours sincerely,'",
                        "The writer's age; 'Bye for now,'"
                    ),
                    correctIndex = 1,
                    explanation = "Formal letters include a concise subject heading ('RE: ...') after the salutation, and 'Dear Sir/Madam' must close with 'Yours faithfully,'."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q4",
                    scenario = "Compare two radio news reports on a market fire: Station X reports exact fire brigade arrival times and trader losses; Station Y calls the town clerk 'lazy and heartless' without interviewing council officials.",
                    question = "What media flaw weakens Station Y's broadcast?",
                    options = listOf(
                        "Excessive statistical data",
                        "Emotional bias and lack of balanced right-of-reply sourcing",
                        "Accurate chronological sequencing",
                        "Formal vocabulary and neutral tone"
                    ),
                    correctIndex = 1,
                    explanation = "Name-calling ('lazy and heartless') without interviewing the accused party demonstrates bias and violates balanced journalism."
                ),
                QuizQuestion(
                    id = "eng_s2_t1_q5",
                    scenario = "Your teacher asks you to replace casual language in a formal report on school ICT access: 'Kids can't use the lab coz lots of computers broke down.'",
                    question = "Which revision achieves an appropriate formal register?",
                    options = listOf(
                        "Learners cannot access the computer laboratory because several machines are non-functional.",
                        "Students are blocked from the lab coz the PCs crashed badly.",
                        "Kids don't go inside the ICT room since computers got spoilt.",
                        "The lab isn't working properly for kids right now."
                    ),
                    correctIndex = 0,
                    explanation = "Formal register eliminates contractions ('can't' -> 'cannot'), slang ('kids', 'coz', 'got spoilt'), and uses precise vocabulary ('learners', 'non-functional')."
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
                    scenario = "During a school assembly, the Headmistress tells the candidates: \"We are launching the solar reading room here tomorrow.\"",
                    question = "How should the school magazine reporter write this statement in accurate reported speech?",
                    options = listOf(
                        "The Headmistress said that they are launching the solar reading room here tomorrow.",
                        "The Headmistress said that they were launching the solar reading room there the following day.",
                        "The Headmistress told that we were launching the solar reading room there tomorrow.",
                        "The Headmistress said that they had launched the solar reading room here the next day."
                    ),
                    correctIndex = 1,
                    explanation = "Past reporting verb 'said' shifts 'we' -> 'they', 'are launching' -> 'were launching', 'here' -> 'there', and 'tomorrow' -> 'the following day'."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q2",
                    scenario = "While investigating a broken laboratory microscope, the Physics teacher asked Okot: \"Did you lock the cabinet yesterday?\"",
                    question = "Which reported question follows standard indirect question syntax?",
                    options = listOf(
                        "The teacher asked Okot if did he lock the cabinet yesterday.",
                        "The teacher asked Okot whether he had locked the cabinet the previous day.",
                        "The teacher asked Okot that had he locked the cabinet the day before.",
                        "The teacher asked Okot whether did he locked the cabinet the previous day."
                    ),
                    correctIndex = 1,
                    explanation = "Yes/No reported questions use 'if/whether', drop auxiliary 'did', restore Subject + Verb order, backshift Simple Past to Past Perfect ('had locked'), and change 'yesterday' to 'the previous day'."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q3",
                    scenario = "You are second speaker on the Opposition side in a debate on: 'Single-use plastics should be banned in Ugandan markets.' Your opponent argued plastics are cheap for vendors.",
                    question = "Which response demonstrates an effective structured rebuttal?",
                    options = listOf(
                        "My opponent clearly knows nothing about environmental science.",
                        "While polythene bags appear cheap initially, the Kampala drainage blockages and livestock deaths they cause impose far higher long-term costs than reusable woven baskets.",
                        "I totally agree that plastics are cheap, so let us end the debate now.",
                        "Plastics are made from oil and oil comes from underground rocks."
                    ),
                    correctIndex = 1,
                    explanation = "A strong rebuttal acknowledges the opponent's point ('While... appear cheap') and counters it with concrete comparative impact (drainage blockages, livestock losses, reusable alternatives)."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q4",
                    scenario = "A school nurse advises athletes before a 5,000 m race in Kapchorwa: \"Drink plenty of safe water and warm up thoroughly before starting.\"",
                    question = "How is this advice best reported in indirect speech?",
                    options = listOf(
                        "The nurse advised the athletes to drink plenty of safe water and warm up thoroughly before starting.",
                        "The nurse advised the athletes that they drink water and warmed up.",
                        "The nurse ordered the athletes drinking water before starting.",
                        "The nurse said the athletes must to drink water."
                    ),
                    correctIndex = 0,
                    explanation = "Commands and advice convert to 'reporting verb + object + to-infinitive' ('advised the athletes to drink... and warm up...')."
                ),
                QuizQuestion(
                    id = "eng_s2_t2_q5",
                    scenario = "In an argumentative essay supporting school tree-planting, a learner writes: 'Trees stop soil erosion. ______, they provide shade and firewood for school kitchens.'",
                    question = "Which transition best connects the two supporting points?",
                    options = listOf("However", "Nevertheless", "Furthermore", "Conversely"),
                    correctIndex = 2,
                    explanation = "'Furthermore' adds another reinforcing argument; 'however', 'nevertheless', and 'conversely' introduce contrast."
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
                    scenario = "While writing a science lab report on water filtration in Jinja, Peter wrote: 'The technicians are testing the water samples from the borehole.' His teacher asks him to use the passive voice.",
                    question = "Which passive sentence preserves the exact tense of Peter's sentence?",
                    options = listOf(
                        "The water samples from the borehole were tested by the technicians.",
                        "The water samples from the borehole are being tested by the technicians.",
                        "The water samples from the borehole have been tested by the technicians.",
                        "The water samples from the borehole are tested by the technicians."
                    ),
                    correctIndex = 1,
                    explanation = "Present Continuous active ('are testing') converts to Present Continuous passive ('are being tested')."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q2",
                    scenario = "In a profile essay about a local entrepreneur, Joan wants to combine two sentences cleanly: 'Ms. Kiconco runs a thriving honey enterprise. Her apiaries are located in Bushenyi.'",
                    question = "Which combined sentence uses the correct relative pronoun?",
                    options = listOf(
                        "Ms. Kiconco, which apiaries are located in Bushenyi, runs a thriving honey enterprise.",
                        "Ms. Kiconco, whose apiaries are located in Bushenyi, runs a thriving honey enterprise.",
                        "Ms. Kiconco, whom apiaries are located in Bushenyi, runs a thriving honey enterprise.",
                        "Ms. Kiconco, who's apiaries are located in Bushenyi, runs a thriving honey enterprise."
                    ),
                    correctIndex = 1,
                    explanation = "'Whose' is the possessive relative pronoun ('her apiaries'); 'who's' is a contraction for 'who is'."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q3",
                    scenario = "A UCE summary question asks you to summarize 'the measures communities in Kasese used to reduce flood damage' in not more than 60 words. The passage also describes causes of heavy rains and tourist hotels.",
                    question = "Which material MUST be excluded from your Fair Copy?",
                    options = listOf(
                        "Flood-mitigation measures such as planting riverbank bamboo and clearing trenches",
                        "Background causes of rainfall and descriptions of tourist hotels",
                        "Connectors joining two related community measures",
                        "Subject nouns showing who carried out the flood protection"
                    ),
                    correctIndex = 1,
                    explanation = "Summary scoring awards marks strictly for points answering the prompt; irrelevant causes or hotel details waste words and lose points."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q4",
                    scenario = "An editorial states: 'The district engineers repaired the timber bridge last week.' You need to emphasize the bridge rather than the engineers.",
                    question = "Which passive transformation is grammatically accurate?",
                    options = listOf(
                        "The timber bridge is repaired last week by the district engineers.",
                        "The timber bridge was repaired last week by the district engineers.",
                        "The timber bridge has been repaired last week.",
                        "The timber bridge was repairing last week."
                    ),
                    correctIndex = 1,
                    explanation = "Simple past active ('repaired') with a finished time marker ('last week') requires Simple Past passive ('was repaired')."
                ),
                QuizQuestion(
                    id = "eng_s2_t3_q5",
                    scenario = "Compare two sentences about Uganda's national parks: (1) 'Murchison Falls National Park, which is Uganda's largest reserve, attracts thousands of visitors.' (2) 'The park that lies near Lake Edward is Queen Elizabeth.'",
                    question = "Why does sentence (1) use commas around the 'which' clause while sentence (2) does not?",
                    options = listOf(
                        "Sentence (1) has a non-defining clause adding extra info about an already unique named park; sentence (2) defines which park is meant",
                        "Commas are always required before 'which' and forbidden before 'that' regardless of meaning",
                        "Sentence (1) is passive while sentence (2) is active",
                        "Sentence (2) contains a punctuation error"
                    ),
                    correctIndex = 0,
                    explanation = "Non-defining clauses give non-essential extra detail about an already identified noun ('Murchison Falls National Park') and take commas; defining clauses restrict identity and take no commas."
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
                    scenario = "After heavy rains ruined harvested maize left uncovered in a compound in Iganga, the extension officer explained what could have prevented the loss.",
                    question = "Which Type 3 conditional sentence expresses this past unreal situation accurately?",
                    options = listOf(
                        "If the farmers covered the maize, it will not spoil.",
                        "If the farmers had covered the maize with tarpaulins, it would not have spoilt.",
                        "If the farmers cover the maize, it would not have spoilt.",
                        "If the farmers would have covered the maize, it had not spoilt."
                    ),
                    correctIndex = 1,
                    explanation = "Type 3 conditionals describe past events that did not happen: 'If + had + past participle', followed by 'would not have + past participle'."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q2",
                    scenario = "The Head Teacher of a secondary school in Hoima needs to inform all teaching staff within the school about Friday's curriculum moderation meeting.",
                    question = "Which document format is most appropriate for this internal school communication?",
                    options = listOf(
                        "An informal letter starting with 'Dear Friends,'",
                        "An internal Memorandum with TO, FROM, DATE, and SUBJECT headings",
                        "A two-address postal application letter ending with 'Yours faithfully,'",
                        "A Curriculum Vitae listing referees"
                    ),
                    correctIndex = 1,
                    explanation = "Internal communication within one institution uses a Memorandum (TO/FROM/DATE/SUBJECT) rather than postal addresses or formal salutations."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q3",
                    scenario = "In a UCE career guidance lesson, Kato is drafting his CV to apply for a holiday sales assistant position at a stationery shop in Entebbe.",
                    question = "How should Kato list his Education Background and Referees on a professional CV?",
                    options = listOf(
                        "List nursery school first, and name his younger brother as sole referee",
                        "List the most recent education first (reverse chronological order) and include credible non-relative referees with permission",
                        "Omit education dates and attach his full diary",
                        "Include his home village gossip and omit any contact phone number"
                    ),
                    correctIndex = 1,
                    explanation = "Standard CVs list education in reverse chronological order (most recent first) and list independent credible referees (such as teachers or supervisors) with contact details."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q4",
                    scenario = "During a Youth Parliament session in Fort Portal, a delegate begins a hypothetical proposal: 'If I ______ the Minister of Water and Environment, I would restore every encroached wetland.'",
                    question = "Which verb completes this formal Type 2 conditional correctly?",
                    options = listOf("am", "was being", "were", "had been"),
                    correctIndex = 2,
                    explanation = "Formal English uses the subjunctive 'were' for all subjects in hypothetical Type 2 conditionals ('If I were... I would...')."
                ),
                QuizQuestion(
                    id = "eng_s3_t1_q5",
                    scenario = "Rewrite this sentence beginning with 'Had...': 'If the clinic had stored the vaccines at the right temperature, they would have remained effective.'",
                    question = "Which inverted Type 3 conditional keeps the exact same meaning and grammar?",
                    options = listOf(
                        "Had the clinic stored the vaccines at the right temperature, they would have remained effective.",
                        "Had the clinic store the vaccines at the right temperature, they will remain effective.",
                        "Had the clinic had stored the vaccines, they would remain effective.",
                        "Had stored the clinic the vaccines, they would have remained effective."
                    ),
                    correctIndex = 0,
                    explanation = "Omitting 'if' and inverting 'Had + subject + past participle' forms an elevated literary/formal Type 3 conditional."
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
                    scenario = "As Secretary of the Kabale Debate Society, you are writing minutes of yesterday's meeting. The Chairperson suggested buying two dictionaries.",
                    question = "Which entry uses the correct register and tense for official meeting minutes?",
                    options = listOf(
                        "The Chairperson says we should buy two dictionaries now.",
                        "MIN 04/26: Members resolved to purchase two dictionaries from the club subscription fund.",
                        "I told everyone that buying dictionaries is super helpful.",
                        "Chairperson: Please buy two dictionaries immediately!"
                    ),
                    correctIndex = 1,
                    explanation = "Minutes use numbered minute codes, third-person objective phrasing, and past tense ('resolved', 'proposed', 'noted')."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q2",
                    scenario = "Following complaints about noise near the school library in Mbale, the Head Teacher appointed a 3-student committee to investigate and report back.",
                    question = "Which sequence presents the logical structure of a formal investigation report?",
                    options = listOf(
                        "Salutation -> Jokes -> Signature -> Title",
                        "Title -> Introduction/Terms of Reference -> Methodology -> Findings -> Conclusion -> Recommendations -> Sign-off",
                        "Recommendations -> Findings -> Address -> Poem",
                        "Agenda -> A.O.B. -> Matters Arising -> Prayer"
                    ),
                    correctIndex = 1,
                    explanation = "Formal reports move systematically from purpose (Terms of Reference) and how data was collected (Methodology) to Findings, Conclusions, and Recommendations."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q3",
                    scenario = "In an essay about solar installation at a rural health centre, a candidate wants to join two ideas emphatically starting with 'No sooner...': 'The technician switched on the inverter. Immediately, the maternity ward lights shone brightly.'",
                    question = "Which sentence applies 'No sooner... than...' accurately?",
                    options = listOf(
                        "No sooner did the technician switched on the inverter when the lights shone.",
                        "No sooner had the technician switched on the inverter than the maternity ward lights shone brightly.",
                        "No sooner the technician had switched on the inverter than the lights shone.",
                        "No sooner had the technician switched on the inverter when the lights shone."
                    ),
                    correctIndex = 1,
                    explanation = "'No sooner' triggers inversion ('had the technician switched') and pairs strictly with 'than' (never 'when')."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q4",
                    scenario = "Review this sentence from a student's composition on Queen Elizabeth National Park: 'Driving across the Kazinga Channel bridge, a herd of hippos was spotted below.'",
                    question = "Why is this sentence grammatically flawed, and how should it be fixed?",
                    options = listOf(
                        "It has a dangling participle implying the hippos were driving; fix to: 'Driving across the bridge, we spotted a herd of hippos below.'",
                        "It lacks an exclamation mark at the end",
                        "'Herd' cannot be used for hippos",
                        "Past tense 'was spotted' should be changed to future tense"
                    ),
                    correctIndex = 0,
                    explanation = "A participle phrase ('Driving across...') modifies the grammatical subject immediately following the comma; making 'we' the subject fixes the dangling modifier."
                ),
                QuizQuestion(
                    id = "eng_s3_t2_q5",
                    scenario = "You need to emphasize that the new community library serves both primary pupils and adult literacy learners using 'Not only... but also...'.",
                    question = "Which sentence maintains strict inversion and parallel structure?",
                    options = listOf(
                        "Not only the library serves primary pupils, but also adult learners.",
                        "Not only does the new library serve primary pupils, but it also supports adult literacy learners.",
                        "Not only serves the library primary pupils, but also adult learners.",
                        "Not only did the library serving pupils, but also adults."
                    ),
                    correctIndex = 1,
                    explanation = "Fronted 'Not only' requires auxiliary inversion ('does the new library serve') followed by a balanced parallel clause ('but it also supports...')."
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
                    scenario = "You are invited to speak at your school's Tree Planting Day in Masindi. Present in the audience are the District Environment Officer (Guest of Honour), the Head Teacher, teachers, local LC1 elders, and students.",
                    question = "Which opening greeting observes proper formal speech protocol?",
                    options = listOf(
                        "Hey guys and teachers, let's talk about trees today!",
                        "The Guest of Honour, the District Environment Officer, our Head Teacher, teachers, elders, and fellow learners, good morning.",
                        "Fellow students, teachers, and oh yes the Guest of Honour, hello.",
                        "Dear Sir/Madam, I am writing to deliver a speech about trees."
                    ),
                    correctIndex = 1,
                    explanation = "Formal speeches begin with protocol recognition in descending order from the Guest of Honour down to peers."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q2",
                    scenario = "Read this editorial line: 'The municipality spent millions printing colorful posters urging citizens to keep the town clean, yet placed zero waste bins along the main street.'",
                    question = "Which literary concept and tone are illustrated by this sentence?",
                    options = listOf(
                        "Situational irony and a critical tone",
                        "Personification and a joyful tone",
                        "Simile and an indifferent tone",
                        "Alliteration and a mournful tone"
                    ),
                    correctIndex = 0,
                    explanation = "Spending funds on clean-town posters while providing no bins creates sharp situational irony and expresses a critical attitude toward poor planning."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q3",
                    scenario = "In a speech advocating girls' STEM education, Amina says: 'When we equip a laboratory, we spark curiosity; when we mentor a girl, we transform a family; when we educate a generation, we build a nation.'",
                    question = "Which rhetorical strategy makes Amina's sentence memorable?",
                    options = listOf(
                        "Parallelism and Rule of Three building upward impact",
                        "Passive voice hiding the subject",
                        "Slang expressions and informal contractions",
                        "Unrelated statistical footnotes"
                    ),
                    correctIndex = 0,
                    explanation = "Three parallel 'When we..., we...' clauses build rhythmic momentum (tricolon/Rule of Three) from laboratory to family to nation."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q4",
                    scenario = "A passage about elderly basket weavers in Mukono describes 'patient fingers weaving golden palm strips into sturdy patterns that carry decades of quiet dignity.'",
                    question = "What tone does the writer convey toward the weavers?",
                    options = listOf(
                        "Mocking and dismissive",
                        "Respectful and admiring",
                        "Angry and fearful",
                        "Bored and detached"
                    ),
                    correctIndex = 1,
                    explanation = "Words like 'patient', 'golden', 'sturdy', and 'quiet dignity' express warmth, admiration, and respect."
                ),
                QuizQuestion(
                    id = "eng_s3_t3_q5",
                    scenario = "Nsubuga is ending his speech as outgoing Head Prefect. He wants his final two sentences to leave a lasting impression rather than trailing off abruptly.",
                    question = "Which closing works best for a formal speech?",
                    options = listOf(
                        "'That is all I had on my paper, bye.'",
                        "'Let each of us protect the discipline, kindness, and academic pride of this school—starting today. Thank you for listening.'",
                        "'I forgot my last point so I will stop here.'",
                        "'Yours faithfully, Outgoing Head Prefect.'"
                    ),
                    correctIndex = 1,
                    explanation = "A strong speech conclusion synthesizes key values into a concise call to action and closes courteously."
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
                    scenario = "While reviewing an S4 draft essay on youth agribusiness in Wakiso, you notice the sentence: 'The committee discussed about ways to cope up with high transport costs, the farmers appreciated the advice.'",
                    question = "Which revision eliminates the preposition errors and the comma splice?",
                    options = listOf(
                        "The committee discussed ways to cope with high transport costs, and the farmers appreciated the advice.",
                        "The committee discussed about ways to cope with high transport costs; the farmers appreciated.",
                        "The committee discussed ways to cope up with high transport costs, the farmers appreciated.",
                        "The committee talked about ways to cope up with transport costs, so farmers appreciated."
                    ),
                    correctIndex = 0,
                    explanation = "'Discuss' and 'cope with' do not take 'about' or 'up'; adding ', and' resolves the comma splice between the two independent clauses."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q2",
                    scenario = "A UCE candidate must answer an argumentative prompt: 'Should smartphones be permitted in secondary school classrooms?' She wants a strong Body Paragraph 3 addressing opposition.",
                    question = "Which approach strengthens her argumentative essay most effectively?",
                    options = listOf(
                        "Ignore any disadvantages of phones so her side looks effortless",
                        "Acknowledge distraction risks fairly ('Admittedly, unmanaged phones can distract learners...'), then show how strict teacher-monitored usage solves this",
                        "Switch sides completely and argue phones must be banned in the final paragraph",
                        "Repeat her introduction word for word as Body Paragraph 3"
                    ),
                    correctIndex = 1,
                    explanation = "Acknowledging and refuting a realistic counter-argument demonstrates maturity and makes the overall argument more persuasive."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q3",
                    scenario = "An essay about Kampala's traffic congestion reads: 'Poor drainage has a negative ______ on roads, and stationary vendors lose business when buses ______ time in gridlock.'",
                    question = "Which word pair completes the sentence accurately in Ugandan standard English?",
                    options = listOf(
                        "affect ... loose",
                        "effect ... lose",
                        "effect ... loose",
                        "affect ... lose"
                    ),
                    correctIndex = 1,
                    explanation = "'Effect' is the noun after 'a negative'; 'lose' is the verb meaning to suffer loss of time ('loose' means not tight)."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q4",
                    scenario = "Look at this sentence in a science report: 'Our school farm comprises of five acres and we practise rotational grazing daily.'",
                    question = "Which correction is required under standard Ugandan/British grammar?",
                    options = listOf(
                        "Change 'practise' to 'practice'",
                        "Remove 'of' after 'comprises' (or change to 'consists of')",
                        "Change 'five acres' to 'five acre'",
                        "No change is needed; both verbs are flawed"
                    ),
                    correctIndex = 1,
                    explanation = "'Comprise' already means 'consist of' and takes no 'of'; 'practise' with 's' is the correct verb spelling in British/Ugandan English."
                ),
                QuizQuestion(
                    id = "eng_s4_t1_q5",
                    scenario = "Before submitting a 400-word composition, an S4 learner notices five sentences in a row all start with 'Also...'.",
                    question = "How can the learner improve sentence variety and flow?",
                    options = listOf(
                        "Replace 'Also' with varied transitions, subordinate clauses, and inverted or participle openings suited to each relationship",
                        "Delete all punctuation between those five sentences",
                        "Repeat 'Furthermore' five times instead",
                        "Shorten the essay to two paragraphs"
                    ),
                    correctIndex = 0,
                    explanation = "Varied sentence openings and precise logical transitions ('Consequently', 'In addition', 'While...') create natural, high-scoring prose."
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
                    scenario = "A school sports captain announces: 'Because the pitch in Fort Portal is flooded, the organizing committee has decided to postpone the inter-house match until next Friday.'",
                    question = "Which phrasal verb accurately replaces 'postpone' in the notice?",
                    options = listOf("call off", "put off", "put out", "turn down"),
                    correctIndex = 1,
                    explanation = "'Put off' means postpone to a later time; 'call off' means cancel completely; 'put out' means extinguish."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q2",
                    scenario = "In a UCE passage on rural electrification: 'Solar mini-grids lower kerosene costs and cut indoor smoke; however, battery replacement and seasonal cloud cover challenge operators, with the former demanding disciplined maintenance savings.'",
                    question = "What does 'the former' refer to in this sentence?",
                    options = listOf(
                        "Kerosene costs",
                        "Battery replacement",
                        "Seasonal cloud cover",
                        "Indoor smoke"
                    ),
                    correctIndex = 1,
                    explanation = "Between the two challenges named ('battery replacement' and 'seasonal cloud cover'), 'the former' refers to the first item: battery replacement."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q3",
                    scenario = "While drafting a formal congratulatory letter to a classmate who won a national science fair in Kampala, Kato writes: 'I congratulate you ______ your award and assure you that you are capable ______ great innovation.'",
                    question = "Which prepositions complete Kato's sentence accurately?",
                    options = listOf(
                        "for ... to",
                        "on ... of",
                        "with ... for",
                        "at ... in"
                    ),
                    correctIndex = 1,
                    explanation = "Standard English collocates 'congratulate [someone] ON [achievement]' and 'capable OF [something]'."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q4",
                    scenario = "During an oral interview, the panel chairperson checks a statement: 'Hardly any learners in our district missed the mock examination, ______?'",
                    question = "Which question tag completes the chairperson's sentence correctly?",
                    options = listOf("didn't they", "did they", "did he", "wasn't it"),
                    correctIndex = 1,
                    explanation = "'Hardly' carries negative polarity, so the tag must be positive ('did'), and 'any learners' takes plural pronoun 'they'."
                ),
                QuizQuestion(
                    id = "eng_s4_t2_q5",
                    scenario = "Read: 'I prefer studying Biology in the morning ______ revising late at night.'",
                    question = "Which preposition correctly pairs with 'prefer' when comparing two activities?",
                    options = listOf("than", "over than", "to", "more than"),
                    correctIndex = 2,
                    explanation = "In standard English, 'prefer [noun/gerund] to [noun/gerund]' takes 'to' (not 'than')."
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
                    scenario = "UCE Scenario: 'Teenage school dropouts in your sub-county in Kaberamaido are rising due to peer pressure and lack of vocational awareness. As the Youth Chairperson, you have been invited to address parents and learners at a Community Baraza.'",
                    question = "Which format and opening approach directly satisfy this UCE prompt?",
                    options = listOf(
                        "A personal diary entry describing your own breakfast",
                        "A formal Speech with protocol greeting to local leaders, parents, and youth, citing causes and practical vocational solutions",
                        "An internal Memorandum addressed 'TO: My Parents'",
                        "A Curriculum Vitae listing your primary school grades"
                    ),
                    correctIndex = 1,
                    explanation = "Addressing parents and learners orally at a Baraza requires a Formal Speech format with protocol salutation, persuasive rhetoric, and community-centered solutions."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q2",
                    scenario = "UCE Scenario: 'As Editor of the School Magazine, write a feature article advising S1 newcomers on balancing academics and co-curricular clubs.'",
                    question = "Which layout features belong specifically to a magazine/newspaper article rather than a letter?",
                    options = listOf(
                        "Catchy Headline, Byline ('By...'), engaging Hook paragraph, subheadings/columns style, and concluding takeaway",
                        "Two postal addresses, 'RE:', and 'Yours faithfully,'",
                        "TO, FROM, DATE, SUBJECT without a headline",
                        "List of attendees Present and Apologies"
                    ),
                    correctIndex = 0,
                    explanation = "Newspaper/magazine articles require an engaging headline, a byline, and reader-friendly paragraphs—never postal addresses or 'Yours faithfully'."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q3",
                    scenario = "In a UCE creative writing task ending with '...and that morning taught us never to judge a book by its cover', Sarah wants to replace flat narration: 'The new boy looked poor, and everyone was mean, so he felt sad.'",
                    question = "Which revision best demonstrates 'show, don't tell' narrative craft?",
                    options = listOf(
                        "He was very poor and felt extremely sad all day because nobody was kind to him.",
                        "When the new boy gripped his frayed canvas bag in the corridor, laughter rippled behind cupped hands; he stared silently at the scuffed floor tiles until the bell rescued him.",
                        "Everyone saw his sadness and knew he had very little money at home.",
                        "He felt sad, angry, disappointed, and lonely in his new school."
                    ),
                    correctIndex = 1,
                    explanation = "Concrete visual and auditory details ('frayed canvas bag', 'laughter rippled behind cupped hands', 'stared silently at the scuffed floor tiles') make the reader feel the emotion vividly."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q4",
                    scenario = "During a UCE functional writing exam, a candidate is asked to respond as a District Fisheries Officer warning illegal net users around Lake Kyoga.",
                    question = "Which combination of tone and modal verbs fits this official role best?",
                    options = listOf(
                        "Playful jokes using slang and exclamation marks",
                        "Firm, objective, authoritative tone using clear legal modals ('must', 'prohibited', 'will result in')",
                        "Tearful personal begging ('Please my brothers I beg you')",
                        "Passive silence with no specific warnings or dates"
                    ),
                    correctIndex = 1,
                    explanation = "A regulatory officer's communication requires an authoritative, objective tone backed by clear obligations and legal consequences."
                ),
                QuizQuestion(
                    id = "eng_s4_t3_q5",
                    scenario = "With 5 minutes left in Paper 1, an S4 candidate reviews her 350-word report on school waste sorting.",
                    question = "Which proofreading checklist catches the highest-value errors in the shortest time?",
                    options = listOf(
                        "Rewrite the entire essay from scratch in different handwriting",
                        "Check format headers/sign-off, subject-verb agreement, tense consistency, apostrophes/commas, and East Africanism prepositions ('discuss', 'cope with')",
                        "Count every letter of the alphabet in each sentence",
                        "Replace every noun with a pronoun"
                    ),
                    correctIndex = 1,
                    explanation = "Targeted checking of format compliance, agreement, tense consistency, punctuation, and high-frequency preposition errors protects the most UCE marks."
                )
            )
        )
    )
}
