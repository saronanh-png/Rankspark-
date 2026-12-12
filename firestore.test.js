const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied all reads and writes", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("attempts").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Hacker",
      selectedExamTrack: "NEET",
      dailyTestLimitEnabled: true,
      totalTestsCompleted: 0,
      bestPercentage: 0,
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("UserProfile: supports CLASS_11, CLASS_12, BOARD_12 and reminder settings; invalid bounds rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      selectedExamTrack: "BOARD_12",
      dailyTestLimitEnabled: true,
      totalTestsCompleted: 0,
      bestPercentage: 0,
      reminderEnabled: true,
      reminderHour: 19,
      reminderMinute: 30,
      weeklyExamDay: "SUNDAY",
      lastWeeklyExamKey: "",
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Switch to CLASS_11 and update reminder schedule
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      selectedExamTrack: "CLASS_11",
      reminderHour: 20,
      reminderMinute: 15,
      weeklyExamDay: "SATURDAY",
      lastWeeklyExamKey: "2026-W50",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Switch to CLASS_12
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      selectedExamTrack: "CLASS_12",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject invalid reminder hour (25)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      reminderHour: 25,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject invalid exam track
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      selectedExamTrack: "UPSC",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject cross-user read/write
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      selectedExamTrack: "CET",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("TestAttempts: supports CLASS_11 and BOARD_12; no @DocumentId id field allowed; cross-user denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  const validAttempt = {
    userId: ALICE_UID,
    examTrack: "CLASS_11",
    subject: "Physics",
    chapterName: "Laws of Motion & Work Energy",
    aiGenerated: false,
    totalQuestions: 5,
    correctCount: 4,
    wrongCount: 1,
    skippedCount: 0,
    score: 4,
    maxScore: 5,
    accuracyPercent: 80,
    durationSeconds: 180,
    questions: [
      {
        questionText: "What is the SI unit of impulse?",
        options: ["N s", "N m", "J s", "kg m/s²"],
        selectedIndex: 0,
        correctIndex: 0,
        explanation: "Impulse equals change in momentum (F × Δt), unit is N·s.",
        pyqTag: "Class 11 NCERT",
      },
    ],
    createdAt: ts,
    updatedAt: ts,
  };

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("attempts").doc("attempt_1").set(validAttempt)
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("attempts").get()
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("attempts").doc("attempt_2").set({
      ...validAttempt,
      id: "attempt_2",
    })
  );

  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("attempts").get());
});
