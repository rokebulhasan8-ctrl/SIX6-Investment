import { initializeApp } from "https://www.gstatic.com/firebasejs/10.14.1/firebase-app.js";

import {
  getAuth,
  signInWithEmailAndPassword,
  onAuthStateChanged,
  signOut
} from "https://www.gstatic.com/firebasejs/10.14.1/firebase-auth.js";

import {
  getFirestore,
  collection,
  addDoc,
  query,
  orderBy,
  onSnapshot,
  serverTimestamp
} from "https://www.gstatic.com/firebasejs/10.14.1/firebase-firestore.js";

import { firebaseConfig } from "./firebase-config.js";

const app = initializeApp(firebaseConfig);
const auth = getAuth(app);
const db = getFirestore(app);

const loginForm = document.getElementById("loginForm");
const dashboard = document.getElementById("dashboard");
const loginMessage = document.getElementById("loginMessage");

const members = [
  "Md. Rokibul Hasan",
  "Md. Mokarom Hossain",
  "Ariful Islam Suzon",
  "Sazidur Rahman Bablu",
  "Md. Rasheduzzaman",
  "Tufazzal Hossen Tuhin"
];

function showMembers() {
  const list = document.getElementById("memberList");

  if (!list) return;

  list.innerHTML = members
    .map(member => `<li>${member}</li>`)
    .join("");
}

if (loginForm) {
  loginForm.addEventListener("submit", async event => {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;

    try {
      await signInWithEmailAndPassword(auth, email, password);
      loginMessage.textContent = "";
    } catch (error) {
      loginMessage.textContent = "Login failed: " + error.message;
    }
  });
}

const logoutButton = document.getElementById("logoutButton");

if (logoutButton) {
  logoutButton.addEventListener("click", () => signOut(auth));
}

onAuthStateChanged(auth, user => {
  if (loginForm) loginForm.hidden = !!user;
  if (dashboard) dashboard.hidden = !user;

  if (user) {
    showMembers();
    loadRecords();
  }
});

function loadRecords() {
  const recordList = document.getElementById("recordList");

  if (!recordList) return;

  const recordsQuery = query(
    collection(db, "records"),
    orderBy("createdAt", "desc")
  );

  onSnapshot(recordsQuery, snapshot => {
    recordList.innerHTML = "";

    snapshot.forEach(doc => {
      const record = doc.data();

      const item = document.createElement("li");

      item.textContent =
        `${record.description || ""} — ৳${record.amount || 0}`;

      recordList.appendChild(item);
    });
  }, error => {
    console.error("Firestore error:", error);
  });
}

console.log("SIX-6 Investment initialized successfully");
