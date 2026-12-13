// =====================================================
// HOSPITAL INFORMATION
// =====================================================

function showInfo(type, event) {

    event.preventDefault();

    const overlay = document.getElementById("infoOverlay");
    const title = document.getElementById("infoTitle");
    const text = document.getElementById("infoText");
    const details = document.getElementById("infoDetails");
    const icon = document.getElementById("infoIcon");

    // ---------------- PATIENTS ----------------

    if (type === "patients") {

        title.innerText = "Patient Management";

        text.innerText =
            "Our patient management system helps hospital staff " +
            "manage patient information quickly, safely and efficiently.";

        icon.innerHTML =
            '<i class="fa-solid fa-users"></i>';

        details.innerHTML = `
            <p>
                <i class="fa-solid fa-user-plus"></i>
                Add and register new patients
            </p>

            <p>
                <i class="fa-solid fa-magnifying-glass"></i>
                Search patient records
            </p>

            <p>
                <i class="fa-solid fa-pen"></i>
                Update patient information
            </p>

            <p>
                <i class="fa-solid fa-trash"></i>
                Delete patient records
            </p>

            <p>
                <i class="fa-solid fa-list"></i>
                View all patients
            </p>
        `;
    }

    // ---------------- DOCTORS ----------------

    else if (type === "doctors") {

        title.innerText = "Our Doctors";

        text.innerText =
            "Our experienced medical professionals are committed " +
            "to providing compassionate and high-quality healthcare.";

        icon.innerHTML =
            '<i class="fa-solid fa-user-doctor"></i>';

        details.innerHTML = `
            <p>
                <i class="fa-solid fa-stethoscope"></i>
                Experienced medical professionals
            </p>

            <p>
                <i class="fa-solid fa-heart-pulse"></i>
                Patient-focused treatment
            </p>

            <p>
                <i class="fa-solid fa-hospital-user"></i>
                Multiple medical departments
            </p>

            <p>
                <i class="fa-solid fa-clock"></i>
                Available for emergency care
            </p>
        `;
    }

    // ---------------- SERVICES ----------------

    else if (type === "services") {

        title.innerText = "Healthcare Services";

        text.innerText =
            "We provide a wide range of healthcare services " +
            "designed to support patients throughout their treatment journey.";

        icon.innerHTML =
            '<i class="fa-solid fa-heart-pulse"></i>';

        details.innerHTML = `
            <p>
                <i class="fa-solid fa-user-injured"></i>
                Patient Management
            </p>

            <p>
                <i class="fa-solid fa-truck-medical"></i>
                Emergency Care
            </p>

            <p>
                <i class="fa-solid fa-calendar-check"></i>
                Doctor Appointments
            </p>

            <p>
                <i class="fa-solid fa-hospital"></i>
                Hospital Support
            </p>

            <p>
                <i class="fa-solid fa-prescription-bottle-medical"></i>
                Pharmacy Services
            </p>
        `;
    }

    // ---------------- ABOUT US ----------------

    else if (type === "about") {

        title.innerText = "About Medicare Hospital";

        text.innerText =
            "Medicare Hospital is built around one simple belief: " +
            "every patient deserves safe, respectful and compassionate care.";

        icon.innerHTML =
            '<i class="fa-solid fa-hospital"></i>';

        details.innerHTML = `
            <p>
                <i class="fa-solid fa-shield-heart"></i>
                Patient safety is our priority
            </p>

            <p>
                <i class="fa-solid fa-hand-holding-heart"></i>
                Compassionate healthcare
            </p>

            <p>
                <i class="fa-solid fa-user-doctor"></i>
                Professional medical staff
            </p>

            <p>
                <i class="fa-solid fa-microscope"></i>
                Modern healthcare technology
            </p>
        `;
    }

    // ---------------- CONTACT ----------------

    else if (type === "contact") {

        title.innerText = "Contact Us";

        text.innerText =
            "Our support team is here to help you with " +
            "appointments, patient information and hospital services.";

        icon.innerHTML =
            '<i class="fa-solid fa-phone"></i>';

        details.innerHTML = `
            <p>
                <i class="fa-solid fa-location-dot"></i>
                Medicare Hospital, Main Road, Bengaluru
            </p>

            <p>
                <i class="fa-solid fa-phone"></i>
                Emergency: 108
            </p>

            <p>
                <i class="fa-solid fa-phone"></i>
                Reception: +91 98765 43210
            </p>

            <p>
                <i class="fa-solid fa-envelope"></i>
                Email: care@medicarehospital.com
            </p>

            <p>
                <i class="fa-solid fa-clock"></i>
                Open 24 Hours
            </p>
        `;
    }

    overlay.classList.add("show");
}


