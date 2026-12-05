// ICSE BANK 2027 — Exam Engine, Results, Marksheet, Planner, Timetable, Analytics, Leaderboard, Profile, Admin (Pages 13-21)

window.ExamAnalyticsPages = {
  activeTimer: null,

  clearExamTimer() {
    if (this.activeTimer) {
      clearInterval(this.activeTimer);
      this.activeTimer = null;
    }
  },

  async renderExamPage(root) {
    if (!LearningPages.requireAuth()) return;
    this.clearExamTimer();
    const params = new URLSearchParams(window.location.search);
    const initChapterId = params.get('chapterId') || '';
    const initSubjectId = params.get('subject') || '';
    const [subjects, chapters, pastAttempts] = await Promise.all([
      ICSE.api('/api/subjects'),
      ICSE.api('/api/chapters'),
      ICSE.api('/api/exams/my-attempts')
    ]);

    root.innerHTML = `
      <div class="container py-4">
        <div class="row g-4" id="examSetupContainer">
          <div class="col-lg-7">
            <div class="card-academic p-4">
              <span class="badge badge-verified mb-2">Automated Evaluation + PDF Marksheet</span>
              <h1 class="fw-bold text-navy mb-2">Online Examination Centre</h1>
              <p class="text-muted small mb-4">Launch a timed chapter test, subject mock exam, or weekly assessment. Answers are automatically evaluated against ICSE 2027 marking rules.</p>
              <form id="startExamForm">
                <div class="mb-3">
                  <label class="form-label fw-semibold">Examination Mode</label>
                  <select name="examMode" id="examModeSelect" class="form-select">
                    <option value="CHAPTER_TEST">Chapter Test</option>
                    <option value="SUBJECT_MOCK">Subject Mock Exam</option>
                    <option value="WEEKLY_ASSESSMENT">Weekly Mixed Assessment</option>
                  </select>
                </div>
                <div class="row g-3 mb-3">
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Subject</label>
                    <select name="subjectId" id="examSubjectSelect" class="form-select">
                      <option value="">All Subjects (Mixed)</option>
                      ${subjects.map(s => `<option value="${s.id}" ${initSubjectId == s.id ? 'selected' : ''}>${ICSE.esc(s.name)}</option>`).join('')}
                    </select>
                  </div>
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Chapter (Optional for Subject Mock)</label>
                    <select name="chapterId" id="examChapterSelect" class="form-select">
                      <option value="">All Chapters in Subject</option>
                      ${chapters.map(c => `<option value="${c.id}" ${initChapterId == c.id ? 'selected' : ''}>${ICSE.esc(c.subjectCode)} Ch.${c.chapterNumber}: ${ICSE.esc(c.title)}</option>`).join('')}
                    </select>
                  </div>
                </div>
                <div class="mb-4">
                  <label class="form-label fw-semibold">Number of Questions</label>
                  <input type="number" name="questionCount" class="form-control" value="6" min="3" max="25" required />
                </div>
                <button type="submit" class="btn btn-emerald btn-lg w-100"><i class="bi bi-play-circle me-2"></i>Start Timed Examination</button>
              </form>
            </div>
          </div>

          <div class="col-lg-5">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Past Evaluated Attempts (${pastAttempts.length})</h5>
              ${pastAttempts.length === 0
                ? '<p class="text-muted small">Your evaluated exams and downloadable marksheets will appear here.</p>'
                : `<div class="list-group list-group-flush">
                    ${pastAttempts.slice(0, 6).map(a => `
                      <div class="list-group-item px-0 d-flex justify-content-between align-items-center small">
                        <div>
                          <div class="fw-bold text-navy">${ICSE.esc(a.examTitle)}</div>
                          <div class="text-muted">${a.obtainedMarks}/${a.totalMarks} (${a.percentage}% · ${ICSE.esc(a.grade)})</div>
                        </div>
                        <div class="d-flex gap-1">
                          <a href="/results/${a.attemptId}" data-nav="/results/${a.attemptId}" class="btn btn-outline-navy btn-sm border">Result</a>
                          <a href="/marksheet/${a.attemptId}" data-nav="/marksheet/${a.attemptId}" class="btn btn-outline-success btn-sm">PDF</a>
                        </div>
                      </div>
                    `).join('')}
                  </div>`
              }
            </div>
          </div>
        </div>

        <div id="examLiveContainer" class="d-none"></div>
      </div>
    `;

    document.getElementById('startExamForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      try {
        const session = await ICSE.api('/api/exams/start', {
          method: 'POST',
          body: JSON.stringify({
            examMode: fd.get('examMode'),
            subjectId: fd.get('subjectId') ? Number(fd.get('subjectId')) : null,
            chapterId: fd.get('chapterId') ? Number(fd.get('chapterId')) : null,
            questionCount: Number(fd.get('questionCount'))
          })
        });
        this.mountLiveExam(session);
      } catch (e) {
        ICSE.toast(e.message, 'danger');
      }
    });
  },

  mountLiveExam(session) {
    document.getElementById('examSetupContainer').classList.add('d-none');
    const live = document.getElementById('examLiveContainer');
    live.classList.remove('d-none');

    let secondsLeft = session.timeLimitSeconds;
    const totalSeconds = session.timeLimitSeconds;
    const answersMap = {};

    live.innerHTML = `
      <div class="card-academic p-3 mb-3 sticky-top bg-white" style="top:72px; z-index:90;">
        <div class="d-flex flex-wrap justify-content-between align-items-center gap-2">
          <div>
            <h5 class="fw-bold text-navy mb-0">${ICSE.esc(session.examTitle)}</h5>
            <div class="small text-muted">Marksheet ID: ${ICSE.esc(session.marksheetNumber)} · Total Marks: ${session.totalMarks}</div>
          </div>
          <div class="d-flex align-items-center gap-3">
            <div class="badge bg-navy fs-6 px-3 py-2" id="examTimerBadge">--:--</div>
            <button type="button" class="btn btn-emerald" id="submitExamBtn">Submit & Evaluate</button>
          </div>
        </div>
      </div>

      <div class="row g-4">
        <div class="col-lg-9">
          ${session.questions.map((q, i) => `
            <div class="card-academic p-4 mb-3" id="examQ-${i}">
              <div class="d-flex justify-content-between mb-2">
                <span class="badge bg-navy">Question ${i + 1} of ${session.questions.length}</span>
                <span class="badge badge-gold">${ICSE.esc(q.questionType)} · ${q.marks} mark(s)</span>
              </div>
              <p class="fw-semibold text-navy mb-3">${ICSE.esc(q.promptText)}</p>
              ${q.diagramSvg ? `<div class="diagram-frame mb-3">${q.diagramSvg}</div>` : ''}
              ${q.options && q.options.length ? `
                <div class="d-grid gap-2">
                  ${q.options.map((opt, oi) => `
                    <label class="p-2 border rounded d-flex align-items-center gap-2" style="cursor:pointer;">
                      <input type="radio" name="q_${q.id}" value="${ICSE.esc(opt)}" class="form-check-input exam-input" data-qid="${q.id}" data-idx="${i}" />
                      <span>${ICSE.esc(opt)}</span>
                    </label>
                  `).join('')}
                </div>
              ` : `
                <div>
                  <label class="form-label small text-muted">Your Answer ${q.answerUnit ? '(Unit: ' + ICSE.esc(q.answerUnit) + ')' : ''}</label>
                  <input type="text" class="form-control exam-input" data-qid="${q.id}" data-idx="${i}" placeholder="Type your answer..." />
                </div>
              `}
            </div>
          `).join('')}
        </div>

        <div class="col-lg-3">
          <div class="card-academic p-3 notes-sidebar">
            <h6 class="fw-bold text-navy mb-2">Question Palette</h6>
            <div class="d-flex flex-wrap gap-2 mb-3">
              ${session.questions.map((q, i) => `
                <a href="#examQ-${i}" class="btn btn-outline-secondary exam-palette-btn d-grid place-items-center" id="pal-${i}">${i + 1}</a>
              `).join('')}
            </div>
            <div class="form-check small mb-3">
              <input class="form-check-input" type="checkbox" id="sendGmailCheck" checked />
              <label class="form-check-label" for="sendGmailCheck">Send PDF Marksheet to my Gmail</label>
            </div>
          </div>
        </div>
      </div>
    `;

    document.querySelectorAll('.exam-input').forEach(inp => {
      inp.addEventListener('input', () => {
        answersMap[inp.dataset.qid] = inp.value;
        const pal = document.getElementById('pal-' + inp.dataset.idx);
        if (pal) {
          pal.classList.remove('btn-outline-secondary');
          pal.classList.add('btn-emerald');
        }
      });
    });

    const doSubmit = async () => {
      this.clearExamTimer();
      const btn = document.getElementById('submitExamBtn');
      if (btn) { btn.disabled = true; btn.textContent = 'Evaluating...'; }
      const payload = {
        durationSecondsTaken: Math.max(5, totalSeconds - secondsLeft),
        sendEmailReport: document.getElementById('sendGmailCheck')?.checked ?? true,
        answers: session.questions.map(q => ({ questionId: q.id, answer: answersMap[q.id] || '' }))
      };
      try {
        const result = await ICSE.api(`/api/exams/${session.attemptId}/submit`, {
          method: 'POST',
          body: JSON.stringify(payload)
        });
        ICSE.toast('Exam evaluated! Score: ' + result.percentage + '%');
        ICSE.navigate('/results/' + result.attemptId);
      } catch (e) {
        ICSE.toast(e.message, 'danger');
        if (btn) { btn.disabled = false; btn.textContent = 'Submit & Evaluate'; }
      }
    };

    document.getElementById('submitExamBtn').addEventListener('click', doSubmit);

    const updateTimer = () => {
      const m = String(Math.floor(secondsLeft / 60)).padStart(2, '0');
      const s = String(secondsLeft % 60).padStart(2, '0');
      const badge = document.getElementById('examTimerBadge');
      if (badge) badge.textContent = `${m}:${s}`;
      if (secondsLeft <= 0) {
        ICSE.toast('Time up! Auto-submitting exam...', 'warning');
        doSubmit();
      }
      secondsLeft--;
    };
    updateTimer();
    this.activeTimer = setInterval(updateTimer, 1000);
  },

  async renderExamResult(root, attemptId) {
    if (!LearningPages.requireAuth()) return;
    if (!attemptId) {
      const list = await ICSE.api('/api/exams/my-attempts');
      if (!list.length) {
        root.innerHTML = `<div class="container py-5"><div class="alert alert-info">No exam results yet. <a href="/exam" data-nav="/exam">Start an exam</a>.</div></div>`;
        return;
      }
      attemptId = list[0].attemptId;
    }
    const r = await ICSE.api(`/api/exams/${attemptId}`);

    root.innerHTML = `
      <div class="container py-4">
        <div class="card-academic p-4 mb-4">
          <div class="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-3">
            <div>
              <span class="badge badge-verified mb-1">Automated Evaluation Complete</span>
              <h1 class="fw-bold text-navy mb-0">${ICSE.esc(r.examTitle)}</h1>
              <div class="small text-muted">Marksheet: <strong>${ICSE.esc(r.marksheetNumber)}</strong> · Candidate: ${ICSE.esc(r.studentName)}</div>
            </div>
            <div class="d-flex flex-wrap gap-2">
              <a href="/marksheet/${r.attemptId}" data-nav="/marksheet/${r.attemptId}" class="btn btn-navy btn-sm"><i class="bi bi-award me-1"></i>Official Marksheet</a>
              <button type="button" class="btn btn-emerald btn-sm" id="dlMarksheetBtn"><i class="bi bi-file-earmark-pdf me-1"></i>Download PDF</button>
              <button type="button" class="btn btn-outline-primary btn-sm" id="emailMarksheetBtn"><i class="bi bi-envelope me-1"></i>Send to Gmail</button>
            </div>
          </div>

          <div class="row g-3 text-center">
            <div class="col-6 col-md-3"><div class="p-3 rounded bg-light"><div class="small text-muted">Score</div><div class="fs-3 fw-bold text-navy">${r.obtainedMarks} / ${r.totalMarks}</div></div></div>
            <div class="col-6 col-md-3"><div class="p-3 rounded bg-light"><div class="small text-muted">Percentage</div><div class="fs-3 fw-bold text-emerald">${r.percentage}%</div></div></div>
            <div class="col-6 col-md-3"><div class="p-3 rounded bg-light"><div class="small text-muted">ICSE Grade</div><div class="fs-3 fw-bold text-gold">${ICSE.esc(r.grade)}</div></div></div>
            <div class="col-6 col-md-3"><div class="p-3 rounded bg-light"><div class="small text-muted">Gmail Status</div><div class="fs-6 fw-bold text-navy mt-2">${r.emailedToStudent ? 'Dispatched / Logged' : 'Pending'}</div></div></div>
          </div>
        </div>

        <div class="row g-4 mb-4">
          <div class="col-md-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy">Weakness Detection</h5>
              ${r.weakTopics.length ? `<ul class="small mb-0">${r.weakTopics.map(w => `<li class="text-danger">${ICSE.esc(w)}</li>`).join('')}</ul>`
                : '<p class="text-emerald small mb-0">No weak topics detected in this paper!</p>'}
            </div>
          </div>
          <div class="col-md-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy">Improvement Recommendations</h5>
              <ul class="small mb-0">${r.recommendations.map(rec => `<li>${ICSE.esc(rec)}</li>`).join('')}</ul>
            </div>
          </div>
        </div>

        <h4 class="fw-bold text-navy mb-3">Question-by-Question Review</h4>
        ${r.answers.map((a, i) => `
          <div class="card-academic p-4 mb-3 border-start border-4 ${a.correct ? 'border-success' : 'border-danger'}">
            <div class="d-flex justify-content-between mb-2">
              <strong>Q${i + 1}. [${ICSE.esc(a.topicTitle)}]</strong>
              <span class="badge ${a.correct ? 'bg-emerald' : 'bg-danger'}">${a.marksAwarded} / ${a.maxMarks} marks</span>
            </div>
            <p class="mb-2">${ICSE.esc(a.promptText)}</p>
            <div class="row g-2 small">
              <div class="col-md-6"><div class="p-2 rounded bg-light"><strong>Your Answer:</strong> ${ICSE.esc(a.studentAnswer || '(Unanswered)')}</div></div>
              <div class="col-md-6"><div class="p-2 rounded bg-light"><strong>Expected Answer:</strong> ${ICSE.esc(a.correctAnswer)}</div></div>
            </div>
            <div class="small text-muted mt-2"><strong>Evaluation Feedback:</strong> ${ICSE.esc(a.evaluationFeedback)}</div>
          </div>
        `).join('')}
      </div>
    `;

    document.getElementById('dlMarksheetBtn').onclick = () =>
      ICSE.downloadPdf(`/api/exams/${r.attemptId}/marksheet.pdf`, `Marksheet-${r.marksheetNumber}.pdf`);

    document.getElementById('emailMarksheetBtn').onclick = async () => {
      try {
        await ICSE.api(`/api/exams/${r.attemptId}/email-marksheet`, { method: 'POST' });
        ICSE.toast('Marksheet dispatched to ' + r.studentEmail + '!');
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    };
  },

  async renderMarksheet(root, attemptId) {
    if (!LearningPages.requireAuth()) return;
    if (!attemptId) {
      const list = await ICSE.api('/api/exams/my-attempts');
      if (!list.length) {
        root.innerHTML = `<div class="container py-5"><div class="alert alert-info">Take an exam first to view your marksheet.</div></div>`;
        return;
      }
      attemptId = list[0].attemptId;
    }
    const r = await ICSE.api(`/api/exams/${attemptId}`);

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-3 no-print">
          <a href="/results/${r.attemptId}" data-nav="/results/${r.attemptId}" class="btn btn-outline-secondary btn-sm">← Back to Result</a>
          <div class="d-flex gap-2">
            <button type="button" class="btn btn-emerald btn-sm" id="msPdfBtn"><i class="bi bi-file-earmark-pdf me-1"></i>Download Official PDF</button>
            <button type="button" class="btn btn-navy btn-sm" onclick="window.print()"><i class="bi bi-printer me-1"></i>Print Marksheet</button>
          </div>
        </div>

        <div class="marksheet-paper">
          <div class="p-3 bg-navy text-white rounded-3 mb-4 border-bottom border-4 border-warning">
            <div class="d-flex justify-content-between align-items-center flex-wrap">
              <div>
                <h3 class="fw-bold mb-0">ICSE BANK 2027 — STATEMENT OF MARKS</h3>
                <div class="small opacity-75">Learn Smart. Practise Hard. Achieve More. · Class 10 Board Preparation</div>
              </div>
              <div class="text-end small">
                <div>Marksheet No: <strong>${ICSE.esc(r.marksheetNumber)}</strong></div>
                <div>Grade: <span class="badge text-bg-warning text-dark">${ICSE.esc(r.grade)}</span></div>
              </div>
            </div>
          </div>

          <div class="row g-3 small mb-4">
            <div class="col-md-6"><strong>Candidate Name:</strong> ${ICSE.esc(r.studentName)}<br/><strong>Email:</strong> ${ICSE.esc(r.studentEmail)}</div>
            <div class="col-md-6"><strong>School:</strong> ${ICSE.esc(r.schoolName || 'ICSE Class 10')}<br/><strong>Examination:</strong> ${ICSE.esc(r.examTitle)}</div>
          </div>

          <table class="table table-bordered small mb-4">
            <thead class="table-light"><tr><th>#</th><th>Topic</th><th>Max Marks</th><th>Awarded</th><th>Status</th></tr></thead>
            <tbody>
              ${r.answers.map((a, i) => `
                <tr>
                  <td>${i + 1}</td>
                  <td>${ICSE.esc(a.topicTitle)}</td>
                  <td>${a.maxMarks}</td>
                  <td><strong>${a.marksAwarded}</strong></td>
                  <td>${a.correct ? '<span class="text-emerald fw-bold">Correct</span>' : '<span class="text-danger">Needs Review</span>'}</td>
                </tr>
              `).join('')}
              <tr class="table-light fw-bold">
                <td colspan="2">TOTAL</td>
                <td>${r.totalMarks}</td>
                <td>${r.obtainedMarks}</td>
                <td>${r.percentage}% (Grade ${ICSE.esc(r.grade)})</td>
              </tr>
            </tbody>
          </table>

          <div class="small text-muted">
            <strong>Recommendations:</strong> ${ICSE.esc(r.recommendations.join(' | '))}
          </div>
        </div>
      </div>
    `;

    document.getElementById('msPdfBtn').onclick = () =>
      ICSE.downloadPdf(`/api/exams/${r.attemptId}/marksheet.pdf`, `Marksheet-${r.marksheetNumber}.pdf`);
  },

  async renderStudyPlanner(root) {
    if (!LearningPages.requireAuth()) return;
    const plan = await ICSE.api('/api/planner');

    root.innerHTML = `
      <div class="container py-4">
        <div class="row g-4">
          <div class="col-lg-5">
            <div class="card-academic p-4">
              <h2 class="fw-bold text-navy mb-2">Personalised Study Planner</h2>
              <p class="text-muted small mb-3">Configure your target 2027 board date, daily lecture hours, and remaining syllabus % to auto-generate a weighted weekly timetable.</p>
              <form id="plannerForm">
                <div class="mb-3">
                  <label class="form-label fw-semibold">Target Board Exam Date</label>
                  <input type="date" name="targetExamDate" class="form-control" value="${ICSE.esc(plan.targetExamDate)}" required />
                </div>
                <div class="row g-3 mb-3">
                  <div class="col-6">
                    <label class="form-label fw-semibold">Daily Lecture Hours</label>
                    <input type="number" step="0.5" min="1" max="12" name="dailyLectureHours" class="form-control" value="${plan.dailyLectureHours}" required />
                  </div>
                  <div class="col-6">
                    <label class="form-label fw-semibold">Study Days / Week</label>
                    <input type="number" min="5" max="7" name="studyDaysPerWeek" class="form-control" value="${plan.studyDaysPerWeek}" required />
                  </div>
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Physics Syllabus Remaining (%)</label>
                  <input type="number" min="0" max="100" name="physicsRemainingPct" class="form-control" value="${plan.physicsRemainingPct}" required />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Chemistry Syllabus Remaining (%)</label>
                  <input type="number" min="0" max="100" name="chemistryRemainingPct" class="form-control" value="${plan.chemistryRemainingPct}" required />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Mathematics Syllabus Remaining (%)</label>
                  <input type="number" min="0" max="100" name="mathematicsRemainingPct" class="form-control" value="${plan.mathematicsRemainingPct}" required />
                </div>
                <button type="submit" class="btn btn-emerald w-100">Save & Regenerate Timetable</button>
              </form>
            </div>
          </div>

          <div class="col-lg-7">
            <div class="card-academic p-4 mb-4">
              <div class="d-flex justify-content-between align-items-center mb-3">
                <h4 class="fw-bold text-navy mb-0">Weighted Weekly Subject Hours</h4>
                <span class="badge badge-gold">${plan.daysRemaining} Days to Exam</span>
              </div>
              <div class="row g-3 text-center mb-3">
                <div class="col-4"><div class="p-3 rounded bg-light"><div class="small text-muted">Physics</div><div class="fs-4 fw-bold text-primary">${plan.subjectAllocations.Physics || 0} h</div></div></div>
                <div class="col-4"><div class="p-3 rounded bg-light"><div class="small text-muted">Chemistry</div><div class="fs-4 fw-bold text-emerald">${plan.subjectAllocations.Chemistry || 0} h</div></div></div>
                <div class="col-4"><div class="p-3 rounded bg-light"><div class="small text-muted">Mathematics</div><div class="fs-4 fw-bold text-gold">${plan.subjectAllocations.Mathematics || 0} h</div></div></div>
              </div>
              <div class="d-flex justify-content-between align-items-center">
                <span class="small text-muted">Total Weekly Commitment: <strong>${plan.weeklyHoursTotal} hours/week</strong></span>
                <a href="/timetable" data-nav="/timetable" class="btn btn-navy btn-sm">Open Interactive Weekly Timetable →</a>
              </div>
            </div>
          </div>
        </div>
      </div>
    `;

    document.getElementById('plannerForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      try {
        await ICSE.api('/api/planner', {
          method: 'POST',
          body: JSON.stringify({
            targetExamDate: fd.get('targetExamDate'),
            dailyLectureHours: Number(fd.get('dailyLectureHours')),
            studyDaysPerWeek: Number(fd.get('studyDaysPerWeek')),
            physicsRemainingPct: Number(fd.get('physicsRemainingPct')),
            chemistryRemainingPct: Number(fd.get('chemistryRemainingPct')),
            mathematicsRemainingPct: Number(fd.get('mathematicsRemainingPct'))
          })
        });
        ICSE.toast('Study plan & weekly timetable updated!');
        this.renderStudyPlanner(root);
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });
  },

  async renderTimetable(root) {
    if (!LearningPages.requireAuth()) return;
    const plan = await ICSE.api('/api/planner');
    const grouped = {};
    plan.timetableSlots.forEach(s => {
      grouped[s.dayOfWeek] = grouped[s.dayOfWeek] || [];
      grouped[s.dayOfWeek].push(s);
    });

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
          <div>
            <h1 class="fw-bold text-navy mb-0">Weekly Lecture & Assessment Timetable</h1>
            <div class="small text-muted">${plan.dailyLectureHours} hrs/day · ${plan.studyDaysPerWeek} days/week · Includes Saturday Weekly Assessment</div>
          </div>
          <a href="/planner" data-nav="/planner" class="btn btn-navy btn-sm">Adjust Hours & Weights</a>
        </div>
        <div class="row g-3">
          ${Object.entries(grouped).map(([day, slots]) => `
            <div class="col-md-6 col-lg-4">
              <div class="card-academic p-3 h-100">
                <h5 class="fw-bold text-navy border-bottom pb-2 mb-3">${ICSE.esc(day)}</h5>
                ${slots.map(sl => `
                  <label class="timetable-cell d-flex align-items-start gap-2 mb-2" style="cursor:pointer;">
                    <input type="checkbox" class="form-check-input mt-1 tt-slot-check" data-slot-id="${sl.id}" ${sl.completedThisWeek ? 'checked' : ''} />
                    <div class="small w-100">
                      <div class="d-flex justify-content-between">
                        <span class="fw-bold text-navy">${ICSE.esc(sl.startTime)}–${ICSE.esc(sl.endTime)}</span>
                        <span class="badge ${sl.activityType === 'WEEKLY_ASSESSMENT' ? 'bg-warning text-dark' : 'badge-verified'}">${ICSE.esc(sl.subjectCode)} · ${ICSE.esc(sl.activityType)}</span>
                      </div>
                      <div class="fw-semibold mt-1">${ICSE.esc(sl.title)}</div>
                      <div class="text-muted">${ICSE.esc(sl.chapterFocus || '')}</div>
                    </div>
                  </label>
                `).join('')}
              </div>
            </div>
          `).join('')}
        </div>
      </div>
    `;

    document.querySelectorAll('.tt-slot-check').forEach(cb => {
      cb.addEventListener('change', async () => {
        try {
          await ICSE.api(`/api/planner/slots/${cb.dataset.slotId}?completed=${cb.checked}`, { method: 'PATCH' });
          ICSE.toast('Timetable slot updated!');
        } catch (e) { cb.checked = !cb.checked; ICSE.toast(e.message, 'danger'); }
      });
    });
  },

  async renderAnalytics(root) {
    if (!LearningPages.requireAuth()) return;
    const [data, bookmarks] = await Promise.all([
      ICSE.api('/api/analytics/dashboard'),
      ICSE.api('/api/bookmarks')
    ]);

    root.innerHTML = `
      <div class="container py-4">
        <h1 class="fw-bold text-navy mb-4">Student Performance & Weakness Analytics</h1>
        <div class="row g-4 mb-4">
          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Subject Preparation vs Exam Average</h5>
              <canvas id="subjectChart" height="220"></canvas>
            </div>
          </div>
          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Exam Score Progression (%)</h5>
              <canvas id="trendChart" height="220"></canvas>
            </div>
          </div>
        </div>

        <div class="row g-4">
          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Weakness Detection & Recommendations</h5>
              <h6 class="text-danger small fw-bold">Flagged Topics</h6>
              <ul class="small">${data.detectedWeaknesses.map(w => `<li>${ICSE.esc(w)}</li>`).join('')}</ul>
              <h6 class="text-emerald small fw-bold mt-3">Action Plan</h6>
              <ul class="small mb-0">${data.improvementRecommendations.map(r => `<li>${ICSE.esc(r)}</li>`).join('')}</ul>
            </div>
          </div>
          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Saved Notes Bookmarks (${bookmarks.length})</h5>
              ${bookmarks.length === 0 ? '<p class="text-muted small">Bookmark important concepts while reading chapter notes.</p>'
                : bookmarks.map(b => `
                  <div class="p-2 border rounded mb-2 d-flex justify-content-between align-items-center small">
                    <div><strong>${ICSE.esc(b.title)}</strong> <span class="text-muted">(${ICSE.esc(b.subjectName)} · ${ICSE.esc(b.chapterTitle)})</span></div>
                    <button type="button" class="btn btn-outline-danger btn-sm del-bm-btn" data-id="${b.id}">Delete</button>
                  </div>
                `).join('')}
            </div>
          </div>
        </div>
      </div>
    `;

    if (window.Chart) {
      new Chart(document.getElementById('subjectChart'), {
        type: 'bar',
        data: {
          labels: data.subjectBreakdown.map(s => s.subjectName),
          datasets: [
            { label: 'Preparation %', data: data.subjectBreakdown.map(s => s.preparationPercent), backgroundColor: '#0f8a5f' },
            { label: 'Exam Avg %', data: data.subjectBreakdown.map(s => s.averageExamPercent), backgroundColor: '#0b1f3a' }
          ]
        },
        options: { scales: { y: { beginAtZero: true, max: 100 } } }
      });

      const trendLabels = Object.keys(data.scoreTrendLabelsAndValues);
      const trendVals = Object.values(data.scoreTrendLabelsAndValues);
      new Chart(document.getElementById('trendChart'), {
        type: 'line',
        data: {
          labels: trendLabels.length ? trendLabels : ['Baseline'],
          datasets: [{ label: 'Exam Score %', data: trendVals.length ? trendVals : [0], borderColor: '#c59b27', tension: 0.3, fill: false }]
        },
        options: { scales: { y: { beginAtZero: true, max: 100 } } }
      });
    }

    document.querySelectorAll('.del-bm-btn').forEach(btn => {
      btn.addEventListener('click', async () => {
        await ICSE.api('/api/bookmarks/' + btn.dataset.id, { method: 'DELETE' });
        ICSE.toast('Bookmark removed');
        this.renderAnalytics(root);
      });
    });
  },

  async renderLeaderboard(root) {
    const params = new URLSearchParams(window.location.search);
    const activeSub = params.get('subject') || '';
    const entries = await ICSE.api('/api/leaderboard' + (activeSub ? '?subject=' + encodeURIComponent(activeSub) : ''));

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center mb-4 gap-2">
          <div>
            <h1 class="fw-bold text-navy mb-1"><i class="bi bi-trophy-fill text-gold me-2"></i>Global Student Leaderboard</h1>
            <p class="text-muted small mb-0">Rankings combine exam accuracy, syllabus completion %, exams completed, and active study streak.</p>
          </div>
          <div class="btn-group btn-group-sm">
            <a href="/leaderboard" data-nav="/leaderboard" class="btn ${!activeSub ? 'btn-navy' : 'btn-outline-secondary'}">Global</a>
            <a href="/leaderboard?subject=physics" data-nav="/leaderboard?subject=physics" class="btn ${activeSub === 'physics' ? 'btn-navy' : 'btn-outline-secondary'}">Physics</a>
            <a href="/leaderboard?subject=chemistry" data-nav="/leaderboard?subject=chemistry" class="btn ${activeSub === 'chemistry' ? 'btn-navy' : 'btn-outline-secondary'}">Chemistry</a>
            <a href="/leaderboard?subject=mathematics" data-nav="/leaderboard?subject=mathematics" class="btn ${activeSub === 'mathematics' ? 'btn-navy' : 'btn-outline-secondary'}">Mathematics</a>
          </div>
        </div>

        <div class="card-academic p-3">
          <div class="table-responsive">
            <table class="table table-hover align-middle mb-0">
              <thead class="table-light">
                <tr><th>Rank</th><th>Scholar</th><th>School</th><th>Exam Avg</th><th>Prep %</th><th>Exams</th><th>Streak</th><th>Points</th></tr>
              </thead>
              <tbody>
                ${entries.map(e => `
                  <tr>
                    <td><span class="badge ${e.rank <= 3 ? 'bg-warning text-dark' : 'bg-navy'}">#${e.rank}</span></td>
                    <td class="fw-bold text-navy">${ICSE.esc(e.displayName)}</td>
                    <td class="small text-muted">${ICSE.esc(e.schoolName)}</td>
                    <td><strong>${e.averageScorePercent}%</strong></td>
                    <td>${e.preparationPercent}%</td>
                    <td>${e.examsCompleted}</td>
                    <td>${e.streakDays}d</td>
                    <td><span class="badge badge-verified">${e.compositePoints}</span></td>
                  </tr>
                `).join('')}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    `;
  },

  async renderProfile(root) {
    if (!LearningPages.requireAuth()) return;
    const u = await ICSE.api('/api/auth/me');
    ICSE.setAuth(ICSE.state.token, u);

    root.innerHTML = `
      <div class="container py-4">
        <div class="row g-4">
          <div class="col-lg-7">
            <div class="card-academic p-4">
              <h2 class="fw-bold text-navy mb-3">Student Profile & Privacy Settings</h2>
              <form id="profileForm">
                <div class="row g-3 mb-3">
                  <div class="col-md-6"><label class="form-label fw-semibold">Full Name</label><input type="text" name="fullName" class="form-control" value="${ICSE.esc(u.fullName)}" required /></div>
                  <div class="col-md-6"><label class="form-label fw-semibold">Leaderboard Display Name</label><input type="text" name="displayName" class="form-control" value="${ICSE.esc(u.displayName)}" required /></div>
                </div>
                <div class="row g-3 mb-3">
                  <div class="col-md-8"><label class="form-label fw-semibold">School Name</label><input type="text" name="schoolName" class="form-control" value="${ICSE.esc(u.schoolName || '')}" /></div>
                  <div class="col-md-4"><label class="form-label fw-semibold">Target Board %</label><input type="number" name="targetBoardPercentage" min="50" max="100" class="form-control" value="${u.targetBoardPercentage}" required /></div>
                </div>
                <div class="form-check mb-2">
                  <input class="form-check-input" type="checkbox" name="gmailNotificationsEnabled" id="gmailPref" ${u.gmailNotificationsEnabled ? 'checked' : ''} />
                  <label class="form-check-label" for="gmailPref">Receive PDF Marksheets & Weekly Study Reminders via Gmail</label>
                </div>
                <div class="form-check mb-2">
                  <input class="form-check-input" type="checkbox" name="leaderboardOptIn" id="lbOptIn" ${u.leaderboardOptIn ? 'checked' : ''} />
                  <label class="form-check-label" for="lbOptIn">Participate in Global Student Leaderboard</label>
                </div>
                <div class="form-check mb-4">
                  <input class="form-check-input" type="checkbox" name="pseudonymousLeaderboard" id="pseudoPref" ${u.pseudonymousLeaderboard ? 'checked' : ''} />
                  <label class="form-check-label" for="pseudoPref">Use Pseudonymous Mode (hide real name & school on leaderboard)</label>
                </div>
                <button type="submit" class="btn btn-emerald">Save Profile Settings</button>
              </form>
            </div>
          </div>

          <div class="col-lg-5">
            <div class="card-academic p-4">
              <h5 class="fw-bold text-navy mb-3">Change Password</h5>
              <form id="passwordForm">
                <div class="mb-3"><label class="form-label fw-semibold">Current Password</label><input type="password" name="currentPassword" class="form-control" required /></div>
                <div class="mb-3"><label class="form-label fw-semibold">New Password (min 8 chars)</label><input type="password" name="newPassword" class="form-control" minlength="8" required /></div>
                <button type="submit" class="btn btn-navy">Update Password</button>
              </form>
            </div>
          </div>
        </div>
      </div>
    `;

    document.getElementById('profileForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      try {
        const updated = await ICSE.api('/api/auth/profile', {
          method: 'PUT',
          body: JSON.stringify({
            fullName: fd.get('fullName'),
            displayName: fd.get('displayName'),
            schoolName: fd.get('schoolName'),
            targetBoardPercentage: Number(fd.get('targetBoardPercentage')),
            gmailNotificationsEnabled: document.getElementById('gmailPref').checked,
            leaderboardOptIn: document.getElementById('lbOptIn').checked,
            pseudonymousLeaderboard: document.getElementById('pseudoPref').checked
          })
        });
        ICSE.setAuth(ICSE.state.token, updated);
        ICSE.toast('Profile settings saved!');
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });

    document.getElementById('passwordForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      try {
        await ICSE.api('/api/auth/change-password', {
          method: 'POST',
          body: JSON.stringify({ currentPassword: fd.get('currentPassword'), newPassword: fd.get('newPassword') })
        });
        ICSE.toast('Password changed successfully!');
        ev.target.reset();
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });
  },

  async renderAdmin(root) {
    if (!LearningPages.requireAuth()) return;
    if (ICSE.state.user.role !== 'ADMIN') {
      root.innerHTML = `<div class="container py-5"><div class="alert alert-danger">Administrator access required. Sign in with <code>admin@icsebank.edu</code> to inspect the Syllabus Coverage Dashboard.</div></div>`;
      return;
    }

    const [cov, tickets, emailLogs, chapters] = await Promise.all([
      ICSE.api('/api/admin/syllabus-coverage'),
      ICSE.api('/api/admin/support-tickets'),
      ICSE.api('/api/admin/email-logs'),
      ICSE.api('/api/chapters')
    ]);

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
          <div>
            <span class="badge badge-gold mb-1">Academic Governance</span>
            <h1 class="fw-bold text-navy mb-0">Administrator Syllabus Coverage Dashboard</h1>
          </div>
        </div>

        <div class="row g-3 mb-4">
          ${[
            ['Total Prescribed Chapters', cov.totalPrescribedChapters, 'text-navy'],
            ['Completed Chapters', cov.completedChapters, 'text-emerald'],
            ['Chapters Under Dev', cov.chaptersUnderDevelopment, 'text-warning'],
            ['Topics Not Covered', cov.topicsNotCovered, 'text-danger'],
            ['Topics Awaiting Review', cov.topicsAwaitingReview, 'text-warning'],
            ['Missing Diagrams', cov.topicsMissingDiagrams, 'text-danger'],
            ['Missing Examples', cov.topicsMissingExamples, 'text-danger'],
            ['Missing Questions', cov.topicsMissingQuestions, 'text-danger'],
            ['Awaiting Verification', cov.topicsAwaitingVerification, 'text-navy']
          ].map(([label, val, cls]) => `
            <div class="col-6 col-md-4 col-lg-3"><div class="card-academic p-3">
              <div class="small text-muted">${label}</div>
              <div class="fs-3 fw-bold ${cls}">${val}</div>
            </div></div>
          `).join('')}
        </div>

        <div class="row g-4 mb-4">
          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Add Verified Question to Bank (${cov.totalQuestions} total)</h5>
              <form id="adminAddQForm" class="small">
                <div class="row g-2 mb-2">
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Chapter</label>
                    <select name="chapterId" class="form-select form-select-sm">
                      ${chapters.map(c => `<option value="${c.id}">${ICSE.esc(c.subjectCode)} Ch.${c.chapterNumber}: ${ICSE.esc(c.title)}</option>`).join('')}
                    </select>
                  </div>
                  <div class="col-md-3">
                    <label class="form-label fw-semibold">Type</label>
                    <select name="questionType" class="form-select form-select-sm">
                      <option value="MCQ">MCQ</option><option value="NUMERICAL">NUMERICAL</option><option value="SHORT_ANSWER">SHORT_ANSWER</option>
                    </select>
                  </div>
                  <div class="col-md-3">
                    <label class="form-label fw-semibold">Marks</label>
                    <input type="number" name="marks" class="form-control form-control-sm" value="2" min="1" max="10" />
                  </div>
                </div>
                <div class="mb-2"><label class="form-label fw-semibold">Question Prompt</label><textarea name="promptText" rows="2" class="form-control form-control-sm" required></textarea></div>
                <div class="row g-2 mb-2">
                  <div class="col-md-6"><label class="form-label fw-semibold">Correct Answer</label><input type="text" name="correctAnswer" class="form-control form-control-sm" required /></div>
                  <div class="col-md-6"><label class="form-label fw-semibold">Options (comma-sep for MCQ)</label><input type="text" name="optionsCsv" class="form-control form-control-sm" placeholder="A, B, C, D" /></div>
                </div>
                <div class="mb-2"><label class="form-label fw-semibold">Step-by-Step Explanation</label><input type="text" name="explanationStep" class="form-control form-control-sm" required /></div>
                <button type="submit" class="btn btn-emerald btn-sm">Add Question</button>
              </form>
            </div>
          </div>

          <div class="col-lg-6">
            <div class="card-academic p-4 h-100">
              <h5 class="fw-bold text-navy mb-3">Email Delivery & Support Logs</h5>
              <div class="small mb-2 fw-bold text-muted">Recent Emails (${emailLogs.length})</div>
              <div style="max-height:140px; overflow:auto;" class="mb-3">
                ${emailLogs.slice(0, 5).map(e => `<div class="p-2 border rounded mb-1 small"><strong>[${ICSE.esc(e.deliveryStatus)}]</strong> ${ICSE.esc(e.emailType)} → ${ICSE.esc(e.recipientEmail)}</div>`).join('') || '<div class="small text-muted">No emails logged yet.</div>'}
              </div>
              <div class="small mb-2 fw-bold text-muted">Support Tickets (${tickets.length})</div>
              <div style="max-height:120px; overflow:auto;">
                ${tickets.slice(0, 5).map(t => `<div class="p-2 border rounded mb-1 small"><strong>#${t.id} ${ICSE.esc(t.subject)}</strong> (${ICSE.esc(t.email)}) — ${ICSE.esc(t.status)}</div>`).join('') || '<div class="small text-muted">No open tickets.</div>'}
              </div>
            </div>
          </div>
        </div>

        <div class="card-academic p-4">
          <h5 class="fw-bold text-navy mb-3">Chapter Completeness Checklist (All 36 Chapters)</h5>
          <div class="table-responsive">
            <table class="table table-sm table-hover align-middle small mb-0">
              <thead class="table-light"><tr><th>Subject</th><th>Chapter</th><th>Syllabus Status</th><th>Completeness</th><th>Theory</th><th>Diagrams</th><th>Formulae</th><th>Examples</th><th>Qs</th><th>Reviewed</th></tr></thead>
              <tbody>
                ${cov.chapterChecklists.map(c => `
                  <tr>
                    <td><span class="badge bg-navy">${ICSE.esc(c.subjectCode)}</span></td>
                    <td class="fw-semibold">Ch.${c.chapterNumber}: ${ICSE.esc(c.title)}</td>
                    <td><span class="badge badge-verified">${ICSE.esc(c.syllabusStatus)}</span></td>
                    <td><span class="badge ${c.completenessStatus === 'COMPLETE' ? 'bg-emerald' : 'bg-warning text-dark'}">${ICSE.esc(c.completenessStatus)}</span></td>
                    <td>${c.hasTheory ? '✓' : '✗'}</td>
                    <td>${c.hasDiagrams ? '✓' : '✗'}</td>
                    <td>${c.hasFormulae ? '✓' : '✗'}</td>
                    <td>${c.hasSolvedExamples ? '✓' : '✗'}</td>
                    <td>${c.questionCount}</td>
                    <td>${c.academicReviewed ? '✓' : '✗'}</td>
                  </tr>
                `).join('')}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    `;

    document.getElementById('adminAddQForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      const optsRaw = fd.get('optionsCsv') ? fd.get('optionsCsv').split(',').map(s => s.trim()).filter(Boolean) : [];
      try {
        await ICSE.api('/api/admin/questions', {
          method: 'POST',
          body: JSON.stringify({
            chapterId: Number(fd.get('chapterId')),
            questionType: fd.get('questionType'),
            difficulty: 'INTERMEDIATE',
            usageMode: 'BOTH',
            promptText: fd.get('promptText'),
            options: optsRaw,
            correctAnswer: fd.get('correctAnswer'),
            acceptableKeywords: [fd.get('correctAnswer')],
            numericAnswer: fd.get('questionType') === 'NUMERICAL' ? Number(fd.get('correctAnswer')) : null,
            numericTolerance: 0.1,
            marks: Number(fd.get('marks')),
            explanationStep: fd.get('explanationStep')
          })
        });
        ICSE.toast('Question added to ICSE 2027 bank!');
        this.renderAdmin(root);
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });
  }
};
