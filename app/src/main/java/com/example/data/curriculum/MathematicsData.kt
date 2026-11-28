package com.example.data.curriculum

object MathematicsData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "math_s1_t1",
            subjectId = "math",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Number Bases, Integers & Factors (LCM / HCF)",
            competency = "Convert numbers across bases, perform arithmetic in non-denary bases, and apply prime factorization, HCF, and LCM to solve scheduling and sharing scenarios.",
            textbookSource = "NCDC Mathematics Learner's Book S1 (Ch. 1–3) • Fountain Secondary Mathematics S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Number Bases: Place Values, Conversions & Base Arithmetic",
                    overview = "A number base determines how many units form the next place value. Denary uses powers of 10, Binary (computers/logic gates) uses powers of 2, Quinary uses powers of 5, and Octal uses powers of 8.",
                    keyPoints = listOf(
                        "Place values in Base b (from right to left): b⁰ (=1), b¹, b², b³, ... Every digit used in Base b MUST be strictly less than b (e.g., Base 8 only uses digits 0–7).",
                        "Base b -> Base 10 (Expansion method): Multiply each digit by its place value and sum: 1101₂ = 1×2³ + 1×2² + 0×2¹ + 1×2⁰ = 8 + 4 + 0 + 1 = 13₁₀.",
                        "Base 10 -> Base b (Repeated division): Divide the denary number repeatedly by b, recording remainders at each step, then read remainders from BOTTOM to TOP.",
                        "Addition/Subtraction in Base b: When a column sum reaches or exceeds b, divide by b—write the remainder and carry the quotient to the next column (e.g., in Base 5, 3 + 4 = 7 = 1×5 + 2 -> write 2, carry 1)."
                    ),
                    workedExample = "Convert 43₅ to Base 2:\nStep 1 (Base 5 -> Base 10): 4×5¹ + 3×5⁰ = 20 + 3 = 23₁₀.\nStep 2 (23₁₀ -> Base 2): 23÷2 = 11 rem 1; 11÷2 = 5 rem 1; 5÷2 = 2 rem 1; 2÷2 = 1 rem 0; 1÷2 = 0 rem 1.\nReading bottom-up: 10111₂.",
                    ugandaContext = "Digital Uganda—from mobile money PIN encryption and QR codes on URA receipts to computer memory—operates internally on Base 2 (binary) and Base 16."
                ),
                SummarySection(
                    heading = "Integers, Prime Factorization, HCF & LCM",
                    overview = "Every composite integer decomposes uniquely into prime factors (Fundamental Theorem of Arithmetic), which unlocks HCF (largest equal partition) and LCM (simultaneous recurrence).",
                    keyPoints = listOf(
                        "Integer sign rules: Adding a negative moves left on the number line; subtracting a negative adds: a - (-b) = a + b. Multiplication/Division: same signs give positive (+), opposite signs give negative (-).",
                        "HCF (Highest Common Factor): Write each number in index form (e.g., 72 = 2³ × 3², 108 = 2² × 3³); multiply ONLY shared prime bases using the LOWEST power -> HCF = 2² × 3² = 36.",
                        "LCM (Lowest Common Multiple): Multiply ALL prime bases appearing in any number using the HIGHEST power -> LCM(72, 108) = 2³ × 3³ = 216.",
                        "Key Identity for any two numbers a and b: HCF(a, b) × LCM(a, b) = a × b."
                    ),
                    workedExample = "A farmer has 60 kg of beans and 84 kg of maize to pack into equal bags of maximum possible weight without mixing:\n60 = 2² × 3 × 5; 84 = 2² × 3 × 7.\nHCF = 2² × 3 = 12 kg per bag (5 bags beans + 7 bags maize = 12 bags total).",
                    ugandaContext = "Transport sacco dispatchers in Kampala and school timetable planners use LCM to synchronize bus departures and lesson bells, and HCF to divide land plots or relief food bags equally."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Place Value", "The power of the base assigned to a digit's position (b⁰, b¹, b²...)."),
                KeyTerm("HCF (GCF)", "Largest positive integer that divides two or more numbers with zero remainder; used for equal sharing."),
                KeyTerm("LCM", "Smallest positive integer divisible by two or more numbers; used for repeating schedules."),
                KeyTerm("Prime Factorization", "Expressing a whole number as a product of prime powers (e.g., 72 = 2³ × 3²).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s1_t1_q1",
                    scenario = "At the URA customs scanner in Malaba, cargo batch A arrives tagged '234₅' and cargo batch B arrives tagged '10110₂'. The clearing clerk must convert both codes to Base 10 before summing their combined unit count for the customs manifest, and then check what digit rule guarantees '234₅' is valid.",
                    question = "What is the combined Base 10 total of '234₅ + 10110₂', and why would '254₅' be an invalid Base 5 tag?",
                    options = listOf(
                        "81₁₀; because Base 5 can only contain digits 0–4, never 5.",
                        "91₁₀; because Base 5 can only contain digits 0–4, never 5.",
                        "91₁₀; because Base 5 can use digits 0–5 as long as it starts below 3.",
                        "85₁₀; because binary numbers cannot be added to quinary numbers."
                    ),
                    correctIndex = 1,
                    explanation = "234₅ = 2(25) + 3(5) + 4(1) = 69₁₀. 10110₂ = 16 + 4 + 2 = 22₁₀. Total = 69 + 22 = 91₁₀. In Base b, every digit must be strictly less than b (so Base 5 permits only 0–4)."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q2",
                    scenario = "At Entebbe central stage, Express Van A departs every 24 minutes, Coastal Bus B departs every 36 minutes, and Shuttle C departs every 45 minutes. All three vehicles depart simultaneously at 7:30 a.m. A passenger arriving at 11:45 a.m. wants to catch the very next moment all three leave together.",
                    question = "At what exact time do all three vehicles first reunite at departure after 7:30 a.m., and how long must the 11:45 a.m. passenger wait?",
                    options = listOf(
                        "1:30 p.m.; wait of 1 hour 45 minutes.",
                        "12:30 p.m.; wait of 45 minutes.",
                        "11:54 a.m.; wait of 9 minutes.",
                        "2:30 p.m.; wait of 2 hours 45 minutes."
                    ),
                    correctIndex = 0,
                    explanation = "24 = 2³×3, 36 = 2²×3², 45 = 3²×5. LCM = 2³ × 3² × 5 = 8 × 9 × 5 = 360 minutes = 6 hours. 7:30 a.m. + 6 h = 1:30 p.m. Wait from 11:45 a.m. to 1:30 p.m. = 1 hour 45 minutes."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q3",
                    scenario = "A Senior 1 agriculture club in Lira harvested 72 kg of groundnuts, 108 kg of simsim, and 144 kg of soybeans. To supply a local boarding school fairly, they must pack all three crops separately into identical sacks of the LARGEST possible equal mass with zero leftover grain, selling each full sack at UGX 54,000.",
                    question = "What is the maximum mass per sack, the total number of sacks filled, and total revenue earned?",
                    options = listOf(
                        "18 kg per sack; 18 sacks; UGX 972,000.",
                        "36 kg per sack; 9 sacks; UGX 486,000.",
                        "12 kg per sack; 27 sacks; UGX 1,458,000.",
                        "36 kg per sack; 10 sacks; UGX 540,000."
                    ),
                    correctIndex = 1,
                    explanation = "72 = 2³×3², 108 = 2²×3³, 144 = 2⁴×3². HCF = 2² × 3² = 36 kg. Sacks = 72/36 + 108/36 + 144/36 = 2 + 3 + 4 = 9 sacks. Revenue = 9 × 54,000 = UGX 486,000."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q4",
                    scenario = "A dairy cold-room in Mbarara tracks temperature changes continuously: at midnight it starts at -6 °C; by 4:00 a.m. the compressor cools it by 5 °C; during morning loading it warms by 9 °C; and when power drops at 2:00 p.m. it rises by 3 °C per hour for 3 hours before stabilizing.",
                    question = "What is the temperature at 5:00 p.m., and what is the total temperature difference between 4:00 a.m. and 5:00 p.m.?",
                    options = listOf(
                        "+7 °C at 5:00 p.m.; difference of 18 °C.",
                        "-7 °C at 5:00 p.m.; difference of 4 °C.",
                        "+11 °C at 5:00 p.m.; difference of 22 °C.",
                        "+5 °C at 5:00 p.m.; difference of 16 °C."
                    ),
                    correctIndex = 0,
                    explanation = "Midnight: -6 °C -> 4:00 a.m.: -6 - 5 = -11 °C -> Morning: -11 + 9 = -2 °C -> 2:00 to 5:00 p.m. (3 h × +3 °C): -2 + 9 = +7 °C. Difference from -11 °C to +7 °C = 7 - (-11) = 18 °C."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q5",
                    scenario = "An S1 ICT student tests an electronic counter operating strictly in Base 4. Sensor 1 inputs 231₄ and Sensor 2 inputs 123₄; however, the processor must subtract a calibration offset of 32₄ from their sum before outputting the final signal in Base 4.",
                    question = "What is the exact Base 4 result of (231₄ + 123₄) - 32₄?",
                    options = listOf("322₄", "332₄", "1022₄", "312₄"),
                    correctIndex = 0,
                    explanation = "Convert or compute directly in Base 4: 231₄ + 123₄: units 1+3=4 (0 carry 1); fours 3+2+1=6 (2 carry 1); sixteens 2+1+1=4 (0 carry 1) -> 1020₄ (= 64+8 = 72₁₀). Offset 32₄ = 14₁₀. 72 - 14 = 58₁₀ = 3×16 + 2×4 + 2 = 322₄."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q6",
                    scenario = "A school bursar knows two positive integers a and b have HCF(a, b) = 12 and LCM(a, b) = 360. One of the integers is a = 60, and the bursar wants to split the second integer b equally among 9 dormitory rooms.",
                    question = "Using the HCF-LCM identity, what is b and how many units does each of the 9 rooms receive?",
                    options = listOf(
                        "b = 72; 8 units per room.",
                        "b = 48; 5.3 units per room.",
                        "b = 84; 9.3 units per room.",
                        "b = 108; 12 units per room."
                    ),
                    correctIndex = 0,
                    explanation = "Using a × b = HCF × LCM: 60 × b = 12 × 360 = 4,320 -> b = 4,320 ÷ 60 = 72. Note HCF(60, 72) = 12 and LCM(60, 72) = 360. Dividing 72 ÷ 9 = 8 units per room."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q7",
                    scenario = "Convert the denary inventory count 179₁₀ into BOTH Base 8 (octal) and Base 2 (binary) so a barcode printer can verify whether the octal digits match grouped 3-bit binary triplets.",
                    question = "Which pair correctly expresses 179₁₀ in Base 8 and Base 2?",
                    options = listOf(
                        "263₈ and 10110011₂",
                        "253₈ and 10101011₂",
                        "362₈ and 11110010₂",
                        "263₈ and 10110111₂"
                    ),
                    correctIndex = 0,
                    explanation = "179 ÷ 8 = 22 rem 3; 22 ÷ 8 = 2 rem 6; 2 ÷ 8 = 0 rem 2 -> 263₈ (2×64 + 6×8 + 3 = 128 + 48 + 3 = 179). In binary: 128+32+16+2+1 = 10110011₂ (grouped: 010 110 011 = 2 6 3₈)."
                )
            )
        ),
        StudyTopic(
            id = "math_s1_t2",
            subjectId = "math",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Fractions, Decimals, Percentages & Ratios",
            competency = "Solve practical Ugandan commercial, agricultural, and construction problems involving BODMAS fractions, recurring decimals, percentage profit/discount, and ratios.",
            textbookSource = "NCDC Mathematics Learner's Book S1 (Ch. 4–6) • MK Secondary Mathematics S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Fractions, Recurring Decimals & Percentages",
                    overview = "Fractions, decimals, and percentages provide exact tools for discounts, interest, crop yields, and lab mixtures.",
                    keyPoints = listOf(
                        "BODMAS order: Brackets -> Of (multiplication) -> Division/Multiplication (left to right) -> Addition/Subtraction. Convert mixed numbers (a b/c) to improper fractions before multiplying/dividing.",
                        "Recurring decimal to fraction: Let x = 0.3636...; multiply by 100 -> 100x = 36.3636...; subtract -> 99x = 36 -> x = 36/99 = 4/11.",
                        "Percentage Profit = (Profit ÷ Cost Price) × 100%; Percentage Discount = (Discount ÷ Marked Price) × 100%.",
                        "Reverse Percentage: If an item sells for UGX 54,000 AFTER a 10% discount, 90% = 54,000, so Original Marked Price = 54,000 ÷ 0.90 = UGX 60,000 (never add 10% of 54,000!)."
                    ),
                    workedExample = "A trader in Gulu buys a sack of rice for UGX 240,000 and sells it at a 15% profit:\nSelling Price = 240,000 × (115/100) = UGX 276,000.",
                    ugandaContext = "Shopkeepers in Owino, hardware suppliers, and school bursars apply percentage discounts, VAT (18% in Uganda), and profit margins daily."
                ),
                SummarySection(
                    heading = "Ratios, Rates & Direct vs Inverse Proportion",
                    overview = "Ratios compare quantities in identical units, while direct and inverse proportion model work rates, fuel consumption, and scale drawings.",
                    keyPoints = listOf(
                        "Always convert quantities to the SAME unit before forming a ratio (e.g., 500 g : 2 kg = 500 : 2,000 = 1 : 4).",
                        "Compound ratios: If a : b = 2 : 3 and b : c = 4 : 5, equalize b to LCM(3,4)=12 -> a : b : c = 8 : 12 : 15.",
                        "Direct proportion (y = kx): doubling x doubles y (e.g., distance at constant speed, cost of identical pens).",
                        "Inverse proportion (xy = k): doubling workers halves time (x₁y₁ = x₂y₂, assuming identical work rates)."
                    ),
                    workedExample = "8 builders construct a perimeter wall in 15 days. After 3 days, 2 builders leave. How many more days will the remaining 6 take?\nTotal work = 8×15 = 120 builder-days.\nWork done in 3 days = 8×3 = 24.\nRemaining = 96 builder-days ÷ 6 builders = 16 more days.",
                    ugandaContext = "Concrete mixing ratios (cement : sand : gravel = 1 : 2 : 4), partnership profit sharing, and labour scheduling on school construction sites rely on ratio and proportion."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Reverse Percentage", "Finding the original 100% value by dividing the new amount by (1 ± r/100)."),
                KeyTerm("Compound Ratio", "Combining two ratios sharing a common term by scaling the common term to their LCM."),
                KeyTerm("Inverse Proportion", "Relationship where increasing one variable decreases the other so their product remains constant (x₁y₁ = x₂y₂)."),
                KeyTerm("Recurring Decimal", "A decimal with a repeating digit pattern (e.g., 0.2727...) convertible to an exact fraction.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s1_t2_q1",
                    scenario = "During a back-to-school clearance in Kampala, a bookshop buys scientific calculators wholesale for UGX 45,000 each, marks them up by a fixed percentage, and then grants Amina a 15% cash discount—selling one calculator to her for UGX 51,000.",
                    question = "What was the marked price before the 15% discount, and what percentage profit did the bookshop still earn over its UGX 45,000 wholesale cost?",
                    options = listOf(
                        "Marked price UGX 58,650; 12.5% profit.",
                        "Marked price UGX 60,000; 13.3% profit.",
                        "Marked price UGX 60,000; 11.8% profit.",
                        "Marked price UGX 62,500; 15.0% profit."
                    ),
                    correctIndex = 1,
                    explanation = "85% of marked price = 51,000 -> Marked price = 51,000 ÷ 0.85 = UGX 60,000. Profit over cost = 51,000 - 45,000 = 6,000. % Profit = (6,000 / 45,000) × 100% = 13.33%."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q2",
                    scenario = "Three youth beekeepers in Mbale—Kato, Sarah, and Okot—pool honey harvests in a combined ratio: Kato's jars to Sarah's is 2 : 3, and Sarah's to Okot's is 4 : 5. After selling all jars, they deduct UGX 140,000 for packaging expenses from gross sales of UGX 840,000 before sharing the net profit in that exact compound ratio.",
                    question = "How much more net profit does Okot receive than Kato?",
                    options = listOf("UGX 140,000", "UGX 160,000", "UGX 180,000", "UGX 300,000"),
                    correctIndex = 0,
                    explanation = "K:S = 2:3 = 8:12; S:O = 4:5 = 12:15 -> K:S:O = 8:12:15 (35 parts). Net profit = 840,000 - 140,000 = UGX 700,000. Difference (O - K) = (15 - 8)/35 × 700,000 = 7/35 × 700,000 = UGX 140,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q3",
                    scenario = "Ten masons are contracted to pave a school courtyard in 12 days at an identical daily work rate. After working together for 4 days, 2 masons fall ill and leave; four days later (at the end of Day 8), 2 replacement masons arrive so 10 masons complete the remainder.",
                    question = "How many TOTAL days from start to finish does the paving project take?",
                    options = listOf("12.8 days", "13.0 days", "14.0 days", "14.8 days"),
                    correctIndex = 0,
                    explanation = "Total work = 10×12 = 120 mason-days. Days 1–4: 10×4 = 40. Days 5–8 (8 masons): 8×4 = 32. Remaining = 120 - 72 = 48 mason-days. With 10 masons back, remaining time = 48/10 = 4.8 days -> Total = 4 + 4 + 4.8 = 12.8 days."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q4",
                    scenario = "In a school farm budget in Kabale, 2/5 of the grant goes to potato seed, 1/3 of the REMAINDER goes to organic fertilizer, and 1/4 of what STILL REMAINS goes to irrigation hoses, leaving UGX 180,000 unspent for emergency transport.",
                    question = "What was the total initial farm grant, and how much was spent on fertilizer?",
                    options = listOf(
                        "Total UGX 600,000; Fertilizer UGX 120,000.",
                        "Total UGX 500,000; Fertilizer UGX 100,000.",
                        "Total UGX 450,000; Fertilizer UGX 90,000.",
                        "Total UGX 720,000; Fertilizer UGX 160,000."
                    ),
                    correctIndex = 0,
                    explanation = "After seeds (2/5), 3/5 remains. Fertilizer = (1/3)(3/5) = 1/5, leaving 2/5. Hoses = (1/4)(2/5) = 1/10, leaving 2/5 - 1/10 = 3/10 = 180,000. Total = 180,000 × 10/3 = UGX 600,000. Fertilizer = (1/5) × 600,000 = UGX 120,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q5",
                    scenario = "A carpentry workshop uses a lathe gear multiplier equal to the sum of two repeating decimals: 0.454545... + 0.166666... (where only the 6 repeats in the second term). The design manual requires an exact simplified fraction.",
                    question = "Evaluate 0.454545... + 0.166666... as a single fraction in lowest terms:",
                    options = listOf("41/66", "5/11", "31/50", "17/33"),
                    correctIndex = 0,
                    explanation = "0.4545... = 45/99 = 5/11. For y = 0.1666..., 10y = 1.666..., 100y = 16.666... -> 90y = 15 -> y = 1/6. Sum = 5/11 + 1/6 = (30 + 11)/66 = 41/66."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q6",
                    scenario = "A contractor in Lira mixes concrete in the mass ratio cement : sand : gravel = 1 : 2 : 4. One 50 kg bag of cement costs UGX 34,000, sand costs UGX 120 per kg, and gravel costs UGX 160 per kg. The contractor needs 1,400 kg of dry mix.",
                    question = "How many 50 kg bags of cement are needed, and what is the total material cost of the 1,400 kg mix?",
                    options = listOf(
                        "4 bags; UGX 296,000.",
                        "4 bags; UGX 312,000.",
                        "5 bags; UGX 340,000.",
                        "4 bags; UGX 264,000."
                    ),
                    correctIndex = 1,
                    explanation = "Total parts = 1+2+4 = 7 -> 200 kg per part. Cement = 200 kg (4 bags × 34,000 = 136,000); Sand = 400 kg × 120 = 48,000; Gravel = 800 kg × 160 = 128,000. Total = 136,000 + 48,000 + 128,000 = UGX 312,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q7",
                    scenario = "Evaluate this mixed-fraction expression representing an irrigation valve calibration factor without a calculator using BODMAS: (2 1/2 - 1 1/3) ÷ (1 1/6 × 1 1/5) + 3/4.",
                    question = "What is the exact value of the expression?",
                    options = listOf("1 7/12", "1 1/4", "1 11/12", "2 1/12"),
                    correctIndex = 0,
                    explanation = "Numerator bracket: 5/2 - 4/3 = 7/6. Denominator bracket: (7/6) × (6/5) = 7/5. Division: (7/6) ÷ (7/5) = 5/6. Add 3/4: 5/6 + 3/4 = 10/12 + 9/12 = 19/12 = 1 7/12."
                )
            )
        ),
        StudyTopic(
            id = "math_s1_t3",
            subjectId = "math",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Sets, Geometry Angles & Mensuration Basics",
            competency = "Analyze 2-set and 3-set survey data via Venn diagrams, deduce unknown angles in parallel lines and polygons, and calculate perimeter and area of compound shapes.",
            textbookSource = "NCDC Mathematics Learner's Book S1 (Ch. 7–9) • Baroque Secondary Math S1",
            summarySections = listOf(
                SummarySection(
                    heading = "Set Theory & Venn Diagrams",
                    overview = "Set theory organizes survey responses cleanly. UNEB UCE Paper 1 regularly tests finding unknown intersections ('x') and probability from Venn diagrams.",
                    keyPoints = listOf(
                        "Symbols: ∈ (element of), ⊂ (subset), ∅ (empty set), ε (universal set), A' (complement: not in A), A ∩ B (both A and B), A ∪ B (A or B or both).",
                        "Two-set formula: n(ε) = n(A) + n(B) - n(A ∩ B) + n(A ∪ B)'.",
                        "Always label the intersection FIRST (e.g., x), then write 'A only' as n(A) - x and 'B only' as n(B) - x.",
                        "Subsets of a set with n elements = 2ⁿ (e.g., a set of 3 elements has 2³ = 8 subsets)."
                    ),
                    workedExample = "50 learners: 32 take Agriculture (A), 28 take Art (R), and 5 take neither. Find x = n(A ∩ R):\n(32 - x) + x + (28 - x) + 5 = 50 -> 65 - x = 50 -> x = 15 learners take both.",
                    ugandaContext = "District education officers and school clubs use Venn diagrams to analyze subject combinations, club participation, and community vaccination coverage."
                ),
                SummarySection(
                    heading = "Parallel Lines, Polygon Angles & Mensuration",
                    overview = "Geometric properties allow engineers and surveyors to calculate angles and surface areas of fields, roofs, and tanks.",
                    keyPoints = listOf(
                        "Parallel lines cut by a transversal: Alternate interior (Z-angles) are equal; Corresponding (F-angles) are equal; Co-interior/Allied (C-angles) sum to 180°.",
                        "Polygon with n sides: Sum of interior angles = (n - 2) × 180°; Sum of exterior angles ALWAYS = 360°. For a regular n-gon: each exterior angle = 360°/n, and interior + exterior = 180°.",
                        "Areas: Triangle = ½bh; Parallelogram = bh; Trapezium = ½(a + b)h; Rhombus = ½ × d₁ × d₂; Circle = πr²; Sector of angle θ = (θ/360) × πr² (arc length = (θ/360) × 2πr)."
                    ),
                    workedExample = "A regular polygon has an interior angle of 140°. How many sides does it have?\nExterior angle = 180° - 140° = 40°. Number of sides n = 360° ÷ 40° = 9 (nonagon).",
                    ugandaContext = "Builders calculate iron-sheet roof areas using trapezium/triangle formulas, and town planners lay out circular roundabouts and hexagonal paving tiles."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Exterior Angle of Polygon", "Angle between one side and the extension of an adjacent side; all exterior angles sum to 360°."),
                KeyTerm("Sector", "Slice of a circle bounded by two radii and an arc; area = (θ/360)πr²."),
                KeyTerm("Intersection (A ∩ B)", "Elements belonging simultaneously to set A and set B."),
                KeyTerm("Co-interior Angles", "Pair of angles on the same side between parallel lines whose sum is 180°.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s1_t3_q1",
                    scenario = "In a Senior 1 nutrition survey of 60 learners in Mukono, 32 drink Milk (M), 30 drink Porridge (P), and 28 drink Juice (J). Detailed records show 14 take M and P, 12 take P and J, 10 take M and J, 4 learners take ALL three drinks, and 2 learners take none of the three.",
                    question = "Using a 3-set Venn diagram, how many learners take EXACTLY ONE drink (M only, P only, or J only combined)?",
                    options = listOf("26 learners", "28 learners", "30 learners", "34 learners"),
                    correctIndex = 2,
                    explanation = "Two-only regions: (M∩P only)=14-4=10, (P∩J only)=12-4=8, (M∩J only)=10-4=6. One-only regions: M only=32-(10+4+6)=12, P only=30-(10+4+8)=8, J only=28-(8+4+6)=10. Sum=12+8+10=30 learners (check: 30+10+8+6+4+2=60)."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q2",
                    scenario = "A mason in Wakiso lays two patterns of regular polygonal pavers around a courtyard: Paver X has interior angles measuring 135° each, while Paver Y has interior angles measuring 144° each.",
                    question = "How many sides does each paver have, and what is the difference between the sum of interior angles of Paver Y and Paver X?",
                    options = listOf(
                        "X has 8 sides, Y has 10 sides; difference = 360°.",
                        "X has 8 sides, Y has 9 sides; difference = 180°.",
                        "X has 6 sides, Y has 10 sides; difference = 720°.",
                        "X has 8 sides, Y has 12 sides; difference = 720°."
                    ),
                    correctIndex = 0,
                    explanation = "Paver X exterior = 180°-135° = 45° -> n = 360/45 = 8 (sum = 6×180 = 1,080°). Paver Y exterior = 180°-144° = 36° -> n = 360/36 = 10 (sum = 8×180 = 1,440°). Difference = 1,440° - 1,080° = 360°."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q3",
                    scenario = "A school farm plot in Tororo is shaped like a trapezium with parallel fences measuring 24 m and 36 m, separated by a perpendicular width of 15 m. Inside this plot sits a rectangular water-storage pond measuring 8 m by 7.5 m that cannot be planted. Fertilizer costs UGX 12,000 per bag, and 1 bag covers 65 m² of planted soil.",
                    question = "What is the net planted area, and how much money is spent on fertilizer?",
                    options = listOf(
                        "390 m²; UGX 72,000 (6 bags).",
                        "450 m²; UGX 84,000 (7 bags).",
                        "330 m²; UGX 60,000 (5 bags).",
                        "390 m²; UGX 60,000 (5 bags)."
                    ),
                    correctIndex = 0,
                    explanation = "Trapezium area = ½(24+36)×15 = 450 m². Pond area = 8×7.5 = 60 m². Planted area = 450 - 60 = 390 m². Bags = 390 ÷ 65 = 6 bags -> Cost = 6 × 12,000 = UGX 72,000."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q4",
                    scenario = "An agricultural sprinkler at a demonstration farm in Jinja rotates through a sector angle of 90°, reaching an outer radius of 21 m. However, a circular stone apron of radius 7 m immediately around the central pivot receives no crops and is excluded (take π = 22/7).",
                    question = "What exact crop area (between radius 7 m and 21 m within the 90° sweep) is watered?",
                    options = listOf("154 m²", "308 m²", "346.5 m²", "462 m²"),
                    correctIndex = 1,
                    explanation = "Annular sector area = (90/360) × (22/7) × (21² - 7²) = (1/4) × (22/7) × (441 - 49) = (1/4) × (22/7) × 392 = (1/4) × 1,232 = 308 m²."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q5",
                    scenario = "Two parallel drainage canals are crossed by a straight access road, creating co-interior angles of (3y - 10)° and (2y + 40)°. A pedestrian footbridge meets the road at the obtuse angle, forming an isosceles triangle whose apex angle equals the acute angle at the canal crossing.",
                    question = "Find y and each base angle of that isosceles triangle:",
                    options = listOf(
                        "y = 30°; base angles = 50° each.",
                        "y = 30°; base angles = 40° each.",
                        "y = 35°; base angles = 45° each.",
                        "y = 25°; base angles = 57.5° each."
                    ),
                    correctIndex = 0,
                    explanation = "Co-interior angles sum to 180°: (3y - 10) + (2y + 40) = 180 -> 5y + 30 = 180 -> y = 30°. Angles are 80° (acute) and 100° (obtuse). With apex 80°, each base angle = (180° - 80°)/2 = 50°."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q6",
                    scenario = "A school badge in Mbale is designed as a rhombus whose diagonals measure 16 cm and 12 cm. A metallic border ribbon must run around its four outer edges, and golden paint fills its interior.",
                    question = "What are the area and perimeter of the rhombus badge?",
                    options = listOf(
                        "Area = 96 cm²; Perimeter = 40 cm.",
                        "Area = 192 cm²; Perimeter = 40 cm.",
                        "Area = 96 cm²; Perimeter = 56 cm.",
                        "Area = 48 cm²; Perimeter = 28 cm."
                    ),
                    correctIndex = 0,
                    explanation = "Rhombus area = ½ × d₁ × d₂ = ½ × 16 × 12 = 96 cm². Half-diagonals are 8 cm and 6 cm, so side = √(8² + 6²) = 10 cm -> Perimeter = 4 × 10 = 40 cm."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q7",
                    scenario = "During a set-theory club challenge, Set A = {2, 3, 5, 7} and Set B contains 2 MORE elements than Set A. The club patron asks learners to count all subsets of A and all PROPER subsets of B (excluding B itself).",
                    question = "How many subsets does A have, and how many PROPER subsets does B have?",
                    options = listOf(
                        "A has 8 subsets; B has 31 proper subsets.",
                        "A has 16 subsets; B has 63 proper subsets.",
                        "A has 16 subsets; B has 64 proper subsets.",
                        "A has 15 subsets; B has 63 proper subsets."
                    ),
                    correctIndex = 1,
                    explanation = "n(A) = 4 -> subsets = 2⁴ = 16. n(B) = 4 + 2 = 6 -> total subsets = 2⁶ = 64 -> proper subsets = 64 - 1 = 63."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "math_s2_t1",
            subjectId = "math",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Linear Equations, Inequalities & Cartesian Graphs",
            competency = "Formulate and solve linear equations and inequalities from real-life constraints, and interpret gradients, intercepts, and midpoints on the Cartesian plane.",
            textbookSource = "NCDC Mathematics Learner's Book S2 (Ch. 1–3) • Fountain Secondary Math S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Linear Equations, Formula Transposition & Inequalities",
                    overview = "Changing the subject of a formula and solving compound inequalities underpin Physics, Entrepreneurship, and UCE Paper 1.",
                    keyPoints = listOf(
                        "Fractional equations: Multiply every term by the LCM of all denominators first to clear fractions.",
                        "Inequality reversal rule: Multiplying or dividing both sides by a NEGATIVE number reverses the sign (< becomes >, ≤ becomes ≥).",
                        "Double inequalities (a < 2x + 1 ≤ b): Perform identical operations on all three parts simultaneously.",
                        "Formula transposition: Undo operations in reverse BODMAS order; if the target variable appears twice, group all terms containing it on one side and factorize."
                    ),
                    workedExample = "Make r the subject of V = (1/3)πr²h:\nMultiply by 3: 3V = πr²h -> Divide by πh: r² = 3V/(πh) -> r = √(3V / πh).",
                    ugandaContext = "Mobile data bundles, boda-boda fare tiers, and minimum pass marks are modeled directly using linear equations and inequalities."
                ),
                SummarySection(
                    heading = "Straight-Line Graphs: Gradient, Intercept, Distance & Midpoint",
                    overview = "Coordinate geometry links algebra and geometry, allowing speed, cost rates, and map coordinates to be analyzed quantitatively.",
                    keyPoints = listOf(
                        "Gradient m = (y₂ - y₁)/(x₂ - x₁). Equation of line: y = mx + c (c is y-intercept where x = 0).",
                        "Midpoint of AB = ((x₁ + x₂)/2, (y₁ + y₂)/2); Length AB = √[(x₂ - x₁)² + (y₂ - y₁)²].",
                        "Parallel lines: m₁ = m₂. Perpendicular lines: m₁ × m₂ = -1 (negative reciprocal).",
                        "Travel graphs: On a Distance-Time graph, gradient = Speed; flat horizontal line = stationary/rest."
                    ),
                    workedExample = "Find the equation of the line perpendicular to y = 2x - 3 passing through (4, 1):\nGiven m₁ = 2 -> perpendicular m₂ = -½.\nUsing y - 1 = -½(x - 4) -> y = -½x + 3.",
                    ugandaContext = "On a Distance-Time graph of a bus travelling Kampala -> Masaka -> Mbarara, the steepest slope shows the fastest highway section and horizontal segments show stopovers."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Gradient (m)", "Vertical rise divided by horizontal run between two points: (y₂ - y₁)/(x₂ - x₁)."),
                KeyTerm("Perpendicular Gradients", "Two non-vertical lines at 90° satisfy m₁ × m₂ = -1."),
                KeyTerm("Subject of Formula", "The single variable isolated alone on the left-hand side of an equation."),
                KeyTerm("y-Intercept (c)", "The value of y where a line crosses the vertical y-axis (x = 0).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s2_t1_q1",
                    scenario = "A courier van in Kampala charges a fixed booking fee plus a flat rate per kilometre. A 4 km trip costs UGX 11,000 and a 10 km trip costs UGX 23,000 before tax. A corporate client books a 16 km delivery, on which Uganda's 18% VAT is then added to the subtotal.",
                    question = "What is the per-km rate, fixed fee, and final 16 km invoice INCLUDING 18% VAT?",
                    options = listOf(
                        "UGX 2,000/km; UGX 3,000 fee; UGX 41,300 total.",
                        "UGX 2,000/km; UGX 3,000 fee; UGX 35,000 total.",
                        "UGX 2,200/km; UGX 2,200 fee; UGX 44,132 total.",
                        "UGX 1,500/km; UGX 5,000 fee; UGX 34,220 total."
                    ),
                    correctIndex = 0,
                    explanation = "Rate m = (23,000 - 11,000)/(10 - 4) = UGX 2,000/km. Fee c = 11,000 - 4(2,000) = UGX 3,000. 16 km subtotal = 2,000(16) + 3,000 = UGX 35,000. With 18% VAT: 35,000 × 1.18 = UGX 41,300."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q2",
                    scenario = "A temperature controller in an Entebbe laboratory must stay within the compound inequality -5 < 3 - 2x ≤ 11, where x represents integer dial notches on a safety regulator.",
                    question = "Solve the double inequality for x, and state the total count and largest valid integer value of x:",
                    options = listOf(
                        "-4 ≤ x < 4; 8 integers; largest is 3.",
                        "-4 < x ≤ 4; 8 integers; largest is 4.",
                        "-1 ≤ x < 7; 8 integers; largest is 6.",
                        "-4 ≤ x < 4; 9 integers; largest is 4."
                    ),
                    correctIndex = 0,
                    explanation = "Subtract 3 from all three parts: -8 < -2x ≤ 8. Divide by -2 and REVERSE both signs: 4 > x ≥ -4, i.e., -4 ≤ x < 4. Integer set = {-4, -3, -2, -1, 0, 1, 2, 3} -> 8 integers, largest = 3."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q3",
                    scenario = "On a Soroti water-supply map (1 grid unit = 100 m), the main pump is at A(2, 3) and the primary school is at B(8, 11). Engineers place a junction tap M at the midpoint of AB, then run a straight branch pipe from M to a health centre at C(9, 4).",
                    question = "What are the coordinates of M, and what is the TOTAL pipe length AB + MC in metres?",
                    options = listOf(
                        "M(5, 7); Total pipe = 1,500 m.",
                        "M(5, 7); Total pipe = 1,000 m.",
                        "M(6, 8); Total pipe = 1,700 m.",
                        "M(5, 7); Total pipe = 1,800 m."
                    ),
                    correctIndex = 0,
                    explanation = "M = ((2+8)/2, (3+11)/2) = (5, 7). AB = √[(8-2)² + (11-3)²] = √(36+64) = 10 units = 1,000 m. MC = √[(9-5)² + (4-7)²] = √(16+9) = 5 units = 500 m. Total = 1,500 m."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q4",
                    scenario = "An existing straight highway has equation 2x + y = 8. Civil engineers design a perpendicular feeder road passing through clinic gate (4, 5) to intersect the highway at a new roundabout.",
                    question = "What is the equation of the feeder road, and at what exact coordinates does the roundabout lie?",
                    options = listOf(
                        "y = (1/2)x + 3; roundabout at (2, 4).",
                        "y = -(1/2)x + 7; roundabout at (2, 4).",
                        "y = 2x - 3; roundabout at (11/4, 5/2).",
                        "y = (1/2)x + 3; roundabout at (4, 0)."
                    ),
                    correctIndex = 0,
                    explanation = "Highway: y = -2x + 8 (m₁ = -2). Perpendicular gradient m₂ = +1/2. Through (4, 5): 5 = ½(4) + c -> c = 3 -> y = ½x + 3. Solve ½x + 3 = -2x + 8 -> 2.5x = 5 -> x = 2, y = 4 -> (2, 4)."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q5",
                    scenario = "In an electrical lab, two resistors r₁ and r₂ connected in parallel have combined resistance R satisfying 1/R = 1/r₁ + 1/r₂, or R = (r₁r₂)/(r₁ + r₂). A technician knows R and r₁ and needs a single formula isolating r₂.",
                    question = "Making r₂ the subject of the formula yields:",
                    options = listOf(
                        "r₂ = (R · r₁) / (r₁ - R)",
                        "r₂ = (R · r₁) / (R - r₁)",
                        "r₂ = r₁ - R",
                        "r₂ = R / (r₁ - 1)"
                    ),
                    correctIndex = 0,
                    explanation = "R(r₁ + r₂) = r₁r₂ -> Rr₁ + Rr₂ = r₁r₂ -> Rr₁ = r₂(r₁ - R) -> r₂ = (R·r₁) / (r₁ - R)."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q6",
                    scenario = "On a Distance-Time graph of a 270 km bus journey from Kampala to Mbarara: the bus departs at 06:00, covers 135 km to Masaka by 07:30, stops 30 minutes for parcels until 08:00, and then completes the remaining 135 km in 2.5 hours.",
                    question = "What was the bus's speed on its fastest leg, arrival time in Mbarara, and overall average speed for the entire trip (including the stop)?",
                    options = listOf(
                        "90 km/h fastest; arrives 10:30; overall average 60 km/h.",
                        "90 km/h fastest; arrives 10:00; overall average 67.5 km/h.",
                        "54 km/h fastest; arrives 10:30; overall average 72 km/h.",
                        "90 km/h fastest; arrives 10:30; overall average 72 km/h."
                    ),
                    correctIndex = 0,
                    explanation = "Leg 1 speed = 135/1.5 = 90 km/h. Leg 2 speed = 135/2.5 = 54 km/h. Total time = 1.5 + 0.5 + 2.5 = 4.5 hours -> Arrival = 06:00 + 4h 30m = 10:30. Overall average = 270 ÷ 4.5 = 60 km/h."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q7",
                    scenario = "Solve this fractional linear equation arising from a farm pipe-flow balance without rounding decimals: (2x - 1)/3 - (x + 2)/4 = 5/6.",
                    question = "What exact value of x satisfies the equation?",
                    options = listOf("x = 2", "x = 4", "x = 5", "x = 6"),
                    correctIndex = 1,
                    explanation = "Multiply every term by LCM(3, 4, 6) = 12: 4(2x - 1) - 3(x + 2) = 10 -> 8x - 4 - 3x - 6 = 10 -> 5x - 10 = 10 -> 5x = 20 -> x = 4."
                )
            )
        ),
        StudyTopic(
            id = "math_s2_t2",
            subjectId = "math",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Simultaneous Equations, Indices & Logarithms",
            competency = "Solve simultaneous equations using substitution, elimination, and graphs, and simplify numerical expressions using laws of indices and base-10 logarithms.",
            textbookSource = "NCDC Mathematics Learner's Book S2 (Ch. 4–5) • Baroque Secondary Math S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Simultaneous Equations in Real-World Word Problems",
                    overview = "Two linear equations with two unknowns model pricing mixtures, ticket sales, and age/speed problems across UCE exams.",
                    keyPoints = listOf(
                        "Elimination method: Scale one or both equations so a variable has matching/opposite coefficients, then add or subtract to eliminate it.",
                        "Substitution method: Isolate x or y in the simpler equation and substitute into the second equation.",
                        "Graphical method: Plot both lines on the same axes; the point of intersection (x, y) is the unique solution. Parallel lines have no solution.",
                        "Always check your (x, y) values back in BOTH original equations."
                    ),
                    workedExample = "3 kg sugar + 2 kg rice = 23,000; 2 kg sugar + 5 kg rice = 30,000:\nMultiply eq1 by 2 and eq2 by 3: 6s + 4r = 46,000 and 6s + 15r = 90,000.\nSubtract: 11r = 44,000 -> r = 4,000 UGX/kg; then 3s + 8,000 = 23,000 -> s = 5,000 UGX/kg.",
                    ugandaContext = "Retailers comparing mixed wholesale bundles of produce or calculating adult vs student gate tickets at school MDD festivals use simultaneous equations."
                ),
                SummarySection(
                    heading = "Laws of Indices, Standard Form & Logarithms",
                    overview = "Indices and logarithms compress very large or tiny scientific numbers and solve exponential equations cleanly.",
                    keyPoints = listOf(
                        "Laws of Indices (same base a): aᵐ × aⁿ = aᵐ⁺ⁿ; aᵐ ÷ aⁿ = aᵐ⁻ⁿ; (aᵐ)ⁿ = aᵐⁿ; a⁰ = 1; a⁻ⁿ = 1/aⁿ; a^(p/q) = (q√a)ᵖ.",
                        "Standard Form: A × 10ⁿ where 1 ≤ A < 10 and n ∈ ℤ (e.g., 0.00042 = 4.2 × 10⁻⁴).",
                        "Logarithm definition: log_b(x) = y <=> bʸ = x.",
                        "Laws of Logarithms: log(AB) = log A + log B; log(A/B) = log A - log B; log(Aⁿ) = n log A; log₁₀(10) = 1; log_b(1) = 0."
                    ),
                    workedExample = "Solve 27^(x-1) = 9^(x+2):\nExpress in base 3: (3³)^(x-1) = (3²)^(x+2) -> 3^(3x-3) = 3^(2x+4) -> 3x - 3 = 2x + 4 -> x = 7.",
                    ugandaContext = "Astronomers, chemists (pH = -log[H⁺]), and finance officers computing compound interest rely on indices and logarithms."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Simultaneous Equations", "Two or more equations sharing the same unknowns satisfied simultaneously at one solution."),
                KeyTerm("Fractional Index", "Power a^(p/q) meaning the q-th root of a raised to power p."),
                KeyTerm("Standard Form", "Scientific notation A × 10ⁿ with 1 ≤ A < 10."),
                KeyTerm("Logarithm", "The exponent to which a base must be raised to obtain a given number.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s2_t2_q1",
                    scenario = "At an inter-school Music, Dance and Drama festival in Entebbe, 4 adult tickets and 3 student tickets cost UGX 34,000, while 2 adult tickets and 5 student tickets cost UGX 31,000. On Saturday night, the gate sells 120 adult tickets and 250 student tickets, then donates 10% of total gate revenue to the district library fund.",
                    question = "Find each ticket price and the net amount remaining for the host school after the 10% donation:",
                    options = listOf(
                        "Adult UGX 5,500, Student UGX 4,000; Net retained UGX 1,494,000.",
                        "Adult UGX 5,500, Student UGX 4,000; Net retained UGX 1,660,000.",
                        "Adult UGX 6,000, Student UGX 3,800; Net retained UGX 1,503,000.",
                        "Adult UGX 5,000, Student UGX 4,500; Net retained UGX 1,552,500."
                    ),
                    correctIndex = 0,
                    explanation = "4A+3S=34,000 and 4A+10S=62,000 -> 7S=28,000 -> S=4,000, A=5,500. Gross = 120(5,500)+250(4,000) = 660,000+1,000,000 = 1,660,000. Net (90%) = UGX 1,494,000."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q2",
                    scenario = "A Makerere microbiology lab measures one bacterium's length as 0.0000035 m. A culture starts with 1.5 × 10⁵ cells and doubles in cell count every 20 minutes for 80 minutes (4 doublings).",
                    question = "Express the bacterium length in standard form, find the final cell count after 80 minutes, and calculate the total length if all final cells lined up end-to-end:",
                    options = listOf(
                        "3.5 × 10⁻⁶ m; 2.4 × 10⁶ cells; 8.4 m.",
                        "3.5 × 10⁻⁵ m; 1.2 × 10⁶ cells; 42.0 m.",
                        "3.5 × 10⁻⁶ m; 6.0 × 10⁵ cells; 2.1 m.",
                        "35 × 10⁻⁷ m; 2.4 × 10⁶ cells; 84.0 m."
                    ),
                    correctIndex = 0,
                    explanation = "0.0000035 = 3.5 × 10⁻⁶ m. After 4 doublings (×2⁴ = 16): 1.5×10⁵ × 16 = 2.4 × 10⁶ cells. Combined length = (3.5×10⁻⁶) × (2.4×10⁶) = 8.4 m."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q3",
                    scenario = "Without using a calculator, an electronics student must simplify the circuit calibration factor: [(16/81)^(-3/4) × (27/8)^(-2/3)] ÷ 9⁰.",
                    question = "What exact simplified fraction represents this calibration factor?",
                    options = listOf("2/3", "3/2", "9/4", "27/16"),
                    correctIndex = 1,
                    explanation = "(16/81)^(-3/4) = (81/16)^(3/4) = (3/2)³ = 27/8. (27/8)^(-2/3) = (8/27)^(2/3) = (2/3)² = 4/9. Since 9⁰ = 1, result = (27/8) × (4/9) = 108/72 = 3/2."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q4",
                    scenario = "An audio amplifier in Jinja computes logarithmic decibel index D = 2 log₁₀(3) + log₁₀(5) - log₁₀(9) + log₁₀(20) before applying a scaling constant.",
                    question = "Combine the logarithms using laws of logs to find the exact integer value of D:",
                    options = listOf("D = 1", "D = 2", "D = 10", "D = 100"),
                    correctIndex = 1,
                    explanation = "D = log₁₀(3² × 5 × 20 ÷ 9) = log₁₀(9 × 100 ÷ 9) = log₁₀(100) = 2."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q5",
                    scenario = "A solar micro-grid battery bank models capacity scaling across generation stages n using the exponential equation: 27^(n - 1) × 9^(n + 2) = 81^(n + 1).",
                    question = "Express all terms in base 3 to solve for the exact value of n:",
                    options = listOf("n = 2", "n = 3", "n = 4", "n = 5"),
                    correctIndex = 1,
                    explanation = "3^(3n - 3) × 3^(2n + 4) = 3^(4n + 4) -> 3^(5n + 1) = 3^(4n + 4) -> 5n + 1 = 4n + 4 -> n = 3."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q6",
                    scenario = "Two linear demand and supply lines intersect at equilibrium (x, y), satisfying y = x + 3 and 2x + 3y = 24. Once equilibrium (x, y) is found, a planner computes the quadratic index x² + y².",
                    question = "Find the equilibrium point (x, y) and the value of x² + y²:",
                    options = listOf(
                        "(3, 6); index = 45.",
                        "(6, 3); index = 45.",
                        "(2, 5); index = 29.",
                        "(4, 7); index = 65."
                    ),
                    correctIndex = 0,
                    explanation = "Substitute y = x + 3 into 2x + 3(x + 3) = 24 -> 5x + 9 = 24 -> x = 3, y = 6. Then x² + y² = 3² + 6² = 9 + 36 = 45."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q7",
                    scenario = "Given ONLY log₁₀(2) = 0.3010 and log₁₀(3) = 0.4771 (without calculator log keys), evaluate log₁₀(18) - log₁₀(5) using base-10 logarithm laws (hint: 5 = 10/2).",
                    question = "What 4-decimal value matches log₁₀(18) - log₁₀(5)?",
                    options = listOf("0.5562", "0.6990", "0.9542", "1.2552"),
                    correctIndex = 0,
                    explanation = "log₁₀(18) = log₁₀(3²×2) = 2(0.4771) + 0.3010 = 1.2552. log₁₀(5) = log₁₀(10/2) = 1 - 0.3010 = 0.6990. Difference = 1.2552 - 0.6990 = 0.5562."
                )
            )
        ),
        StudyTopic(
            id = "math_s2_t3",
            subjectId = "math",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Pythagoras, Bearings, Similarity & Scale Drawing",
            competency = "Solve right-angled triangles using Pythagoras' theorem, measure and calculate three-figure bearings, and relate length, area, and volume ratios in similar figures.",
            textbookSource = "NCDC Mathematics Learner's Book S2 (Ch. 6–8) • Longhorn Secondary Math S2",
            summarySections = listOf(
                SummarySection(
                    heading = "Pythagoras' Theorem & Similar Shapes (LSF, ASF, VSF)",
                    overview = "Similarity allows mapmakers and engineers to scale measurements up from models or maps to real-world lengths, areas, and tank capacities.",
                    keyPoints = listOf(
                        "Pythagoras' Theorem: In a right triangle with hypotenuse c, a² + b² = c². Common triples: (3,4,5), (5,12,13), (8,15,17), (7,24,25).",
                        "Map Scale 1 : n means 1 cm on map = n cm on ground. Area scale factor = (Length scale factor)²! Remember 1 km² = 10¹⁰ cm² (100,000²).",
                        "Similar solids with Linear Scale Factor (LSF) k: Corresponding Lengths ratio = k; Surface Areas ratio (ASF) = k²; Volumes/Capacities ratio (VSF) = k³."
                    ),
                    workedExample = "Two similar jerrycans have heights 20 cm and 40 cm. If the smaller holds 2.5 litres, what does the larger hold?\nLSF k = 40/20 = 2. Volume Scale Factor = k³ = 2³ = 8.\nCapacity of larger = 2.5 × 8 = 20 litres.",
                    ugandaContext = "Surveyors reading 1:50,000 Uganda topographic sheets square the linear scale when computing wetland areas in hectares or km²."
                ),
                SummarySection(
                    heading = "Three-Figure Bearings & Scale Navigation",
                    overview = "Navigation on Lake Victoria, aviation from Entebbe, and land surveying specify direction clockwise from True North using three digits.",
                    keyPoints = listOf(
                        "Always measure bearings CLOCKWISE from North (000°) and write with 3 digits (e.g., 045°, 090° = East, 180° = South, 270° = West).",
                        "Back Bearing rule: If bearing of B from A is θ, then bearing of A from B = θ + 180° (if θ < 180°) or θ - 180° (if θ ≥ 180°).",
                        "Always sketch a North arrow at EVERY station ('from' point) and use alternate/co-interior angles on parallel North lines."
                    ),
                    workedExample = "A boat sails from Jinja port on a bearing of 065° to Buvuma Island. What is the return bearing back to Jinja?\nSince 065° < 180°, Back Bearing = 065° + 180° = 245°.",
                    ugandaContext = "Uganda Wildlife Authority rangers and Lake Victoria ferry captains plot routes using three-figure bearings and scale distances."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Three-Figure Bearing", "Angle measured clockwise from North from 000° to 360°, always written with three digits."),
                KeyTerm("Back Bearing", "The reverse direction from B back to A, differing from the forward bearing by exactly 180°."),
                KeyTerm("Volume Scale Factor (k³)", "Ratio of volumes of two similar 3D solids, equal to the cube of their linear scale factor."),
                KeyTerm("Hypotenuse", "The longest side of a right-angled triangle, directly opposite the 90° angle.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s2_t3_q1",
                    scenario = "A fishing boat leaves Kisubi landing site A and sails 8 km due East (090°) to buoy B, then turns due North (000°) for 15 km to island C. A rescue patrol launch travels directly from A back to C at 34 km/h, and then returns straight back along CA.",
                    question = "What is the direct flight/patrol distance AC, the time taken from A to C at 34 km/h, and the back bearing of A from C (given tan 28.1° ≈ 8/15)?",
                    options = listOf(
                        "AC = 17 km; 30 minutes; Back bearing ≈ 208.1°.",
                        "AC = 23 km; 40.6 minutes; Back bearing ≈ 028.1°.",
                        "AC = 17 km; 30 minutes; Back bearing ≈ 241.9°.",
                        "AC = 17 km; 20 minutes; Back bearing ≈ 118.1°."
                    ),
                    correctIndex = 0,
                    explanation = "AC = √(8² + 15²) = √289 = 17 km. Time = 17/34 = 0.5 h = 30 min. Forward bearing of C from A (clockwise from North) = 28.1°, so back bearing A from C = 028.1° + 180° = 208.1°."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q2",
                    scenario = "A light aircraft flies 120 km from Entebbe (A) to stopover B on a bearing of 042°, then turns to fly 50 km from B to Soroti (C) on a bearing of 132°. Notice the back bearing from B to A is 222°, creating a right angle at B.",
                    question = "What is the direct straight-line distance AC from Entebbe to Soroti, and what is the bearing of Soroti (C) from Entebbe (A) (tan⁻¹(50/120) ≈ 22.6°)?",
                    options = listOf(
                        "AC = 130 km; bearing 064.6°.",
                        "AC = 170 km; bearing 019.4°.",
                        "AC = 130 km; bearing 244.6°.",
                        "AC = 109 km; bearing 064.6°."
                    ),
                    correctIndex = 0,
                    explanation = "Angle ∠ABC = 222° - 132° = 90°. By Pythagoras, AC = √(120² + 50²) = 130 km. In right △ABC, ∠BAC = tan⁻¹(50/120) = 22.6° clockwise beyond 042°, so bearing of C from A = 042° + 22.6° = 064.6°."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q3",
                    scenario = "A water utility installs two geometrically similar closed cylindrical tanks. Tank A is 1.5 m tall, holds 1,200 litres, and requires 3 litres of anti-rust paint to coat its entire outer surface. Tank B is 3.0 m tall.",
                    question = "How many litres of water does Tank B hold, and how many litres of anti-rust paint are needed for Tank B?",
                    options = listOf(
                        "Capacity 4,800 L; Paint 6 L.",
                        "Capacity 9,600 L; Paint 12 L.",
                        "Capacity 9,600 L; Paint 24 L.",
                        "Capacity 2,400 L; Paint 6 L."
                    ),
                    correctIndex = 1,
                    explanation = "Linear scale factor k = 3.0 / 1.5 = 2. Volume scales by k³ = 8 -> 1,200 × 8 = 9,600 L. Surface area scales by k² = 4 -> 3 × 4 = 12 L of paint."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q4",
                    scenario = "On a 1 : 50,000 Uganda topographic map, a rectangular forest reserve measures 4 cm by 6 cm on paper (1 km² = 100 hectares).",
                    question = "What is the actual ground perimeter in km and the actual ground area in hectares?",
                    options = listOf(
                        "Perimeter 10 km; Area 600 hectares.",
                        "Perimeter 20 km; Area 60 hectares.",
                        "Perimeter 10 km; Area 6,000 hectares.",
                        "Perimeter 5 km; Area 300 hectares."
                    ),
                    correctIndex = 0,
                    explanation = "1 cm = 50,000 cm = 0.5 km. Ground dimensions = 4×0.5 = 2 km and 6×0.5 = 3 km. Perimeter = 2(2 + 3) = 10 km. Area = 2 × 3 = 6 km² = 600 hectares."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q5",
                    scenario = "A 10 m aluminium ladder leans against a vertical laboratory wall in Fort Portal with its foot placed 6 m from the wall's base. When the ground becomes slippery, the foot slides 2 m FURTHER away from the wall.",
                    question = "By how many metres does the top of the ladder slip DOWN the vertical wall?",
                    options = listOf("1.0 m", "2.0 m", "3.0 m", "4.0 m"),
                    correctIndex = 1,
                    explanation = "Initial height = √(10² - 6²) = 8 m. New base = 6 + 2 = 8 m -> New height = √(10² - 8²) = 6 m. Distance slipped down = 8 - 6 = 2.0 m."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q6",
                    scenario = "Two similar triangular roof trusses have surface areas of 36 m² and 81 m². The ridge beam on the smaller truss measures 4.4 m.",
                    question = "Using Area Scale Factor -> Linear Scale Factor, find the length of the corresponding ridge beam on the larger truss:",
                    options = listOf("6.6 m", "7.2 m", "9.9 m", "10.0 m"),
                    correctIndex = 0,
                    explanation = "ASF = 81/36 = 9/4 -> LSF k = √(9/4) = 3/2 = 1.5. Larger ridge beam = 4.4 × 1.5 = 6.6 m."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q7",
                    scenario = "A Uganda Wildlife Authority helicopter leaves Murchison base A and flies 40 km due North (000°) to post B, then flies 40 km on a bearing of 060° to ranger station C (sin 60° = √3/2, cos 60° = 0.5).",
                    question = "Resolve BC into North and East components to find the exact straight-line distance AC (in surd or rounded form):",
                    options = listOf(
                        "40√3 km (≈ 69.3 km)",
                        "40√2 km (≈ 56.6 km)",
                        "80 km",
                        "20√3 km (≈ 34.6 km)"
                    ),
                    correctIndex = 0,
                    explanation = "Total North displacement = 40 + 40 cos 60° = 40 + 20 = 60 km. East displacement = 40 sin 60° = 20√3 km. AC = √(60² + (20√3)²) = √(3,600 + 1,200) = √4,800 = 40√3 ≈ 69.3 km."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "math_s3_t1",
            subjectId = "math",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Quadratics, Surds, Functions & Commercial Arithmetic",
            competency = "Solve quadratic equations by factorization, completing the square, and formula; simplify surds; evaluate composite/inverse functions; and compute Uganda PAYE tax and compound interest.",
            textbookSource = "NCDC Mathematics Learner's Book S3 (Ch. 1–3) • Fountain Secondary Math S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Quadratic Equations, Surds & Functions",
                    overview = "Quadratics model projectile paths and maximum areas, while functions map inputs to outputs cleanly.",
                    keyPoints = listOf(
                        "Quadratic Formula for ax² + bx + c = 0: x = [-b ± √(b² - 4ac)] / (2a). Discriminant Δ = b² - 4ac: Δ > 0 (two real roots), Δ = 0 (one repeated root), Δ < 0 (no real roots).",
                        "Rationalizing surd denominators: Multiply numerator and denominator by the conjugate (e.g., conjugate of 3 + √2 is 3 - √2, using (a+b)(a-b) = a² - b²).",
                        "Composite function fg(x) means apply g FIRST, then feed g(x) into f.",
                        "Inverse function f⁻¹(x): Write y = f(x), swap x and y (or make x subject), then express y in terms of x."
                    ),
                    workedExample = "If f(x) = 2x + 3 and g(x) = x² - 1, find fg(2) and f⁻¹(x):\ng(2) = 2² - 1 = 3 -> fg(2) = f(3) = 2(3) + 3 = 9.\ny = 2x + 3 -> x = (y - 3)/2 -> f⁻¹(x) = (x - 3)/2.",
                    ugandaContext = "Farmers maximizing rectangular paddock area with fixed fencing use quadratic optimization (completing the square)."
                ),
                SummarySection(
                    heading = "Compound Interest, Appreciation/Depreciation & URA PAYE Tax",
                    overview = "Financial mathematics is a flagship UCE Paper 2 competency topic testing real Ugandan banking and Pay-As-You-Earn (PAYE) income tax brackets.",
                    keyPoints = listOf(
                        "Simple Interest: I = (P × R × T)/100. Compound Interest Amount: A = P(1 + r/100)ⁿ; Compound Interest = A - P.",
                        "Depreciation (vehicles/machines losing value at r% p.a.): V = P(1 - r/100)ⁿ.",
                        "Income Tax (Taxable Income = Gross Income - Non-taxable Allowances): Apply progressive tax bands bracket-by-bracket (do NOT apply the top percentage to the entire income!).",
                        "Net Income = Gross Income - Total Tax (plus any statutory deductions)."
                    ),
                    workedExample = "Tax brackets example: 0% on first 235,000; 10% on next 100,000; 20% on next 75,000; 30% on excess over 410,000. For taxable income 500,000:\nTax = 0 + 10%(100,000) + 20%(75,000) + 30%(90,000) = 0 + 10,000 + 15,000 + 27,000 = UGX 52,000.",
                    ugandaContext = "Salaried Ugandan teachers, nurses, and engineers verify monthly payslips using URA PAYE tax slabs and SACCO compound interest."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Compound Interest", "Interest calculated on principal plus previously accumulated interest: A = P(1 + r/100)ⁿ."),
                KeyTerm("Taxable Income", "Gross income minus tax-exempt allowances, taxed progressively across brackets."),
                KeyTerm("Conjugate Surd", "Expression (a - √b) paired with (a + √b) to eliminate square roots from denominators."),
                KeyTerm("Composite Function fg(x)", "Applying function g first, then applying f to the output f(g(x)).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s3_t1_q1",
                    scenario = "A school agriculture club in Masaka has 40 m of chain-link fencing to enclose a rectangular tomato plot along an existing straight stone wall (fencing two widths x and one length 40 - 2x). Harvested tomatoes yield 4.5 kg per m² and sell at UGX 2,000 per kg.",
                    question = "Using quadratic optimization, what dimensions maximize the enclosed area, and what is the maximum gross tomato revenue?",
                    options = listOf(
                        "10 m × 20 m; Area 200 m²; Revenue UGX 1,800,000.",
                        "8 m × 24 m; Area 192 m²; Revenue UGX 1,728,000.",
                        "10 m × 20 m; Area 200 m²; Revenue UGX 900,000.",
                        "12 m × 16 m; Area 192 m²; Revenue UGX 1,728,000."
                    ),
                    correctIndex = 0,
                    explanation = "A(x) = x(40 - 2x) = -2(x - 10)² + 200 -> max area 200 m² at width x = 10 m, length = 20 m. Yield = 200 × 4.5 = 900 kg -> Revenue = 900 × 2,000 = UGX 1,800,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q2",
                    scenario = "A youth cooperative in Gulu compares two UGX 2,000,000 investment offers over 3 years: Bank A pays 10% p.a. simple interest, while SACCO B pays 10% p.a. compound interest compounded annually.",
                    question = "How much MORE total interest does SACCO B pay than Bank A after 3 years?",
                    options = listOf("UGX 20,000", "UGX 42,000", "UGX 62,000", "UGX 662,000"),
                    correctIndex = 2,
                    explanation = "Bank A simple interest = 2,000,000 × 0.10 × 3 = UGX 600,000. SACCO B amount = 2,000,000 × (1.10)³ = 2,662,000 -> compound interest = UGX 662,000. Difference = 662,000 - 600,000 = UGX 62,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q3",
                    scenario = "A district medical technician earns a gross monthly salary of UGX 580,000, of which UGX 120,000 is tax-exempt transport and medical allowance. Tax brackets on TAXABLE income apply as follows: first UGX 235,000 at 0%; next UGX 100,000 at 10%; next UGX 75,000 at 20%; excess above UGX 410,000 at 30%.",
                    question = "What is the technician's monthly PAYE income tax and final net take-home pay?",
                    options = listOf(
                        "PAYE UGX 40,000; Net pay UGX 540,000.",
                        "PAYE UGX 76,000; Net pay UGX 504,000.",
                        "PAYE UGX 40,000; Net pay UGX 420,000.",
                        "PAYE UGX 52,000; Net pay UGX 528,000."
                    ),
                    correctIndex = 0,
                    explanation = "Taxable income = 580,000 - 120,000 = UGX 460,000. Tax = 0 + 10%(100,000) + 20%(75,000) + 30%(50,000) = 10,000 + 15,000 + 15,000 = UGX 40,000. Net pay = Gross - Tax = 580,000 - 40,000 = UGX 540,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q4",
                    scenario = "A delivery boda-boda bought for UGX 5,000,000 depreciates by 20% each year for 2 years. At the end of Year 2, the owner spends UGX 300,000 on an engine overhaul and immediately sells the motorcycle for UGX 3,800,000.",
                    question = "What is the depreciated book value after 2 years, and what is the net gain or loss compared to (book value + overhaul cost)?",
                    options = listOf(
                        "Book value UGX 3,000,000; Net gain UGX 500,000.",
                        "Book value UGX 3,200,000; Net gain UGX 300,000.",
                        "Book value UGX 3,200,000; Net loss UGX 1,500,000.",
                        "Book value UGX 4,000,000; Net loss UGX 500,000."
                    ),
                    correctIndex = 1,
                    explanation = "Book value = 5,000,000 × (0.80)² = UGX 3,200,000. Book value + overhaul = 3,200,000 + 300,000 = UGX 3,500,000. Sold at 3,800,000 -> Net gain = UGX 300,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q5",
                    scenario = "In a wave interference equation, an exact ratio is written as [6 / (3 - √3)] - √12. A candidate must rationalize the denominator and simplify both surds completely.",
                    question = "What is the exact simplified form of [6 / (3 - √3)] - √12?",
                    options = listOf("3 - √3", "3 + √3", "3 - 3√3", "2 - √3"),
                    correctIndex = 0,
                    explanation = "6/(3 - √3) = 6(3 + √3)/(9 - 3) = 3 + √3. Also √12 = 2√3. Subtracting gives (3 + √3) - 2√3 = 3 - √3."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q6",
                    scenario = "Two functions map production costs and outputs: f(x) = 3x - 2 and g(x) = x² + 1. An analyst evaluates the composite output gf(2) and adds it to the inverse input value f⁻¹(7).",
                    question = "Compute the exact value of gf(2) + f⁻¹(7):",
                    options = listOf("17", "20", "23", "18"),
                    correctIndex = 1,
                    explanation = "f(2) = 3(2) - 2 = 4 -> gf(2) = g(4) = 4² + 1 = 17. Inverse: y = 3x - 2 -> f⁻¹(x) = (x + 2)/3 -> f⁻¹(7) = (7 + 2)/3 = 3. Sum = 17 + 3 = 20."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q7",
                    scenario = "A quadratic sensor calibration equation kx² + 12x + 9 = 0 (k ≠ 0) must have exactly ONE repeated real root so a threshold alarm triggers at a single critical value.",
                    question = "Using the discriminant b² - 4ac = 0, find k and the repeated root x:",
                    options = listOf(
                        "k = 4; x = -1.5",
                        "k = 4; x = +1.5",
                        "k = 3; x = -2.0",
                        "k = 16; x = -0.375"
                    ),
                    correctIndex = 0,
                    explanation = "Δ = 12² - 4(k)(9) = 144 - 36k = 0 -> k = 4. Substituting k = 4: 4x² + 12x + 9 = (2x + 3)² = 0 -> x = -3/2 = -1.5."
                )
            )
        ),
        StudyTopic(
            id = "math_s3_t2",
            subjectId = "math",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Trigonometry, Circle Geometry & 3D Mensuration",
            competency = "Apply SOHCAHTOA, angles of elevation/depression, circle theorems, and surface area/volume formulas for cones, pyramids, cylinders, and spheres.",
            textbookSource = "NCDC Mathematics Learner's Book S3 (Ch. 4–6) • Baroque Secondary Math S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Right-Triangle Trigonometry & Angles of Elevation/Depression",
                    overview = "Trigonometry determines inaccessible heights (masts, cliffs, trees) and distances across rivers without direct climbing.",
                    keyPoints = listOf(
                        "SOHCAHTOA (for right triangles): sin θ = Opposite/Hypotenuse; cos θ = Adjacent/Hypotenuse; tan θ = Opposite/Adjacent.",
                        "Angle of Elevation (looking UP from horizontal) equals Angle of Depression (looking DOWN from horizontal) by alternate interior angles.",
                        "Non-right triangles: Sine Rule a/sin A = b/sin B = c/sin C; Cosine Rule a² = b² + c² - 2bc cos A; Area = ½ab sin C."
                    ),
                    workedExample = "From a point 30 m from the base of a telecom mast on flat ground, the angle of elevation to the top is 38°. Mast height h = 30 × tan 38° ≈ 30 × 0.7813 = 23.4 m.",
                    ugandaContext = "Telecom engineers sizing masts, civil engineers surveying dam walls at Karuma, and foresters estimating timber height use clinometers and trigonometry."
                ),
                SummarySection(
                    heading = "Circle Theorems & 3D Solid Mensuration",
                    overview = "Circle theorems deduce unknown angles in gears and circular tracks, while 3D formulas compute capacities of grain silos, water tanks, and tents.",
                    keyPoints = listOf(
                        "Key Circle Theorems: (1) Angle at centre = 2 × angle at circumference on same arc; (2) Angle in a semicircle = 90°; (3) Angles in the same segment are equal; (4) Opposite angles of a cyclic quadrilateral sum to 180°; (5) Radius meets tangent at 90°.",
                        "Cylinder: Curved Surface Area = 2πrh, Volume = πr²h.",
                        "Cone: Slant height l = √(r² + h²), Curved Surface Area = πrl, Volume = (1/3)πr²h. Frustum Volume = Large Cone - Cut-off Small Cone.",
                        "Sphere: Surface Area = 4πr², Volume = (4/3)πr³. Right Pyramid Volume = (1/3) × Base Area × Perpendicular Height."
                    ),
                    workedExample = "A conical roof tent has radius 3 m and vertical height 4 m. Slant height l = √(3² + 4²) = 5 m. Canvas area = πrl = 3.14 × 3 × 5 = 47.1 m².",
                    ugandaContext = "Calculating cylindrical water tank capacity in litres (1 m³ = 1,000 litres) and conical granary roofing canvas applies 3D mensuration directly."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Cyclic Quadrilateral", "Four-sided figure whose four vertices all lie on a circle; opposite angles sum to 180°."),
                KeyTerm("Angle of Elevation", "Angle upward from the horizontal line of sight to an elevated object."),
                KeyTerm("Frustum", "Portion of a cone or pyramid remaining after slicing off its top parallel to the base."),
                KeyTerm("1 m³ = 1,000 Litres", "Key conversion linking cubic metres of tank volume to litres of liquid.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s3_t2_q1",
                    scenario = "A surveyor on flat ground in Kapchorwa stands at point A and measures the angle of elevation to the top of a vertical telecom mast as 30°. She then walks 40 m straight toward the mast's base to point B, where the angle of elevation increases to 60° (ignoring eye height).",
                    question = "Find the distance from B to the mast base and the exact height of the mast in surd/decimal form:",
                    options = listOf(
                        "20 m from B; Height = 20√3 m (≈ 34.6 m).",
                        "40 m from B; Height = 40 m.",
                        "20 m from B; Height = 20 m.",
                        "30 m from B; Height = 30√3 m (≈ 52.0 m)."
                    ),
                    correctIndex = 0,
                    explanation = "Let distance from B to base be x. Height h = x tan 60° = x√3. From A: h = (x + 40) tan 30° = (x + 40)/√3. Equating: x√3 = (x + 40)/√3 -> 3x = x + 40 -> 2x = 40 -> x = 20 m, so h = 20√3 ≈ 34.6 m."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q2",
                    scenario = "A community clinic in Lira installs a closed cylindrical rainwater harvesting tank of internal radius 1.4 m and height 2.5 m (take π = 22/7). The tank already holds 25% of its full capacity, and a solar pump fills the remaining space at 70 litres per minute.",
                    question = "How many litres are needed to fill the tank, and how long will the solar pump take?",
                    options = listOf(
                        "11,550 litres; 2 hours 45 minutes (165 min).",
                        "15,400 litres; 3 hours 40 minutes (220 min).",
                        "3,850 litres; 55 minutes.",
                        "11,550 litres; 1 hour 55 minutes (115 min)."
                    ),
                    correctIndex = 0,
                    explanation = "Full volume = (22/7) × 1.4² × 2.5 = 15.4 m³ = 15,400 L. Remaining 75% = 0.75 × 15,400 = 11,550 L. Time = 11,550 ÷ 70 = 165 min = 2 h 45 min."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q3",
                    scenario = "In a circular gear wheel with centre O, points P, Q, R, and S lie on the rim in order with ∠PQR = 108°. A straight drive belt touches the circle as a tangent at P (line TP), while chord PR forms acute angle ∠TPR on the opposite side to S.",
                    question = "Using cyclic quadrilateral, centre-angle, and alternate segment theorems, find ∠PSR, central ∠POR, and tangent-chord angle ∠TPR:",
                    options = listOf(
                        "∠PSR = 72°; ∠POR = 144°; ∠TPR = 72°.",
                        "∠PSR = 108°; ∠POR = 216°; ∠TPR = 54°.",
                        "∠PSR = 72°; ∠POR = 108°; ∠TPR = 36°.",
                        "∠PSR = 82°; ∠POR = 164°; ∠TPR = 82°."
                    ),
                    correctIndex = 0,
                    explanation = "Opposite angles of cyclic quad PQRS sum to 180° -> ∠PSR = 72°. Central angle ∠POR = 2 × 72° = 144°. By the Alternate Segment Theorem, tangent-chord angle ∠TPR equals ∠PSR in the opposite segment = 72°."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q4",
                    scenario = "A roadside maize-roasting vendor in Jinja makes open paper cones of radius 7 cm and vertical height 24 cm (π = 22/7). She buys a large cardboard sheet of area 1.1 m² (11,000 cm²), losing 10% of the sheet area to triangular cutting wastage.",
                    question = "What is the slant height and curved paper area of one cone, and how many complete cones can she cut from the usable sheet?",
                    options = listOf(
                        "l = 25 cm; Area 550 cm²; 18 cones.",
                        "l = 25 cm; Area 550 cm²; 20 cones.",
                        "l = 31 cm; Area 682 cm²; 14 cones.",
                        "l = 25 cm; Area 1,100 cm²; 9 cones."
                    ),
                    correctIndex = 0,
                    explanation = "l = √(7² + 24²) = 25 cm. Cone CSA = (22/7) × 7 × 25 = 550 cm². Usable paper = 0.90 × 11,000 = 9,900 cm². Cones = 9,900 ÷ 550 = 18 cones."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q5",
                    scenario = "In a roof truss over a school hall, a non-right triangle ABC has sides AB = 8 m and AC = 5 m meeting at ∠BAC = 60° (cos 60° = 0.5, sin 60° = 0.866).",
                    question = "Using the Cosine Rule and sine area formula, find the third side BC and the area of △ABC:",
                    options = listOf(
                        "BC = 7 m; Area = 17.32 m².",
                        "BC = 9.4 m; Area = 20.0 m².",
                        "BC = 7 m; Area = 34.64 m².",
                        "BC = 6.2 m; Area = 10.0 m²."
                    ),
                    correctIndex = 0,
                    explanation = "BC² = 8² + 5² - 2(8)(5)cos 60° = 64 + 25 - 40 = 49 -> BC = 7 m. Area = ½(8)(5)sin 60° = 20 × 0.866 = 17.32 m²."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q6",
                    scenario = "A plastic milking bucket is shaped like an inverted frustum of a cone: the original large cone had base radius R = 12 cm and height H = 16 cm, and a smaller similar cone of radius r = 6 cm and height h = 8 cm was sliced off the bottom (take π = 22/7).",
                    question = "What is the exact volume (capacity) of the frustum bucket in cm³?",
                    options = listOf("2,112 cm³", "2,413.7 cm³", "301.7 cm³", "1,810.3 cm³"),
                    correctIndex = 0,
                    explanation = "Large cone V = (1/3)π(12²)(16) = 768π. Small cut cone v = (1/3)π(6²)(8) = 96π. Frustum V = 768π - 96π = 672π = 672 × (22/7) = 96 × 22 = 2,112 cm³."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q7",
                    scenario = "A decorative tent roof in Fort Portal is a right square pyramid with a 12 m × 12 m square base and vertical apex height 8 m.",
                    question = "Find the slant height of each triangular face, the lateral canvas surface area (excluding the floor), and the internal air volume of the pyramid:",
                    options = listOf(
                        "Slant height 10 m; Lateral area 240 m²; Volume 384 m³.",
                        "Slant height 10 m; Lateral area 384 m²; Volume 576 m³.",
                        "Slant height 14.4 m; Lateral area 345.6 m²; Volume 384 m³.",
                        "Slant height 10 m; Lateral area 120 m²; Volume 192 m³."
                    ),
                    correctIndex = 0,
                    explanation = "Centre to edge midpoint = 12/2 = 6 m -> face slant height = √(8² + 6²) = 10 m. Lateral area = 4 × (½ × 12 × 10) = 240 m². Volume = (1/3) × (12×12) × 8 = 384 m³."
                )
            )
        ),
        StudyTopic(
            id = "math_s3_t3",
            subjectId = "math",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Vectors, Matrices & Geometric Transformations",
            competency = "Perform vector operations and position vector proofs, multiply and invert 2×2 matrices to solve systems, and apply reflections, rotations, translations, and enlargements.",
            textbookSource = "NCDC Mathematics Learner's Book S3 (Ch. 7–9) • MK Secondary Math S3",
            summarySections = listOf(
                SummarySection(
                    heading = "Column Vectors, Magnitude & Collinearity",
                    overview = "Vectors capture both magnitude and direction—essential for navigation, resultant forces, and proving parallel or collinear lines.",
                    keyPoints = listOf(
                        "Position vector OP = (x, y)ᵀ; displacement vector AB = OB - OA = b - a.",
                        "Magnitude (length) of v = (x, y)ᵀ is |v| = √(x² + y²).",
                        "Parallel vectors: u = k·v for some scalar k ≠ 0. Collinear points A, B, C satisfy AB = k·BC (parallel AND sharing point B).",
                        "Midpoint M of AB has position vector OM = ½(OA + OB)."
                    ),
                    workedExample = "Given A(1, 2) and B(4, 6), find vector AB and |AB|:\nAB = (4-1, 6-2)ᵀ = (3, 4)ᵀ. |AB| = √(3² + 4²) = 5 units.",
                    ugandaContext = "Pilots at Entebbe adjust aircraft heading vectors against crosswind vectors to maintain true ground tracks."
                ),
                SummarySection(
                    heading = "2×2 Matrices & Transformation Matrices",
                    overview = "Matrices organize multi-item store inventories and encode geometric transformations on the Cartesian plane.",
                    keyPoints = listOf(
                        "Matrix multiplication (Row × Column): For A(m×n) and B(n×p), product AB is defined only if inner dimensions match (n = n), giving m×p.",
                        "Determinant of M = [[a, b], [c, d]] is det(M) = ad - bc. Matrix is singular (has NO inverse) when det(M) = 0.",
                        "Inverse: M⁻¹ = [1 / (ad - bc)] × [[d, -b], [-c, a]] (swap main diagonal, negate other diagonal).",
                        "Key 2×2 transformations (multiply M × [x, y]ᵀ): Identity [[1,0],[0,1]]; Reflection in x-axis [[1,0],[0,-1]], in y-axis [[-1,0],[0,1]], in y=x [[0,1],[1,0]]; Rotation +90° anticlockwise [[0,-1],[1,0]], -90° clockwise [[0,1],[-1,0]], 180° [[-1,0],[0,-1]]; Enlargement scale k: [[k,0],[0,k]] (Area scales by |det(M)| = k²)."
                    ),
                    workedExample = "Store revenue matrix: Shop sells [40 books, 25 pens] at prices [3,000, 1,000]ᵀ -> Total = 40(3,000) + 25(1,000) = UGX 145,000.",
                    ugandaContext = "Supermarkets and agricultural cooperatives represent multi-branch stock × unit-price calculations cleanly using matrices."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Displacement Vector AB", "OB - OA; directed line segment from A to B."),
                KeyTerm("Singular Matrix", "A square matrix whose determinant ad - bc = 0 and therefore has no inverse."),
                KeyTerm("Collinear Points", "Three or more points lying on the same straight line (AB = k·BC)."),
                KeyTerm("Determinant & Area Scale", "For transformation matrix M, Image Area = |det(M)| × Object Area.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s3_t3_q1",
                    scenario = "A medical supply drone in Kalangala tracks coordinates (1 unit = 1 km) from clinic A(2, 1) to hub B(5, 5) and onward to island post C(11, 13).",
                    question = "Compute displacement vectors AB and BC, explain why A, B, and C are collinear, and find total straight-line distance AC:",
                    options = listOf(
                        "AB = (3, 4)ᵀ, BC = (6, 8)ᵀ = 2·AB (parallel sharing B, so collinear); AC = 15 km.",
                        "AB = (3, 4)ᵀ, BC = (6, 8)ᵀ (perpendicular at B); AC = 11.2 km.",
                        "AB = (7, 6)ᵀ, BC = (16, 18)ᵀ; AC = 25 km.",
                        "AB = (3, 4)ᵀ, BC = (11, 13)ᵀ; AC = 17 km."
                    ),
                    correctIndex = 0,
                    explanation = "AB = (5-2, 5-1)ᵀ = (3, 4)ᵀ (|AB|=5). BC = (11-5, 13-5)ᵀ = (6, 8)ᵀ = 2(3, 4)ᵀ = 2·AB (|BC|=10). Because BC is a scalar multiple of AB and shares point B, A-B-C are collinear with AC = 5 + 10 = 15 km."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q2",
                    scenario = "A poultry cooperative in Wakiso tracks sales in matrix S = [[20, 15], [30, 10]] (rows = Mon, Tue; columns = egg trays, broilers) and unit price vector P = [12,000, 20,000]ᵀ. Operating costs absorb 75% of total 2-day revenue.",
                    question = "Using matrix multiplication S × P, what is the combined 2-day gross revenue and the net profit (25% of gross)?",
                    options = listOf(
                        "Mon UGX 540,000, Tue UGX 560,000; Gross UGX 1,100,000; Net Profit UGX 275,000.",
                        "Mon UGX 440,000, Tue UGX 500,000; Gross UGX 940,000; Net Profit UGX 235,000.",
                        "Mon UGX 540,000, Tue UGX 460,000; Gross UGX 1,000,000; Net Profit UGX 250,000.",
                        "Mon UGX 600,000, Tue UGX 560,000; Gross UGX 1,160,000; Net Profit UGX 290,000."
                    ),
                    correctIndex = 0,
                    explanation = "Mon = 20(12k)+15(20k) = 540k; Tue = 30(12k)+10(20k) = 560k. Combined gross = UGX 1,100,000. Net profit = 25% × 1,100,000 = UGX 275,000."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q3",
                    scenario = "In a computer graphics studio, transformation matrix M = [[3, 1], [1, 2]] maps a logo triangle of area 6 cm² onto a larger screen image. One image vertex lands at (10, 5), and the designer needs M⁻¹ to recover the original object vertex.",
                    question = "What is the area of the image triangle, and what original vertex (x, y) mapped to (10, 5)?",
                    options = listOf(
                        "Image area 30 cm²; Original vertex (3, 1).",
                        "Image area 36 cm²; Original vertex (2, 4).",
                        "Image area 30 cm²; Original vertex (1, 3).",
                        "Image area 12 cm²; Original vertex (3, 1)."
                    ),
                    correctIndex = 0,
                    explanation = "det(M) = 6 - 1 = 5 -> Image area = 5 × 6 = 30 cm². M⁻¹ = (1/5)[[2, -1], [-1, 3]]. Multiplying M⁻¹ × [10, 5]ᵀ = (1/5)[20 - 5, -10 + 15]ᵀ = (1/5)[15, 5]ᵀ = (3, 1)."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q4",
                    scenario = "A structural engineer analyzes load system [[2, 3], [4, k]] × [x, y]ᵀ = [13, 23]ᵀ. First, she identifies which value of k makes the coefficient matrix singular; then, setting k = 5, she solves the matrix system using the inverse matrix.",
                    question = "Which k makes the matrix singular, and what is the unique solution (x, y) when k = 5?",
                    options = listOf(
                        "Singular at k = 6; When k = 5, (x, y) = (2, 3).",
                        "Singular at k = 8; When k = 5, (x, y) = (3, 2).",
                        "Singular at k = 6; When k = 5, (x, y) = (5, 1).",
                        "Singular at k = 12; When k = 5, (x, y) = (2, 3)."
                    ),
                    correctIndex = 0,
                    explanation = "det = 2k - 12 = 0 -> singular at k = 6. For k = 5, det = 10 - 12 = -2 -> A⁻¹ = (-1/2)[[5, -3], [-4, 2]] × [13, 23]ᵀ = (-1/2)[65-69, -52+46]ᵀ = (-1/2)[-4, -6]ᵀ = (2, 3)."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q5",
                    scenario = "A graphic artist applies two transformations IN ORDER to logo corner P(3, 2): first a +90° anticlockwise rotation R = [[0, -1], [1, 0]], followed by reflection M = [[0, 1], [1, 0]] across the line y = x.",
                    question = "What single combined matrix M × R represents this sequence, and what are the final coordinates P''?",
                    options = listOf(
                        "[[1, 0], [0, -1]] (reflection in x-axis); P'' = (3, -2).",
                        "[[-1, 0], [0, 1]] (reflection in y-axis); P'' = (-3, 2).",
                        "[[0, 1], [-1, 0]] (rotation -90°); P'' = (2, -3).",
                        "[[1, 0], [0, -1]] (reflection in x-axis); P'' = (-2, 3)."
                    ),
                    correctIndex = 0,
                    explanation = "M × R = [[0, 1], [1, 0]] × [[0, -1], [1, 0]] = [[1, 0], [0, -1]] (reflection in x-axis). Applying to (3, 2) gives (3, -2) (check step-by-step: R(3,2)=(-2,3) -> reflect in y=x -> (3,-2))."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q6",
                    scenario = "On a survey map, towers A(3, 6) and B(9, 0) are linked by a straight cable. Maintenance point P lies on segment AB such that AP : PB = 2 : 1.",
                    question = "Using position vectors OP = OA + (2/3)AB, find the coordinates of P:",
                    options = listOf("(5, 4)", "(7, 2)", "(6, 3)", "(8, 1)"),
                    correctIndex = 1,
                    explanation = "AB = (9-3, 0-6)ᵀ = (6, -6)ᵀ. OP = (3, 6)ᵀ + (2/3)(6, -6)ᵀ = (3, 6)ᵀ + (4, -4)ᵀ = (7, 2)ᵀ."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q7",
                    scenario = "A light plane leaving Entebbe flies with airspeed velocity vector p = (100, 140)ᵀ km/h while encountering a steady storm crosswind vector w = (-40, -60)ᵀ km/h. Each unit vector component follows East (x) and North (y).",
                    question = "Find the plane's resultant ground velocity vector r = p + w and its resultant ground speed:",
                    options = listOf(
                        "r = (60, 80)ᵀ; ground speed = 100 km/h.",
                        "r = (140, 200)ᵀ; ground speed = 244.1 km/h.",
                        "r = (60, 80)ᵀ; ground speed = 140 km/h.",
                        "r = (-60, -80)ᵀ; ground speed = 100 km/h."
                    ),
                    correctIndex = 0,
                    explanation = "r = (100 - 40, 140 - 60)ᵀ = (60, 80)ᵀ. Ground speed = |r| = √(60² + 80²) = √(3,600 + 6,400) = √10,000 = 100 km/h."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "math_s4_t1",
            subjectId = "math",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Statistics: Grouped Data, Ogive & Measures of Central Tendency",
            competency = "Organize continuous grouped data into frequency tables, histograms, and cumulative frequency curves (ogives), and determine mean, mode, median, and quartiles.",
            textbookSource = "NCDC Mathematics Learner's Book S4 (Ch. 1–2) • Fountain Secondary Math S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Grouped Mean, Modal Class & Formula Mode/Median",
                    overview = "UNEB UCE Paper 1 & 2 routinely examine grouped continuous data—calculating estimated mean, modal class, mode from histogram/formula, and median from ogive or formula.",
                    keyPoints = listOf(
                        "Grouped Mean: x̄ = Σ(f·x) / Σf, where x is the class midpoint = (Lower + Upper)/2. Assumed mean method: x̄ = A + Σ(f·d)/Σf where d = x - A.",
                        "Class Boundaries: For discrete gaps like 10–19, 20–29, true class boundaries are 9.5–19.5, 19.5–29.5 (class width c = 10).",
                        "Mode from grouped data formula: Mode = L₁ + [d₁ / (d₁ + d₂)] × c, where L₁ is lower boundary of modal class, d₁ = f_m - f_prev, d₂ = f_m - f_next.",
                        "Median from formula: Median = L₁ + [((N/2) - F_prev) / f_m] × c, where N = Σf and F_prev is cumulative frequency before the median class."
                    ),
                    workedExample = "Modal class 20–29 (boundaries 19.5–29.5, c = 10) has f = 18; previous f = 10, next f = 12:\nd₁ = 18 - 10 = 8; d₂ = 18 - 12 = 6.\nMode = 19.5 + (8/(8+6)) × 10 = 19.5 + 5.71 = 25.21.",
                    ugandaContext = "District hospital birth weights, S4 mock exam score distributions, and annual rainfall records in Entebbe are analyzed with grouped statistics."
                ),
                SummarySection(
                    heading = "Histograms & Cumulative Frequency Curves (Ogives)",
                    overview = "Graphical displays visualize distribution peaks and percentiles cleanly without calculation errors.",
                    keyPoints = listOf(
                        "Histogram: Plot Frequency Density (= Frequency ÷ Class Width) on y-axis when class widths vary! Bars touch at TRUE class boundaries with no gaps. Estimate Mode by joining top corners of tallest bar diagonally to corners of adjacent bars.",
                        "Ogive (Cumulative Frequency Curve): Plot Cumulative Frequency (y) against UPPER Class Boundaries (x); anchor start at first lower boundary with CF = 0.",
                        "Reading quartiles from an ogive of N items: Lower Quartile Q₁ at N/4; Median Q₂ at N/2; Upper Quartile Q₃ at 3N/4.",
                        "Interquartile Range (IQR) = Q₃ - Q₁; Semi-interquartile range = (Q₃ - Q₁)/2."
                    ),
                    workedExample = "For N = 60 learners' mock scores: read Q₁ at CF = 15, Median Q₂ at CF = 30, Q₃ at CF = 45. If Q₁ = 48 and Q₃ = 74, IQR = 74 - 48 = 26 marks.",
                    ugandaContext = "School academic committees use ogives to set distinction cut-offs (top 25% above Q₃) and identify learners needing remedial support below Q₁."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Class Boundary", "True continuous edge between adjacent intervals (e.g., 19.5 between 10–19 and 20–29)."),
                KeyTerm("Ogive", "Smooth S-shaped cumulative frequency curve plotted against upper class boundaries."),
                KeyTerm("Interquartile Range", "Difference between upper quartile (75th percentile) and lower quartile (25th percentile): Q₃ - Q₁."),
                KeyTerm("Modal Class", "Class interval having the highest frequency (or highest frequency density if widths differ).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s4_t1_q1",
                    scenario = "A paediatric outreach nurse in Mbale records the birth weights of 40 newborns and plots an ogive. From the curve, she reads Lower Quartile Q₁ = 2.6 kg, Median Q₂ = 3.2 kg, and Upper Quartile Q₃ = 3.8 kg.",
                    question = "Which cumulative frequency positions locate Q₁ and Q₃, what is the semi-interquartile range, and how many newborns weigh at least 3.8 kg?",
                    options = listOf(
                        "CF = 10 and CF = 30; Semi-IQR = 0.6 kg; 10 newborns (25%).",
                        "CF = 10 and CF = 30; Semi-IQR = 1.2 kg; 30 newborns (75%).",
                        "CF = 20 and CF = 30; Semi-IQR = 0.6 kg; 10 newborns (25%).",
                        "CF = 10 and CF = 40; Semi-IQR = 0.3 kg; 4 newborns (10%)."
                    ),
                    correctIndex = 0,
                    explanation = "For N = 40, Q₁ is at N/4 = 10 and Q₃ at 3N/4 = 30. Semi-IQR = (3.8 - 2.6)/2 = 0.6 kg. Above Q₃ lies 40 - 30 = 10 newborns (top 25%)."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q2",
                    scenario = "In a Chemistry test for 50 S4 learners grouped into 10–19, 20–29, 30–39, 40–49, the modal & median class is 30–39 (frequency 16). The class below (20–29) has frequency 10, the class above (40–49) has frequency 12, and cumulative frequency BEFORE 30–39 is 18.",
                    question = "Using grouped interpolation formulas, calculate BOTH the Mode and the Median to 2 decimal places:",
                    options = listOf(
                        "Mode = 35.50; Median = 33.88.",
                        "Mode = 34.50; Median = 33.88.",
                        "Mode = 35.50; Median = 34.50.",
                        "Mode = 36.00; Median = 31.38."
                    ),
                    correctIndex = 0,
                    explanation = "L₁ = 29.5, c = 10. Mode = 29.5 + [(16-10)/((16-10)+(16-12))]×10 = 29.5 + (6/10)×10 = 35.50. Median (N/2 = 25) = 29.5 + [(25 - 18)/16]×10 = 29.5 + 4.375 = 33.88."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q3",
                    scenario = "An agronomist records weekly maize yields (kg) in a grouped frequency table: 0–9 (f = 4), 10–19 (f = k), and 20–29 (f = 6). The exact grouped estimated mean is 15.5 kg, and the missing middle frequency k must be determined algebraically.",
                    question = "Solve for the missing frequency k:",
                    options = listOf("k = 8", "k = 10", "k = 12", "k = 15"),
                    correctIndex = 1,
                    explanation = "Midpoints: 4.5, 14.5, 24.5. Mean = [4(4.5) + 14.5k + 6(24.5)] / (10 + k) = 15.5 -> (165 + 14.5k) = 15.5(10 + k) = 155 + 15.5k -> k = 10."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q4",
                    scenario = "When constructing an ogive of learner heights (140–149, 150–159, 160–169 cm), a candidate plots points at class midpoints (144.5, 154.5, 164.5) and starts the curve at (144.5, 0). Meanwhile, the scholarship rule awards awards to the tallest 15% of 80 learners.",
                    question = "How must the plotting error be corrected, and at what vertical cumulative frequency does the top-15% height threshold sit?",
                    options = listOf(
                        "Plot cumulative frequencies at UPPER class boundaries (149.5, 159.5, 169.5) anchored at (139.5, 0); read threshold at CF = 68 (85th percentile).",
                        "Plot at lower boundaries anchored at (140, 0); read threshold at CF = 12.",
                        "Plot midpoints anchored at (139.5, 0); read threshold at CF = 60.",
                        "Plot frequency density on the x-axis; read threshold at CF = 68."
                    ),
                    correctIndex = 0,
                    explanation = "Ogives always plot CF against upper class boundaries anchored at the first lower boundary (139.5, 0). The tallest 15% of 80 is the top 12 learners, so the cut-off sits at CF = 80 - 12 = 68."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q5",
                    scenario = "A Kampala researcher draws a histogram of commute times with UNEQUAL class widths: 0–10 min (f = 20), 10–30 min (f = 30), and 30–35 min (f = 15). A student claims 10–30 min will be the tallest bar because 30 is the highest frequency.",
                    question = "Compute all three frequency densities to verify which interval actually forms the tallest bar:",
                    options = listOf(
                        "FDs are 2.0, 1.5, and 3.0 -> 30–35 min is the tallest bar!",
                        "FDs are 2.0, 1.5, and 3.0 -> 10–30 min is the tallest bar.",
                        "FDs are 20, 30, and 15 -> 10–30 min is the tallest bar.",
                        "FDs are 0.5, 0.67, and 0.33 -> 10–30 min is the tallest bar."
                    ),
                    correctIndex = 0,
                    explanation = "Frequency Density = Frequency ÷ Width: (0–10): 20/10 = 2.0; (10–30): 30/20 = 1.5; (30–35): 15/5 = 3.0. Thus 30–35 min has the tallest bar!"
                ),
                QuizQuestion(
                    id = "math_s4_t1_q6",
                    scenario = "Using an assumed mean A = 54.5 for 40 mock Biology scores, an analyst computes Σ(f · d) = -120 where d = x - A.",
                    question = "What is the exact estimated mean score of the 40 learners?",
                    options = listOf("51.5", "53.0", "57.5", "52.0"),
                    correctIndex = 0,
                    explanation = "Mean = A + Σ(f·d)/Σf = 54.5 + (-120 / 40) = 54.5 - 3.0 = 51.5."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q7",
                    scenario = "In S4 mock Mathematics, Stream A (30 learners) achieved a mean score of 64%, while Stream B (20 learners) achieved a mean score of 74%. A prefect averages 64 and 74 to report a school mean of 69%.",
                    question = "Why is 69% incorrect, and what is the true weighted mean across all 50 learners?",
                    options = listOf(
                        "Streams have unequal sizes; true combined mean = (30×64 + 20×74) ÷ 50 = 68%.",
                        "True combined mean = (20×64 + 30×74) ÷ 50 = 70%.",
                        "69% is correct whenever both means are even numbers.",
                        "True combined mean = (64 + 74) ÷ 50 = 2.76%."
                    ),
                    correctIndex = 0,
                    explanation = "Weighted mean = Total Marks ÷ Total Learners = (1,920 + 1,480) ÷ 50 = 3,400 ÷ 50 = 68%."
                )
            )
        ),
        StudyTopic(
            id = "math_s4_t2",
            subjectId = "math",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Probability & Linear Programming Optimization",
            competency = "Calculate theoretical and tree-diagram probabilities for combined events, and formulate and solve 2-variable linear programming optimization problems.",
            textbookSource = "NCDC Mathematics Learner's Book S4 (Ch. 3–4) • Baroque Secondary Math S4",
            summarySections = listOf(
                SummarySection(
                    heading = "Combined Probability, Tree Diagrams & Replacement",
                    overview = "Probability quantifies risk in weather, medical testing, and quality control. Tree diagrams keep 'with replacement' vs 'without replacement' cases crystal clear.",
                    keyPoints = listOf(
                        "0 ≤ P(E) ≤ 1; Complement: P(not E) = 1 - P(E).",
                        "Mutually exclusive events (cannot happen together): P(A or B) = P(A) + P(B). General Addition Law: P(A ∪ B) = P(A) + P(B) - P(A ∩ B).",
                        "Independent events (e.g., drawing WITH replacement): P(A and B) = P(A) × P(B). Multiply probabilities along branches; add probabilities across qualifying end branches.",
                        "Conditional / Without replacement: Reduce both numerator and denominator by 1 on the second draw if the first item is not put back!"
                    ),
                    workedExample = "A bag has 4 red and 6 blue pens. Two pens are drawn WITHOUT replacement. Probability both are different colours:\nP(RB) + P(BR) = (4/10 × 6/9) + (6/10 × 4/9) = 24/90 + 24/90 = 48/90 = 8/15.",
                    ugandaContext = "Agronomists assess drought risk across two rainy seasons and factories test defective bottle batches using tree diagrams."
                ),
                SummarySection(
                    heading = "Linear Programming (Graphical Optimization)",
                    overview = "Linear Programming is a hallmark UNEB Paper 2 Section B topic: turning resource constraints (money, time, land, capacity) into shaded graphs to maximize profit or minimize cost.",
                    keyPoints = listOf(
                        "Step 1: Define variables (let x = number of..., y = number of...; remember x ≥ 0, y ≥ 0).",
                        "Step 2: Write inequalities: 'at most / cannot exceed' -> ≤; 'at least / minimum' -> ≥; 'more x than y' -> x > y.",
                        "Step 3: Draw boundary lines (solid for ≤/≥, dashed for </>) and shade OUT unwanted regions (or shade feasible region clearly and label R).",
                        "Step 4: Evaluate the Objective Function (e.g., Profit P = ax + by) at EVERY integer corner vertex of the feasible region R to find the maximum/minimum!"
                    ),
                    workedExample = "A tailor makes x shirts (profit 12,000) and y trousers (profit 20,000) with x + y ≤ 10 and x ≥ 2, y ≥ 3. At corner (7, 3): P = 84,000 + 60,000 = 144,000; at corner (2, 8): P = 24,000 + 160,000 = UGX 184,000 (Maximum!).",
                    ugandaContext = "Transport companies choosing between coasters and minibuses, and bakeries balancing bread loaves vs cakes under flour and oven limits apply linear programming."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Feasible Region", "The polygon on a graph where all inequality constraints are simultaneously satisfied."),
                KeyTerm("Objective Function", "Linear profit or cost formula P = ax + by maximized or minimized at feasible vertices."),
                KeyTerm("Without Replacement", "Sequential sampling where chosen items are not returned, changing second-stage probabilities."),
                KeyTerm("Mutually Exclusive", "Events that cannot occur simultaneously so P(A ∩ B) = 0.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s4_t2_q1",
                    scenario = "A school kitchen in Jinja buys x bags of beans and y bags of maize flour. Store capacity allows at most 45 bags total; maize flour bags must be at least twice bean bags; and at least 5 bags of beans are required. Beans feed 50 learners/bag and maize feeds 35 learners/bag.",
                    question = "Write the constraint system, identify the feasible corner where beans are maximized (x + y = 45 meets y = 2x), and compute learners fed there:",
                    options = listOf(
                        "x+y ≤ 45, y ≥ 2x, x ≥ 5; Corner (15, 30); feeds 1,800 learners.",
                        "x+y ≥ 45, x ≥ 2y, x ≥ 5; Corner (30, 15); feeds 2,025 learners.",
                        "x+y ≤ 45, y ≤ 2x, x ≥ 5; Corner (15, 30); feeds 1,575 learners.",
                        "x+y ≤ 45, y ≥ 2x, x ≥ 5; Corner (5, 40); feeds 1,650 learners."
                    ),
                    correctIndex = 0,
                    explanation = "Constraints: x+y ≤ 45, y ≥ 2x, x ≥ 5. Solving x + 2x = 45 gives corner (15, 30), feeding 50(15) + 35(30) = 750 + 1,050 = 1,800 learners."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q2",
                    scenario = "In a quality-control crate at a Lira sunflower-oil mill, there are 5 full-weight bottles and 3 underweight bottles. An inspector selects 2 bottles sequentially WITHOUT replacement.",
                    question = "What is the probability that AT LEAST ONE of the two picked bottles is underweight?",
                    options = listOf("3/28", "5/14", "9/14", "15/28"),
                    correctIndex = 2,
                    explanation = "Complement method: P(both full) = (5/8) × (4/7) = 20/56 = 5/14. Therefore P(at least one underweight) = 1 - 5/14 = 9/14."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q3",
                    scenario = "A school excursion needs to transport AT LEAST 144 learners using x coasters (30 seats each, hire UGX 400,000) and y taxis (14 seats each, hire UGX 250,000), subject to driver limit x + y ≤ 8 and at least 2 taxis (y ≥ 2). Evaluate valid vertices A(2, 6), B(4, 2), and C(5, 2).",
                    question = "Which vertex satisfies ALL capacity and vehicle constraints while MINIMIZING hire cost?",
                    options = listOf(
                        "B(4, 2) carrying 148 learners at UGX 2,100,000.",
                        "A(2, 6) carrying 144 learners at UGX 2,300,000.",
                        "C(5, 2) carrying 178 learners at UGX 2,500,000.",
                        "(5, 0) carrying 150 learners at UGX 2,000,000."
                    ),
                    correctIndex = 0,
                    explanation = "(5, 0) violates y ≥ 2. Valid vertices: A(2,6) -> 144 seats, 2.3M; B(4,2) -> 120+28=148 seats, 4(400k)+2(250k) = 2.1M; C(5,2) -> 178 seats, 2.5M. Minimum valid cost is B(4, 2) at UGX 2,100,000."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q4",
                    scenario = "In a highland weather forecast for Kabale, the probability of rain on Saturday is 0.4. Because soil moisture lingers, if it rains on Saturday the probability of rain on Sunday rises to 0.6; if Saturday is dry, the probability of rain on Sunday is only 0.2.",
                    question = "Using a conditional tree diagram, what is the probability that it rains on EXACTLY ONE of the two weekend days?",
                    options = listOf("0.28", "0.24", "0.36", "0.52"),
                    correctIndex = 0,
                    explanation = "P(Rain Sat & Dry Sun) = 0.4 × (1 - 0.6) = 0.16. P(Dry Sat & Rain Sun) = 0.6 × 0.2 = 0.12. Sum = 0.16 + 0.12 = 0.28."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q5",
                    scenario = "On grid paper, a learner graphs the strict linear inequality 2x + 3y > 6 by drawing a solid boundary line through (3, 0) and (0, 2) and shading the region containing the origin (0, 0) as wanted.",
                    question = "Identify BOTH graphing mistakes made by the learner:",
                    options = listOf(
                        "Boundary must be DASHED (strict '>'), and testing (0, 0) gives 0 > 6 (false), so the unwanted region below the line contains (0, 0) while the wanted region is ABOVE the dashed line.",
                        "Boundary must be solid, and (0, 0) satisfies 0 > 6.",
                        "Only x-intercept (3, 0) is needed, and lines must always be vertical.",
                        "Strict inequalities are only graphed on number lines, never 2D grids."
                    ),
                    correctIndex = 0,
                    explanation = "Strict '>' excludes boundary points (requiring a dashed line), and substituting (0, 0) gives 0 > 6 (false), meaning the feasible side lies on the opposite side of the line from the origin."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q6",
                    scenario = "A raffle box in Gulu holds 3 red, 4 blue, and 3 green identical pens. Two pens are drawn at random one after another WITHOUT replacement.",
                    question = "What is the probability that BOTH drawn pens are the SAME colour?",
                    options = listOf("4/15", "17/50", "2/15", "11/15"),
                    correctIndex = 0,
                    explanation = "P(RR)+P(BB)+P(GG) = (3/10×2/9) + (4/10×3/9) + (3/10×2/9) = (6 + 12 + 6)/90 = 24/90 = 4/15."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q7",
                    scenario = "A bakery makes x loaves of bread (profit UGX 1,500 each) and y cakes (profit UGX 4,000 each). Constraints are x + 2y ≤ 60, x + y ≤ 40, x ≥ 10, y ≥ 5. Corner vertices of the feasible polygon include (10, 5), (35, 5), (20, 20), and (10, 25).",
                    question = "Which feasible production mix maximizes total profit, and what is that maximum profit?",
                    options = listOf(
                        "(10 loaves, 25 cakes); Profit UGX 115,000.",
                        "(20 loaves, 20 cakes); Profit UGX 110,000.",
                        "(35 loaves, 5 cakes); Profit UGX 72,500.",
                        "(10 loaves, 25 cakes); Profit UGX 125,000."
                    ),
                    correctIndex = 0,
                    explanation = "Evaluate P = 1,500x + 4,000y: (10,5)->35k; (35,5)->72.5k; (20,20)->30k+80k=110k; (10,25)->15k+100k=UGX 115,000 (Max)."
                )
            )
        ),
        StudyTopic(
            id = "math_s4_t3",
            subjectId = "math",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Kinematics, Calculus Intro, Lines/Planes in 3D & UCE Synthesis",
            competency = "Analyze motion graphs and elementary rates of change, compute angles between lines and planes in 3D solids, and integrate multi-topic skills for UNEB UCE competency problems.",
            textbookSource = "NCDC Mathematics Learner's Book S4 (Ch. 5–6) • MK UCE Competency Mathematics",
            summarySections = listOf(
                SummarySection(
                    heading = "Velocity-Time Graphs & Rates of Change",
                    overview = "Motion graphs connect Algebra, Geometry, and Physics, testing acceleration, deceleration, and total distance covered.",
                    keyPoints = listOf(
                        "On a Velocity-Time (v–t) graph: Gradient = Acceleration (m/s²); Negative gradient = Deceleration/Retardation; Flat line = Constant velocity.",
                        "Area under a v–t graph = Total Distance travelled (usually split into triangles, rectangles, and trapeziums).",
                        "Average Speed = Total Distance ÷ Total Time.",
                        "Basic rate of change (gradient of curve at a point): draw a tangent line at x = a and compute rise/run (or differentiate polynomial y = axⁿ -> dy/dx = naxⁿ⁻¹)."
                    ),
                    workedExample = "A taxi accelerates uniformly from rest to 20 m/s in 10 s, cruises at 20 m/s for 30 s, then brakes to rest in 5 s.\nTotal distance = Trapezium area = ½(30 + 45) × 20 = 750 m. Average speed = 750/45 = 16.7 m/s.",
                    ugandaContext = "Analyzing express bus acceleration along the Entebbe Expressway or braking distances before zebra crossings integrates kinematics with road safety."
                ),
                SummarySection(
                    heading = "3D Geometry: Lines, Planes & Multi-Topic UCE Synthesis",
                    overview = "UCE Section B tasks frequently ask learners to calculate diagonal lengths and angles of inclination inside rectangular boxes, roofs, and pyramids.",
                    keyPoints = listOf(
                        "Space diagonal of a cuboid (l × w × h): d = √(l² + w² + h²).",
                        "Angle between a line AB and a base plane: Drop a perpendicular from B onto the base at C; the projection is AC, and the angle is ∠BAC (use tan θ = BC / AC).",
                        "Angle between two planes: Identify their common line of intersection, draw lines in EACH plane perpendicular to the intersection at the same point, then find the angle between those two lines.",
                        "UCE Exam Strategy: Always draw clear 2D cross-section right triangles extracted from the 3D sketch before applying Pythagoras or SOHCAHTOA."
                    ),
                    workedExample = "Cuboid classroom block 8 m × 6 m × 5 m: Base diagonal = √(8² + 6²) = 10 m. Angle of space diagonal with floor: tan θ = 5 / 10 = 0.5 -> θ = 26.6°.",
                    ugandaContext = "Carpenters pitching corrugated-iron gable roofs and crane operators lifting steel trusses on Kampala building sites apply 3D projections daily."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Area Under v–t Graph", "Total distance covered during a journey, calculated by triangles/trapeziums under the speed curve."),
                KeyTerm("Projection of a Line", "Shadow of a slant line cast perpendicularly onto a flat plane."),
                KeyTerm("Space Diagonal", "Longest straight line connecting opposite corners through the interior of a 3D cuboid: √(l² + w² + h²)."),
                KeyTerm("Average Speed", "Total distance divided by total elapsed time (including stops).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "math_s4_t3_q1",
                    scenario = "A school bus in Mbarara starts from rest, accelerates uniformly to 24 m/s in 8 s, cruises at constant 24 m/s for 20 s, and decelerates uniformly to rest in 4 s.",
                    question = "Find the final retardation (deceleration magnitude), total distance travelled, and overall average speed over the 32-second journey:",
                    options = listOf(
                        "Retardation 6 m/s²; Distance 624 m; Average speed 19.5 m/s.",
                        "Retardation 3 m/s²; Distance 768 m; Average speed 24.0 m/s.",
                        "Retardation 6 m/s²; Distance 528 m; Average speed 16.5 m/s.",
                        "Retardation 4 m/s²; Distance 624 m; Average speed 18.0 m/s."
                    ),
                    correctIndex = 0,
                    explanation = "Retardation = 24/4 = 6 m/s². Distance = Trapezium area = ½(20 + 32) × 24 = 26 × 24 = 624 m. Average speed = 624 ÷ 32 = 19.5 m/s."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q2",
                    scenario = "A rectangular steel equipment trunk measures 120 cm long, 90 cm wide, and 80 cm high. A technician needs to know the longest internal space diagonal AND the angle it makes with the flat rectangular base floor (tan 28.1° ≈ 8/15).",
                    question = "What is the internal space diagonal length and its angle of inclination to the base floor?",
                    options = listOf(
                        "Diagonal 170 cm; Angle ≈ 28.1°.",
                        "Diagonal 150 cm; Angle ≈ 36.9°.",
                        "Diagonal 170 cm; Angle ≈ 61.9°.",
                        "Diagonal 185 cm; Angle ≈ 28.1°."
                    ),
                    correctIndex = 0,
                    explanation = "Base diagonal = √(120² + 90²) = 150 cm. Space diagonal = √(150² + 80²) = √28,900 = 170 cm. Angle with base: tan θ = height/base_diag = 80/150 = 8/15 -> θ ≈ 28.1°."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q3",
                    scenario = "A right pyramid has a square base ABCD of side 6 cm and vertical apex V positioned 4 cm directly above base centre O.",
                    question = "Calculate BOTH the angle of inclination of a triangular face to the base (tan 53.1° ≈ 4/3) and the length of a slant edge VA (to 2 decimal places):",
                    options = listOf(
                        "Face angle 53.1°; Slant edge VA = 5.83 cm (√34).",
                        "Face angle 36.9°; Slant edge VA = 5.00 cm.",
                        "Face angle 53.1°; Slant edge VA = 7.21 cm (√52).",
                        "Face angle 45.0°; Slant edge VA = 5.83 cm."
                    ),
                    correctIndex = 0,
                    explanation = "Face inclination: centre to edge midpoint = 3 cm -> tan θ = 4/3 -> θ = 53.1°. Half base diagonal AO = √(3² + 3²) = √18 -> Slant edge VA = √(4² + 18) = √34 ≈ 5.83 cm."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q4",
                    scenario = "A coffee cooperative models monthly profit P(x) = -x² + 12x - 20 (in hundred thousand UGX), where x is the price tier.",
                    question = "Find the break-even price tiers (where P(x) = 0) AND the maximum possible monthly profit:",
                    options = listOf(
                        "Break-even at x = 2 and x = 10; Maximum profit UGX 1,600,000 (at x = 6).",
                        "Break-even at x = 4 and x = 5; Maximum profit UGX 2,000,000.",
                        "Break-even at x = 2 and x = 10; Maximum profit UGX 1,200,000.",
                        "Break-even at x = 1 and x = 20; Maximum profit UGX 1,600,000."
                    ),
                    correctIndex = 0,
                    explanation = "Set -x² + 12x - 20 = 0 -> (x - 2)(x - 10) = 0 -> x = 2 or 10. Completing the square: -(x - 6)² + 16 -> max = 16 hundred thousand = UGX 1,600,000 at x = 6."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q5",
                    scenario = "In a water-tank draining experiment, water height h (cm) at time t (seconds) is modeled by h(t) = 3t² - 2t + 5.",
                    question = "Compare the INSTANTANEOUS rate of change dh/dt at t = 4 s against the AVERAGE rate of change between t = 1 s and t = 4 s:",
                    options = listOf(
                        "Instantaneous = 22 cm/s; Average = 13 cm/s.",
                        "Instantaneous = 24 cm/s; Average = 15 cm/s.",
                        "Instantaneous = 13 cm/s; Average = 22 cm/s.",
                        "Instantaneous = 45 cm/s; Average = 13 cm/s."
                    ),
                    correctIndex = 0,
                    explanation = "dh/dt = 6t - 2 -> at t=4, dh/dt = 6(4) - 2 = 22 cm/s. Average rate = [h(4) - h(1)]/(4 - 1) = [(48-8+5) - (3-2+5)]/3 = (45 - 6)/3 = 13 cm/s."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q6",
                    scenario = "Along the Entebbe Expressway, Van A passes a checkpoint at a constant speed of 15 m/s. At that exact instant (t = 0), Patrol Car B starts from rest at the checkpoint and accelerates uniformly at 2 m/s² in the same direction (distance s = ½at²).",
                    question = "After how many seconds does Patrol Car B catch up with Van A, and how far past the checkpoint do they meet?",
                    options = listOf(
                        "t = 15 s; distance = 225 m.",
                        "t = 7.5 s; distance = 112.5 m.",
                        "t = 30 s; distance = 450 m.",
                        "t = 15 s; distance = 300 m."
                    ),
                    correctIndex = 0,
                    explanation = "Van distance = 15t. Patrol car distance = ½(2)t² = t². Equating: t² = 15t -> t = 15 s (since t > 0). Distance = 15 × 15 = 225 m."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q7",
                    scenario = "A triangular prism camp tent has a flat rectangular base 6 m wide and 8 m long. Its symmetric central ridge runs the full 8 m length at vertical height 4 m directly above the midline of the 6 m width.",
                    question = "Find the angle each sloping canvas roof plane makes with the ground (tan 53.1° ≈ 4/3) and the total canvas area covering BOTH roof slopes:",
                    options = listOf(
                        "Angle 53.1°; Total roof canvas = 80 m².",
                        "Angle 36.9°; Total roof canvas = 64 m².",
                        "Angle 53.1°; Total roof canvas = 40 m².",
                        "Angle 45.0°; Total roof canvas = 96 m²."
                    ),
                    correctIndex = 0,
                    explanation = "Horizontal half-width = 6/2 = 3 m, height = 4 m -> tan θ = 4/3 -> θ = 53.1°. Slant roof width = √(3² + 4²) = 5 m. Both roof panels = 2 × (5 m × 8 m) = 80 m²."
                )
            )
        )
    )
}