// =====================================================
// CLOSE INFORMATION POPUP
// =====================================================

function closeInfo() {

    document
        .getElementById("infoOverlay")
        .classList.remove("show");

}


// =====================================================
// CLOSE WHEN CLICKING OUTSIDE
// =====================================================

document
    .getElementById("infoOverlay")
    .addEventListener("click", function(event) {

        if (event.target === this) {
            closeInfo();
        }

    });


// =====================================================
// HOME
// =====================================================

function goHome(event) {

    event.preventDefault();

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });

}


// =====================================================
// LOGIN
// =====================================================

function openLogin() {

    document
        .getElementById("loginOverlay")
        .classList.add("show");

}


function closeLogin() {

    document
        .getElementById("loginOverlay")
        .classList.remove("show");

}


function loginUser(event) {

    event.preventDefault();

    const email =
        document.getElementById("email").value;

    alert(
        "Welcome to Medicare Hospital!\n\n" +
        "Login submitted for: " + email
    );

    closeLogin();

}


 


function showSignup(event) {
    if (event) event.preventDefault();

    window.location.href = "register.html";
}



// =====================================================
// GET STARTED
// =====================================================

function goToServices() {

    document
        .getElementById("services")
        .scrollIntoView({
            behavior: "smooth"
        });

}


function showAbout() {

    document
        .getElementById("about")
        .scrollIntoView({
            behavior: "smooth"
        });

}


fetch("http://localhost:8080/")
    .then(response => {
        if (!response.ok) {
            throw new Error("Server returned " + response.status);
        }
        return response.text();
    })
    .then(data => {
        console.log("Java connection successful:", data);
    })
    .catch(error => {
        console.error("Java connection failed:", error);
    });

    // ================= PATIENT FORM =================

function openPatientForm(event) {

    if (event) {
        event.preventDefault();
    }

    document.getElementById("patientOverlay").style.display = "flex";
}

function closePatientForm() {

    document.getElementById("patientOverlay").style.display = "none";
}
// ================= ADD PATIENT =================


async function addPatient(event) {
    event.preventDefault();

    const id = document.getElementById("patientId").value.trim();
    const name = document.getElementById("patientName").value.trim();
    const age = document.getElementById("patientAge").value.trim();
    const disease = document.getElementById("patientDisease").value.trim();

    if (!id || !name || !age || !disease) {
        alert("Please fill in all patient details.");
        return;
    }

    if (Number(id) <= 0 || Number(age) <= 0) {
        alert("Patient ID and age must be positive numbers.");
        return;
    }

    const data = new URLSearchParams({
        id,
        name,
        age,
        disease
    });

    try {
        const response = await fetch("http://localhost:8080/addPatient", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: data.toString()
        });

        const result = await response.text();

        if (!response.ok) {
            alert("Could not add patient:\n" + result);
            return;
        }

        alert(result);

// Verify that the new patient is available from the server
const checkResponse = await fetch("http://localhost:8080/patients");
const patientRecords = await checkResponse.text();

console.log("Patient records after adding:", patientRecords);

const newPatientId = id;
const patientExists = patientRecords
    .split(/\r?\n/)
    .some(line => line.split("|")[0]?.trim() === newPatientId);

if (patientExists) {
    alert("Verified: Patient ID " + newPatientId + " is present on the server.");
} else {
    alert("The server reported success, but Patient ID " + newPatientId +
          " was not found. Please check the Java server.");
}

document.getElementById("patientId").value = "";
        document.getElementById("patientName").value = "";
        document.getElementById("patientAge").value = "";
        document.getElementById("patientDisease").value = "";

        closePatientForm();
    } catch (error) {
        console.error("Java server connection error:", error);
        alert("Java server is unavailable. Please check that it is running.");
    }
}

