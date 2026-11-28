package com.example.data.curriculum

object EntrepreneurshipData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "ent_s1_t1",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Entrepreneurship Concepts, Traits & Creativity",
            competency = "Demonstrate entrepreneurial mindset traits—creativity, calculated risk-taking, and opportunity spotting—in local school and home contexts.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 1 (Ch. 1–2); MK Secondary Entrepreneurship; Ssejjoba & Kibuuka Uganda Entrepreneurship",
            summarySections = listOf(
                SummarySection(
                    heading = "Who Is an Entrepreneur? Traits & Calculated Risk",
                    overview = "An entrepreneur identifies unmet needs in society, mobilizes resources, takes calculated risks, and creates value for customers while earning sustainable profit.",
                    keyPoints = listOf(
                        "Core McClelland/NCDC entrepreneurial traits: Opportunity seeking, Creativity & Innovation, Persistence, Self-confidence, Information seeking, Goal setting, Integrity, and Calculated risk-taking.",
                        "Creativity vs Innovation: Creativity generates original mental ideas; Innovation converts ideas into marketable products, improved processes, or services (e.g., turning waste banana peelings into clean smokeless charcoal briquettes).",
                        "SCAMPER ideation technique: Substitute, Combine, Adapt, Modify, Put to another use, Eliminate, Reverse—used to upgrade existing Ugandan products.",
                        "Calculated risk vs Gambling: Entrepreneurs analyze market demand, startup costs, and backup plans to lower failure probability before committing cash—unlike reckless betting."
                    ),
                    ugandaContext = "Across Kampala, Mbale, and Gulu, youths spot gaps like solar phone-charging kiosks, packaged groundnut paste, and waste-plastic pavers.",
                    workedExample = "Applying SCAMPER to a School Juice Project:\n• Existing product: Plain mango juice sold in disposable cups.\n• Substitute/Modify: Use reusable labeled glass bottles + add fresh ginger-passion flavor.\n• Combine: Bundle 1 cup juice + 2 hot samosas for break-time combo.\n• Result: Higher perceived value and repeat student sales."
                ),
                SummarySection(
                    heading = "Employment vs Self-Employment & Idea Screening",
                    overview = "Entrepreneurship equips Ugandan learners to become job creators who screen ideas rigorously rather than waiting solely for scarce salaried vacancies.",
                    keyPoints = listOf(
                        "Self-Employment Benefits: independence, unlimited income growth, personal skill mastery, and employing fellow youths; Challenges: irregular early income, long hours, and personal risk.",
                        "Paid Employment Benefits: predictable monthly salary, fixed hours, paid leave; Challenges: salary ceiling, dependency on employer stability.",
                        "Idea Sources: community problems/shortages, personal hobbies/vocational skills, agricultural surpluses (e.g., seasonal tomatoes spoiling), and waste recycling.",
                        "Idea Screening Checklist (4 Filters): (1) Is there sufficient local customer demand? (2) Are raw materials reliably available? (3) Do I have or can I learn the technical skill? (4) Is startup capital affordable and profitable?"
                    ),
                    ugandaContext = "School Entrepreneurship Clubs operate student-run poultry, liquid-soap, tailoring, and stationery kiosks to test ideas safely before graduation.",
                    workedExample = "Screening 3 Club Ideas (Out of 10 Points):\n• Idea A (Imported luxury watches): Low local school demand, high capital → Reject.\n• Idea B (Solar-heated laundry drying rack): Good niche, high metal cost → Defer.\n• Idea C (200 mL labeled liquid soap refills for boarding students): High daily demand, low capital (UGX 45,000), local NaOH/SLS available → Select!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Entrepreneur", "Individual who spots opportunities, organizes factors of production, and bears calculated risk to create value."),
                KeyTerm("Innovation", "Practical conversion of a creative idea into a salable product, improved service, or cost-saving process."),
                KeyTerm("SCAMPER", "Structured creativity tool (Substitute, Combine, Adapt, Modify, Put to other use, Eliminate, Reverse)."),
                KeyTerm("Calculated Risk", "Carefully researched venture decision weighing estimated costs, demand, and risk mitigation before investing.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s1_t1_q1",
                    scenario = "Two Senior 1 friends receive UGX 80,000 each from holiday weeding work in Wakiso. Musa places his entire UGX 80,000 on an online football accumulator hoping to win UGX 500,000 by nightfall; Grace interviews 30 boarding students, compares jar and groundnut wholesale prices, and invests UGX 60,000 launching labeled peanut-butter sachets while holding UGX 20,000 reserve.",
                    question = "Which specific entrepreneurial trait distinguishes Grace's approach from Musa's?",
                    options = listOf(
                        "Blind chance gambling",
                        "Calculated risk-taking grounded in customer demand research, cost checking, and contingency reserve",
                        "Total avoidance of business investment",
                        "Ignoring student feedback"
                    ),
                    correctIndex = 1,
                    explanation = "Entrepreneurs lower failure odds through systematic market checking and reserve budgeting rather than reckless betting."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q2",
                    scenario = "Every June in Kabale District, heavy bumper harvests force farmers to sell whole baskets of ripe tomatoes for just UGX 500—leaving tonnes rotting unsold beside rural roads because every stall competes selling identical fresh tomatoes.",
                    question = "Which value-adding innovation turns this seasonal glut into year-round entrepreneurial profit?",
                    options = listOf(
                        "Dumping unsold ripe tomatoes into hillside swamps",
                        "Agro-processing surplus tomatoes into hygienic bottled tomato sauce, paste, or solar-dried flakes with long shelf life",
                        "Stopping all vegetable cultivation permanently",
                        "Hoarding unrefrigerated raw tomatoes until September"
                    ),
                    correctIndex = 1,
                    explanation = "Processing converts perishable seasonal surpluses into shelf-stable value-added products earning higher off-season margins."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q3",
                    scenario = "Preparing for Parents' Visitation Day at a Jinja boarding school, the Entrepreneurship Club evaluates three stall concepts: buying a UGX 4.5 million commercial espresso coffee machine versus spending UGX 65,000 setting up a spiced ginger-tea and hot mandazi stall beside the shaded visitor benches.",
                    question = "Applying the 4-Filter Idea Screening Checklist, why does the ginger-tea & mandazi stall score vastly higher?",
                    options = listOf(
                        "Ugandan parents refuse to drink tea during school visits",
                        "It passes all four filters: strong visitor demand, easily sourced raw ingredients, achievable cooking skill, and affordable UGX 65,000 startup capital",
                        "Espresso machines operate without electricity or maintenance",
                        "Mandazi requires imported factory licenses"
                    ),
                    correctIndex = 1,
                    explanation = "Rigorous screening tests local demand, accessible inputs, operator skill, and affordable capital before committing funds."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q4",
                    scenario = "A Mukono craftswoman weaving plain traditional reed mats notices traveling students struggle to carry bulky rolls on buses. She stitches bright Kitenge fabric handles and edge bindings around each mat so buyers fold and sling them neatly over a shoulder.",
                    question = "Which structured creativity framework from NCDC S1 Entrepreneurship did she use?",
                    options = listOf(
                        "Double-entry ledger posting",
                        "SCAMPER (specifically Combine with Kitenge straps & Modify portability)",
                        "Presumptive URA tax calculation",
                        "Insurance subrogation"
                    ),
                    correctIndex = 1,
                    explanation = "Combining new materials and modifying usability exemplifies SCAMPER product innovation."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q5",
                    scenario = "During Week 1 of selling homemade banana crisps at break time, buyers complain the crisps taste overly salty and soften quickly inside loose newspaper cones.",
                    question = "Which entrepreneurial mindset enables the student founder to survive and grow after early mistakes?",
                    options = listOf(
                        "Shutting down immediately and blaming buyers' taste buds",
                        "Persistence paired with Information Seeking—retesting salt ratios and switching to heat-sealed moisture-proof polythene sachets",
                        "Doubling the price of soft crisps",
                        "Hiding inside the dormitory until term ends"
                    ),
                    correctIndex = 1,
                    explanation = "Resilient entrepreneurs treat complaints as free product-improvement research and iterate systematically."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q6",
                    scenario = "Comparing career paths after school, a Senior 1 class contrasts salaried employment as a town bank teller earning a fixed UGX 650,000 monthly wage with launching an independent poultry and egg delivery venture.",
                    question = "Which accurate trade-off separates Self-Employment from Paid Salaried Employment?",
                    options = listOf(
                        "Paid employment guarantees unlimited profit upside; self-employment guarantees zero risk",
                        "Self-employment offers independence, uncapped income potential, and job creation alongside early risk/irregular hours; paid employment offers predictable pay within a fixed ceiling",
                        "Self-employed owners never work long hours",
                        "Paid employees automatically own the company's land"
                    ),
                    correctIndex = 1,
                    explanation = "Entrepreneurs trade salary predictability for autonomy, unlimited growth potential, and societal job creation while bearing risk."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q7",
                    scenario = "Noticing piles of discarded banana peelings and charcoal dust choking Gulu market lanes alongside soaring firewood costs in local homes, two youths compress dried banana-peel dust into clean-burning smokeless cooking briquettes.",
                    question = "Distinguish correctly between Creativity and Innovation in their venture.",
                    options = listOf(
                        "Creativity was buying market scales; Innovation was throwing waste into drains",
                        "Creativity was imagining waste peels as fuel; Innovation was engineering and selling clean usable briquettes to paying households",
                        "Creativity and Innovation mean only copying foreign imports",
                        "Innovation means writing ideas secretly without ever making a product"
                    ),
                    correctIndex = 1,
                    explanation = "Creativity conceives fresh ideas, whereas Innovation turns those ideas into practical, marketable products solving real problems."
                )
            )
        ),
        StudyTopic(
            id = "ent_s1_t2",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Types of Businesses, Business Ethics & Savings",
            competency = "Classify micro, small, and medium enterprises, practice honest business ethics, and build personal savings habits.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 1 (Ch. 3–4); Bank of Uganda Financial Literacy Handbook; UIA MSME Guidelines",
            summarySections = listOf(
                SummarySection(
                    heading = "Business Types, MSME Sizes & Working Capital Discipline",
                    overview = "Ugandan enterprises fall into four core economic sectors—Agribusiness, Manufacturing, Trading, and Services—classified by size under UIA/MSME criteria.",
                    keyPoints = listOf(
                        "Four Sectors: Agribusiness (poultry, dairy, coffee nurseries, aquaculture), Manufacturing (bakeries, soap, carpentry, tailoring), Trading (retail kiosks, wholesale hardware), Services (salons, clinics, boda logistics, ICT repair).",
                        "Uganda MSME Classification: Micro (<5 workers, capital/turnover ≤ UGX 10M), Small (5–49 workers), Medium (50–100+ workers).",
                        "Entity Principle (Separating Business & Personal Cash): dipping casually into the cash drawer for personal airtime or family parties destroys working capital and hides whether the business is profitable.",
                        "Owner Salary Rule: pay yourself a fixed modest wage or recorded drawings instead of taking unrecorded stock/cash."
                    ),
                    ugandaContext = "Over 80% of private employment in Ugandan towns comes from micro and small enterprises, making sound MSME record discipline critical.",
                    workedExample = "Why Mixing Cash Ruins a Retail Shop:\n• Shop starts Monday with UGX 500,000 sugar/soap stock.\n• Owner takes UGX 80,000 cash for personal shoes and 5 kg sugar home without recording.\n• By month-end, shelves sit half-empty—cash vanished even though daily customers came!"
                ),
                SummarySection(
                    heading = "Business Ethics, Consumer Trust & Saving Through SACCOs",
                    overview = "Honest weights, safe ingredients, fair employee pay, and disciplined saving transform short-term hustles into trusted generational businesses.",
                    keyPoints = listOf(
                        "Ethical Duties to Customers: accurate calibrated weights/measures, genuine non-expired goods, clear honest pricing, safe hygiene, and zero deceptive ads.",
                        "Ethical Duties to Community & Environment: proper waste disposal, avoiding illegal charcoal/wetland dumping, honest supplier payments.",
                        "Needs vs Wants & Saving Rule: prioritize essential Needs (fees, medical care, business stock) before impulse Wants; 'Pay Yourself First' by saving 10–20% immediately in a safe box, bank account, or registered SACCO.",
                        "SACCOs & VSLAs (Village Savings & Loan Associations): pool member savings safely and lend at modest interest without predatory 'loan shark' traps."
                    ),
                    ugandaContext = "Traders in Owino and Mbale markets who never tamper with scales earn lifelong wholesale referrals across districts.",
                    workedExample = "Personal Savings & SACCO Growth Plan:\n• Monthly profit earned by S1 poultry project = UGX 120,000.\n• Save 20% first into Youth SACCO = UGX 24,000/month.\n• Reinvest 50% into chick feed/stock = UGX 60,000/month.\n• Personal allowance = UGX 36,000/month → Zero working-capital drain!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("MSMEs", "Micro, Small, and Medium Enterprises forming the backbone of Uganda's private-sector employment."),
                KeyTerm("Entity Principle", "Accounting rule treating the business and its owner's personal household finances as strictly separate."),
                KeyTerm("Business Ethics", "Honest, fair, and environmentally responsible standards governing prices, weights, quality, and employee care."),
                KeyTerm("SACCO / VSLA", "Member-owned Savings and Credit Cooperative or Village Savings Association providing safe saving and fair loans.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s1_t2_q1",
                    scenario = "A dairy kiosk proprietor in Mbarara withdraws cash directly from the milk-sales drawer whenever friends visit, gives free milk packs to cousins without logging any record, and complains six weeks later that his kiosk has collapsed with zero funds left to pay the dairy farmer.",
                    question = "Which foundational accounting rule did the owner break, and how should an ethical owner draw income instead?",
                    options = listOf(
                        "The Product Life Cycle",
                        "The Business Entity Principle—failing to separate household finances from enterprise cash; instead pay a fixed modest salary or record formal Drawings",
                        "The VAT threshold rule",
                        "Average Clause insurance"
                    ),
                    correctIndex = 1,
                    explanation = "Unrecorded personal spending drains enterprise working capital; separating personal and business records keeps solvency transparent."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q2",
                    scenario = "During harvest season in Lira District, an unscrupulous grain buyer hides a strong magnet beneath his mechanical weighing pan so smallholder farmers delivering 100 kg sacks of beans get paid for only 94 kg.",
                    question = "How does this dishonest practice damage both community welfare and the enterprise's own long-term future?",
                    options = listOf(
                        "It builds lifelong wholesale trust",
                        "It defrauds farmers unfairly, risks UNBS/police prosecution, and drives suppliers permanently to honest competitors once exposed",
                        "It qualifies as a manufacturing innovation award",
                        "It increases SACCO dividends"
                    ),
                    correctIndex = 1,
                    explanation = "Cheating weights breaches Ugandan weights-and-measures law and wrecks supplier loyalty permanently."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q3",
                    scenario = "Along Soroti Main Street, Business X purchases wheat flour, yeast, and sugar to bake 450 fresh loaves every morning, while next door Business Y repairs cracked phone screens and flashes operating systems for clients.",
                    question = "Classify Business X and Business Y accurately among Uganda's core economic sectors.",
                    options = listOf(
                        "Both belong solely to Wholesale Trading",
                        "Business X = Manufacturing (converting raw materials into bread); Business Y = Services (skilled repair without selling manufactured goods)",
                        "Business X = Mining; Business Y = Agribusiness",
                        "Both are primary Agribusiness"
                    ),
                    correctIndex = 1,
                    explanation = "Manufacturing transforms raw inputs into physical finished items, whereas repair workshops deliver skilled intangible services."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q4",
                    scenario = "A talented tailor in Masaka needs UGX 700,000 to buy an electric overlock sewing machine, yet refuses an informal neighborhood money-lender demanding her mother's plot title plus 30% monthly interest.",
                    question = "Which regulated community financial institutions help her save steadily and borrow safely at fair rates?",
                    options = listOf(
                        "Unlicensed informal loan sharks",
                        "A registered local SACCO or Village Savings and Loan Association (VSLA)",
                        "Daily sports-betting kiosks",
                        "Storing banknotes buried underground"
                    ),
                    correctIndex = 1,
                    explanation = "Registered SACCOs and VSLAs build member-owned savings discipline and extend transparent, affordable enterprise loans."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q5",
                    scenario = "To save UGX 2,000 per drum on disposal fees, a busy roadside restaurant in Wakiso dumps blackened waste cooking oil and plastic wrappers nightly straight into an open rainwater culvert beside a primary school borehole.",
                    question = "Why is this practice ethically unacceptable despite trimming short-term cash expenses?",
                    options = listOf(
                        "Waste cooking oil sanitizes storm channels",
                        "It clogs public drainage, contaminates local community drinking water, and violates environmental business ethics",
                        "Only registered public companies must follow waste laws",
                        "Pollution improves restaurant customer care"
                    ),
                    correctIndex = 1,
                    explanation = "Ethical businesses never offload toxic/polluting cleanup burdens onto shared community water and neighbors."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q6",
                    scenario = "A Senior 1 boarding student's weekend snack-box venture earns UGX 150,000 net monthly profit. Excited by his cash box, he buys expensive designer sneakers and sodas immediately every Friday, leaving nothing when sugar prices rise the following Monday.",
                    question = "Applying the 'Pay Yourself First' and Needs-vs-Wants saving discipline, how should he allocate monthly surplus wisely?",
                    options = listOf(
                        "Spend 100% on weekend status wants before Monday restocking",
                        "Save 10–20% first in a Youth SACCO/bank, reinvest majority working capital into business stock/reserves, and limit personal allowances to planned modest wants",
                        "Borrow from friends every Monday to restock sugar",
                        "Close the venture after one month"
                    ),
                    correctIndex = 1,
                    explanation = "Prioritizing Needs and saving/reinvesting first protects working capital while building long-term asset wealth."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q7",
                    scenario = "Checking UIA MSME size benchmarks during a Senior 1 class audit: Enterprise A employs 3 family staff with UGX 6,000,000 annual turnover, whereas Enterprise B employs 28 garment workers producing school uniforms.",
                    question = "How does Uganda's MSME classification categorize Enterprise A vs Enterprise B?",
                    options = listOf(
                        "Enterprise A = Medium; Enterprise B = Multinational",
                        "Enterprise A = Micro enterprise (<5 workers, ≤UGX 10M turnover); Enterprise B = Small enterprise (5–49 workers)",
                        "Both are Medium enterprises",
                        "Enterprise A = Public PLC; Enterprise B = Micro"
                    ),
                    correctIndex = 1,
                    explanation = "Under Uganda's MSME policy, Micro firms have under 5 workers (≤UGX 10M), while Small firms employ 5–49 workers."
                )
            )
        ),
        StudyTopic(
            id = "ent_s1_t3",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Goals, Time Management & Simple Cash Record Keeping",
            competency = "Set SMART entrepreneurial goals, manage daily time schedules, and maintain simple cashbooks and stock records.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 1 (Ch. 5–6); Baroque S1 Entrepreneurship; URA SME Bookkeeping Primer",
            summarySections = listOf(
                SummarySection(
                    heading = "SMART Goal Setting & Time Management Matrices",
                    overview = "Entrepreneurs convert vague wishes into actionable milestones using SMART objectives and disciplined priority scheduling.",
                    keyPoints = listOf(
                        "SMART Criteria: Specific (exact target), Measurable (quantified in UGX/units), Achievable (within capability), Realistic/Relevant (matches resources), Time-bound (exact deadline).",
                        "Eisenhower Time Matrix: Quadrant 1 (Urgent + Important — exam tomorrow, customer order due today); Quadrant 2 (Important, Not Urgent — weekly revision, saving, preventive machine maintenance — key to long-term success!); Quadrant 3/4 (time-wasters like endless gossip/scrolling).",
                        "Action Planning Table: lists Objective → Activities → Resources Needed → Person Responsible → Deadline → Verification Indicator."
                    ),
                    ugandaContext = "Students combining UCE revision with holiday poultry or crafts avoid burnout by blocking Q2 study/work slots early.",
                    workedExample = "Upgrading a Vague Wish into a SMART Goal:\n• Vague: 'I want to earn lots of money from chickens next holiday.'\n• SMART: 'I will rear 50 broiler chicks starting 5 December and sell all 50 dressed birds by 20 January at UGX 14,000 each to earn at least UGX 180,000 net profit.'"
                ),
                SummarySection(
                    heading = "Source Documents, Simple Cashbook & Profit Calculation",
                    overview = "Accurate written records prevent memory errors, spot cash leakage, and prove profitability—anchored on source documents like receipts and vouchers.",
                    keyPoints = listOf(
                        "Source Documents: Cash Receipt (proof of cash received/paid), Invoice (credit sale/purchase bill), Delivery Note, Payment Voucher, Stock Card.",
                        "Single-Column Cashbook format: Date | Particulars/Details | Receipt No. | Cash In (Debit UGX) | Cash Out (Credit UGX) | Running Balance (UGX).",
                        "Stock Card: Date | Received Qty | Issued/Sold Qty | Balance Qty (spots missing stock or spoilage immediately).",
                        "Core Profit Equations: Gross Profit = Sales Revenue − Cost of Goods Sold (COGS); Net Profit = Gross Profit − Operating Expenses (transport, airtime, rent, electricity)."
                    ),
                    ugandaContext = "Even a small chapati or phone-charging kiosk in Busia needs a daily Cashbook and Stock Card to avoid hidden losses.",
                    workedExample = "Mini Cashbook & Profit Ledger (Weekend Juice Stall):\n• Opening Cash = UGX 10,000\n• Cash Out: Mangoes/passion fruit = UGX 24,000; Bottles/ice = UGX 6,000; Boda transport = UGX 4,000 (Total Cost = 34,000)\n• Cash In: Sold 45 bottles @ UGX 1,200 = UGX 54,000\n• Gross Profit = 54,000 − (24,000 + 6,000) = UGX 24,000\n• Net Profit = 24,000 − 4,000 (transport) = UGX 20,000\n• Closing Cash Balance = 10,000 + 54,000 − 34,000 = UGX 30,000."
                )
            ),
            keyTerms = listOf(
                KeyTerm("SMART Goal", "Objective that is Specific, Measurable, Achievable, Realistic, and Time-bound."),
                KeyTerm("Source Document", "Original paper/digital proof of a transaction—such as a receipt, invoice, or payment voucher—recorded in books."),
                KeyTerm("Cashbook", "Primary ledger recording all daily Cash In (Receipts), Cash Out (Payments), and running Cash Balance."),
                KeyTerm("Net Profit", "Final surplus remaining after subtracting both Cost of Goods Sold and Operating Expenses from Sales.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s1_t3_q1",
                    scenario = "At a Senior 1 Entrepreneurship Club planning meeting in Mbale, four learners draft holiday targets. Member A writes: 'Become very wealthy soon.' Member B writes: 'Make sweet soap.' Member C writes: 'Produce and sell 80 one-litre jerrycans of liquid soap at UGX 3,500 each between 1 Dec and 15 Jan to net UGX 100,000 profit.' Member D writes: 'Work whenever free.'",
                    question = "Which club member formulated a genuinely complete SMART entrepreneurial goal?",
                    options = listOf("Member A", "Member B", "Member C", "Member D"),
                    correctIndex = 2,
                    explanation = "Member C defines Specific output (80 one-litre jerrycans), Measurable revenue/profit (UGX 100,000), Achievable/Realistic resources, and a strict Time-bound deadline."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q2",
                    scenario = "During a three-day school sports gala in Jinja, Amina buys 120 beef samosas wholesale at UGX 450 each, spends UGX 4,000 on disposable serviettes, pays UGX 6,000 stall cleaning fee, and sells all 120 samosas to spectators at UGX 800 each.",
                    question = "Compute Amina's Total Sales Revenue, Gross Profit, and Net Profit accurately.",
                    options = listOf(
                        "Sales UGX 96,000; Gross Profit UGX 42,000; Net Profit UGX 32,000",
                        "Sales UGX 96,000; Gross Profit UGX 38,000; Net Profit UGX 32,000",
                        "Sales UGX 96,000; Gross Profit UGX 54,000; Net Profit UGX 44,000",
                        "Sales UGX 84,000; Gross Profit UGX 30,000; Net Profit UGX 20,000"
                    ),
                    correctIndex = 0,
                    explanation = "Sales = 120 × 800 = 96,000. COGS = 120 × 450 = 54,000 → Gross Profit = 96,000 − 54,000 = 42,000. Less operating expenses (4,000 + 6,000 = 10,000) → Net Profit = UGX 32,000."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q3",
                    scenario = "A school canteen kiosk opens Monday morning with UGX 35,000 petty cash in the till. During the day it receives UGX 115,000 from bread and milk sales and pays UGX 72,000 cash to the bakery van plus UGX 13,000 for prepaid electricity tokens.",
                    question = "What Closing Cash Balance must reconcile inside the Cashbook Monday evening?",
                    options = listOf("UGX 35,000", "UGX 65,000", "UGX 78,000", "UGX 150,000"),
                    correctIndex = 1,
                    explanation = "Closing Cash = Opening (35,000) + Receipts (115,000) − Payments (72,000 + 13,000 = 85,000) = 150,000 − 85,000 = UGX 65,000."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q4",
                    scenario = "A school tuck-shop treasurer notices crates of soda keep vanishing weekly even though daily cash receipts appear orderly, because nobody records bottle quantities received from trucks or issued to evening shift helpers.",
                    question = "Which physical inventory source book would expose missing crates immediately upon shelf count?",
                    options = listOf(
                        "A wall decoration poster",
                        "A daily Stock Card (Bin Card) logging Opening Balance, Stock Received, Quantities Issued/Sold, and Expected Closing Stock",
                        "A wedding invitation card",
                        "A partnership deed"
                    ),
                    correctIndex = 1,
                    explanation = "Comparing physical shelf bottles against the Stock Card expected balance pinpoints pilferage, breakage, or unrecorded consumption."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q5",
                    scenario = "Three weeks before UCE mocks, John spends three hours nightly chatting and watching viral reels while postponing Entrepreneurship cashbook exercises until 1:00 AM on exam morning.",
                    question = "Applying the Eisenhower Time-Management Matrix, which critical quadrant is John neglecting?",
                    options = listOf(
                        "Quadrant 4 (Unimportant trivial distractions)",
                        "Quadrant 2 (Important, Not-Yet-Urgent steady planning, saving, and early revision)",
                        "Quadrant 3 (Constant urgent phone interruptions)",
                        "Abandoning goals completely"
                    ),
                    correctIndex = 1,
                    explanation = "High-performing learners and entrepreneurs invest daily hours in Quadrant 2 (important steady preparation) before deadlines turn into emergencies."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q6",
                    scenario = "Delivering ten crates of mineral water on 30-day credit to a conference organizer in Lira, a wholesale clerk forgets to issue any signed credit paperwork—leaving zero proof of quantity delivered or total amount owed when payment falls due.",
                    question = "Which paired source documents should the clerk issue upon delivery and credit billing to safeguard legal proof?",
                    options = listOf(
                        "A blank scrap notebook page",
                        "A Delivery Note (signed on arrival verifying intact crates) and a formal Sales Invoice (stating credit amount and due date)",
                        "A Cash Receipt before payment arrives",
                        "An unsigned oral handshake"
                    ),
                    correctIndex = 1,
                    explanation = "Delivery Notes prove goods reached the buyer safely, while Invoices establish the formal credit debt and payment terms."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q7",
                    scenario = "Checking a poultry student's weekend Cashbook, the club patron notices the student started with UGX 20,000, spent UGX 32,000 on maize bran, sold 10 trays of eggs at UGX 11,000 each, and wrote down 'Closing Balance = UGX 78,000' instead of reconciling properly.",
                    question = "What error did the student commit, and what is the true Closing Cash Balance?",
                    options = listOf(
                        "The book is correct at UGX 78,000",
                        "Arithmetic understatement; true Closing Cash = 20,000 + (10 × 11,000 = 110,000) − 32,000 = UGX 98,000 (UGX 20,000 missing/unaccounted!)",
                        "True Closing Cash = UGX 130,000",
                        "Egg sales do not enter Cashbooks"
                    ),
                    correctIndex = 1,
                    explanation = "Opening (20,000) + Receipts (110,000) − Payments (32,000) = UGX 98,000; reporting UGX 78,000 leaves UGX 20,000 cash unaccounted for."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "ent_s2_t1",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Legal Forms of Business & Registration in Uganda",
            competency = "Compare sole proprietorships, partnerships, limited companies, and cooperatives, and outline URSB business registration steps.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 2 (Ch. 1–2); Companies Act (Uganda); URSB, URA & UNBS Registration Guides",
            summarySections = listOf(
                SummarySection(
                    heading = "Sole Proprietorship, Partnership, Limited Company & Cooperatives",
                    overview = "Choosing the right legal form balances startup simplicity, capital pooling, continuity, and whether owners' personal property is shielded from business debts.",
                    keyPoints = listOf(
                        "Sole Proprietorship: 1 owner, fastest/cheapest setup, keeps 100% profit & quick decisions, BUT suffers Unlimited Liability (owner's house/land can be auctioned for business debt) and lacks perpetual succession.",
                        "Partnership (2–20 partners; up to 50 for professionals like lawyers/accountants): pools capital and diverse skills; governed by a written Partnership Deed (capital shares, profit/loss ratio, admission/exit clauses).",
                        "Private Limited Company ('Ltd', 1–100 shareholders under Uganda Companies Act) & Public Ltd ('PLC'): separate legal person after Incorporation—enjoys Limited Liability (risk limited strictly to unpaid share value) and Perpetual Succession; Public PLCs can sell shares to the public on the USE.",
                        "Registered Cooperatives (SACCOs, dairy/coffee unions): owned democratically by members ('one member, one vote') sharing surpluses via patronage bonuses."
                    ),
                    ugandaContext = "Growing Ugandan clinics, solar firms, and agribusiness processors incorporate as Private Limited Companies (Ltd) to protect family homes and win institutional tenders.",
                    workedExample = "Legal Form Decision Case:\n• Three S4 graduates (IT coder, accountant, marketer) launch a Kampala solar-installation firm needing UGX 50M equipment loans and NGO contracts.\n• Best Form: Private Limited Company (Ltd) → Protects personal property via Limited Liability, separates roles, and commands institutional trust."
                ),
                SummarySection(
                    heading = "Formal Registration Steps in Uganda (URSB, URA, Local Gov, UNBS)",
                    overview = "Moving from the informal sector into formal registration unlocks bank loans, legal brand protection, government BUBU tenders, and supermarket distribution.",
                    keyPoints = listOf(
                        "Step 1 — URSB (Uganda Registration Services Bureau): conduct Business Name Search/Reservation (or incorporate via Memorandum & Articles of Association), receiving Certificate of Registration/Incorporation; register Trademarks/Patents at URSB.",
                        "Step 2 — URA (Uganda Revenue Authority): obtain a free 10-digit Tax Identification Number (TIN) for the business and owners.",
                        "Step 3 — Local Authority License: obtain an annual Trading License from KCCA, City, Municipality, or Sub-county Council after premises inspection.",
                        "Step 4 — Sector Regulators: UNBS Product Quality Certification (S-Mark mandatory safety / Q-Mark voluntary quality mark for food, juice, water, soap), NDA (National Drug Authority for pharmacies), NEMA EIA for factories/wetland buffers."
                    ),
                    ugandaContext = "Without a URSB Certificate, TIN, KCCA Trading License, and UNBS Q-Mark, local honey or juice processors cannot supply Uganda's supermarkets.",
                    workedExample = "Registration Agency Checklist (Who Does What in Uganda?):\n• Business Name & Trademark → URSB.\n• Tax Identification Number (TIN) → URA.\n• Local Operating Trading License → KCCA / District / Town Council.\n• Bottled Honey / Water Safety & Q-Mark → UNBS."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Unlimited vs Limited Liability", "Unlimited puts personal assets at risk for business debts; Limited caps owner loss at invested share capital."),
                KeyTerm("Perpetual Succession", "Legal continuity of an incorporated company even if a founder dies, retires, or sells shares."),
                KeyTerm("URSB", "Uganda Registration Services Bureau—registers business names, Ltd companies, trademarks, and patents."),
                KeyTerm("UNBS Q-Mark / S-Mark", "Quality and Safety marks issued by Uganda National Bureau of Standards for manufactured goods.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s2_t1_q1",
                    scenario = "Mr. Okello operates a fast-growing cement and iron-sheets hardware shop in Lira as an unregistered sole trader. When a wholesale supplier wins a court judgment over UGX 38 million in unpaid invoices, court bailiffs seize not only UGX 16 million of shop stock, but also attach his private residential land title and family car.",
                    question = "Which legal characteristic of Mr. Okello's business form exposed his household property to business creditors?",
                    options = listOf(
                        "Perpetual succession",
                        "Unlimited liability—since a Sole Proprietorship shares no legal wall between the owner and the enterprise",
                        "Limited liability share cap",
                        "Democratic cooperative patronage"
                    ),
                    correctIndex = 1,
                    explanation = "Sole proprietors bear unlimited personal liability; personal homes and vehicles can be seized to settle business debts."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q2",
                    scenario = "Sarah contributes UGX 4,000,000 while Brian contributes UGX 8,000,000 to launch a veterinary clinic in Mbarara without signing any written agreement. Six months later, Sarah demands 50% of UGX 3,000,000 profit citing full-time clinic duty, whereas Brian demands two-thirds matching his capital.",
                    question = "What binding instrument would have settled capital shares, partner salaries, and profit ratios clearly before opening?",
                    options = listOf(
                        "A Cash Delivery Note",
                        "A signed Partnership Deed drafted prior to starting operations",
                        "A UNBS Q-Mark seal",
                        "A retail Trading License"
                    ),
                    correctIndex = 1,
                    explanation = "A Partnership Deed removes ambiguity over profit splits, partner salaries, capital interest, and exit terms."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q3",
                    scenario = "A Mukono youth enterprise bottles pasteurized pineapple-ginger beverage and secures interest from large Kampala supermarket chains—who insist on seeing official food safety and national standards clearance before placing shelves open.",
                    question = "Which Ugandan regulatory agency inspects manufacturing hygiene and issues S-Mark / Q-Mark product certification?",
                    options = listOf(
                        "Uganda Registration Services Bureau (URSB)",
                        "Uganda National Bureau of Standards (UNBS)",
                        "Capital Markets Authority (CMA)",
                        "Uganda National Examinations Board (UNEB)"
                    ),
                    correctIndex = 1,
                    explanation = "UNBS enforces mandatory product safety standards (S-Mark) and quality certification (Q-Mark) required by formal supermarkets."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q4",
                    scenario = "Four S4 engineering and business graduates plan to launch a Kampala solar-installation firm bidding for NGO school contracts worth UGX 120 million. They want owners' personal houses shielded from corporate debt AND the business to survive smoothly if one co-founder leaves.",
                    question = "Which business structure and national registration office meet BOTH Limited Liability and Perpetual Succession goals?",
                    options = listOf(
                        "Unregistered family partnership approved by the village LC1",
                        "Private Limited Company (Ltd) incorporated at URSB via Memorandum and Articles of Association",
                        "Informal roadside sole proprietorship",
                        "Unlicensed student savings group"
                    ),
                    correctIndex = 1,
                    explanation = "Incorporating a Private Limited Company at URSB establishes a separate legal entity with limited shareholder liability and perpetual continuity."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q5",
                    scenario = "After obtaining a URSB Certificate of Registration for her Jinja bakery name, Juliet prepares to lease a shopfront, open a commercial bank account, and issue formal invoices legally.",
                    question = "Which two essential statutory registrations must Juliet obtain next from central tax and local government authorities?",
                    options = listOf(
                        "An international passport and driving permit",
                        "A free URA Tax Identification Number (TIN) and an annual Municipal/City Trading License",
                        "An EAC Certificate of Origin exclusively",
                        "A stockbroker license from USE"
                    ),
                    correctIndex = 1,
                    explanation = "Formal operation in Uganda requires a URA TIN for tax compliance plus an annual Trading License from the city/municipal/district council."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q6",
                    scenario = "Two hundred smallholder dairy farmers in Kiruhura pool capital to buy a shared milk-chilling plant. Unlike a limited company where the richest shareholder dominates voting, every farmer casts one equal vote at the Annual General Meeting regardless of milk cans delivered, and surpluses return via patronage bonuses.",
                    question = "Which distinct legal enterprise form are the Kiruhura farmers operating?",
                    options = listOf(
                        "Public Limited Company (PLC)",
                        "Registered Agricultural Cooperative Society",
                        "Silent Partnership",
                        "Franchise Sole Proprietorship"
                    ),
                    correctIndex = 1,
                    explanation = "Cooperatives are governed democratically on 'one member, one vote' and distribute surpluses fairly based on member patronage."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q7",
                    scenario = "An innovative Kampala spice processor designs an eye-catching brand name and logo ('Rwenzori Gold') for packaged curry powder, only for an unscrupulous imitator three streets away to print identical packaging labels stealing her regular buyers.",
                    question = "Which legal intellectual-property registration at URSB gives her exclusive court-enforceable rights over that brand name and logo?",
                    options = listOf(
                        "Applying for a local parish trading receipt",
                        "Registering her brand name and logo as a formal Trademark at URSB",
                        "Posting screenshots on social media only",
                        "Changing business form to Unlimited Liability"
                    ),
                    correctIndex = 1,
                    explanation = "Registering a Trademark at URSB legally protects distinct brand names, symbols, and packaging designs against counterfeiters."
                )
            )
        ),
        StudyTopic(
            id = "ent_s2_t2",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Market Research, Marketing Mix (4Ps) & Customer Care",
            competency = "Conduct simple market surveys, design a 4Ps marketing strategy, and deliver exceptional customer care.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 2 (Ch. 3–4); Philip Kotler Principles adapted for Uganda; MK Entrepreneurship",
            summarySections = listOf(
                SummarySection(
                    heading = "Market Research & The 4Ps Marketing Mix",
                    overview = "Successful enterprises align Product, Price, Place, and Promotion around real customer insights gathered through structured market research.",
                    keyPoints = listOf(
                        "Market Research methods: customer questionnaires/interviews, competitor observation (checking rival quality, prices, peak hours), sample product taste-testing, and analyzing UBOS/trade statistics.",
                        "Product (P1): solving exact customer pain points with consistent quality, attractive hygienic packaging, distinct brand name/logo, and varied sizes (e.g., UGX 500 sachet vs 1 L family pack).",
                        "Price (P2): strategies include Cost-Plus Pricing (Unit Cost + Profit Margin), Penetration Pricing (low entry price to win market share), Competitive Going-Rate Pricing, and Psychological Pricing (UGX 9,900 vs 10,000).",
                        "Place (P3) & Promotion (P4): Place selects direct-to-consumer stalls, retail wholesalers, or delivery riders; Promotion communicates value via free samples, community radio, WhatsApp catalogs, signage, and loyalty discounts (often expanded to 7Ps in services adding People, Process, Physical Evidence)."
                    ),
                    ugandaContext = "Offering small affordable packs alongside family jars lets Ugandan honey and spice makers serve both daily earners and supermarket shoppers.",
                    workedExample = "4Ps Audit & Cost-Plus Pricing:\n• Cost to make 1 jar of peanut butter (groundnuts, jar, label, gas, labor) = UGX 4,000.\n• Target markup = 25% of cost → 25% × 4,000 = UGX 1,000.\n• Selling Price = 4,000 + 1,000 = UGX 5,000 (checked against rival supermarket price UGX 5,500 → competitive!)."
                ),
                SummarySection(
                    heading = "Customer Care, Retention & Service Recovery",
                    overview = "Acquiring a new customer costs up to 5× more than keeping an existing one; Ugandan buyers return where they feel respected and treated fairly.",
                    keyPoints = listOf(
                        "Core customer care habits: warm greeting, honest product advice, clean counter/dress, accurate change/receipts, honoring delivery deadlines, and genuine 'Thank you'.",
                        "LAST Service Recovery Method for Complaints: Listen calmly without interrupting → Apologize sincerely → Solve/Replace defective item or refund promptly → Thank the customer for feedback & inspect root cause.",
                        "Building customer loyalty: after-sales phone check-in, loyalty punch cards (e.g., 10th haircut/wash free), and remembering regular clients' preferences."
                    ),
                    ugandaContext = "Reliable mobile-money agents and tailors who keep promised delivery times win entire neighborhoods through word-of-mouth referrals.",
                    workedExample = "Applying LAST Service Recovery:\n• Complaint: Customer returns soured milk bought 2 hours ago.\n• Bad response: 'You spoiled it at home! No refunds!'\n• LAST response: Listen politely → Apologize → Immediately replace with fresh cold pack or refund → Inspect shop fridge thermostat so no other customer suffers."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Market Survey", "Systematic gathering of feedback from target buyers and competitors on preferences, pricing, and unmet needs."),
                KeyTerm("Marketing Mix (4Ps)", "Coordinated Product, Price, Place, and Promotion decisions designed to satisfy target buyers profitably."),
                KeyTerm("Penetration Pricing", "Setting an initially low price to attract buyers quickly into a crowded market before raising margins gradually."),
                KeyTerm("Service Recovery", "Structured, courteous process of turning an unhappy customer complaint into renewed trust and loyalty.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s2_t2_q1",
                    scenario = "Before sinking UGX 1.4 million into a commercial popcorn machine near a Wakiso day school, Kato spends three afternoons counting student foot traffic after 4 PM, tasting rival vendors' packs, and surveying 45 learners on preferred sachet prices (UGX 500 vs UGX 1,000) and flavors.",
                    question = "Which essential pre-launch marketing step is Kato executing to protect his capital?",
                    options = listOf(
                        "Auditing a year-end Balance Sheet",
                        "Conducting primary market research (competitor observation and target customer survey) to align Product and Price with real demand",
                        "Remitting quarterly corporate income tax",
                        "Drafting a Partnership Deed"
                    ),
                    correctIndex = 1,
                    explanation = "Direct market surveys and competitor checks ensure pack size, flavor, and price reflect verified local demand."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q2",
                    scenario = "A furniture maker in Entebbe incurs UGX 180,000 in mahogany timber, nails, sandpaper, varnish, and workshop labor to build one study desk, then applies a 25% markup above total unit cost to set his retail price.",
                    question = "Identify his pricing strategy and calculate the resulting selling price per desk.",
                    options = listOf(
                        "Penetration pricing; UGX 205,000",
                        "Cost-plus pricing; UGX 225,000",
                        "Psychological pricing; UGX 180,000",
                        "Loss-leader discounting; UGX 135,000"
                    ),
                    correctIndex = 1,
                    explanation = "Cost-plus pricing adds desired markup to unit cost: 180,000 + (25% × 180,000 = 45,000) = UGX 225,000."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q3",
                    scenario = "A student's pure ginger-honey blend wins glowing taste reviews and matches rival jar prices, yet monthly sales stall because jars are sold strictly from her gated home compound three kilometres off-road while office workers buy snacks at town supermarkets and via WhatsApp boda delivery.",
                    question = "Which element of the 4Ps Marketing Mix requires urgent overhaul to unlock sales?",
                    options = listOf(
                        "Production raw ingredients",
                        "Place (Distribution channels—moving stock into busy urban retail outlets and convenient delivery routes)",
                        "Presumptive URA tax rate",
                        "Logo typography only"
                    ),
                    correctIndex = 1,
                    explanation = "Even an excellent, fairly priced Product stalls if 'Place' fails to position it conveniently where buyers shop."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q4",
                    scenario = "Minutes before a friend's Kwanjula ceremony in Kampala, a furious groom-party guest storms into a tailoring studio holding a custom tunic whose top button snapped clean off, shouting loudly in front of five waiting bridal clients.",
                    question = "Applying the LAST Service Recovery framework, what response best salvages both this client and waiting onlookers?",
                    options = listOf(
                        "Argue loudly back that buttons pull off only if clients dress carelessly",
                        "Listen calmly aside without interrupting, Apologize sincerely, Solve/sew reinforced spare buttons free within 10 minutes, and Thank him for bringing it promptly",
                        "Blame the fabric market vendor and refuse alterations",
                        "Lock the reception door until the customer leaves"
                    ),
                    correctIndex = 1,
                    explanation = "Calm listening, genuine apology, and rapid complimentary repair turn complaints into strong word-of-mouth goodwill."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q5",
                    scenario = "Launching an enriched millet-soya bread loaf near Hoima taxi park, a bakery hands out free bite-sized warm slices to commuters alongside colorful flyers listing a Merchant Code and a 10% first-week launch discount.",
                    question = "Which component of the 4Ps Marketing Mix do free product tasting, flyers, and introductory discounts represent?",
                    options = listOf("Product", "Place", "Promotion", "Production overhead"),
                    correctIndex = 2,
                    explanation = "Promotion encompasses sampling, sales incentives, signage, and persuasive messaging to stimulate trial and awareness."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q6",
                    scenario = "Two neighboring mobile-money and fruit-juice stalls in Mbarara charge identical UGX 2,000 prices per cup. Stall A's attendant greets buyers warmly while chewing nothing, hands clean change promptly with a receipt, and cleans sticky counters hourly; Stall B's attendant ignores buyers while scrolling videos and leaves flies near the blender.",
                    question = "In the extended 7Ps for service businesses, which THREE extra 'Ps' explain why Stall A retains loyal repeat clients?",
                    options = listOf(
                        "Patents, Profits, and Tariffs",
                        "People (courteous staff), Process (prompt reliable service), and Physical Evidence (clean, inviting hygienic counter)",
                        "Presumptive Tax, Payroll, and Place",
                        "Packaging, Polythene, and Pricing"
                    ),
                    correctIndex = 1,
                    explanation = "Services depend heavily on People (staff attitude), Process (speed/accuracy), and Physical Evidence (visible hygiene and ambiance)."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q7",
                    scenario = "Entering a crowded Jinja detergent market dominated by three big brands, a new youth cooperative prices its 500 mL liquid soap slightly lower at UGX 2,200 (against UGX 2,800 rivals) for the first three months solely to persuade skeptical shops to stock and test it.",
                    question = "Which deliberate pricing strategy is the cooperative executing during launch?",
                    options = listOf(
                        "Skimming pricing",
                        "Penetration pricing—setting a low introductory entry price to win early buyers and retail shelf space rapidly",
                        "Unethical dumping below variable cost forever",
                        "Psychological prestige pricing"
                    ),
                    correctIndex = 1,
                    explanation = "Penetration pricing temporarily accepts modest margins to overcome buyer hesitation and build rapid market share."
                )
            )
        ),
        StudyTopic(
            id = "ent_s2_t3",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Production Management, Quality Control & Work Safety",
            competency = "Select suitable raw materials and technology, enforce quality control, and maintain workplace health and safety.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 2 (Ch. 5–6); UNBS Packaging & Labelling Standards; OSH Act (Uganda)",
            summarySections = listOf(
                SummarySection(
                    heading = "Production Inputs, Appropriate Technology & Quality Control",
                    overview = "Consistent production converts Land, Labor, Capital, and Entrepreneurship into uniform goods through proper technology, inventory rotation, and multi-stage quality checks.",
                    keyPoints = listOf(
                        "Choosing Appropriate Technology: weigh capital cost, spare-part availability locally, energy use (solar/grid vs manual), output speed, and labor skill (e.g., pedal oil press vs imported automated line).",
                        "Three-Stage Quality Control: (1) Input inspection (checking maize moisture <13.5% to prevent deadly aflatoxin); (2) Process inspection (correct mixing ratios, boiling times, temperatures); (3) Final inspection (seal tightness, net weight accuracy, appearance).",
                        "Inventory Control Rules: FIFO (First-In, First-Out — oldest stock sold/used first to prevent expiry); Re-order Level (ordering fresh stock before shelves run dry); raised wooden pallets off damp floors.",
                        "Minimizing waste: repurposing offcuts, sawdust into briquettes, or fruit peels into compost."
                    ),
                    ugandaContext = "Ugandan grain millers rejecting damp, mouldy maize protect families from liver-harming aflatoxins and win UN/WFP institutional tenders.",
                    workedExample = "Quality Check & Packaging Audit (Liquid Soap Project):\n• Stage 1 (Input): Measure exact ratios of sulfonic acid, caustic soda (NaOH), SLS, water.\n• Stage 2 (Process): Stir in one direction cleanly and verify neutral pH (~7) using litmus/pH strip so skin isn't burned!\n• Stage 3 (Final & Pack): Pour exact 1,000 mL net volume into clean sealed bottles with batch/expiry dates."
                ),
                SummarySection(
                    heading = "Workplace Safety (OSH), PPE & Compliant Labeling",
                    overview = "Under Uganda's Occupational Safety and Health (OSH) Act, preventing workshop injuries protects workers, avoids downtime, and strengthens product credibility.",
                    keyPoints = listOf(
                        "Mandatory PPE by trade: Caustic soap making → heavy rubber gloves, eye goggles, face mask, apron; Carpentry/welding → dust masks, welding shields, closed safety boots; Food processing → hairnets, clean aprons, washed hands.",
                        "Workshop Hazards & Controls: keep fire extinguishers/sand buckets near kitchens, guard spinning saw belts, store chemicals in clearly labeled locked cabinets away from food, keep emergency exits clear, and stock a First Aid kit.",
                        "Mandatory UNBS Label Elements: Brand & Product Name, List of Ingredients, Net Weight/Volume (g/mL), Manufacturer Physical Address/Contact, Batch Number, Manufacture & Expiry ('Best Before') Dates, Storage Instructions, and Safety Warnings."
                    ),
                    ugandaContext = "School workshops practicing strict PPE compliance eliminate acid/caustic burns and teach lifelong industrial safety habits.",
                    workedExample = "UNBS Compliant Product Label Template:\n• Front: 'Kasese Pure Honey — Net Wt: 500 g'\n• Back: '100% Pure Raw Blossom Honey. Packed by Rwenzori Youth Apiary, Kasese, Tel: 07XX... Batch #2026-08 | Mfg: 08/2026 | Best Before: 08/2028 | Store in cool dry place (Not for infants under 1 yr).'"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Three-Stage Quality Control", "Checking raw materials, production processes, and finished goods to eliminate defects before sale."),
                KeyTerm("FIFO Inventory", "First-In, First-Out stock rotation ensuring earliest-bought perishable materials are used first."),
                KeyTerm("PPE (Occupational Safety)", "Protective gear (gloves, goggles, boots, hairnets, welding masks) preventing workplace injury or contamination."),
                KeyTerm("Batch & Expiry Labelling", "Mandatory traceability and shelf-life dates printed on packaged Ugandan goods for consumer safety.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s2_t3_q1",
                    scenario = "During a school Entrepreneurship practical producing liquid and bar soap in Masaka, one student prepares to pour caustic soda (NaOH) pellets straight into water inside an enclosed kitchen while wearing open plastic sandals, bare hands, and no eye shield.",
                    question = "Under Uganda's Occupational Safety and Health (OSH) Act, which mandatory Personal Protective Equipment (PPE) and safety steps must the team enforce before mixing starts?",
                    options = listOf(
                        "Stir quickly with a bare metal rod while leaning directly over steam",
                        "Wear heavy rubber chemical gloves, safety goggles, protective apron, closed shoes, and ensure clear cross-ventilation (never store NaOH in food cups)",
                        "Test water neutralization by dipping bare fingertips into the bucket",
                        "Seal all windows shut so moisture stays inside"
                    ),
                    correctIndex = 1,
                    explanation = "NaOH dissolves exothermically and causes severe chemical skin/eye burns; heavy gloves, goggles, closed footwear, and ventilation are mandatory."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q2",
                    scenario = "A modern Kampala supermarket buyer refuses to stock a youth cooperative's fresh passion-fruit juice—even after tasting and praising its flavor—pointing exclusively to plain bottles carrying only a hand-written 'UGX 3,000' price tag.",
                    question = "Which mandatory UNBS packaging and labeling particulars are absent from those juice bottles?",
                    options = listOf(
                        "Photocopies of the founders' UCE certificates",
                        "Product & brand name, full ingredients list, exact net volume (mL), manufacturer address/contact, batch number, and Manufacture + Best Before dates",
                        "Links to social media entertainment pages",
                        "Details of glass-bottle supplier taxes"
                    ),
                    correctIndex = 1,
                    explanation = "UNBS labeling rules enforce consumer traceability, net content accuracy, ingredient safety, and clear expiry dates."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q3",
                    scenario = "Seeking wider profit margins, a rural maize miller in Kiryandongo buys fifty sacks of cheap freshly harvested grain piled directly on damp bare mud floors without moisture checking; three weeks later, milled posho fails UNBS testing for toxic fungal aflatoxins.",
                    question = "Which critical stage of Quality Control and post-harvest storage broke down at the mill?",
                    options = listOf(
                        "Final customer loyalty cards",
                        "Input quality inspection (verifying grain moisture <13.5%) and storing bags on dry raised wooden pallets off damp floors",
                        "Staff annual leave scheduling",
                        "Logo trademark registration"
                    ),
                    correctIndex = 1,
                    explanation = "Rejecting damp incoming grain (<13.5% moisture) and keeping sacks on dry raised pallets stops mould growth and liver-damaging aflatoxins."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q4",
                    scenario = "In a busy school bakery storeroom, assistants repeatedly stack fresh incoming wheat-flour sacks right in front of older February bags—leaving the older February flour undisturbed behind until weevils infest ten bags.",
                    question = "Which simple inventory-rotation discipline eliminates that preventable spoilage immediately?",
                    options = listOf(
                        "LIFO (Last-In, First-Out)",
                        "FIFO (First-In, First-Out)—moving older February bags to the front so earliest deliveries are baked first",
                        "Removing stock cards so losses go uncounted",
                        "Storing flour uncovered beside damp sink pipes"
                    ),
                    correctIndex = 1,
                    explanation = "FIFO rotates perishable raw materials cleanly so older stock never expires untouched behind newer deliveries."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q5",
                    scenario = "An oil-seed cooperative in Lira compares two sunflower presses: Machine A (UGX 30 million imported 3-phase unit requiring rare European parts, while Lira suffers frequent outages) versus Machine B (UGX 3.2 million locally fabricated diesel/solar press repairable by town welders).",
                    question = "Applying Appropriate Technology criteria, why does Machine B deliver stronger long-term viability?",
                    options = listOf(
                        "Because higher-priced foreign machines never break down",
                        "Appropriate technology aligns with local reliable energy sources, accessible spare parts/mechanics, affordable capital, and local production scale",
                        "Because imported technology violates EAC customs laws",
                        "Because diesel presses require zero quality inspection"
                    ),
                    correctIndex = 1,
                    explanation = "Appropriate technology prevents costly downtime by matching local technical skills, power infrastructure, and capital budgets."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q6",
                    scenario = "A school liquid-soap team mixes chemicals correctly during Process Stage 2, yet skips testing finished liquid pH before bottling 100 one-litre jerrycans—leading three boarding students to complain of burning red hands while washing uniforms.",
                    question = "Which specific Stage-2 / Stage-3 Quality Control check was omitted, and how should it be corrected?",
                    options = listOf(
                        "Check bottle label font color",
                        "Perform pH-strip/litmus testing during mixing to neutralize excess caustic soda cleanly toward pH ~7 before filling sealed bottles",
                        "Dilute finished soap with muddy pond water",
                        "Double the caustic soda concentration next batch"
                    ),
                    correctIndex = 1,
                    explanation = "Testing pH during Process Control catches corrosive alkaline excess before dangerous defective soap reaches buyers."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q7",
                    scenario = "A small carpentry and furniture workshop in Mbale piles resin-soaked wood shavings beside an unguarded circular saw belt while its sole fire bucket stands empty and filled with trash wrappers.",
                    question = "Which THREE OSH workplace safety corrections reduce catastrophic workshop injury and fire risks immediately?",
                    options = listOf(
                        "Lock emergency doors tightly during working hours",
                        "Install fixed blade/belt guards on saws, keep dry sand buckets/serviced fire extinguishers unobstructed, and repurpose clean sawdust/shavings daily (e.g., briquettes)",
                        "Encourage apprentices to saw wearing loose unbuttoned sleeves",
                        "Turn off workshop lighting to save power"
                    ),
                    correctIndex = 1,
                    explanation = "Machine guarding, accessible fire-fighting gear, and prompt sawdust housekeeping protect workers while turning offcuts into briquette value."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "ent_s3_t1",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Writing a Business Plan & Break-Even Analysis",
            competency = "Draft a complete Business Plan and calculate break-even output, startup capital, and projected cash flow.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 3 (Ch. 1–2); Centenary/Stanbic SME Business Plan Templates; Baroque S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Structure of a Bankable Business Plan & Cash-Flow Budget",
                    overview = "A business plan tests feasibility on paper before risking real capital—guiding entrepreneurs and convincing SACCOs, banks, or PDM committees to finance growth.",
                    keyPoints = listOf(
                        "Eight Core Sections: (1) Executive Summary (1-page overview written LAST, placed FIRST); (2) General Business Description (vision, mission, legal form, location); (3) Market/SWOT Plan (target buyers, rivals, 4Ps); (4) Production/Operations Plan (machinery, raw materials, layout); (5) Organization/Management Plan (org chart, salaries); (6) Action Plan; (7) Financial Plan (Startup Capital, Income Statement, Balance Sheet, Monthly Cash-Flow Budget); (8) Risk Mitigation.",
                        "Startup Capital = Fixed Assets Capital (ovens, shelving, deposits) + Pre-operating Expenses (URSB, licenses) + Working Capital buffer (3 months stock, rent, wages before steady cash inflows).",
                        "Monthly Cash-Flow Budget: Opening Cash + Cash Inflows − Cash Outflows = Closing Cash—exposing cash-deficit months BEFORE running broke."
                    ),
                    ugandaContext = "Youths applying for PDM, Uganda Development Bank (UDB), or Youth Livelihood funds must present clear cash-flow projections and SWOT analyses.",
                    workedExample = "Startup Capital Calculation (School Bakery):\n• Oven & trays (Fixed Assets) = UGX 1,200,000\n• Registration & Trading License (Pre-operating) = UGX 150,000\n• 1-month Flour/Sugar/Fuel/Wages (Working Capital) = UGX 650,000\n• Total Startup Capital Required = UGX 2,000,000."
                ),
                SummarySection(
                    heading = "Cost-Volume-Profit: Break-Even Point & Margin of Safety",
                    overview = "Break-even analysis calculates the exact minimum sales volume or revenue required to avoid losses and start generating profit.",
                    keyPoints = listOf(
                        "Fixed Costs (FC): stay constant regardless of units made within capacity (monthly rent, license, full-time manager salary, depreciation). Variable Costs (VC): change directly with output (flour per loaf, packaging per bottle, commission).",
                        "Contribution per Unit = Selling Price (P) − Variable Cost per Unit (VC).",
                        "Break-Even Quantity (BEQ) = Fixed Costs ÷ (P − VC); Break-Even Revenue = BEQ × P (or Fixed Costs ÷ Contribution Margin Ratio).",
                        "Target Profit Output = (Fixed Costs + Target Profit) ÷ (P − VC); Margin of Safety = Expected Sales − Break-Even Sales (cushion before losses begin)."
                    ),
                    ugandaContext = "Before signing a UGX 400,000/month Kampala stall lease, a chapati entrepreneur checks how many daily chapatis cover rent + ingredients.",
                    workedExample = "Complete UCE Break-Even Worked Problem:\n• A Mukono mushroom grower incurs Monthly Fixed Costs = UGX 300,000. Each 1 kg pack sells for P = UGX 8,000 and incurs Variable Cost VC = UGX 5,000.\n• Contribution/pack = 8,000 − 5,000 = UGX 3,000.\n• Break-Even Quantity = 300,000 ÷ 3,000 = 100 packs/month (Break-Even Revenue = 100 × 8,000 = UGX 800,000).\n• Units needed for UGX 450,000 monthly Target Profit = (300,000 + 450,000) ÷ 3,000 = 250 packs."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Executive Summary", "Concise opening snapshot of a Business Plan (written last) summarizing product, market, funding, and returns."),
                KeyTerm("Working Capital", "Startup cash reserved for initial stock, rent, and wages until customer sales sustain daily operations."),
                KeyTerm("Contribution per Unit", "Selling Price minus Variable Cost per unit—the amount each unit adds toward covering Fixed Costs and Profit."),
                KeyTerm("Break-Even Point", "Exact unit sales or revenue where Total Revenue equals Total Cost (Profit = Zero).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s3_t1_q1",
                    scenario = "A youth fruit-drying workshop in Jinja incurs Fixed Costs (rent, manager salary, annual license) of UGX 750,000 per month. Each 200 g pack of dried pineapple sells at UGX 6,000 and incurs Variable Costs (fresh fruit, solar pouches, labels) of UGX 3,500.",
                    question = "How many packs must the workshop sell monthly to Break Even, and how many packs must it sell to reach a UGX 500,000 target profit?",
                    options = listOf(
                        "200 packs break-even; 400 packs target profit",
                        "300 packs break-even; 500 packs for UGX 500,000 target profit",
                        "125 packs break-even; 208 packs target profit",
                        "500 packs break-even; 750 packs target profit"
                    ),
                    correctIndex = 1,
                    explanation = "Contribution/pack = 6,000 − 3,500 = UGX 2,500. BEQ = 750,000 ÷ 2,500 = 300 packs. Target output = (750,000 + 500,000) ÷ 2,500 = 500 packs."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q2",
                    scenario = "Opening a young entrepreneur's 28-page bakery financing proposal, a busy Stanbic/SACCO loan officer wants to verify within ninety seconds what unmet customer problem is solved, capital requested, and projected payback period before reading detailed tables.",
                    question = "Which section placed at the front of the Business Plan delivers that rapid decision-making brief?",
                    options = listOf(
                        "The Supporting Appendices",
                        "The Executive Summary (drafted last once numbers balance, placed first)",
                        "The Weekly Stock Card",
                        "The Kitchen Floor Plan"
                    ),
                    correctIndex = 1,
                    explanation = "Written last after financial tables are verified yet positioned first, the Executive Summary hooks busy financiers rapidly."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q3",
                    scenario = "With UGX 4,000,000 startup savings, a graduate spends all UGX 4,000,000 on bakery ovens, glass counters, and URSB/KCCA registrations on opening week, leaving UGX 0 set aside for wheat flour, yeast, power tokens, or first-month bakers' wages.",
                    question = "Which indispensable component of Startup Capital did he overlook, risking instant shutdown despite brand-new equipment?",
                    options = listOf(
                        "Fixed Assets investment",
                        "Initial Working Capital buffer to sustain operations before steady customer receipts arrive",
                        "Pre-operating registration costs",
                        "Annual shareholder dividends"
                    ),
                    correctIndex = 1,
                    explanation = "Startup Capital must budget Fixed Assets, Pre-operating fees, AND an adequate Working Capital reserve for initial inputs and salaries."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q4",
                    scenario = "Reviewing a Q1 Cash-Flow Budget for a dairy kiosk: January closes with +UGX 450,000 cash. In February, expected inflows total UGX 1,100,000 while supplier restocking, school-term rent, and fridge repairs require UGX 1,850,000 in cash outflows.",
                    question = "What Closing Cash balance appears for February, and how does preparing the forecast help management act ahead of time?",
                    options = listOf(
                        "+UGX 300,000 surplus; requires zero action",
                        "−UGX 300,000 cash deficit; alerts the owner weeks early to chase overdue debtors, defer non-urgent buys, or arrange a short-term SACCO bridge loan",
                        "+UGX 1,550,000 surplus",
                        "Zero cash movement"
                    ),
                    correctIndex = 1,
                    explanation = "Closing Cash = 450,000 + 1,100,000 − 1,850,000 = −UGX 300,000; forecasting spots deficits early enough to stabilize liquidity."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q5",
                    scenario = "While compiling a Business Plan for a Kampala bridal and tailoring studio, the founder maps four observations: (1) highly skilled seamstresses, (2) steep city-centre shop rent, (3) surging demand for weekend traditional Kwanjula gowns, and (4) aggressive nearby discount tailors.",
                    question = "In a SWOT matrix, how are observations (1), (2), (3), and (4) classified accurately?",
                    options = listOf(
                        "All four are external market threats",
                        "(1) Internal Strength, (2) Internal Weakness, (3) External Opportunity, (4) External Threat",
                        "(1) External Opportunity, (2) External Threat, (3) Internal Strength, (4) Internal Weakness",
                        "(1) and (2) are external forces; (3) and (4) are internal"
                    ),
                    correctIndex = 1,
                    explanation = "SWOT separates controllable internal traits (Strengths, Weaknesses) from external environment factors (Opportunities, Threats)."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q6",
                    scenario = "A Mukono poultry feed mixer's Break-Even Sales volume is calculated at 150 sacks per month. In a normal month the firm actually sells 210 sacks at UGX 80,000 per sack.",
                    question = "What is the business's monthly Margin of Safety in both sacks and UGX revenue?",
                    options = listOf(
                        "150 sacks; UGX 12,000,000",
                        "60 sacks (210 − 150); UGX 4,800,000 revenue cushion before losses start",
                        "210 sacks; UGX 16,800,000",
                        "360 sacks; UGX 28,800,000"
                    ),
                    correctIndex = 1,
                    explanation = "Margin of Safety = Actual/Expected Sales − Break-Even Sales = 210 − 150 = 60 sacks (60 × 80,000 = UGX 4,800,000)."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q7",
                    scenario = "During a UCE business-plan review, a club classifies monthly shop rent (UGX 350,000), trading license fee (UGX 120,000/yr), plastic packaging bottles per unit (UGX 300), and honey raw material per jar (UGX 2,200) indiscriminately as 'Fixed Costs'.",
                    question = "How must the club reclassify these costs accurately before running Break-Even calculations?",
                    options = listOf(
                        "Classify packaging and honey as Fixed Costs because prices rarely shift weekly",
                        "Keep rent and license as Fixed Costs (constant regardless of output), and classify bottles + honey as Variable Costs (rising strictly per unit produced)",
                        "Combine all four into Startup Fixed Assets",
                        "Exclude Fixed Costs from Break-Even formulas"
                    ),
                    correctIndex = 1,
                    explanation = "Break-even accuracy depends on separating period Fixed Costs from per-unit Variable Costs that scale directly with output."
                )
            )
        ),
        StudyTopic(
            id = "ent_s3_t2",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Financial Statements: Income Statement & Balance Sheet",
            competency = "Prepare a basic Trading, Profit & Loss Account (Income Statement) and Balance Sheet using the accounting equation.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 3 (Ch. 3–4); Frank Wood Business Accounting adapted for Uganda; MK S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Trading, Profit & Loss Account (Income Statement)",
                    overview = "The Income Statement summarizes revenues, cost of sales, and operating expenses over a financial year to compute Gross Profit and Net Profit.",
                    keyPoints = listOf(
                        "Net Sales (Turnover) = Total Sales − Sales Returns (Returns Inwards).",
                        "Cost of Goods Sold (COGS) = Opening Stock + Net Purchases (Purchases + Carriage Inwards − Purchase Returns) − Closing Stock.",
                        "Gross Profit = Net Sales − Cost of Goods Sold (measures trading margin before overheads).",
                        "Net Profit = Gross Profit + Other Revenues (discount received, rent earned) − Operating Expenses (wages, rent, electricity, transport, depreciation)."
                    ),
                    ugandaContext = "Ugandan businesses attach audited or signed Income Statements when applying for commercial loans or filing URA Income Tax returns.",
                    workedExample = "Complete UCE Income Statement (Year Ended 31 Dec 2025):\n• Sales = 12,500,000; Less Sales Returns = 500,000 → Net Sales = 12,000,000.\n• Opening Stock = 1,500,000; Purchases = 7,000,000; Closing Stock = 1,000,000 → COGS = 1,500,000 + 7,000,000 − 1,000,000 = 7,500,000.\n• Gross Profit = 12,000,000 − 7,500,000 = UGX 4,500,000.\n• Less Expenses (Rent 1,200,000 + Wages 1,800,000 + Utilities 300,000 = 3,300,000) → Net Profit = UGX 1,200,000."
                ),
                SummarySection(
                    heading = "Balance Sheet, Accounting Equation & Working Capital",
                    overview = "The Balance Sheet presents a point-in-time snapshot of financial position verifying Assets = Owner's Capital + Liabilities.",
                    keyPoints = listOf(
                        "Accounting Equation: Assets = Capital + Liabilities (A = C + L); Closing Owner's Equity = Opening Capital + Net Profit − Drawings.",
                        "Asset Classification: Non-Current (Fixed) Assets (land, buildings, delivery vans, sewing machines held >1 yr); Current Assets (Closing Stock, Debtors/Receivables, Prepaid expenses, Bank & Cash).",
                        "Liability Classification: Non-Current Liabilities (long-term bank loan >1 yr); Current Liabilities (Trade Creditors/Payables, bank overdraft, unpaid bills due within 1 yr).",
                        "Working Capital = Current Assets − Current Liabilities; Current Ratio = Current Assets ÷ Current Liabilities (healthy benchmark ~2:1)."
                    ),
                    ugandaContext = "Checking Working Capital stops thriving hardware stores from expanding fixed buildings while running out of cash to restock cement.",
                    workedExample = "Balance Sheet Snapshot Check (As at 31 Dec 2025):\n• Non-Current Assets (Equipment) = 5,000,000.\n• Current Assets: Stock 1,000,000 + Debtors 800,000 + Bank 1,200,000 = 3,000,000.\n• Total Assets = 8,000,000.\n• Current Liabilities (Creditors) = 1,000,000; Long-term Loan = 2,000,000 → Total Liabilities = 3,000,000.\n• Capital = Opening 4,200,000 + Net Profit 1,200,000 − Drawings 400,000 = 5,000,000.\n• Check: Capital (5M) + Liabilities (3M) = 8,000,000 = Total Assets! Working Capital = 3M − 1M = 2,000,000."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Cost of Goods Sold (COGS)", "Opening Stock plus Net Purchases (and Carriage Inwards) minus Closing Stock."),
                KeyTerm("Accounting Equation", "Fundamental identity A = C + L ensuring every Balance Sheet balances Assets against Equity and Liabilities."),
                KeyTerm("Working Capital", "Current Assets minus Current Liabilities, measuring daily liquidity to pay short-term suppliers and wages."),
                KeyTerm("Drawings", "Cash or stock taken out of the business by the owner for personal use, deducted from Owner's Capital.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s3_t2_q1",
                    scenario = "An Entebbe textbook shop records for the year ended 31 December 2025: Gross Sales UGX 24,000,000; Sales Returns UGX 1,000,000; Opening Stock UGX 3,200,000; Purchases UGX 13,500,000; Carriage Inwards UGX 500,000; Purchase Returns UGX 700,000; Closing Stock UGX 2,500,000; Rent & Wages UGX 4,800,000.",
                    question = "Calculate the shop's Net Sales, Cost of Goods Sold (COGS), and final Net Profit accurately.",
                    options = listOf(
                        "Net Sales UGX 23,000,000; COGS UGX 13,500,000; Net Profit UGX 4,700,000",
                        "Net Sales UGX 23,000,000; COGS UGX 14,000,000; Net Profit UGX 4,200,000",
                        "Net Sales UGX 24,000,000; COGS UGX 14,000,000; Net Profit UGX 5,200,000",
                        "Net Sales UGX 23,000,000; COGS UGX 16,500,000; Net Profit UGX 1,700,000"
                    ),
                    correctIndex = 1,
                    explanation = "Net Sales = 24M − 1M = 23M. Net Purchases = 13.5M + 0.5M − 0.7M = 13.3M. COGS = 3.2M + 13.3M − 2.5M = 14.0M. Gross Profit = 23M − 14M = 9.0M. Net Profit = 9.0M − 4.8M = UGX 4,200,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q2",
                    scenario = "On 31 December 2025, a carpentry workshop owns Machinery UGX 6,500,000, Timber Stock UGX 1,800,000, Trade Debtors UGX 900,000, and Cash at Bank UGX 1,800,000. Its obligations include Trade Creditors UGX 1,500,000 and a 3-year Bank Loan of UGX 3,000,000.",
                    question = "Compute the workshop's Owner's Capital (via A = C + L) and Working Capital.",
                    options = listOf(
                        "Capital UGX 11,000,000; Working Capital UGX 4,500,000",
                        "Capital UGX 6,500,000; Working Capital UGX 3,000,000",
                        "Capital UGX 6,500,000; Working Capital UGX 1,500,000",
                        "Capital UGX 8,000,000; Working Capital UGX 3,000,000"
                    ),
                    correctIndex = 1,
                    explanation = "Total Assets = 6.5M + 1.8M + 0.9M + 1.8M = 11.0M. Total Liabilities = 1.5M + 3.0M = 4.5M → Capital = 11.0M − 4.5M = 6,500,000. Current Assets = 4.5M; Working Capital = 4.5M − 1.5M = UGX 3,000,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q3",
                    scenario = "A Kampala tailoring firm began January with Owner's Capital of UGX 5,400,000, generated Net Profit of UGX 2,600,000 during the year, and recorded total Owner Drawings of UGX 900,000 in cash and fabric taken home.",
                    question = "What Closing Owner's Capital must appear on the Balance Sheet as at 31 December?",
                    options = listOf("UGX 8,000,000", "UGX 7,100,000", "UGX 6,300,000", "UGX 4,500,000"),
                    correctIndex = 1,
                    explanation = "Closing Capital = Opening Capital (5,400,000) + Net Profit (2,600,000) − Drawings (900,000) = UGX 7,100,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q4",
                    scenario = "Inspecting a Lira agro-vet's Balance Sheet, a bank credit officer finds Current Assets = UGX 3,200,000 while Current Liabilities due within 30 days (unpaid suppliers + bank overdraft) = UGX 5,600,000, even though the shop owns a UGX 45,000,000 plot.",
                    question = "What acute operational risk does the negative Working Capital (−UGX 2,400,000) and Current Ratio (~0.57:1) warn of?",
                    options = listOf(
                        "Idle bank surplus",
                        "Severe short-term liquidity crunch risking default on imminent supplier bills unless debtors pay promptly or short-term finance is restructured",
                        "Zero fixed asset backing",
                        "Overstated Net Sales"
                    ),
                    correctIndex = 1,
                    explanation = "Negative Working Capital (Current Ratio < 1:1) signals insufficient liquid assets to settle upcoming short-term debts regardless of fixed land wealth."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q5",
                    scenario = "While compiling year-end final accounts for a Gulu grocery store, a student intern records 'Shop Rent Expense UGX 2,400,000' under Non-Current Assets on the Balance Sheet instead of subtracting it in the Profit & Loss section of the Income Statement.",
                    question = "Why is putting Rent Expense on the Balance Sheet an accounting error, and how does it distort Net Profit?",
                    options = listOf(
                        "Balance Sheets record liabilities only",
                        "Rent is a period operating expense consumed during the year; placing it on the Balance Sheet artificially overstates both Total Assets and Net Profit by UGX 2,400,000",
                        "Rent increases Closing Stock valuation",
                        "Expenses belong inside Gross Sales"
                    ),
                    correctIndex = 1,
                    explanation = "Omitting an operating expense from the Income Statement inflates Net Profit while misclassifying a spent cost as an enduring Balance Sheet asset."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q6",
                    scenario = "Two rival hardware shops earn identical Net Profit of UGX 3,000,000 on Net Sales of UGX 20,000,000. Shop A records Current Assets of UGX 8,000,000 and Current Liabilities of UGX 4,000,000; Shop B has Current Assets of UGX 4,200,000 and Current Liabilities of UGX 4,000,000.",
                    question = "Comparing their Current Ratios against the healthy ~2:1 liquidity benchmark, which shop holds safer short-term buffer and why?",
                    options = listOf(
                        "Shop B (1.05:1) is safer because lower ratios earn extra bank interest",
                        "Shop A (2:1 ratio — UGX 2 of current assets per UGX 1 of current liability) comfortably settles bills even if some stock sells slowly",
                        "Both shops face identical solvency risk because Net Profit matches",
                        "Shop A should sell off its bank balance immediately"
                    ),
                    correctIndex = 1,
                    explanation = "Shop A meets the standard 2:1 Current Ratio (8M ÷ 4M), giving ample working capital cushion above Shop B's razor-thin 1.05:1."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q7",
                    scenario = "A dairy processor purchases a UGX 10,000,000 stainless cooling tank expected to last 5 years with zero scrap value, yet forgets to include annual depreciation (UGX 2,000,000/yr) in year-end operating expenses.",
                    question = "Why must depreciation be charged in the Profit & Loss account, and how does omitting it mislead the owner?",
                    options = listOf(
                        "Depreciation adds cash into the bank drawer",
                        "Depreciation allocates asset wear-and-tear cost over its useful life; omitting it exaggerates Net Profit by UGX 2,000,000 and hides replacement needs",
                        "Equipment never loses economic value in Uganda",
                        "Depreciation belongs inside Trade Creditors"
                    ),
                    correctIndex = 1,
                    explanation = "Charging annual depreciation matches fixed-asset wear against annual revenues so Net Profit isn't artificially inflated."
                )
            )
        ),
        StudyTopic(
            id = "ent_s3_t3",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Taxation in Uganda (URA), Insurance & Risk Management",
            competency = "Explain the purpose of taxes in Uganda, compute simple VAT and income tax, and select insurance policies to manage business risks.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 3 (Ch. 5–7); URA Taxation Guide (PAYE, VAT, Presumptive Tax); IRA Insurance Principles",
            summarySections = listOf(
                SummarySection(
                    heading = "Uganda Tax System (URA): PAYE, VAT (18%) & EFRIS Compliance",
                    overview = "Taxes collected by Uganda Revenue Authority (URA) fund public schools, hospitals, roads, hydropower, and security—reducing national reliance on foreign debt.",
                    keyPoints = listOf(
                        "Direct Taxes (burden stays on payer): Corporate Income Tax (30% on company net profits), PAYE (Pay-As-You-Earn graduated tax deducted from employees' salaries above the UGX 235,000/month threshold), Presumptive Tax (simplified turnover tax for small businesses below VAT threshold), Local Service Tax (LST).",
                        "Indirect Taxes (shifted to final buyer): VAT (Value Added Tax at standard 18% — collected at each stage: Output VAT minus Input VAT remitted to URA; basic unprocessed foods/farm tools are zero-rated or exempt), Excise Duty (beer, sodas, fuel, airtime), Customs Duty.",
                        "URA Digital Tools: TIN registration, EFRIS (Electronic Fiscal Receipting and Invoicing Solution) issuing verifiable QR-coded e-receipts, and Digital Tax Stamps (DTS).",
                        "Why Tax Evasion Fails: triggers heavy URA penalties, interest, sealing of premises, and blocks businesses from winning government tenders."
                    ),
                    ugandaContext = "Always check EFRIS QR codes on retail receipts in Kampala supermarkets—confirming your 18% VAT reaches URA for public services.",
                    workedExample = "VAT Calculation (Output VAT − Input VAT):\n• A Kampala trader buys wholesale cooking oil for UGX 1,000,000 (excluding VAT) and pays 18% Input VAT = UGX 180,000.\n• She resells the oil for UGX 1,500,000 (excluding VAT) and charges buyers 18% Output VAT = UGX 270,000.\n• Net VAT payable to URA = Output VAT (270,000) − Input VAT (180,000) = UGX 90,000 (which equals 18% of her UGX 500,000 value added!)."
                ),
                SummarySection(
                    heading = "Risk Management & Core Principles of Insurance",
                    overview = "Fire, burglary, goods-in-transit accidents, and employee injuries can wipe out years of savings unless managed through prevention and licensed insurance.",
                    keyPoints = listOf(
                        "Risk Matrix Strategies: Risk Avoidance (not storing fuel indoors), Risk Reduction (fire extinguishers, CCTV, staff training, backups), Risk Retention (self-funding minor wear), Risk Transfer (buying Insurance policies via IRA-licensed insurers).",
                        "Five Fundamental Insurance Principles: (1) Utmost Good Faith (full honest disclosure of risk facts); (2) Insurable Interest (you can only insure life/property whose loss directly harms you financially); (3) Indemnity (compensation restores exact pre-loss value—never profit from disaster!); (4) Proximate Cause (loss must result directly from an insured peril); (5) Subrogation (once insurer pays full claim, insurer takes over recovery rights against the negligent party).",
                        "Contribution & Average Clause: if under-insured (e.g., insuring UGX 100M building for only UGX 50M), insurer pays only proportional claim!"
                    ),
                    ugandaContext = "Motor Third-Party Insurance is legally compulsory in Uganda, while Workers' Compensation covers factory and construction injuries.",
                    workedExample = "Insurance Indemnity & Average Clause Check:\n• Warehouse worth UGX 40M is insured against fire for only UGX 20M (50% of true value). A fire causes UGX 12M damage.\n• Using Average Clause: Claim Paid = (Sum Insured ÷ True Value) × Actual Loss = (20M ÷ 40M) × 12M = UGX 6,000,000 (Never over-profit or under-insure!)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Output vs Input VAT (18%)", "VAT charged on sales minus VAT paid on business inputs—the net difference is remitted to URA."),
                KeyTerm("EFRIS & TIN", "URA's Electronic Fiscal Receipting system and 10-digit Tax Identification Number ensuring transparent tax records."),
                KeyTerm("Indemnity & Average Clause", "Insurance rule compensating actual loss only—and scaling down payouts proportionally if property was under-insured."),
                KeyTerm("Utmost Good Faith", "Legal duty requiring an insurance applicant to disclose every material hazard truthfully or lose coverage.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s3_t3_q1",
                    scenario = "A VAT-registered Kampala stationery wholesaler buys reams of paper from an industrial mill for UGX 2,400,000 (excluding VAT), paying 18% Input VAT on the purchase invoice, and resells the full batch to secondary schools for UGX 3,100,000 (excluding VAT), issuing EFRIS tax invoices charging 18% Output VAT.",
                    question = "What Output VAT, Input VAT, and Net VAT payable to URA result from this batch?",
                    options = listOf(
                        "Output UGX 432,000; Input UGX 558,000; Net Refund UGX 126,000",
                        "Output UGX 558,000; Input UGX 432,000; Net VAT payable UGX 126,000",
                        "Output UGX 558,000; Input UGX 0; Net VAT payable UGX 558,000",
                        "Output UGX 360,000; Input UGX 270,000; Net VAT payable UGX 90,000"
                    ),
                    correctIndex = 1,
                    explanation = "Output VAT = 18% × 3,100,000 = 558,000; Input VAT = 18% × 2,400,000 = 432,000; Net VAT remitted = 558,000 − 432,000 = UGX 126,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q2",
                    scenario = "A timber workshop in Jinja holds machinery and lumber valued at UGX 80,000,000, yet the owner insures the premises against fire for only UGX 40,000,000 to cut annual premiums. Months later, a localized electrical fire destroys UGX 14,000,000 worth of timber.",
                    question = "Applying the insurance Average Clause and Indemnity principle, how much compensation will the insurer pay?",
                    options = listOf(
                        "UGX 40,000,000",
                        "UGX 14,000,000",
                        "UGX 7,000,000",
                        "UGX 28,000,000"
                    ),
                    correctIndex = 2,
                    explanation = "Claim = (Sum Insured ÷ True Value) × Loss = (40,000,000 ÷ 80,000,000) × 14,000,000 = 1/2 × 14,000,000 = UGX 7,000,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q3",
                    scenario = "When applying for burglary insurance on an electronics shop in Mbarara, the proprietor answers 'No' on the proposal form regarding missing rear window grilles and admits no security guard works overnight. Two months later burglars enter specifically through that unbarred rear window.",
                    question = "Which foundational principle of insurance entitles the underwriter to reject the claim and void the policy?",
                    options = listOf(
                        "Principle of Subrogation",
                        "Breach of Utmost Good Faith (Uberrimae Fidei) by concealing material physical risk facts",
                        "Average Clause under-valuation",
                        "Presumptive tax deduction"
                    ),
                    correctIndex = 1,
                    explanation = "Utmost Good Faith legally requires applicants to disclose all material hazards truthfully so underwriters price risk accurately."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q4",
                    scenario = "Seeing frequent roadside fires at a busy trading centre, an opportunist trader tries to buy fire insurance exclusively on his neighbor's unrelated textile warehouse across the street hoping to collect payout if a fire breaks out next door.",
                    question = "Why will every IRA-licensed Ugandan insurance company decline to issue that policy?",
                    options = listOf(
                        "Textiles cannot legally be insured in Uganda",
                        "Absence of Insurable Interest—policyholders may only insure property or lives where they personally suffer direct financial loss upon damage",
                        "Because EFRIS bans commercial fire policies",
                        "Because VAT excludes cross-street buildings"
                    ),
                    correctIndex = 1,
                    explanation = "Insurable Interest distinguishes legitimate protection from gambling on damage to someone else's asset."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q5",
                    scenario = "A steel fabrication workshop in Mukono equips grinders with safety goggles, insulated boots, ear defenders, and wall-mounted fire extinguishers while simultaneously purchasing a Workers' Compensation policy and Motor Third-Party insurance for its delivery pickup.",
                    question = "Which two complementary risk-management strategies is the workshop combining?",
                    options = listOf(
                        "Tax evasion and under-insurance",
                        "Risk Reduction (PPE and fire safety gear cutting accident probability) paired with Risk Transfer (buying insurance policies)",
                        "Risk hoarding and speculation",
                        "Credit discounting only"
                    ),
                    correctIndex = 1,
                    explanation = "Safety gear prevents frequent workplace harm (Risk Reduction) while insurance shifts catastrophic financial payouts (Risk Transfer)."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q6",
                    scenario = "A profitable registered private bakery company reports UGX 10,000,000 taxable net profit for the year (Corporate Income Tax = 30%), while paying its manager UGX 450,000 monthly (above the UGX 235,000 PAYE threshold) and selling loaves to walk-in shoppers using EFRIS receipts.",
                    question = "Distinguish correctly between the company's Direct taxes and Indirect taxes in this scenario.",
                    options = listOf(
                        "Corporate Tax is indirect while VAT is direct",
                        "Corporate Income Tax (30% = UGX 3,000,000) and PAYE deducted from salary are Direct taxes; VAT collected via EFRIS from customers is an Indirect tax",
                        "Both VAT and Corporate Income Tax are voluntary donations",
                        "Only employees pay taxes while registered companies never owe URA"
                    ),
                    correctIndex = 1,
                    explanation = "Direct taxes fall directly on income/profit earners (Corporate Tax, PAYE), while indirect consumption taxes like VAT are passed to buyers in price."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q7",
                    scenario = "After an insured shop delivery van worth UGX 40M is totaled by a reckless speeding truck driver, the shop's comprehensive insurer pays the shop owner full UGX 40M indemnity immediately. Next week, the shop owner attempts to sue the reckless truck driver privately to collect a second UGX 40M payout.",
                    question = "Which insurance principle bars the shop owner from keeping a second recovery and passes recovery rights to the insurer?",
                    options = listOf(
                        "Utmost Good Faith",
                        "Subrogation (paired with Indemnity—once the insurer pays full compensation, it steps into the insured's shoes to recover from the negligent party)",
                        "Presumptive Tax",
                        "Contribution between siblings"
                    ),
                    correctIndex = 1,
                    explanation = "Subrogation prevents double profiting under Indemnity by transferring legal recovery rights against the wrongdoer to the paying insurer."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "ent_s4_t1",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Human Resource Management, Leadership & Motivation",
            competency = "Recruit, motivate, and appraise employees ethically while fulfilling Uganda's employment rights and NSSF obligations.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 4 (Ch. 1–2); Uganda Employment Act (2006) & NSSF Act; Armstrong HRM",
            summarySections = listOf(
                SummarySection(
                    heading = "Merit Recruitment, Uganda Employment Act & NSSF Obligations",
                    overview = "People are an enterprise's most decisive asset—requiring structured hiring, legal contracts, statutory social security, and continuous development.",
                    keyPoints = listOf(
                        "8-Step Recruitment Pipeline: (1) Job Analysis → (2) Job Description (duties, title, reporting line) & Person Specification (qualifications, traits) → (3) Advertising → (4) Shortlisting → (5) Structured Merit Interviewing & Reference Checks → (6) Written Offer & Employment Contract → (7) Induction/Orientation → (8) Probation & Appraisal.",
                        "Uganda Employment Act (2006) Rights: written contract (within 12 weeks), prohibition of child labor, maximum 48-hour normal weekly hours + rest day, minimum 21 working days paid annual leave after 12 months, 60 working days paid maternity leave (and 4 working days paternity leave), and fair termination notice.",
                        "NSSF Statutory Contribution: employers contribute 10% and deduct 5% from employee gross pay monthly (= 15% total) into the employee's National Social Security Fund retirement account.",
                        "Payroll discipline: pay wages on agreed dates via verifiable bank/mobile records with PAYE and NSSF deductions remitted on time."
                    ),
                    ugandaContext = "Ugandan employers who skip written contracts or NSSF contributions face costly Labour Officer claims and high staff turnover.",
                    workedExample = "Monthly Payroll & NSSF Calculation (UGX):\n• Bakery Supervisor Gross Monthly Salary = UGX 600,000.\n• Employee NSSF deduction (5%) = 5% × 600,000 = UGX 30,000.\n• Employer NSSF top-up (10%) = 10% × 600,000 = UGX 60,000.\n• Total remitted to NSSF = UGX 90,000/month (plus applicable PAYE remitted to URA)."
                ),
                SummarySection(
                    heading = "Motivation, Leadership Styles & Performance Appraisals",
                    overview = "High productivity blends fair monetary rewards with Maslow/Herzberg non-financial motivators, adaptive leadership, and constructive appraisals.",
                    keyPoints = listOf(
                        "Financial vs Non-Financial Motivation: fair timely salaries, performance bonuses, NSSF/health cover vs praise/recognition, safe respectful workspace, delegation, skill training, and career promotion.",
                        "Leadership Styles (Lewin): Autocratic (quick crisis/safety directives, low staff buy-in); Democratic/Participative (consults team—ideal for creative problem solving & ownership); Laissez-faire (minimal supervision—works only with highly self-driven specialists).",
                        "Performance Appraisal: regular review comparing actual output against clear targets to guide coaching, bonuses, or promotions—never personal humiliation.",
                        "Grievance Handling: clear confidential channel, fair hearing for both sides, written warnings before lawful dismissal."
                    ),
                    ugandaContext = "In agro-processing and hospitality SMEs, staff recognized and trained stay loyal far longer than those managed by shouting.",
                    workedExample = "Matching Leadership Style to Situation:\n• Kitchen grease fire breaks out → Autocratic ('Grab extinguisher and evacuate NOW!') — speed saves lives.\n• Designing new Christmas cake flavors → Democratic (invite bakers & cashiers to suggest recipes & prices) — boosts buy-in!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Job Description vs Person Spec", "Job Description defines task duties/reporting lines; Person Specification lists skills, education, and traits needed."),
                KeyTerm("NSSF (10% + 5%)", "Uganda's mandatory retirement savings contribution: 10% paid by employer plus 5% deducted from worker gross salary."),
                KeyTerm("Employment Act Leave Rights", "Statutory protections including 21 working days annual leave and 60 working days paid maternity leave."),
                KeyTerm("Performance Appraisal", "Structured periodic review of employee results against targets to guide coaching, recognition, and growth.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s4_t1_q1",
                    scenario = "A Kampala IT services firm employs an assistant network technician on a written contract at UGX 900,000 gross monthly salary. Before issuing the January payslip, the junior accounts clerk must calculate statutory National Social Security Fund (NSSF) contributions under Ugandan law.",
                    question = "How much is deducted from the technician's gross pay (5%), added by the employer (10%), and remitted to NSSF in total?",
                    options = listOf(
                        "Employee UGX 90,000; Employer UGX 45,000; Total UGX 135,000",
                        "Employee UGX 45,000; Employer UGX 90,000; Total UGX 135,000",
                        "Employee UGX 135,000; Employer UGX 0; Total UGX 135,000",
                        "Employee UGX 45,000; Employer UGX 45,000; Total UGX 90,000"
                    ),
                    correctIndex = 1,
                    explanation = "5% × 900,000 = UGX 45,000 employee deduction; 10% × 900,000 = UGX 90,000 employer top-up; total remitted = UGX 135,000."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q2",
                    scenario = "When three qualified accountants apply for a finance officer vacancy at an Mbale coffee union, the manager skips shortlisting and interviews altogether to appoint his untrained cousin, who soon misfiles supplier invoices and overlooks tax deadlines.",
                    question = "Which recruitment principle was violated, and which HR controls prevent this costly error?",
                    options = listOf(
                        "Over-reliance on annual leave; abolish written contracts",
                        "Nepotism replacing transparent Job Description/Person Specification screening, structured competency interviews, and verified reference checks",
                        "Excessive employee NSSF contributions",
                        "Providing workplace induction"
                    ),
                    correctIndex = 1,
                    explanation = "Merit recruitment guided by clear Person Specifications, objective interviews, and reference checks secures competent staff."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q3",
                    scenario = "After working continuously for eighteen months on a commercial dairy farm in Mbarara, a female quality supervisor delivers a baby and requests maternity leave, only for the farm manager to threaten docking her salary completely while she is away.",
                    question = "Under Uganda's Employment Act (2006), what statutory maternity benefit must the employer honor?",
                    options = listOf(
                        "Private agricultural firms are exempt from maternity protections",
                        "60 working days of fully paid maternity leave alongside job security upon return",
                        "10 unpaid days at the manager's discretion",
                        "Mandatory contract termination after childbirth"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Employment Act mandates 60 working days of paid maternity leave and protects new mothers against unfair dismissal."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q4",
                    scenario = "On his very first morning at a metal fabrication workshop in Jinja, a newly hired young welder is told to start cutting steel rods with a heavy angle grinder without any briefing on guard locks, eye shields, electrical isolators, or fire exits—suffering a lacerated palm within two hours.",
                    question = "Which vital HR onboarding step did the workshop neglect before assigning live machinery?",
                    options = listOf(
                        "Annual performance bonus calculation",
                        "Structured workplace Induction / Orientation covering OSH safety protocols and operational rules",
                        "Quarterly dividend distribution",
                        "Capital gains valuation"
                    ),
                    correctIndex = 1,
                    explanation = "Induction equips new recruits with safety procedures, machine safeguards, and workplace expectations before live work."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q5",
                    scenario = "When service delays hit a busy restaurant in Entebbe, the proprietor routinely yells personal insults at waiters in front of dining customers whenever meals arrive late, prompting three skilled cooks and two servers to resign within three weeks.",
                    question = "Which shift in leadership style and performance management would rebuild morale and lower staff turnover?",
                    options = listOf(
                        "Withhold tips during busy weekend shifts",
                        "Conduct private constructive appraisals, invite kitchen-floor teamwork solutions (Democratic style), and recognize reliable service",
                        "Stop training new recruits completely",
                        "Ban waiters from speaking with chefs during service"
                    ),
                    correctIndex = 1,
                    explanation = "Private developmental feedback, participative team problem-solving, and non-monetary/monetary recognition motivate lasting loyalty."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q6",
                    scenario = "At 11:15 AM inside a textile workshop, oily lint sparks an electrical fire beside three sewing machines, requiring instant evacuation and extinguisher use; later that Friday afternoon, management wants workers' creative ideas for cutting fabric offcut waste.",
                    question = "Which two distinct leadership styles suit the morning emergency and Friday's waste-reduction meeting respectively?",
                    options = listOf(
                        "Laissez-faire during the fire; Autocratic during Friday brainstorming",
                        "Autocratic (decisive immediate command) during the fire emergency; Democratic (participative consultation) for Friday's improvement ideas",
                        "Democratic voting while flames spread; Laissez-faire forever",
                        "Autocratic hostility in both situations"
                    ),
                    correctIndex = 1,
                    explanation = "Crises demand fast autocratic safety directives, while workflow innovation thrives under democratic staff participation."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q7",
                    scenario = "After working uninterruptedly for twelve full months at a Kampala logistics company, a delivery coordinator earns UGX 700,000 monthly and asks HR for paid annual rest leave, plus complains that his coworker regularly gets paid wages three weeks late in unrecorded cash envelopes.",
                    question = "Which two statutory Employment Act and payroll standards must the company uphold?",
                    options = listOf(
                        "Refuse annual leave until year five and continue unrecorded cash envelopes",
                        "Grant at least 21 working days of paid annual leave after 12 months' continuous service, and pay wages reliably on agreed dates via traceable records",
                        "Substitute 4 days paternity leave for all staff annual leave",
                        "Deduct 50% NSSF only in December"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Employment Act provides 21 working days paid annual leave after 12 months and timely, transparent wage payment."
                )
            )
        ),
        StudyTopic(
            id = "ent_s4_t2",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Capital Markets (USE), Digital Commerce & Export Readiness",
            competency = "Explain how shares and bonds work on the Uganda Securities Exchange (USE), leverage digital commerce safely, and prepare SMEs for EAC exports.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 4 (Ch. 3–5); Capital Markets Authority (CMA) Investor Guide; USE & UEPB Export Guides",
            summarySections = listOf(
                SummarySection(
                    heading = "Capital Markets, Shares, Bonds & Uganda Securities Exchange (USE)",
                    overview = "Capital markets mobilize long-term savings from individuals and funds (like NSSF) into productive companies and national infrastructure without crushing short-term loan interest.",
                    keyPoints = listOf(
                        "Key Institutions: Capital Markets Authority (CMA — regulator licensing brokers and protecting investors from fraud); Uganda Securities Exchange (USE — trading platform where companies like Stanbic, MTN Uganda, Airtel Uganda, Bank of Baroda, Quality Chemicals list shares); Bank of Uganda (issues Treasury Bills <1 yr & Treasury Bonds >1 yr).",
                        "Shares (Equities): represent partial ownership; returns come via Dividends (declared out of net profits) and Capital Gains (share price rising above purchase price); shareholders vote at AGMs.",
                        "Bonds (Debt Securities): investor lends money to Government or company for fixed periodic interest (Coupon) and full principal repayment at maturity—lower risk than shares.",
                        "Collective Investment Schemes (Unit Trusts — e.g., UAP/Old Mutual, ICEA, Britam): pool modest savings (even UGX 100,000) under professional fund managers licensed by CMA."
                    ),
                    ugandaContext = "Through SCD accounts and licensed CMA brokers or mobile platforms, ordinary Ugandans can invest in USE shares or Unit Trusts.",
                    workedExample = "Share Yield & Capital Gain Calculation:\n• Investor buys 2,000 MTN Uganda shares at UGX 170 each = UGX 340,000.\n• Company pays UGX 18 dividend per share → Total Dividend = 2,000 × 18 = UGX 36,000.\n• Market price rises to UGX 200 and shares are sold → Capital Gain = 2,000 × (200 − 170) = UGX 60,000!\n• Total Return = 36,000 + 60,000 = UGX 96,000."
                ),
                SummarySection(
                    heading = "Safe Digital Commerce & EAC/AfCFTA Export Readiness",
                    overview = "Mobile money, social commerce, and East African trade corridors allow Ugandan youth enterprises to reach national and regional buyers cleanly.",
                    keyPoints = listOf(
                        "E-Commerce Trust & Cybersecurity: use official business Merchant Codes (never personal SIM balances), clear photos/pricing, trusted delivery tracking, verify real mobile-money balance before releasing goods (guard against fake SMS scams!), and never share PINs or OTPs.",
                        "Export Readiness (UEPB — Uganda Export Promotion Board): consistent supply volumes, UNBS quality/phytosanitary certificates, barcode/EAN labeling, durable transit packaging, and EAC Certificate of Origin (proving local production so goods enter Kenya, Tanzania, Rwanda, DRC at 0% customs duty!).",
                        "Avoiding export rejection: strictly eliminate chemical residues, moisture/aflatoxins, and short weights."
                    ),
                    ugandaContext = "Securing an EAC Certificate of Origin at URA/UNCCI saves Ugandan chili, honey, and dairy exporters 25%+ in border tariffs.",
                    workedExample = "Why EAC Certificate of Origin Matters at Busia Border:\n• Without Certificate of Origin: Kenyan customs may treat packaged sauce as third-country import charging up to 25% duty.\n• With valid EAC Certificate of Origin + UNBS Q-Mark: Enters EAC partner markets at 0% preferential customs tariff!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Capital Markets Authority (CMA)", "Government regulator overseeing the Uganda Securities Exchange, licensed brokers, and Unit Trusts to protect investors."),
                KeyTerm("Shares vs Bonds", "Shares confer part-ownership with variable dividends/capital gains; Bonds are fixed-interest loans repaid at maturity."),
                KeyTerm("Unit Trust (CIS)", "CMA-regulated pooled investment scheme allowing small savers to earn steady returns across treasury securities and shares."),
                KeyTerm("EAC Certificate of Origin", "Official trade document qualifying Ugandan-produced goods for zero customs duty across East African Community states.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s4_t2_q1",
                    scenario = "A secondary-school teacher saves UGX 600,000 and buys 1,200 listed shares on the Uganda Securities Exchange (USE) at UGX 500 each through a licensed CMA broker. At year-end the firm declares a dividend of UGX 45 per share, after which the market price climbs to UGX 590 and she sells all 1,200 shares.",
                    question = "What total gross income (Dividends + Capital Gain) did the teacher earn from this equity investment?",
                    options = listOf(
                        "UGX 54,000",
                        "UGX 108,000",
                        "UGX 162,000",
                        "UGX 708,000"
                    ),
                    correctIndex = 2,
                    explanation = "Dividend = 1,200 × 45 = UGX 54,000. Capital Gain = 1,200 × (590 − 500) = UGX 108,000. Total gain = 54,000 + 108,000 = UGX 162,000."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q2",
                    scenario = "An unsolicited WhatsApp message promises 'Guaranteed 100% profit in 48 hours via VIP Gold Trading—send UGX 250,000 to this unregistered personal mobile number today!' Before sending any savings, a cautious Senior 4 graduate checks Uganda's investment regulators.",
                    question = "Which statutory authority licenses legitimate securities brokers and Collective Investment Schemes to protect Ugandans from Ponzi scams?",
                    options = listOf(
                        "Uganda Registration Services Bureau (URSB)",
                        "Capital Markets Authority (CMA)",
                        "Uganda National Bureau of Standards (UNBS)",
                        "National Environment Management Authority (NEMA)"
                    ),
                    correctIndex = 1,
                    explanation = "Only brokers and Unit Trusts licensed by the Capital Markets Authority (CMA) are legally authorized to solicit public investments."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q3",
                    scenario = "A Kasese cooperative dehydrating sweet-banana slices secures a wholesale buyer in Kigali, Rwanda. Upon arriving at Katuna One-Stop Border Post, customs officials ask for proof that the snacks originate wholly from Uganda before exempting them from the 25% third-country external tariff.",
                    question = "Which specific trade certificate allows the Ugandan processor to export across East African borders at 0% preferential customs duty?",
                    options = listOf(
                        "A school National Identity Card",
                        "An EAC Certificate of Origin accompanied by UNBS quality and phytosanitary clearance",
                        "A domestic Motor Third-Party insurance sticker",
                        "A village LC1 introduction letter"
                    ),
                    correctIndex = 1,
                    explanation = "The EAC Certificate of Origin certifies regional production so qualifying Ugandan goods enter partner states duty-free."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q4",
                    scenario = "A courier arrives at an online electronics shop in Kampala to pick up a UGX 320,000 wireless speaker. Minutes later, the buyer sends a cropped screenshot over WhatsApp showing a fake 'Mobile Money Paid' alert and pushes the clerk to hand over the speaker immediately.",
                    question = "What mandatory digital-commerce verification procedure protects the merchant against screenshot fraud?",
                    options = listOf(
                        "Dispatch goods immediately whenever a WhatsApp image displays a transaction ID",
                        "Check the official business Merchant Code / telco wallet ledger directly for settled funds before releasing inventory—never trusting editable screenshots",
                        "Text the shop's Mobile Money PIN to the courier to verify balances faster",
                        "Accept cashless orders without any telephone or wallet verification"
                    ),
                    correctIndex = 1,
                    explanation = "Fraudsters fabricate payment SMS and screenshots; merchants must confirm actual cleared balance inside their official wallet/merchant portal."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q5",
                    scenario = "A cautious retired nurse wants predictable semi-annual interest payments to cover household utility bills over the next five years without risking sharp drops in stock-market share prices.",
                    question = "Which capital-market instrument matches her low-risk income priority better than ordinary company equities?",
                    options = listOf(
                        "Bank of Uganda Government Treasury Bonds (or CMA-licensed low-risk money-market Unit Trusts)",
                        "Sports accumulator betting slips",
                        "Unlisted speculative cryptocurrency tokens",
                        "Storing banknotes unbanked at home"
                    ),
                    correctIndex = 0,
                    explanation = "Government Treasury Bonds pay fixed semi-annual coupon interest and return full principal at maturity with minimal default risk."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q6",
                    scenario = "A young poultry farmer wants to start investing UGX 100,000 monthly toward buying farm land in three years, yet lacks time or capital to analyze individual company balance sheets on the USE daily.",
                    question = "Which CMA-regulated pooled vehicle lets small savers diversify across Treasury bills, bonds, and equities professionally with modest monthly deposits?",
                    options = listOf(
                        "An unregistered neighborhood Pyramid Club",
                        "A Collective Investment Scheme (Unit Trust) managed by a CMA-licensed fund manager",
                        "Issuing personal corporate debentures to strangers",
                        "Day-trading foreign currencies on social media groups"
                    ),
                    correctIndex = 1,
                    explanation = "Unit Trusts pool modest regular savings into professionally managed, liquid, CMA-regulated portfolios."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q7",
                    scenario = "A honey exporter in Lira packs pure blossom honey in clean jars, yet her first trial shipment to Nairobi is rejected at Busia border because laboratory moisture exceeded limits, jars lacked EAN barcodes, and three crates lacked batch-expiry traceability.",
                    question = "Under UEPB Export Readiness standards, which trio of technical gaps caused the shipment rejection?",
                    options = listOf(
                        "Too many USE shareholders on the board",
                        "Failure to verify product quality/moisture standards, missing retail EAN barcoding, and absent batch-expiry traceability packaging",
                        "Lack of domestic PAYE employee deductions",
                        "Refusal to buy Marine Third-Party boat insurance"
                    ),
                    correctIndex = 1,
                    explanation = "Export success requires strict lab quality compliance, durable retail-ready barcodes, and traceable batch/expiry labeling."
                )
            )
        ),
        StudyTopic(
            id = "ent_s4_t3",
            subjectId = "entrepreneurship",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Social Entrepreneurship, Sustainability & UCE Project Synthesis",
            competency = "Design a sustainable social enterprise or school business project integrating financial viability, community impact, and environmental care.",
            textbookSource = "NCDC Entrepreneurship Education Learner's Book 4 (Ch. 6–8); Social Enterprise & Green Business Guides; UNEB UCE Case Study Manual",
            summarySections = listOf(
                SummarySection(
                    heading = "Social Entrepreneurship, Green Innovation & Triple Bottom Line",
                    overview = "Social enterprises combine commercial revenue models with measurable social and ecological impact—solving Ugandan community challenges sustainably without permanent donor dependence.",
                    keyPoints = listOf(
                        "Social Enterprise vs Pure Charity vs Pure Commercial Firm: charities depend on recurring grants; pure firms maximize private shareholder profit; social enterprises generate earned sales revenue and reinvest surpluses to scale community solutions.",
                        "Triple Bottom Line (3Ps): People (fair wages, youth/women jobs, health/education access), Planet (waste recycling, clean energy, water protection), Profit (covering costs + growth reserves).",
                        "Ugandan Green & Social Examples: Eco-fuel briquettes from agricultural waste (saving Mabira/forest trees), low-cost washable sanitary pads keeping rural girls in school, solar-powered cold storage preventing farmer post-harvest rot, turning plastic bottles into interlocking pavers.",
                        "Measuring Impact: track both financial metrics (Net Profit, Break-even) and impact KPIs (tonnes of plastic recycled, households using clean cookstoves, girls retained in school)."
                    ),
                    ugandaContext = "Ugandan youth social innovators transform Lake Victoria water hyacinth, coffee husks, and urban plastic into clean briquettes, paper, and construction materials.",
                    workedExample = "Triple Bottom Line Plan (Coffee-Husk Briquette Enterprise):\n• Profit: Buy waste coffee husks at UGX 50/kg, press briquettes sold at UGX 800/kg → sustainable net margin.\n• People: Employs 8 local youths & lowers boarding-school cooking fuel budgets by 30%.\n• Planet: Saves ~4 hectares of natural woodland trees annually and stops open husk burning."
                ),
                SummarySection(
                    heading = "Mastering UNEB UCE Entrepreneurship Integrated Scenarios",
                    overview = "UCE Entrepreneurship scenario questions present struggling or growing Ugandan businesses requiring cross-topic diagnosis across Finance, Marketing, HR, Taxes, and Legal compliance.",
                    keyPoints = listOf(
                        "4-Step Case-Study Diagnosis Framework: (1) Identify exact operational/financial symptoms in the scenario; (2) Compute quantitative evidence accurately (Gross/Net Profit, Working Capital, Break-even, VAT, NSSF); (3) Link causes to theory (4Ps, Entity Principle, Quality Control, Merit Hiring); (4) Propose actionable, budgeted Ugandan remedies.",
                        "Common Crisis Patterns in UCE Scenarios: 'High paper sales, zero cash to buy stock' = poor credit control / personal drawings / negative working capital; 'High returns & complaints' = missing quality control / rude staff / expired inputs; 'Heavy fines/closure' = missing URSB/TIN/Trading License/UNBS/NEMA.",
                        "Portfolio & Project Readiness: document project objectives, cashbook, sample product, and reflection cleanly."
                    ),
                    ugandaContext = "Mastering integrated UCE cases equips S4 graduates equally well for UNEB exams and launching real micro-enterprises.",
                    workedExample = "Integrated UCE Turnaround Diagnosis:\n• Symptoms: Juice factory has growing customer returns, URA penalties, and missing store sugar.\n• Fixes: (1) Quality Control + UNBS testing; (2) TIN + EFRIS + monthly VAT filing; (3) Stock Cards + FIFO + separated owner salary."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Social Enterprise", "Self-sustaining commercial venture applying business revenue to solve social or environmental challenges."),
                KeyTerm("Triple Bottom Line (3Ps)", "Evaluating enterprise performance simultaneously on People (social), Planet (ecological), and Profit (financial)."),
                KeyTerm("Credit Control", "Policies vetting credit buyers, setting payment deadlines, and collecting receivables promptly to protect Working Capital."),
                KeyTerm("Turnaround Strategy", "Integrated corrective plan fixing cash-flow, quality, marketing, and legal gaps in a struggling enterprise.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "ent_s4_t3_q1",
                    scenario = "An international NGO distributes free solar lanterns to rural households in Kotido once every three years, then halts operations when donor grants expire, leaving families with unrepairable broken units. Nearby, a youth-founded social enterprise sells affordable pay-as-you-go solar kits via Mobile Money, trains village repair technicians, and reinvests 30% of net profits to light local UPE classrooms.",
                    question = "Why does the youth social enterprise create far more durable community impact than intermittent donor handouts?",
                    options = listOf(
                        "It restricts spare parts exclusively to urban engineers",
                        "It couples a self-sustaining commercial sales and maintenance revenue model with measurable social value—operating reliably after donors leave",
                        "It ignores financial profit and relies solely on charity gifts",
                        "It levies unofficial parish taxes on households"
                    ),
                    correctIndex = 1,
                    explanation = "Social enterprises fund ongoing repairs, technician wages, and community expansion out of earned commercial revenue rather than fragile temporary grants."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q2",
                    scenario = "A Kampala eco-startup employs twenty previously jobless youths on formal contracts with 10% employer NSSF to collect discarded polythene and PET bottles from city channels at UGX 500/kg, cleanly pressing them into interlocking footpath pavers sold to contractors at UGX 35,000/m² for UGX 1.4 million monthly net profit.",
                    question = "How does this venture exemplify the 'Triple Bottom Line' (3Ps) in Entrepreneurship?",
                    options = listOf(
                        "Focusing strictly on short-term Profit while ignoring waste workers",
                        "Balancing People (fair jobs + NSSF), Planet (clearing urban plastic drainage pollution), and Profit (UGX 1.4M sustainable return)",
                        "Applying Place, Price, and Promotion without financial records",
                        "Replacing taxes with voluntary cash donations"
                    ),
                    correctIndex = 1,
                    explanation = "Triple Bottom Line measures enterprise success simultaneously across People (social livelihoods), Planet (ecological recovery), and Profit."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q3",
                    scenario = "An established hardware store in Gulu reports UGX 4,500,000 Net Profit on its year-end Income Statement, yet holds only UGX 120,000 cash in the bank and risks closure because UGX 6,800,000 remains locked in overdue invoices from builders given unlimited four-month informal credit.",
                    question = "Diagnosing the mismatch between high accounting profit and empty cash reserves, what corrective fix must management enforce?",
                    options = listOf(
                        "Offer six-month interest-free credit to attract even more builders",
                        "Enforce strict Credit Control—vetting credit buyers, collecting overdue receivables urgently, demanding 50% upfront deposits, and monitoring weekly cash flow",
                        "Purchase a second delivery lorry on loan immediately",
                        "Omit credit sales from the Income Statement"
                    ),
                    correctIndex = 1,
                    explanation = "Credit sales inflate accounting profit before cash arrives; disciplined credit vetting, deposits, and collections restore Working Capital."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q4",
                    scenario = "During a quarterly audit of a Mbale bottled-water enterprise, management confronts three crises simultaneously: municipal officers seal the gate for operating without a current Trading License or URA TIN, retailers return leaking bottles caused by rushed cap sealing, and social media complaints cite an abrasive front-desk clerk.",
                    question = "Which integrated UCE turnaround package resolves ALL THREE weaknesses coherently?",
                    options = listOf(
                        "Cut bottle prices by 40% while continuing uninspected production",
                        "Regularize legal compliance (Trading License, TIN, UNBS certification), enforce 3-stage bottle-seal Quality Control, and train front staff in LAST Customer Care",
                        "Redesign the bottle label color without checking seal machinery",
                        "Convert the company back into an unregistered sole proprietorship"
                    ),
                    correctIndex = 1,
                    explanation = "Sustainable turnaround tackles legal/regulatory compliance, operational quality assurance, and courteous service recovery together."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q5",
                    scenario = "Preparing their Senior 4 Entrepreneurship UCE project portfolio, Group A writes a glowing narrative essay with invented profit claims, whereas Group B binds dated chick/feed purchase receipts, daily Stock Cards, mortality logs, a Break-Even bird count calculation, and honest lessons from a minor Newcastle disease scare.",
                    question = "Why does Group B's portfolio demonstrate superior competency under UNEB UCE Entrepreneurship assessment standards?",
                    options = listOf(
                        "Because lengthy essays are banned in Ugandan schools",
                        "Evidence-based financial records, quantitative break-even analysis, and candid risk reflection prove real operational accountability",
                        "Because UNEB awards marks solely for reporting zero business challenges",
                        "Because Group B omitted Income Statements"
                    ),
                    correctIndex = 1,
                    explanation = "Verifiable source documents, quantitative calculations, and thoughtful risk reflection prove authentic entrepreneurial competence."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q6",
                    scenario = "A Senior 4 club wants to transform abundant discarded coffee husks around Masaka into smokeless cooking briquettes for boarding schools. Before borrowing UGX 2,000,000 from a local SACCO, members calculate Monthly Fixed Costs = UGX 400,000, Variable Cost per 10 kg sack = UGX 3,000, and Selling Price = UGX 7,000, while planning to register with URSB and plant two trees per tonne sold.",
                    question = "How many 10 kg sacks must the club sell monthly to Break Even, and how does the plan strengthen both solvency and environmental sustainability?",
                    options = listOf(
                        "57 sacks; avoids registration fees by staying informal",
                        "100 sacks break-even (400,000 ÷ [7,000 − 3,000]); lowers SACCO loan default risk via clear unit economics while replacing deforestation charcoal with recycled briquettes",
                        "200 sacks break-even; relies solely on NGO grants",
                        "133 sacks break-even; increases open burning of husks"
                    ),
                    correctIndex = 1,
                    explanation = "Contribution/sack = 7,000 − 3,000 = UGX 4,000; BEQ = 400,000 ÷ 4,000 = 100 sacks, pairing viable cash planning with deforestation savings."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q7",
                    scenario = "A thriving family bakery in Wakiso earns steady revenue, yet the founder frequently takes UGX 300,000 from the cash drawer for personal functions without recording Drawings, pays four full-time bakers cash-in-hand without contracts or NSSF, and ignores an unguarded belt on the dough mixer.",
                    question = "Evaluating Governance, Finance, and HR compliance together, which prioritized action plan protects the bakery from sudden collapse or lawsuits?",
                    options = listOf(
                        "Keep cash drawings secret from accountants while doubling bread prices",
                        "Enforce the Entity Principle via fixed owner salary/Drawings records, issue Employment Act contracts with 10%+5% NSSF, and install mixer machine guards + OSH PPE",
                        "Replace all four bakers weekly before contracts apply",
                        "Stop keeping a Cashbook to reduce paperwork"
                    ),
                    correctIndex = 1,
                    explanation = "Separating owner drawings, honoring statutory worker contracts/NSSF, and securing workshop OSH safety shield the firm from bankruptcy and legal liability."
                )
            )
        )
    )
}
