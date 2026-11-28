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
                    scenario = "At the end of an intense 1,500 m school heats race in Lira, a runner drops straight onto the grass motionless instead of jogging slowly, and within 30 seconds complains of dizziness and blurred vision.",
                    question = "What physiological error caused the runner's dizziness, and how should teammates help safely?",
                    options = listOf(
                        "Too much cool-down; stop drinking water",
                        "Stopping dead halted leg muscle pumping, causing blood (venous pooling) to pool in the legs; walk gently in a cool-down and elevate feet if dizzy",
                        "Running too slowly",
                        "Wearing two shoes"
                    ),
                    correctIndex = 1,
                    explanation = "A gradual walking cool-down keeps calf muscles squeezing veins to return blood to the heart, preventing fainting."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q2",
                    scenario = "A Senior 1 PE prefect prepares fitness stations to measure two distinct abilities: Station A uses the Sit-and-Reach box, and Station B times a zig-zag shuttle run around 5 closely spaced cones.",
                    question = "Which respective fitness components are Station A (health-related) and Station B (skill-related) testing?",
                    options = listOf(
                        "Station A = Speed; Station B = Body composition",
                        "Station A = Flexibility; Station B = Agility",
                        "Station A = Power; Station B = Muscular strength",
                        "Station A = Reaction time; Station B = Flexibility"
                    ),
                    correctIndex = 1,
                    explanation = "Sit-and-Reach measures hamstring/lower-back flexibility (health-related), while cone-weaving tests rapid directional change (agility, skill-related)."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q3",
                    scenario = "During community service at school, two learners prepare to move a full 20-litre water jerrycan onto a raised veranda. Learner X locks his knees straight and bends his back 90°; Learner Y places feet wide, squats close with a straight back, and lifts with her thighs.",
                    question = "Why is Learner Y's technique biomechanically safer for the spine?",
                    options = listOf(
                        "Twisting while bending straight-legged locks muscles stronger",
                        "Keeping the load close with bent knees lets strong quadriceps/glutes lift vertically without crushing lumbar spinal discs",
                        "Straight knees protect the lower back",
                        "Jerking upward fast prevents injury"
                    ),
                    correctIndex = 1,
                    explanation = "Squat-lifting transfers load to strong leg muscles and keeps compressive stress off fragile intervertebral discs."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q4",
                    scenario = "Before a morning football trial on cold wet grass, the coach tells strikers to sit still on the ground for 10 minutes holding passive toe-touches, then immediately sprint 50 m at 100% effort—two players pull their hamstrings.",
                    question = "How does the RAMP warm-up protocol fix the coach's mistake?",
                    options = listOf(
                        "Skip warm-up completely",
                        "Start with 4–5 minutes light jogging (Raise) + dynamic moving stretches (Activate/Mobilize) before gradual sprints (Potentiate)",
                        "Hold static stretches for 20 minutes while shivering",
                        "Sprint max speed first, then jog"
                    ),
                    correctIndex = 1,
                    explanation = "Cold static stretching temporarily lowers muscle elasticity/power; raising blood flow and dynamic movement prepare muscles safely for sprinting."
                ),
                QuizQuestion(
                    id = "pe_s1_t1_q5",
                    scenario = "A Senior 1 day scholar weighing 48 kg packs 11 kg of textbooks inside a bag with a broken strap and slings it solely over her right shoulder walking 3 km daily.",
                    question = "Which two postural corrections should her PE teacher recommend immediately?",
                    options = listOf(
                        "Switch to the left shoulder forever",
                        "Repair both shoulder straps so load stays symmetrical, and pack heavy unused books out so bag mass stays ≤10–15% (~5–7 kg)",
                        "Carry the bag on her head while sprinting",
                        "Bend forward 45° while walking"
                    ),
                    correctIndex = 1,
                    explanation = "Balanced two-strap carriage within ≤15% of body weight protects growing adolescent spines from uneven strain."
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
                    scenario = "During a district 4×100 m final in Mbale, the third runner drops the baton inside the takeover zone; panicked, her anchor teammate picks it up smoothly inside the zone and completes the race, while a rival team's runner throws the baton 2 metres ahead into her teammate's hands.",
                    question = "According to World Athletics relay rules, how must officials rule on both teams?",
                    options = listOf(
                        "Disqualify the team that dropped it inside the zone; award bonus to the thrower",
                        "Allow the runner who recovered a dropped baton cleanly in her lane/zone (no obstruction), and DISQUALIFY the team that threw the baton",
                        "Disqualify both teams automatically",
                        "Restart the entire final"
                    ),
                    correctIndex = 1,
                    explanation = "A dropped baton may be picked up by the dropping runner cleanly without impeding others, whereas throwing/tossing a baton is strictly illegal."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q2",
                    scenario = "In an inter-house Long Jump final, Brian's heels land clearly at 5.60 m, but he leans backward and plants his right hand in the sand at 5.10 m while recovering balance.",
                    question = "What official distance must the field judge record, and what technical correction should his coach give?",
                    options = listOf(
                        "Record 5.60 m; jump higher with stiff knees",
                        "Record 5.10 m (nearest sand break to takeoff board); coach him to flex knees and drive arms/hips forward on landing",
                        "Average to 5.35 m; look down at the board",
                        "Declare a foul jump"
                    ),
                    correctIndex = 1,
                    explanation = "Measurement always reads from the takeoff line to the closest break in the sand made by any part of the body."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q3",
                    scenario = "During a S1 Shot Put practical, a boy steps into the circle holding a 4 kg metal shot far behind his right ear like a baseball/cricket thrower and drops his elbow below his waist.",
                    question = "Why will the field judge raise the red flag (foul throw) if he releases the shot that way?",
                    options = listOf(
                        "Because the shot is too light",
                        "Shot put requires pushing ('putting') from close against the neck/chin without dropping behind the shoulder line",
                        "Because cricket throws go too far",
                        "Because he stood inside the circle"
                    ),
                    correctIndex = 1,
                    explanation = "Dropping the shot behind the shoulder plane turns a legal push/put into an illegal throwing action risking shoulder injury."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q4",
                    scenario = "Before a 400 m school final around a curved oval track, a S1 runner in Lane 8 complains it looks unfair that Lane 1 starts far behind him.",
                    question = "How should the PE teacher explain the staggered starting positions?",
                    options = listOf(
                        "Lane 8 runners must run an extra 50 m",
                        "Outer lanes have larger curve circumferences, so staggered starting lines equalize every runner's exact 400 m distance",
                        "Lane 1 runners are punished for slow times",
                        "Timers cannot see Lane 1"
                    ),
                    correctIndex = 1,
                    explanation = "Because outer lanes follow wider radii around bends, staggered starts ensure all athletes run precisely 400 m."
                ),
                QuizQuestion(
                    id = "pe_s1_t2_q5",
                    scenario = "During the 'Set' command of a 100 m heat, one sprinter twitches slightly and lurches off the line 0.2 seconds before the starter's whistle/gun sounds.",
                    question = "What ruling applies, and why must runners remain completely motionless at 'Set'?",
                    options = listOf(
                        "False start penalty; holding steady pre-tensions leg drive cleanly on the signal",
                        "Automatic lane upgrade",
                        "Wind-assisted bonus",
                        "Baton exchange violation"
                    ),
                    correctIndex = 0,
                    explanation = "Moving before the starting signal is a false start, ensuring fair equal reaction at the start."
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
                    scenario = "During a fast school netball match in Kampala, the opposing Centre catches a rebound inside the defending shooting circle, holds the ball for 4 seconds while looking downcourt, and hops onto her landing foot again before throwing.",
                    question = "Which THREE netball rule violations occurred in that play?",
                    options = listOf(
                        "None—play continues",
                        "Offside (Centre cannot enter the shooting circle), 3-second held-ball violation, and Footwork (re-grounding/hopping on landing foot)",
                        "Double-dribble, traveling, and corner kick",
                        "Throw-in foul only"
                    ),
                    correctIndex = 1,
                    explanation = "A Centre is barred from both shooting circles (offside), must release within 3 seconds, and cannot step/hop back onto the landing foot."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q2",
                    scenario = "A football striker stands two metres behind the last defender when his teammate launches a long THROW-IN directly from the touchline to his feet, and he scores calmly.",
                    question = "What ruling must the assistant referee and centre referee make?",
                    options = listOf(
                        "Disallow goal for offside",
                        "Award a valid GOAL—there is no offside offense directly from a throw-in",
                        "Give a yellow card to the thrower",
                        "Retake as a penalty kick"
                    ),
                    correctIndex = 1,
                    explanation = "Under FIFA Law 11, a player cannot be offside directly from a throw-in, corner kick, or goal kick."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q3",
                    scenario = "Right after twisting an ankle on a pothole during football practice, a teammate urges rubbing hot deep-heat balm vigorously onto the swollen joint and telling him to 'jog it off.'",
                    question = "Why is that advice harmful, and what should the first aider apply instead?",
                    options = listOf(
                        "Hot rubbing melts muscles; jog faster",
                        "Heat and vigorous early massage increase internal bleeding and swelling (H.A.R.M.); apply R.I.C.E. (Rest, wrapped Ice 15–20 min, gentle Compression, Elevation)",
                        "Tie a tight wire tourniquet",
                        "Wait 5 days before resting"
                    ),
                    correctIndex = 1,
                    explanation = "Heat and massage dilate blood vessels, worsening acute swelling; cold compression, rest, and elevation minimize inflammation."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q4",
                    scenario = "During midday PE under hot sun, a S1 girl develops a sudden nosebleed; a bystander tells her to lie flat on her back and tilt her chin straight up at the sky.",
                    question = "What correction must the trained PE student make immediately?",
                    options = listOf(
                        "Keep tilting head back",
                        "Sit her upright leaning SLIGHTLY FORWARD, pinch the soft fleshy sides of the nose for 10 minutes, and breathe through the mouth",
                        "Pack soil into the nostrils",
                        "Tell her to sprint laps"
                    ),
                    correctIndex = 1,
                    explanation = "Leaning slightly forward while pinching the soft nasal bridge prevents swallowing blood and helps clotting cleanly."
                ),
                QuizQuestion(
                    id = "pe_s1_t3_q5",
                    scenario = "A netball defender jumps straight in front of the Goal Shooter at 0.5 metres distance with arms stretched wide, blocking the shot.",
                    question = "What penalty must the umpire blow?",
                    options = listOf(
                        "Play on—legal defence",
                        "Obstruction penalty (free pass/shot) because defenders must keep at least 0.9 m (3 ft) distance from the landing foot",
                        "Throw-in",
                        "Offside against Goal Shooter"
                    ),
                    correctIndex = 1,
                    explanation = "Defending closer than 0.9 m (3 feet) before the ball leaves the shooter's hands is an obstruction penalty."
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
                    scenario = "In the final set of an inter-school Volleyball match, Team A's middle blocker touches an opponent's spike at the net, redirecting it backward. Then Player 1 digs it up, Player 2 sets it high, and Player 3 smashes it over the net for a point.",
                    question = "Why must the first referee award the point to Team A rather than whistling 'Four Hits'?",
                    options = listOf(
                        "Four hits are allowed in the final set",
                        "Under FIVB rules, a block contact does NOT count as one of the team's three allowed hits",
                        "Digging never counts as a hit",
                        "Sets are limited to 15 hits"
                    ),
                    correctIndex = 1,
                    explanation = "A block touch is excluded from the three-hit count, leaving the blocking team three full subsequent contacts (dig–set–spike)."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q2",
                    scenario = "During a fast Basketball break, a point guard drives into the lane, stops dribbling and grips the ball firmly with both hands while trapped, pivots once on his left foot, then bounces the ball again to dribble past the defender.",
                    question = "Which specific violation must the basketball referee signal immediately?",
                    options = listOf("Offside", "Double dribble (resuming a dribble after holding the ball with both hands)", "Three-second lane foul", "Goal tending"),
                    correctIndex = 1,
                    explanation = "Once a player ends a dribble by gripping the ball in one or both hands, starting another dribble before passing/shooting is a double dribble."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q3",
                    scenario = "During S2 floor gymnastics, a student attempts a forward roll while staring straight ahead at the teacher across the room instead of tucking his chin, landing heavily on the crown of his head.",
                    question = "Which urgent correction must the PE teacher make before another attempt?",
                    options = listOf(
                        "Jump higher onto the top of the head",
                        "Tuck the chin firmly to the chest so contact rolls smoothly over rounded upper back/shoulders—protecting neck vertebrae",
                        "Remove the gymnastics mats",
                        "Cross legs tightly during takeoff"
                    ),
                    correctIndex = 1,
                    explanation = "Staring forward exposes the top of the head and neck to dangerous compression; tucking the chin ensures a safe curved shoulder roll."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q4",
                    scenario = "In Volleyball, Team B wins a point while receiving serve (side-out) and steps up to serve next, but the player in Front-Right runs directly to the baseline instead of shifting positions.",
                    question = "Which rotational error did Team B commit?",
                    options = listOf(
                        "Teams never rotate in school matches",
                        "All six players must rotate ONE position CLOCKWISE upon winning serve back (Front-Right moves to Back-Right server)",
                        "Players rotate counter-clockwise",
                        "Only setters rotate"
                    ),
                    correctIndex = 1,
                    explanation = "Winning serve triggers a mandatory one-position clockwise rotation around the six court zones."
                ),
                QuizQuestion(
                    id = "pe_s2_t1_q5",
                    scenario = "A young basketballer misses free throws consistently because his shooting elbow flares far outward to the side and his wrist freezes stiffly instead of snapping downward.",
                    question = "Which two cues from the BEEF shooting principle correct his mechanics?",
                    options = listOf(
                        "Close Eyes and jump sideways",
                        "Tuck Elbow directly under the ball aligned with the basket and snap wrist smoothly in Follow-through",
                        "Slap ball with flat palm",
                        "Dribble during the free throw"
                    ),
                    correctIndex = 1,
                    explanation = "Alignment of Elbow ('E') and relaxed wrist Follow-through ('F') keep shot trajectory straight and impart soft backspin."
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
                    scenario = "Before joining the school cross-country team in January, Sarah's resting radial pulse is 76 bpm with stroke volume 65 mL/beat. After 4 months of regular training, her heart pumps 85 mL/beat while supplying virtually the same resting blood volume.",
                    question = "How does Sarah's Resting Heart Rate change after training, and why?",
                    options = listOf(
                        "It rises to 105 bpm because heart muscles shrink",
                        "It drops to ~58 bpm because a stronger left ventricle ejects more blood per beat (higher stroke volume)",
                        "It stays exactly 76 bpm forever",
                        "Cardiac output drops to zero"
                    ),
                    correctIndex = 1,
                    explanation = "Resting Cardiac Output ≈ 76 × 65 = 4,940 mL/min. With SV = 85 mL, new resting HR ≈ 4,940 ÷ 85 ≈ 58 bpm."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q2",
                    scenario = "A Ugandan 400 m sprinter runs flat-out for 48 seconds; crossing the finish line, she bends over gasping deeply for air for two full minutes even though her legs are no longer moving.",
                    question = "What physiological process explains her prolonged heavy panting after finishing?",
                    options = listOf(
                        "Repaying Oxygen Debt (EPOC) built up during anaerobic respiration to clear lactic acid and replenish muscle ATP/creatine phosphate",
                        "Lack of slow-twitch fibers",
                        "Cooling down stops lung function",
                        "Excess dietary fat blocking nostrils"
                    ),
                    correctIndex = 0,
                    explanation = "Maximal 400 m sprinting outpaces aerobic O₂ supply, accumulating lactic acid and creating an Oxygen Debt repaid post-race."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q3",
                    scenario = "During a school football drill, a striker extends his right leg powerfully forward to strike a penalty kick while his knee straightens rapidly.",
                    question = "Which muscle group acts as the Agonist (contracting) and which acts as the Antagonist (relaxing) to extend the knee?",
                    options = listOf(
                        "Biceps contracts; Triceps relaxes",
                        "Quadriceps contracts as Agonist; Hamstrings relax as Antagonist",
                        "Hamstrings contract; Quadriceps relax",
                        "Calves push the kneecap backward"
                    ),
                    correctIndex = 1,
                    explanation = "Quadriceps on the front thigh contract to extend the knee during a kick while rear hamstrings lengthen smoothly."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q4",
                    scenario = "Two athletes take muscle-biopsy tests: Athlete 1 dominates 10,000 m road races without tiring; Athlete 2 sets school records in 100 m sprints and standing long jump.",
                    question = "Which predominant muscle fiber distribution characterizes Athlete 1 vs Athlete 2?",
                    options = listOf(
                        "Both have 100% Type II fast-twitch",
                        "Athlete 1 has high Type I slow-twitch endurance fibers; Athlete 2 has high Type II fast-twitch power fibers",
                        "Athlete 1 has Type II; Athlete 2 has Type I",
                        "Muscle fibers play no role in speed vs stamina"
                    ),
                    correctIndex = 1,
                    explanation = "Type I slow-twitch fibers resist fatigue aerobically for distance; Type II fast-twitch fibers fire rapidly for explosive power."
                ),
                QuizQuestion(
                    id = "pe_s2_t2_q5",
                    scenario = "Three weeks before an international marathon in Europe, Kenyan and Ugandan elite runners spend a month training at 2,200 m elevation in Kapchorwa on Mt. Elgon.",
                    question = "What natural physiological advantage do they gain when descending to compete near sea level?",
                    options = listOf(
                        "Weaker lung capacity",
                        "Stimulated EPO hormone raised red blood cell and hemoglobin count, enhancing oxygen transport to racing muscles",
                        "Heavier body fat stores",
                        "Shorter stride length"
                    ),
                    correctIndex = 1,
                    explanation = "Altitude acclimatization naturally boosts red blood cell density, raising aerobic oxygen delivery back at sea level."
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
                    scenario = "Forty minutes before her 1,500 m district final, a student eats a huge plate of greasy fried pork and chips washed down with two bottles of fizzy soda, then suffers severe stomach cramps halfway through Lap 2.",
                    question = "How should a PE nutritionist redesign her pre-race eating schedule?",
                    options = listOf(
                        "Eat double fried pork 10 minutes before racing",
                        "Eat a light complex-carbohydrate meal (e.g., millet porridge, sweet potato, banana) 2.5–3 hours before race time and sip plain water",
                        "Fast completely for 48 hours",
                        "Drink salty cooking oil"
                    ),
                    correctIndex = 1,
                    explanation = "Fats digest slowly and sugary sodas upset stomach fluid balance; easily digested complex carbs eaten 2–3 hours ahead fuel muscles smoothly."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q2",
                    scenario = "A promising school sprinter is offered unmarked 'energy booster capsules' by an unlicensed gym trainer promising instant muscle bulk, telling him 'Nobody tests school athletes anyway.'",
                    question = "Under WADA ethics and health science, why must the sprinter refuse the mystery capsules immediately?",
                    options = listOf(
                        "Capsules only slow down weight gain",
                        "Risk of hidden banned steroids/stimulants causing liver/heart damage and violating Strict Liability—ending athletic careers in disgrace",
                        "Water is banned by WADA",
                        "Beans contain illegal steroids"
                    ),
                    correctIndex = 1,
                    explanation = "Under Strict Liability, ingesting contaminated or unlabeled supplements risks both severe organ damage and lifetime doping bans."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q3",
                    scenario = "After an exhausting two-hour football training session in Gulu, players feel sore thigh muscles and crave recovery food at the school dining hall.",
                    question = "Which affordable Ugandan meal combination best refills BOTH depleted glycogen and repairs muscle micro-tears?",
                    options = listOf(
                        "Plain black tea and biscuits",
                        "Posho/rice (complex carbs) + beans & mukene/egg (protein) + dodo greens & mango (iron/vitamins)",
                        "Raw sugar water alone",
                        "Only deep-fried samosas"
                    ),
                    correctIndex = 1,
                    explanation = "Combining complex carbohydrates with complete proteins and leafy greens/fruit maximizes post-exercise muscle repair and glycogen recovery."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q4",
                    scenario = "During rainy-day indoor PE, a teacher organizes teams playing Omweso boards alongside timed rope-skipping and Ekizino cultural dance routines.",
                    question = "What distinct developmental strengths do Omweso and Ekizino build respectively?",
                    options = listOf(
                        "Both test only bench press",
                        "Omweso sharpens mental calculation and tactical foresight; Ekizino builds aerobic stamina and leg power",
                        "Omweso causes muscle tears; Ekizino teaches chemistry",
                        "Neither counts as Ugandan heritage"
                    ),
                    correctIndex = 1,
                    explanation = "Omweso trains cognitive strategy while vigorous Ugandan folk dances develop cardiovascular and lower-body fitness."
                ),
                QuizQuestion(
                    id = "pe_s2_t3_q5",
                    scenario = "A teenage female distance runner feels constantly exhausted during training; a nurse checks her diet and sees she avoids meat, beans, mukene, and dark leafy greens, causing low blood hemoglobin.",
                    question = "Which micronutrient deficiency linked to low O₂ transport should her coach address urgently?",
                    options = listOf("Vitamin D toxicity", "Iron deficiency (anemia)", "Excess calcium", "Too much starch"),
                    correctIndex = 1,
                    explanation = "Iron is essential to build hemoglobin in red blood cells; beans, dodo/nakati, liver, and mukene paired with Vitamin C restore iron."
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
                    scenario = "An 18-year-old school cross-country runner estimates his Maximum Heart Rate using (220 − age) and wants to run his Wednesday tempo workout inside the 70%–80% Aerobic Target Zone.",
                    question = "What is his Maximum Heart Rate, and between which beats per minute should his pulse stay during that run?",
                    options = listOf(
                        "Max HR 180 bpm; Zone 100–120 bpm",
                        "Max HR 202 bpm; Zone ~141–162 bpm",
                        "Max HR 220 bpm; Zone 154–176 bpm",
                        "Max HR 190 bpm; Zone 120–130 bpm"
                    ),
                    correctIndex = 1,
                    explanation = "Max HR = 220 − 18 = 202 bpm. 70% × 202 = 141.4 bpm; 80% × 202 = 161.6 bpm → 141–162 bpm."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q2",
                    scenario = "After sitting idle during two months of recovery from malaria, a goalkeeper complains his sprint times slowed badly and he tires during warm-ups.",
                    question = "Which training principle explains his drop in fitness, and how should he return safely?",
                    options = listOf(
                        "Specificity; start with 100% maximal sprints on Day 1",
                        "Reversibility ('use it or lose it'); rebuild gradually using gentle Progressive Overload (increasing FITT ~5–10% weekly)",
                        "Tedium; never warm up again",
                        "Overtraining; skip sleep completely"
                    ),
                    correctIndex = 1,
                    explanation = "Reversibility reverses fitness gains when training stops; safe return requires gradual progressive overload."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q3",
                    scenario = "A student preparing for the school 100 m sprint final trains solely by jogging slowly around a 10 km road loop every morning without ever doing blocks, plyometrics, or 60 m bursts.",
                    question = "Which key SPORT principle is her program violating?",
                    options = listOf("Reversibility", "Specificity (failing to train fast-twitch anaerobic power and sprint biomechanics)", "Recovery", "Tedium only"),
                    correctIndex = 1,
                    explanation = "Specificity demands training the exact energy system (anaerobic) and fast-twitch recruitment pattern needed for 100 m sprinting."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q4",
                    scenario = "Coach Okello sets up 8 cones in a circle on the school pitch: Station 1 push-ups, 2 burpees, 3 squats, 4 plank, 5 shuttle runs, 6 lunges—working 30 s per station with 20 s rest.",
                    question = "Which training method is Coach Okello running, and what is its main strength for Ugandan schools?",
                    options = listOf(
                        "Continuous marathon; needs swimming pools",
                        "Circuit training; develops balanced muscular & aerobic endurance for large groups using almost zero expensive gear",
                        "Weightlifting; needs heavy barbells",
                        "Static stretching only"
                    ),
                    correctIndex = 1,
                    explanation = "Circuit training uses varied bodyweight stations to build all-round fitness efficiently with minimal equipment."
                ),
                QuizQuestion(
                    id = "pe_s3_t1_q5",
                    scenario = "A driven netballer runs intense sprints 7 days a week without a single rest day; by Week 4 her resting pulse stays high, shins ache painfully, and match performance drops sharply.",
                    question = "What training mistake caused her slump?",
                    options = listOf(
                        "Insufficient recovery/rest days causing overtraining syndrome and stress-injury risk",
                        "Drinking too much clean water",
                        "Too much sleep",
                        "Doing dynamic warm-ups"
                    ),
                    correctIndex = 0,
                    explanation = "Muscles and bones remodel stronger during rest/sleep; training hard daily without recovery triggers overtraining breakdown."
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
                    scenario = "In a competitive school Badminton singles match in Entebbe, the server leads 11–8. Confused, he stands in the RIGHT service box and tosses a fast high smash-like serve with his racket head above his chest.",
                    question = "Which TWO BWF service faults has the player committed?",
                    options = listOf(
                        "Too low and wrong color shuttle",
                        "Standing in the wrong box (score 11 is ODD → must serve from LEFT court) and striking the shuttle above legal waist/1.15 m height",
                        "Using a forehand grip and rallying to 21",
                        "Rotating clockwise"
                    ),
                    correctIndex = 1,
                    explanation = "Odd server scores (11) require serving from the Left service court, and legal serves must contact the shuttle below 1.15 m."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q2",
                    scenario = "During a tight Table Tennis match tied at 10–10 (deuce), Player A insists she still gets two consecutive serves, while Player B catches the ball in his palm and hits it straight out of his closed fist without tossing it upward.",
                    question = "Which two ITTF rules must the umpire enforce immediately?",
                    options = listOf(
                        "Play to 21 points",
                        "At 10–10 deuce, players alternate serves EVERY 1 point until one leads by 2; AND a legal serve must toss the ball vertically ≥16 cm off an open flat palm",
                        "Change tables every point",
                        "Allow closed-fist serves"
                    ),
                    correctIndex = 1,
                    explanation = "From 10–10 onward, server changes every single point, and every serve requires an open-palm ≥16 cm vertical toss."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q3",
                    scenario = "During a cricket match on a slightly bumpy school outfield in Soroti, a fast drive races toward deep mid-wicket; the fielder tries bending straight over legs wide apart, and the ball shoots cleanly between his ankles for four runs.",
                    question = "Which fielding technique prevents the ball passing through his legs next over?",
                    options = listOf(
                        "Turning his back to the batter",
                        "Using the Long Barrier—turning sideways onto one knee with heel touching opposite foot to seal the ground behind cupped hands",
                        "Kicking the ball sideways",
                        "Standing still on tiptoes"
                    ),
                    correctIndex = 1,
                    explanation = "The Long Barrier forms an unbroken shin-boot wall behind soft hands, reliably stopping bouncing balls on rough outfields."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q4",
                    scenario = "In a Badminton rally, Sarah hits a crisp net drop shot that lands just past her opponent's net, then stands admired near the front net watching her opponent race up and lob a high clear straight over Sarah's head.",
                    question = "What tactical habit did Sarah forget immediately after hitting her drop shot?",
                    options = listOf(
                        "Switching hands",
                        "Recovering quickly back to the central 'ready base' position so she can reach both net shots and deep clears",
                        "Serving from outside the court",
                        "Hitting into the net"
                    ),
                    correctIndex = 1,
                    explanation = "Returning promptly to central court base keeps equal reach to all four corners after every shot."
                ),
                QuizQuestion(
                    id = "pe_s3_t2_q5",
                    scenario = "A cricket batter drives the ball straight toward cover where a teammate hesitates; the non-striker sprints halfway down the pitch without calling, while the striker stays in his crease watching—leading to an easy run-out.",
                    question = "Which simple tactical rule avoids this unnecessary wicket?",
                    options = listOf(
                        "Never run in cricket",
                        "Decisive loud calling ('YES!' / 'NO!' / 'WAIT!') led by whichever batter sees the ball clearly in front",
                        "Both batters run with eyes closed",
                        "Drop the bat before crossing crease"
                    ),
                    correctIndex = 1,
                    explanation = "Clear, committed verbal calls between batting partners prevent hesitation and mid-pitch collisions."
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
                    scenario = "Your school Sports Committee has 10 football houses/streams and only ONE afternoon (4 hours) on a single pitch, so they choose a Straight Knockout Cup.",
                    question = "How many total matches will crown the champion, and how many teams receive a Round-1 Bye so brackets reach Quarterfinals cleanly?",
                    options = listOf(
                        "45 matches; 2 Byes",
                        "9 total matches (N−1); 6 Byes (16 − 10 = 6 teams advance directly while 4 play 2 Round-1 matches)",
                        "10 matches; 4 Byes",
                        "16 matches; 0 Byes"
                    ),
                    correctIndex = 1,
                    explanation = "Total knockout matches = 10 − 1 = 9. Next power of 2 above 10 is 16 → 16 − 10 = 6 Byes; remaining 4 teams play 2 Round-1 games leaving 8 for quarterfinals."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q2",
                    scenario = "Eight Ugandan schools arrive for a 4-day USSSA zonal basketball festival. Organizers want every school guaranteed multiple games before crowning the most consistent winner in a single Round-Robin league.",
                    question = "How many total matches must organizers schedule across the 8 schools?",
                    options = listOf("7 matches", "16 matches", "28 matches", "56 matches"),
                    correctIndex = 2,
                    explanation = "Round-Robin matches = N(N − 1) ÷ 2 = 8 × 7 ÷ 2 = 28 matches."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q3",
                    scenario = "During an inter-house football semi-final, a student referee hesitates to award a clear handball penalty against his own dormitory house; angry spectators rush onto the pitch shouting at him.",
                    question = "Which two leadership principles broke down in this match?",
                    options = listOf(
                        "FITT overload and agility",
                        "Impartial officiating without house favoritism, and tournament perimeter crowd-safety management",
                        "Round-robin tie-breaking",
                        "Carbon-14 dating"
                    ),
                    correctIndex = 1,
                    explanation = "Officials must remain completely neutral regardless of house loyalty, while organizers keep spectators safely outside touchlines."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q4",
                    scenario = "A Senior 3 class includes a bright student with severe hearing loss who misses referee whistle blows during football, and another classmate using a wheelchair who loves net/court games.",
                    question = "Applying the STEP inclusion model, how should the PE captain adapt sessions safely?",
                    options = listOf(
                        "Assign both students permanently to carry water buckets",
                        "Use bright raised hand-flags alongside the whistle for the deaf footballer, and organize lowered-net Sitting Volleyball so wheelchair users play on equal terms",
                        "Play in total darkness",
                        "Ban whistles for everyone"
                    ),
                    correctIndex = 1,
                    explanation = "Visual flag cues (Equipment/Task) and Sitting Volleyball (Space/Task) include both learners meaningfully without tokenism."
                ),
                QuizQuestion(
                    id = "pe_s3_t3_q5",
                    scenario = "On tournament morning, two visiting teams tie on 7 points after group play. Organizers forgot to announce tie-breaker rules beforehand, sparking a heated argument over who enters the final.",
                    question = "What pre-tournament administrative document prevents such disputes?",
                    options = listOf(
                        "Only verbal promises at kick-off",
                        "Written tournament rules circulated before play stating points (3/1/0), goal difference, goals scored, and head-to-head tie-breakers",
                        "Flipping a coin only for friends",
                        "Deleting match scorecards"
                    ),
                    correctIndex = 1,
                    explanation = "Publishing clear written competition rules and tie-breakers before kickoff protects fairness and credibility."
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
                    scenario = "During a biomechanical PE lab, a basketballer pushes up forcefully onto the balls of her toes to leap upward for a rebound, while next to her a footballer curls a dumbbell using his biceps at the elbow.",
                    question = "Which lever classes operate at the basketballer's ankle and the footballer's elbow respectively?",
                    options = listOf(
                        "Ankle = 3rd Class; Elbow = 1st Class",
                        "Ankle = 2nd Class (Load in middle: F–L–E); Elbow biceps curl = 3rd Class (Effort in middle: F–E–L)",
                        "Both are 1st Class levers",
                        "Ankle = 1st Class; Elbow = 2nd Class"
                    ),
                    correctIndex = 1,
                    explanation = "Rising on toes places body Load between toe Fulcrum and calf Effort (2nd class), whereas biceps pulls between elbow Fulcrum and hand Load (3rd class)."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q2",
                    scenario = "A tall S4 rugby defender stands upright with his knees locked straight and heels touching close together while preparing to receive a hard opponent tackle—and gets knocked backward immediately.",
                    question = "Which two biomechanical adjustments will make him far harder to topple on the next play?",
                    options = listOf(
                        "Stand on one foot and look skyward",
                        "Bend knees to lower his Centre of Mass and widen his feet into a broad Base of Support",
                        "Cross legs at the ankles",
                        "Hold the ball high overhead"
                    ),
                    correctIndex = 1,
                    explanation = "Lowering Centre of Mass and widening the Base of Support keeps the Line of Gravity stable inside the stance."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q3",
                    scenario = "A shot-putter releases the 5 kg metal shot powerfully from 1.9 m shoulder height, but consistently aims too steeply upward at ~72° so the shot rises high into the sky and lands only 6 m away.",
                    question = "At what approximate release angle should the coach re-train her launch to maximize horizontal throw distance?",
                    options = listOf("10°–15°", "40°–42° (slightly below 45° due to elevated shoulder release height)", "75°–80°", "90° straight vertical"),
                    correctIndex = 1,
                    explanation = "Because shot put releases from shoulder height above ground level, ~40°–42° maximizes horizontal projectile range."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q4",
                    scenario = "A sprinter sets up starting blocks on a slippery wet track without spikes; when the gun fires, his shoes slip backward instead of gripping firmly, leaving him last after 10 metres.",
                    question = "Which of Newton's Laws explains why poor backward friction ruined his forward start?",
                    options = listOf(
                        "Law of Gravitational Cooling",
                        "Newton's Third Law (Action–Reaction): without solid backward push against the blocks, there is weak equal-and-opposite forward reaction force",
                        "2nd Class Lever Rule",
                        "Inverted-U Law"
                    ),
                    correctIndex = 1,
                    explanation = "Pushing backward against fixed blocks triggers an equal forward reaction propelling the sprinter; slipping wastes that force."
                ),
                QuizQuestion(
                    id = "pe_s4_t1_q5",
                    scenario = "At half-time in a school football match, Team X leads 1–0, yet their midfielders are exhausted because Team Y's 5 midfielders outnumber Team X's 4-4-2 central duo and control possession.",
                    question = "Which tactical adjustment can Team X's coach make at half-time to regain midfield balance?",
                    options = listOf(
                        "Remove the goalkeeper",
                        "Shift from 4-4-2 into a 4-5-1 or 3-5-2 shape, adding a fifth midfielder to press centrally and guard the 1–0 lead",
                        "Tell defenders never to cross halfway",
                        "Play with 9 players only"
                    ),
                    correctIndex = 1,
                    explanation = "Matching central midfield numbers (4-5-1 / 3-5-2) closes passing lanes and protects tired legs."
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
                    scenario = "In the final 10 seconds of a tied school netball championship, the crowd screams wildly; the Goal Shooter panics, breathes rapidly in her upper chest, grips the ball tightly, and mutters 'Everyone will hate me if I miss!'—sending the easy shot wide.",
                    question = "According to the Inverted-U theory, what psychological state ruined her shot, and which calming routine helps?",
                    options = listOf(
                        "Under-arousal; drink triple coffee",
                        "Over-arousal / high somatic & cognitive anxiety impairing fine motor control; use slow belly breathing, positive instructional self-talk, and mental imagery",
                        "Intrinsic motivation; stop practicing",
                        "Muscular hypertrophy"
                    ),
                    correctIndex = 1,
                    explanation = "Precision shooting demands calm optimal arousal; slow breathing and positive process cues restore relaxed motor control."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q2",
                    scenario = "Comparing two pre-competition preparation states: Athlete A (playing fine Table Tennis) needs calm steady hands, while Athlete B (a Rugby prop entering the front row of a scrum) needs high energetic drive.",
                    question = "How does optimal arousal differ for Athlete A vs Athlete B?",
                    options = listOf(
                        "Both require identical extreme panic",
                        "Fine precision sports (Table Tennis) peak at LOWER calm arousal, while gross strength/power sports (Rugby scrum) perform best at HIGHER arousal",
                        "Table tennis needs high aggression; rugby needs sleepiness",
                        "Arousal never varies by sport"
                    ),
                    correctIndex = 1,
                    explanation = "Complex fine-motor skills suffer from jittery high arousal, whereas simple gross-power tasks benefit from higher energetic readiness."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q3",
                    scenario = "During a competitive football match, a striker barges shoulder-to-shoulder cleanly while shielding the ball (Player 1), whereas an angry defender kicks an opponent off the ball from behind (Player 2).",
                    question = "In sports psychology, how are Player 1's and Player 2's actions classified?",
                    options = listOf(
                        "Both are hostile aggression",
                        "Player 1 shows lawful Assertive play; Player 2 commits unlawful Hostile aggression",
                        "Both are fair sportsmanship",
                        "Player 1 is doping"
                    ),
                    correctIndex = 1,
                    explanation = "Assertive play channels vigorous legal effort toward winning the ball cleanly; hostile aggression intends harm outside rules."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q4",
                    scenario = "Two S4 school-leavers take town office jobs: James rides a bicycle 25 min each way daily and plays evening basketball twice a week, while Peter rides boda-bodas door-to-door and sits 11 hours daily watching TV after work.",
                    question = "Which long-term health risk does James's active lifestyle sharply reduce compared to Peter's?",
                    options = listOf(
                        "Malaria mosquito attraction",
                        "Non-communicable diseases (NCDs) such as hypertension, type 2 diabetes, obesity, and cardiovascular disease",
                        "Fractures from gentle cycling",
                        "Viral flu"
                    ),
                    correctIndex = 1,
                    explanation = "Consistent aerobic and muscle-strengthening activity protects blood vessels, insulin sensitivity, weight, and mood."
                ),
                QuizQuestion(
                    id = "pe_s4_t2_q5",
                    scenario = "An athlete trains faithfully only when promised cash bonuses; once her club stops paying allowances during off-season, she stops practicing completely and refuses to jog.",
                    question = "Which motivational imbalance explains why she quit immediately?",
                    options = listOf(
                        "Over-reliance on Extrinsic rewards without deep Intrinsic love of mastery and fitness",
                        "Excessive intrinsic passion",
                        "Too much mental imagery",
                        "Over-hydration"
                    ),
                    correctIndex = 0,
                    explanation = "Extrinsic prizes spark short-term effort, whereas intrinsic enjoyment of personal growth sustains lifelong commitment."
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
                    scenario = "Two football players clash heads mid-air during a district quarterfinal; Player B stumbles off looking dazed, complains of blurry vision, then asks the coach to put him back on for the final 15 minutes.",
                    question = "What mandatory safety decision must the coach and PE medic enforce?",
                    options = listOf(
                        "Give cold water and send him back immediately",
                        "Suspect concussion ('If in doubt, sit them out!')—remove him permanently from the match, monitor closely, and refer for medical assessment",
                        "Test him by heading another ball",
                        "Apply a tight bandage on his ankle"
                    ),
                    correctIndex = 1,
                    explanation = "Continuing play with a concussion risks catastrophic second-impact brain swelling; immediate removal and medical review are mandatory."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q2",
                    scenario = "During a hot midday 5,000 m race in Tororo, a runner collapses near the 4,000 m mark unconscious, yet when you tilt his chin carefully you feel steady breathing on your cheek and see his chest rising normally.",
                    question = "Following DRABC, what is your immediate safest action while waiting for clinic transport?",
                    options = listOf(
                        "Pour a litre of water straight into his unconscious mouth",
                        "Do NOT force fluids orally; place him in the side-lying Recovery Position in shade, cool skin with wet cloths, and summon urgent medical help",
                        "Start chest compressions on a breathing person",
                        "Leave him face-down in direct sun"
                    ),
                    correctIndex = 1,
                    explanation = "Never pour liquids into an unconscious casualty (choking risk); a breathing unconscious person goes into the Recovery Position with external cooling."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q3",
                    scenario = "Before hosting an inter-school Saturday tournament on two grass pitches, the Sports Master spots an unanchored portable metal goalpost wobbling in the wind and broken soda glass near a corner flag.",
                    question = "Which essential management step must happen BEFORE spectators or players step onto the pitch?",
                    options = listOf(
                        "Start kickoff early before anyone notices",
                        "Pre-activity Facility Risk Assessment—clear all glass/debris cleanly and securely anchor/peg the goalposts before play starts",
                        "Move the corner flag closer to the post",
                        "Skip the referee briefing"
                    ),
                    correctIndex = 1,
                    explanation = "Unanchored metal goalposts and broken glass are severe preventable hazards; facility inspection must clear them beforehand."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q4",
                    scenario = "A Senior 4 student excels in Biology and Physical Education, loves helping injured athletes regain joint mobility after sprains, and asks which university career pathway fits her passion best.",
                    question = "Which professional qualification and career directly blend sports science with clinical rehabilitation?",
                    options = listOf(
                        "Turnstile ticket auditing",
                        "Bachelor of Sports Science / Physiotherapy (e.g., Kyambogo or Makerere University) leading to Sports Physiotherapy",
                        "Unlicensed roadside bone-setting",
                        "Stadium catering only"
                    ),
                    correctIndex = 1,
                    explanation = "Sports Science and Physiotherapy combine exercise anatomy, biomechanics, and clinical rehab to guide injured athletes back safely."
                ),
                QuizQuestion(
                    id = "pe_s4_t3_q5",
                    scenario = "At an athletics meet, a sprinter collapses next to a fallen live electric floodlight cable sparking on wet grass.",
                    question = "Checking the very first step of DRABC, what MUST rescuers do before touching the sprinter?",
                    options = listOf(
                        "Grab his wet jersey immediately",
                        "Check 'D' (Danger)—stay clear until power is switched off or hazard isolated so you do not become a second electrocuted casualty",
                        "Pour water onto the wire",
                        "Start rescue breaths beside the live cable"
                    ),
                    correctIndex = 1,
                    explanation = "DRABC starts with Danger: never touch a casualty near live electricity or unsafe hazards until the scene is safe."
                )
            )
        )
    )
}