// ================= VIEW PATIENTS =================





async function viewPatients(event) {
    if (event) {
        event.preventDefault();
    }

    try {
        const response = await fetch(
            "http://localhost:8080/patients?t=" + Date.now(),
            { cache: "no-store" }
        );

        if (!response.ok) {
            alert("Unable to load patients. Status: " + response.status);
            return;
        }

        const data = await response.text();
        console.log("Complete patient response:", data);

        const patients = data
            .split(/\r?\n/)
            .filter(line => line.trim() !== "")
            .map(line => {
                const details = line.split("|").map(value => value.trim());

                if (details.length < 4 || !/^\d+$/.test(details[0])) {
                    return null;
                }

                return {
                    id: details[0],
                    name: details[1],
                    age: details[2],
                    disease: details.slice(3).join("|")
                };
            })
            .filter(patient => patient !== null);

        console.log("Total patients received:", patients.length);
        console.table(patients);

        if (patients.length === 0) {
            alert("No patient records found.");
            return;
        }

        const message = patients.map((patient, index) =>
            `${index + 1}. Patient ID: ${patient.id}\n` +
            `Name: ${patient.name}\n` +
            `Age: ${patient.age}\n` +
            `Disease: ${patient.disease}`
        ).join("\n\n----------------------\n\n");

        
let patientWindow = document.getElementById("patientListWindow");

if (!patientWindow) {
    patientWindow = document.createElement("div");
    patientWindow.id = "patientListWindow";

    Object.assign(patientWindow.style, {
        position: "fixed",
        inset: "0",
        background: "rgba(0, 0, 0, 0.65)",
        zIndex: "99999",
        display: "flex",
        justifyContent: "center",
        alignItems: "center",
        padding: "20px",
        boxSizing: "border-box"
    });

    document.body.appendChild(patientWindow);
}

patientWindow.innerHTML = `
    <div style="
        background: white;
        width: 100%;
        max-width: 750px;
        max-height: 85vh;
        overflow-y: auto;
        padding: 24px;
        border-radius: 14px;
        box-sizing: border-box;
        color: #222;
    ">
        <h2 style="color: #075b43; margin-top: 0;">
            Patient Records (${patients.length})
        </h2>

        ${patients.map(patient => `
            <div style="
                border: 1px solid #ddd;
                border-radius: 8px;
                padding: 14px;
                margin-bottom: 12px;
            ">
                <strong>Patient ID:</strong> ${patient.id}<br>
                <strong>Name:</strong> ${escapePatientText(patient.name)}<br>
                <strong>Age:</strong> ${escapePatientText(patient.age)}<br>
                <strong>Disease:</strong> ${escapePatientText(patient.disease)}
            </div>
        `).join("")}

        <button onclick="
            document.getElementById('patientListWindow').remove()
        " style="
            background: #075b43;
            color: white;
            border: none;
            padding: 12px 22px;
            border-radius: 7px;
            cursor: pointer;
                ">Close</button>
    </div>
`;


    } catch (error) {
        console.error("Error loading patients:", error);
        alert("Could not connect to the Java server.");
    }
}


function escapePatientText(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}


// ================= SEARCH PATIENT =================

