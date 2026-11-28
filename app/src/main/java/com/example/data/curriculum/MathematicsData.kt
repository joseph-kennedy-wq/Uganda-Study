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
                    scenario = "At a URA border post in Malaba, an electronic scanner encodes cargo lot numbers in Base 5 before converting them to Base 10 for the manifest. A container arrives stamped '234₅'.",
                    question = "What denary (Base 10) lot number appears on the manifest?",
                    options = listOf("59₁₀", "69₁₀", "74₁₀", "234₁₀"),
                    correctIndex = 1,
                    explanation = "234₅ = 2×5² + 3×5¹ + 4×5⁰ = 2(25) + 3(5) + 4(1) = 50 + 15 + 4 = 69₁₀."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q2",
                    scenario = "From Entebbe stage, an express van departs every 24 minutes and a coastal bus departs every 36 minutes. Both vehicles leave together at 7:30 a.m.",
                    question = "At what exact time will the van and bus next depart together?",
                    options = listOf("8:18 a.m.", "8:42 a.m.", "9:06 a.m.", "9:30 a.m."),
                    correctIndex = 1,
                    explanation = "LCM(24, 36): 24 = 2³×3, 36 = 2²×3² -> LCM = 2³×3² = 72 minutes (1 hr 12 min). 7:30 a.m. + 1 hr 12 min = 8:42 a.m."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q3",
                    scenario = "A Senior 1 agriculture club in Lira harvested 72 kg of groundnuts and 108 kg of simsim. They want to pack them separately into identical sacks of the LARGEST possible mass without mixing.",
                    question = "What is the maximum mass of each sack, and how many sacks will be filled altogether?",
                    options = listOf(
                        "18 kg per sack; 10 sacks total",
                        "36 kg per sack; 5 sacks total",
                        "12 kg per sack; 15 sacks total",
                        "24 kg per sack; 8 sacks total"
                    ),
                    correctIndex = 1,
                    explanation = "HCF(72, 108) = 36 kg. Groundnuts take 72÷36 = 2 sacks and simsim takes 108÷36 = 3 sacks -> 5 sacks total."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q4",
                    scenario = "An automated cold-room at a milk collection centre in Mbarara records temperatures relative to 0 °C. At midnight it was -6 °C; by 4:00 a.m. the cooling unit dropped it by a further 5 °C, then during defrosting at noon it rose by 9 °C.",
                    question = "What was the cold-room temperature at noon?",
                    options = listOf("-20 °C", "-2 °C", "+2 °C", "+8 °C"),
                    correctIndex = 1,
                    explanation = "Starting at -6 °C: dropping 5 °C gives -6 - 5 = -11 °C; rising 9 °C gives -11 + 9 = -2 °C."
                ),
                QuizQuestion(
                    id = "math_s1_t1_q5",
                    scenario = "A computer science learner is testing binary addition on a 4-bit adder circuit using two sensor readings: 1011₂ and 110₂.",
                    question = "What is the binary sum 1011₂ + 110₂?",
                    options = listOf("1111₂", "10001₂", "10101₂", "11001₂"),
                    correctIndex = 1,
                    explanation = "1011₂ = 11₁₀ and 110₂ = 6₁₀; 11 + 6 = 17₁₀ = 16 + 1 = 10001₂ (or add columnwise carrying 2s)."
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
                    scenario = "During a back-to-school clearance in Kampala, a bookshop reduces the price of a scientific calculator by 15%, selling it to Amina for UGX 51,000.",
                    question = "What was the original marked price of the calculator before the 15% discount?",
                    options = listOf("UGX 58,650", "UGX 60,000", "UGX 62,500", "UGX 66,000"),
                    correctIndex = 1,
                    explanation = "85% of the marked price = UGX 51,000. Therefore Original Price = 51,000 ÷ 0.85 = UGX 60,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q2",
                    scenario = "Three youth in Mbale—Kato, Sarah, and Okot—jointly supply honey to a supermarket. The ratio of Kato's jars to Sarah's is 2 : 3, and Sarah's to Okot's is 4 : 5. They share a profit of UGX 700,000 in this combined ratio.",
                    question = "How much profit does Okot receive?",
                    options = listOf("UGX 160,000", "UGX 240,000", "UGX 300,000", "UGX 350,000"),
                    correctIndex = 2,
                    explanation = "Equalizing Sarah to LCM(3,4)=12: K:S = 8:12, S:O = 12:15 -> K:S:O = 8:12:15. Total parts = 35. Okot = (15/35) × 700,000 = UGX 300,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q3",
                    scenario = "Ten masons are hired to pave a school courtyard in 12 days. After working for 4 days, 2 masons fall ill and stop working.",
                    question = "How many MORE days will the remaining 8 masons need to finish the remaining work?",
                    options = listOf("8 days", "10 days", "12 days", "15 days"),
                    correctIndex = 1,
                    explanation = "Total work = 10 × 12 = 120 mason-days. Completed in 4 days = 10 × 4 = 40. Remaining = 80 mason-days ÷ 8 masons = 10 days."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q4",
                    scenario = "In a school farm budget, 2/5 of the money is spent on seeds, 1/3 of the REMAINDER on fertilizer, and the remaining UGX 120,000 on hoes.",
                    question = "What was the total school farm budget?",
                    options = listOf("UGX 240,000", "UGX 300,000", "UGX 360,000", "UGX 450,000"),
                    correctIndex = 1,
                    explanation = "After 2/5 on seeds, 3/5 remains. Fertilizer uses (1/3)×(3/5) = 1/5. Remaining fraction = 3/5 - 1/5 = 2/5 = UGX 120,000 -> Total = 120,000 × 5/2 = UGX 300,000."
                ),
                QuizQuestion(
                    id = "math_s1_t2_q5",
                    scenario = "A carpentry workshop uses a gear ratio whose exact multiplier equals the recurring decimal 0.454545...",
                    question = "Express 0.454545... as a fraction in simplest form:",
                    options = listOf("9/20", "5/11", "45/99", "4/9"),
                    correctIndex = 1,
                    explanation = "Let x = 0.4545... -> 100x = 45.4545... -> 99x = 45 -> x = 45/99 = 5/11."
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
                    scenario = "In an S1 survey of 45 learners in Mukono about breakfast drinks, 28 drink Tea, 24 drink Porridge, and 6 drink neither.",
                    question = "How many learners drink BOTH Tea and Porridge, and how many drink Tea ONLY?",
                    options = listOf(
                        "13 drink both; 15 drink Tea only",
                        "7 drink both; 21 drink Tea only",
                        "11 drink both; 17 drink Tea only",
                        "19 drink both; 9 drink Tea only"
                    ),
                    correctIndex = 0,
                    explanation = "(28 - x) + x + (24 - x) + 6 = 45 -> 58 - x = 45 -> x = 13 drink both. Tea only = 28 - 13 = 15."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q2",
                    scenario = "A mason in Wakiso is laying identical regular polygonal pavers around a garden fountain. Each interior angle of a paver measures 135°.",
                    question = "How many sides does each paver have?",
                    options = listOf("6 sides", "8 sides", "9 sides", "10 sides"),
                    correctIndex = 1,
                    explanation = "Exterior angle = 180° - 135° = 45°. Number of sides n = 360° ÷ 45° = 8 sides (regular octagon)."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q3",
                    scenario = "A school farm plot in Tororo is shaped like a trapezium with parallel fences measuring 24 m and 36 m, separated by a perpendicular width of 15 m.",
                    question = "What is the area of the plot, and how many bags of fertilizer are needed if 1 bag covers 150 m²?",
                    options = listOf(
                        "450 m²; 3 bags",
                        "900 m²; 6 bags",
                        "360 m²; 2.4 bags",
                        "540 m²; 4 bags"
                    ),
                    correctIndex = 0,
                    explanation = "Area = ½(24 + 36) × 15 = 30 × 15 = 450 m². Bags needed = 450 ÷ 150 = 3 bags."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q4",
                    scenario = "An agricultural sprinkler at a demonstration farm in Jinja rotates through an angle of 120° and waters up to a radius of 21 m (take π = 22/7).",
                    question = "What area of crops does the sprinkler water in one sweep?",
                    options = listOf("154 m²", "462 m²", "693 m²", "1,386 m²"),
                    correctIndex = 1,
                    explanation = "Sector area = (120/360) × (22/7) × 21² = (1/3) × (22/7) × 441 = (1/3) × 1,386 = 462 m²."
                ),
                QuizQuestion(
                    id = "math_s1_t3_q5",
                    scenario = "Two parallel drainage pipes run past a road crossing. A straight road cuts across them making co-interior angles of (3y - 15)° and (2y + 20)°.",
                    question = "Find the value of y:",
                    options = listOf("35°", "37°", "39°", "42°"),
                    correctIndex = 0,
                    explanation = "Co-interior angles sum to 180°: (3y - 15) + (2y + 20) = 180 -> 5y + 5 = 180 -> 5y = 175 -> y = 35°."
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
                    scenario = "A delivery van in Kampala charges a fixed booking fee plus a flat rate per kilometre. On a graph of Total Cost C (UGX) against distance d (km), a 4 km trip costs UGX 11,000 and a 10 km trip costs UGX 23,000.",
                    question = "What are the per-kilometre rate (gradient) and fixed booking fee (y-intercept)?",
                    options = listOf(
                        "UGX 2,000 per km and UGX 3,000 fixed fee",
                        "UGX 2,500 per km and UGX 1,000 fixed fee",
                        "UGX 3,000 per km and UGX 2,000 fixed fee",
                        "UGX 1,500 per km and UGX 5,000 fixed fee"
                    ),
                    correctIndex = 0,
                    explanation = "Rate m = (23,000 - 11,000)/(10 - 4) = 12,000/6 = UGX 2,000/km. Fixed fee c = 11,000 - 2,000(4) = UGX 3,000."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q2",
                    scenario = "A school bursar must keep weekly printer paper spending under budget. The cost inequality works out to 25,000 - 3,000x ≥ 7,000, where x is the number of reams bought beyond reserve.",
                    question = "What is the maximum integer number of reams x that satisfies the inequality?",
                    options = listOf("x ≤ 6", "x ≥ 6", "x ≤ 10", "x ≥ -6"),
                    correctIndex = 0,
                    explanation = "-3,000x ≥ 7,000 - 25,000 -> -3,000x ≥ -18,000. Dividing by -3,000 flips the sign: x ≤ 6."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q3",
                    scenario = "On a survey grid for a new borehole in Soroti, the clinic is at A(2, 3) and the primary school is at B(8, 11). The district wants a water tap at the midpoint and needs the straight pipe length AB (1 unit = 100 m).",
                    question = "What are the midpoint coordinates and pipe length in grid units?",
                    options = listOf(
                        "Midpoint (5, 7); Length = 10 units",
                        "Midpoint (6, 8); Length = 14 units",
                        "Midpoint (5, 7); Length = 8 units",
                        "Midpoint (3, 4); Length = 10 units"
                    ),
                    correctIndex = 0,
                    explanation = "Midpoint = ((2+8)/2, (3+11)/2) = (5, 7). Distance = √[(8-2)² + (11-3)²] = √(36 + 64) = √100 = 10 units."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q4",
                    scenario = "An engineer designs a straight access road perpendicular to an existing highway represented by 3x + y = 7. The new road must pass through junction (3, 4).",
                    question = "What is the equation of the new access road?",
                    options = listOf(
                        "y = -3x + 13",
                        "y = (1/3)x + 3",
                        "y = 3x - 5",
                        "y = -(1/3)x + 5"
                    ),
                    correctIndex = 1,
                    explanation = "Highway: y = -3x + 7, so m₁ = -3. Perpendicular gradient m₂ = +1/3. Using (3, 4): 4 = (1/3)(3) + c -> c = 3, giving y = (1/3)x + 3."
                ),
                QuizQuestion(
                    id = "math_s2_t1_q5",
                    scenario = "In a physics lab, thermal expansion length is given by L = L₀(1 + αt). A student needs to solve for temperature t.",
                    question = "Making t the subject of the formula gives:",
                    options = listOf(
                        "t = (L - L₀) / (L₀α)",
                        "t = L / (L₀α) - 1",
                        "t = (L - 1) / (L₀α)",
                        "t = L₀(L - 1) / α"
                    ),
                    correctIndex = 0,
                    explanation = "L = L₀ + L₀αt -> L - L₀ = L₀αt -> t = (L - L₀) / (L₀α)."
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
                    scenario = "At a school drama show in Entebbe, 4 adult tickets and 3 student tickets cost UGX 34,000, while 2 adult tickets and 5 student tickets cost UGX 31,000.",
                    question = "What is the price of one adult ticket and one student ticket?",
                    options = listOf(
                        "Adult UGX 5,500; Student UGX 4,000",
                        "Adult UGX 6,000; Student UGX 3,800",
                        "Adult UGX 5,000; Student UGX 4,500",
                        "Adult UGX 7,000; Student UGX 2,000"
                    ),
                    correctIndex = 0,
                    explanation = "Double second eq: 4A + 10S = 62,000. Subtract 4A + 3S = 34,000 -> 7S = 28,000 -> S = 4,000. Then 4A + 12,000 = 34,000 -> A = 5,500."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q2",
                    scenario = "A microbiology lab measures a bacterium diameter as 0.0000035 m and estimates a colony size of 2.4 × 10⁶ cells.",
                    question = "What is the bacterium diameter in standard form, and what is the combined length if 2.0 × 10⁶ cells are lined end-to-end?",
                    options = listOf(
                        "3.5 × 10⁻⁶ m; 7.0 m",
                        "3.5 × 10⁻⁵ m; 70 m",
                        "35 × 10⁻⁷ m; 0.7 m",
                        "3.5 × 10⁶ m; 7.0 m"
                    ),
                    correctIndex = 0,
                    explanation = "0.0000035 = 3.5 × 10⁻⁶ m. Product = (3.5 × 10⁻⁶) × (2.0 × 10⁶) = 7.0 × 10⁰ = 7.0 m."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q3",
                    scenario = "An electronics apprentice needs to compute (16/81)^(-3/4) to calibrate a voltage divider circuit.",
                    question = "Evaluate (16/81)^(-3/4) exactly:",
                    options = listOf("8/27", "27/8", "-8/27", "16/27"),
                    correctIndex = 1,
                    explanation = "Negative exponent flips the fraction: (81/16)^(3/4). Fourth root of 81/16 is 3/2; cubing gives (3/2)³ = 27/8."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q4",
                    scenario = "In a logarithmic signal meter, gain G is calculated from log₁₀(G) = 2 log₁₀(3) + log₁₀(5) - log₁₀(9).",
                    question = "Find the exact value of gain G:",
                    options = listOf("1", "5", "9", "45"),
                    correctIndex = 1,
                    explanation = "log₁₀(G) = log₁₀(3²) + log₁₀(5) - log₁₀(9) = log₁₀((9 × 5)/9) = log₁₀(5), so G = 5."
                ),
                QuizQuestion(
                    id = "math_s2_t2_q5",
                    scenario = "A solar battery capacity doubles every generation stage according to 8^(2n - 1) = 32^(n).",
                    question = "Solve for the generation stage n:",
                    options = listOf("n = 2", "n = 3", "n = 4", "n = 5"),
                    correctIndex = 1,
                    explanation = "(2³)^(2n-1) = (2⁵)^n -> 3(2n - 1) = 5n -> 6n - 3 = 5n -> n = 3."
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
                    scenario = "A small fishing boat leaves Kisubi landing site on Lake Victoria and sails 12 km due East, then turns and sails 5 km due North to reach an island.",
                    question = "How far is the island in a straight line from Kisubi landing site?",
                    options = listOf("13 km", "15 km", "17 km", "√119 km"),
                    correctIndex = 0,
                    explanation = "East and North are perpendicular (90°). Straight distance = √(12² + 5²) = √(144 + 25) = √169 = 13 km."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q2",
                    scenario = "A light aircraft flies from Entebbe Airport to Soroti on a bearing of 042°. After refuelling, the pilot prepares to fly straight back to Entebbe.",
                    question = "What bearing must the pilot set from Soroti back to Entebbe?",
                    options = listOf("138°", "222°", "318°", "042°"),
                    correctIndex = 1,
                    explanation = "Back bearing = 042° + 180° = 222°."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q3",
                    scenario = "A water company manufactures two geometrically similar cylindrical tanks. Tank A has height 1.5 m and holds 1,200 litres. Tank B has height 3.0 m.",
                    question = "How many litres of water does Tank B hold?",
                    options = listOf("2,400 litres", "4,800 litres", "9,600 litres", "10,800 litres"),
                    correctIndex = 2,
                    explanation = "Linear scale factor k = 3.0 / 1.5 = 2. Volume scale factor = k³ = 2³ = 8. Capacity of Tank B = 1,200 × 8 = 9,600 litres."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q4",
                    scenario = "On a Uganda topographic map of scale 1 : 50,000, a rectangular forest reserve measures 4 cm by 6 cm on the paper.",
                    question = "What is the actual ground area of the forest reserve in km²?",
                    options = listOf("0.6 km²", "6.0 km²", "12.0 km²", "24.0 km²"),
                    correctIndex = 1,
                    explanation = "1 cm represents 50,000 cm = 0.5 km. Actual sides = 4×0.5 = 2 km and 6×0.5 = 3 km. Ground area = 2 × 3 = 6.0 km²."
                ),
                QuizQuestion(
                    id = "math_s2_t3_q5",
                    scenario = "A ladder 10 m long leans against a vertical classroom wall in Fort Portal, with its foot placed 6 m away from the base of the wall.",
                    question = "How high up the wall does the top of the ladder reach?",
                    options = listOf("4 m", "6 m", "8 m", "11.7 m"),
                    correctIndex = 2,
                    explanation = "Height = √(10² - 6²) = √(100 - 36) = √64 = 8 m."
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
                    scenario = "A school farm club in Masaka has 40 m of chain-link fencing to enclose a rectangular vegetable plot along an existing straight stone wall (so fencing is only needed on three sides: two widths x and one length 40 - 2x).",
                    question = "What width x and length maximize the enclosed garden area, and what is that maximum area?",
                    options = listOf(
                        "Width 10 m, Length 20 m; Area = 200 m²",
                        "Width 8 m, Length 24 m; Area = 192 m²",
                        "Width 12 m, Length 16 m; Area = 192 m²",
                        "Width 15 m, Length 10 m; Area = 150 m²"
                    ),
                    correctIndex = 0,
                    explanation = "Area A(x) = x(40 - 2x) = -2x² + 40x = -2(x - 10)² + 200. Maximum area = 200 m² occurs when width x = 10 m and length = 40 - 20 = 20 m."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q2",
                    scenario = "A youth cooperative in Gulu deposits UGX 2,000,000 in a SACCO fixed account paying 10% per annum compound interest for 2 years.",
                    question = "How much total compound interest does the cooperative earn after 2 years?",
                    options = listOf("UGX 400,000", "UGX 420,000", "UGX 2,400,000", "UGX 2,420,000"),
                    correctIndex = 1,
                    explanation = "Amount A = 2,000,000 × (1.10)² = 2,000,000 × 1.21 = UGX 2,420,000. Interest = 2,420,000 - 2,000,000 = UGX 420,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q3",
                    scenario = "A district medical technician earns a monthly taxable income of UGX 460,000. The tax table specifies: first UGX 235,000 is tax-free (0%); next UGX 100,000 at 10%; next UGX 75,000 at 20%; and income above UGX 410,000 at 30%.",
                    question = "How much monthly PAYE tax does the technician pay?",
                    options = listOf("UGX 25,000", "UGX 40,000", "UGX 52,000", "UGX 138,000"),
                    correctIndex = 1,
                    explanation = "Band 1: 0. Band 2: 10% of 100,000 = 10,000. Band 3: 20% of 75,000 = 15,000. Excess above 410,000 = 50,000 -> 30% of 50,000 = 15,000. Total tax = 10,000 + 15,000 + 15,000 = UGX 40,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q4",
                    scenario = "A delivery boda-boda bought for UGX 5,000,000 depreciates in value by 20% each year.",
                    question = "What is its book value after 2 years?",
                    options = listOf("UGX 3,000,000", "UGX 3,200,000", "UGX 3,600,000", "UGX 4,000,000"),
                    correctIndex = 1,
                    explanation = "Value = 5,000,000 × (1 - 0.20)² = 5,000,000 × 0.64 = UGX 3,200,000."
                ),
                QuizQuestion(
                    id = "math_s3_t1_q5",
                    scenario = "In a physics wave formula, an exact ratio simplifies to 6 / (3 - √3). The exam requires a rationalized denominator in simplest form.",
                    question = "Simplify 6 / (3 - √3):",
                    options = listOf("3 + √3", "2 + √3", "6 + 2√3", "3 - √3"),
                    correctIndex = 0,
                    explanation = "Multiply top and bottom by conjugate (3 + √3): 6(3 + √3) / (9 - 3) = 6(3 + √3)/6 = 3 + √3."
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
                    scenario = "A surveyor standing 40 m away from the foot of a vertical cliff in Kapchorwa measures the angle of elevation to the cliff top as 45° (ignoring eye height).",
                    question = "What is the height of the cliff?",
                    options = listOf("20 m", "28.3 m", "40 m", "56.6 m"),
                    correctIndex = 2,
                    explanation = "tan 45° = Opposite / Adjacent = h / 40. Since tan 45° = 1, h = 40 m."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q2",
                    scenario = "A community clinic installs a closed cylindrical water harvesting tank of internal radius 1.4 m and height 2.5 m (take π = 22/7).",
                    question = "How many LITRES of rainwater does the tank hold when completely full?",
                    options = listOf("1,540 litres", "15,400 litres", "3,080 litres", "30,800 litres"),
                    correctIndex = 1,
                    explanation = "Volume = πr²h = (22/7) × 1.4 × 1.4 × 2.5 = 15.4 m³. Since 1 m³ = 1,000 L, capacity = 15,400 litres."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q3",
                    scenario = "In a circular bicycle wheel gear design, four spokes meet the rim at points P, Q, R, and S in order (forming a cyclic quadrilateral). Angle PQR measures 108°, and centre O joins P and R.",
                    question = "What is the size of opposite rim angle PSR and reflex/central angle POR facing minor arc PSR?",
                    options = listOf(
                        "Angle PSR = 72°; Angle POR = 144°",
                        "Angle PSR = 108°; Angle POR = 216°",
                        "Angle PSR = 72°; Angle POR = 108°",
                        "Angle PSR = 82°; Angle POR = 164°"
                    ),
                    correctIndex = 0,
                    explanation = "Opposite angles of a cyclic quadrilateral sum to 180° -> PSR = 180° - 108° = 72°. Angle at centre POR = 2 × 72° = 144°."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q4",
                    scenario = "A roadside maize-roasting vendor in Jinja makes paper cones of radius 7 cm and vertical height 24 cm (take π = 22/7).",
                    question = "What is the slant height l and curved surface area of paper used for one cone?",
                    options = listOf(
                        "l = 25 cm; Area = 550 cm²",
                        "l = 25 cm; Area = 1,100 cm²",
                        "l = 31 cm; Area = 682 cm²",
                        "l = 24 cm; Area = 528 cm²"
                    ),
                    correctIndex = 0,
                    explanation = "l = √(7² + 24²) = √(49 + 576) = √625 = 25 cm. Curved area = πrl = (22/7) × 7 × 25 = 550 cm²."
                ),
                QuizQuestion(
                    id = "math_s3_t2_q5",
                    scenario = "In a truss roof over a school hall, a triangular frame has sides a = 8 m and b = 5 m meeting at an included angle of 30°.",
                    question = "Calculate the area of the triangular frame (sin 30° = 0.5):",
                    options = listOf("10 m²", "20 m²", "34.6 m²", "40 m²"),
                    correctIndex = 0,
                    explanation = "Area = ½ab sin C = ½ × 8 × 5 × sin 30° = 20 × 0.5 = 10 m²."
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
                    scenario = "A drone delivers medical supplies in Kalangala. It flies from clinic A(2, 1) to landing pad B(5, 5), where each unit equals 1 km.",
                    question = "What is the displacement vector AB and the straight-line flight distance?",
                    options = listOf(
                        "AB = (3, 4)ᵀ; distance = 5 km",
                        "AB = (7, 6)ᵀ; distance = 9.2 km",
                        "AB = (-3, -4)ᵀ; distance = 7 km",
                        "AB = (3, 4)ᵀ; distance = 7 km"
                    ),
                    correctIndex = 0,
                    explanation = "AB = OB - OA = (5-2, 5-1)ᵀ = (3, 4)ᵀ. Distance = √(3² + 4²) = 5 km."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q2",
                    scenario = "A poultry cooperative in Wakiso tracks sales in matrix S = [[20, 15], [30, 10]] (rows = Monday, Tuesday; columns = trays of eggs, broilers). Price vector is P = [12,000, 20,000]ᵀ.",
                    question = "By multiplying S × P, what is the cooperative's Monday and Tuesday total revenue?",
                    options = listOf(
                        "Monday UGX 540,000; Tuesday UGX 560,000",
                        "Monday UGX 440,000; Tuesday UGX 500,000",
                        "Monday UGX 540,000; Tuesday UGX 460,000",
                        "Monday UGX 600,000; Tuesday UGX 560,000"
                    ),
                    correctIndex = 0,
                    explanation = "Monday: 20(12,000) + 15(20,000) = 240,000 + 300,000 = 540,000. Tuesday: 30(12,000) + 10(20,000) = 360,000 + 200,000 = 560,000."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q3",
                    scenario = "In a computer graphics class, a triangle of area 6 cm² undergoes a transformation represented by matrix M = [[3, 1], [1, 2]].",
                    question = "What is the area of the transformed image triangle?",
                    options = listOf("12 cm²", "30 cm²", "36 cm²", "42 cm²"),
                    correctIndex = 1,
                    explanation = "det(M) = (3×2) - (1×1) = 6 - 1 = 5. Image Area = |det(M)| × Object Area = 5 × 6 = 30 cm²."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q4",
                    scenario = "A structural engineer tests matrix A = [[k, 4], [3, 6]] representing load equations. The system fails to have a unique solution when A becomes singular.",
                    question = "For what value of k is matrix A singular?",
                    options = listOf("k = 2", "k = 4", "k = 8", "k = 12"),
                    correctIndex = 0,
                    explanation = "Singular when det(A) = 0 -> 6k - 12 = 0 -> k = 2."
                ),
                QuizQuestion(
                    id = "math_s3_t3_q5",
                    scenario = "A graphic designer rotates logo corner P(3, 2) by +90° anticlockwise about the origin using matrix [[0, -1], [1, 0]].",
                    question = "What are the coordinates of the rotated corner P'?",
                    options = listOf("(-2, 3)", "(2, -3)", "(-3, -2)", "(2, 3)"),
                    correctIndex = 0,
                    explanation = "[[0, -1], [1, 0]] × [3, 2]ᵀ = [0(3) - 1(2), 1(3) + 0(2)]ᵀ = (-2, 3)."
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
                    scenario = "A school nurse in Mbale weighs 40 newborns in a health outreach. The cumulative frequency curve (ogive) gives Lower Quartile Q₁ = 2.6 kg, Median Q₂ = 3.2 kg, and Upper Quartile Q₃ = 3.8 kg.",
                    question = "Which cumulative frequency positions correspond to Q₁ and Q₃ on the vertical axis, and what is the interquartile range (IQR)?",
                    options = listOf(
                        "CF = 10 and CF = 30; IQR = 1.2 kg",
                        "CF = 20 and CF = 30; IQR = 0.6 kg",
                        "CF = 10 and CF = 40; IQR = 1.2 kg",
                        "CF = 15 and CF = 35; IQR = 3.2 kg"
                    ),
                    correctIndex = 0,
                    explanation = "For N = 40, Q₁ is read at N/4 = 10 and Q₃ at 3N/4 = 30. IQR = Q₃ - Q₁ = 3.8 - 2.6 = 1.2 kg."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q2",
                    scenario = "In a Chemistry test for 50 learners, marks are grouped into classes 10–19, 20–29, 30–39, etc. The modal class is 30–39 with frequency 16; the class before (20–29) has frequency 10 and the class after (40–49) has frequency 12.",
                    question = "Using the grouped mode formula, estimate the modal mark:",
                    options = listOf("35.5", "34.5", "36.0", "33.5"),
                    correctIndex = 0,
                    explanation = "True lower boundary L₁ = 29.5, c = 10, d₁ = 16 - 10 = 6, d₂ = 16 - 12 = 4. Mode = 29.5 + (6/(6+4))×10 = 29.5 + 6.0 = 35.5."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q3",
                    scenario = "An agricultural officer records weekly maize yields (kg) from 3 grouped intervals: 0–9 (f=4), 10–19 (f=10), 20–29 (f=6).",
                    question = "What is the estimated mean weekly yield?",
                    options = listOf("14.5 kg", "15.5 kg", "16.5 kg", "19.5 kg"),
                    correctIndex = 1,
                    explanation = "Midpoints: 4.5, 14.5, 24.5. Σ(f·x) = 4(4.5) + 10(14.5) + 6(24.5) = 18 + 145 + 147 = 310. Mean = 310 / 20 = 15.5 kg."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q4",
                    scenario = "When drawing an ogive from a grouped frequency table of learner heights (140–149, 150–159, 160–169 cm), a student plots points at class midpoints.",
                    question = "What is the error, and which x-coordinates should be used instead?",
                    options = listOf(
                        "Plot cumulative frequency against UPPER class boundaries (149.5, 159.5, 169.5), anchored at 139.5 (CF=0)",
                        "Plot cumulative frequency against lower boundaries only",
                        "Plot frequency density on the x-axis",
                        "Use midpoints but divide cumulative frequency by 2"
                    ),
                    correctIndex = 0,
                    explanation = "Because cumulative frequency counts all values LESS THAN OR EQUAL TO the upper boundary of each class, ogives always plot against upper class boundaries."
                ),
                QuizQuestion(
                    id = "math_s4_t1_q5",
                    scenario = "A researcher draws a histogram of commute times in Kampala where class widths are unequal: 0–10 min (width 10, f=20) and 10–30 min (width 20, f=30).",
                    question = "What bar heights (frequency densities) must be plotted so bar areas stay proportional to frequency?",
                    options = listOf(
                        "2.0 and 1.5",
                        "20 and 30",
                        "200 and 600",
                        "0.5 and 0.67"
                    ),
                    correctIndex = 0,
                    explanation = "Frequency Density = Frequency ÷ Class Width: 20/10 = 2.0 and 30/20 = 1.5."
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
                    scenario = "A school kitchen in Jinja buys x bags of beans and y bags of maize flour for a term. Total bags must be at most 40, maize flour bags must be at least twice bean bags, and at least 5 bags of beans are required.",
                    question = "Which system of inequalities models the kitchen's constraints accurately?",
                    options = listOf(
                        "x + y ≤ 40, y ≥ 2x, x ≥ 5",
                        "x + y ≥ 40, x ≥ 2y, x ≤ 5",
                        "x + y ≤ 40, y ≤ 2x, x ≥ 5",
                        "x + y < 40, y > 2x, y ≥ 5"
                    ),
                    correctIndex = 0,
                    explanation = "'At most 40' -> x + y ≤ 40; 'maize at least twice beans' -> y ≥ 2x; 'at least 5 beans' -> x ≥ 5."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q2",
                    scenario = "In a quality-control box at a Lira oil mill, there are 5 full-weight bottles and 3 underweight bottles. An inspector picks 2 bottles one after another WITHOUT replacement.",
                    question = "What is the probability that BOTH picked bottles are underweight?",
                    options = listOf("9/64", "3/28", "6/56", "15/56"),
                    correctIndex = 1,
                    explanation = "First underweight = 3/8. Without replacement, second underweight = 2/7. Combined = (3/8) × (2/7) = 6/56 = 3/28."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q3",
                    scenario = "A transporter in Kampala hires coasters (x, capacity 30) and taxis (y, capacity 14). Feasible integer vertices for an excursion are A(2, 6), B(5, 2), and C(6, 0). Hire cost is C = 400,000x + 250,000y.",
                    question = "Which vertex gives the MINIMUM total transport cost?",
                    options = listOf(
                        "A(2, 6) costing UGX 2,300,000",
                        "B(5, 2) costing UGX 2,500,000",
                        "C(6, 0) costing UGX 2,400,000",
                        "All vertices cost the same"
                    ),
                    correctIndex = 0,
                    explanation = "A: 800k + 1,500k = 2.3M; B: 2,000k + 500k = 2.5M; C: 2,400k. Minimum cost is at A(2, 6) = UGX 2,300,000."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q4",
                    scenario = "In a national park weather model, the probability of rain on Saturday is 0.4 and the probability of rain on Sunday (independent) is 0.3.",
                    question = "What is the probability that it rains on AT LEAST ONE of the two days?",
                    options = listOf("0.12", "0.42", "0.58", "0.70"),
                    correctIndex = 2,
                    explanation = "P(at least one rain) = 1 - P(dry Sat AND dry Sun) = 1 - (0.6 × 0.7) = 1 - 0.42 = 0.58."
                ),
                QuizQuestion(
                    id = "math_s4_t2_q5",
                    scenario = "When graphing the strict inequality y > 2x - 1 on grid paper during a UCE exam, a student draws a solid continuous line.",
                    question = "Why will the examiner deduct a mark for that boundary line?",
                    options = listOf(
                        "Strict inequalities (> or <) require a DASHED/BROKEN boundary line because points on the line are excluded",
                        "The line should be curved, not straight",
                        "Inequalities cannot have negative y-intercepts",
                        "Both axes must be swapped first"
                    ),
                    correctIndex = 0,
                    explanation = "Use a broken/dashed line for strict inequalities (< or >) and a solid line for inclusive inequalities (≤ or ≥)."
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
                    scenario = "A school bus in Mbarara starts from rest, accelerates uniformly to 24 m/s in 8 seconds, maintains 24 m/s for 20 seconds, and decelerates uniformly to rest in 4 seconds.",
                    question = "What is the bus's initial acceleration and total distance covered over the 32 seconds?",
                    options = listOf(
                        "3 m/s²; 624 m",
                        "3 m/s²; 768 m",
                        "4 m/s²; 624 m",
                        "2.4 m/s²; 528 m"
                    ),
                    correctIndex = 0,
                    explanation = "Acceleration = 24/8 = 3 m/s². Distance = Trapezium area = ½ × (top 20 + base 32) × 24 = ½ × 52 × 24 = 624 m."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q2",
                    scenario = "A metallic storage trunk at a school measures 120 cm long, 90 cm wide, and 80 cm high. A student wants to know if a straight 175 cm pole can fit diagonally inside.",
                    question = "What is the longest internal space diagonal of the trunk?",
                    options = listOf("150 cm", "170 cm", "185 cm", "290 cm"),
                    correctIndex = 1,
                    explanation = "Base diagonal = √(120² + 90²) = 150 cm. Space diagonal = √(150² + 80²) = √(22,500 + 6,400) = √28,900 = 170 cm (so a 175 cm pole will NOT fit)."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q3",
                    scenario = "A right pyramid has a square base of side 6 cm and vertical apex height 4 cm directly above the base centre O.",
                    question = "Find the angle of inclination of a triangular face to the square base:",
                    options = listOf("36.9°", "45.0°", "53.1°", "60.0°"),
                    correctIndex = 2,
                    explanation = "Perpendicular distance from centre O to midpoint of a base edge = 6/2 = 3 cm. tan θ = height / 3 = 4 / 3 ≈ 1.333 -> θ = 53.1°."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q4",
                    scenario = "A coffee cooperative packs 1,000 kg into bags, sells at compound pricing, and earns monthly profit P(x) = -x² + 12x - 20 (in hundred thousand UGX), where x is price tier.",
                    question = "At which price tier x is profit maximized, and what is the maximum profit?",
                    options = listOf(
                        "x = 6; UGX 1,600,000",
                        "x = 12; UGX 2,000,000",
                        "x = 5; UGX 1,500,000",
                        "x = 6; UGX 1,200,000"
                    ),
                    correctIndex = 0,
                    explanation = "Complete square: P(x) = -(x - 6)² + 16. Maximum occurs at x = 6 giving 16 hundred thousand = UGX 1,600,000."
                ),
                QuizQuestion(
                    id = "math_s4_t3_q5",
                    scenario = "A learner draws a tangent to a curve at t = 4 s passing through (2, 5) and (6, 21) to determine instantaneous growth rate.",
                    question = "What is the estimated rate of change at t = 4 s?",
                    options = listOf("3.5 units/s", "4.0 units/s", "5.25 units/s", "16 units/s"),
                    correctIndex = 1,
                    explanation = "Gradient of tangent = (21 - 5) / (6 - 2) = 16 / 4 = 4.0 units/s."
                )
            )
        )
    )
}
