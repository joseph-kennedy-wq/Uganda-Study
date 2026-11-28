package com.example.data.curriculum

object PhysicalEducationData {

    val topics: List<StudyTopic> = listOf(
        // SENIOR 1
        StudyTopic(
            id = "pe_s1_t1",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S1,
            term = 1,
            title = "Physical Fitness, Warm-Up, Cool-Down & Posture",
            competency = "Design safe warm-up and cool-down routines, distinguish health-related vs skill-related fitness, and maintain healthy posture.",
            textbookSource = "NCDC Physical Education Learner's Book 1 (Ch. 1–2); Fountain Secondary Physical Education; WHO Youth Activity Guidelines",
            summarySections = listOf(
                SummarySection(
                    heading = "Health vs Skill-Related Fitness & RAMP Warm-Up Protocol",
                    overview = "Physical fitness combines five health-related foundations for daily wellbeing with six skill-related athletic capacities, anchored by safe warm-up and cool-down habits.",
                    keyPoints = listOf(
                        "5 Health-Related Components: Cardiovascular/Aerobic Endurance (Cooper 12-min run / Beep test), Muscular Strength (handgrip/squat), Muscular Endurance (1-min sit-ups/push-ups), Flexibility (Sit-and-Reach), and Body Composition.",
                        "6 Skill-Related Components: Agility (Illinois shuttle run), Balance (Stork stand), Coordination (wall toss), Power (vertical/standing broad jump), Reaction Time (ruler drop), and Speed (30 m sprint).",
                        "RAMP Warm-Up (10–15 min before games): Raise heart rate & blood flow (light jog/skipping), Activate & Mobilize key joints/muscles dynamically (arm circles, lunges, leg swings—NOT prolonged cold static stretches!), Potentiate with short sport-specific accelerations.",
                        "Cool-Down (5–10 min): slow walk + deep breathing + static stretches held 15–30 s to prevent venous blood pooling in leg veins, dizziness, and Delayed Onset Muscle Soreness (DOMS)."
                    ),
                    ugandaContext = "Before inter-house athletics or netball trials on hard murram Ugandan school grounds, RAMP warm-ups cut hamstring pulls and ankle sprains sharply.",
                    workedExample = "Designing a 12-Minute School Netball RAMP Warm-Up:\n• R (Raise, 4 min): Slow jog around netball court lines + high-knee skips.\n• A & M (Activate/Mobilize, 5 min): Walking lunges, hip openers, shoulder circles, ankle rolls.\n• P (Potentiate, 3 min): Short 5 m defensive shuffles and crisp chest passes.\n• Cool-Down after match: 3 min walk + 5 min calf/hamstring/quad static stretches (20 s each) + clean water sip."
                ),
                SummarySection(
                    heading = "Spinal Posture, Safe Manual Lifting & Hydration",
                    overview = "Growing Ugandan adolescents carry heavy book backpacks, fetch 20-litre water jerrycans, and sit for long prep hours—making spinal alignment crucial.",
                    keyPoints = listOf(
                        "Correct sitting & standing posture: ears over shoulders, shoulders relaxed back over hips, both feet flat on floor while reading—preventing kyphosis (hunchback) and lower-back strain.",
                        "Backpack rule: wear padded straps symmetrically over BOTH shoulders (total weight ≤10–15% of body mass); one-shoulder slinging risks lateral spinal curvature (scoliosis).",
                        "Safe lifting mechanics (20 L jerrycan / PE mats): wide stance close to load, bend hips and knees (keep natural straight spine), tighten core, lift smoothly with legs—never twist torso while holding heavy load!",
                        "Hydration balance: drink 200–300 mL clean water 20 min before PE and sip every 15–20 min in hot afternoon sun to prevent dehydration cramps and heat exhaustion."
                    ),
                    ugandaContext = "Practicing leg-driven lifting mechanics prevents painful lower-back injuries when learners carry benches, water jerrycans, or science boxes.",
                    workedExample = "Posture & Backpack Weight Check:\n• Student weighs 50 kg → Maximum safe backpack load = 15% × 50 kg = 7.5 kg (worn on TWO straps).\n• When picking up a 20 kg water jerrycan: bend knees to 90°, hug load close to centre of gravity, drive upward through quadriceps/glutes."
                )
            ),
            keyTerms = listOf(
                KeyTerm("RAMP Warm-Up", "Four-phase warm-up: Raise body temperature, Activate muscles, Mobilize joints, and Potentiate sport speed."),
                KeyTerm("Venous Pooling", "Blood collecting in lower legs when intense running stops abruptly without a walking cool-down, causing dizziness."),
                KeyTerm("Agility vs Speed", "Speed moves fast in one direction; Agility changes body direction rapidly while staying balanced (e.g., dodging)."),
                KeyTerm("Postural Alignment", "Keeping head, shoulders, spine, and pelvis neutrally stacked during sitting, standing, and lifting.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s1_t1_q1",
                    scenario = "At the finish of an exhausting 1,500 m inter-house track race in Lira, a Senior 1 runner collapses straight onto the grass motionless instead of jogging slowly. Within 25 seconds she complains of tunnel vision, cold sweat, and severe dizziness.",
                    question = "What physiological process triggered her post-race dizziness, and what immediate cool-down action reverses it safely?",
                    options = listOf(
                        "Excess oxygen delivery; stop drinking water immediately",
                        "Abruptly stopping halted the calf muscle venous pump, causing blood to pool in leg veins (venous pooling) and lowering brain blood pressure; walk gently in a cool-down or elevate her legs",
                        "Excess dynamic RAMP warm-up before the race",
                        "High flexibility in the hamstring tendons"
                    ),
                    correctIndex = 1,
                    explanation = "Gradual walking cool-downs keep skeletal leg muscles squeezing venous blood upward to the heart, preventing venous pooling and fainting."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q2",
                    scenario = "Setting up Senior 1 fitness-testing stations, a PE prefect arranges Station A with a wooden Sit-and-Reach box, Station B with an Illinois zig-zag cone shuttle course, and Station C with a 30 cm ruler-drop catch test.",
                    question = "Which exact combination of Health-Related and Skill-Related fitness components do Stations A, B, and C assess respectively?",
                    options = listOf(
                        "Station A = Speed; Station B = Body composition; Station C = Power",
                        "Station A = Flexibility (health-related); Station B = Agility (skill-related); Station C = Reaction Time (skill-related)",
                        "Station A = Power; Station B = Muscular strength; Station C = Balance",
                        "All three stations measure only Cardiovascular endurance"
                    ),
                    correctIndex = 1,
                    explanation = "Sit-and-Reach evaluates hamstring/lumbar flexibility, zig-zag shuttles assess rapid directional change (agility), and ruler drop measures reaction speed."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q3",
                    scenario = "During school community cleanup, two learners lift a heavy 20-litre water jerrycan onto a raised veranda. Learner X locks both knees straight and hinges his back flat over at 90°, whereas Learner Y takes a wide stance close to the jerrycan, squats bending hips and knees with a neutral straight spine, tightens her core, and drives smoothly upward.",
                    question = "Why does Learner Y's lifting technique prevent acute lumbar disc injury compared with Learner X?",
                    options = listOf(
                        "Locking knees and twisting quickly stabilizes lower vertebrae better",
                        "Keeping the load close to her centre of gravity while driving through strong quadriceps and glutes eliminates crushing shear stress on lumbar spinal discs",
                        "Straight knees protect spinal cartilage automatically",
                        "Jerking rapidly reduces gravitational pull on water"
                    ),
                    correctIndex = 1,
                    explanation = "Leg-driven squatting keeps spinal discs neutrally aligned while transferring lifting force to powerful thigh and hip muscles."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q4",
                    scenario = "On a chilly morning before football trials in Kabale, a team captain makes all strikers sit motionless on damp grass holding passive 60-second static hamstring stretches for ten minutes, then sends them straight into 100% full-speed 50 m sprints—resulting in two sudden hamstring strains.",
                    question = "How does replacing cold static stretching with the RAMP Warm-Up protocol prevent those sprint injuries?",
                    options = listOf(
                        "Skip every warm-up drill and start maximal shooting immediately",
                        "Raise muscle temperature via light jogging (4–5 min), Activate/Mobilize joints with dynamic lunges/leg swings, and Potentiate smoothly into progressive sprints",
                        "Hold motionless static stretches for 25 minutes instead",
                        "Run maximal sprints first, then do light walking before matches"
                    ),
                    correctIndex = 1,
                    explanation = "Cold static stretches fail to raise blood flow and can temporarily reduce explosive stiffness; RAMP prepares tissues dynamically for sprints."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q5",
                    scenario = "A Senior 1 day scholar weighing 48 kg walks 3 km daily to school in Wakiso carrying 11 kg of heavy textbooks and metal geometry tins inside a rucksack with one snapped strap slung solely over her right shoulder.",
                    question = "Using NCDC posture and load safety limits, which TWO corrections protect her growing spine immediately?",
                    options = listOf(
                        "Sling the 11 kg load over her left shoulder every second week",
                        "Restore symmetrical two-shoulder carriage and remove unnecessary items so backpack weight stays ≤10–15% of body mass (≤4.8–7.2 kg)",
                        "Lean forward 45° from the waist while running to class",
                        "Carry all 11 kg balanced rigidly in one hand"
                    ),
                    correctIndex = 1,
                    explanation = "Balanced two-strap wear within ≤15% body weight (~7.2 kg max) prevents lateral scoliosis stress and neck/back pain."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q6",
                    scenario = "Comparing two athletic tasks during PE class: Task 1 requires completing a Cooper 12-minute continuous field run without stopping, while Task 2 requires launching straight upward from two feet to touch the highest chalk mark on a wall (Vertical Jump).",
                    question = "Classify Task 1 and Task 2 accurately into Health-Related vs Skill-Related fitness components.",
                    options = listOf(
                        "Task 1 = Reaction Time; Task 2 = Flexibility",
                        "Task 1 = Cardiovascular/Aerobic Endurance (Health-Related); Task 2 = Explosive Power (Skill-Related)",
                        "Both tasks test solely Muscular Strength",
                        "Task 1 = Agility; Task 2 = Static Balance"
                    ),
                    correctIndex = 1,
                    explanation = "The 12-min Cooper test measures aerobic endurance (health foundation), whereas vertical jump measures explosive Power (Force × Velocity)."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q7",
                    scenario = "During a hot afternoon inter-house athletics afternoon in Entebbe, a PE student plans hydration for 20-minute netball halves and notices several classmates avoiding water altogether until evening dinner out of fear of stitches.",
                    question = "Which practical hydration schedule keeps learners safe from dehydration cramps without causing stomach sloshing?",
                    options = listOf(
                        "Gulp two full litres of icy soda one minute before whistle",
                        "Drink 200–300 mL clean water ~20 minutes before activity and take small regular sips every 15–20 minutes during breaks",
                        "Avoid all fluids throughout intense afternoon exercise",
                        "Drink salty cooking broth between sprints"
                    ),
                    correctIndex = 1,
                    explanation = "Steady pre-hydration and modest 15–20 min sips maintain plasma volume and cooling sweat rates comfortably without bloating."
                )
            )
        ),
        StudyTopic(
            id = "pe_s1_t2",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S1,
            term = 2,
            title = "Track & Field Athletics: Sprints, Relays & Jumps",
            competency = "Demonstrate crouch starts, baton-exchange mechanics, and basic long jump and shot put techniques safely.",
            textbookSource = "NCDC Physical Education Learner's Book 1 (Ch. 3–4); World Athletics Competition Rules; Uganda Athletics Federation Guides",
            summarySections = listOf(
                SummarySection(
                    heading = "Track Events: 400 m Oval, Crouch Starts & 4×100 m Relay",
                    overview = "Standard outdoor athletics tracks measure 400 m in Lane 1, using staggered starts on curves in 200 m, 400 m, and 4×100 m relays so all runners cover equal distance.",
                    keyPoints = listOf(
                        "Sprint Crouch Start ('On your marks' → hands shoulder-width behind start line, thumbs/fingers forming bridge, back knee down; 'Set' → hips rise slightly higher than shoulders, front knee ~90°, rear ~120°, hold motionless; 'Go'/Gun → drive forcefully through blocks staying low for first 15–20 m 'drive phase').",
                        "False Start Rule (World Athletics): reacting under 0.100 s or twitching out before gun results in immediate disqualification in senior races.",
                        "4×100 m Relay Mechanics: 30 m takeover zone (incorporating acceleration); alternating passes (R-L-R-L or inside-outside) using blind Upsweep or Downsweep exchange while outgoing sprinter hits full speed; baton MUST be handed—never thrown—inside the zone!",
                        "Middle/Long Distance (800 m / 1,500 m / 5,000 m): curved start, relax shoulders, even split pacing, negative-split finishing kick."
                    ),
                    ugandaContext = "Ugandan Olympic & World Champions Joshua Cheptegei, Jacob Kiplimo, and Peruth Chemutai honed endurance and relay discipline from Ugandan school athletics.",
                    workedExample = "4×100 m Baton Exchange Sequence (Downsweep vs Upsweep):\n• Leg 1 (inside lane): carries baton in RIGHT hand → passes into Leg 2's LEFT hand.\n• Leg 2 (back straight): runs wide left, passes from LEFT into Leg 3's RIGHT hand.\n• Leg 3 (bend): passes from RIGHT into Leg 4's LEFT hand.\n• Crucial Rule: Incoming runner calls 'HAND!' only inside the 30 m zone; never look back!"
                ),
                SummarySection(
                    heading = "Field Events: Long Jump Board & Shot Put Safety Sector",
                    overview = "Explosive field events demand precision run-up checkmarks, clean takeoff/release mechanics, and strict sector safety.",
                    keyPoints = listOf(
                        "Long Jump Phases: Approach run (odd-number strides checked on runway) → Takeoff (plant foot behind plasticine foul edge—touching plasticine = no jump!) → Flight (Sail, Hang, or Hitch-kick keeping legs high) → Landing (extend heels forward, bend knees, fall/roll forward or sideways—NEVER put hands backward!).",
                        "Measurement rule: steel tape measures perpendicularly from the takeoff board front edge to the NEAREST mark in the sand made by any body part.",
                        "Shot Put (2.135 m concrete circle with stop board, 34.92° landing sector): hold shot at base of fingers tucked firmly under jaw/neck ('clean palm, dirty neck'); glide or rotational shift across circle; PUSH ('put') explosively upward at ~40–42° keeping elbow high—never throw from behind shoulder!",
                        "Throwing safety: NO student enters the 34.92° landing sector while throws occur; carry shot back—never roll or throw it back carelessly."
                    ),
                    ugandaContext = "Raking sand pits soft and level before inter-house sports protects jumpers' ankles and heels on landing.",
                    workedExample = "Why Falling Backward Ruins a Long Jump Score:\n• Athlete's heels hit sand at 5.20 m from board, but she loses balance and touches her left palm behind at 4.65 m.\n• Official Judge Ruling: Measured from board to nearest sand break = 4.65 m (losing 55 cm!).\n• Fix: Swing arms forward as heels touch sand so hips slide past heel marks."
                )
            ),
            keyTerms = listOf(
                KeyTerm("30 m Takeover Zone", "Marked relay exchange zone where baton must transfer physically from incoming to outgoing runner."),
                KeyTerm("Drive Phase", "First 15–25 m out of sprint blocks where body stays low at ~45° accelerating vigorously before rising upright."),
                KeyTerm("Clean Palm, Dirty Neck", "Shot put grip coaching cue keeping shot resting on finger bases tucked tightly against jaw/neck."),
                KeyTerm("Staggered Start", "Offset starting lines around track bends in 200 m/400 m so outer-lane runners cover exact equal distance.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s1_t2_q1",
                    scenario = "During a tense district 4×100 m relay final in Mbale, Team A's third-leg sprinter accidentally drops the baton inside her own lane within the 30 m takeover zone; keeping calm, she retrieves it without bumping rivals, passes cleanly inside the zone, and finishes. In Lane 5, Team B's incoming sprinter throws the baton two metres forward into her teammate's hands inside the zone.",
                    question = "Under World Athletics competition rules, how must track umpires adjudicate BOTH teams?",
                    options = listOf(
                        "Disqualify Team A for touching the ground and reward Team B for speed",
                        "Allow Team A's clean recovery without obstruction, and DISQUALIFY Team B because a relay baton must be handed—never thrown",
                        "Disqualify both teams automatically",
                        "Re-run the final with only two lanes"
                    ),
                    correctIndex = 1,
                    explanation = "World Athletics rules permit the dropping runner to retrieve a dropped baton cleanly in-zone without impeding others, while throwing the baton results in immediate disqualification."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q2",
                    scenario = "In an inter-house Long Jump final on a newly raked sand pit, Brian hits a clean takeoff behind the plasticine board. His heels cut first into the sand at 5.65 m, yet as his momentum settles he loses balance backward and drops his right palm behind him in the sand at 5.08 m.",
                    question = "What official jump distance must the field judge measure and record, and what landing fix prevents losing 57 cm?",
                    options = listOf(
                        "Record 5.65 m; land with locked knees",
                        "Record 5.08 m (from takeoff line perpendicular to the NEAREST sand break); coach him to flex knees and drive arms/hips forward past heel marks",
                        "Average to 5.36 m; stare down at the board",
                        "Declare a foul jump despite clean takeoff"
                    ),
                    correctIndex = 1,
                    explanation = "Long jump measurement always reads from the takeoff board edge to the closest sand mark left by any body part."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q3",
                    scenario = "During Senior 1 Shot Put trials, a boy steps into the 2.135 m concrete circle holding a 4 kg metal shot far behind his right ear like a cricket/javelin thrower, drops his throwing elbow down beside his ribs, and flings it forward into the sector.",
                    question = "Why will the field judge raise a red flag (foul attempt) immediately upon release?",
                    options = listOf(
                        "Because 4 kg shots are barred from grass sectors",
                        "Because legal Shot Put requires pushing ('putting') continuously from tucked close against the jaw/neck ('clean palm, dirty neck')—throwing from behind the shoulder plane is illegal",
                        "Because he stood inside the concrete circle",
                        "Because he pushed at a 41° angle"
                    ),
                    correctIndex = 1,
                    explanation = "Dropping the hand behind the shoulder line converts an illegal sling/throw instead of a legal put and stresses the shoulder joint."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q4",
                    scenario = "Standing in Lane 8 prior to a 400 m one-lap school heat around a curved track, a Senior 1 runner protests loudly to the starter: 'It isn't fair that the runner in Lane 1 starts 40 metres behind me!'",
                    question = "What geometric explanation settles his complaint accurately?",
                    options = listOf(
                        "Lane 8 runners carry a 50 m handicap penalty",
                        "Outer lanes travel wider curved radii with larger circumferences; staggered starts offset distances so EVERY lane covers an exact 400.0 m to the shared finish line",
                        "Lane 1 runners are punished for slower seeding times",
                        "Timekeepers sit only near Lane 8"
                    ),
                    correctIndex = 1,
                    explanation = "Since curve circumference grows with radius (2πr), staggered starts place outer lanes farther ahead so total distance equals 400 m in every lane."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q5",
                    scenario = "After responding to 'On your marks' and rising smoothly into the 'Set' hold of a 100 m heat, one sprinter loses stillness and lurches forward out of the starting line 0.25 seconds BEFORE the starter fires the whistle/gun.",
                    question = "What official decision applies, and what technical position characterizes a balanced 'Set' stance?",
                    options = listOf(
                        "False start penalty; hips rise slightly higher than shoulders with front knee ~90° and weight balanced motionless over hands and toes until the signal",
                        "Warning with a 2-metre head start",
                        "Wind-assisted bonus score",
                        "Mandatory switch to standing marathon start"
                    ),
                    correctIndex = 0,
                    explanation = "Twitching or leaving blocks prior to the gun is a false start; clean 'Set' geometry loads hip/knee angles motionless for explosive drive."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q6",
                    scenario = "Coaching a Senior 1 4×100 m relay quartet in Gulu, the teacher notices runners losing precious tenths of a second because outgoing runners stand motionless looking back over their shoulders until the incoming runner reaches the line, AND both athletes hold batons in their right hands causing awkward mid-zone collisions.",
                    question = "Which two technical relay fixes turn their handoffs into smooth high-speed exchanges?",
                    options = listOf(
                        "Stop inside the zone and switch hands after grabbing the baton",
                        "Start outgoing sprinting early at a pre-measured checkmark to hit speed before receiving 'blind' inside the 30 m zone, using alternating hands (R–L–R–L)",
                        "Carry the baton exclusively in left hands throughout all four legs",
                        "Toss the baton lightly before entering the 30 m zone"
                    ),
                    correctIndex = 1,
                    explanation = "Checkmark-timed blind exchanges at matching speed combined with alternating R–L–R–L carriage prevent crashes and cut tenths off team time."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q7",
                    scenario = "During school Sports Day Shot Put heats, two impatient competitors stand inside the 34.92° chalk landing sector retrieving a measuring tape while the next thrower prepares to glide inside the circle, and another pupil rolls a shot carelessly back toward the circle across grass.",
                    question = "Which mandatory field-event safety rules must the Shot Put official enforce immediately?",
                    options = listOf(
                        "Let competitors watch from just 5 metres inside the sector boundary",
                        "Clear EVERYONE outside the 34.92° sector before any thrower enters the circle, and instruct helpers to CARRY—never roll or fling—the heavy shot back cleanly",
                        "Remove sector boundary chalk lines altogether",
                        "Throw only when spectators stand behind the stop board"
                    ),
                    correctIndex = 1,
                    explanation = "Strict sector clearance and carrying heavy shots by hand prevent life-threatening head or ankle impact injuries."
                )
            )
        ),
        StudyTopic(
            id = "pe_s1_t3",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S1,
            term = 3,
            title = "Team Games: Football, Netball & First Aid Basics",
            competency = "Apply fundamental passing, footwork, and rules in football and netball, and administer R.I.C.E. first aid for minor sports injuries.",
            textbookSource = "NCDC Physical Education Learner's Book 1 (Ch. 5–6); FIFA Laws of the Game; World Netball Rules; Uganda Red Cross First Aid",
            summarySections = listOf(
                SummarySection(
                    heading = "Football Laws, Passing & Netball Footwork/Court Zones",
                    overview = "Football and netball anchor Ugandan school games—demanding mastery of spatial zones, strict non-contact rules, and fair officiating.",
                    keyPoints = listOf(
                        "Football (11 vs 11, 2×45 min): inside-foot push pass (non-kicking foot beside ball pointing at target), instep power drive, thigh/chest cushioning; Offside occurs when an attacker is nearer opponents' goal line than both ball and second-last opponent when played by teammate (NOT on throw-ins, corners, or goal kicks!).",
                        "Netball (7 vs 7: GS, GA, WA, C, WD, GD, GK across 3 court thirds — 4×15 min): ONLY GS & GA shoot inside the 4.9 m semicircle; NO player may step into an offside third!",
                        "Netball Footwork & Contact Rules: Catch on 1st foot (landing foot) → may pivot around it, MUST pass/shoot within 3 SECONDS before stepping back onto that landing foot; Obstruction = defending closer than 0.9 m (3 feet) from landing foot.",
                        "Sportsmanship: accept referee calls calmly, shake hands, never argue aggressively."
                    ),
                    ugandaContext = "Uganda's She Cranes (world top-5 netball) and Uganda Cranes inspire intense USSSA school football and netball championships.",
                    workedExample = "Netball Court Zones & Shooting Eligibility Check:\n• Centre (C): Plays Centre Third + both Goal Thirds (NEVER enters either Shooting Circle!).\n• Wing Attack (WA) / Wing Defence (WD): Play Centre Third + one Goal Third (NEVER enter Shooting Circle!).\n• GS & GA: Only players permitted to shoot inside attacking circle."
                ),
                SummarySection(
                    heading = "Soft-Tissue R.I.C.E. First Aid & Nosebleed Management",
                    overview = "Prompt, calm pitch-side care prevents minor ankle twists or nosebleeds from worsening while filtering serious fractures for hospital referral.",
                    keyPoints = listOf(
                        "R.I.C.E. Protocol (first 48 hours for ankle sprains/muscle strains): Rest (stop play immediately), Ice (wrap crushed ice/cold wet cloth—never bare ice straight on skin—for 15–20 min every 2 hrs), Compression (elastic crepe bandage snug, checking toes stay warm/pink!), Elevation (prop limb above heart level). Avoid H.A.R.M. (Heat, Alcohol, Running, hard Massage early!).",
                        "Nosebleed (Epistaxis) Care: sit upright leaning SLIGHTLY FORWARD, breathe through mouth, pinch soft fleshy lower nostrils continuously for 10 full minutes—NEVER tilt head back (blood drains into airway/stomach causing vomiting!).",
                        "Fracture / Concussion Red Flags: visible deformity, inability to bear weight, dizziness/slurred speech after head knock → immobilize & call clinical/hospital care immediately!"
                    ),
                    ugandaContext = "Every school games prefect kit carries elastic crepe bandages, clean gauze, cold packs, disposable gloves, and antiseptic.",
                    workedExample = "Pitch-Side Ankle Sprain Decision Tree:\n• Player hears/feels mild twist on ankle, can wiggle toes without bone deformity.\n• Action: Help player off pitch → Apply R.I.C.E. (Rest + wrapped Ice 15 min + snug figure-8 bandage + Elevate leg above chest).\n• Red Flag Check: If severe bone tenderness or total inability to walk → Splint and refer for clinic X-ray."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Netball Obstruction (0.9 m)", "Foul committed when a defender marks closer than 0.9 m (3 ft) from the ball-carrier's landing foot."),
                KeyTerm("Offside Exception (Football)", "No player can be flagged offside directly from a goal kick, corner kick, or throw-in."),
                KeyTerm("R.I.C.E. & No H.A.R.M.", "Rest, Ice, Compression, Elevation for acute sprains—avoiding Heat, Alcohol, Running, and Massage early."),
                KeyTerm("Forward-Lean Nosebleed Care", "Sitting upright leaning forward while pinching soft nostrils for 10 min so blood exits cleanly without choking.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s1_t3_q1",
                    scenario = "During an intense USSSA school netball match in Kampala, the opposing Centre leaps inside the defending team's shooting semicircle to grab a stray rebound, clutches the ball against her chest for four full seconds searching for a teammate, and hops back onto her landing foot before releasing a chest pass.",
                    question = "Which THREE distinct World Netball violations occurred consecutively in that single play?",
                    options = listOf(
                        "None—the Centre is permitted inside every zone",
                        "Offside (Centre cannot enter either Shooting Circle), 3-second held-ball violation, and Footwork (re-grounding/hopping on the landing foot)",
                        "Double dribble, traveling, and corner kick",
                        "Obstruction under 0.9 m only"
                    ),
                    correctIndex = 1,
                    explanation = "A Centre plays the Centre Third and Goal Thirds only (never inside circles), must pass/shoot within 3 seconds, and may not hop/step back onto her landing foot."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q2",
                    scenario = "In a district football semifinal in Mbale, an attacking winger stands two metres behind the final opposing defender when his fullback launches a fast legal THROW-IN straight from the touchline to his chest; he controls the ball cleanly and curls it into the far net.",
                    question = "Under FIFA Laws of the Game, how must the assistant referee and centre referee judge this goal?",
                    options = listOf(
                        "Wave offside and award an indirect free kick to defenders",
                        "Allow play and award a valid GOAL—a player cannot be judged offside directly from a throw-in, corner kick, or goal kick",
                        "Caution the winger with a yellow card for goal-hanging",
                        "Order a retake of the throw-in from the penalty spot"
                    ),
                    correctIndex = 1,
                    explanation = "FIFA Law 11 explicitly exempts direct throw-ins, goal kicks, and corner kicks from offside infractions."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q3",
                    scenario = "Minutes after twisting his right ankle inside a murram pitch pothole during evening football practice, a Senior 1 player grimaces in swelling pain. A well-meaning senior teammate brings a jar of hot deep-heat rub, starts massaging the swollen ankle vigorously, and urges him to 'jog three slow laps so blood moves.'",
                    question = "Why does hot balm and early massage violate sports first aid, and what exact R.I.C.E. protocol should replace it?",
                    options = listOf(
                        "Cold slows ligament recovery; keep running flat-out",
                        "Heat and vigorous early massage violate 'No H.A.R.M.' by worsening internal bleeding/swelling; apply R.I.C.E. (Rest, wrapped Ice 15–20 min, gentle Compression bandage, Elevation above heart)",
                        "Tie an unyielding wire tourniquet around the calf",
                        "Wait 72 hours before resting the joint"
                    ),
                    correctIndex = 1,
                    explanation = "Early Heat, Alcohol, Running, and Massage dilate torn capillaries and intensify swelling; R.I.C.E. restricts inflammation during the first 48 hours."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q4",
                    scenario = "Under bright midday sun during inter-house netball trials in Tororo, a Senior 1 Goal Attack develops a sudden steady nosebleed. A panicked friend instructs her to lie flat on her back on the bench and tilt her chin vertically upward toward the sky.",
                    question = "What immediate first-aid correction must the trained school medic apply?",
                    options = listOf(
                        "Hold her chin high upward for twenty minutes",
                        "Sit her upright leaning SLIGHTLY FORWARD, pinch the soft fleshy lower bridge of the nose steadily for 10 full minutes, and let her breathe calmly through her mouth",
                        "Stuff dry tissue rolls deep inside both nostrils and let her resume play immediately",
                        "Pour boiling water over a cloth onto her nose"
                    ),
                    correctIndex = 1,
                    explanation = "Tilting backward channels blood down the throat causing choking or vomiting; leaning forward while pinching soft nostrils aids safe clotting."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q5",
                    scenario = "Inside the netball shooting circle, a tall Goal Keeper steps to just 0.5 metres in front of the Goal Shooter's landing foot and stretches both arms straight outward horizontally before the ball leaves the shooter's hands.",
                    question = "What penalty must the netball umpire blow immediately, and what minimum legal distance applies?",
                    options = listOf(
                        "Play on—raising arms at 0.5 m is skilled marking",
                        "Obstruction penalty (free pass/shot for the attacker)—defenders must maintain at least 0.9 m (3 feet) clearance from the ball-carrier's landing foot",
                        "Throw-in from the backline",
                        "Re-throw by the Centre"
                    ),
                    correctIndex = 1,
                    explanation = "Defending closer than 0.9 m (3 feet) before the ball is released constitutes Obstruction."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q6",
                    scenario = "During a fast counter-attack in football, a left-footed midfielder approaches a rolling ball to deliver a crisp 15-metre push pass to a teammate while avoiding wild mis-kicks.",
                    question = "Which biomechanical cues ensure an accurate inside-of-the-foot push pass?",
                    options = listOf(
                        "Strike beneath the ball with stiff toes while leaning far backward",
                        "Plant the non-kicking foot beside the ball pointing at the target, lock the kicking ankle firmly at 90°, and strike cleanly through the ball's midline with the broad inside arch",
                        "Kick blindly with the heel while jumping upward",
                        "Plant the standing foot one metre behind the ball"
                    ),
                    correctIndex = 1,
                    explanation = "Alignment of the plant foot plus a locked 90° ankle contacting the ball's centre ensures crisp ground accuracy."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q7",
                    scenario = "While competing for a header during football training, two players bang shins hard; Player A limps off with severe bone tenderness mid-shin and visible angulation, unable to bear even slight weight on his toes.",
                    question = "Why would applying simple R.I.C.E. and sending him home walking be dangerous, and what must the pitch-side first aider do?",
                    options = listOf(
                        "Wrap tightly and tell him to run slowly until numbness fades",
                        "Recognize fracture Red Flags (visible deformity, focal bone pain, inability to bear weight)—keep him still, immobilize/splint the leg in its found position, and arrange urgent clinical transport/X-ray",
                        "Pull the crooked shin bone sharply straight with teammates holding his shoulders",
                        "Ignore until tomorrow morning"
                    ),
                    correctIndex = 1,
                    explanation = "Deformity and inability to bear weight indicate a potential fracture; never force realignment or weight-bearing—immobilize and refer urgently."
                )
            )
        ),
        // SENIOR 2
        StudyTopic(
            id = "pe_s2_t1",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S2,
            term = 1,
            title = "Volleyball, Basketball & Gymnastics Basics",
            competency = "Execute volleyball dig/set/underarm serve, basketball dribble/chest pass/lay-up, and balanced gymnastic sequences safely.",
            textbookSource = "NCDC Physical Education Learner's Book 2 (Ch. 1–2); FIVB Volleyball Rules; FIBA Basketball Official Rules",
            summarySections = listOf(
                SummarySection(
                    heading = "Volleyball & Basketball Court Rules & Technique",
                    overview = "Volleyball and basketball require rapid court transitions, clean ball handling, and strict compliance with rotation, contact, and time violations.",
                    keyPoints = listOf(
                        "Volleyball (6 players on 18×9 m court, rally scoring to 25 pts win by 2; 5th set to 15): Pass/Dig (flat joined forearms, knees bent) → Set (overhead fingertips above forehead) → Spike; max 3 hits per side (a block touch does NOT count as 1 of the 3 hits!); rotate 1 spot CLOCKWISE upon winning service; back-row players cannot jump-spike from inside the 3 m attack line.",
                        "Basketball (5 vs 5 on 28×15 m court, 4×10 min FIBA): Chest pass, Bounce pass, Fingertip dribble (head up), BEEF shooting (Balance, Eyes on rim, Elbow under ball, Follow-through wrist snap), Lay-up (right-left jump off left foot shooting right hand).",
                        "Basketball Violations: Traveling (moving pivot foot illegally), Double Dribble (dribbling with two hands or resuming after picking up ball), 24-second shot clock, 8-second backcourt clearance, 3-second key lane limit, 5 personal fouls = foul out!"
                    ),
                    ugandaContext = "Uganda's Silverbacks & Gazelles basketballers and Namboole/school volleyball finals inspire youth leagues across Kampala, Jinja, and Gulu.",
                    workedExample = "Volleyball Block + 3-Touch Sequence:\n• Opponent spikes → Uganda blocker jumps and deflects ball downward onto Ugandan side (Touch 0 — block does NOT use up a team touch!).\n• Defender digs ball up (Touch 1) → Setter sets high (Touch 2) → Outside hitter spikes over net (Touch 3) → Totally Legal!"
                ),
                SummarySection(
                    heading = "Gymnastics: Core Balances, Rolls & Mat Safety",
                    overview = "Floor gymnastics teaches spatial body control, core strength, rotational momentum, and shock-absorbing landings across sports.",
                    keyPoints = listOf(
                        "Pre-session safety: lay clean padded mats flush without gaps, remove watches/earrings/sharp hairpins, tie long hair, work barefoot or in gymnastics shoes, and assign an alert Spotter beside balance or inversion stations.",
                        "Forward Roll: squat, hands shoulder-width flat, TUCK CHIN tightly to chest so back of shoulders/upper back—NEVER crown of head/neck!—contacts mat, push off toes and finish smoothly to feet.",
                        "Static vs Dynamic Balances: V-sit, stork stand, arabesque, shoulder stand (hands supporting hips, elbows tucked), cartwheel—hold crisp tension for 3 full seconds with steady breathing.",
                        "Safe landing mechanics from jumps/vaults: land toes-to-heels flexing ankles, knees, and hips smoothly ('absorb quietly like a cat')."
                    ),
                    ugandaContext = "Teaching safe tuck-and-roll landings lowers collarbone and wrist fractures during rugby, football, and athletics falls.",
                    workedExample = "Checklist for Teaching a Safe Forward Roll:\n1. Mat inspected flat, zero hard floor edges exposed.\n2. Hands flat shoulder-width, fingers pointing forward.\n3. Chin tucked onto chest ('hold an imaginary orange under your chin!').\n4. Roll across rounded upper back smoothly—stand without pushing hands on floor."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Volleyball Rotation & Block", "Clockwise shift of 6 court players upon winning serve; a net block touch does not count toward the 3-hit limit."),
                KeyTerm("BEEF Shooting Form", "Basketball free-throw/jump-shot mechanics: Balance, Eyes, Elbow alignment, and wrist Follow-through."),
                KeyTerm("Double Dribble / Traveling", "FIBA violations of restarting a stopped dribble or shifting the planted pivot foot without dribbling."),
                KeyTerm("Cervical Chin-Tuck", "Essential gymnastics cue tucking chin to chest during forward rolls so weight never crushes neck vertebrae.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s2_t1_q1",
                    scenario = "In the fifth deciding set of an inter-school Volleyball final in Jinja, Team A's middle blocker leaps at the net and deflects an opponent's sharp spike downward onto Team A's court. Immediately, Player 1 digs the ball up, Player 2 sets it high, and Player 3 smashes it over the net onto Team B's floor.",
                    question = "Why must the first referee award the rally point to Team A rather than whistling a 'Four Hits' fault?",
                    options = listOf(
                        "Fifth sets allow four team hits",
                        "Under FIVB rules, a net block contact does NOT count as one of the defending team's three allowed contacts—leaving three full touches (dig, set, spike)",
                        "Underarm digs are excluded from hit counts",
                        "Spiking from the front row cancels earlier hits"
                    ),
                    correctIndex = 1,
                    explanation = "A block touch is officially excluded from a team's three-hit allowance, so Team A legally completed three subsequent contacts."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q2",
                    scenario = "Driving along the baseline in a USSSA Basketball match, a point guard stops her bounce cleanly, grips the ball firmly with both hands while boxed in by defenders, pivots smoothly on her left foot, then bounces the ball onto the hardwood again to dribble toward the hoop.",
                    question = "Which specific FIBA violation must the trailing official blow immediately?",
                    options = listOf(
                        "Three-second key lane violation",
                        "Double dribble—initiating a fresh dribble after having terminated the previous dribble with a two-hand hold",
                        "Eight-second backcourt failure",
                        "Shot-clock goaltending"
                    ),
                    correctIndex = 1,
                    explanation = "Once a ball-handler picks up a live dribble in one or both hands, starting another dribble without passing or shooting is a double dribble."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q3",
                    scenario = "During a Senior 2 floor gymnastics lesson in Mbarara, a student attempts a forward roll on padded mats while staring straight ahead at the teacher instead of bending his neck—causing the crown of his head to strike the mat awkwardly.",
                    question = "What urgent safety correction must the teacher enforce before allowing another roll?",
                    options = listOf(
                        "Spring higher onto the top of his skull for extra momentum",
                        "Tuck his chin tightly onto his chest ('grip an imaginary orange under the chin') so body weight rolls smoothly across the rounded upper back/shoulders, protecting cervical vertebrae",
                        "Pull the padded mats apart so friction drops",
                        "Cross legs tightly mid-roll"
                    ),
                    correctIndex = 1,
                    explanation = "Cervical chin-tuck keeps force safely across rounded shoulder blades rather than compressing delicate neck vertebrae."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q4",
                    scenario = "Trailing 18–20 in Volleyball, Team B wins a crucial side-out point while receiving Team A's serve and earns the right to serve next. However, Team B's Front-Left player immediately runs back to the service line while Front-Right stays near the net.",
                    question = "What FIVB rotational infraction has Team B committed?",
                    options = listOf(
                        "Teams keep fixed court spots throughout a whole set",
                        "Winning serve triggers a mandatory ONE-position CLOCKWISE rotation—so Front-Right (Zone 2) shifts to Back-Right (Zone 1) to serve",
                        "Players must rotate one spot counter-clockwise",
                        "Only back-row players rotate positions"
                    ),
                    correctIndex = 1,
                    explanation = "Every side-out winning service requires all six on-court players to shift one zone clockwise so Zone 2 becomes the new Zone 1 server."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q5",
                    scenario = "Practicing basketball free throws after school, a shooting guard releases shots cleanly with balanced knees, yet misses right and short consistently because his shooting elbow sticks far outward and his wrist remains locked flat after release.",
                    question = "Applying the BEEF shooting checklist, which two mechanical fixes straighten accuracy and add soft backspin?",
                    options = listOf(
                        "Close Eyes early and lean sideways",
                        "Align the Elbow directly beneath the ball facing the rim ('E') and snap the shooting wrist downward in crisp Follow-through ('F')",
                        "Slap the ball with a flat rigid palm",
                        "Jump backward two metres away from the line"
                    ),
                    correctIndex = 1,
                    explanation = "Alignment under the ball (Elbow) keeps line true while relaxed wrist snap (Follow-through) provides soft arcing touch."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q6",
                    scenario = "During an intense basketball fourth quarter, Team X crosses half-court in 6 seconds, yet their tall centre stands planted motionless with both feet inside the opponent's painted key lane for 5 full seconds waiting for a lob pass—while a teammate fires a shot just as the 24-second buzzer sounds.",
                    question = "Which violation did the referee correctly whistle BEFORE the shot was even released?",
                    options = listOf(
                        "8-second backcourt violation",
                        "3-second painted key lane violation against the stationary offensive centre",
                        "Double dribble",
                        "5-second throw-in delay"
                    ),
                    correctIndex = 1,
                    explanation = "Under FIBA rules, an attacking player cannot remain inside the opponents' restricted painted key area for more than 3 consecutive seconds while their team controls a live ball in the frontcourt."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q7",
                    scenario = "Before a Senior 2 gymnastic balance and rolling circuit, the PE prefect inspects the hall: two mats are separated by a 15 cm bare concrete gap, three learners still wear metal wristwatches and dangling earrings, and no spotter stands beside the shoulder-stand station.",
                    question = "Which THREE pre-session safety controls must be rectified before any pupil touches a mat?",
                    options = listOf(
                        "Dim hall lights and remove shoes only",
                        "Push mats flush together eliminating concrete gaps, remove all watches/earrings/sharp hairpins, and station an alert Spotter beside inversion/balance mats",
                        "Apply cooking oil onto mats to slide smoothly",
                        "Ask everyone to skip warm-up stretches"
                    ),
                    correctIndex = 1,
                    explanation = "Flush gap-free mats, zero jewelry, and attentive spotting prevent preventable joint, skin, and neck injuries in gymnastics."
                )
            )
        ),
        StudyTopic(
            id = "pe_s2_t2",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S2,
            term = 2,
            title = "Anatomy & Physiology of Exercise: Muscles, Heart & Lungs",
            competency = "Explain how skeletal muscles, heart rate, stroke volume, and breathing respond to exercise and regular training.",
            textbookSource = "NCDC Physical Education Learner's Book 2 (Ch. 3–4); Tortora & Derrickson Anatomy/Exercise Physiology; Kapchorwa High-Altitude Studies",
            summarySections = listOf(
                SummarySection(
                    heading = "Cardiorespiratory Physiology, Cardiac Output & Altitude Training",
                    overview = "During vigorous movement, skeletal muscles consume up to 15–20× more oxygen, prompting coordinated acute and long-term adaptations in heart, blood, and lungs.",
                    keyPoints = listOf(
                        "Cardiac Output (Q) = Heart Rate (HR, beats/min) × Stroke Volume (SV, mL/beat). At rest ~70 bpm × 70 mL ≈ 4.9 L/min; during maximal Ugandan 5,000 m running, Q rises above 20–25 L/min!",
                        "Long-Term Aerobic Adaptations: Cardiac hypertrophy (thicker, stronger left ventricle pumps higher Stroke Volume) → Resting Heart Rate drops (bradycardia, e.g., 72 bpm down to ~50–55 bpm) and pulse recovers toward baseline much faster after sprints.",
                        "Respiratory Mechanics: diaphragm and external intercostal muscles expand thorax more powerfully during exercise, raising Respiratory Rate and Tidal Volume; VO₂ max (maximum O₂ uptake) climbs with endurance training.",
                        "High-Altitude Adaptation (Kapchorwa ~2,000–2,500 m on Mt. Elgon): lower atmospheric O₂ partial pressure stimulates kidney EPO hormone → body produces extra hemoglobin-rich red blood cells, boosting O₂ transport when racing at sea level!"
                    ),
                    ugandaContext = "Joshua Cheptegei and Jacob Kiplimo train at Kapchorwa's high-altitude camp specifically to maximize natural red-blood-cell oxygen delivery.",
                    workedExample = "Cardiac Output Calculation (Before vs After 12-Week Training):\n• Untrained Student at Rest: HR = 75 bpm, SV = 64 mL/beat → Q = 75 × 64 = 4,800 mL/min (4.8 L/min).\n• Same Student After 12 Weeks Endurance Running: SV rises to 80 mL/beat; for same resting 4.8 L/min demand, Resting HR drops to 4,800 ÷ 80 = 60 bpm!"
                ),
                SummarySection(
                    heading = "Antagonistic Muscles, Fiber Types & Oxygen Debt (EPOC)",
                    overview = "Skeletal muscles only PULL (contract)—never push—working in antagonistic pairs across joints while switching between aerobic and anaerobic ATP pathways.",
                    keyPoints = listOf(
                        "Antagonistic Pairs: Prime mover (Agonist) contracts while Antagonist relaxes smoothly — e.g., Biceps (flexes elbow) vs Triceps (extends elbow); Quadriceps (extends knee when kicking football) vs Hamstrings (flexes knee).",
                        "Muscle Fiber Types: Type I Slow-Twitch (red, rich myoglobin/mitochondria, high fatigue resistance — dominates 5,000 m / marathon); Type II Fast-Twitch (pale, explosive rapid power, fatigues fast — dominates 100 m sprint, shot put, high jump).",
                        "Aerobic vs Anaerobic & Oxygen Debt (EPOC): Aerobic respiration (glucose + O₂ → CO₂ + H₂O + high ATP) powers sustained play; intense 200 m/400 m sprints outpace O₂ delivery → Anaerobic glycolysis accumulates lactic acid (causing burn/cramp), creating an Oxygen Debt repaid after finish via fast deep breathing and cool-down."
                    ),
                    ugandaContext = "Knowing Quadriceps–Hamstring balance reminds school footballers to stretch and strengthen BOTH sides equally to stop sudden hamstring tears.",
                    workedExample = "Kicking a Football — Antagonistic Muscle Action:\n• Backswing (knee bends): Hamstrings = Agonist (contracts); Quadriceps = Antagonist (relaxes/lengthens).\n• Follow-through Kick (knee straightens forcefully): Quadriceps = Agonist (contracts); Hamstrings = Antagonist (relaxes)."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Cardiac Output (HR × SV)", "Total blood pumped per minute by the left ventricle (Heart Rate × Stroke Volume)."),
                KeyTerm("Oxygen Debt (EPOC)", "Extra oxygen consumed during heavy breathing after anaerobic exertion to clear lactic acid and restore ATP."),
                KeyTerm("Agonist & Antagonist", "Opposing skeletal muscle pair (e.g., Quadriceps vs Hamstrings) where one contracts to pull while the partner relaxes."),
                KeyTerm("High-Altitude EPO Effect", "Natural increase in red blood cells triggered by lower oxygen levels at camps like Kapchorwa.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s2_t2_q1",
                    scenario = "Before joining her school cross-country squad in January, Sarah records a resting radial pulse of 76 bpm and an estimated stroke volume of 65 mL/beat. After four months of consistent aerobic distance training, her stronger left ventricle pumps 85 mL/beat while supplying the exact same resting Cardiac Output (Q).",
                    question = "Calculate Sarah's baseline resting Cardiac Output and her new adapted Resting Heart Rate after training.",
                    options = listOf(
                        "Q = 4.94 L/min; Resting HR rises to 98 bpm",
                        "Q = 4.94 L/min (4,940 mL/min); Resting HR drops to ~58 bpm (4,940 ÷ 85)",
                        "Q = 6.50 L/min; Resting HR stays 76 bpm",
                        "Q = 3.20 L/min; Resting HR drops to 40 bpm"
                    ),
                    correctIndex = 1,
                    explanation = "Cardiac Output Q = 76 × 65 = 4,940 mL/min (4.94 L/min). With SV adapted to 85 mL/beat, Resting HR = 4,940 ÷ 85 ≈ 58 bpm."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q2",
                    scenario = "A Ugandan 400 m hurdler runs maximally for 52 seconds in Kampala. Crossing the finish line, she stops running immediately yet keeps gasping deeply and rapidly for nearly three minutes while her calves feel stiff and burning.",
                    question = "What physiological mechanism drives her prolonged heavy breathing AFTER muscle movement stops?",
                    options = listOf(
                        "Repaying Oxygen Debt (EPOC) built up during anaerobic glycolysis so liver and muscles oxidize lactic acid and restore ATP/PC stores",
                        "Sudden collapse of alveolar surface area at finish",
                        "Excess Type I slow-twitch muscle fat accumulation",
                        "Blocked intercostal expansion from warm-up stretches"
                    ),
                    correctIndex = 0,
                    explanation = "Maximal 400 m sprinting outpaces oxygen delivery, producing lactic acid and an Oxygen Debt repaid post-exercise via elevated ventilation."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q3",
                    scenario = "Watching a video clip of a school footballer kicking a free kick, S2 learners freeze the frame at the forward kicking phase as his right knee snaps straight from bent to extended to propel the ball.",
                    question = "Identify the exact Agonist (contracting) and Antagonist (relaxing) muscle pair controlling that knee extension.",
                    options = listOf(
                        "Biceps femoris contracts; Biceps brachii relaxes",
                        "Quadriceps contract forcefully as Agonist while Hamstrings lengthen/relax smoothly as Antagonist",
                        "Hamstrings contract as Agonist while Quadriceps relax",
                        "Gastrocnemius pushes the kneecap backward"
                    ),
                    correctIndex = 1,
                    explanation = "Antagonistic pairs work oppositely: Quadriceps extend the knee while rear Hamstrings relax to permit fast, injury-free leg swing."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q4",
                    scenario = "Sports physiologists compare two elite Ugandan athletes: Athlete 1 consistently wins 10,000 m mountain road races with minimal muscle burn, whereas Athlete 2 produces blistering 100 m sprint starts and 7.5 m long jumps before tiring within 20 seconds.",
                    question = "Which predominant skeletal muscle fiber traits account for Athlete 1 vs Athlete 2?",
                    options = listOf(
                        "Both rely solely on white anaerobic fibers",
                        "Athlete 1 possesses high Type I slow-twitch fibers (rich myoglobin, dense mitochondria); Athlete 2 relies on high Type II fast-twitch fibers (rapid explosive force)",
                        "Athlete 1 carries Type II fibers; Athlete 2 carries Type I fibers",
                        "Fiber composition has zero impact on speed versus endurance"
                    ),
                    correctIndex = 1,
                    explanation = "Type I red fibers sustain aerobic contractions over distance; Type II fast-twitch fibers generate rapid anaerobic power."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q5",
                    scenario = "Four weeks before an international marathon in London, Ugandan national runners conduct high-volume camp training at 2,200 m above sea level in Kapchorwa on the slopes of Mount Elgon before descending to sea level.",
                    question = "What natural hematological adaptation acquired in Kapchorwa boosts oxygen delivery at sea level?",
                    options = listOf(
                        "Reduced lung tidal volume during rest",
                        "Lower oxygen partial pressure triggers kidney EPO release, increasing natural red blood cell and hemoglobin concentration for greater O₂ transport",
                        "Decreased stroke volume of the left ventricle",
                        "Complete elimination of lactic acid buildup"
                    ),
                    correctIndex = 1,
                    explanation = "Hypoxia at ~2,200 m stimulates erythropoietin (EPO), elevating natural red-cell hemoglobin capacity upon returning to sea level."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q6",
                    scenario = "During a maximal 1,500 m track final, an elite runner's Heart Rate peaks at 195 bpm while Stroke Volume averages 125 mL/beat—compared with her resting baseline of 60 bpm × 75 mL/beat (4.5 L/min).",
                    question = "What is the runner's maximal Cardiac Output in litres per minute during the race, and roughly how many times higher is it than resting?",
                    options = listOf(
                        "12.0 L/min (about 2.7× resting)",
                        "24.375 L/min (~24.4 L/min — roughly 5.4× resting output)",
                        "18.0 L/min (4.0× resting)",
                        "9.5 L/min (2.1× resting)"
                    ),
                    correctIndex = 1,
                    explanation = "Q_max = 195 × 125 = 24,375 mL/min = 24.375 L/min; 24.375 ÷ 4.5 ≈ 5.42× resting Cardiac Output."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q7",
                    scenario = "A school footballer spends months exclusively training heavy front-thigh leg-extension machines without ever stretching or strengthening his rear hamstrings, then pulls his hamstring violently mid-sprint.",
                    question = "Using antagonistic muscle balance and breathing mechanics, why do unbalanced strength routines risk soft-tissue tears?",
                    options = listOf(
                        "Strong quadriceps outpull tight weak hamstrings when decelerating high-speed leg swings",
                        "Diaphragm contraction tears hamstrings",
                        "Slow-twitch fibers snap during resting sleep",
                        "Strong veins burst during walking"
                    ),
                    correctIndex = 0,
                    explanation = "During fast sprint follow-through, eccentric braking by weak tight hamstrings against overpowering quadriceps causes acute tears."
                )
            )
        ),
        StudyTopic(
            id = "pe_s2_t3",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S2,
            term = 3,
            title = "Nutrition for Athletes, Drug-Free Sport & Traditional Games",
            competency = "Plan balanced sports nutrition, reject banned performance-enhancing drugs, and preserve Ugandan traditional games.",
            textbookSource = "NCDC Physical Education Learner's Book 2 (Ch. 5–6); WADA Clean Sport Code; Ugandan Traditional Games Compendium",
            summarySections = listOf(
                SummarySection(
                    heading = "Athlete Nutrition, Hydration & WADA Anti-Doping",
                    overview = "Peak Ugandan athletes fuel training through affordable local balanced diets while defending sport integrity under World Anti-Doping Agency (WADA) rules.",
                    keyPoints = listOf(
                        "Carbohydrate Loading & Energy: complex carbs (posho, millet porridge, brown rice, matooke, sweet potatoes, cassava) fill muscle & liver glycogen—best eaten 2.5–3 hours before competition so digestion finishes cleanly.",
                        "Protein Recovery & Micronutrients: beans, silverfish (mukene), tilapia, eggs, groundnuts, and soy rebuild micro-torn muscle within 30–60 min post-session; dark greens (dodo/nakati) & citrus fruits supply iron (prevents anemia!) and Vitamin C/electrolytes.",
                        "Smart Hydration: water + pinch of natural salt/fruit juice (oral rehydration after heavy sweat) replaces lost water and Na⁺/K⁺ electrolytes—avoiding sugary sodas or caffeinated energy drinks right before heats.",
                        "Anti-Doping Integrity: WADA strictly bans Anabolic Steroids (liver tumors, heart failure, aggression, infertility), artificial EPO (thickens blood causing strokes), and Stimulants; athletes uphold 'Strict Liability' (responsible for every pill/supplement entering their body!)."
                    ),
                    ugandaContext = "Local Ugandan meals—millet/maize posho with beans, mukene, avocado, and dodo—deliver elite athletic fuel far more cheaply than imported powders.",
                    workedExample = "Athlete Match-Day Ugandan Menu Plan:\n• 3 hrs pre-race: Millet porridge + steamed sweet potato + ripe banana (steady glycogen, low fat).\n• During warm breaks: Cool clean water sips.\n• Within 45 min post-race: Posho/rice + beans + grilled fish/egg + dodo greens + mango (glycogen refill + amino-acid muscle repair + iron)."
                ),
                SummarySection(
                    heading = "Traditional Ugandan Games, Folk Dance & Cultural Inclusion",
                    overview = "Indigenous Ugandan games and folk dances preserve heritage while training strategic reasoning, agility, endurance, and community unity.",
                    keyPoints = listOf(
                        "Omweso (Mweso — Uganda's royal mancala strategy game): 32-pit wooden board cultivating rapid mental arithmetic, pattern prediction, and patience.",
                        "Active Indigenous Games: Kwekalakasa / Tug-of-war (isometric muscular strength & team rhythm), Okukuba obukoko / Traditional Wrestling (balance, core leverage, respectful non-injury rules), Dodgeball/Kwepena (agility, reaction time, spatial vision), Rope skipping / Amagulu.",
                        "Cultural Folk Dances as Aerobic Fitness: Baganda Bakisimba/Nankasa, Acholi Larakaraka, Bunyoro/Tooro Runyege, Bugisu Kadodi, Bakiga Ekizino—elevating heart rate aerobically while celebrating identity.",
                        "Safety & Inclusion: adapt traditional games onto grassy cleared pitches, respect gender equity, and ensure learners with disabilities join fairly."
                    ),
                    ugandaContext = "Uganda's National Omweso Championships and school MDD/PE festivals celebrate how indigenous heritage builds sharp minds and strong bodies.",
                    workedExample = "Analyzing Fitness Benefits of Traditional Ugandan Activities:\n• Ekizino (Kigezi jump dance) → Cardiovascular endurance + explosive calf power.\n• Kwepena (traditional dodgeball) → Agility + reaction time + hand-eye coordination.\n• Omweso → Cognitive strategic calculation + composure under pressure."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Glycogen Loading", "Eating complex starchy foods prior to endurance competition to maximize muscle energy stores."),
                KeyTerm("Strict Liability (WADA)", "Anti-doping rule holding every athlete personally accountable for any banned substance found in their sample."),
                KeyTerm("Anabolic Steroids", "Banned synthetic hormones causing dangerous heart, liver, and hormonal harm while cheating fair play."),
                KeyTerm("Omweso & Kwepena", "Classic Ugandan games training strategic calculation (Omweso) and dodging agility/reaction speed (Kwepena).")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s2_t3_q1",
                    scenario = "Forty minutes before her district 1,500 m final in Soroti, a runner eats a large greasy plate of deep-fried pork and chips washed down with two chilled bottles of sugary carbonated soda. By Lap 2 she clutches sharp abdominal stitches and drops out.",
                    question = "How should a sports nutritionist redesign her match-day meal schedule to deliver clean glycogen without gut distress?",
                    options = listOf(
                        "Eat double fried pork 15 minutes before the gun to keep fullness high",
                        "Consume a moderate low-fat complex-carbohydrate meal (millet porridge, sweet potato, steamed matooke, or ripe banana) 2.5–3 hours pre-race and sip plain water",
                        "Fast completely for 36 hours before racing",
                        "Drink concentrated sugar syrup five minutes before starting"
                    ),
                    correctIndex = 1,
                    explanation = "Fats and heavy meats slow gastric emptying while fizzy sodas cause bloating; complex carbohydrates eaten 2.5–3 hours beforehand digest cleanly into muscle glycogen."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q2",
                    scenario = "Inside an unregulated roadside gym in Kampala, a private trainer offers a promising school 200 m sprinter unlabeled white 'Power Gain' capsules, insisting: 'USSSA doesn't drug-test students anyway, and these build instant muscle!'",
                    question = "Under WADA anti-doping rules and athlete health science, why must the sprinter reject unlabeled supplements completely?",
                    options = listOf(
                        "Because capsules contain only harmless bean flour",
                        "Unmarked pills often conceal banned Anabolic Steroids or Stimulants risking liver tumors, heart damage, and Strict Liability sanctions (every athlete is strictly accountable for anything in their sample)",
                        "Because WADA prohibits drinking clean oral rehydration salts",
                        "Because carbohydrates are banned under Olympic law"
                    ),
                    correctIndex = 1,
                    explanation = "Strict Liability makes athletes personally liable for any prohibited substance detected, while hidden steroids cause serious cardiovascular and endocrine harm."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q3",
                    scenario = "Returning from an exhausting two-hour football training session in Gulu, players experience heavy thigh soreness and depleted energy stores as they line up at the school dining hall.",
                    question = "Which affordable Ugandan meal combination restores BOTH muscle glycogen and amino acids for micro-tear repair plus micronutrients within 60 minutes?",
                    options = listOf(
                        "Black tea with two dry wheat biscuits",
                        "Posho/rice (complex carbs) + beans & mukene/tilapia (protein) + dodo greens & fresh mango (iron + Vitamin C)",
                        "Plain salted cold water only",
                        "Three deep-fried samosas and carbonated soda"
                    ),
                    correctIndex = 1,
                    explanation = "Pairing complex carbohydrates with beans/silverfish protein and iron/Vitamin-C vegetables accelerates glycogen refill and muscle fiber repair."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q4",
                    scenario = "When heavy afternoon rain forces PE indoors in Kabale, the sports teacher pairs half the class on 32-pit wooden Omweso boards while the remaining squads rotate through energetic Ekizino folk jump-dance and timed rope-skipping intervals.",
                    question = "Which complementary cognitive and physiological capacities do Omweso and Ekizino train respectively?",
                    options = listOf(
                        "Both solely test single-rep upper-body bench press",
                        "Omweso builds rapid mental arithmetic, strategic prediction, and patience; Ekizino elevates aerobic heart rate and explosive calf/quad power",
                        "Omweso trains shoulder flexibility; Ekizino requires zero heart-rate rise",
                        "Neither preserves indigenous Ugandan movement heritage"
                    ),
                    correctIndex = 1,
                    explanation = "Omweso sharpens strategic memory and counting under pressure while high-energy traditional dances develop aerobic stamina and lower-limb power."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q5",
                    scenario = "A talented Senior 2 female 3,000 m runner grows unusually pale, dizzy during warm-ups, and short of breath mid-race. Clinical screening reveals low hemoglobin while her meal log shows she avoids beans, silverfish (mukene), liver, and dodo/nakati greens.",
                    question = "Which mineral deficiency explains her impaired oxygen transport, and what dietary pairing improves absorption?",
                    options = listOf(
                        "Excess dietary sodium blocking lungs",
                        "Iron-deficiency anemia lowering hemoglobin oxygen binding; eat iron-rich mukene/beans/dodo alongside Vitamin-C fruits (oranges/guavas)",
                        "Calcium overdose weakening alveoli",
                        "Too much millet porridge"
                    ),
                    correctIndex = 1,
                    explanation = "Iron forms the oxygen-carrying heme core of hemoglobin; Vitamin C substantially enhances absorption of plant-based non-heme iron."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q6",
                    scenario = "During a hot afternoon regional netball festival in Jinja, players sweat heavily across three back-to-back games and begin suffering painful calf muscle cramps despite drinking tiny sips of sugary soda between halves.",
                    question = "What hydration imbalance triggered the cramps, and what affordable fluid strategy prevents it?",
                    options = listOf(
                        "Excessive oxygen intake during intervals",
                        "Water and Na⁺/K⁺ electrolyte loss through heavy sweat; drink cool plain water regularly every 15–20 min plus natural salted fruit juice or ORS post-match",
                        "Drinking hot tea during breaks",
                        "Avoiding all fluids until bedtime"
                    ),
                    correctIndex = 1,
                    explanation = "Prolonged sweat depletes both fluid volume and sodium/potassium electrolytes vital for normal neuromuscular firing."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q7",
                    scenario = "At a traditional games gala in Lira, two students organize Kwepena (traditional dodgeball) on a stony courtyard beside broken concrete blocks, insisting boys play exclusively while telling a learner with mild asthma to watch silently from the edge.",
                    question = "Which THREE PE management corrections turn that traditional game into a safe, inclusive educational session?",
                    options = listOf(
                        "Replace dodgeballs with solid wooden blocks",
                        "Clear stones onto flat grassy ground, organize fair mixed/inclusive gender participation, and allow paced roles with prescribed inhaler nearby for the asthmatic learner",
                        "Force all participants onto bare concrete",
                        "Eliminate dodging boundaries altogether"
                    ),
                    correctIndex = 1,
                    explanation = "Traditional games thrive when grounds are hazard-cleared, gender-inclusive, and adapted safely for learners with chronic conditions."
                )
            )
        ),
        // SENIOR 3
        StudyTopic(
            id = "pe_s3_t1",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S3,
            term = 1,
            title = "Training Principles (FITT & Sport) & Designing Fitness Plans",
            competency = "Design a personalized multi-week training program applying Specificity, Progressive Overload, FITT, Reversibility, and Recovery.",
            textbookSource = "NCDC Physical Education Learner's Book 3 (Ch. 1–2); ACSM Exercise Prescription Guidelines; Honeybourne PE Textbook",
            summarySections = listOf(
                SummarySection(
                    heading = "SPORT Principles, FITT Levers & Target Heart-Rate Zones",
                    overview = "Random exhausting workouts lead to plateaus or injury; effective conditioning follows scientific SPORT and FITT rules scaled to personal heart-rate zones.",
                    keyPoints = listOf(
                        "SPORT Principles: Specificity (train exact muscles, joints, and energy system of your sport); Progressive Overload (increase one demand safely ~5–10% weekly—never jump volume + intensity simultaneously!); Reversibility ('use it or lose it' within 2–4 weeks of stopping); Tedium (vary drills/routes so training stays engaging).",
                        "FITT Formula: Frequency (days/week: e.g., 3–5×), Intensity (% Max HR or % 1RM load), Time (duration: e.g., 30–45 min), Type (continuous, interval, circuit, resistance).",
                        "Target Heart-Rate Formulas: Estimated Max HR = 220 − Age. Aerobic Endurance Zone = 60%–80% of Max HR; Anaerobic Threshold/Sprint Peak = 80%–95% of Max HR (or Karvonen Heart Rate Reserve = [(MaxHR − RestHR) × %Intensity] + RestHR).",
                        "Supercompensation & Recovery: training breaks muscle micro-fibers down; sleep (8 hrs) and rest days rebuild them stronger."
                    ),
                    ugandaContext = "Preparing a 6-week District Athletics plan using FITT prevents shin splints in learners who otherwise sprint flat-out every single evening.",
                    workedExample = "Target Heart-Rate & FITT Prescription (Age 17 Football Midfielder):\n• Max HR = 220 − 17 = 203 bpm.\n• Aerobic Zone (70%–80% Max HR) = 0.70×203 (142 bpm) to 0.80×203 (162 bpm).\n• Week 1 FITT: F = 3 days/wk, I = 142–162 bpm, T = 25 min, T = Continuous/Fartlek runs.\n• Week 3 Overload: Increase Time from 25 min → 30 min safely."
                ),
                SummarySection(
                    heading = "Matching Training Methods to Fitness Goals",
                    overview = "Different athletic demands require choosing among Continuous, Fartlek ('speed play'), Interval, Circuit, Weight/Resistance, and Plyometric training.",
                    keyPoints = listOf(
                        "Continuous Training: steady non-stop aerobic effort (20–45 min @ 60–75% Max HR) — builds base stamina for 5,000 m & midfielders.",
                        "Fartlek ('Speed Play'): varying pace over grass, slopes, and flats (sprint 50 m → jog 100 m → stride uphill) — ideal on natural Ugandan school fields!",
                        "Interval Training: repeated high-intensity bouts (e.g., 6 × 200 m @ 85%) separated by measured recovery walks/jogs — develops anaerobic lactate tolerance and speed.",
                        "Circuit Training & Plyometrics: Circuit (6–10 bodyweight stations: push-ups, squats, burpees, planks, shuttle runs); Plyometrics (bounding, squat jumps, box hops) develop explosive Power."
                    ),
                    ugandaContext = "Bodyweight circuit stations marked on grass with chalk or cones deliver complete strength-endurance training without needing expensive gym machines.",
                    workedExample = "Choosing the Right Method:\n• Long-jumper seeking explosive takeoff power → Plyometrics (bounding/box jumps).\n• 100 m sprinter seeking speed & lactate tolerance → Short Sprint Intervals with full rest.\n• Footballer seeking mixed match pace changes → Fartlek + Small-sided Circuits."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Progressive Overload", "Gradually raising Frequency, Intensity, or Time as the body adapts so fitness improves without injury."),
                KeyTerm("FITT Principle", "Four adjustable workout variables: Frequency, Intensity, Time, and Type."),
                KeyTerm("Aerobic Zone (60–80% MaxHR)", "Target heart-rate band calculated from (220 − age) optimizing cardiovascular endurance."),
                KeyTerm("Fartlek Training", "Swedish 'speed play' blending fast sprints, hills, and steady jogging in one continuous field session.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s3_t1_q1",
                    scenario = "A 17-year-old school football midfielder plans a six-week pre-season conditioning block. Using the standard Maximum Heart Rate formula (220 − age), he wants his Wednesday continuous run to remain strictly inside the 70%–80% Aerobic Target Zone.",
                    question = "What is his estimated Maximum Heart Rate, and between which exact pulse bounds should he monitor his radial/carotid heart rate?",
                    options = listOf(
                        "Max HR 185 bpm; Target Zone 111–130 bpm",
                        "Max HR 203 bpm; Target Zone ~142–162 bpm",
                        "Max HR 220 bpm; Target Zone 154–176 bpm",
                        "Max HR 193 bpm; Target Zone 125–140 bpm"
                    ),
                    correctIndex = 1,
                    explanation = "Max HR = 220 − 17 = 203 bpm. 70% × 203 = 142.1 bpm; 80% × 203 = 162.4 bpm → ~142–162 bpm."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q2",
                    scenario = "After recovering from malaria and resting motionless at home for six weeks during school holidays, a previously sharp goalkeeper returns to pitch trials, winds up breathless during basic warm-ups, and finds his explosive dive power faded markedly.",
                    question = "Which training principle accounts for his fitness drop, and how should his FITT return avoid injury?",
                    options = listOf(
                        "Specificity; start with double 100 m maximal sprints and heavy weights on Day 1",
                        "Reversibility ('use it or lose it'); rebuild systematically using gradual Progressive Overload (~5–10% weekly increase in Frequency or Time first)",
                        "Tedium; eliminate warm-ups completely",
                        "Overtraining; skip sleep to catch up rapidly"
                    ),
                    correctIndex = 1,
                    explanation = "Cardiorespiratory and muscular gains regress during prolonged inactivity (Reversibility); gradual progressive overload restores fitness safely."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q3",
                    scenario = "Aiming to win the district 100 m sprint title in Gulu, a student spends six weeks jogging slowly for 60 minutes every morning along flat tarmac roads without ever performing block starts, 40 m maximal accelerations, or plyometric bounds.",
                    question = "Which core SPORT principle is missing from her sprint preparation program?",
                    options = listOf(
                        "Reversibility",
                        "Specificity—failing to recruit Type II fast-twitch fibers, anaerobic ATP-PC speed, and sprint acceleration mechanics",
                        "Recovery only",
                        "Cooling down"
                    ),
                    correctIndex = 1,
                    explanation = "Training slow aerobic road miles adapts Type I slow-twitch fibers rather than the fast-twitch explosive speed needed in a 100 m sprint."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q4",
                    scenario = "Coach Okello marks eight grass stations in a circle on a school pitch: push-ups, burpees, squat jumps, plank holds, shuttle runs, dips, lunges, and skipping—rotating 35 seconds work / 20 seconds recovery across two laps for 40 students simultaneously.",
                    question = "Which training method is Coach Okello applying, and why is it especially practical across Ugandan schools?",
                    options = listOf(
                        "High-altitude endurance swimming requiring heated pools",
                        "Circuit training—builds balanced muscular endurance and aerobic fitness for large classes with minimal low-cost equipment",
                        "Olympic barbell lifting requiring gym machines",
                        "Passive static stretching"
                    ),
                    correctIndex = 1,
                    explanation = "Bodyweight/cone circuit stations simultaneously train diverse muscle groups for large squads at almost zero equipment cost."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q5",
                    scenario = "Determined to break the school 800 m record, a netballer adds extra brutal track intervals seven days per week with zero rest days. By Week 4 her morning resting pulse spikes by 12 bpm, her shins ache persistently, and her 800 m time actually worsens.",
                    question = "Which vital training principle did she violate, leading to overtraining breakdown?",
                    options = listOf(
                        "Recovery & Supercompensation—neglecting rest days and sleep needed for micro-torn muscles and bones to repair stronger",
                        "Drinking water too frequently during practice",
                        "Performing RAMP dynamic mobility drills",
                        "Using Fartlek speed play once weekly"
                    ),
                    correctIndex = 0,
                    explanation = "Adaptation occurs during recovery; continuous intense load without rest triggers overtraining fatigue, elevated resting pulse, and shin splints."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q6",
                    scenario = "At a Senior 3 PE seminar, an athletics coach uses the Karvonen Heart Rate Reserve formula—Target HR = [(MaxHR − RestHR) × %Intensity] + RestHR—for an 18-year-old runner whose Resting HR is 62 bpm, aiming for 75% intensity.",
                    question = "Using MaxHR = 220 − 18 = 202 bpm, what exact Target Heart Rate does the Karvonen formula prescribe?",
                    options = listOf(
                        "132 bpm",
                        "152 bpm",
                        "167 bpm",
                        "186 bpm"
                    ),
                    correctIndex = 2,
                    explanation = "HR Reserve = 202 − 62 = 140 bpm. 75% × 140 = 105 bpm. Target HR = 105 + 62 = 167 bpm."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q7",
                    scenario = "Three weeks into an inter-house 1,500 m plan, Coach Sarah wants to apply Progressive Overload safely while keeping a school football squad engaged over varying grass hills and flat tracks rather than boring identical laps.",
                    question = "Which training method naturally eliminates Tedium for field games, and which FITT rule keeps overload injury-free?",
                    options = listOf(
                        "Double both Intensity and Time by 50% on identical flat laps daily",
                        "Use Fartlek ('speed play') mixing sprints, hills, and steady jogs, and increase ONLY ONE FITT variable gradually (~5–10% per week)",
                        "Skip aerobic work and test 1RM squats daily",
                        "Run downhill barefoot on gravel every afternoon"
                    ),
                    correctIndex = 1,
                    explanation = "Fartlek keeps field sessions varied and match-specific while progressing one FITT dimension slowly prevents overuse injuries."
                )
            )
        ),
        StudyTopic(
            id = "pe_s3_t2",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S3,
            term = 2,
            title = "Racquet & Fielding Games: Badminton, Table Tennis & Cricket/Rounders",
            competency = "Demonstrate grips, serves, and scoring rules in badminton or table tennis, and apply batting, bowling, and fielding strategies.",
            textbookSource = "NCDC Physical Education Learner's Book 3 (Ch. 3–4); BWF Badminton Rules; ITTF Table Tennis Rules; ICC Cricket Laws",
            summarySections = listOf(
                SummarySection(
                    heading = "Badminton & Table Tennis Grips, Serves & Rally Tactics",
                    overview = "Indoor net-wall games reward crisp wrist snap, deceptive placement into open court corners, and quick recovery back to base.",
                    keyPoints = listOf(
                        "Badminton (BWF Rally Scoring to 21 pts, win by 2 up to 30; best of 3 games): Handshake Forehand Grip (V-shape between thumb & index on bevel) vs Thumb Backhand Grip; Serve MUST strike shuttle below server's waist (1.15 m rule) into diagonal service box!",
                        "Badminton Shots & Base: High Deep Clear (pushes opponent to back tramlines), Net Drop Shot (forces opponent forward off balance), Overhead Smash (steep downward attack); ALWAYS recover to central T-base immediately!",
                        "Table Tennis (ITTF Scoring to 11 pts, win by 2): Shakehand vs Penhold grip; Serve requires tossing ball vertically ≥16 cm from open flat palm behind end line, bouncing once on server side then receiver side; alternate serve every 2 points (1 point each from 10–10 deuce!).",
                        "Spin mastery: brushing upward creates Topspin (dips fast onto table); slicing under creates Backspin (floats low)."
                    ),
                    ugandaContext = "Ugandan stars Edwin Ekiring, Brian Kasirye, and Husina Kobugabe show how school indoor halls in Kampala, Entebbe, and Mbale breed international talent.",
                    workedExample = "Badminton Singles Serve & Score Placement Check:\n• Server's current score = 8 (EVEN) → Must serve from RIGHT service court diagonally to opponent's RIGHT service box.\n• Server's current score = 9 (ODD) → Must serve from LEFT service court diagonally.\n• Fault Check: Shuttle struck above 1.15 m or racket touching net during rally → Opponent scores point + service!"
                ),
                SummarySection(
                    heading = "Cricket / Rounders Batting, Bowling & Fielding Tactics",
                    overview = "Striking-and-fielding sports hinge on soft hands, straight-arm bowling accuracy, decisive calling between wickets, and tight team backing-up.",
                    keyPoints = listOf(
                        "Cricket Batting & Calling: side-on balanced stance, watch ball right off bowler's hand; strikers call loudly ('YES!', 'NO!', 'WAIT!')—the striker usually calls balls hit in front of square, non-striker calls balls hit behind square.",
                        "Legal Bowling vs No-Ball: elbow may NOT straighten >15° during delivery (no chucking!), and some part of front foot must land behind the popping crease; wide balls give extra run + re-bowl.",
                        "Fielding Excellence: attack ground balls with 'long barrier' (kneel sideways on one knee with heel touching opposite knee so ball cannot pass), throw accurately over stumps, and ALWAYS station a back-up fielder behind target stumps!",
                        "Rounders Basics: 4 posts; batter stays outside posts while rounding, scores 1 rounder hitting ball & reaching Post 4 in one run (½ rounder at Post 2 or on 2 consecutive no-balls)."
                    ),
                    ugandaContext = "Uganda's Cricket Cranes reaching the ICC Men's T20 World Cup sparked surge in school cricket hubs across Jinja, Lugogo, Soroti, and Nyakasura.",
                    workedExample = "Cricket Long-Barrier Fielding & Run-Out Prevention:\n• Why Long Barrier: Cupping hands alone lets fast ground balls slip under heels on bumpy Ugandan outfields; dropping knee behind hands forms a solid wall.\n• Calling Rule: Runner seeing the ball clearly calls decisively 'YES!' or 'NO!' early so both batters never end up stranded at one crease."
                )
            ),
            keyTerms = listOf(
                KeyTerm("BWF Diagonal Service Rule", "In badminton, serve from Right court on even scores (0, 2, 4...) and Left court on odd scores (1, 3, 5...)."),
                KeyTerm("ITTF 16 cm Toss & 2-Point Serve", "Table tennis serve requires tossing ball 16+ cm from flat palm; players switch server every 2 points (1 each at 10–10)."),
                KeyTerm("Long Barrier", "Safe cricket fielding technique turning sideways onto one knee to block fast ground balls cleanly."),
                KeyTerm("Backing Up", "Second fielder moving behind wickets to stop wild throws and prevent extra overthrow runs.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s3_t2_q1",
                    scenario = "During a competitive school Badminton singles match in Entebbe, the server leads 11–8. Confused after a long rally, he steps into the RIGHT service court and strikes a fast high overhead-height serve with his racket head level with his chest.",
                    question = "Which TWO BWF singles service faults must the umpire call immediately?",
                    options = listOf(
                        "Using a feather shuttle and serving diagonally",
                        "Serving from the wrong court (11 is ODD → must serve from LEFT court) AND striking the shuttle above the legal 1.15 m waist height limit",
                        "Recovering toward center court too rapidly",
                        "Playing best-of-three games to 21 points"
                    ),
                    correctIndex = 1,
                    explanation = "Odd scores (11) always serve from the Left court diagonally, and under BWF rules the whole shuttle must be hit below 1.15 m."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q2",
                    scenario = "In a tense Table Tennis district final locked at 10–10 deuce, Player A insists she is entitled to serve two consecutive points as earlier in the game, while Player B catches the ball inside his cupped fingers and strikes it directly out of his palm without tossing it.",
                    question = "Which two ITTF rules must the table umpire enforce before continuing?",
                    options = listOf(
                        "Play first to 15 points and allow palm strikes",
                        "From 10–10 deuce onward, service alternates EVERY 1 point until a 2-point lead; AND every legal serve requires an open-palm vertical toss of ≥16 cm",
                        "Switch sides after every single rally",
                        "Award two points per topspin loop"
                    ),
                    correctIndex = 1,
                    explanation = "ITTF rules switch to single-point service rotation at 10–10 deuce and strictly mandate an unhidden ≥16 cm open-palm toss."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q3",
                    scenario = "During a cricket match on a rough grass outfield in Soroti, an opposing batsman lashes a fierce ground drive toward deep mid-wicket. The boundary fielder bends straight down from the waist with feet apart—allowing the bouncing ball to shoot cleanly between his ankles to the rope for four runs.",
                    question = "Which specialized fielding barrier technique prevents ground balls slipping through on uneven surfaces?",
                    options = listOf(
                        "Turning sideways and kicking the ball toward the wicketkeeper",
                        "Dropping into the Long Barrier—kneeling one knee onto the turf touching the opposite heel to form a solid wall behind cupped hands",
                        "Closing fingers upward at eye level",
                        "Jogging backward while waiting for the ball to slow"
                    ),
                    correctIndex = 1,
                    explanation = "The Long Barrier seals the turf between shin and boot behind soft hands so fast skips never slip underneath."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q4",
                    scenario = "In a fast Badminton rally, Sarah hits a sharp tight net drop shot that forces her rival to sprint forward, then remains standing just a metre from the net admiring her shot—leaving the entire rear court wide open for an effortless deep clear winner over her head.",
                    question = "Which fundamental badminton footwork habit did Sarah fail to execute after her drop shot?",
                    options = listOf(
                        "Switching to a penhold grip",
                        "Recovering explosively back toward the central court T-base ready position to defend all four corners equally",
                        "Serving from behind the back tramline",
                        "Tapping the net cord with her racket"
                    ),
                    correctIndex = 1,
                    explanation = "Prompt recovery to central court base after every stroke keeps equal reach to both rear clears and front drops."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q5",
                    scenario = "During a school cricket over in Lugogo, the striker drives the ball straight toward mid-off. Seeing the fielder stoop slowly, the non-striker races halfway down the pitch silently without calling, while the striker stays anchored inside his crease watching—leading to a disastrous double-up run-out.",
                    question = "Which batting communication rule avoids mid-pitch hesitation and needless run-outs?",
                    options = listOf(
                        "Ban running between wickets whenever fielders stand inside the circle",
                        "Establish early decisive verbal calls ('YES!' / 'NO!' / 'WAIT!') initiated by whichever batter sees the ball clearly in front of the crease",
                        "Both batters sprint blindly without glancing at the ball",
                        "Leave the bat outside the crease to run lighter"
                    ),
                    correctIndex = 1,
                    explanation = "Loud, immediate 'YES/NO/WAIT' calls led by the batter facing the ball eliminate hesitation and collisions."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q6",
                    scenario = "A school table-tennis player constantly sends aggressive forehand attacks sailing 30 cm long off the back edge of the opponent's table whenever returning heavy topspin loops, even though he uses his full arm swing.",
                    question = "Adjusting racket blade angle and stroke direction, how should his coach fix balls flying long?",
                    options = listOf(
                        "Open the racket face flat skyward and scoop from underneath",
                        "Close (tilt forward) the racket face slightly and brush upward over the top of the ball to impart downward-dipping topspin",
                        "Step three metres closer and hit flat with a stiff vertical bat",
                        "Switch to serving twice per point at deuce"
                    ),
                    correctIndex = 1,
                    explanation = "Closing the blade slightly and brushing upward imparts topspin (Magnus effect), pulling the fast ball cleanly down onto the far half."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q7",
                    scenario = "During a fast-paced Rounders inter-house game, a batter connects solidly and sprints around Post 1, Post 2, and Post 3 cleanly without stopping, yet gets caught stepping inside Post 3's marker pole and fails to touch Post 4 before the backstop fields the ball onto Post 4.",
                    question = "Under Rounders rules, how many rounders can be awarded, and what path rule did she violate around Post 3?",
                    options = listOf(
                        "1 full rounder because she reached Post 3 quickly",
                        "Zero/forfeited run or out—batters must run OUTSIDE all post markers and touch Post 4 cleanly before it is stumped to score 1 rounder",
                        "Double rounders for speed",
                        "½ rounder automatically even after stepping inside Post 3"
                    ),
                    correctIndex = 1,
                    explanation = "Rounders requires staying outside posts during rounding and safely reaching Post 4 in one run for 1 rounder (Post 2 for ½ rounder) without obstruction/inside cuts."
                )
            )
        ),
        StudyTopic(
            id = "pe_s3_t3",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S3,
            term = 3,
            title = "Officiating, Tournament Organization & Sports Leadership",
            competency = "Officiate school matches impartially, organize knockout vs round-robin draws, and demonstrate inclusive sports leadership.",
            textbookSource = "NCDC Physical Education Learner's Book 3 (Ch. 5–6); USSSA Competition Guidelines; Inclusive PE & Paralympic Guides",
            summarySections = listOf(
                SummarySection(
                    heading = "Tournament Draws: Knockout (N−1) vs Round-Robin N(N−1)/2",
                    overview = "Organizing USSSA or inter-house competitions requires matching fixture format to available fields, days, and fairness goals—including calculating Byes when teams aren't a power of 2.",
                    keyPoints = listOf(
                        "Single Knockout (Elimination): Total matches = N − 1 (e.g., 12 teams → 11 matches). Fast when time/pitches are tight! If N is not 2, 4, 8, 16, 32, grant first-round BYES = (Next higher power of 2) − N (e.g., for 6 teams: 8 − 6 = 2 Byes in Round 1 so 4 remaining reach semifinals cleanly!).",
                        "Round-Robin (Single League): every team plays every other team once → Total matches = N(N − 1) ÷ 2 (e.g., 5 teams = 5×4÷2 = 10 matches; 8 teams = 28 matches). Fairest champion ranking (Win=3, Draw=1, Loss=0, tie-break Goal Difference), though takes longer.",
                        "Mixed Group + Knockout (used in USSSA Nationals & AFCON): divides 16 teams into 4 groups of 4 (Round-Robin) → top 2 per group advance to Quarterfinal Knockout!",
                        "Tournament logistics checklist: pitch markings, spare balls, corner flags, scorecards, whistle/cards, timekeeper, water station, and standby First Aid."
                    ),
                    ugandaContext = "USSSA District & National games combine 4-team round-robin pools with knockout quarterfinals so traveling schools play at least 3 guaranteed matches.",
                    workedExample = "Knockout Byes & Round-Robin Fixture Calculations:\n• School has 6 netball houses for Knockout Cup:\n  – Matches needed = 6 − 1 = 5 matches.\n  – Next power of 2 above 6 is 8 → Round 1 Byes = 8 − 6 = 2 houses rest to Semifinals; 4 houses play 2 Quarterfinals.\n• School switches to 6-House Round-Robin League:\n  – Matches = 6 × (6 − 1) ÷ 2 = 15 matches."
                ),
                SummarySection(
                    heading = "Impartial Officiating & Inclusive Adaptive Sports",
                    overview = "Great school sports captains referee courageously without house bias and adapt equipment/rules so learners with physical, hearing, or visual impairments thrive.",
                    keyPoints = listOf(
                        "Impartial Officiating Pillars: know rulebook cold, stay close to play (diagonal positioning in football!), deliver sharp audible whistle blasts + clear FIFA/Netball hand signals, dress distinctly from both teams, and handle protests calmly via team captains.",
                        "Inclusive Adaptation (STEP Framework — Space, Task, Equipment, People): Sitting Volleyball (lower net, seated contact for mobility impairment), Goalball (bell-filled ball + blindfolds/tactile tape for visual impairment), Deaf Athletics/Football (bright visual flag signals alongside whistle!).",
                        "Zero tolerance for age-cheating ('mercenaries') or spectator pitch invasions—modeling true USSSA fair play."
                    ),
                    ugandaContext = "Ugandan Para-athletes and inclusive school teams showcase extraordinary skill when coaches apply simple STEP adaptations.",
                    workedExample = "Using STEP to Adapt School Volleyball for All Learners:\n• S (Space): Slightly narrower court.\n• T (Task): Allow 1 bounce before dig for beginners.\n• E (Equipment): Lighter beach-style or brightly colored ball / lower net for sitting volleyball.\n• P (People): Mixed-ability balanced teams."
                )
            ),
            keyTerms = listOf(
                KeyTerm("Knockout Formula (N − 1)", "Total matches in single elimination, pairing with Byes = (Next Power of 2 − N) when team count isn't 4, 8, or 16."),
                KeyTerm("Round-Robin Formula", "Total matches N(N − 1)/2 in a single league where every team faces every rival."),
                KeyTerm("STEP Adaptation Model", "Modifying Space, Task, Equipment, or People so learners with disabilities participate safely."),
                KeyTerm("Bye (Tournament)", "First-round pass advancing top seeded or drawn teams directly to Round 2 so brackets align cleanly.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s3_t3_q1",
                    scenario = "Your school Sports Committee in Mbale invites 10 house/stream football teams for an inter-house tournament, but has only one standard pitch and four hours of afternoon daylight, so organizers adopt a Straight Knockout Cup format.",
                    question = "How many total matches will produce the champion, and how many teams must receive a Round-1 Bye so the bracket narrows cleanly into Quarterfinals?",
                    options = listOf(
                        "45 total matches; 2 Round-1 Byes",
                        "9 total matches (N − 1); 6 Round-1 Byes (next power of 2 is 16 → 16 − 10 = 6 teams advance directly while 4 play 2 prelim games)",
                        "10 total matches; 4 Round-1 Byes",
                        "16 total matches; 0 Round-1 Byes"
                    ),
                    correctIndex = 1,
                    explanation = "Single knockout needs N − 1 = 9 matches. Next higher power of 2 is 16, giving 16 − 10 = 6 Byes so 2 Round-1 winners join 6 seeded teams in the Quarterfinals."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q2",
                    scenario = "Eight secondary schools from across Busoga arrive in Jinja for a four-day USSSA zonal basketball festival. Organizers want every visiting school guaranteed a match against every other rival before crowning the most consistent points champion in a single Round-Robin league.",
                    question = "How many total matches must the fixtures committee schedule across the four days?",
                    options = listOf("7 matches", "16 matches", "28 matches", "56 matches"),
                    correctIndex = 2,
                    explanation = "Single Round-Robin matches = N(N − 1) ÷ 2 = 8 × 7 ÷ 2 = 28 matches."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q3",
                    scenario = "During an emotional inter-house football semi-final in Wakiso, a Senior 3 student referee hesitates to blow a clear intentional handball inside his own house's penalty box. Sensing favoritism, partisan spectators rush across the touchline shouting threats and halting play.",
                    question = "Which TWO core tournament governance failures triggered this breakdown?",
                    options = listOf(
                        "Insufficient plyometric overload and poor static balance",
                        "Biased house-loyal officiating instead of strict impartiality, plus absent perimeter crowd control barriers",
                        "Scheduling a Round-Robin league instead of a Knockout Cup",
                        "Measuring long-jump marks from the nearest sand break"
                    ),
                    correctIndex = 1,
                    explanation = "Credible tournaments demand zero-bias neutral officiating (often using neutral house/school officials) and clear spectator touchline separation."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q4",
                    scenario = "A Senior 3 PE class includes Musa, who has profound hearing loss and misses referee whistles during five-a-side football, alongside Grace, a keen sportswoman using a wheelchair who excels at upper-body coordination and court tactics.",
                    question = "Applying the STEP inclusion framework (Space, Task, Equipment, People), how should the PE captain adapt sessions genuinely?",
                    options = listOf(
                        "Assign both Musa and Grace permanently to keep written attendance rolls on the sidelines",
                        "Pair bright raised flags with the referee's whistle for Musa (Equipment/Task), and organize lowered-net Sitting Volleyball so Grace competes on equal terms (Space/Task)",
                        "Ban whistles across all school sports",
                        "Eliminate net height and court boundaries altogether"
                    ),
                    correctIndex = 1,
                    explanation = "STEP adaptations modify Equipment/visual cues and Sitting Volleyball rules so learners with sensory or mobility impairments play actively."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q5",
                    scenario = "At the end of group play in a Soroti school netball gala, two schools tie on 7 points. Captains discover the tournament booklet never specified whether Goal Difference, Goals Scored, or Head-to-Head settles ties, sparking a bitter standoff that delays the final past dusk.",
                    question = "What pre-competition administrative control prevents tie-breaker disputes?",
                    options = listOf(
                        "Decide winners verbally by host captain preference after group play",
                        "Publish and brief written Tournament Regulations beforehand detailing points (3/1/0), tie-breaker hierarchy, walkover time limits, and protest procedure",
                        "Replay the entire group stage from zero",
                        "Flip an unannounced coin in private"
                    ),
                    correctIndex = 1,
                    explanation = "Pre-circulated written rules establish transparent tie-break criteria (goal difference, head-to-head, etc.) before kickoff."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q6",
                    scenario = "Sixteen district football teams qualify for a 3-day USSSA championship in Mbarara. Organizers want every visiting school guaranteed at least three pool games before advancing to dramatic elimination playoffs, while capping total fixtures reasonably.",
                    question = "How does the mixed Group + Knockout format structure those 16 teams, and how many total matches are played?",
                    options = listOf(
                        "16-team full Round-Robin (120 matches)",
                        "4 groups of 4 Round-Robin (6 matches × 4 = 24 group matches), then top 2 per group advance to 8-team Knockout Quarterfinals/Semis/Final (+7 = 31 matches)",
                        "Single elimination only (15 matches, half go home after Game 1)",
                        "2 groups of 8 Round-Robin (56 matches)"
                    ),
                    correctIndex = 1,
                    explanation = "Four groups of 4 guarantee 3 matches each (24 total), and an 8-team knockout adds 7 matches (31 total)—balancing fairness and schedule limits."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q7",
                    scenario = "Acting as sole centre referee in a fast Senior 3 football match without assistant linesmen, Joseph stands stationary near the centre circle throughout both halves, repeatedly guessing offsides and missing pushes inside both penalty boxes.",
                    question = "Which officiating positioning technique corrects Joseph's poor angle of view immediately?",
                    options = listOf(
                        "Stand permanently behind one goalpost",
                        "Use the dynamic Diagonal System of Control—keeping play between himself and key lines while moving close enough to judge fouls and angles clearly",
                        "Sit on the substitutes' bench blowing by ear",
                        "Follow strictly behind the goalkeeper"
                    ),
                    correctIndex = 1,
                    explanation = "Moving diagonally near active play gives officials clear sightlines on challenges, handballs, and goal-line incidents."
                )
            )
        ),
        // SENIOR 4
        StudyTopic(
            id = "pe_s4_t1",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S4,
            term = 1,
            title = "Biomechanics, Levers & Tactical Game Analysis",
            competency = "Apply lever systems, center of mass, and projectile angles to analyze and improve athletic performance.",
            textbookSource = "NCDC Physical Education Learner's Book 4 (Ch. 1–2); Bartlett Sports Biomechanics; Honeybourne Lever & Projectile Notes",
            summarySections = listOf(
                SummarySection(
                    heading = "Human Lever Systems (1st, 2nd & 3rd Class) in Sport",
                    overview = "Bones act as rigid lever bars, joints act as Fulcrums (F), muscles exert Effort (E), and body weight or sports equipment acts as Load (L)—governed by mechanical advantage vs speed.",
                    keyPoints = listOf(
                        "Mnemonic '1–2–3 = F–L–E' identifies what sits IN THE MIDDLE: 1st Class = Fulcrum in middle (E–F–L); 2nd Class = Load in middle (F–L–E); 3rd Class = Effort in middle (F–E–L).",
                        "1st Class Lever (E–F–L): Head nodding on atlas vertebra (neck muscles E — atlas F — head L); Triceps extending elbow when throwing/netball shooting (triceps olecranon E — elbow F — forearm/ball L).",
                        "2nd Class Lever (F–L–E): Calf raise / ankle plantarflexion jumping or sprinting push-off (toes/ball of foot F — entire body weight down tibia L — Achilles/gastrocnemius pulling heel E) → Effort arm > Load arm → High Mechanical Advantage lifting heavy body weight!",
                        "3rd Class Lever (F–E–L — MOST common in limbs!): Biceps flexing elbow, Quadriceps kicking football (knee F — tibial attachment E — lower leg/ball L) → Load arm > Effort arm (MA < 1), trading force for HUGE release SPEED and wide arc!"
                    ),
                    ugandaContext = "Coaching full shoulder extension in javelin or hip-follow-through in football lengthens the 3rd-class lever arc to boost release velocity.",
                    workedExample = "Lever Identification & Mechanical Advantage Check:\n• Action: Basketball player rises onto toes to leap for a rebound.\n• Components: Pivot = Ball of toes (F); Weight down ankle = Load (L); Calf pulling heel = Effort (E).\n• Middle element = L → 2nd Class Lever (high Mechanical Advantage lifts body weight forcefully!)."
                ),
                SummarySection(
                    heading = "Stability, Projectile Release & Tactical Formations",
                    overview = "Mastering Centre of Mass (CoM), optimal projectile launch angles, and game formations separates skilled tactical teams from undisciplined squads.",
                    keyPoints = listOf(
                        "Mechanical Stability Rules: (1) Lower Centre of Mass (bend knees/hips); (2) Widen Base of Support (feet shoulder-width+); (3) Keep Line of Gravity inside Base of Support; (4) Increase body mass (rugby scrum/wrestling defense).",
                        "Projectile Motion (Shot Put, Javelin, Football Pass): Range depends on Release Speed (dominant factor!), Release Angle (~45° when takeoff & landing are same height; ~40–42° in shot put because shoulder release height is ~1.8 m above ground!), and Release Height.",
                        "Newton's Laws in Sport: 1st Law Inertia (heavy rugby prop resists tackles); 2nd Law F = ma (greater push force accelerates shot faster); 3rd Law Action–Reaction (pushing backward/downward against starting blocks propels sprinter forward/upward!).",
                        "Tactical Game Analysis: Football 4-4-2 (balanced wing play) vs 4-3-3 (high press & wing attack) vs 3-5-2 (midfield control); Half-time stat tracking (shot conversion, turnover zones)."
                    ),
                    ugandaContext = "Ugandan netballers and rugby players use low bent-knee stances to stay balanced under tough defensive contact.",
                    workedExample = "Why Shot Put Optimal Release Angle Is ~41° Instead of 45°:\n• A discus/shot leaves the athlete's hand ~1.8–2.0 m ABOVE landing ground.\n• Because release height > landing height, a slightly flatter ~40–42° angle converts more force into forward horizontal flight without wasting extra height."
                )
            ),
            keyTerms = listOf(
                KeyTerm("1–2–3 = F–L–E Mnemonic", "Identifies middle component: 1st Class = Fulcrum, 2nd Class = Load (high force advantage), 3rd Class = Effort (high speed)."),
                KeyTerm("Third-Class Lever", "Human limb lever (F–E–L) such as kicking or biceps curl prioritizing rapid distal velocity and wide range of motion."),
                KeyTerm("Centre of Mass & Base", "Lowering the Centre of Mass inside a wider foot stance maximizes balance against defensive tackles."),
                KeyTerm("Newton's 3rd Law (Action–Reaction)", "Driving feet forcefully backward against track blocks produces equal forward thrust out of the start.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s4_t1_q1",
                    scenario = "During a Senior 4 sports biomechanics practical in Kampala, a basketball centre drives powerfully onto the balls of her toes to leap for a rebound, while a teammate beside her curls a 6 kg dumbbell upward toward his shoulder by contracting his biceps across the elbow joint.",
                    question = "Using the '1–2–3 = F–L–E' rule, which lever classes govern the basketballer's ankle push-off and the dumbbell biceps curl respectively?",
                    options = listOf(
                        "Ankle = 3rd Class (Effort in middle); Elbow curl = 1st Class (Fulcrum in middle)",
                        "Ankle = 2nd Class (Load down ankle sits between toe Fulcrum and calf Effort: F–L–E); Elbow curl = 3rd Class (biceps Effort pulls between elbow Fulcrum and hand Load: F–E–L)",
                        "Both movements operate as 1st Class levers",
                        "Ankle = 1st Class; Elbow curl = 2nd Class"
                    ),
                    correctIndex = 1,
                    explanation = "Standing onto toes places total body weight (Load) in the middle (2nd Class, high mechanical advantage), whereas a biceps curl places Effort in the middle (3rd Class, high speed/range)."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q2",
                    scenario = "A tall Senior 4 rugby winger waits to absorb a hard oncoming tackle in Entebbe while standing straight-legged with his knees locked and both boots pressed tight together—and is immediately knocked flat backward.",
                    question = "Which combination of biomechanical principles will dramatically increase his stability before contact?",
                    options = listOf(
                        "Rise onto tiptoes and tilt torso slightly backward",
                        "Flex knees/hips to lower his Centre of Mass and widen his foot stance so his Line of Gravity stays centered inside a broad Base of Support",
                        "Cross one foot behind the other while lifting the ball above his helmet",
                        "Keep feet narrow so he can spin faster when hit"
                    ),
                    correctIndex = 1,
                    explanation = "Lowering the Centre of Mass inside a widened Base of Support increases torque resistance against external tackles."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q3",
                    scenario = "A school shot-putter releases the 5 kg metal shot forcefully from 1.9 m shoulder height, yet launches almost vertically at ~72° so the shot climbs steeply and lands barely 6.2 m past the stop board.",
                    question = "Ignoring heavy air drag, what approximate release angle should her coach drill to maximize horizontal projectile range?",
                    options = listOf(
                        "12°–15° nearly parallel to the grass",
                        "40°–42° (slightly below 45° because release height from the shoulder lies above landing ground level)",
                        "70°–75° to prolong flight duration",
                        "85°–90° vertical thrust"
                    ),
                    correctIndex = 1,
                    explanation = "Because shot put leaves shoulder height (~1.9 m) above landing level, ~40°–42° converts maximum impulse into horizontal distance."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q4",
                    scenario = "Before a wet morning 100 m heat on clay-murram lanes in Mbale, a sprinter wears worn smooth-soled trainers instead of spikes; when the whistle sounds, his rear foot skids backward on the blocks and he trails the field badly by 15 metres.",
                    question = "Which of Newton's Laws explains how slipping backward ruined his block clearance acceleration?",
                    options = listOf(
                        "Newton's First Law—he lacked resting inertia",
                        "Newton's Third Law (Action–Reaction)—without firm grip to drive forcefully backward against the blocks, the blocks cannot return equal forward reaction thrust",
                        "Newton's Law of Cooling",
                        "Second-Class Lever torque reduction"
                    ),
                    correctIndex = 1,
                    explanation = "Block acceleration relies on Action–Reaction: pushing firmly backward against fixed blocks generates equal forward thrust."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q5",
                    scenario = "Leading 1–0 at half-time of a district semi-final, Team X sees their two central midfielders overrun in a 4-4-2 formation because opponents use three central midfielders plus two inverted wingers (five players crowding midfield) and maintain 70% possession.",
                    question = "Which half-time tactical restructuring stabilizes Team X's midfield control while protecting their 1–0 lead?",
                    options = listOf(
                        "Pull the goalkeeper onto the halfway line permanently",
                        "Switch from 4-4-2 to a compact 4-5-1 or 3-5-2 shape, adding a fifth midfielder to close central passing triangles and absorb counter-attacks",
                        "Order all defenders never to clear past the penalty spot",
                        "Instruct strikers to drop behind the goal line"
                    ),
                    correctIndex = 1,
                    explanation = "Matching central midfield numbers via 4-5-1 or 3-5-2 neutralizes numerical overload while shielding tired defenders."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q6",
                    scenario = "Two S4 football strikers kick stationary dead balls with identical leg muscle tension, yet Striker A strikes the ball with a short cramped knee flick while Striker B swings from an extended hip backswing with long lever follow-through—sending Striker B's shot far faster into the top corner.",
                    question = "Why does extending a 3rd-Class limb lever (F–E–L) during the swing generate greater foot velocity at ball contact?",
                    options = listOf(
                        "Third-class levers reduce load distance to zero",
                        "Even though 3rd-class levers operate at Mechanical Advantage < 1, they amplify angular-to-linear speed at the distant foot across a wide range of motion",
                        "Long swings switch the hip into a 2nd-class fulcrum",
                        "Extended knees eliminate Newton's Second Law"
                    ),
                    correctIndex = 1,
                    explanation = "Third-class limb levers trade raw force advantage for large distal velocity (v = ωr), accelerating the foot rapidly through impact."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q7",
                    scenario = "During a school netball shooting clinic, a Goal Shooter extends her elbow overhead by contracting her triceps muscle attached at the olecranon tip behind the elbow joint while holding a 450 g netball in her hand.",
                    question = "Identify the Fulcrum, Effort, and Load of that elbow extension and state which lever class acts when releasing the ball.",
                    options = listOf(
                        "2nd Class lever because the ball rests near the wrist",
                        "1st Class lever (E–F–L): triceps pulls Effort behind the elbow Fulcrum to propel the hand/ball Load forward/upward",
                        "3rd Class lever because triceps sits inside the palm",
                        "No lever acts above shoulder height"
                    ),
                    correctIndex = 1,
                    explanation = "Triceps elbow extension places the joint Fulcrum between olecranon Effort and forearm/ball Load, making it a classic 1st-Class lever."
                )
            )
        ),
        StudyTopic(
            id = "pe_s4_t2",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S4,
            term = 2,
            title = "Sports Psychology, Stress Management & Lifelong Wellness",
            competency = "Apply goal setting, imagery, arousal control, and active lifestyle habits to manage performance anxiety and prevent non-communicable diseases.",
            textbookSource = "NCDC Physical Education Learner's Book 4 (Ch. 3–4); Weinberg & Gould Sport Psychology; Uganda Ministry of Health NCD Prevention",
            summarySections = listOf(
                SummarySection(
                    heading = "Inverted-U Arousal Law, Imagery & Match Composure",
                    overview = "Peak athletic performance demands managing emotional nerves—avoiding both sleepy under-arousal and panic-driven choking under final-match pressure.",
                    keyPoints = listOf(
                        "Yerkes-Dodson Inverted-U Theory: too little arousal = sluggish reaction; optimal moderate zone = peak focus ('in the Zone'); excessive arousal/cognitive anxiety = narrowed tunnel vision, tight jerky muscles, missed penalties!",
                        "Task-Specific Optimal Arousal: fine precision tasks (netball free shots, archery, table tennis serve) need LOWER calm arousal; gross strength/power tasks (shot put, rugby tackle) tolerate HIGHER intense arousal.",
                        "4 Mental Composure Tools: (1) Box/Diaphragmatic Breathing (4 s inhale – 4 s hold – 4 s exhale); (2) Mental Imagery / Visualization (vividly rehearsing smooth technique in all senses); (3) Positive Instructional Self-Talk ('Eye on ring, soft follow-through' instead of 'Don't miss!'); (4) Consistent Pre-Performance Routine.",
                        "Motivation & Aggression Control: Intrinsic love of mastery outlasts extrinsic trophies; channel Assertive lawful effort rather than Hostile/Illegal fouls!"
                    ),
                    ugandaContext = "During tense USSSA penalty shootouts or Namboole netball finals, steady breathing and target focus separate composed finishers from panicked shooters.",
                    workedExample = "Penalty-Kick Pre-Performance Routine (30 Seconds):\n1. Place ball firmly on spot without rushing.\n2. Take 2 slow diaphragmatic belly breaths (lowers racing heart & muscle tension).\n3. Visualize ball cleanly hitting chosen corner net (Mental Imagery).\n4. Repeat cue word ('Commit, follow through!') → Strike decisively."
                ),
                SummarySection(
                    heading = "WHO Active Living & Preventing Non-Communicable Diseases (NCDs)",
                    overview = "After Senior 4, sedentary office or study lifestyles escalate obesity, hypertension, and type 2 diabetes across Ugandan towns—making daily physical movement lifelong medicine.",
                    keyPoints = listOf(
                        "WHO Physical Activity Guidelines: Adolescents (5–17 yrs) need ≥60 min daily moderate-to-vigorous activity + bone/muscle strengthening 3×/week; Adults (18–64 yrs) need 150–300 min/week moderate aerobic activity.",
                        "NCD Protection: brisk walking, cycling, football, dancing, and digging lower resting blood pressure, improve insulin sensitivity (preventing Type 2 Diabetes), strengthen HDL 'good' cholesterol, build bone density (preventing osteoporosis), and release endorphins combating anxiety/depression.",
                        "Balanced Wellness Lifestyle: break sitting every 60 min, limit ultra-processed salty/sugary fast foods, sleep 7–9 hours nightly, and avoid tobacco/alcohol.",
                        "Community Wellness Clubs: neighborhood weekend jogging, aerobics, and car-free walking days keep graduates active for life."
                    ),
                    ugandaContext = "Sunday Kampala/Entebbe jogging clubs and Ministry of Health 'Know Your Numbers' fitness drives combat rising urban hypertension in Uganda.",
                    workedExample = "Converting Desk-Bound Habits into Lifelong Wellness:\n• Problem: Post-S4 student sits 10 hrs/day coding/studying, snacking on sodas and deep-fried chips.\n• Action Plan: Walk 30 min briskly morning & evening (60 min/day) + play weekend football + swap soda for water & fruit → Meets WHO guideline & slashes future NCD risk!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("Inverted-U Theory", "Law showing athletic performance rises with alertness to an optimal moderate peak before crashing under severe anxiety."),
                KeyTerm("Mental Imagery", "Multi-sensory mental rehearsal of executing a skill cleanly before performing it physically."),
                KeyTerm("Assertive vs Hostile Play", "Assertive play uses legal forceful effort; hostile aggression intentionally aims to injure or break rules."),
                KeyTerm("NCDs (Lifestyle Diseases)", "Non-communicable diseases (hypertension, type 2 diabetes, heart disease) prevented largely by active living and diet.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s4_t2_q1",
                    scenario = "With eight seconds left in a tied USSSA national netball semi-final in Kampala, the Goal Shooter steps up for a crucial close-range shot. Deafened by whistling spectators, she starts panting rapidly in her upper chest, grips the ball rigidly, and whispers, 'If I miss now, the whole school will blame me!'—sending the shot violently off the rim.",
                    question = "Using Yerkes-Dodson Inverted-U Theory, explain what disrupted her accuracy and which composure toolkit restores precision.",
                    options = listOf(
                        "Under-arousal caused sleepiness; she needed high-caffeine energy drinks beforehand",
                        "Severe over-arousal (somatic muscle tension + negative cognitive anxiety) narrowed attention and broke fine coordination; apply diaphragmatic box breathing, positive instructional self-talk, and mental imagery",
                        "Excessive intrinsic motivation lowered shot force",
                        "High stroke volume caused arm fatigue"
                    ),
                    correctIndex = 1,
                    explanation = "Precision shooting drops sharply beyond optimal moderate arousal; slow breathing, mental rehearsal, and process-focused cues calm over-arousal."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q2",
                    scenario = "At a dual sports psychology workshop, coaches examine two athletes preparing backstage: Athlete A is a national Table Tennis server relying on subtle wrist-spin deception, whereas Athlete B is a heavyweight Rugby prop preparing to lock into a first-minute scrum.",
                    question = "How does the optimal Inverted-U arousal peak differ between Athlete A and Athlete B?",
                    options = listOf(
                        "Both athletes achieve peak performance only when pushed to maximum adrenaline",
                        "Table Tennis (complex fine-motor precision) peaks at LOWER calm arousal, whereas a Rugby scrum (gross muscular force) peaks at HIGHER vigorous arousal",
                        "Table Tennis requires fierce hostility while Rugby demands sleepy relaxation",
                        "Optimal arousal depends solely on age, never on task complexity"
                    ),
                    correctIndex = 1,
                    explanation = "Tasks demanding fine hand-eye control deteriorate at high tension, while gross strength/contact tasks utilize higher energetic arousal effectively."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q3",
                    scenario = "During an intense Wakiso football derby, a centre-back executes a hard, well-timed shoulder-to-shoulder shield to win possession cleanly within FIFA laws (Action X). Two minutes later, frustrated after losing the ball, an opposing winger deliberately kicks the centre-back's calves from behind far away from play (Action Y).",
                    question = "How do sports psychologists classify Action X and Action Y respectively?",
                    options = listOf(
                        "Both actions exemplify unethical hostile aggression",
                        "Action X is lawful Assertive play channelled into legal skill; Action Y is unlawful Hostile aggression intended to injure outside game rules",
                        "Action X is passive yielding; Action Y is intrinsic motivation",
                        "Both are tactical fouls rewarded by coaches"
                    ),
                    correctIndex = 1,
                    explanation = "Assertive effort exerts high legal force toward winning fairly; hostile aggression acts angrily to harm opponents outside the rules."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q4",
                    scenario = "Five years after leaving Senior 4, two former classmates work desk jobs in Kampala: James cycles 25 minutes each way to work and joins evening community basketball twice weekly, whereas Peter takes boda-bodas everywhere, sits eleven hours daily at screens, and snacks regularly on sweet sodas and deep-fried chips.",
                    question = "Which cluster of health conditions does James's adherence to WHO activity guidelines substantially lower compared with Peter's sedentary pattern?",
                    options = listOf(
                        "Vector-borne malaria parasite transmission",
                        "Non-communicable lifestyle diseases (NCDs)—specifically hypertension, type 2 diabetes, obesity, osteoporosis, and coronary heart disease",
                        "Acute viral influenza outbreaks",
                        "Inherited sickle-cell trait"
                    ),
                    correctIndex = 1,
                    explanation = "Consistent aerobic and resistance activity strengthens vessels, improves insulin sensitivity, maintains bone density, and lowers NCD risk."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q5",
                    scenario = "A talented regional 800 m runner trains faithfully only whenever sponsors promise UGX 50,000 weekend cash prizes. When a local tournament switches to small certificates without cash allowances during school holidays, he immediately stops jogging and skips warm-ups.",
                    question = "Which motivational imbalance explains his sudden abandonment of training?",
                    options = listOf(
                        "Excessive intrinsic love of personal mastery",
                        "Over-dependence on external Extrinsic rewards without cultivating enduring Intrinsic motivation for fitness and self-improvement",
                        "Too much diaphragmatic breathing",
                        "Strict adherence to SMART process goals"
                    ),
                    correctIndex = 1,
                    explanation = "Extrinsic money motivates briefly when prizes exist, whereas intrinsic pride in health and mastery sustains lifelong adherence."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q6",
                    scenario = "Before district athletics trials, a nervous high-jumper tells her sports teacher, 'My goal this season is simply to jump much higher and not embarrass my house!' On trial day she rushes her approach strides unevenly and knocks the bar off three times.",
                    question = "Using SMARTER/Process vs Outcome goal-setting principles, how should her coach reframe her target before the next meet?",
                    options = listOf(
                        "Threaten house expulsion unless she wins a gold medal",
                        "Replace vague outcome pressure with specific Process & Performance targets—such as hitting an 8-stride curved checkmark smoothly and driving her inside knee high to clear 1.55 m by Week 4",
                        "Remove the crossbar completely during every practice session",
                        "Focus solely on beating rival schools' tall jumpers"
                    ),
                    correctIndex = 1,
                    explanation = "Controllable technical process goals reduce anxiety and improve execution far better than vague outcome threats."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q7",
                    scenario = "Every evening during UCE mock preparation, a Senior 4 striker spends ten quiet minutes eyes closed picturing himself trapping fast passes cleanly on his instep, hearing the referee's whistle, feeling balanced footwork, and slotting calm low shots past the keeper.",
                    question = "Which psychological performance tool is he practicing, and why does it enhance real match execution?",
                    options = listOf(
                        "Venous pooling relaxation",
                        "Multi-sensory Mental Imagery (Visualization)—which reinforces neural motor pathways and confidence without adding physical leg fatigue",
                        "Autocratic hostility",
                        "Glycogen depletion"
                    ),
                    correctIndex = 1,
                    explanation = "Vivid multi-sensory mental rehearsal primes neuromuscular coordination and builds composed match confidence."
                )
            )
        ),
        StudyTopic(
            id = "pe_s4_t3",
            subjectId = "pe",
            seniorLevel = SeniorLevel.S4,
            term = 3,
            title = "Sports Careers, Facility Safety & UCE Practical Synthesis",
            competency = "Explore careers in Uganda's sports industry, manage emergency field safety (CPR/heatstroke), and integrate PE theory into UCE scenarios.",
            textbookSource = "NCDC Physical Education Learner's Book 4 (Ch. 5–6); Uganda Red Cross / St. John Ambulance First Aid; Kyambogo Sports Science Prospectus",
            summarySections = listOf(
                SummarySection(
                    heading = "Emergency Pitch Safety (DRABC, Heatstroke & Facility Audit)",
                    overview = "PE leaders prevent tragedies before kickoff through facility risk assessments and rapid structured first aid when emergencies strike.",
                    keyPoints = listOf(
                        "Pre-Session Facility Risk Assessment: walk pitches clearing broken glass, nails, sharp stones, and filled potholes; verify movable football/netball goalposts are bolted/anchored (unsecured posts tip and kill!); ensure ≥3 m runoff margin around courts.",
                        "DRABC Primary Survey for Collapsed Casualty: D — Danger (check wires, traffic, falling crowds first!); R — Response ('Can you hear me?' gentle shoulder tap); A — Airway (head-tilt, chin-lift if no neck trauma suspected); B — Breathing (look/listen/feel max 10 s); C — Circulation / CPR (30 chest compressions centre of chest ~5 cm deep @ 100–120/min : 2 rescue breaths; if breathing normally but unconscious → Recovery Position!).",
                        "Heat Exhaustion vs Heatstroke (Medical Emergency >40°C!): Heat exhaustion = heavy sweat, cramps, pale clammy skin, dizziness → move to shade, loosen kit, fan + damp wet cloths, sip ORS/water; Heatstroke = hot flushed dry/sweaty skin + CONFUSION/SEIZURE/COLLAPSE → rapid ice/water cooling + URGENT hospital transfer!",
                        "Emergency Concussion Rule: 'If in doubt, sit them out!'—never let a dazed footballer return to play same day."
                    ),
                    ugandaContext = "Training school sports captains in DRABC and anchoring portable goalposts protects Ugandan learners at inter-school galas.",
                    workedExample = "Responding to a Collapsed Runner on Hot Track (DRABC):\n1. D: Stop oncoming runners safely.\n2. R: Tap shoulders loudly—no response (unconscious!).\n3. A & B: Tilt head gently, check breathing 10 s → Breathing normally!\n4. Action: Do NOT pour water into an unconscious mouth! Place in lateral Recovery Position, move/shade, cool neck/armpits with wet cloths, and rush ambulance/clinic!"
                ),
                SummarySection(
                    heading = "Uganda Sports Careers & UCE Scenario Synthesis",
                    overview = "Physical Education opens vibrant Ugandan careers far beyond playing—across sports medicine, coaching, broadcasting, event marketing, and entrepreneurship.",
                    keyPoints = listOf(
                        "Academic & Vocational Pathways in Uganda: Bachelor of Science in Sports Science / Physical Education at Kyambogo University & Makerere University; CAF/FUFA coaching licenses, World Netball / FIBA officiating badges, Uganda Red Cross paramedics, and Sports Physiotherapy.",
                        "Diverse Industry Roles: PE Teacher, Certified Coach/Strength Trainer, Sports Physiotherapist, Sports Journalist/Analyst, Stadium/Gym Entrepreneur, Sports Nutritionist, Equipment Manufacturer.",
                        "UCE Integrated Case Strategy: combine Physiology (HR/SV/lactic acid), Training (SPORT/FITT), Biomechanics (levers/stability), Nutrition, Psychology (Inverted-U), and Safety (R.I.C.E./DRABC) coherently when diagnosing any athlete case study."
                    ),
                    ugandaContext = "Growing Ugandan clubs, school academies, fitness gyms, and sports media channels employ trained sports-science graduates nationwide.",
                    workedExample = "Integrated UCE Diagnostic Case:\n• Athlete slumps mid-season: exhausted legs, skipping warm-up, skipping carbs, stressed at free throws.\n• Multi-Topic Prescription: RAMP warm-up + 1 rest day/wk (Recovery) + complex carb pre-meal + Iron greens + BEEF form + box-breathing composure!"
                )
            ),
            keyTerms = listOf(
                KeyTerm("DRABC Survey", "Life-saving emergency check order: Danger, Response, Airway, Breathing, Circulation / CPR."),
                KeyTerm("Heatstroke Emergency", "Life-threatening overheating (>40°C) marked by confusion or collapse requiring rapid cooling and urgent clinic care."),
                KeyTerm("Recovery Position", "Safe side-lying position keeping airway open and clear for an unconscious casualty who is breathing normally."),
                KeyTerm("Concussion Protocol", "Strict 'If in doubt, sit them out' rule preventing second-impact brain injury after head collisions.")
            ),
            quizQuestions = listOf(
                QuizQuestion(
                    id = "pe_s4_t3_q1",
                    scenario = "During a tense USSSA district football quarterfinal in Lira, two tall defenders jump simultaneously for a high cross and collide head-to-head. Player B stumbles off clutching his forehead, appears disoriented when asked the score, complains of blurred vision, yet insists he feels better after drinking cold water and begs to re-enter for the final twelve minutes.",
                    question = "Which mandatory pitch-side safety protocol must the coach and PE medic enforce immediately?",
                    options = listOf(
                        "Send him back onto the pitch after testing whether he can head a stationary ball cleanly",
                        "Apply the concussion rule ('If in doubt, sit them out!')—permanently withdraw him from play, keep him under calm observation, and refer for clinical evaluation",
                        "Strap a tight crepe bandage around his ankles and let him play as goalkeeper",
                        "Ask him to sprint two touchline laps to clear his dizziness before resuming"
                    ),
                    correctIndex = 1,
                    explanation = "Continuing activity after a suspected concussion risks fatal second-impact cerebral swelling; immediate removal and medical screening are mandatory."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q2",
                    scenario = "On a hot 33°C afternoon during Tororo inter-school 5,000 m finals, a runner collapses unconscious near the 4,200 m curve. Upon checking DRABC, the student medic confirms the surrounding track is clear, gets no vocal response when tapping the shoulders, opens the airway gently, and detects steady chest rise and breathing on her cheek.",
                    question = "Given that the collapsed athlete is unconscious yet breathing normally, what is the safest immediate sequence?",
                    options = listOf(
                        "Tilt him upright and pour cold glucose water into his mouth to revive blood sugar",
                        "Keep fluids out of his airway, place him smoothly into the side-lying Recovery Position in shade, cool neck/armpits with damp cloths, and summon urgent medical transport",
                        "Begin 30 forceful chest compressions immediately despite normal breathing",
                        "Leave him lying flat on his back under direct sun until the race finishes"
                    ),
                    correctIndex = 1,
                    explanation = "Never pour liquids into an unconscious mouth (aspiration risk); an unconscious breathing casualty belongs in the Recovery Position while cooling external heat and awaiting clinical care."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q3",
                    scenario = "Arriving thirty minutes before an inter-house Saturday sports gala on two murram fields in Masaka, the student Games Captain conducts a safety walk and notices two unanchored portable steel football goalposts swaying slightly in gusty wind alongside jagged shattered bottle glass near the left corner arc.",
                    question = "What pre-event governance action must precede the opening whistle?",
                    options = listOf(
                        "Delay inspection until half-time so the tight match timetable stays on schedule",
                        "Perform a full Facility Risk Assessment—clear every shard of glass from the playing and 3 m runoff area, and firmly peg or sandbag all portable goalposts before kickoff",
                        "Shift the corner flag three metres inward to avoid touching the glass pile",
                        "Warn goalkeepers verbally not to swing on crossbars while leaving posts unpegged"
                    ),
                    correctIndex = 1,
                    explanation = "Unanchored metal goalposts can tip fatally and broken glass causes deep lacerations; pre-activity hazard elimination is non-negotiable."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q4",
                    scenario = "A Senior 4 student excels in Biology and Physical Education, volunteers diligently with the school Red Cross brigade managing ankle sprains, and wants a university career designing structured post-injury mobility programs for Ugandan national football and netball teams.",
                    question = "Which Ugandan higher-education pathway and profession align most directly with her academic strengths and career vision?",
                    options = listOf(
                        "Turnstile revenue auditing for stadium gates",
                        "Bachelor of Sports Science or Physiotherapy (such as at Kyambogo or Makerere University) leading to Sports Physiotherapy and Athletic Rehabilitation",
                        "Unlicensed roadside herbal bone manipulation",
                        "Event catering procurement without clinical anatomy training"
                    ),
                    correctIndex = 1,
                    explanation = "Sports Science and Physiotherapy unite musculoskeletal anatomy, biomechanics, and clinical rehabilitation to restore injured athletes safely."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q5",
                    scenario = "During evening athletics trials beneath temporary floodlights on damp grass in Jinja, a 400 m sprinter collapses right beside a snapped insulated power cable sparking intermittently across puddles near the finish line.",
                    question = "Applying the exact order of the DRABC Primary Survey, what critical step comes before touching or moving the fallen sprinter?",
                    options = listOf(
                        "Pull the athlete clear immediately by gripping his sweat-soaked vest",
                        "Check 'D' (Danger)—halt bystanders and isolate or switch off the live electrical source before approaching so rescuers do not suffer electrocution",
                        "Splash bucket water over the sparking wires to cool the grass",
                        "Kneel beside the cable to deliver rescue breaths while holding the athlete's wrist"
                    ),
                    correctIndex = 1,
                    explanation = "Danger always precedes Response and Airway in DRABC; entering an energized wet zone creates multiple casualties."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q6",
                    scenario = "During a mid-season Uganda Athletics Federation workshop, a Senior 4 sports captain evaluates an 800 m runner suffering recurrent shin splints, chronic soreness, and afternoon dizziness. Training logs show the athlete sprints 100% flat-out seven days weekly without dynamic warm-ups, skips lunch before 4 PM training, and ignores calf static stretches afterward.",
                    question = "Which integrated UCE prescription fixes ALL FOUR physiological and training failures simultaneously?",
                    options = listOf(
                        "Double daily sprint volume and rub hot chili ointment onto shins before racing",
                        "Adopt RAMP dynamic warm-ups and walking cool-downs, schedule ≥1–2 weekly rest/recovery days (FITT), eat complex carbs 2.5–3 hrs pre-training, and maintain steady hydration",
                        "Switch strictly to heavy barbell squats daily without aerobic work",
                        "Take unlabeled painkillers before each evening sprint session"
                    ),
                    correctIndex = 1,
                    explanation = "Comprehensive sports performance integrates RAMP/cool-down vascular safety, FITT recovery for tissue repair, timely glycogen fueling, and hydration."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q7",
                    scenario = "Midway through a humid Saturday netball tournament in Soroti, a Wing Attack stops running, complains of intense calf cramps, looks pale and clammy, sweats profusely, and feels faint; meanwhile, a teammate nearby suddenly turns hot, stops sweating coherently, slurs confused words, and staggers.",
                    question = "Distinguishing Heat Exhaustion from Heatstroke, how must first aiders handle BOTH emergencies correctly?",
                    options = listOf(
                        "Give both players hot tea and wrap them in thick blankets",
                        "Treat the clammy sweating player (Heat Exhaustion) with shade, loosened kit, damp cloths, and ORS sips; treat the confused staggering player (Heatstroke) as an urgent emergency with rapid ice/water cooling and immediate hospital evacuation",
                        "Tell both players to walk briskly around the court until cramps disappear",
                        "Force the confused staggering player to drink two litres of fizzy soda standing up"
                    ),
                    correctIndex = 1,
                    explanation = "Confusion/altered mental state marks life-threatening Heatstroke requiring aggressive external cooling and urgent clinical evacuation, unlike mild Heat Exhaustion."
                )
            )
        )
    )
}
