// Environment variable for backend API. 
// Change this to your Render/Railway backend URL once deployed.
const API_BASE_URL = 'http://localhost:8080';

let currentStudentId = null;

document.addEventListener('DOMContentLoaded', () => {
    switchTab('dashboard');
    loadDashboard();
    loadStudents();

    // Form Submits
    document.getElementById('add-student-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const student = {
            name: document.getElementById('s-name').value,
            rollNumber: document.getElementById('s-roll').value,
            className: document.getElementById('s-class').value
        };
        await fetch(`${API_BASE_URL}/api/students`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(student)
        });
        closeModal('add-student-modal');
        document.getElementById('add-student-form').reset();
        loadStudents();
        loadDashboard();
    });

    document.getElementById('mark-attendance-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const isPresent = document.querySelector('input[name="attendanceStatus"]:checked').value === 'true';
        const dateVal = document.getElementById('attendance-date').value;
        const payload = { present: isPresent };
        if (dateVal) {
            payload.date = dateVal;
        }

        if (currentStudentId) {
            await fetch(`${API_BASE_URL}/api/students/${currentStudentId}/attendance`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });
            closeModal('mark-attendance-modal');
            document.getElementById('mark-attendance-form').reset();
            viewStudentLocal(currentStudentId);
            loadStudents();
        }
    });

    document.getElementById('add-marks-form').addEventListener('submit', async (e) => {
        e.preventDefault();
        const marks = {
            sub1Name: document.getElementById('m-sub1-name').value,
            subject1: parseInt(document.getElementById('m-sub1').value),
            sub2Name: document.getElementById('m-sub2-name').value,
            subject2: parseInt(document.getElementById('m-sub2').value),
            sub3Name: document.getElementById('m-sub3-name').value,
            subject3: parseInt(document.getElementById('m-sub3').value),
            sub4Name: document.getElementById('m-sub4-name').value,
            subject4: parseInt(document.getElementById('m-sub4').value),
            sub5Name: document.getElementById('m-sub5-name').value,
            subject5: parseInt(document.getElementById('m-sub5').value)
        };
        if (currentStudentId) {
            await fetch(`${API_BASE_URL}/api/students/${currentStudentId}/marks`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(marks)
            });
            closeModal('add-marks-modal');
            document.getElementById('add-marks-form').reset();
            viewStudentLocal(currentStudentId);
            loadStudents();
            loadDashboard();
        }
    });
});

function toggleTheme() {
    document.body.classList.toggle('light-theme');
    document.body.classList.toggle('dark-theme');
}

function switchTab(tabId) {
    document.querySelectorAll('.view').forEach(el => el.classList.remove('active'));
    document.getElementById(`${tabId}-view`).classList.add('active');
    
    document.querySelectorAll('.sidebar li').forEach(el => el.classList.remove('active'));
    event.currentTarget?.classList?.add('active');
}

function openModal(id) {
    document.getElementById(id).style.display = 'flex';
}

function closeModal(id) {
    document.getElementById(id).style.display = 'none';
}

async function deleteStudentLocal() {
    if (!currentStudentId) return;
    if (!confirm("Are you sure you want to delete this student data?")) return;
    
    await fetch(`${API_BASE_URL}/api/students/${currentStudentId}`, {
        method: 'DELETE'
    });
    
    closeModal('student-detail-modal');
    currentStudentId = null;
    loadStudents();
    loadDashboard();
}

async function loadDashboard() {
    const res = await fetch(`${API_BASE_URL}/api/students`);
    const students = await res.json();
    document.getElementById('total-students-count').innerText = students.length;

    const topRes = await fetch(`${API_BASE_URL}/api/students/top`);
    const topPerformers = await topRes.json();
    
    const container = document.getElementById('top-performers-container');
    container.innerHTML = '';
    
    if (topPerformers.length === 0) {
        container.innerHTML = '<p style="color:var(--text-muted)">No marks data available yet.</p>';
        return;
    }

    topPerformers.forEach(student => {
        const latestMarks = student.marksRecords[student.marksRecords.length - 1];
        container.innerHTML += `
            <div class="performer-card">
                <h4>${student.name}</h4>
                <p>Roll: ${student.rollNumber} | Class: ${student.className}</p>
                <div style="display: flex; justify-content: space-between; align-items: center; margin-top: 16px;">
                    <div>
                        <div style="font-size: 1.5rem; font-weight: 700;">${latestMarks.percentage.toFixed(1)}%</div>
                        <div style="font-size: 0.8rem; color: var(--text-muted);">Percentage</div>
                    </div>
                    <div>
                        <span class="badge ${latestMarks.grade}">Grade ${latestMarks.grade}</span>
                    </div>
                </div>
                <div class="progress-bg">
                    <div class="progress-bar" style="width: ${latestMarks.percentage}%;"></div>
                </div>
            </div>
        `;
    });
}

