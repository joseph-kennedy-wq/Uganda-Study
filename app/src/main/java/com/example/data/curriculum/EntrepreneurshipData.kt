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
                    scenario = "Two Senior 1 friends receive UGX 80,000 each from holiday garden work. Musa stakes all UGX 80,000 on an online football accumulator hoping to double it overnight; Grace surveys 30 boarding students, tests raw-material prices, and invests UGX 60,000 making labeled peanut-butter sachets while keeping UGX 20,000 reserve.",
                    question = "Which entrepreneurial trait distinguishes Grace's financial decision from Musa's?",
                    options = listOf(
                        "Reckless speculation",
                        "Calculated risk-taking backed by market research and a safety reserve",
                        "Avoiding customers completely",
                        "Refusing to invest money"
                    ),
                    correctIndex = 1,
                    explanation = "Entrepreneurs gather demand data, estimate costs, and hold contingency reserves rather than leaving outcomes to blind luck."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q2",
                    scenario = "In Kabale, heavy tomato harvests rot unsold every June at UGX 500 per basket because every stall sells raw fresh tomatoes simultaneously.",
                    question = "Which innovative agribusiness solution applies entrepreneurship to turn this surplus problem into steady profit?",
                    options = listOf(
                        "Dumping ripe tomatoes into the swamp",
                        "Processing surplus tomatoes into sun-dried flakes or bottled tomato sauce with extended shelf life",
                        "Stopping tomato growing permanently",
                        "Hiding the tomatoes until they spoil"
                    ),
                    correctIndex = 1,
                    explanation = "Agro-processing converts seasonal gluts into shelf-stable value-added products sold year-round."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q3",
                    scenario = "A school club brainstorms ideas for Parents' Visitation Day. One member suggests buying an expensive UGX 4,000,000 industrial espresso machine; another proposes a UGX 50,000 spiced-tea and mandazi stall near the visitors' shade.",
                    question = "Using the Entrepreneurship Idea Screening Checklist, why is the spiced-tea & mandazi stall better?",
                    options = listOf(
                        "Nobody drinks tea in Uganda",
                        "Affordable startup capital, accessible local ingredients, simple preparation skills, and proven visitor demand",
                        "Espresso machines need no electricity",
                        "Mandazi earns zero profit"
                    ),
                    correctIndex = 1,
                    explanation = "Screening checks customer demand, capital affordability, available inputs, and practical execution capability."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q4",
                    scenario = "An artisan who weaves plain reed mats modifies her design by lining the edges with colorful Kitenge fabric straps so students can roll and carry them neatly onto buses.",
                    question = "Which specific creativity tool from the NCDC curriculum did this artisan apply?",
                    options = listOf("Double-entry bookkeeping", "SCAMPER (Combine & Modify)", "Presumptive taxation", "Indemnity"),
                    correctIndex = 1,
                    explanation = "Combining Kitenge fabric straps and modifying functionality exemplifies the SCAMPER product-improvement method."
                ),
                QuizQuestion(
                    id = "ent_s1_t1_q5",
                    scenario = "During the first week of selling homemade banana crisps at break time, students complain the crisps taste overly salty and get soggy inside unsealed paper twists.",
                    question = "Which entrepreneurial trait enables the student founder to turn this setback into growth?",
                    options = listOf(
                        "Quitting immediately and blaming buyers",
                        "Persistence and openness to feedback—reducing salt and sealing crisps in moisture-proof polythene packs",
                        "Doubling the price of soggy crisps",
                        "Hiding inside the dormitory"
                    ),
                    correctIndex = 1,
                    explanation = "Successful entrepreneurs treat early complaints as free product-improvement feedback and persist systematically."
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
                    scenario = "A dairy kiosk owner in Mbarara withdraws cash straight from the milk-sales till whenever friends visit, hands free milk bottles to relatives without recording them, and complains six weeks later that he has no money left to pay the milk farmer.",
                    question = "Which fundamental financial rule did the kiosk owner violate?",
                    options = listOf(
                        "The Product Life Cycle",
                        "The Business Entity Principle—failing to separate business funds from personal/household withdrawals",
                        "VAT registration threshold",
                        "Indemnity"
                    ),
                    correctIndex = 1,
                    explanation = "Unrecorded personal drawings drain working capital needed to restock goods and pay suppliers."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q2",
                    scenario = "A grain wholesaler in Lira District deliberately places a small magnet underneath his digital weighing scale so farmers selling 100 kg of beans get paid for only 94 kg.",
                    question = "How does this unethical practice hurt both the community and the business long-term?",
                    options = listOf(
                        "It builds permanent farmer loyalty",
                        "It cheats farmers unfairly, risks UNBS/police penalties, and destroys trust once discovered—driving suppliers to rivals",
                        "It qualifies for a SACCO award",
                        "It classifies as manufacturing innovation"
                    ),
                    correctIndex = 1,
                    explanation = "Dishonest weights violate business ethics and law, wrecking reputation and long-term supplier relationships."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q3",
                    scenario = "In Soroti, a bakery buys flour, yeast, and sugar to bake 400 loaves daily, while next door a technician repairs cracked smartphone screens and installs software.",
                    question = "Into which respective business sectors are the bakery and the phone-repair shop classified?",
                    options = listOf(
                        "Both are trading",
                        "Bakery = Manufacturing (value addition); Phone repair = Service business",
                        "Bakery = Mining; Phone repair = Agribusiness",
                        "Both are agribusiness"
                    ),
                    correctIndex = 1,
                    explanation = "Manufacturing converts raw inputs into new physical products (bread), while repair shops sell skilled intangible services."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q4",
                    scenario = "A young tailor in Masaka wants to buy a UGX 600,000 overlock sewing machine without losing her shop land to an aggressive informal money-lender charging 30% monthly interest.",
                    question = "Which safe financial institution should she join to accumulate savings and borrow affordably?",
                    options = listOf(
                        "An unregistered loan shark",
                        "A registered local SACCO or Village Savings and Loan Association (VSLA)",
                        "A sports-betting shop",
                        "Keeping cash buried under a tree"
                    ),
                    correctIndex = 1,
                    explanation = "Registered SACCOs and VSLAs protect member deposits and offer reasonable, transparent loan interest."
                ),
                QuizQuestion(
                    id = "ent_s1_t2_q5",
                    scenario = "A restaurant owner saves UGX 1,500 per crate by pouring dirty burnt cooking oil straight into the roadside drainage channel outside a primary school.",
                    question = "Why is this cost-cutting unethical despite boosting short-term cash?",
                    options = listOf(
                        "Used oil improves drainage",
                        "It clogs public storm drains, pollutes groundwater, and harms community health—violating environmental business ethics",
                        "Only factories must obey waste rules",
                        "It increases customer care"
                    ),
                    correctIndex = 1,
                    explanation = "Ethical businesses never dump hazardous or polluting waste onto shared community infrastructure."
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
                    scenario = "Four Entrepreneurship Club members write holiday targets on the board. Member A writes: 'Become rich soon.' Member B writes: 'Make good soap.' Member C writes: 'Produce and sell 80 one-litre jerrycans of liquid soap at UGX 3,500 each between 1 Dec and 15 Jan to net UGX 100,000 profit.' Member D writes: 'Never work too hard.'",
                    question = "Which member formulated a complete SMART entrepreneurial goal?",
                    options = listOf("Member A", "Member B", "Member C", "Member D"),
                    correctIndex = 2,
                    explanation = "Member C states exact product/quantity (80 jerrycans), price/profit measure (UGX 100,000), realistic scope, and clear dates."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q2",
                    scenario = "During a 3-day school sports gala, Amina buys 100 samosas wholesale at UGX 400 each, buys polythene serviettes for UGX 3,000, pays UGX 5,000 stall cleaning fee, and sells all 100 samosas at UGX 700 each.",
                    question = "What are Amina's Gross Profit and Net Profit respectively?",
                    options = listOf(
                        "Gross Profit UGX 30,000; Net Profit UGX 22,000",
                        "Gross Profit UGX 70,000; Net Profit UGX 40,000",
                        "Gross Profit UGX 27,000; Net Profit UGX 22,000",
                        "Gross Profit UGX 30,000; Net Profit UGX 30,000"
                    ),
                    correctIndex = 0,
                    explanation = "Sales = 100 × 700 = 70,000. COGS = 100 × 400 = 40,000 → Gross Profit = 30,000. Less expenses (3,000 + 5,000 = 8,000) → Net Profit = UGX 22,000."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q3",
                    scenario = "A tuck-shop starts Monday morning with UGX 25,000 cash in the box. During the day it receives UGX 95,000 from bread/milk sales and pays UGX 60,000 cash to the bakery supplier plus UGX 10,000 for electricity tokens.",
                    question = "What closing Cash Balance should appear in the Cashbook Monday evening?",
                    options = listOf("UGX 25,000", "UGX 50,000", "UGX 60,000", "UGX 120,000"),
                    correctIndex = 1,
                    explanation = "Closing Cash = Opening (25,000) + Receipts (95,000) − Payments (60,000 + 10,000) = 120,000 − 70,000 = UGX 50,000."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q4",
                    scenario = "A school canteen treasurer complains that crates of soda keep disappearing each week even though cash receipts look tidy, because nobody counts bottles going into or leaving the store.",
                    question = "Which simple book of record would immediately expose missing inventory?",
                    options = listOf(
                        "A birthday calendar",
                        "A daily Stock Card (Bin Card) recording Opening Stock, Purchases, Sales/Issues, and Closing Balance",
                        "An advertising poster",
                        "A partnership deed"
                    ),
                    correctIndex = 1,
                    explanation = "Comparing physical shelf count against Stock Card balance immediately detects shrinkage, spoilage, or theft."
                ),
                QuizQuestion(
                    id = "ent_s1_t3_q5",
                    scenario = "Three weeks before UCE exams, John spends 3 hours every evening scrolling memes and chatting, postponing Entrepreneurship calculations until midnight before tests.",
                    question = "Which Eisenhower time-management quadrant is John neglecting?",
                    options = listOf(
                        "Quadrant 4 (Trivial distractions)",
                        "Quadrant 2 (Important, Not-Yet-Urgent steady planning & revision)",
                        "Panic cramming only",
                        "Unplanned interruptions"
                    ),
                    correctIndex = 1,
                    explanation = "Disciplined focus on Important–Non-Urgent tasks (Q2: steady revision, preventive maintenance, savings) prevents last-minute crises."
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
                    scenario = "Mr. Okello runs an unregistered hardware shop alone. When a supplier sues over UGX 35 million of unpaid cement, court bailiffs attach not only shop shelves worth UGX 15 million, but also auction Mr. Okello's private family motorcycle and residential plot.",
                    question = "Which legal feature of Mr. Okello's business structure exposed his private family property?",
                    options = listOf(
                        "Perpetual succession",
                        "Unlimited liability of a Sole Proprietorship",
                        "Limited liability protection",
                        "Democratic cooperative voting"
                    ),
                    correctIndex = 1,
                    explanation = "A sole proprietorship has no separate legal personality from its owner, exposing personal assets to settle business debts."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q2",
                    scenario = "Sarah and Brian contribute UGX 4M and UGX 6M to open a veterinary pharmacy together without signing any paper. Six months later, Sarah claims 50% of profits because she works daily, while Brian insists on 60% because he invested more capital.",
                    question = "What legal document should they have drafted before starting to prevent this dispute?",
                    options = listOf(
                        "A Delivery Note",
                        "A signed Partnership Deed specifying capital shares, salaries, profit ratios, and dispute rules",
                        "A UNBS Q-Mark certificate",
                        "A Balance Sheet"
                    ),
                    correctIndex = 1,
                    explanation = "A Partnership Deed sets clear binding rules on profit-sharing, duties, and exit terms; without it, Partnership Act defaults to 50/50 split."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q3",
                    scenario = "A youth cooperative in Mukono successfully bottles organic pineapple-ginger juice and applies to stock shelves in major Kampala supermarkets, which demand proof that the drink is safe and meets national food standards.",
                    question = "Which Ugandan regulatory body must inspect their factory hygiene and award certification?",
                    options = listOf("URSB", "UNBS (Uganda National Bureau of Standards)", "Capital Markets Authority", "UNEB"),
                    correctIndex = 1,
                    explanation = "UNBS tests food/manufactured goods for safety and issues mandatory S-Mark / quality Q-Mark permits."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q4",
                    scenario = "Four graduates wish to register an engineering company where investors' risk stays limited to their paid shares, and the company keeps operating smoothly even if one shareholder relocates abroad or passes away.",
                    question = "Which business form and government registration office satisfy both goals?",
                    options = listOf(
                        "Sole Proprietorship registered at LC1",
                        "Private Limited Company (Ltd) incorporated at URSB (Uganda Registration Services Bureau)",
                        "Unregistered partnership at a SACCO",
                        "Informal roadside kiosk"
                    ),
                    correctIndex = 1,
                    explanation = "Incorporating a Private Limited Company at URSB grants separate legal identity, limited liability, and perpetual succession."
                ),
                QuizQuestion(
                    id = "ent_s2_t1_q5",
                    scenario = "After reserving her bakery name at URSB, Juliet needs two more routine registrations before hanging her signpost and issuing formal invoices legally in Jinja City.",
                    question = "Which two remaining registrations must Juliet obtain?",
                    options = listOf(
                        "A passport and driver's permit",
                        "A URA Tax Identification Number (TIN) and a Jinja City Trading License",
                        "An EAC Certificate of Origin only",
                        "A CMA stockbroker license"
                    ),
                    correctIndex = 1,
                    explanation = "Every formal Ugandan enterprise registers for a URA TIN and pays an annual Trading License to its municipal/city/district authority."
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
                    scenario = "Before investing UGX 1.2 million into an automated popcorn machine near a Wakiso secondary school, Kato spends three afternoons watching student snack spending, tasting rivals' packs, and surveying 40 students on preferred pack prices (UGX 500 vs UGX 1,000).",
                    question = "Which essential entrepreneurial step is Kato performing to reduce risk?",
                    options = listOf(
                        "Auditing a Balance Sheet",
                        "Conducting primary market research (observation and customer survey)",
                        "Filing URA income tax",
                        "Registering a trademark"
                    ),
                    correctIndex = 1,
                    explanation = "Surveying target buyers and observing rivals before spending capital ensures product, pack size, and price fit real demand."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q2",
                    scenario = "A carpenter spends UGX 160,000 on timber, nails, varnish, and workshop labor to build one study desk, and sets a 25% markup above total production cost to determine his selling price.",
                    question = "What pricing strategy is this, and what selling price will he charge?",
                    options = listOf(
                        "Penetration pricing; UGX 185,000",
                        "Cost-plus pricing; UGX 200,000",
                        "Predatory dumping; UGX 120,000",
                        "Psychological pricing; UGX 160,000"
                    ),
                    correctIndex = 1,
                    explanation = "Cost-plus pricing adds a percentage profit margin to unit cost: 160,000 + (25% × 160,000 = 40,000) = UGX 200,000."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q3",
                    scenario = "A student's organic honey brand tastes delicious and is priced fairly, yet sales stall because she sells only inside her remote home compound while busy office buyers shop at town supermarkets and WhatsApp delivery groups.",
                    question = "Which element of the 4Ps Marketing Mix needs immediate adjustment?",
                    options = listOf("Price", "Place (Distribution channels)", "Production raw materials", "Presumptive tax"),
                    correctIndex = 1,
                    explanation = "'Place' ensures goods are stocked conveniently where target customers actually shop and order."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q4",
                    scenario = "An angry wedding guest returns a custom shirt whose button ripped off on delivery morning, shouting loudly at the reception desk in front of waiting buyers.",
                    question = "What is the most effective customer-care response by the tailoring manager?",
                    options = listOf(
                        "Shout back louder to defend workshop honor",
                        "Stay calm, invite the client aside, apologize sincerely, sew the button/fix it within 10 minutes free, and offer polite thanks",
                        "Blame the fabric seller and refuse repairs",
                        "Close the shop and hide"
                    ),
                    correctIndex = 1,
                    explanation = "Calm listening, genuine apology, and rapid resolution protect both the client relationship and watching shoppers' impression."
                ),
                QuizQuestion(
                    id = "ent_s2_t2_q5",
                    scenario = "A small bakery in Hoima launches a new spiced loaf by handing out free bite-sized sample slices outside busy taxi stages alongside flyers showing mobile-order numbers and a launch discount.",
                    question = "Which 'P' of the Marketing Mix do free samples and flyers represent?",
                    options = listOf("Product", "Place", "Promotion", "Profit"),
                    correctIndex = 2,
                    explanation = "Promotion covers advertising, sampling, personal selling, and incentives that inform and persuade buyers to try the product."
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
                    scenario = "During a school Entrepreneurship practical producing bar soap, a learner prepares to dissolve caustic soda (NaOH) pellets in water inside the kitchen wearing open sandals, bare hands, and no eye protection.",
                    question = "Which immediate OSH safety intervention must the group leader enforce before mixing begins?",
                    options = listOf(
                        "Pour boiling water fast while leaning directly over the bucket",
                        "Require heavy rubber gloves, protective eye goggles, apron, closed shoes, and good ventilation before handling corrosive NaOH",
                        "Use bare hands to feel if NaOH dissolved",
                        "Store dissolved NaOH inside drinking-water cups"
                    ),
                    correctIndex = 1,
                    explanation = "Sodium hydroxide reacts exothermically and causes severe skin/eye chemical burns; PPE and ventilation are mandatory."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q2",
                    scenario = "A supermarket manager rejects a delivery of homemade passion-fruit juice from a local startup even though the juice tastes fresh, pointing solely at the plain bottles bearing only a hand-written price sticker.",
                    question = "Which mandatory UNBS labeling details are missing from those bottles?",
                    options = listOf(
                        "The founder's school grades",
                        "Product name, ingredients list, net volume, producer address, batch number, and manufacture/expiry dates",
                        "A QR code to music videos",
                        "The price of glass factories"
                    ),
                    correctIndex = 1,
                    explanation = "UNBS standards require full ingredient disclosure, net quantity, producer traceability, and manufacture/expiry dates."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q3",
                    scenario = "A rural maize mill buys 50 bags of cheap damp maize straight off wet mud floors without testing moisture; two weeks later, stored flour turns bitter and fails food safety checks due to fungal aflatoxins.",
                    question = "Which stage of Quality Control and storage failed at this mill?",
                    options = listOf(
                        "Final advertising promotion",
                        "Input quality inspection (moisture testing) and proper dry pallet storage",
                        "Customer service recovery",
                        "Dividend calculation"
                    ),
                    correctIndex = 1,
                    explanation = "Testing raw grain dryness (<13.5%) upon arrival and storing sacks on dry raised wooden pallets prevents mould and aflatoxins."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q4",
                    scenario = "In a busy school bakery storeroom, assistants keep stacking fresh new flour bags right in front of older flour bags from January, leaving January bags untouched at the back until weevils hatch inside them.",
                    question = "Which inventory management rule would immediately fix this costly waste?",
                    options = listOf(
                        "LIFO (Last-In, First-Out)",
                        "FIFO (First-In, First-Out)—placing older January stock at the front to use before new deliveries",
                        "Throwing away new deliveries",
                        "Never keeping stock cards"
                    ),
                    correctIndex = 1,
                    explanation = "FIFO guarantees older perishable stock is baked first before freshness expires."
                ),
                QuizQuestion(
                    id = "ent_s2_t3_q5",
                    scenario = "An agro-processor in Masindi must choose between a UGX 25 million imported machine needing rare foreign spare parts and 3-phase power (which her village lacks) versus a UGX 2.8 million locally fabricated solar/diesel press serviced by town welders.",
                    question = "Which principle guides selecting the locally fabricated press?",
                    options = listOf(
                        "Always buy the costliest machine",
                        "Appropriate technology matching local energy availability, repair skills, capital budget, and production scale",
                        "Avoiding machinery forever",
                        "Ignoring maintenance costs"
                    ),
                    correctIndex = 1,
                    explanation = "Appropriate technology fits local infrastructure, repairability, and realistic startup capital."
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
                    scenario = "A youth fruit-drying workshop in Jinja pays Fixed Costs (workshop rent, manager salary, license) of UGX 600,000 per month. Each dried-pineapple pack sells at UGX 5,000 and costs UGX 3,000 in pineapples, solar bags, and labels.",
                    question = "How many packs must they sell monthly to break even, and how many packs are needed to earn a UGX 400,000 profit?",
                    options = listOf(
                        "200 packs break-even; 300 packs for target profit",
                        "300 packs break-even; 500 packs for UGX 400,000 target profit",
                        "120 packs break-even; 200 packs for target profit",
                        "600 packs break-even; 1,000 packs for target profit"
                    ),
                    correctIndex = 1,
                    explanation = "Contribution/pack = 5,000 − 3,000 = 2,000. BEQ = 600,000 ÷ 2,000 = 300 packs. Target output = (600,000 + 400,000) ÷ 2,000 = 500 packs."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q2",
                    scenario = "A bank credit officer opens a young entrepreneur's 25-page business plan and wants to decide within two minutes whether the project merits full reading: she checks what problem is solved, capital requested, and expected payback.",
                    question = "Which section placed at the front of the business plan gives the banker this rapid overview?",
                    options = listOf("The Appendix", "The Executive Summary", "The Daily Stock Card", "The Factory Floor Layout"),
                    correctIndex = 1,
                    explanation = "Although written last after figures are finalized, the Executive Summary opens the plan to win busy investors' attention."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q3",
                    scenario = "An entrepreneur has UGX 3,000,000 cash. He spends all UGX 3,000,000 on machines, shop renovations, and URSB registration on Day 1, leaving UGX 0 for raw flour, power tokens, or first-month salaries.",
                    question = "Which critical component of Startup Capital did he dangerously omit?",
                    options = listOf(
                        "Fixed Assets",
                        "Initial Working Capital buffer",
                        "Pre-operating costs",
                        "Shareholder dividends"
                    ),
                    correctIndex = 1,
                    explanation = "Without initial Working Capital for raw inputs, utilities, and early wages, shiny machines sit idle and fail."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q4",
                    scenario = "Looking at a Cash-Flow Budget for January–March: January Closing Cash is +UGX 400,000; February receipts are UGX 900,000 while supplier/rent payments jump to UGX 1,500,000.",
                    question = "What Closing Cash balance appears for February, and what planning advantage did the cash-flow forecast provide?",
                    options = listOf(
                        "+UGX 200,000 surplus",
                        "−UGX 200,000 deficit—warning the owner weeks ahead to arrange an overdraft, delay non-urgent buys, or chase credit debtors",
                        "+UGX 1,300,000 surplus",
                        "Zero cash change"
                    ),
                    correctIndex = 1,
                    explanation = "Opening (400,000) + Inflows (900,000) − Outflows (1,500,000) = −UGX 200,000; forecasting alerts management before cash runs out."
                ),
                QuizQuestion(
                    id = "ent_s3_t1_q5",
                    scenario = "When preparing a business plan for a Kampala bridal salon, the owner conducts a SWOT analysis: notes skilled stylists (S), high rent on Kampala Road (W), growing weekend wedding market (O), and fierce nearby competition (T).",
                    question = "Where inside a SWOT table does 'growing weekend wedding market' belong, and why?",
                    options = listOf(
                        "Strength (internal)",
                        "Opportunity (positive external market trend the salon can capture)",
                        "Weakness (internal)",
                        "Threat (external hazard)"
                    ),
                    correctIndex = 1,
                    explanation = "Strengths and Weaknesses are internal to the firm; Opportunities and Threats are external market forces."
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
                    scenario = "A bookshop in Entebbe reports for 2025: Sales UGX 20,000,000; Opening Stock UGX 3,000,000; Purchases UGX 11,500,000; Purchase Returns UGX 500,000; Closing Stock UGX 2,000,000; Rent & Wages UGX 4,500,000.",
                    question = "What are the bookshop's Cost of Goods Sold (COGS) and Net Profit?",
                    options = listOf(
                        "COGS UGX 14,000,000; Net Profit UGX 1,500,000",
                        "COGS UGX 12,000,000; Net Profit UGX 3,500,000",
                        "COGS UGX 12,500,000; Net Profit UGX 3,000,000",
                        "COGS UGX 8,000,000; Net Profit UGX 7,500,000"
                    ),
                    correctIndex = 1,
                    explanation = "Net Purchases = 11,500,000 − 500,000 = 11,000,000. COGS = 3,000,000 + 11,000,000 − 2,000,000 = 12,000,000. Gross Profit = 20M − 12M = 8,000,000. Net Profit = 8,000,000 − 4,500,000 = UGX 3,500,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q2",
                    scenario = "On 31 December, a carpentry workshop owns Machinery UGX 6,000,000, Timber Stock UGX 1,500,000, Debtors UGX 900,000, and Cash at Bank UGX 1,600,000. It owes Trade Creditors UGX 1,200,000 and a 3-year Bank Loan UGX 2,800,000.",
                    question = "What are the workshop's Owner's Capital and Working Capital?",
                    options = listOf(
                        "Capital UGX 10,000,000; Working Capital UGX 4,000,000",
                        "Capital UGX 6,000,000; Working Capital UGX 2,800,000",
                        "Capital UGX 6,000,000; Working Capital UGX 1,200,000",
                        "Capital UGX 4,000,000; Working Capital UGX 2,800,000"
                    ),
                    correctIndex = 1,
                    explanation = "Total Assets = 6M + 1.5M + 0.9M + 1.6M = 10,000,000. Liabilities = 1.2M + 2.8M = 4,000,000 → Capital = 10M − 4M = 6,000,000. Current Assets = 1.5M + 0.9M + 1.6M = 4,000,000; Working Capital = 4,000,000 − 1,200,000 = UGX 2,800,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q3",
                    scenario = "A boutique started the year with Capital UGX 5,000,000, earned Net Profit UGX 2,200,000 during the year, and the owner withdrew UGX 700,000 cash for personal family school fees.",
                    question = "What is the Closing Owner's Capital shown on the year-end Balance Sheet?",
                    options = listOf("UGX 7,200,000", "UGX 6,500,000", "UGX 5,700,000", "UGX 4,300,000"),
                    correctIndex = 1,
                    explanation = "Closing Capital = Opening Capital (5,000,000) + Net Profit (2,200,000) − Drawings (700,000) = UGX 6,500,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q4",
                    scenario = "A wholesaler notices on her Balance Sheet that Current Assets total UGX 3,000,000 while Current Liabilities (unpaid suppliers and bank overdraft due next week) total UGX 5,500,000, even though she owns a UGX 40M building.",
                    question = "What immediate danger does her negative Working Capital (−UGX 2,500,000) reveal?",
                    options = listOf(
                        "Excess idle bank cash",
                        "Severe short-term liquidity crisis—risk of defaulting on imminent supplier bills unless debtors are collected or short-term finance restructured",
                        "Zero fixed assets",
                        "Too little rent revenue"
                    ),
                    correctIndex = 1,
                    explanation = "Negative working capital means short-term obligations exceed liquid current assets, risking operational paralysis despite owning fixed property."
                ),
                QuizQuestion(
                    id = "ent_s3_t2_q5",
                    scenario = "While preparing final accounts for a grocery store, a student trainee mistakenly puts 'Rent Expense UGX 2,400,000' under Fixed Assets on the Balance Sheet instead of the Income Statement.",
                    question = "Why must Rent Expense go into the Profit & Loss section of the Income Statement instead?",
                    options = listOf(
                        "Rent is an ongoing operating period expense consumed during the year, not a long-term resource owned",
                        "Balance Sheets never record money",
                        "Expenses increase Gross Profit",
                        "Landlords forbid Income Statements"
                    ),
                    correctIndex = 0,
                    explanation = "Expenses consumed during the accounting period reduce Net Profit in the Income Statement rather than sitting as Balance Sheet assets."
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
                    scenario = "A VAT-registered stationery wholesaler in Kampala buys reams of paper from a mill for UGX 2,000,000 (excluding VAT) paying 18% Input VAT, and sells them to schools for UGX 2,500,000 (excluding VAT) charging 18% Output VAT.",
                    question = "How much net VAT must the wholesaler remit to URA for this batch?",
                    options = listOf("UGX 450,000", "UGX 360,000", "UGX 90,000", "UGX 500,000"),
                    correctIndex = 2,
                    explanation = "Output VAT = 18% × 2,500,000 = 450,000. Input VAT = 18% × 2,000,000 = 360,000. Net VAT remitted = 450,000 − 360,000 = UGX 90,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q2",
                    scenario = "A timber dealer owns a workshop worth UGX 60,000,000 but insures it against fire for only UGX 30,000,000 to pay lower annual premiums. A small electrical fire damages UGX 10,000,000 worth of timber.",
                    question = "Applying the insurance Average Clause, how much will the insurer compensate?",
                    options = listOf("UGX 30,000,000", "UGX 10,000,000", "UGX 5,000,000", "UGX 60,000,000"),
                    correctIndex = 2,
                    explanation = "Because the shop was insured for half its value (30M / 60M = 1/2), Average Clause limits payout to 1/2 × 10,000,000 = UGX 5,000,000."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q3",
                    scenario = "When applying for burglary insurance on his electronics shop, Kato deliberately hides the fact that the back window has broken bars and no night guard. After thieves enter through that unbarred window, the insurer rejects the claim.",
                    question = "Which foundational principle of insurance gives the company legal grounds to void the policy?",
                    options = listOf(
                        "Subrogation",
                        "Breach of Utmost Good Faith (Uberrimae Fidei) by concealing material risk facts",
                        "Presumptive tax evasion",
                        "Proximate profit"
                    ),
                    correctIndex = 1,
                    explanation = "Applicants must truthfully disclose all material facts affecting risk; concealing known security defects invalidates coverage."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q4",
                    scenario = "A pharmacy owner buys comprehensive fire insurance ONLY on his neighbor's unrelated supermarket across the street hoping to collect payout if the neighbor's shop ever burns.",
                    question = "Why will no licensed Ugandan insurer allow this policy?",
                    options = listOf(
                        "Supermarkets cannot burn",
                        "Lack of Insurable Interest—you can only insure assets where you directly suffer financial loss if damaged",
                        "Because VAT is 18%",
                        "Because EFRIS forbids it"
                    ),
                    correctIndex = 1,
                    explanation = "Insurable Interest prevents gambling on another person's misfortune by requiring a direct legal/financial stake."
                ),
                QuizQuestion(
                    id = "ent_s3_t3_q5",
                    scenario = "An employer in Jinja runs a metal fabrication plant where workers regularly operate angle grinders. Besides buying Workers' Compensation insurance, he supplies safety goggles, ear defenders, insulated boots, and fire extinguishers.",
                    question = "Which two complementary risk-management strategies is the employer combining?",
                    options = listOf(
                        "Risk ignorance and tax evasion",
                        "Risk Reduction (PPE/fire gear lowering accident frequency) and Risk Transfer (Workers' Compensation insurance)",
                        "Risk hoarding and gambling",
                        "Credit control only"
                    ),
                    correctIndex = 1,
                    explanation = "Physical safety controls reduce injury occurrence while insurance transfers catastrophic financial liability."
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
                    scenario = "A Kampala IT firm employs an assistant technician earning UGX 800,000 gross salary per month. The HR intern must calculate statutory National Social Security Fund (NSSF) contributions for this month.",
                    question = "How much is deducted from the technician (5%) and contributed additionally by the employer (10%)?",
                    options = listOf(
                        "Employee UGX 80,000; Employer UGX 40,000",
                        "Employee UGX 40,000; Employer UGX 80,000 (Total UGX 120,000 remitted)",
                        "Employee UGX 120,000; Employer UGX 0",
                        "Employee UGX 20,000; Employer UGX 20,000"
                    ),
                    correctIndex = 1,
                    explanation = "5% × 800,000 = UGX 40,000 employee deduction; 10% × 800,000 = UGX 80,000 employer contribution → Total UGX 120,000."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q2",
                    scenario = "Three candidates apply for an accountant post at an Mbale coffee union. The manager skips interviews and hires his untrained brother-in-law, who soon fails to reconcile bank statements and loses supplier receipts.",
                    question = "Which hiring failure damaged the cooperative, and which HR steps prevent it?",
                    options = listOf(
                        "Excess induction; abolish contracts",
                        "Nepotism replacing merit-based Job Description screening, structured interviewing, and reference checks",
                        "Too many NSSF payments",
                        "Democratic brainstorming"
                    ),
                    correctIndex = 1,
                    explanation = "Transparent recruitment based on clear Person Specifications and merit interviews prevents costly incompetence."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q3",
                    scenario = "After working continuously for 18 months at a commercial poultry farm, a female supervisor gives birth and requests maternity leave, while her supervisor threatens to stop her pay completely.",
                    question = "Under Uganda's Employment Act (2006), what is her statutory maternity right?",
                    options = listOf(
                        "No leave exists in private farms",
                        "60 working days of paid maternity leave (with job protection)",
                        "3 days unpaid leave only",
                        "Automatic dismissal"
                    ),
                    correctIndex = 1,
                    explanation = "Uganda's Employment Act guarantees female employees 60 working days of fully paid maternity leave and protection from dismissal."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q4",
                    scenario = "On a new welder's very first morning at a metal workshop, the owner hands him an angle grinder without explaining guard locks, safety switches, or emergency exits, resulting in a cut hand within two hours.",
                    question = "Which crucial HR onboarding step did the workshop neglect?",
                    options = listOf("Annual appraisal", "Structured workplace Induction / Orientation", "NSSF retirement payout", "Dividend declaration"),
                    correctIndex = 1,
                    explanation = "Proper induction trains new hires on equipment safety, emergency rules, and daily workflows before starting live work."
                ),
                QuizQuestion(
                    id = "ent_s4_t1_q5",
                    scenario = "At a restaurant experiencing rude waiters and slow orders, the owner starts shouting insults at staff in front of dining guests whenever a plate arrives late, causing three good cooks to quit that month.",
                    question = "Which leadership and motivation adjustments would better retain staff and improve service?",
                    options = listOf(
                        "Shout louder during dinner rush",
                        "Hold private constructive coaching/appraisals, consult staff on kitchen bottlenecks (Democratic style), and reward punctual teamwork",
                        "Withhold salaries completely",
                        "Ban communication between cooks and waiters"
                    ),
                    correctIndex = 1,
                    explanation = "Respectful private feedback, participative problem solving, and positive recognition build morale and retention."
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
                    scenario = "A young teacher saves UGX 500,000 and buys 1,000 listed shares on the Uganda Securities Exchange at UGX 500 each. At year-end the company pays a UGX 40 dividend per share, and its share price climbs to UGX 580.",
                    question = "What total income (Dividend + Capital Gain) has the teacher generated if she sells at UGX 580?",
                    options = listOf("UGX 40,000", "UGX 80,000", "UGX 120,000", "UGX 580,000"),
                    correctIndex = 2,
                    explanation = "Dividend = 1,000 × 40 = 40,000. Capital Gain = 1,000 × (580 − 500) = 80,000. Total return = 40,000 + 80,000 = UGX 120,000."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q2",
                    scenario = "A social-media message promises 'Double your cash in 48 hours via Forex Crypto Club—send UGX 200,000 to an unverified personal phone number!' Before parting with savings, a careful S4 graduate checks official regulators.",
                    question = "Which Ugandan agency must license legitimate investment schemes and brokers to protect investors from Ponzi scams?",
                    options = listOf("URSB", "Capital Markets Authority (CMA)", "UNBS", "NEMA"),
                    correctIndex = 1,
                    explanation = "Always verify any collective investment scheme or broker is licensed by the Capital Markets Authority (CMA)."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q3",
                    scenario = "A Ugandan processor of dried mango slices wins a buyer in Kigali, Rwanda. At Katuna One-Stop Border Post, customs officers ask for proof that the mangoes were grown and processed inside an EAC partner state before waiving 25% import duty.",
                    question = "Which export document must the Ugandan processor present?",
                    options = listOf(
                        "A school ID card",
                        "An EAC Certificate of Origin (plus UNBS/phytosanitary quality certificates)",
                        "A motor third-party sticker",
                        "A partnership deed"
                    ),
                    correctIndex = 1,
                    explanation = "An EAC Certificate of Origin qualifies locally produced goods for 0% customs duty within the East African Community."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q4",
                    scenario = "A boda-boda rider arrives to pick up a UGX 250,000 phone order from an online shop, and the buyer sends a cropped WhatsApp screenshot claiming Mobile Money was paid, urging immediate dispatch.",
                    question = "What safe digital-commerce verification procedure protects the merchant from fraud?",
                    options = listOf(
                        "Trust screenshots immediately and hand over the phone",
                        "Log directly into the official Mobile Money merchant account / check real telco balance confirmation before releasing goods—never rely on editable screenshots",
                        "Share the shop's Mobile Money PIN with the rider",
                        "Delete the merchant code"
                    ),
                    correctIndex = 1,
                    explanation = "Fake payment SMS and edited screenshots are common scams; merchants must confirm actual account balance updates first."
                ),
                QuizQuestion(
                    id = "ent_s4_t2_q5",
                    scenario = "A conservative retired nurse wants steady, predictable interest every six months to support living expenses without risking sudden drops in stock-market prices.",
                    question = "Which capital-market instrument suits her low-risk need better than ordinary equities?",
                    options = listOf(
                        "Government Treasury Bonds issued via Bank of Uganda (or low-risk money-market Unit Trusts)",
                        "Unregulated betting slips",
                        "Speculative startup shares only",
                        "Idle cash under a mattress"
                    ),
                    correctIndex = 0,
                    explanation = "Treasury Bonds pay predictable fixed semi-annual coupon interest and return principal at maturity with sovereign backing."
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
                    scenario = "An NGO gives free solar lanterns to a village once every three years, then stops when donor funding ends; meanwhile, a local youth social enterprise sells affordable PAYG (pay-as-you-go) solar kits via mobile money, trains village technicians, and uses profits to subsidize school lighting.",
                    question = "Why is the youth social enterprise more sustainable than one-off charity handouts?",
                    options = listOf(
                        "It bans local technicians",
                        "It earns commercial sales revenue to fund operations, repairs, and ongoing social impact even without external grants",
                        "It ignores People and Planet",
                        "It charges illegal taxes"
                    ),
                    correctIndex = 1,
                    explanation = "Social enterprises stay self-reliant by pairing a viable revenue model with measurable community impact."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q2",
                    scenario = "A recycling startup in Kampala buys discarded polythene and plastic bottles from urban waste pickers at UGX 500/kg, melts them cleanly into durable footpath pavers sold to builders at UGX 35,000/m², paying staff NSSF and making UGX 1.2M monthly profit.",
                    question = "How does this startup demonstrate the 'Triple Bottom Line'?",
                    options = listOf(
                        "Profit only, harming neighbors",
                        "People (fair jobs + NSSF), Planet (clearing plastic drainage waste), and Profit (UGX 1.2M sustainable earnings)",
                        "Place, Price, Promotion",
                        "Tax evasion and under-insurance"
                    ),
                    correctIndex = 1,
                    explanation = "Triple Bottom Line balances social livelihoods (People), ecological restoration (Planet), and financial viability (Profit)."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q3",
                    scenario = "An established hardware business in Gulu shows UGX 4,000,000 Net Profit on its Income Statement, yet has only UGX 150,000 cash in the bank and cannot pay its cement supplier because UGX 6,500,000 sits unpaid with credit customers for over 4 months.",
                    question = "Which immediate financial fix resolves the hardware store's cash squeeze?",
                    options = listOf(
                        "Giving even longer interest-free credit",
                        "Enforcing strict credit control—collecting overdue debtors, requiring partial upfront deposits, and monitoring cash flow",
                        "Buying an expensive new delivery car on cash",
                        "Deleting the Income Statement"
                    ),
                    correctIndex = 1,
                    explanation = "Overdue credit sales show up as paper profit without cash; disciplined credit collection frees trapped Working Capital."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q4",
                    scenario = "At a quarterly review, a bottled-water business faces three crises at once: municipal inspectors fine it for operating without a trading license, bottles leak due to rushed sealing, and customers complain the receptionist is rude.",
                    question = "Which integrated UCE turnaround package addresses all three problems directly?",
                    options = listOf(
                        "Lowering prices and ignoring inspectors",
                        "Obtain municipal Trading License/TIN/UNBS Q-Mark, enforce 3-stage bottle-seal Quality Control, and train staff in LAST Customer Care",
                        "Change the logo color only",
                        "Switch to unlimited liability"
                    ),
                    correctIndex = 1,
                    explanation = "A complete turnaround tackles legal/regulatory compliance, production quality checks, and customer-care training together."
                ),
                QuizQuestion(
                    id = "ent_s4_t3_q5",
                    scenario = "Senior 4 Entrepreneurship students submit their end-of-term poultry project report. One group records every chick cost, feed receipt, mortality rate, break-even bird count, and final UGX net profit alongside lessons learned.",
                    question = "Why does documenting exact receipts, break-even figures, and reflection matter most in UCE Entrepreneurship assessment?",
                    options = listOf(
                        "Because handwriting style replaces arithmetic",
                        "It proves authentic financial literacy, accountability, and practical problem-solving ability under real market constraints",
                        "Because profits must always exceed UGX 10 million",
                        "To avoid paying workers"
                    ),
                    correctIndex = 1,
                    explanation = "Accurate evidence-based tracking and reflection demonstrate genuine competency in planning and managing a venture."
                )
            )
        )
    )
}