function searchPatient() {

    const id = prompt("Enter Patient ID:");

    if (!id) return;

    fetch("http://localhost:8080/searchPatient?id=" + encodeURIComponent(id))
        .then(response => {
            if (!response.ok) throw new Error();
            return response.text();
        })

        .then(data => {

            const details = data.split("|");

            alert(
                "PATIENT FOUND\n\n" +
                "Patient ID: " + details[0] + "\n" +
                "Name: " + details[1] + "\n" +
                "Age: " + details[2] + "\n" +
                "Disease: " + details[3]
            );
        })

        .catch(() => {
            alert("Patient not found.");
        });
}


// ================= DELETE PATIENT =================

function deletePatient() {

    const id = prompt("Enter Patient ID to delete:");

    if (!id) return;

    fetch("http://localhost:8080/deletePatient?id=" + encodeURIComponent(id))
        .then(response => response.text())

        .then(result => {

            alert(result);

        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


// ================= WAITING QUEUE =================

function addToQueue() {

    const id = prompt("Enter Patient ID:");

    if (!id) return;

    fetch("http://localhost:8080/enqueue?id=" + encodeURIComponent(id))
        .then(response => response.text())

        .then(result => {
            alert(result);
        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


function callNextPatient() {

    fetch("http://localhost:8080/dequeue")

        .then(response => response.text())

        .then(result => {
            alert(result);
        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


// ================= EMERGENCY STACK =================

function addEmergencyPatient() {

    const id = prompt("Enter Emergency Patient ID:");

    if (!id) return;

    fetch("http://localhost:8080/emergencyPush?id=" + encodeURIComponent(id))
    

        .then(response => response.text())

        .then(result => {
            alert(result);
        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


function treatEmergencyPatient() {

    fetch("http://localhost:8080/emergencyPop")
        .then(response => response.text())

        .then(result => {
            alert(result);
        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


// ================= DISCHARGE =================

function dischargePatient() {

    const id = prompt("Enter Patient ID to discharge:");

    if (!id) return;

    fetch("http://localhost:8080/discharge?id=" + encodeURIComponent(id))
    

        .then(response => response.text())

        .then(result => {
            alert(result);
        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


// ================= DISCHARGE HISTORY =================


async function viewDischargeHistory() {
    try {
        const response = await fetch(
            "http://localhost:8080/dischargeHistory?t=" + Date.now(),
            { cache: "no-store" }
        );

        if (!response.ok) {
            alert("Unable to load discharge history. Status: " + response.status);
            return;
        }

        const data = await response.text();
        console.log("Complete discharge history:", data);

        if (!data.trim()) {
            alert("No discharge history found.");
            return;
        }

        const patients = data
            .split(/\r?\n/)
            .filter(line => line.trim() !== "")
            .map(line => {
                const details = line.split("|").map(value => value.trim());

                if (details.length < 4 || !/^\d+$/.test(details[0])) {
                    return null;
                }

                return {
                    id: details[0],
                    name: details[1],
                    age: details[2],
                    disease: details.slice(3).join("|")
                };
            })
            .filter(Boolean);

        console.log("Total discharged patients:", patients.length);

        if (patients.length === 0) {
            alert("No valid discharge records found. Check the Console.");
            return;
        }

        let historyWindow = document.getElementById("dischargeHistoryWindow");

        if (!historyWindow) {
            historyWindow = document.createElement("div");
            historyWindow.id = "dischargeHistoryWindow";

            Object.assign(historyWindow.style, {
                position: "fixed",
                inset: "0",
                background: "rgba(0,0,0,0.65)",
                zIndex: "100000",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "20px",
                boxSizing: "border-box"
            });

            document.body.appendChild(historyWindow);
        }

        historyWindow.innerHTML = `
            <div style="
                background: white;
                color: #222;
                width: 100%;
                max-width: 750px;
                max-height: 85vh;
                overflow-y: auto;
                padding: 24px;
                border-radius: 14px;
                box-sizing: border-box;
            ">
                <h2 style="color: #075b43; margin-top: 0;">
                    Discharge History (${patients.length})
                </h2>

                ${patients.map(patient => `
                    <div style="
                        border: 1px solid #ddd;
                        border-radius: 8px;
                        padding: 14px;
                        margin-bottom: 12px;
                    ">
                        <strong>Patient ID:</strong> ${escapePatientText(patient.id)}<br>
                        <strong>Name:</strong> ${escapePatientText(patient.name)}<br>
                        <strong>Age:</strong> ${escapePatientText(patient.age)}<br>
                        <strong>Disease:</strong> ${escapePatientText(patient.disease)}
                    </div>
                `).join("")}

                <button id="closeDischargeHistory" style="
                    background: #075b43;
                    color: white;
                    border: none;
                    padding: 12px 22px;
                    border-radius: 7px;
                    cursor: pointer;
                ">Close</button>
            </div>
        `;

        document.getElementById("closeDischargeHistory").onclick = () => {
            historyWindow.remove();
        };

    } catch (error) {
        console.error("Error loading discharge history:", error);
        alert("Could not connect to the Java server.");
    }
}


// ================= SORT PATIENTS =================

function sortPatients() {

    fetch("http://localhost:8080/sortPatients")
        .then(response => response.text())

        .then(result => {

            alert(result);

        })

        .catch(() => {
            alert("Could not connect to Java server.");
        });
}


// ================= EXPRESSION HANDLING =================

function evaluateExpression() {

    const expression =
        prompt("Enter POSTFIX expression:\nExample: 5 3 + 2 *");

    if (!expression) return;

   fetch("http://localhost:8080/expression?value=" + encodeURIComponent(expression))
    

        .then(response => response.text())

        .then(result => {

            alert(result);

        })

        .catch(() => {
            alert("Invalid expression.");
        });
    }
    
function bstOperation(operation) {
    if (operation === "search") {
        const id = prompt("Enter Patient ID to search in BST:");
        if (!id) return;

        fetch("http://localhost:8080/bst/search?id=" + encodeURIComponent(id))
            .then(response => response.text())
            .then(alert)
            .catch(() => alert("BST search failed."));
        return;
    }

    fetch("http://localhost:8080/bst/" + operation)
        .then(response => response.text())
        .then(alert)
        .catch(() => alert("BST operation failed."));
}

function graphOperation(path) {
    fetch("http://localhost:8080/graph" + path)
        .then(response => response.text())
        .then(alert)
        .catch(() => alert("Graph operation failed."));
}


function openOperationSection(section) {
    const sections = {
        patients: {
    title: "Patient Management",
    buttons: [
        ["Add Patient", () => openPatientForm()],
        ["Refresh Patient Records", () => viewPatients()],
        ["Search Patient", () => searchPatient()],
        ["Delete Patient", () => deletePatient()]
    ]
},
        queue: {
            title: "Waiting Queue",
            buttons: [
                ["Add to Waiting Queue", () => addToQueue()],
                ["Call Next Patient", () => callNextPatient()]
            ]
        },
        emergency: {
            title: "Emergency Management",
            buttons: [
                ["Add Emergency Patient", () => addEmergencyPatient()],
                ["Treat Emergency Patient", () => treatEmergencyPatient()]
            ]
        },
        discharge: {
            title: "Discharge Management",
            buttons: [
                ["Discharge Patient", () => dischargePatient()],
                ["View Discharge History", () => viewDischargeHistory()]
            ]
        },
        sorting: {
            title: "Patient Sorting",
            buttons: [
                ["Sort Patient Records", () => sortPatients()]
            ]
        },
        structures: {
            title: "Data Structures Lab",
            buttons: [
                ["Evaluate Expression", () => evaluateExpression()],
                ["BST Inorder", () => bstOperation("inorder")],
                ["BST Preorder", () => bstOperation("preorder")],
                ["BST Postorder", () => bstOperation("postorder")],
                ["BST Search", () => bstOperation("search")],
                ["View Hospital Graph", () => graphOperation("")],
                ["Graph BFS", () => graphOperation("/bfs")],
                ["Graph DFS", () => graphOperation("/dfs")]
            ]
        }
    };

    const selected = sections[section];
    if (!selected) return;

    document.getElementById("operationTitle").textContent =
        selected.title;

    const container = document.getElementById("operationButtons");
    container.replaceChildren();

    selected.buttons.forEach(([label, action]) => {
        const button = document.createElement("button");
        button.type = "button";
        button.textContent = label;
        button.addEventListener("click", action);
        container.appendChild(button);
    });

    document.getElementById("operationsDashboard")
        .querySelector(".operations-grid").hidden = true;

    document.getElementById("operationsDashboard")
        .querySelector(".dashboard-subtitle").hidden = true;

    document.getElementById("operationTitle").scrollIntoView({
        behavior: "smooth",
        block: "start"
    });

    document.getElementById("operationDetails").hidden = false;
    if (section === "patients") {
    viewPatients();
}
}

function closeOperationSection() {
    document.getElementById("operationDetails").hidden = true;

    document.getElementById("operationsDashboard")
        .querySelector(".operations-grid").hidden = false;

    document.getElementById("operationsDashboard")
        .querySelector(".dashboard-subtitle").hidden = false;

    document.getElementById("operationsDashboard")
        .scrollIntoView({ behavior: "smooth", block: "start" });
}
function showPatientDashboard(event) {
    if (event) event.preventDefault();

    const dashboard = document.getElementById("operationsDashboard");

    if (!dashboard) return;

    dashboard.hidden = false;
    dashboard.scrollIntoView({
        behavior: "smooth",
        block: "start"
    });
}


function goHome(event) {
    if (event) event.preventDefault();

    const dashboard = document.getElementById("operationsDashboard");

    if (dashboard) {
        dashboard.hidden = true;
    }

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

function closePatientDashboard() {
    const dashboard = document.getElementById("operationsDashboard");

    if (dashboard) {
        dashboard.hidden = true;
    }

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

function returnToLogin(event) {
    if (event) event.preventDefault();

    window.location.href = "index.html?login=1";
}

function showSignup(event) {
    event.preventDefault();

    document.getElementById("loginContent").style.display = "none";
    document.getElementById("signupContent").style.display = "block";
}

function showLoginForm(event) {
    event.preventDefault();

    document.getElementById("signupContent").style.display = "none";
    document.getElementById("loginContent").style.display = "block";
}

document.getElementById("popupSignupForm")?.addEventListener(
    "submit", async function (event) {
        event.preventDefault();

        const name = document.getElementById("popupFullName").value.trim();
        const email = document.getElementById("popupEmail").value.trim();
        const phone = document.getElementById("popupPhone").value.trim();
        const password = document.getElementById("popupPassword").value;
        const confirmPassword =
            document.getElementById("popupConfirmPassword").value;
        const message = document.getElementById("popupSignupMessage");
        const submitButton = this.querySelector('button[type="submit"]');

        if (password !== confirmPassword) {
            message.style.color = "#b42318";
            message.textContent = "Passwords do not match.";
            alert("Passwords do not match!");
            return;
        }

        message.style.color = "#075b43";
        message.textContent = "Creating your account...";
        submitButton.disabled = true;

        try {
            const response = await fetch("/register", {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: new URLSearchParams({
                    name: name,
                    email: email,
                    phone: phone,
                    password: password
                })
            });

            const result = await response.text();

            if (response.ok) {
                message.style.color = "#075b43";
                message.textContent = result;
                alert("Sign up successful! You can now log in.");
                this.reset();
            } else {
                message.style.color = "#b42318";
                message.textContent = result;
                alert("Sign up failed: " + result);
            }
        } catch (error) {
            message.style.color = "#b42318";
            message.textContent =
                "Cannot connect to the server. Please try again.";
            alert("Registration failed. Check whether the Java server is running.");
        } finally {
            submitButton.disabled = false;
        }
    }
);

