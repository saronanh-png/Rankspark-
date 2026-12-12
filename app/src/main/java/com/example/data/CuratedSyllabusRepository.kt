package com.example.data

import com.example.model.ChapterInfo
import com.example.model.ChapterVideoLesson
import com.example.model.ConceptLessonSlide
import com.example.model.ExamQuestion
import com.example.model.ExamTrack
import com.example.model.Subject
import com.example.model.TrackPrepGuide
import com.example.model.WeeklyExamPlan
import java.util.Calendar

object CuratedSyllabusRepository {

    val chapters: List<ChapterInfo> = listOf(
        // ==================== CLASS 11 PHYSICS ====================
        ChapterInfo(
            id = "phy11_laws_motion",
            classLevel = 11,
            subject = Subject.PHYSICS,
            title = "Laws of Motion & Work Energy",
            syllabusSummary = "Newton's laws, impulse, friction, banking of roads, work-energy theorem & collisions.",
            studyNotes = listOf(
                "Impulse J = F_avg × Δt = Δp (change in linear momentum).",
                "Maximum safe speed on a banked road with friction: v_max = √[Rg(μ + tan θ)/(1 − μ tan θ)].",
                "Work-Energy Theorem: W_net = ΔK = ½mv² − ½mu² holds for both conservative and non-conservative forces.",
                "In elastic 1D collision of equal masses, velocities exchange completely."
            ),
            pyqWeightage = "Class 11 • Very High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "phy11_gravitation_thermo",
            classLevel = 11,
            subject = Subject.PHYSICS,
            title = "Gravitation & Thermodynamics",
            syllabusSummary = "Kepler's laws, escape velocity, orbital speed, First & Second Laws of Thermodynamics, Carnot engine.",
            studyNotes = listOf(
                "Variation of g with altitude h (h ≪ R): g' = g(1 − 2h/R); with depth d: g' = g(1 − d/R).",
                "Escape velocity v_e = √(2GM/R) = √2 × v_orbital (at surface).",
                "First Law: ΔQ = ΔU + ΔW where ΔU = nC_vΔT depends only on temperature for an ideal gas.",
                "Carnot efficiency η = 1 − T_cold / T_hot (temperatures strictly in Kelvin)."
            ),
            pyqWeightage = "Class 11 • High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 11 CHEMISTRY ====================
        ChapterInfo(
            id = "chem11_atomic_bonding",
            classLevel = 11,
            subject = Subject.CHEMISTRY,
            title = "Atomic Structure & Chemical Bonding",
            syllabusSummary = "Quantum numbers, Heisenberg uncertainty, VSEPR theory, hybridization & Molecular Orbital Theory.",
            studyNotes = listOf(
                "Orbital angular momentum = √[l(l + 1)] h/(2π); total nodes = n − 1 (radial = n − l − 1, angular = l).",
                "Bond Order (MOT) = ½(N_b − N_a); paramagnetic species have unpaired electrons (e.g., O₂ has 2 unpaired e⁻).",
                "VSEPR shapes: sp³d (trigonal bipyramidal, SF₄ is see-saw), sp³d² (octahedral, XeF₄ is square planar).",
                "Higher bond order implies shorter bond length and higher bond dissociation enthalpy."
            ),
            pyqWeightage = "Class 11 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "chem11_goc_hydrocarbons",
            classLevel = 11,
            subject = Subject.CHEMISTRY,
            title = "General Organic Chemistry & Hydrocarbons",
            syllabusSummary = "Inductive/resonance effects, carbocation stability, Markovnikov addition, ozonolysis & aromaticity.",
            studyNotes = listOf(
                "Carbocation & free radical stability: 3° > 2° > 1° > CH₃⁺ (stabilized by hyperconjugation and +I).",
                "Hückel aromaticity rule: Cyclic, planar, fully conjugated with (4n + 2) π electrons.",
                "Markovnikov rule: H⁺ adds to the alkene carbon with more hydrogens; peroxide effect reverses HBr addition only.",
                "Reductive ozonolysis (O₃ / Zn-H₂O) cleaves C=C into aldehydes/ketones."
            ),
            pyqWeightage = "Class 11 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 11 MATHEMATICS ====================
        ChapterInfo(
            id = "math11_complex_seq",
            classLevel = 11,
            subject = Subject.MATHEMATICS,
            title = "Complex Numbers, Quadratics & Series",
            syllabusSummary = "Argand plane, De Moivre's theorem, roots of quadratic equations, AP/GP/AM-GM inequality.",
            studyNotes = listOf(
                "Cube roots of unity: 1 + ω + ω² = 0 and ω³ = 1; modulus |z₁z₂| = |z₁||z₂|.",
                "For ax² + bx + c = 0, sum of roots = −b/a, product = c/a; real roots require D = b² − 4ac ≥ 0.",
                "AM ≥ GM ≥ HM for positive real numbers (equality holds when all numbers are equal).",
                "Sum of infinite GP (|r| < 1): S_∞ = a / (1 − r)."
            ),
            pyqWeightage = "Class 11 • High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "math11_trig_conics",
            classLevel = 11,
            subject = Subject.MATHEMATICS,
            title = "Trigonometry & Conic Sections",
            syllabusSummary = "Compound angles, trig equations, straight lines, circle tangents, parabola, ellipse & hyperbola.",
            studyNotes = listOf(
                "sin(A ± B) = sin A cos B ± cos A sin B; cos 2θ = cos²θ − sin²θ = 1 − 2sin²θ.",
                "Distance of point (x₁, y₁) from line ax + by + c = 0 is |ax₁ + by₁ + c| / √(a² + b²).",
                "Parabola y² = 4ax: focus (a, 0), directrix x = −a, latus rectum length = 4a.",
                "Ellipse x²/a² + y²/b² = 1 (a > b): eccentricity e = √(1 − b²/a²), latus rectum = 2b²/a."
            ),
            pyqWeightage = "Class 11 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 11 BIOLOGY ====================
        ChapterInfo(
            id = "bio11_cell_biomolecules",
            classLevel = 11,
            subject = Subject.BIOLOGY,
            title = "Cell Structure & Biomolecules",
            syllabusSummary = "Prokaryotic vs eukaryotic organelles, fluid mosaic model, enzymes, amino acids & nucleic acids.",
            studyNotes = listOf(
                "70S ribosomes (50S + 30S) are found in prokaryotes, mitochondria, and chloroplasts; 80S in eukaryotic cytoplasm.",
                "Fluid Mosaic Model (Singer & Nicolson): quasi-fluid lipid bilayer allows lateral movement of proteins.",
                "Enzymes lower activation energy without changing ΔG; competitive inhibitors increase K_m while V_max stays same.",
                "Peptide bonds join amino acids; phosphodiester bonds join nucleotides in DNA/RNA."
            ),
            pyqWeightage = "Class 11 • Very High (4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "bio11_plant_human_phys",
            classLevel = 11,
            subject = Subject.BIOLOGY,
            title = "Photosynthesis & Human Breathing/Circulation",
            syllabusSummary = "C3 vs C4 cycle, chemiosmotic ATP synthesis, Bohr effect, ECG waves & cardiac cycle.",
            studyNotes = listOf(
                "In C4 plants (maize, sugarcane), Kranz anatomy prevents photorespiration; primary CO₂ acceptor is PEP.",
                "Oxygen dissociation curve is sigmoid; high pCO₂, high H⁺ (low pH), and high temp shift it right (Bohr effect).",
                "ECG waves: P = atrial depolarization, QRS = ventricular depolarization, T = ventricular repolarization.",
                "Stroke volume (~70 mL) × Heart rate (~72/min) ≈ Cardiac Output (~5 L/min)."
            ),
            pyqWeightage = "Class 11 • Very High (4-5 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_11, ExamTrack.NEET, ExamTrack.CET)
        ),

        // ==================== CLASS 12 PHYSICS ====================
        ChapterInfo(
            id = "phy_electrostatics",
            classLevel = 12,
            subject = Subject.PHYSICS,
            title = "Electrostatics & Capacitance",
            syllabusSummary = "Coulomb's law, Gauss's theorem, electric dipole, potential & parallel plate capacitors.",
            studyNotes = listOf(
                "Gauss's Law: Φ = ∮ E·dA = q_enclosed / ε₀ (independent of Gaussian surface shape).",
                "Electric field on axial line of short dipole = 2kp/r³; equatorial line = kp/r³ (opposite to p).",
                "Parallel plate capacitor with dielectric: C = Kε₀A/d; energy stored U = ½CV² = Q²/(2C).",
                "Inside a hollow charged conductor, E = 0 and potential V = kQ/R is constant."
            ),
            pyqWeightage = "Class 12 • High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "phy_current_electricity",
            classLevel = 12,
            subject = Subject.PHYSICS,
            title = "Current Electricity",
            syllabusSummary = "Drift velocity, Ohm's law, Kirchhoff's rules, Wheatstone bridge & potentiometer.",
            studyNotes = listOf(
                "Drift velocity v_d = eEτ/m; current I = n e A v_d.",
                "When wire is stretched to n times length at constant volume, R_new = n² R.",
                "Kirchhoff's junction rule (ΣI = 0) conserves charge; loop rule (ΣΔV = 0) conserves energy.",
                "Balanced Wheatstone / Meter Bridge: P/Q = R/S ⇒ X = R·l/(100 − l)."
            ),
            pyqWeightage = "Class 12 • Very High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "phy_magnetism_emi",
            classLevel = 12,
            subject = Subject.PHYSICS,
            title = "Moving Charges & Magnetism",
            syllabusSummary = "Biot-Savart law, Ampere's circuital law, Lorentz force, cyclotron & moving coil galvanometer.",
            studyNotes = listOf(
                "Magnetic force F = q(v × B) is always perpendicular to velocity, so work done by magnetic field is zero.",
                "Cyclotron circular radius r = mv/(qB) = √(2mK)/(qB); time period T = 2πm/(qB) is independent of speed.",
                "Field inside a long solenoid: B = μ₀nI; force per unit length between parallel currents = μ₀I₁I₂/(2πd).",
                "Galvanometer to ammeter: connect low shunt S = I_g G / (I − I_g) in parallel."
            ),
            pyqWeightage = "Class 12 • High (2 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "phy_optics_modern",
            classLevel = 12,
            subject = Subject.PHYSICS,
            title = "Ray Optics & Dual Nature",
            syllabusSummary = "Lens maker's formula, prism refraction, photoelectric effect, de Broglie wavelength & Bohr model.",
            studyNotes = listOf(
                "Lens Maker's formula: 1/f = (μ_rel − 1)(1/R₁ − 1/R₂); immersing in water increases focal length.",
                "Einstein's photoelectric equation: K_max = hν − φ₀ (depends on frequency, not intensity).",
                "de Broglie wavelength for accelerated electron: λ ≈ 12.27 / √V Å.",
                "Bohr H-atom: radius r_n ∝ n², speed v_n ∝ 1/n, total energy E_n = −13.6/n² eV."
            ),
            pyqWeightage = "Class 12 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 12 CHEMISTRY ====================
        ChapterInfo(
            id = "chem_solutions_electro",
            classLevel = 12,
            subject = Subject.CHEMISTRY,
            title = "Solutions & Electrochemistry",
            syllabusSummary = "Raoult's law, colligative properties, Nernst equation, Kohlrausch law & conductance.",
            studyNotes = listOf(
                "Colligative properties (ΔT_b, ΔT_f, π) depend on solute particle count (van't Hoff factor i).",
                "Nernst Equation at 298 K: E_cell = E°_cell − (0.0591/n) log Q; ΔG° = −nFE°_cell.",
                "Kohlrausch's Law: Λ°_m = ν₊λ°₊ + ν₋λ°₋ (useful for weak electrolytes).",
                "Faraday's Law: 1 Faraday (96,500 C) deposits 1 gram-equivalent."
            ),
            pyqWeightage = "Class 12 • High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "chem_kinetics_thermo",
            classLevel = 12,
            subject = Subject.CHEMISTRY,
            title = "Chemical Kinetics & Equilibrium",
            syllabusSummary = "Order of reaction, Arrhenius equation, half-life, Le Chatelier principle & pH buffers.",
            studyNotes = listOf(
                "Zero-order: [R] = [R]₀ − kt, t₁/₂ = [R]₀/(2k); First-order: t₁/₂ = 0.693/k (independent of [R]₀).",
                "Unit of rate constant k for nth order: (mol L⁻¹)^(1−n) s⁻¹.",
                "Arrhenius equation: k = A e^(−E_a/RT); catalyst lowers E_a equally for forward and reverse steps.",
                "Le Chatelier: exothermic synthesis favors lower temperature and higher pressure if Δn_g < 0."
            ),
            pyqWeightage = "Class 12 • High (2 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "chem_coordination",
            classLevel = 12,
            subject = Subject.CHEMISTRY,
            title = "Coordination Compounds",
            syllabusSummary = "Werner's theory, IUPAC nomenclature, CFT splitting, hybridization & magnetic moment.",
            studyNotes = listOf(
                "Strong field ligands (CN⁻, CO, en) cause spin pairing (Δ₀ > P); weak field (F⁻, Cl⁻) give high spin.",
                "Spin-only magnetic moment μ = √[n(n + 2)] BM where n = number of unpaired electrons.",
                "In octahedral CFT, t₂g (d_xy, d_yz, d_xz) is lower in energy than e_g (d_x²-y², d_z²).",
                "Ambidentate ligands like NO₂⁻, SCN⁻, CN⁻ cause linkage isomerism."
            ),
            pyqWeightage = "Class 12 • Very High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "chem_organic_carbonyls",
            classLevel = 12,
            subject = Subject.CHEMISTRY,
            title = "Aldehydes, Ketones & Amines",
            syllabusSummary = "Aldol condensation, Cannizzaro reaction, nucleophilic addition, basicity & diazotization.",
            studyNotes = listOf(
                "Aldehydes with α-H undergo Aldol condensation; aldehydes without α-H (HCHO, C₆H₅CHO) undergo Cannizzaro.",
                "Tollens' reagent (silver mirror) and Fehling's test distinguish aldehydes from ketones.",
                "Aqueous methylamine basicity order: (CH₃)₂NH > CH₃NH₂ > (CH₃)₃N > NH₃.",
                "Carbylamine test (CHCl₃ + KOH) is positive ONLY for primary amines (1°)."
            ),
            pyqWeightage = "Class 12 • Very High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 12 MATHEMATICS ====================
        ChapterInfo(
            id = "math_calculus_diff",
            classLevel = 12,
            subject = Subject.MATHEMATICS,
            title = "Continuity, Differentiation & AOD",
            syllabusSummary = "Chain rule, maxima-minima, rate of change, tangents & monotonicity.",
            studyNotes = listOf(
                "Continuity at x = c requires lim(x→c⁻) f(x) = lim(x→c⁺) f(x) = f(c).",
                "Logarithmic differentiation for y = [f(x)]^g(x): take ln both sides before differentiating.",
                "Strictly increasing when f'(x) > 0; local minimum when f'(c) = 0 and f''(c) > 0.",
                "Normal slope at (x₁, y₁) is −1 / (dy/dx)."
            ),
            pyqWeightage = "Class 12 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "math_integration",
            classLevel = 12,
            subject = Subject.MATHEMATICS,
            title = "Definite & Indefinite Integrals",
            syllabusSummary = "Integration by parts, King's property, area under curves & differential equations.",
            studyNotes = listOf(
                "Standard form: ∫ e^x [f(x) + f'(x)] dx = e^x f(x) + C.",
                "King's Property: ∫_a^b f(x) dx = ∫_a^b f(a + b − x) dx.",
                "Symmetric limits: ∫_{-a}^a f(x) dx = 0 if f(−x) = −f(x) (odd function).",
                "Degree of differential equation is defined only when it is a polynomial in derivatives."
            ),
            pyqWeightage = "Class 12 • Very High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "math_vectors_3d",
            classLevel = 12,
            subject = Subject.MATHEMATICS,
            title = "Vectors & 3D Geometry",
            syllabusSummary = "Dot & cross product, scalar triple product, shortest distance between skew lines & planes.",
            studyNotes = listOf(
                "Dot product a·b = |a||b|cos θ (zero for orthogonal vectors); cross product |a×b| = |a||b|sin θ.",
                "Direction cosines (l, m, n) satisfy l² + m² + n² = 1.",
                "Scalar projection of a on b = (a · b) / |b|.",
                "Shortest distance between skew lines r = a₁ + λb₁ and r = a₂ + μb₂ is |(a₂ − a₁)·(b₁ × b₂)| / |b₁ × b₂|."
            ),
            pyqWeightage = "Class 12 • High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.JEE, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "math_matrices_prob",
            classLevel = 12,
            subject = Subject.MATHEMATICS,
            title = "Matrices, Determinants & Probability",
            syllabusSummary = "Adjoint, inverse, system of linear equations, Bayes' theorem & binomial distribution.",
            studyNotes = listOf(
                "For n×n matrix A: |adj A| = |A|^(n−1) and |kA| = k^n |A|.",
                "A⁻¹ = (adj A)/|A| exists iff |A| ≠ 0 (non-singular).",
                "Skew-symmetric matrix of odd order always has determinant 0.",
                "Conditional probability: P(A ∩ B) = P(A) P(B|A); Bayes' theorem updates posterior probability."
            ),
            pyqWeightage = "Class 12 • High (2-3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.JEE, ExamTrack.CET)
        ),

        // ==================== CLASS 12 BIOLOGY ====================
        ChapterInfo(
            id = "bio_genetics",
            classLevel = 12,
            subject = Subject.BIOLOGY,
            title = "Molecular Basis of Inheritance",
            syllabusSummary = "DNA replication, transcription, genetic code, Lac operon & Human Genome Project.",
            studyNotes = listOf(
                "Chargaff's rule for dsDNA: [A] = [T] and [G] = [C]; A + G = T + C.",
                "DNA polymerase synthesizes ONLY in 5' → 3'; Okazaki fragments form on the lagging strand.",
                "Start codon AUG codes for Methionine; UAA, UAG, UGA are stop codons.",
                "Lac Operon: lacZ (β-galactosidase), lacY (permease), lacA (transacetylase); induced by allolactose."
            ),
            pyqWeightage = "Class 12 • Very High (4-5 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "bio_cell_cycle",
            classLevel = 12,
            subject = Subject.BIOLOGY,
            title = "Cell Cycle & Cell Division",
            syllabusSummary = "Interphase checkpoints, mitosis stages, meiosis I prophase substages & crossing over.",
            studyNotes = listOf(
                "S phase doubles DNA content (2C → 4C) while chromosome number (2n) remains constant.",
                "Prophase I sequence: Leptotene → Zygotene (synapsis) → Pachytene (crossing over) → Diplotene (chiasmata) → Diakinesis.",
                "Metaphase alignment at equatorial plate is ideal for chromosome morphology study.",
                "Centromere splits in mitotic Anaphase and meiotic Anaphase II (NOT Anaphase I)."
            ),
            pyqWeightage = "Class 12 • Very High (3-4 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "bio_biotech",
            classLevel = 12,
            subject = Subject.BIOLOGY,
            title = "Biotechnology & Applications",
            syllabusSummary = "Restriction enzymes, pBR322 cloning vector, PCR amplification, Bt crops & gene therapy.",
            studyNotes = listOf(
                "EcoRI cuts palindromic 5'-GAATTC-3' between G and A to generate sticky ends.",
                "PCR steps: Denaturation (~94°C) → Annealing → Extension (using thermostable Taq polymerase).",
                "Gel electrophoresis separates DNA by size toward anode; visualized with ethidium bromide under UV.",
                "First gene therapy (1990) treated ADA deficiency; Cry IAc/IIAb target cotton bollworms."
            ),
            pyqWeightage = "Class 12 • High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.CET)
        ),
        ChapterInfo(
            id = "bio_human_physio",
            classLevel = 12,
            subject = Subject.BIOLOGY,
            title = "Human Reproduction & Immunity",
            syllabusSummary = "Gametogenesis, menstrual cycle hormones, active vs passive immunity & ELISA.",
            studyNotes = listOf(
                "1 primary spermatocyte gives 4 spermatozoa; 1 primary oocyte gives 1 ovum + polar bodies.",
                "LH surge around day 14 triggers ovulation of secondary oocyte.",
                "Colostrum provides passive immunity via secretory IgA; IgE mediates allergic responses.",
                "ELISA detects HIV antigens/antibodies via enzyme-linked antigen-antibody reaction."
            ),
            pyqWeightage = "Class 12 • High (3 Qs/yr)",
            tracks = listOf(ExamTrack.CLASS_12, ExamTrack.BOARD_12, ExamTrack.NEET, ExamTrack.CET)
        )
    )

    fun chapterCountFor(track: ExamTrack): Int = chapters.count { track in it.tracks }

    fun chaptersFor(
        track: ExamTrack,
        subject: Subject,
        classFilter: Int? = null
    ): List<ChapterInfo> = chapters.filter { ch ->
        ch.subject == subject &&
            track in ch.tracks &&
            (classFilter == null || ch.classLevel == classFilter)
    }

    fun currentIsoWeekKey(offsetWeeks: Int = 0): String {
        val cal = Calendar.getInstance()
        cal.firstDayOfWeek = Calendar.MONDAY
        cal.minimalDaysInFirstWeek = 4
        if (offsetWeeks != 0) {
            cal.add(Calendar.WEEK_OF_YEAR, offsetWeeks)
        }
        val year = cal.get(Calendar.YEAR)
        val week = cal.get(Calendar.WEEK_OF_YEAR)
        return "%04d-W%02d".format(year, week)
    }

    fun weeklyPlansFor(track: ExamTrack, completedWeekKey: String): List<WeeklyExamPlan> {
        val trackChapters = chapters.filter { track in it.tracks }
        if (trackChapters.isEmpty()) return emptyList()

        val cal = Calendar.getInstance()
        cal.firstDayOfWeek = Calendar.MONDAY
        cal.minimalDaysInFirstWeek = 4
        val baseWeek = cal.get(Calendar.WEEK_OF_YEAR)

        return (0..2).map { offset ->
            val key = currentIsoWeekKey(offset)
            val idx = (baseWeek + offset) % trackChapters.size
            val chapter = trackChapters[idx]
            val label = when (offset) {
                0 -> "This Week • ${key.substringAfter("-")}"
                1 -> "Next Week • ${key.substringAfter("-")}"
                else -> "Week +2 • ${key.substringAfter("-")}"
            }
            WeeklyExamPlan(
                weekKey = key,
                weekLabel = label,
                track = track,
                subject = chapter.subject,
                chapter = chapter,
                completed = (offset == 0 && completedWeekKey == key)
            )
        }
    }

    fun questionsForChapter(chapterId: String, track: ExamTrack): List<ExamQuestion> {
        val base = curatedBank[chapterId].orEmpty()
        if (base.isNotEmpty()) return base
        val chapter = chapters.firstOrNull { it.id == chapterId } ?: return emptyList()
        return curatedBank.values.flatten()
            .filter { it.subject == chapter.subject }
            .take(5)
    }

    fun prepGuideFor(track: ExamTrack): TrackPrepGuide = when (track) {
        ExamTrack.BOARD_12 -> TrackPrepGuide(
            track = track,
            overview = "12th Board tests conceptual clarity, neat derivations, labeled diagrams, and NCERT textbook problem mastery.",
            syllabusSplit = "100% Class 12 NCERT Syllabus • Subject-wise theory + MCQ + assertion-reason blueprint",
            examStrategy = "Write formulas first, show substitution with SI units, and revise NCERT solved examples and in-text questions.",
            scoreTargetTip = "No negative marking (+1/0): Attempt every question after eliminating distractors."
        )
        ExamTrack.CLASS_11 -> TrackPrepGuide(
            track = track,
            overview = "Class 11 builds the core foundation for Class 12 Boards, NEET, JEE, and CET—especially Mechanics, Thermodynamics, GOC, Trig & Cell Biology.",
            syllabusSplit = "100% Class 11 NCERT Foundation • School unit tests, half-yearly & annual exam readiness",
            examStrategy = "Master free-body diagrams, mole concept stoichiometry, trig identities, and biological pathways before rushing speed.",
            scoreTargetTip = "Strong Class 11 fundamentals account for ~45% of NEET & JEE entrance questions."
        )
        ExamTrack.CLASS_12 -> TrackPrepGuide(
            track = track,
            overview = "Class 12 Term & Pre-Board prep focuses on Electrostatics, Optics, Coordination Chemistry, Calculus & Molecular Genetics.",
            syllabusSplit = "100% Class 12 Chapters • Unit tests, Pre-Board mocks & chapter drills",
            examStrategy = "Pair daily syllabus reading with chapter tests and bookmark tricky derivations for weekend revision.",
            scoreTargetTip = "Focus on high-weightage units first: Calculus, Optics, Electrostatics, Carbonyls & Genetics."
        )
        ExamTrack.NEET -> TrackPrepGuide(
            track = track,
            overview = "NEET UG rewards near-total NCERT mastery in Biology (50% weightage) plus fast, accurate formula application in Physics and Chemistry.",
            syllabusSplit = "Class 11 (~45%) + Class 12 (~55%) NCERT Physics, Chemistry & Biology",
            examStrategy = "Read every NCERT diagram, table, and exception; avoid guessing blindly because wrong answers cost -1 mark.",
            scoreTargetTip = "Marking (+4 / -1): Skip only if you cannot eliminate 2 options; target 90%+ accuracy."
        )
        ExamTrack.JEE -> TrackPrepGuide(
            track = track,
            overview = "JEE Main tests multi-concept numerical problem-solving, algebraic precision, and deep understanding across Physics, Chemistry & Mathematics.",
            syllabusSplit = "Class 11 + Class 12 PCM • Balanced conceptual, derivation & numerical problems",
            examStrategy = "Verify units/dimensions, check boundary cases, and practice time-boxed numerical sets under +4/-1 discipline.",
            scoreTargetTip = "Marking (+4 / -1): Accuracy beats blind attempts; solve high-confidence Chemistry & Physics first."
        )
        ExamTrack.CET -> TrackPrepGuide(
            track = track,
            overview = "State CET is a high-speed, zero-negative-marking exam where formula recall and 45-second shortcuts give you a massive rank edge.",
            syllabusSplit = "Class 11 core weightage + Class 12 full syllabus (PCMB)",
            examStrategy = "Memorize direct standard results (e.g., R ∝ L², King's integral property, orbital ratios) and attempt every question.",
            scoreTargetTip = "No negative marking (+1/0): Never leave any question unanswered—use elimination on tough ones."
        )
    }

    fun videoLessonFor(chapter: ChapterInfo, track: ExamTrack): ChapterVideoLesson {
        val sampleQ = questionsForChapter(chapter.id, track).firstOrNull()
        val guide = prepGuideFor(track)
        val notes = chapter.studyNotes
        val note1 = notes.getOrNull(0) ?: chapter.syllabusSummary
        val note2 = notes.getOrNull(1) ?: guide.examStrategy
        val note3 = notes.getOrNull(2) ?: guide.syllabusSplit
        val note4 = notes.getOrNull(3) ?: guide.scoreTargetTip

        val slides = buildList {
            add(
                ConceptLessonSlide(
                    sceneLabel = "Scene 1 of 4 • Concept Overview",
                    title = "${chapter.title} (${track.displayName})",
                    keyPoints = listOf(
                        "Scope: Class ${chapter.classLevel} ${chapter.subject.label} • ${chapter.pyqWeightage}",
                        chapter.syllabusSummary,
                        guide.overview
                    ),
                    formulaHighlight = guide.syllabusSplit,
                    examTip = guide.examStrategy
                )
            )
            add(
                ConceptLessonSlide(
                    sceneLabel = "Scene 2 of 4 • Core Formulas & Laws",
                    title = "Essential Rules to Remember",
                    keyPoints = listOf(note1, note2),
                    formulaHighlight = note1,
                    examTip = "Write this rule down cleanly and check SI units before substituting values."
                )
            )
            add(
                ConceptLessonSlide(
                    sceneLabel = "Scene 3 of 4 • Deep Dive & Shortcuts",
                    title = "High-Yield Application Tricks",
                    keyPoints = listOf(note3, note4),
                    formulaHighlight = note3,
                    examTip = guide.scoreTargetTip
                )
            )
            if (sampleQ != null) {
                val answerLetter = ('A' + sampleQ.correctIndex)
                val answerText = sampleQ.options.getOrElse(sampleQ.correctIndex) { "" }
                add(
                    ConceptLessonSlide(
                        sceneLabel = "Scene 4 of 4 • Solved PYQ Walkthrough",
                        title = sampleQ.pyqTag ?: "${track.shortLabel} Pattern Example",
                        keyPoints = listOf(
                            "Q: ${sampleQ.questionText}",
                            "Correct Answer: $answerLetter. $answerText",
                            "Step-by-Step Solution: ${sampleQ.explanation}"
                        ),
                        formulaHighlight = "Key Idea: ${sampleQ.conceptHint.ifBlank { chapter.title }}",
                        examTip = "After finishing this video walkthrough, take the ${chapter.title} test to lock in your understanding."
                    )
                )
            }
        }

        val searchQuery = "${track.displayName} Class ${chapter.classLevel} ${chapter.subject.label} ${chapter.title} full lecture"
        return ChapterVideoLesson(
            chapter = chapter,
            track = track,
            durationLabel = "${slides.size} min Interactive + Video",
            slides = slides,
            youtubeSearchQuery = searchQuery
        )
    }

    private val curatedBank: Map<String, List<ExamQuestion>> = mapOf(
        // CLASS 11 QUESTIONS
        "phy11_laws_motion" to listOf(
            ExamQuestion(
                id = "p11_lm_1",
                subject = Subject.PHYSICS,
                chapterName = "Laws of Motion & Work Energy",
                questionText = "A ball of mass 0.2 kg moving at 15 m/s strikes a wall perpendicularly and rebounds with the same speed. What is the magnitude of impulse imparted to the ball?",
                options = listOf("3 N·s", "6 N·s", "0 N·s", "1.5 N·s"),
                correctIndex = 1,
                explanation = "Impulse J = Δp = m(v − (−u)) = 0.2 × (15 − (−15)) = 0.2 × 30 = 6 N·s.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Impulse = change in momentum"
            ),
            ExamQuestion(
                id = "p11_lm_2",
                subject = Subject.PHYSICS,
                chapterName = "Laws of Motion & Work Energy",
                questionText = "A body of mass 2 kg moves under a force so that its velocity changes from 3 m/s to 5 m/s. The net work done on the body is:",
                options = listOf("8 J", "16 J", "25 J", "4 J"),
                correctIndex = 1,
                explanation = "By work-energy theorem, W = ΔK = ½m(v² − u²) = ½ × 2 × (25 − 9) = 16 J.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Work-Energy Theorem"
            ),
            ExamQuestion(
                id = "p11_lm_3",
                subject = Subject.PHYSICS,
                chapterName = "Laws of Motion & Work Energy",
                questionText = "A block of mass 5 kg rests on a rough horizontal table with coefficient of static friction μ_s = 0.4. What horizontal force is just sufficient to slide it? (g = 10 m/s²)",
                options = listOf("10 N", "20 N", "40 N", "50 N"),
                correctIndex = 1,
                explanation = "Limiting friction f_max = μ_s N = μ_s mg = 0.4 × 5 × 10 = 20 N.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Limiting static friction"
            ),
            ExamQuestion(
                id = "p11_lm_4",
                subject = Subject.PHYSICS,
                chapterName = "Laws of Motion & Work Energy",
                questionText = "In a head-on elastic collision between two bodies of equal mass, if the second body is initially at rest, after collision:",
                options = listOf(
                    "Both move together at half speed",
                    "The first stops and the second moves with the first's initial velocity",
                    "Both bounce back with equal speed",
                    "Kinetic energy is halved"
                ),
                correctIndex = 1,
                explanation = "In a 1D elastic collision of equal masses, the colliding bodies exchange their velocities.",
                pyqTag = "JEE Main & Class 11",
                conceptHint = "Elastic collision equal mass"
            ),
            ExamQuestion(
                id = "p11_lm_5",
                subject = Subject.PHYSICS,
                chapterName = "Laws of Motion & Work Energy",
                questionText = "A car negotiates a frictionless banked curve of radius R banked at angle θ. The optimum speed without relying on friction is:",
                options = listOf("√(Rg sin θ)", "√(Rg tan θ)", "√(Rg cos θ)", "Rg tan θ"),
                correctIndex = 1,
                explanation = "Horizontal component N sin θ = mv²/R and N cos θ = mg, giving v = √(Rg tan θ).",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "Banked road optimum speed"
            )
        ),
        "phy11_gravitation_thermo" to listOf(
            ExamQuestion(
                id = "p11_gt_1",
                subject = Subject.PHYSICS,
                chapterName = "Gravitation & Thermodynamics",
                questionText = "The escape velocity from Earth's surface is 11.2 km/s. What is the escape velocity from a planet having twice the mass and twice the radius of Earth?",
                options = listOf("22.4 km/s", "11.2 km/s", "5.6 km/s", "15.8 km/s"),
                correctIndex = 1,
                explanation = "v_e = √(2GM/R). Since both M and R double, the ratio M/R stays unchanged, so v_e remains 11.2 km/s.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Escape velocity M/R scaling"
            ),
            ExamQuestion(
                id = "p11_gt_2",
                subject = Subject.PHYSICS,
                chapterName = "Gravitation & Thermodynamics",
                questionText = "At what depth below Earth's surface does the acceleration due to gravity become half of its surface value? (Radius of Earth = R)",
                options = listOf("R / 4", "R / 2", "R / 3", "3R / 4"),
                correctIndex = 1,
                explanation = "g_d = g(1 − d/R). Setting g/2 = g(1 − d/R) gives d/R = 1/2 ⇒ d = R/2.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Gravity variation with depth"
            ),
            ExamQuestion(
                id = "p11_gt_3",
                subject = Subject.PHYSICS,
                chapterName = "Gravitation & Thermodynamics",
                questionText = "A Carnot engine operates between a source at 600 K and a sink at 300 K. Its maximum efficiency is:",
                options = listOf("25%", "50%", "75%", "100%"),
                correctIndex = 1,
                explanation = "η = 1 − T₂/T₁ = 1 − 300/600 = 0.5 = 50%.",
                pyqTag = "JEE & NEET PYQ",
                conceptHint = "Carnot efficiency"
            ),
            ExamQuestion(
                id = "p11_gt_4",
                subject = Subject.PHYSICS,
                chapterName = "Gravitation & Thermodynamics",
                questionText = "In an isothermal expansion of an ideal gas, which quantity remains constant?",
                options = listOf("Pressure", "Internal Energy U", "Volume", "Work done"),
                correctIndex = 1,
                explanation = "For an ideal gas, internal energy U depends solely on absolute temperature T. In an isothermal process ΔT = 0, so ΔU = 0.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Isothermal ΔU = 0"
            ),
            ExamQuestion(
                id = "p11_gt_5",
                subject = Subject.PHYSICS,
                chapterName = "Gravitation & Thermodynamics",
                questionText = "Kepler's second law (equal areas swept in equal times) is a direct consequence of conservation of:",
                options = listOf("Linear momentum", "Angular momentum", "Mechanical energy only", "Mass"),
                correctIndex = 1,
                explanation = "Areal velocity dA/dt = L/(2m) is constant because gravitational force is central (zero torque), conserving angular momentum L.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "Kepler's 2nd law"
            )
        ),
        "chem11_atomic_bonding" to listOf(
            ExamQuestion(
                id = "c11_ab_1",
                subject = Subject.CHEMISTRY,
                chapterName = "Atomic Structure & Chemical Bonding",
                questionText = "How many radial nodes are present in a 3p orbital?",
                options = listOf("0", "1", "2", "3"),
                correctIndex = 1,
                explanation = "Number of radial nodes = n − l − 1. For 3p, n = 3 and l = 1, so radial nodes = 3 − 1 − 1 = 1.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Radial nodes = n - l - 1"
            ),
            ExamQuestion(
                id = "c11_ab_2",
                subject = Subject.CHEMISTRY,
                chapterName = "Atomic Structure & Chemical Bonding",
                questionText = "According to Molecular Orbital Theory, which of the following diatomic species is paramagnetic?",
                options = listOf("N₂", "CO", "O₂", "F₂"),
                correctIndex = 2,
                explanation = "O₂ has 16 electrons with two unpaired electrons in degenerate π*2p orbitals, making it paramagnetic.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "MOT unpaired electrons"
            ),
            ExamQuestion(
                id = "c11_ab_3",
                subject = Subject.CHEMISTRY,
                chapterName = "Atomic Structure & Chemical Bonding",
                questionText = "What is the hybridization of the central atom and shape of XeF₄?",
                options = listOf(
                    "sp³, tetrahedral",
                    "sp³d², square planar",
                    "dsp², square planar",
                    "sp³d, see-saw"
                ),
                correctIndex = 1,
                explanation = "Xe in XeF₄ has 4 bond pairs + 2 lone pairs (steric number 6 ⇒ sp³d²), giving a square planar geometry.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "VSEPR steric number 6"
            ),
            ExamQuestion(
                id = "c11_ab_4",
                subject = Subject.CHEMISTRY,
                chapterName = "Atomic Structure & Chemical Bonding",
                questionText = "Which set of quantum numbers (n, l, m, s) is NOT permissible for an electron?",
                options = listOf(
                    "(3, 2, −2, +½)",
                    "(4, 0, 0, −½)",
                    "(2, 2, 0, +½)",
                    "(3, 1, +1, −½)"
                ),
                correctIndex = 2,
                explanation = "Azimuthal quantum number l ranges from 0 to n − 1. For n = 2, l cannot equal 2.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Quantum number limits"
            ),
            ExamQuestion(
                id = "c11_ab_5",
                subject = Subject.CHEMISTRY,
                chapterName = "Atomic Structure & Chemical Bonding",
                questionText = "Among LiCl, BeCl₂, BCl₃, and CCl₄, which compound has the highest covalent character according to Fajan's rules?",
                options = listOf("LiCl", "BeCl₂", "BCl₃", "CCl₄"),
                correctIndex = 3,
                explanation = "Higher positive oxidation state (+4 on C) and smaller cation size maximize polarizing power, making CCl₄ most covalent.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "Fajan's rule polarization"
            )
        ),
        "chem11_goc_hydrocarbons" to listOf(
            ExamQuestion(
                id = "c11_gh_1",
                subject = Subject.CHEMISTRY,
                chapterName = "General Organic Chemistry & Hydrocarbons",
                questionText = "Which of the following carbocations is the most stable?",
                options = listOf("CH₃⁺", "(CH₃)₂CH⁺", "(CH₃)₃C⁺", "CH₃CH₂⁺"),
                correctIndex = 2,
                explanation = "tert-Butyl carbocation (CH₃)₃C⁺ has 9 α-hydrogens for hyperconjugation plus three +I methyl groups, making it most stable.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Hyperconjugation carbocation stability"
            ),
            ExamQuestion(
                id = "c11_gh_2",
                subject = Subject.CHEMISTRY,
                chapterName = "General Organic Chemistry & Hydrocarbons",
                questionText = "Anti-Markovnikov addition of HBr in the presence of organic peroxide (Kharasch effect) occurs via:",
                options = listOf(
                    "Carbocation intermediate",
                    "Carbanion intermediate",
                    "Free radical mechanism",
                    "Benzyne intermediate"
                ),
                correctIndex = 2,
                explanation = "Peroxides initiate a free radical chain mechanism where Br• adds to the less substituted carbon to form the more stable 2°/3° carbon radical.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "Peroxide free radical path"
            ),
            ExamQuestion(
                id = "c11_gh_3",
                subject = Subject.CHEMISTRY,
                chapterName = "General Organic Chemistry & Hydrocarbons",
                questionText = "Reductive ozonolysis (O₃ followed by Zn/H₂O) of 2-butene yields:",
                options = listOf("Formaldehyde only", "Acetaldehyde only", "Acetone only", "Acetic acid"),
                correctIndex = 1,
                explanation = "Cleaving CH₃-CH=CH-CH₃ at the double bond gives two molecules of ethanal (acetaldehyde, CH₃CHO).",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Alkene ozonolysis"
            ),
            ExamQuestion(
                id = "c11_gh_4",
                subject = Subject.CHEMISTRY,
                chapterName = "General Organic Chemistry & Hydrocarbons",
                questionText = "How many π electrons are present in a benzene ring, satisfying Hückel's (4n + 2) rule?",
                options = listOf("4", "6", "8", "10"),
                correctIndex = 1,
                explanation = "Benzene has 3 conjugated double bonds = 6 delocalized π electrons (n = 1 in 4n + 2).",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Hückel aromaticity"
            ),
            ExamQuestion(
                id = "c11_gh_5",
                subject = Subject.CHEMISTRY,
                chapterName = "General Organic Chemistry & Hydrocarbons",
                questionText = "Which conformation of ethane has the lowest potential energy (maximum stability)?",
                options = listOf("Eclipsed", "Staggered", "Skew", "Boat"),
                correctIndex = 1,
                explanation = "Staggered conformation minimizes torsional strain between C-H bonding electron pairs (~12.5 kJ/mol lower than eclipsed).",
                pyqTag = "NEET & Class 11",
                conceptHint = "Ethane conformational stability"
            )
        ),
        "math11_complex_seq" to listOf(
            ExamQuestion(
                id = "m11_cs_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Complex Numbers, Quadratics & Series",
                questionText = "If ω is a complex cube root of unity, what is the value of (1 + ω − ω²)³?",
                options = listOf("8", "−8", "1", "−1"),
                correctIndex = 1,
                explanation = "Since 1 + ω + ω² = 0, 1 + ω = −ω². Thus (1 + ω − ω²)³ = (−2ω²)³ = −8 ω⁶ = −8(1) = −8.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "Cube roots of unity"
            ),
            ExamQuestion(
                id = "m11_cs_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Complex Numbers, Quadratics & Series",
                questionText = "What is the modulus of the complex number z = (3 + 4i) / (1 − i)?",
                options = listOf("5 / √2", "5√2", "√5 / 2", "7 / √2"),
                correctIndex = 0,
                explanation = "|z| = |3 + 4i| / |1 − i| = √(9 + 16) / √(1 + 1) = 5 / √2.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Modulus quotient property"
            ),
            ExamQuestion(
                id = "m11_cs_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Complex Numbers, Quadratics & Series",
                questionText = "If the roots of x² − kx + 16 = 0 are real and equal, then k equals:",
                options = listOf("±4", "±8", "±16", "0"),
                correctIndex = 1,
                explanation = "Equal roots require discriminant D = b² − 4ac = 0 ⇒ k² − 4(1)(16) = 0 ⇒ k² = 64 ⇒ k = ±8.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Discriminant D = 0"
            ),
            ExamQuestion(
                id = "m11_cs_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Complex Numbers, Quadratics & Series",
                questionText = "Find the sum of the infinite geometric series 1 + 1/3 + 1/9 + 1/27 + ...:",
                options = listOf("3 / 2", "2 / 3", "4 / 3", "2"),
                correctIndex = 0,
                explanation = "With first term a = 1 and common ratio r = 1/3 (< 1), S_∞ = a / (1 − r) = 1 / (1 − 1/3) = 3/2.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Infinite GP sum"
            ),
            ExamQuestion(
                id = "m11_cs_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Complex Numbers, Quadratics & Series",
                questionText = "The arithmetic mean of two positive numbers is 10 and their geometric mean is 8. The numbers are:",
                options = listOf("12 and 8", "16 and 4", "15 and 5", "18 and 2"),
                correctIndex = 1,
                explanation = "(a + b)/2 = 10 ⇒ a + b = 20, and √(ab) = 8 ⇒ ab = 64. Solving t² − 20t + 64 = 0 gives 16 and 4.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "AM and GM relations"
            )
        ),
        "math11_trig_conics" to listOf(
            ExamQuestion(
                id = "m11_tc_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Trigonometry & Conic Sections",
                questionText = "What is the exact value of sin 15°?",
                options = listOf("(√3 + 1) / (2√2)", "(√3 − 1) / (2√2)", "(√3 − 1) / 2", "1 / (2√2)"),
                correctIndex = 1,
                explanation = "sin(45° − 30°) = sin 45° cos 30° − cos 45° sin 30° = (√3 − 1)/(2√2).",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Compound angle identity"
            ),
            ExamQuestion(
                id = "m11_tc_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Trigonometry & Conic Sections",
                questionText = "What are the center and radius of the circle x² + y² − 4x + 6y − 12 = 0?",
                options = listOf(
                    "Center (2, −3), Radius 5",
                    "Center (−2, 3), Radius 5",
                    "Center (2, −3), Radius 25",
                    "Center (4, −6), Radius 12"
                ),
                correctIndex = 0,
                explanation = "Comparing with x² + y² + 2gx + 2fy + c = 0: g = −2, f = 3, c = −12. Center = (−g, −f) = (2, −3); r = √(4 + 9 + 12) = 5.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "General circle equation"
            ),
            ExamQuestion(
                id = "m11_tc_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Trigonometry & Conic Sections",
                questionText = "The length of the latus rectum of the parabola y² = 12x is:",
                options = listOf("3", "6", "12", "24"),
                correctIndex = 2,
                explanation = "Comparing y² = 12x with y² = 4ax gives 4a = 12, which is directly the latus rectum length = 12.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "Parabola latus rectum"
            ),
            ExamQuestion(
                id = "m11_tc_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Trigonometry & Conic Sections",
                questionText = "Find the eccentricity of the ellipse x²/25 + y²/9 = 1:",
                options = listOf("3 / 5", "4 / 5", "5 / 4", "2 / 5"),
                correctIndex = 1,
                explanation = "Here a² = 25, b² = 9. Eccentricity e = √(1 − b²/a²) = √(1 − 9/25) = √(16/25) = 4/5.",
                pyqTag = "Class 11 & JEE PYQ",
                conceptHint = "Ellipse eccentricity"
            ),
            ExamQuestion(
                id = "m11_tc_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Trigonometry & Conic Sections",
                questionText = "The perpendicular distance of the origin (0, 0) from the line 3x + 4y − 10 = 0 is:",
                options = listOf("2", "5", "10", "1"),
                correctIndex = 0,
                explanation = "d = |3(0) + 4(0) − 10| / √(3² + 4²) = 10 / 5 = 2.",
                pyqTag = "Class 11 & CET PYQ",
                conceptHint = "Point-to-line distance"
            )
        ),
        "bio11_cell_biomolecules" to listOf(
            ExamQuestion(
                id = "b11_cb_1",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Structure & Biomolecules",
                questionText = "Which organelle is known as the site of aerobic respiration and ATP synthesis, containing its own circular DNA and 70S ribosomes?",
                options = listOf("Golgi apparatus", "Lysosome", "Mitochondria", "Smooth ER"),
                correctIndex = 2,
                explanation = "Mitochondria are semiautonomous organelles containing circular dsDNA, 70S ribosomes, and enzymes for oxidative phosphorylation.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Mitochondrial autonomy"
            ),
            ExamQuestion(
                id = "b11_cb_2",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Structure & Biomolecules",
                questionText = "In the Fluid Mosaic Model of the plasma membrane proposed by Singer and Nicolson, 'fluidity' is primarily due to:",
                options = listOf("Nucleic acids", "Lipid bilayer", "Cellulose", "Glycoproteins"),
                correctIndex = 1,
                explanation = "The quasi-fluid nature of the phospholipid bilayer enables lateral movement of proteins within the overall bilayer.",
                pyqTag = "NEET 2022 & Class 11",
                conceptHint = "Fluid Mosaic Model"
            ),
            ExamQuestion(
                id = "b11_cb_3",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Structure & Biomolecules",
                questionText = "In competitive inhibition of an enzyme, how do V_max and K_m change?",
                options = listOf(
                    "V_max decreases, K_m unchanged",
                    "V_max unchanged, K_m increases",
                    "Both V_max and K_m decrease",
                    "Both remain unchanged"
                ),
                correctIndex = 1,
                explanation = "A competitive inhibitor competes for the active site, raising the apparent K_m, while high substrate concentration can still reach V_max.",
                pyqTag = "NEET 2023",
                conceptHint = "Competitive enzyme inhibition"
            ),
            ExamQuestion(
                id = "b11_cb_4",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Structure & Biomolecules",
                questionText = "Which polysaccharide is a homopolymer of fructose (found in dahlia tubers) used clinically to measure glomerular filtration rate?",
                options = listOf("Cellulose", "Glycogen", "Inulin", "Chitin"),
                correctIndex = 2,
                explanation = "Inulin is a polymer of fructose; unlike starch or glycogen (polymers of glucose), it is not metabolized in the body.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "Inulin fructose polymer"
            ),
            ExamQuestion(
                id = "b11_cb_5",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Structure & Biomolecules",
                questionText = "Which cell organelle is responsible for packaging materials and forming glycoproteins and glycolipids?",
                options = listOf("Peroxisome", "Golgi apparatus", "Vacuole", "Centrosome"),
                correctIndex = 1,
                explanation = "The Golgi apparatus modifies proteins and lipids from the ER to form glycoproteins and glycolipids.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "Golgi glycosylation"
            )
        ),
        "bio11_plant_human_phys" to listOf(
            ExamQuestion(
                id = "b11_ph_1",
                subject = Subject.BIOLOGY,
                chapterName = "Photosynthesis & Human Breathing/Circulation",
                questionText = "In C4 plants, what is the primary CO₂ acceptor molecule present in mesophyll cells?",
                options = listOf("RuBP", "PEP (Phosphoenolpyruvate)", "OAA", "PGA"),
                correctIndex = 1,
                explanation = "In C4 plants, PEP carboxylase fixes CO₂ onto 3-carbon PEP in mesophyll cells to form 4-carbon oxaloacetic acid (OAA).",
                pyqTag = "NEET 2022 & Class 11",
                conceptHint = "C4 primary acceptor PEP"
            ),
            ExamQuestion(
                id = "b11_ph_2",
                subject = Subject.BIOLOGY,
                chapterName = "Photosynthesis & Human Breathing/Circulation",
                questionText = "Which conditions in body tissues shift the oxygen-haemoglobin dissociation curve to the right (Bohr effect)?",
                options = listOf(
                    "Low pCO₂ and high pH",
                    "High pCO₂, high H⁺ and higher temperature",
                    "High pO₂ and low temperature",
                    "Low H⁺ and low 2,3-BPG"
                ),
                correctIndex = 1,
                explanation = "In metabolically active tissues, high pCO₂, high H⁺ (low pH), and higher temperature promote O₂ unloading from haemoglobin.",
                pyqTag = "NEET 2023",
                conceptHint = "Bohr effect oxygen unloading"
            ),
            ExamQuestion(
                id = "b11_ph_3",
                subject = Subject.BIOLOGY,
                chapterName = "Photosynthesis & Human Breathing/Circulation",
                questionText = "In a standard ECG, what does the QRS complex represent?",
                options = listOf(
                    "Atrial depolarization",
                    "Ventricular depolarization",
                    "Ventricular repolarization",
                    "Atrial repolarization"
                ),
                correctIndex = 1,
                explanation = "In an ECG, P wave = atrial depolarization, QRS complex = ventricular depolarization (leading to contraction), T wave = ventricular repolarization.",
                pyqTag = "Class 11 & NEET PYQ",
                conceptHint = "ECG wave interpretation"
            ),
            ExamQuestion(
                id = "b11_ph_4",
                subject = Subject.BIOLOGY,
                chapterName = "Photosynthesis & Human Breathing/Circulation",
                questionText = "How many ATP and NADPH molecules are required to fix 1 molecule of CO₂ in the Calvin (C3) cycle?",
                options = listOf("2 ATP and 2 NADPH", "3 ATP and 2 NADPH", "1 ATP and 2 NADPH", "18 ATP and 12 NADPH"),
                correctIndex = 1,
                explanation = "Each CO₂ fixed in the Calvin cycle uses 3 ATP and 2 NADPH (so 6 CO₂ → 1 glucose requires 18 ATP and 12 NADPH).",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "Calvin cycle energy cost"
            ),
            ExamQuestion(
                id = "b11_ph_5",
                subject = Subject.BIOLOGY,
                chapterName = "Photosynthesis & Human Breathing/Circulation",
                questionText = "Which blood group is known as the 'Universal Donor' because its RBCs carry neither A nor B surface antigens?",
                options = listOf("AB+", "O−", "A+", "B−"),
                correctIndex = 1,
                explanation = "Group O− lacks A, B, and Rh antigens on RBCs, preventing agglutination by recipient antibodies.",
                pyqTag = "Class 11 NCERT",
                conceptHint = "ABO & Rh compatibility"
            )
        ),

        // CLASS 12 QUESTIONS
        "phy_electrostatics" to listOf(
            ExamQuestion(
                id = "pe_1",
                subject = Subject.PHYSICS,
                chapterName = "Electrostatics & Capacitance",
                questionText = "A charge q is placed at the centre of a cube of side a. What is the electric flux passing through one face of the cube?",
                options = listOf("q / ε₀", "q / (6ε₀)", "q / (4ε₀)", "6q / ε₀"),
                correctIndex = 1,
                explanation = "By Gauss's Law, total flux through the closed cube is q/ε₀. Since a cube has 6 symmetrical faces, flux through each face is q/(6ε₀).",
                pyqTag = "12th Board & NEET PYQ",
                conceptHint = "Gauss's Law symmetry"
            ),
            ExamQuestion(
                id = "pe_2",
                subject = Subject.PHYSICS,
                chapterName = "Electrostatics & Capacitance",
                questionText = "Two capacitors of 4 µF and 6 µF are connected in series across a 100 V supply. What is the equivalent capacitance?",
                options = listOf("10 µF", "5 µF", "2.4 µF", "1.2 µF"),
                correctIndex = 2,
                explanation = "For series combination, C_eq = (C₁ × C₂) / (C₁ + C₂) = (4 × 6) / (4 + 6) = 24 / 10 = 2.4 µF.",
                pyqTag = "MHT-CET 2023",
                conceptHint = "Series capacitance"
            ),
            ExamQuestion(
                id = "pe_3",
                subject = Subject.PHYSICS,
                chapterName = "Electrostatics & Capacitance",
                questionText = "The work done in rotating an electric dipole of dipole moment p in a uniform electric field E from stable equilibrium (0°) to unstable equilibrium (180°) is:",
                options = listOf("pE", "2pE", "0", "-pE"),
                correctIndex = 1,
                explanation = "Work done W = pE(cos θ₁ − cos θ₂) = pE(cos 0° − cos 180°) = pE(1 − (−1)) = 2pE.",
                pyqTag = "JEE Main & 12th Board",
                conceptHint = "Dipole potential energy"
            ),
            ExamQuestion(
                id = "pe_4",
                subject = Subject.PHYSICS,
                chapterName = "Electrostatics & Capacitance",
                questionText = "If a dielectric slab of dielectric constant K = 4 is inserted completely between the plates of an isolated charged capacitor, how does the stored energy change?",
                options = listOf("Increases 4 times", "Decreases to 1/4th", "Remains unchanged", "Decreases to 1/2"),
                correctIndex = 1,
                explanation = "For an isolated capacitor, charge Q stays constant while capacitance becomes KC. Since U = Q²/(2C), energy becomes U/K = U/4.",
                pyqTag = "JEE Main 2022",
                conceptHint = "Isolated capacitor energy"
            ),
            ExamQuestion(
                id = "pe_5",
                subject = Subject.PHYSICS,
                chapterName = "Electrostatics & Capacitance",
                questionText = "What is the electric potential at a point inside a uniformly charged hollow conducting sphere of radius R and charge Q?",
                options = listOf("Zero", "kQ / R", "kQ / r", "kQ / R²"),
                correctIndex = 1,
                explanation = "Inside a hollow conducting sphere, E = 0, so potential is constant everywhere inside and equals the surface potential V = kQ/R.",
                pyqTag = "NEET 2022",
                conceptHint = "Equipotential interior"
            )
        ),
        "phy_current_electricity" to listOf(
            ExamQuestion(
                id = "pc_1",
                subject = Subject.PHYSICS,
                chapterName = "Current Electricity",
                questionText = "A copper wire of resistance 10 Ω is stretched to double its original length while keeping volume constant. Its new resistance is:",
                options = listOf("20 Ω", "40 Ω", "5 Ω", "10 Ω"),
                correctIndex = 1,
                explanation = "When length doubles at constant volume, cross-sectional area halves. Since R = ρL/A ∝ L², R_new = 2² × 10 = 40 Ω.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "R proportional to L² on stretching"
            ),
            ExamQuestion(
                id = "pc_2",
                subject = Subject.PHYSICS,
                chapterName = "Current Electricity",
                questionText = "Kirchhoff's junction rule (first law) and loop rule (second law) are direct consequences of conservation of:",
                options = listOf("Mass and Momentum", "Charge and Energy", "Energy and Charge", "Current and Potential"),
                correctIndex = 1,
                explanation = "Kirchhoff's junction rule reflects conservation of electric charge (ΣI = 0), and the loop rule reflects conservation of energy (ΣΔV = 0).",
                pyqTag = "12th Board 2024",
                conceptHint = "Kirchhoff conservation laws"
            ),
            ExamQuestion(
                id = "pc_3",
                subject = Subject.PHYSICS,
                chapterName = "Current Electricity",
                questionText = "In a meter bridge experiment, the null point is obtained at 40 cm from the left end. If the known resistance in the right gap is 12 Ω, the unknown resistance X in the left gap is:",
                options = listOf("8 Ω", "18 Ω", "6 Ω", "10 Ω"),
                correctIndex = 0,
                explanation = "At balance, X / R = l / (100 − l) ⇒ X / 12 = 40 / 60 = 2/3 ⇒ X = 8 Ω.",
                pyqTag = "JEE Main & CET PYQ",
                conceptHint = "Meter bridge balance"
            ),
            ExamQuestion(
                id = "pc_4",
                subject = Subject.PHYSICS,
                chapterName = "Current Electricity",
                questionText = "A cell of EMF 2 V and internal resistance 0.5 Ω is connected across an external resistor of 3.5 Ω. What is the terminal potential difference?",
                options = listOf("2.0 V", "1.75 V", "1.5 V", "1.25 V"),
                correctIndex = 1,
                explanation = "Current I = E / (R + r) = 2 / (3.5 + 0.5) = 0.5 A. Terminal voltage V = I × R = 0.5 × 3.5 = 1.75 V.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Terminal voltage V = E - Ir"
            ),
            ExamQuestion(
                id = "pc_5",
                subject = Subject.PHYSICS,
                chapterName = "Current Electricity",
                questionText = "Two bulbs rated 60 W, 220 V and 100 W, 220 V are connected in series to a 220 V supply. Which bulb glows brighter?",
                options = listOf("100 W bulb", "60 W bulb", "Both glow equally", "Neither glows"),
                correctIndex = 1,
                explanation = "In series, current I is same, so P = I²R. The 60 W bulb has higher resistance (R = V²/P), hence dissipates more power and glows brighter.",
                pyqTag = "JEE Main & NEET PYQ",
                conceptHint = "Series power P = I²R"
            )
        ),
        "phy_magnetism_emi" to listOf(
            ExamQuestion(
                id = "pm_1",
                subject = Subject.PHYSICS,
                chapterName = "Moving Charges & Magnetism",
                questionText = "A proton enters a uniform magnetic field B perpendicular to its velocity v. The work done by the magnetic force on the proton is:",
                options = listOf("qvB", "mv²/r", "Zero", "qvBr"),
                correctIndex = 2,
                explanation = "Magnetic force F = q(v × B) is always perpendicular to velocity v, so instantaneous power F·v = 0 and work done is zero.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Magnetic force does zero work"
            ),
            ExamQuestion(
                id = "pm_2",
                subject = Subject.PHYSICS,
                chapterName = "Moving Charges & Magnetism",
                questionText = "To convert a galvanometer of resistance G into an ammeter of higher range, we connect:",
                options = listOf("A high resistance in series", "A low resistance (shunt) in parallel", "A low resistance in series", "A high resistance in parallel"),
                correctIndex = 1,
                explanation = "A low resistance shunt S in parallel bypasses excess current and lowers the net resistance of the ammeter.",
                pyqTag = "MHT-CET 2024",
                conceptHint = "Ammeter shunt conversion"
            ),
            ExamQuestion(
                id = "pm_3",
                subject = Subject.PHYSICS,
                chapterName = "Moving Charges & Magnetism",
                questionText = "Two long parallel conductors carry equal currents I in the same direction separated by distance d. The force per unit length between them is:",
                options = listOf("Repulsive, μ₀I² / (2πd)", "Attractive, μ₀I² / (2πd)", "Attractive, μ₀I² / (4πd)", "Zero"),
                correctIndex = 1,
                explanation = "Parallel currents in the same direction attract each other with force per unit length F/L = μ₀I₁I₂/(2πd).",
                pyqTag = "12th Board & JEE Main",
                conceptHint = "Force between parallel currents"
            ),
            ExamQuestion(
                id = "pm_4",
                subject = Subject.PHYSICS,
                chapterName = "Moving Charges & Magnetism",
                questionText = "The magnetic field inside a long solenoid of n turns per unit length carrying current I is:",
                options = listOf("μ₀nI", "μ₀I / (2n)", "μ₀nI / 2", "μ₀n²I"),
                correctIndex = 0,
                explanation = "From Ampere's circuital law, the magnetic field well inside a long solenoid is uniform and equals B = μ₀nI.",
                pyqTag = "NEET 2021",
                conceptHint = "Solenoid field"
            ),
            ExamQuestion(
                id = "pm_5",
                subject = Subject.PHYSICS,
                chapterName = "Moving Charges & Magnetism",
                questionText = "An alpha particle and a proton enter the same magnetic field perpendicularly with equal kinetic energy. The ratio of radii of their circular paths (r_α : r_p) is:",
                options = listOf("1 : 1", "2 : 1", "1 : 2", "4 : 1"),
                correctIndex = 0,
                explanation = "Radius r = √(2mK)/(qB). For alpha particle m_α = 4m_p and q_α = 2q_p, so √4 / 2 = 2 / 2 = 1 : 1.",
                pyqTag = "JEE Main 2023",
                conceptHint = "Cyclotron radius with equal KE"
            )
        ),
        "phy_optics_modern" to listOf(
            ExamQuestion(
                id = "po_1",
                subject = Subject.PHYSICS,
                chapterName = "Ray Optics & Dual Nature",
                questionText = "In photoelectric emission, the maximum kinetic energy of emitted photoelectrons depends linearly on:",
                options = listOf("Intensity of incident light", "Frequency of incident light above threshold", "Area of the metal plate", "Duration of illumination"),
                correctIndex = 1,
                explanation = "By Einstein's photoelectric equation, K_max = hν − φ₀, so K_max increases linearly with frequency ν above threshold ν₀.",
                pyqTag = "12th Board 2024",
                conceptHint = "Einstein photoelectric equation"
            ),
            ExamQuestion(
                id = "po_2",
                subject = Subject.PHYSICS,
                chapterName = "Ray Optics & Dual Nature",
                questionText = "An electron is accelerated through a potential difference of 100 V. What is its de Broglie wavelength (approx)?",
                options = listOf("1.227 Å", "12.27 Å", "0.1227 Å", "2.45 Å"),
                correctIndex = 0,
                explanation = "For an electron, λ ≈ 12.27 / √V Å. Substituting V = 100 V gives λ = 12.27 / 10 = 1.227 Å.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "de Broglie wavelength of electron"
            ),
            ExamQuestion(
                id = "po_3",
                subject = Subject.PHYSICS,
                chapterName = "Ray Optics & Dual Nature",
                questionText = "A convex lens of focal length 20 cm (μ = 1.5) is immersed in water (μ = 4/3). What happens to its focal length?",
                options = listOf("Remains 20 cm", "Decreases to 10 cm", "Increases to 80 cm", "Becomes negative"),
                correctIndex = 2,
                explanation = "By lens maker's formula, f_water / f_air = (μ_g − 1) / (μ_g/μ_w − 1) = 0.5 / (1.5/(4/3) − 1) = 0.5 / 0.125 = 4 ⇒ f = 80 cm.",
                pyqTag = "JEE Main 2023",
                conceptHint = "Lens in medium"
            ),
            ExamQuestion(
                id = "po_4",
                subject = Subject.PHYSICS,
                chapterName = "Ray Optics & Dual Nature",
                questionText = "Total internal reflection occurs when light travels from:",
                options = listOf("Rarer to denser medium at any angle", "Denser to rarer medium with i > critical angle", "Rarer to denser medium with i > critical angle", "Denser to rarer medium at 0° incidence"),
                correctIndex = 1,
                explanation = "TIR requires two conditions: light must move from optically denser to rarer medium, and angle of incidence must exceed the critical angle i_c.",
                pyqTag = "12th Board & CET",
                conceptHint = "Conditions for TIR"
            ),
            ExamQuestion(
                id = "po_5",
                subject = Subject.PHYSICS,
                chapterName = "Ray Optics & Dual Nature",
                questionText = "In Bohr's model of hydrogen atom, the ratio of radii of the 1st, 2nd, and 3rd orbits is:",
                options = listOf("1 : 2 : 3", "1 : 4 : 9", "1 : 8 : 27", "9 : 4 : 1"),
                correctIndex = 1,
                explanation = "Bohr orbit radius r_n ∝ n², hence r₁ : r₂ : r₃ = 1² : 2² : 3² = 1 : 4 : 9.",
                pyqTag = "NEET 2023",
                conceptHint = "Bohr radius r_n proportional to n²"
            )
        ),
        "chem_solutions_electro" to listOf(
            ExamQuestion(
                id = "cs_1",
                subject = Subject.CHEMISTRY,
                chapterName = "Solutions & Electrochemistry",
                questionText = "Which of the following 0.1 M aqueous solutions will exhibit the highest boiling point elevation?",
                options = listOf("Urea", "NaCl", "K₂SO₄", "Glucose"),
                correctIndex = 2,
                explanation = "ΔT_b = i·K_b·m. K₂SO₄ dissociates into 3 ions (2 K⁺ + SO₄²⁻), giving van't Hoff factor i = 3, the highest among the options.",
                pyqTag = "NEET & 12th Board",
                conceptHint = "van't Hoff factor i"
            ),
            ExamQuestion(
                id = "cs_2",
                subject = Subject.CHEMISTRY,
                chapterName = "Solutions & Electrochemistry",
                questionText = "According to Kohlrausch's law, limiting molar conductivity of an electrolyte equals:",
                options = listOf("Product of ionic conductivities", "Sum of individual contributions of its cation and anion", "Difference of electrode potentials", "Ratio of transport numbers"),
                correctIndex = 1,
                explanation = "Kohlrausch's law of independent migration of ions states Λ°_m = ν₊λ°₊ + ν₋λ°₋.",
                pyqTag = "12th Board 2023",
                conceptHint = "Kohlrausch's law"
            ),
            ExamQuestion(
                id = "cs_3",
                subject = Subject.CHEMISTRY,
                chapterName = "Solutions & Electrochemistry",
                questionText = "How many Faradays of electricity are required to reduce 1 mole of MnO₄⁻ to Mn²⁺ in acidic medium?",
                options = listOf("1 F", "3 F", "5 F", "7 F"),
                correctIndex = 2,
                explanation = "Oxidation state of Mn changes from +7 in MnO₄⁻ to +2 in Mn²⁺ (Δ = 5 electrons), requiring 5 Faradays per mole.",
                pyqTag = "JEE Main & NEET PYQ",
                conceptHint = "Faraday stoichiometry"
            ),
            ExamQuestion(
                id = "cs_4",
                subject = Subject.CHEMISTRY,
                chapterName = "Solutions & Electrochemistry",
                questionText = "An azeotropic mixture of two liquids boils at a constant temperature without change in composition when:",
                options = listOf("It obeys Raoult's law strictly", "It shows large positive or negative deviation from Raoult's law", "ΔH_mix = 0 and ΔV_mix = 0", "Both components have identical molar mass"),
                correctIndex = 1,
                explanation = "Minimum-boiling azeotropes form from large positive deviations, and maximum-boiling azeotropes from large negative deviations.",
                pyqTag = "MHT-CET 2023",
                conceptHint = "Azeotropes & Raoult's law"
            ),
            ExamQuestion(
                id = "cs_5",
                subject = Subject.CHEMISTRY,
                chapterName = "Solutions & Electrochemistry",
                questionText = "For a spontaneous cell reaction at 298 K, the relationship between ΔG° and E°_cell is:",
                options = listOf("ΔG° > 0 and E°_cell < 0", "ΔG° < 0 and E°_cell > 0", "ΔG° = 0 and E°_cell > 0", "ΔG° < 0 and E°_cell < 0"),
                correctIndex = 1,
                explanation = "Since ΔG° = −nFE°_cell, a spontaneous reaction requires ΔG° < 0, which means E°_cell > 0.",
                pyqTag = "12th Board & JEE Main",
                conceptHint = "Gibbs energy and EMF"
            )
        ),
        "chem_kinetics_thermo" to listOf(
            ExamQuestion(
                id = "ck_1",
                subject = Subject.CHEMISTRY,
                chapterName = "Chemical Kinetics & Equilibrium",
                questionText = "The half-life period of a first-order reaction is 69.3 seconds. What is its rate constant k?",
                options = listOf("0.1 s⁻¹", "0.01 s⁻¹", "0.001 s⁻¹", "1.0 s⁻¹"),
                correctIndex = 1,
                explanation = "For first-order reactions, t₁/₂ = 0.693 / k ⇒ k = 0.693 / 69.3 = 0.01 s⁻¹.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "First-order half-life"
            ),
            ExamQuestion(
                id = "ck_2",
                subject = Subject.CHEMISTRY,
                chapterName = "Chemical Kinetics & Equilibrium",
                questionText = "The unit of rate constant for a zero-order reaction is:",
                options = listOf("s⁻¹", "mol L⁻¹ s⁻¹", "L mol⁻¹ s⁻¹", "L² mol⁻² s⁻¹"),
                correctIndex = 1,
                explanation = "Unit of k for nth order is (mol L⁻¹)^(1−n) s⁻¹. For n = 0, unit is mol L⁻¹ s⁻¹.",
                pyqTag = "12th Board 2024",
                conceptHint = "Order units"
            ),
            ExamQuestion(
                id = "ck_3",
                subject = Subject.CHEMISTRY,
                chapterName = "Chemical Kinetics & Equilibrium",
                questionText = "A catalyst increases the rate of a chemical reaction primarily by:",
                options = listOf("Increasing ΔH of the reaction", "Providing an alternate path with lower activation energy E_a", "Shifting the equilibrium constant K_eq", "Increasing average kinetic energy of reactants"),
                correctIndex = 1,
                explanation = "A catalyst lowers the activation energy barrier for both forward and reverse reactions equally without altering ΔH or K_eq.",
                pyqTag = "JEE Main 2022",
                conceptHint = "Catalyst and activation energy"
            ),
            ExamQuestion(
                id = "ck_4",
                subject = Subject.CHEMISTRY,
                chapterName = "Chemical Kinetics & Equilibrium",
                questionText = "For the reaction N₂(g) + 3H₂(g) ⇌ 2NH₃(g), ΔH = −92 kJ, ammonia yield increases at:",
                options = listOf("High temperature and low pressure", "Low temperature and high pressure", "High temperature and high pressure", "Low temperature and low pressure"),
                correctIndex = 1,
                explanation = "By Le Chatelier's principle, exothermic reactions favor low temperature, and decreasing gas moles (4 → 2) favors high pressure.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Le Chatelier Haber process"
            ),
            ExamQuestion(
                id = "ck_5",
                subject = Subject.CHEMISTRY,
                chapterName = "Chemical Kinetics & Equilibrium",
                questionText = "If the rate of reaction doubles when temperature increases from 300 K to 310 K, the activation energy E_a is roughly:",
                options = listOf("53.6 kJ/mol", "12.5 kJ/mol", "105 kJ/mol", "5.3 kJ/mol"),
                correctIndex = 0,
                explanation = "Using log(k₂/k₁) = (E_a / 2.303R)(1/300 − 1/310) with k₂/k₁ = 2 gives E_a ≈ 53.6 kJ/mol.",
                pyqTag = "JEE Main 2024",
                conceptHint = "Arrhenius equation"
            )
        ),
        "chem_coordination" to listOf(
            ExamQuestion(
                id = "cc_1",
                subject = Subject.CHEMISTRY,
                chapterName = "Coordination Compounds",
                questionText = "What is the magnetic moment (spin-only) of [Fe(CN)₆]⁴⁻? (Atomic no. of Fe = 26)",
                options = listOf("4.90 BM", "5.92 BM", "0 BM", "2.83 BM"),
                correctIndex = 2,
                explanation = "Fe is in +2 state (3d⁶). CN⁻ is a strong field ligand causing pairing (t₂g⁶ e_g⁰), so unpaired electrons n = 0 ⇒ μ = 0 BM.",
                pyqTag = "NEET 2023",
                conceptHint = "Strong field ligand pairing"
            ),
            ExamQuestion(
                id = "cc_2",
                subject = Subject.CHEMISTRY,
                chapterName = "Coordination Compounds",
                questionText = "The geometry and hybridization of [Ni(CO)₄] are respectively:",
                options = listOf("Square planar, dsp²", "Tetrahedral, sp³", "Octahedral, d²sp³", "Tetrahedral, dsp²"),
                correctIndex = 1,
                explanation = "Ni(0) has 3d⁸4s² configuration. CO is a strong field ligand pushing 4s electrons into 3d (3d¹⁰), leaving empty 4s and 4p orbitals ⇒ sp³ tetrahedral.",
                pyqTag = "JEE Main & 12th Board",
                conceptHint = "Zero oxidation state carbonyl"
            ),
            ExamQuestion(
                id = "cc_3",
                subject = Subject.CHEMISTRY,
                chapterName = "Coordination Compounds",
                questionText = "Which type of isomerism is shown by [Co(NH₃)₅Br]SO₄ and [Co(NH₃)₅SO₄]Br?",
                options = listOf("Linkage isomerism", "Ionisation isomerism", "Hydrate isomerism", "Optical isomerism"),
                correctIndex = 1,
                explanation = "These complexes exchange the ligand inside the coordination sphere with the counter-ion outside, yielding different ions in solution (Ionisation isomerism).",
                pyqTag = "MHT-CET 2024",
                conceptHint = "Structural isomerism"
            ),
            ExamQuestion(
                id = "cc_4",
                subject = Subject.CHEMISTRY,
                chapterName = "Coordination Compounds",
                questionText = "Which of the following is an ambidentate ligand?",
                options = listOf("NH₃", "C₂O₄²⁻", "NO₂⁻", "en (ethylenediamine)"),
                correctIndex = 2,
                explanation = "NO₂⁻ can coordinate either through Nitrogen (nitro) or Oxygen (nitrito), making it an ambidentate ligand.",
                pyqTag = "12th Board 2023",
                conceptHint = "Ambidentate ligand"
            ),
            ExamQuestion(
                id = "cc_5",
                subject = Subject.CHEMISTRY,
                chapterName = "Coordination Compounds",
                questionText = "According to Crystal Field Theory, in an octahedral complex, which d-orbitals form the higher energy e_g set?",
                options = listOf("d_xy, d_yz, d_xz", "d_x²-y² and d_z²", "d_xy and d_z²", "All five are degenerate"),
                correctIndex = 1,
                explanation = "In octahedral geometry, ligands approach along the x, y, and z axes, repelling d_x²-y² and d_z² (e_g) more strongly than t₂g.",
                pyqTag = "NEET & JEE Main PYQ",
                conceptHint = "Octahedral crystal field splitting"
            )
        ),
        "chem_organic_carbonyls" to listOf(
            ExamQuestion(
                id = "co_1",
                subject = Subject.CHEMISTRY,
                chapterName = "Aldehydes, Ketones & Amines",
                questionText = "Which of the following compounds undergoes Cannizzaro reaction with concentrated NaOH?",
                options = listOf("Acetaldehyde", "Acetone", "Benzaldehyde", "Propanal"),
                correctIndex = 2,
                explanation = "Aldehydes lacking α-hydrogen atoms undergo Cannizzaro disproportionation. Benzaldehyde (C₆H₅CHO) has no α-H.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Cannizzaro requires no alpha-H"
            ),
            ExamQuestion(
                id = "co_2",
                subject = Subject.CHEMISTRY,
                chapterName = "Aldehydes, Ketones & Amines",
                questionText = "Which reagent is used in the Hoffmann bromamide degradation reaction to convert an amide to a primary amine with one less carbon?",
                options = listOf("LiAlH₄", "Br₂ + aqueous/ethanolic NaOH", "PCl₅ + NH₃", "HNO₂"),
                correctIndex = 1,
                explanation = "R-CONH₂ + Br₂ + 4NaOH → R-NH₂ + Na₂CO₃ + 2NaBr + 2H₂O, stepping down the carbon chain by one.",
                pyqTag = "JEE Main 2023",
                conceptHint = "Hoffmann bromamide degradation"
            ),
            ExamQuestion(
                id = "co_3",
                subject = Subject.CHEMISTRY,
                chapterName = "Aldehydes, Ketones & Amines",
                questionText = "Arrange the following in increasing order of basic strength in aqueous solution: NH₃, CH₃NH₂, (CH₃)₂NH, (CH₃)₃N",
                options = listOf("NH₃ < (CH₃)₃N < CH₃NH₂ < (CH₃)₂NH", "NH₃ < CH₃NH₂ < (CH₃)₂NH < (CH₃)₃N", "(CH₃)₃N < (CH₃)₂NH < CH₃NH₂ < NH₃", "CH₃NH₂ < NH₃ < (CH₃)₂NH < (CH₃)₃N"),
                correctIndex = 0,
                explanation = "Due to combined +I inductive effect, solvation hydration, and steric hindrance in water, secondary methylamine (2°) is strongest: (CH₃)₂NH > CH₃NH₂ > (CH₃)₃N > NH₃.",
                pyqTag = "NEET 2022 & Board",
                conceptHint = "Aqueous amine basicity"
            ),
            ExamQuestion(
                id = "co_4",
                subject = Subject.CHEMISTRY,
                chapterName = "Aldehydes, Ketones & Amines",
                questionText = "Which test distinguishes between propanal and propanone?",
                options = listOf("2,4-DNP test", "Tollens' reagent test", "Lucas test", "Hinsberg test"),
                correctIndex = 1,
                explanation = "Propanal (an aldehyde) reduces Tollens' reagent to form a silver mirror, whereas propanone (a ketone) does not.",
                pyqTag = "MHT-CET 2024",
                conceptHint = "Tollens' test for aldehydes"
            ),
            ExamQuestion(
                id = "co_5",
                subject = Subject.CHEMISTRY,
                chapterName = "Aldehydes, Ketones & Amines",
                questionText = "Reaction of primary aliphatic amine with chloroform and alcoholic KOH gives foul-smelling isocyanide. This is called:",
                options = listOf("Gabriel phthalimide synthesis", "Carbylamine reaction", "Sandmeyer reaction", "Rosenmund reduction"),
                correctIndex = 1,
                explanation = "Carbylamine (isocyanide) test is given exclusively by primary amines (1°) to distinguish them from 2° and 3° amines.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Carbylamine test"
            )
        ),
        "math_calculus_diff" to listOf(
            ExamQuestion(
                id = "mc_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Continuity, Differentiation & AOD",
                questionText = "If y = x^x (x > 0), what is dy/dx?",
                options = listOf("x·x^(x-1)", "x^x (1 + ln x)", "x^x ln x", "x^(x+1)"),
                correctIndex = 1,
                explanation = "Taking ln on both sides: ln y = x ln x. Differentiating: (1/y) dy/dx = 1 + ln x ⇒ dy/dx = x^x(1 + ln x).",
                pyqTag = "12th Board & CET",
                conceptHint = "Logarithmic differentiation"
            ),
            ExamQuestion(
                id = "mc_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Continuity, Differentiation & AOD",
                questionText = "The function f(x) = x³ − 3x² + 3x − 100 is:",
                options = listOf("Decreasing on R", "Increasing on R", "Neither increasing nor decreasing", "Constant at x = 1"),
                correctIndex = 1,
                explanation = "f'(x) = 3x² − 6x + 3 = 3(x − 1)² ≥ 0 for all real x, so f(x) is increasing on R.",
                pyqTag = "JEE Main 2023",
                conceptHint = "Monotonicity via first derivative"
            ),
            ExamQuestion(
                id = "mc_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Continuity, Differentiation & AOD",
                questionText = "What is the minimum value of f(x) = x + 1/x for x > 0?",
                options = listOf("1", "2", "0", "4"),
                correctIndex = 1,
                explanation = "f'(x) = 1 − 1/x² = 0 gives x = 1 (for x > 0), and f''(1) = 2 > 0. Thus minimum value is 1 + 1 = 2 (also by AM ≥ GM).",
                pyqTag = "MHT-CET & JEE PYQ",
                conceptHint = "Maxima-Minima & AM-GM"
            ),
            ExamQuestion(
                id = "mc_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Continuity, Differentiation & AOD",
                questionText = "If f(x) = (sin 3x)/x for x ≠ 0 and f(0) = k is continuous at x = 0, then k equals:",
                options = listOf("1", "3", "1/3", "0"),
                correctIndex = 1,
                explanation = "lim(x→0) (sin 3x)/x = 3 × lim(x→0) (sin 3x)/(3x) = 3. For continuity, k = 3.",
                pyqTag = "12th Board 2024",
                conceptHint = "Standard trigonometric limit"
            ),
            ExamQuestion(
                id = "mc_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Continuity, Differentiation & AOD",
                questionText = "The slope of the normal to the curve y = 2x² + 3 sin x at x = 0 is:",
                options = listOf("3", "-3", "1/3", "-1/3"),
                correctIndex = 3,
                explanation = "dy/dx = 4x + 3 cos x. At x = 0, tangent slope m = 3. Normal slope = −1/m = −1/3.",
                pyqTag = "12th Board & CET",
                conceptHint = "Normal slope = -1/(dy/dx)"
            )
        ),
        "math_integration" to listOf(
            ExamQuestion(
                id = "mi_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Definite & Indefinite Integrals",
                questionText = "Evaluate ∫₀^(π/2) [sin x / (sin x + cos x)] dx:",
                options = listOf("π / 2", "π / 4", "π", "1"),
                correctIndex = 1,
                explanation = "Using King's property ∫₀^a f(x)dx = ∫₀^a f(a−x)dx, adding I + I = ∫₀^(π/2) 1 dx = π/2 ⇒ I = π/4.",
                pyqTag = "12th Board, JEE & CET",
                conceptHint = "King's property of definite integrals"
            ),
            ExamQuestion(
                id = "mi_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Definite & Indefinite Integrals",
                questionText = "Evaluate ∫ e^x (sin x + cos x) dx:",
                options = listOf("e^x cos x + C", "e^x sin x + C", "−e^x sin x + C", "e^x (sin x − cos x) + C"),
                correctIndex = 1,
                explanation = "Using ∫ e^x [f(x) + f'(x)] dx = e^x f(x) + C with f(x) = sin x and f'(x) = cos x, result is e^x sin x + C.",
                pyqTag = "12th Board 2023",
                conceptHint = "Standard e^x[f(x)+f'(x)] form"
            ),
            ExamQuestion(
                id = "mi_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Definite & Indefinite Integrals",
                questionText = "The value of ∫₋₂² (x³ cos x + x⁵) dx is:",
                options = listOf("16", "8", "0", "32"),
                correctIndex = 2,
                explanation = "Both x³ cos x and x⁵ are odd functions. Integrating an odd function over a symmetric interval [−a, a] yields 0.",
                pyqTag = "MHT-CET 2023",
                conceptHint = "Odd function symmetric integral"
            ),
            ExamQuestion(
                id = "mi_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Definite & Indefinite Integrals",
                questionText = "What is the order and degree respectively of the differential equation (d²y/dx²)³ + (dy/dx)² + sin(dy/dx) = 0?",
                options = listOf("Order 2, Degree 3", "Order 2, Degree not defined", "Order 3, Degree 2", "Order 1, Degree 3"),
                correctIndex = 1,
                explanation = "Highest derivative is d²y/dx² (order = 2). Because of sin(dy/dx), the equation is not a polynomial in derivatives, so degree is not defined.",
                pyqTag = "JEE Main & 12th Board",
                conceptHint = "Order vs polynomial degree"
            ),
            ExamQuestion(
                id = "mi_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Definite & Indefinite Integrals",
                questionText = "The area bounded by the parabola y² = 4x and its latus rectum x = 1 is:",
                options = listOf("4/3 sq units", "8/3 sq units", "2/3 sq units", "16/3 sq units"),
                correctIndex = 1,
                explanation = "Area = 2 ∫₀¹ 2√x dx = 4 × [2/3 x^(3/2)]₀¹ = 8/3 sq units.",
                pyqTag = "JEE Main 2022",
                conceptHint = "Area under parabola"
            )
        ),
        "math_vectors_3d" to listOf(
            ExamQuestion(
                id = "mv_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Vectors & 3D Geometry",
                questionText = "If |a| = 3, |b| = 4 and |a × b| = 6, then what is the acute angle between vectors a and b?",
                options = listOf("30°", "45°", "60°", "90°"),
                correctIndex = 0,
                explanation = "|a × b| = |a||b| sin θ ⇒ 6 = 3 × 4 × sin θ ⇒ sin θ = 1/2 ⇒ θ = 30°.",
                pyqTag = "12th Board & CET",
                conceptHint = "Cross product magnitude"
            ),
            ExamQuestion(
                id = "mv_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Vectors & 3D Geometry",
                questionText = "If a line makes angles 90°, 135°, 45° with the positive x, y, and z axes respectively, its direction cosines are:",
                options = listOf("(0, −1/√2, 1/√2)", "(1, −1/√2, 1/√2)", "(0, 1/√2, 1/√2)", "(0, −1/2, 1/2)"),
                correctIndex = 0,
                explanation = "Direction cosines are (cos 90°, cos 135°, cos 45°) = (0, −1/√2, 1/√2).",
                pyqTag = "12th Board 2024",
                conceptHint = "Direction cosines"
            ),
            ExamQuestion(
                id = "mv_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Vectors & 3D Geometry",
                questionText = "The projection of vector i + 3j + 7k on vector 7i − j + 8k is:",
                options = listOf("60 / √114", "60 / √59", "56 / √114", "0"),
                correctIndex = 0,
                explanation = "Projection of a on b = (a · b)/|b| = (7 − 3 + 56) / √(49 + 1 + 64) = 60 / √114.",
                pyqTag = "NCERT & CET PYQ",
                conceptHint = "Scalar projection formula"
            ),
            ExamQuestion(
                id = "mv_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Vectors & 3D Geometry",
                questionText = "For any three vectors a, b, c, the value of a · (a × b) is:",
                options = listOf("|a|²|b|", "0", "1", "|a × b|"),
                correctIndex = 1,
                explanation = "(a × b) is perpendicular to both a and b, so its dot product with a is always 0.",
                pyqTag = "JEE Main 2021",
                conceptHint = "Orthogonality of cross product"
            ),
            ExamQuestion(
                id = "mv_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Vectors & 3D Geometry",
                questionText = "Vectors u = (1, 2, 2) and v = (2, −2, 1) are:",
                options = listOf("Parallel", "Orthogonal", "Unit vectors", "Collinear"),
                correctIndex = 1,
                explanation = "The dot product u · v = (1)(2) + (2)(−2) + (2)(1) = 2 − 4 + 2 = 0, so the vectors are orthogonal.",
                pyqTag = "12th Board PYQ",
                conceptHint = "Zero dot product orthogonality"
            )
        ),
        "math_matrices_prob" to listOf(
            ExamQuestion(
                id = "mmp_1",
                subject = Subject.MATHEMATICS,
                chapterName = "Matrices, Determinants & Probability",
                questionText = "If A is a square matrix of order 3 and |A| = 5, then what is |adj A|?",
                options = listOf("5", "25", "125", "15"),
                correctIndex = 1,
                explanation = "For an n×n matrix, |adj A| = |A|^(n−1). Here n = 3, so |adj A| = 5^(3−1) = 5² = 25.",
                pyqTag = "12th Board & JEE Main",
                conceptHint = "Determinant of adjoint"
            ),
            ExamQuestion(
                id = "mmp_2",
                subject = Subject.MATHEMATICS,
                chapterName = "Matrices, Determinants & Probability",
                questionText = "If P(A) = 0.4, P(B) = 0.8 and P(B|A) = 0.6, then P(A ∩ B) equals:",
                options = listOf("0.24", "0.32", "0.48", "0.60"),
                correctIndex = 0,
                explanation = "By conditional probability, P(A ∩ B) = P(A) × P(B|A) = 0.4 × 0.6 = 0.24.",
                pyqTag = "12th Board 2023",
                conceptHint = "Conditional probability"
            ),
            ExamQuestion(
                id = "mmp_3",
                subject = Subject.MATHEMATICS,
                chapterName = "Matrices, Determinants & Probability",
                questionText = "If A is a skew-symmetric matrix of odd order (e.g., 3×3), then |A| is always:",
                options = listOf("1", "−1", "0", "3"),
                correctIndex = 2,
                explanation = "Since A^T = −A, |A| = |A^T| = (−1)³|A| = −|A| ⇒ 2|A| = 0 ⇒ |A| = 0.",
                pyqTag = "JEE Main & CET PYQ",
                conceptHint = "Odd-order skew-symmetric determinant"
            ),
            ExamQuestion(
                id = "mmp_4",
                subject = Subject.MATHEMATICS,
                chapterName = "Matrices, Determinants & Probability",
                questionText = "A fair coin is tossed 6 times. What is the probability of getting at least 1 head?",
                options = listOf("1/64", "63/64", "1/2", "31/32"),
                correctIndex = 1,
                explanation = "P(at least 1 head) = 1 − P(all 6 tails) = 1 − (1/2)⁶ = 1 − 1/64 = 63/64.",
                pyqTag = "MHT-CET 2024",
                conceptHint = "Complement binomial probability"
            ),
            ExamQuestion(
                id = "mmp_5",
                subject = Subject.MATHEMATICS,
                chapterName = "Matrices, Determinants & Probability",
                questionText = "If A = [[2, 3], [1, 4]], then what is |3A|?",
                options = listOf("15", "45", "30", "5"),
                correctIndex = 1,
                explanation = "|A| = 8 − 3 = 5. For a 2×2 matrix, |kA| = k²|A| = 3² × 5 = 45.",
                pyqTag = "12th Board 2024",
                conceptHint = "|kA| = k^n |A|"
            )
        ),
        "bio_genetics" to listOf(
            ExamQuestion(
                id = "bg_1",
                subject = Subject.BIOLOGY,
                chapterName = "Molecular Basis of Inheritance",
                questionText = "During DNA replication, Okazaki fragments are synthesized on which strand and in which direction?",
                options = listOf("Leading strand, 3' → 5'", "Lagging strand, 5' → 3'", "Lagging strand, 3' → 5'", "Leading strand, 5' → 3'"),
                correctIndex = 1,
                explanation = "DNA polymerase always polymerizes in the 5' → 3' direction. On the template 5' → 3' strand (lagging strand), synthesis occurs discontinuously as Okazaki fragments in 5' → 3'.",
                pyqTag = "NEET 2023",
                conceptHint = "Semidiscontinuous DNA replication"
            ),
            ExamQuestion(
                id = "bg_2",
                subject = Subject.BIOLOGY,
                chapterName = "Molecular Basis of Inheritance",
                questionText = "Which of the following is a start codon and also codes for Methionine in eukaryotes?",
                options = listOf("UAA", "UAG", "AUG", "UGA"),
                correctIndex = 2,
                explanation = "AUG has dual functions: it acts as the initiator (start) codon and codes for Methionine. UAA, UAG, and UGA are stop codons.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Genetic code dual codon"
            ),
            ExamQuestion(
                id = "bg_3",
                subject = Subject.BIOLOGY,
                chapterName = "Molecular Basis of Inheritance",
                questionText = "In the Lac Operon model, the lacZ, lacY, and lacA genes code respectively for:",
                options = listOf("Permease, β-galactosidase, Transacetylase", "β-galactosidase, Permease, Transacetylase", "Repressor, Permease, β-galactosidase", "Transacetylase, Permease, Repressor"),
                correctIndex = 1,
                explanation = "In Lac Operon, z codes for β-galactosidase, y codes for permease, and a codes for transacetylase.",
                pyqTag = "NEET 2022",
                conceptHint = "Lac operon structural genes"
            ),
            ExamQuestion(
                id = "bg_4",
                subject = Subject.BIOLOGY,
                chapterName = "Molecular Basis of Inheritance",
                questionText = "Who proved experimentally that DNA replication is semiconservative using ¹⁵N heavy isotope in E. coli?",
                options = listOf("Hershey and Chase", "Meselson and Stahl", "Avery, MacLeod and McCarty", "Watson and Crick"),
                correctIndex = 1,
                explanation = "Matthew Meselson and Franklin Stahl (1958) used ¹⁵NH₄Cl and CsCl density gradient centrifugation to prove semiconservative replication.",
                pyqTag = "12th Board & CET",
                conceptHint = "Meselson & Stahl experiment"
            ),
            ExamQuestion(
                id = "bg_5",
                subject = Subject.BIOLOGY,
                chapterName = "Molecular Basis of Inheritance",
                questionText = "In a DNA molecule, if Cytosine makes up 18% of the bases, what is the percentage of Adenine?",
                options = listOf("18%", "32%", "36%", "64%"),
                correctIndex = 1,
                explanation = "By Chargaff's rule, C = G = 18%, so C + G = 36%. Remaining A + T = 64%, and since A = T, Adenine = 32%.",
                pyqTag = "NEET 2021",
                conceptHint = "Chargaff's base equivalence"
            )
        ),
        "bio_cell_cycle" to listOf(
            ExamQuestion(
                id = "bcc_1",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Cycle & Cell Division",
                questionText = "Crossing over mediated by the enzyme recombinase occurs during which substage of Prophase I?",
                options = listOf("Leptotene", "Zygotene", "Pachytene", "Diplotene"),
                correctIndex = 2,
                explanation = "In Pachytene, recombination nodules appear and crossing over occurs between non-sister chromatids of homologous chromosomes.",
                pyqTag = "NEET 2024",
                conceptHint = "Prophase I substages"
            ),
            ExamQuestion(
                id = "bcc_2",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Cycle & Cell Division",
                questionText = "During which phase of the cell cycle does DNA replication take place while chromosome number remains unchanged?",
                options = listOf("G₁ phase", "S phase", "G₂ phase", "M phase"),
                correctIndex = 1,
                explanation = "In S (Synthesis) phase, DNA content doubles from 2C to 4C, while the chromosome number (2n) remains constant.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "S phase DNA doubling"
            ),
            ExamQuestion(
                id = "bcc_3",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Cycle & Cell Division",
                questionText = "Dissolution of the synaptonemal complex and formation of X-shaped chiasmata are characteristic of:",
                options = listOf("Zygotene", "Diplotene", "Diakinesis", "Metaphase I"),
                correctIndex = 1,
                explanation = "Diplotene is marked by dissolution of the synaptonemal complex and tendency of recombined homologous chromosomes to separate except at chiasmata.",
                pyqTag = "NEET 2023",
                conceptHint = "Chiasmata in Diplotene"
            ),
            ExamQuestion(
                id = "bcc_4",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Cycle & Cell Division",
                questionText = "At which stage of mitosis are chromosomes best studied for morphology, aligned along the equatorial plate?",
                options = listOf("Prophase", "Metaphase", "Anaphase", "Telophase"),
                correctIndex = 1,
                explanation = "In Metaphase, condensation is complete and chromosomes align clearly at the metaphase plate.",
                pyqTag = "12th Board & NEET",
                conceptHint = "Metaphase morphology"
            ),
            ExamQuestion(
                id = "bcc_5",
                subject = Subject.BIOLOGY,
                chapterName = "Cell Cycle & Cell Division",
                questionText = "Centromere splitting and separation of sister chromatids occur during:",
                options = listOf("Anaphase I", "Anaphase II", "Metaphase I", "Telophase I"),
                correctIndex = 1,
                explanation = "In Anaphase I homologous chromosomes separate without centromere division; centromere splitting occurs in Anaphase II (and mitotic Anaphase).",
                pyqTag = "NEET 2022",
                conceptHint = "Anaphase I vs Anaphase II"
            )
        ),
        "bio_biotech" to listOf(
            ExamQuestion(
                id = "bb_1",
                subject = Subject.BIOLOGY,
                chapterName = "Biotechnology & Applications",
                questionText = "The thermostable DNA polymerase (Taq polymerase) used in PCR is isolated from:",
                options = listOf("Escherichia coli", "Bacillus thuringiensis", "Thermus aquaticus", "Agrobacterium tumefaciens"),
                correctIndex = 2,
                explanation = "Taq polymerase is isolated from the thermophilic bacterium Thermus aquaticus and remains active during high-temperature PCR denaturation (~94°C).",
                pyqTag = "NEET & 12th Board",
                conceptHint = "PCR Taq polymerase"
            ),
            ExamQuestion(
                id = "bb_2",
                subject = Subject.BIOLOGY,
                chapterName = "Biotechnology & Applications",
                questionText = "Which recognition sequence is cut by the restriction endonuclease EcoRI?",
                options = listOf("5'-GAATTC-3'", "5'-GGATCC-3'", "5'-AAGCTT-3'", "5'-CTGCAG-3'"),
                correctIndex = 0,
                explanation = "EcoRI recognizes the palindromic sequence 5'-GAATTC-3' and cuts between G and A to produce sticky ends.",
                pyqTag = "NEET 2023",
                conceptHint = "EcoRI palindrome"
            ),
            ExamQuestion(
                id = "bb_3",
                subject = Subject.BIOLOGY,
                chapterName = "Biotechnology & Applications",
                questionText = "In gel electrophoresis, separated DNA fragments can be visualized after staining with:",
                options = listOf("Methylene blue under white light", "Ethidium bromide under UV radiation", "Safranin under IR light", "Crystal violet under daylight"),
                correctIndex = 1,
                explanation = "DNA fragments stained with ethidium bromide emit bright orange bands when exposed to UV light.",
                pyqTag = "12th Board 2024",
                conceptHint = "Agarose gel visualization"
            ),
            ExamQuestion(
                id = "bb_4",
                subject = Subject.BIOLOGY,
                chapterName = "Biotechnology & Applications",
                questionText = "The first clinical gene therapy (1990) was given to a 4-year-old girl suffering from deficiency of:",
                options = listOf("Insulin", "Adenosine deaminase (ADA)", "Alpha-1-antitrypsin", "Phenylalanine hydroxylase"),
                correctIndex = 1,
                explanation = "ADA (Adenosine deaminase) is crucial for immune system function; functional ADA cDNA was introduced into the patient's lymphocytes using a retroviral vector.",
                pyqTag = "NEET & CET PYQ",
                conceptHint = "ADA deficiency gene therapy"
            ),
            ExamQuestion(
                id = "bb_5",
                subject = Subject.BIOLOGY,
                chapterName = "Biotechnology & Applications",
                questionText = "Cry IAc and Cry IIAb genes from Bacillus thuringiensis control which pest?",
                options = listOf("Corn borer", "Cotton bollworms", "Meloidogyne incognita", "Aphids"),
                correctIndex = 1,
                explanation = "Cry IAc and Cry IIAb control cotton bollworms, whereas Cry IAb controls corn borer.",
                pyqTag = "NEET 2022",
                conceptHint = "Bt toxin gene specificity"
            )
        ),
        "bio_human_physio" to listOf(
            ExamQuestion(
                id = "bhp_1",
                subject = Subject.BIOLOGY,
                chapterName = "Human Reproduction & Immunity",
                questionText = "Rapid secretion of which hormone attains a peak around day 14 of the menstrual cycle to induce ovulation?",
                options = listOf("FSH", "LH (Luteinizing Hormone)", "Progesterone", "Oxytocin"),
                correctIndex = 1,
                explanation = "The mid-cycle 'LH surge' triggers rupture of the Graafian follicle and release of the secondary oocyte (ovulation).",
                pyqTag = "NEET & 12th Board",
                conceptHint = "LH surge and ovulation"
            ),
            ExamQuestion(
                id = "bhp_2",
                subject = Subject.BIOLOGY,
                chapterName = "Human Reproduction & Immunity",
                questionText = "Colostrum (mother's initial yellowish milk) provides passive immunity to the newborn because it is rich in:",
                options = listOf("IgE antibodies", "IgA antibodies", "IgM antibodies", "IgD antibodies"),
                correctIndex = 1,
                explanation = "Colostrum contains abundant secretory IgA antibodies that protect the infant's mucosal surfaces against infection.",
                pyqTag = "NEET 2023",
                conceptHint = "Passive immunity via IgA"
            ),
            ExamQuestion(
                id = "bhp_3",
                subject = Subject.BIOLOGY,
                chapterName = "Human Reproduction & Immunity",
                questionText = "Which diagnostic test is widely used for the preliminary detection of HIV/AIDS based on antigen-antibody interaction?",
                options = listOf("Widal test", "ELISA", "Mantoux test", "Amniocentesis"),
                correctIndex = 1,
                explanation = "ELISA (Enzyme-Linked Immunosorbent Assay) detects HIV antibodies or antigens based on specific antigen-antibody binding.",
                pyqTag = "12th Board & CET",
                conceptHint = "ELISA diagnosis"
            ),
            ExamQuestion(
                id = "bhp_4",
                subject = Subject.BIOLOGY,
                chapterName = "Human Reproduction & Immunity",
                questionText = "In spermatogenesis, how many spermatozoa are produced from 100 primary spermatocytes?",
                options = listOf("100", "200", "400", "50"),
                correctIndex = 2,
                explanation = "One primary spermatocyte undergoes meiosis I & II to form 4 haploid spermatozoa. Hence 100 primary spermatocytes produce 400 sperms.",
                pyqTag = "NEET 2021",
                conceptHint = "1 primary spermatocyte = 4 sperms"
            ),
            ExamQuestion(
                id = "bhp_5",
                subject = Subject.BIOLOGY,
                chapterName = "Human Reproduction & Immunity",
                questionText = "Allergic responses in the human body trigger mast cells to release histamine and serotonin mediated by:",
                options = listOf("IgG", "IgA", "IgE", "T-killer cells"),
                correctIndex = 2,
                explanation = "IgE antibodies bind to mast cells and basophils, triggering histamine release during allergic reactions.",
                pyqTag = "12th Board 2023",
                conceptHint = "IgE in allergies"
            )
        )
    )
}
