// Spring Boot API base URL
const API_BASE = "http://localhost:8080/studentController";

const addForm = document.getElementById("addForm");
const searchForm = document.getElementById("searchForm");
const updateForm = document.getElementById("updateForm");
const studentTable = document.getElementById("studentTable");
const searchResult = document.getElementById("searchResult");
const messageBox = document.getElementById("message");
const apiStatus = document.getElementById("apiStatus");

function showMessage(message, type = "success") {
  messageBox.textContent = message;
  messageBox.className = `message show ${type}`;
}

function getErrorMessage(data, fallback) {
  if (typeof data === "string" && data.trim()) return data;
  if (data && typeof data === "object") {
    return data.message || data.error || fallback;
  }
  return fallback;
}

async function request(url, options = {}) {
  const response = await fetch(url, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      ...(options.headers || {})
    }
  });

  const text = await response.text();
  let data = null;

  if (text) {
    try {
      data = JSON.parse(text);
    } catch {
      data = text;
    }
  }

  if (!response.ok) {
    throw new Error(getErrorMessage(data, `Request failed (${response.status})`));
  }

  return data;
}

function readStudent(prefix) {
  return {
    id: Number(document.getElementById(`${prefix}Id`).value),
    name: document.getElementById(`${prefix}Name`).value.trim(),
    dep: document.getElementById(`${prefix}Dep`).value.trim(),
    age: Number(document.getElementById(`${prefix}Age`).value)
  };
}

function escapeHTML(value) {
  return String(value).replace(/[&<>"']/g, char => ({
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;"
  })[char]);
}

function showStudent(student) {
  searchResult.classList.remove("empty");

  if (!student || typeof student !== "object") {
    searchResult.textContent = "No student data was returned.";
    return;
  }

  searchResult.innerHTML = `
    <div class="student-details">
      <div><span>Student ID</span><strong>${escapeHTML(student.id ?? "")}</strong></div>
      <div><span>Name</span><strong>${escapeHTML(student.name ?? "")}</strong></div>
      <div><span>Department</span><strong>${escapeHTML(student.dep ?? "")}</strong></div>
      <div><span>Age</span><strong>${escapeHTML(student.age ?? "")}</strong></div>
    </div>`;
}

// POST /studentController/student
addForm.addEventListener("submit", async event => {
  event.preventDefault();
  const student = readStudent("add");

  try {
    await request(`${API_BASE}/student`, {
      method: "POST",
      body: JSON.stringify(student)
    });
    showMessage("Student added successfully.");
    addForm.reset();
    await loadAllStudents();
  } catch (error) {
    showMessage(error.message, "error");
  }
});

// GET /studentController/getit/{id}
searchForm.addEventListener("submit", async event => {
  event.preventDefault();
  const id = document.getElementById("searchId").value;

  try {
    const student = await request(`${API_BASE}/getit/${encodeURIComponent(id)}`);
    showStudent(student);
    showMessage("Student found successfully.");
  } catch (error) {
    searchResult.textContent = "Student could not be found.";
    searchResult.classList.add("empty");
    showMessage(error.message, "error");
  }
});

// PUT /studentController/updata/{id}
updateForm.addEventListener("submit", async event => {
  event.preventDefault();
  const student = readStudent("update");
  const id = student.id;
  delete student.id;

  try {
    await request(`${API_BASE}/updata/${encodeURIComponent(id)}`, {
      method: "PUT",
      body: JSON.stringify(student)
    });
    showMessage("Student updated successfully.");
    updateForm.reset();
    await loadAllStudents();
  } catch (error) {
    showMessage(error.message, "error");
  }
});

// GET /studentController/getAllinfo
async function loadAllStudents() {
  studentTable.innerHTML =
    '<tr><td colspan="5" class="empty-cell">Loading students…</td></tr>';

  try {
    const students = await request(`${API_BASE}/getAllinfo`);

    if (!Array.isArray(students) || students.length === 0) {
      studentTable.innerHTML =
        '<tr><td colspan="5" class="empty-cell">No student records found.</td></tr>';
      return;
    }

    studentTable.innerHTML = students.map(student => `
      <tr>
        <td>${escapeHTML(student.id ?? "")}</td>
        <td>${escapeHTML(student.name ?? "")}</td>
        <td>${escapeHTML(student.dep ?? "")}</td>
        <td>${escapeHTML(student.age ?? "")}</td>
        <td>
          <button class="delete-btn"
            data-id="${escapeHTML(student.id ?? "")}" type="button">
            Delete
          </button>
        </td>
      </tr>
    `).join("");
  } catch (error) {
    studentTable.innerHTML =
      `<tr><td colspan="5" class="empty-cell">${escapeHTML(error.message)}</td></tr>`;
    showMessage(error.message, "error");
  }
}

studentTable.addEventListener("click", async event => {
  const button = event.target.closest(".delete-btn");
  if (!button) return;

  const id = button.dataset.id;
  if (!confirm(`Delete student ${id}?`)) return;

  try {
    await request(`${API_BASE}/deleteid/${encodeURIComponent(id)}`, {
      method: "DELETE"
    });
    showMessage(`Student ${id} deleted successfully.`);
    await loadAllStudents();
  } catch (error) {
    showMessage(error.message, "error");
  }
});

document.getElementById("refreshBtn").addEventListener("click", loadAllStudents);

// Check backend connection and load student records.
(async function initialise() {
  try {
    await loadAllStudents();
    apiStatus.textContent = "API: connected";
  } catch {
    apiStatus.textContent = "API: check backend";
  }
})();