async function loadStudents(query = '') {
    const url = query ? `${API_BASE_URL}/api/students/search?query=${encodeURIComponent(query)}` : `${API_BASE_URL}/api/students`;
    const res = await fetch(url);
    const students = await res.json();
    
    const tbody = document.getElementById('students-table-body');
    tbody.innerHTML = '';
    
    students.forEach(student => {
        let attPct = student.attendancePercentage;
        let latestMarks = student.marksRecords.length > 0 ? student.marksRecords[student.marksRecords.length - 1] : null;
        let resultLabel = latestMarks ? `<span class="badge ${latestMarks.result}">${latestMarks.result} (${latestMarks.grade})</span>` : 'N/A';

        tbody.innerHTML += `
            <tr>
                <td>${student.rollNumber}</td>
                <td><strong>${student.name}</strong></td>
                <td>${student.className}</td>
                <td>${attPct.toFixed(1)}%</td>
                <td>${resultLabel}</td>
                <td>
                    <button class="btn btn-secondary" onclick="viewStudentLocal('${student.id}')">View</button>
                </td>
            </tr>
        `;
    });
}

let handleSearchTimeout;
function handleSearch() {
    clearTimeout(handleSearchTimeout);
    handleSearchTimeout = setTimeout(() => {
        const query = document.getElementById('search-input').value;
        loadStudents(query);
    }, 300);
}

async function viewStudentLocal(id) {
    currentStudentId = id;
    const res = await fetch(`${API_BASE_URL}/api/students/${id}`);
    const student = await res.json();
    
    const content = document.getElementById('student-detail-content');
    
    // Process attendance dots
    let recentAtt = student.attendanceRecords.slice(-5);
    let attDots = recentAtt.map(r => `<div class="att-dot ${r.present ? 'att-present' : 'att-absent'}" title="${r.date}: ${r.present?'Present':'Absent'}"></div>`).join('');
    if(attDots === '') attDots = '<span style="color:var(--text-muted); font-size: 0.9rem;">No attendance data</span>';

    // Process marks history
    let marksHistoryHtml = '';
    if (student.marksRecords.length > 0) {
        const latestMarks = student.marksRecords[student.marksRecords.length - 1];
        marksHistoryHtml = `
            <div style="background: var(--bg-color); padding: 16px; border-radius: 8px; margin-top: 16px; border: 1px solid var(--border-color);">
                <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                    <strong>Latest Result (${latestMarks.entryDate})</strong>
                    <span class="badge ${latestMarks.result}">${latestMarks.result}</span>
                </div>
                <div style="font-size: 0.9rem; margin-bottom: 8px;">
                    ${latestMarks.sub1Name}: ${latestMarks.subject1}, 
                    ${latestMarks.sub2Name}: ${latestMarks.subject2}, 
                    ${latestMarks.sub3Name}: ${latestMarks.subject3}, <br>
                    ${latestMarks.sub4Name}: ${latestMarks.subject4}, 
                    ${latestMarks.sub5Name}: ${latestMarks.subject5}
                </div>
                <p>Total: ${latestMarks.totalMarks}/500 | Percentage: ${latestMarks.percentage.toFixed(1)}% | Grade: <span class="badge ${latestMarks.grade}">${latestMarks.grade}</span></p>
                <p style="margin-top: 8px; font-size: 0.9rem;">Trend: <strong>${student.performanceTrend}</strong></p>
            </div>
        `;
    } else {
        marksHistoryHtml = '<p style="color:var(--text-muted); font-size: 0.9rem;">No marks entered yet.</p>';
    }

    content.innerHTML = `
        <div class="student-detail-header">
            <div>
                <h2 style="margin-bottom:4px;">${student.name}</h2>
                <span class="badge" style="background: var(--border-color); color: var(--text-main);">Roll: ${student.rollNumber} | Class: ${student.className}</span>
            </div>
            <div style="text-align: right;">
                <h3 style="color: var(--primary); font-size: 1.5rem;">${student.attendancePercentage.toFixed(1)}%</h3>
                <span style="font-size: 0.8rem; color: var(--text-muted);">Attendance</span>
            </div>
        </div>
        
        <div class="student-detail-body">
            <h3>Recent Attendance (Last 5)</h3>
            <div class="attendance-grid">
                ${attDots}
            </div>

            <h3>Academic Progress</h3>
            ${marksHistoryHtml}
        </div>
    `;

    openModal('student-detail-modal');
}
