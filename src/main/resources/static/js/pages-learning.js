// ICSE BANK 2027 — Student Dashboard, Subject Pages, Chapters, Notes Reader & Practice (Pages 6-12)

window.LearningPages = {
  requireAuth() {
    if (!ICSE.state.token) {
      ICSE.toast('Please sign in to access your personalised workspace.', 'info');
      ICSE.navigate('/login');
      return false;
    }
    return true;
  },

  async renderDashboard(root) {
    if (!this.requireAuth()) return;
    const [analytics, subjects, plan] = await Promise.all([
      ICSE.api('/api/analytics/dashboard'),
      ICSE.api('/api/subjects'),
      ICSE.api('/api/planner')
    ]);
    const user = ICSE.state.user;

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center mb-4 gap-2">
          <div>
            <h2 class="fw-bold text-navy mb-0">Welcome, ${ICSE.esc(user.fullName)}</h2>
            <div class="text-muted small">${ICSE.esc(user.schoolName || 'ICSE Class 10 · 2027 Candidate')} · Target: <strong>${user.targetBoardPercentage}%</strong>
              ${user.emailVerified ? '<span class="badge badge-verified ms-2">Email Verified</span>' : '<a href="/verify-email" data-nav="/verify-email" class="badge text-bg-warning ms-2 text-decoration-none">Verify Email →</a>'}
            </div>
          </div>
          <div class="d-flex gap-2">
            <a href="/exam" data-nav="/exam" class="btn btn-emerald btn-sm"><i class="bi bi-pencil-square me-1"></i>Start Online Exam</a>
            <a href="/planner" data-nav="/planner" class="btn btn-navy btn-sm"><i class="bi bi-calendar3 me-1"></i>Study Planner</a>
          </div>
        </div>

        <div class="row g-3 mb-4">
          <div class="col-6 col-lg-3">
            <div class="card-academic p-3">
              <div class="small text-muted fw-semibold">Overall Preparation</div>
              <div class="display-6 fw-bold text-emerald">${analytics.overallPreparationPercent}%</div>
              <div class="progress mt-2" style="height:6px;"><div class="progress-bar bg-emerald" style="width:${analytics.overallPreparationPercent}%"></div></div>
            </div>
          </div>
          <div class="col-6 col-lg-3">
            <div class="card-academic p-3">
              <div class="small text-muted fw-semibold">Average Exam Score</div>
              <div class="display-6 fw-bold text-navy">${analytics.averageExamScorePercent}%</div>
              <div class="small text-muted mt-1">${analytics.totalExamsCompleted} evaluated exam(s)</div>
            </div>
          </div>
          <div class="col-6 col-lg-3">
            <div class="card-academic p-3">
              <div class="small text-muted fw-semibold">Board Countdown</div>
              <div class="display-6 fw-bold text-gold">${plan.daysRemaining}</div>
              <div class="small text-muted mt-1">days · ${plan.weeklyHoursTotal} hrs/week plan</div>
            </div>
          </div>
          <div class="col-6 col-lg-3">
            <div class="card-academic p-3">
              <div class="small text-muted fw-semibold">Study Streak</div>
              <div class="display-6 fw-bold text-navy">${analytics.streakDays} <span class="fs-6 fw-normal text-muted">days</span></div>
              <div class="small text-muted mt-1">${analytics.bookmarksCount} saved bookmarks</div>
            </div>
          </div>
        </div>

        <div class="row g-4">
          <div class="col-lg-8">
            <div class="card-academic p-4 mb-4">
              <h5 class="fw-bold text-navy mb-3">Subject Mastery Progress</h5>
              ${analytics.subjectBreakdown.map(sb => `
                <div class="mb-3">
                  <div class="d-flex justify-content-between small fw-semibold mb-1">
                    <span>${ICSE.esc(sb.subjectName)} (${sb.completedTopics}/${sb.totalTopics} topics · Avg Exam: ${sb.averageExamPercent}%)</span>
                    <span class="text-emerald">${sb.preparationPercent}%</span>
                  </div>
                  <div class="progress" style="height:10px;">
                    <div class="progress-bar bg-emerald" style="width:${sb.preparationPercent}%"></div>
                  </div>
                </div>
              `).join('')}
              <div class="d-flex flex-wrap gap-2 mt-3">
                ${subjects.map(s => `<a href="/subjects/${ICSE.esc(s.slug)}" data-nav="/subjects/${ICSE.esc(s.slug)}" class="btn btn-outline-primary btn-sm">Open ${ICSE.esc(s.name)}</a>`).join('')}
              </div>
            </div>

            <div class="card-academic p-4">
              <div class="d-flex justify-content-between align-items-center mb-3">
                <h5 class="fw-bold text-navy mb-0">Recent Exam Results & Marksheets</h5>
                <a href="/analytics" data-nav="/analytics" class="small fw-semibold">Full Analytics →</a>
              </div>
              ${analytics.recentAttempts.length === 0
                ? '<p class="text-muted small mb-0">No exams completed yet. Take your first chapter test to generate a PDF marksheet.</p>'
                : `<div class="table-responsive"><table class="table table-hover align-middle small mb-0">
                    <thead><tr><th>Assessment</th><th>Score</th><th>Grade</th><th>Actions</th></tr></thead>
                    <tbody>
                      ${analytics.recentAttempts.map(a => `
                        <tr>
                          <td><strong>${ICSE.esc(a.examTitle)}</strong><div class="text-muted">${ICSE.esc(a.marksheetNumber)}</div></td>
                          <td>${a.obtainedMarks}/${a.totalMarks} (<strong>${a.percentage}%</strong>)</td>
                          <td><span class="badge badge-gold">${ICSE.esc(a.grade)}</span></td>
                          <td>
                            <a href="/results/${a.attemptId}" data-nav="/results/${a.attemptId}" class="btn btn-outline-navy btn-sm border me-1">Review</a>
                            <a href="/marksheet/${a.attemptId}" data-nav="/marksheet/${a.attemptId}" class="btn btn-outline-success btn-sm">Marksheet</a>
                          </td>
                        </tr>
                      `).join('')}
                    </tbody>
                  </table></div>`
              }
            </div>
          </div>

          <div class="col-lg-4">
            <div class="card-academic p-4 mb-4">
              <h5 class="fw-bold text-navy mb-2">Weakness & Focus Alerts</h5>
              <ul class="small ps-3 mb-3">
                ${analytics.detectedWeaknesses.map(w => `<li class="mb-1 text-danger">${ICSE.esc(w)}</li>`).join('')}
              </ul>
              <div class="p-3 rounded bg-light small">
                <strong class="text-navy">Next Action:</strong> ${ICSE.esc(analytics.improvementRecommendations[0] || '')}
              </div>
            </div>

            <div class="card-academic p-4">
              <div class="d-flex justify-content-between align-items-center mb-2">
                <h5 class="fw-bold text-navy mb-0">Weekly Timetable</h5>
                <a href="/timetable" data-nav="/timetable" class="small fw-semibold">View All →</a>
              </div>
              ${plan.timetableSlots.slice(0, 4).map(slot => `
                <div class="p-2 border rounded mb-2 small">
                  <div class="d-flex justify-content-between">
                    <span class="badge bg-navy">${ICSE.esc(slot.dayOfWeek.slice(0,3))} ${ICSE.esc(slot.startTime)}</span>
                    <span class="badge badge-verified">${ICSE.esc(slot.subjectCode)}</span>
                  </div>
                  <div class="fw-semibold mt-1">${ICSE.esc(slot.title)}</div>
                </div>
              `).join('')}
            </div>
          </div>
        </div>
      </div>
    `;
  },

  async renderSubjectPage(root, slug) {
    const [subjects, chapters] = await Promise.all([
      ICSE.api('/api/subjects'),
      ICSE.api('/api/chapters?subject=' + encodeURIComponent(slug))
    ]);
    const subject = subjects.find(s => s.slug === slug);
    if (!subject) {
      root.innerHTML = `<div class="container py-5"><div class="alert alert-warning">Subject not found.</div></div>`;
      return;
    }

    root.innerHTML = `
      <div class="container py-4">
        <div class="card-academic p-4 mb-4 subject-accent-${ICSE.esc(subject.code)}">
          <div class="row align-items-center g-3">
            <div class="col-lg-8">
              <span class="badge badge-verified mb-2">${ICSE.esc(subject.paperCode)} · CISCE 2027</span>
              <h1 class="fw-bold text-navy mb-1">${ICSE.esc(subject.name)}</h1>
              <p class="text-muted mb-2">${ICSE.esc(subject.description)}</p>
              <div class="small"><strong>Primary Reference:</strong> ${ICSE.esc(subject.textbookReference)} · <strong>Marking:</strong> ${subject.externalMarks} External + ${subject.internalMarks} Internal (${subject.examDurationMinutes} mins)</div>
            </div>
            <div class="col-lg-4 text-lg-end">
              <div class="p-3 rounded-3 bg-light border d-inline-block text-start w-100">
                <div class="d-flex justify-content-between small fw-bold mb-1">
                  <span>Your Subject Mastery</span><span>${subject.masteryPercent}%</span>
                </div>
                <div class="progress mb-2" style="height:8px;"><div class="progress-bar bg-emerald" style="width:${subject.masteryPercent}%"></div></div>
                <a href="/exam?subject=${subject.id}" data-nav="/exam?subject=${subject.id}" class="btn btn-emerald btn-sm w-100">Take ${ICSE.esc(subject.name)} Mock Exam</a>
              </div>
            </div>
          </div>
        </div>

        <h4 class="fw-bold text-navy mb-3">Prescribed Chapters (${chapters.length})</h4>
        <div class="row g-3">
          ${chapters.map(ch => this.chapterCardHtml(ch)).join('')}
        </div>
      </div>
    `;
  },

  async renderChaptersDirectory(root) {
    const [subjects, chapters] = await Promise.all([
      ICSE.api('/api/subjects'),
      ICSE.api('/api/chapters')
    ]);

    const renderList = (subFilter, term) => {
      const filtered = chapters.filter(c => {
        const matchSub = !subFilter || c.subjectSlug === subFilter;
        const matchTerm = !term || (c.title + ' ' + c.unitName + ' ' + c.textbookChapterRef).toLowerCase().includes(term.toLowerCase());
        return matchSub && matchTerm;
      });
      document.getElementById('chaptersGrid').innerHTML = filtered.length
        ? filtered.map(c => this.chapterCardHtml(c)).join('')
        : '<div class="col-12"><div class="alert alert-info">No chapters matched your filter.</div></div>';
    };

    root.innerHTML = `
      <div class="container py-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center mb-4 gap-3">
          <div>
            <h1 class="fw-bold text-navy mb-1">Chapter Selection & Syllabus Directory</h1>
            <p class="text-muted mb-0">All 36 prescribed ICSE Class 10 (2027) chapters across Physics, Chemistry, and Mathematics.</p>
          </div>
          <div class="d-flex gap-2">
            <select id="chapterSubFilter" class="form-select form-select-sm">
              <option value="">All Subjects (36)</option>
              ${subjects.map(s => `<option value="${ICSE.esc(s.slug)}">${ICSE.esc(s.name)} (${s.chapterCount})</option>`).join('')}
            </select>
            <input type="text" id="chapterSearchFilter" class="form-control form-control-sm" placeholder="Filter chapters..." />
          </div>
        </div>
        <div class="row g-3" id="chaptersGrid"></div>
      </div>
    `;

    renderList('', '');
    document.getElementById('chapterSubFilter').addEventListener('change', (e) => {
      renderList(e.target.value, document.getElementById('chapterSearchFilter').value);
    });
    document.getElementById('chapterSearchFilter').addEventListener('input', (e) => {
      renderList(document.getElementById('chapterSubFilter').value, e.target.value);
    });
  },

  chapterCardHtml(ch) {
    const pct = ch.topicCount ? Math.round((ch.completedTopicCount * 100) / ch.topicCount) : 0;
    return `
      <div class="col-md-6 col-lg-4">
        <div class="card-academic p-3 h-100 d-flex flex-column subject-accent-${ICSE.esc(ch.subjectCode)}">
          <div class="d-flex justify-content-between align-items-center mb-2">
            <span class="badge bg-navy">Ch. ${ch.chapterNumber} · ${ICSE.esc(ch.subjectCode)}</span>
            <span class="badge badge-verified">${ICSE.esc(ch.syllabusStatus)}</span>
          </div>
          <h5 class="fw-bold text-navy mb-1">${ICSE.esc(ch.title)}</h5>
          <div class="small text-muted mb-2">${ICSE.esc(ch.textbookChapterRef)} · ~${ch.weightageMarks} marks</div>
          <div class="small text-muted mb-3">
            <i class="bi bi-clock me-1"></i>Read ${ch.estimatedReadingMinutes}m · Practise ${ch.estimatedPracticeMinutes}m · ${ch.questionCount} Qs
          </div>
          <div class="progress mb-3" style="height:6px;"><div class="progress-bar bg-emerald" style="width:${pct}%"></div></div>
          <div class="d-flex gap-2 mt-auto">
            <a href="/notes/${ICSE.esc(ch.slug)}" data-nav="/notes/${ICSE.esc(ch.slug)}" class="btn btn-navy btn-sm flex-grow-1">Read Notes</a>
            <a href="/practice?chapterId=${ch.id}" data-nav="/practice?chapterId=${ch.id}" class="btn btn-outline-success btn-sm">Practise</a>
            <a href="/exam?chapterId=${ch.id}" data-nav="/exam?chapterId=${ch.id}" class="btn btn-outline-warning btn-sm text-dark">Exam</a>
          </div>
        </div>
      </div>
    `;
  },

  async renderNotesReader(root, slugOrId) {
    const endpoint = /^\d+$/.test(slugOrId)
      ? '/api/chapters/' + slugOrId
      : '/api/chapters/slug/' + encodeURIComponent(slugOrId);
    const detail = await ICSE.api(endpoint);
    const ch = detail.chapter;
    const n = detail.notes;
    const topics = detail.topics || [];
    const ov = n ? n.overview : {};
    const prep = n ? n.examPrep : {};
    const rev = n ? n.revision : {};
    const pct = ch.topicCount ? Math.round((ch.completedTopicCount * 100) / ch.topicCount) : 0;

    root.innerHTML = `
      <div class="container py-4">
        <div class="card-academic p-4 mb-4 subject-accent-${ICSE.esc(ch.subjectCode)}">
          <div class="d-flex flex-wrap justify-content-between align-items-start gap-3">
            <div>
              <div class="small fw-semibold text-emerald">${ICSE.esc(ch.subjectName)} · ${ICSE.esc(ch.unitName)}</div>
              <h1 class="fw-bold text-navy mb-1">Chapter ${ch.chapterNumber}: ${ICSE.esc(ch.title)}</h1>
              <div class="small text-muted">Reference: <strong>${ICSE.esc(ch.textbookChapterRef)}</strong> · Status: <span class="badge badge-verified">${ICSE.esc(ch.syllabusStatus)}</span></div>
            </div>
            <div class="d-flex flex-wrap gap-2">
              <button type="button" class="btn btn-outline-navy btn-sm border" id="downloadNotesPdfBtn"><i class="bi bi-file-earmark-pdf me-1"></i>Download PDF</button>
              <button type="button" class="btn btn-outline-warning btn-sm text-dark" id="bookmarkChapterBtn"><i class="bi bi-bookmark-plus me-1"></i>Bookmark</button>
              <a href="/exam?chapterId=${ch.id}" data-nav="/exam?chapterId=${ch.id}" class="btn btn-emerald btn-sm"><i class="bi bi-stopwatch me-1"></i>Take Chapter Exam</a>
            </div>
          </div>
          <div class="mt-3">
            <div class="d-flex justify-content-between small fw-semibold mb-1">
              <span>Chapter Topic Progress (<span id="chProgressText">${ch.completedTopicCount}/${ch.topicCount}</span>)</span>
              <span id="chProgressPct">${pct}%</span>
            </div>
            <div class="progress" style="height:8px;"><div id="chProgressBar" class="progress-bar bg-emerald" style="width:${pct}%"></div></div>
          </div>
        </div>

        <div class="row g-4">
          <aside class="col-lg-3">
            <div class="card-academic p-3 notes-sidebar">
              <div class="input-group input-group-sm mb-3">
                <input type="text" id="inNotesSearch" class="form-control" placeholder="Highlight in notes..." />
                <button class="btn btn-navy" type="button" id="inNotesSearchBtn"><i class="bi bi-search"></i></button>
              </div>
              <div class="fw-bold small text-uppercase text-muted mb-2">9-Section Reader</div>
              <a class="notes-nav-link" href="#sec1">1. Chapter Overview</a>
              <a class="notes-nav-link" href="#sec2">2. Complete Theory</a>
              <a class="notes-nav-link" href="#sec3">3. Visual Diagrams</a>
              <a class="notes-nav-link" href="#sec4">4. Formulae & Facts</a>
              <a class="notes-nav-link" href="#sec5">5. Solved Examples</a>
              <a class="notes-nav-link" href="#sec6">6. Exam Preparation</a>
              <a class="notes-nav-link" href="#sec7">7. Practice Questions (${detail.practiceQuestions.length})</a>
              <a class="notes-nav-link" href="#sec8">8. Answer Key & Rubric</a>
              <a class="notes-nav-link" href="#sec9">9. Quick Revision</a>
            </div>
          </aside>

          <div class="col-lg-9" id="notesContentArea">
            <section id="sec1" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 1: Chapter Overview</h4>
              <p>${ICSE.esc(ov.introduction || '')}</p>
              <div class="alert alert-light border small"><strong>Board Importance:</strong> ${ICSE.esc(ov.importance || '')}<br/>
                <strong>Prerequisites:</strong> ${ICSE.esc(ov.prerequisites || '')}<br/>
                <strong>Excluded from 2027 Scope:</strong> ${ICSE.esc(ch.excludedTopicsNote || 'None')}
              </div>
              <h6 class="fw-bold text-navy mt-3">Topics & Progress Checklist</h6>
              <div class="list-group list-group-flush">
                ${topics.map(t => `
                  <label class="list-group-item d-flex align-items-start gap-2 px-0">
                    <input type="checkbox" class="form-check-input mt-1 topic-check" data-topic-id="${t.id}" ${t.completedByStudent ? 'checked' : ''} />
                    <div>
                      <div class="fw-semibold">${ICSE.esc(t.topicTitle)} <span class="badge badge-verified ms-1">${ICSE.esc(t.verificationStatus)}</span></div>
                      <div class="small text-muted">${ICSE.esc(t.subtopicTitle)} — <em>${ICSE.esc(t.learningObjective)}</em></div>
                    </div>
                  </label>
                `).join('')}
              </div>
            </section>

            <section id="sec2" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 2: Complete Theory</h4>
              <div class="notes-theory-body">${n ? n.theoryHtml : '<p>Theory content pending.</p>'}</div>
            </section>

            <section id="sec3" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 3: Visual Learning & Labelled Diagrams</h4>
              ${(n ? n.visuals : []).map((v, idx) => `
                <div class="mb-3">
                  <div class="d-flex justify-content-between align-items-center mb-2">
                    <strong>${ICSE.esc(v.title || 'Diagram')}</strong>
                    <button type="button" class="btn btn-outline-primary btn-sm zoom-diagram-btn" data-idx="${idx}"><i class="bi bi-zoom-in me-1"></i>Zoom Diagram</button>
                  </div>
                  <div class="diagram-frame text-center">${v.svg || ''}</div>
                  <p class="small text-muted mt-2 mb-0">${ICSE.esc(v.explanation || '')}</p>
                </div>
              `).join('')}
            </section>

            <section id="sec4" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 4: Important Formulae & Facts</h4>
              <div class="d-grid gap-3">
                ${(n ? n.formulae : []).map(f => `
                  <div class="formula-box">
                    <div class="d-flex justify-content-between flex-wrap gap-2">
                      <strong class="text-navy">${ICSE.esc(f.name)}</strong>
                      <span class="badge badge-gold">SI Unit: ${ICSE.esc(f.siUnit)}</span>
                    </div>
                    <div class="formula-math my-1">${ICSE.esc(f.formula)}</div>
                    <div class="small"><strong>Symbols:</strong> ${ICSE.esc(f.symbols)}</div>
                    <div class="small text-muted"><strong>Condition:</strong> ${ICSE.esc(f.condition)} · <strong>Sign Convention:</strong> ${ICSE.esc(f.signConvention)}</div>
                    <div class="small text-emerald mt-1"><strong>Example:</strong> ${ICSE.esc(f.usageExample)}</div>
                  </div>
                `).join('')}
              </div>
            </section>

            <section id="sec5" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 5: Solved Examples</h4>
              ${(n ? n.solvedExamples : []).map((ex, i) => `
                <div class="p-3 rounded-3 border bg-light mb-3">
                  <div class="d-flex justify-content-between align-items-center mb-1">
                    <strong class="text-navy">Worked Example ${i + 1}</strong>
                    <span class="badge bg-navy">${ICSE.esc(ex.level || 'Standard')}</span>
                  </div>
                  <p class="fw-semibold mb-2">${ICSE.esc(ex.problem)}</p>
                  ${ex.given ? `
                    <div class="small bg-white p-2 rounded border">
                      <div><strong>1. Given:</strong> ${ICSE.esc(ex.given)}</div>
                      <div><strong>2. Required:</strong> ${ICSE.esc(ex.required)}</div>
                      <div><strong>3. Formula:</strong> ${ICSE.esc(ex.formula)}</div>
                      <div><strong>4. Substitution:</strong> ${ICSE.esc(ex.substitution)}</div>
                      <div><strong>5. Calculation:</strong> ${ICSE.esc(ex.calculation)}</div>
                      <div class="text-emerald fw-bold"><strong>6. Final Answer:</strong> ${ICSE.esc(ex.finalAnswer)}</div>
                    </div>
                  ` : `<div class="small bg-white p-2 rounded border">${ICSE.esc(ex.solution)}</div>`}
                </div>
              `).join('')}
            </section>

            <section id="sec6" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 6: Examination Preparation</h4>
              <div class="row g-3 small">
                <div class="col-md-6">
                  <div class="p-3 rounded bg-light h-100">
                    <strong class="text-navy">Commonly Tested Concepts</strong>
                    <ul class="mt-2 mb-0">${(prep.importantTopics || []).map(x => `<li>${ICSE.esc(x)}</li>`).join('')}</ul>
                  </div>
                </div>
                <div class="col-md-6">
                  <div class="p-3 rounded bg-light h-100">
                    <strong class="text-danger">Common Mistakes to Avoid</strong>
                    <ul class="mt-2 mb-0">${(prep.commonMistakes || []).map(x => `<li>${ICSE.esc(x)}</li>`).join('')}</ul>
                  </div>
                </div>
              </div>
              <p class="small mt-3 mb-0"><strong>Answer-Writing Guidance:</strong> ${ICSE.esc(prep.answerWritingGuidance || '')}<br/>
                <span class="text-muted">${ICSE.esc(prep.markingSchemeExpectations || '')}</span></p>
            </section>

            <section id="sec7" class="notes-section-card">
              <div class="d-flex justify-content-between align-items-center mb-2">
                <h4 class="fw-bold text-navy mb-0">Section 7: Practice Questions</h4>
                <a href="/practice?chapterId=${ch.id}" data-nav="/practice?chapterId=${ch.id}" class="btn btn-navy btn-sm">Open Full Practice Arena →</a>
              </div>
              <p class="small text-muted">${ICSE.esc(n ? n.practiceSummary : '')}</p>
              ${detail.practiceQuestions.slice(0, 3).map((q, idx) => `
                <div class="p-3 border rounded mb-2 small">
                  <div class="fw-bold text-navy">Q${idx + 1}. [${ICSE.esc(q.questionType)} · ${q.marks}m] ${ICSE.esc(q.promptText)}</div>
                  <details class="mt-2"><summary class="text-emerald fw-semibold" style="cursor:pointer">Reveal Answer & Steps</summary>
                    <div class="mt-1 p-2 bg-light rounded"><strong>Answer:</strong> ${ICSE.esc(q.correctAnswer)}<br/>
                    ${(q.solutionSteps || []).map(s => `<div>• <strong>${ICSE.esc(s.label)}:</strong> ${ICSE.esc(s.detail)}</div>`).join('')}</div>
                  </details>
                </div>
              `).join('')}
            </section>

            <section id="sec8" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-2">Section 8: Answer Key & Marking Standards</h4>
              <p class="small mb-0">${ICSE.esc(n ? n.answerKeyNotes : '')}</p>
            </section>

            <section id="sec9" class="notes-section-card">
              <h4 class="fw-bold text-navy mb-3">Section 9: Quick Revision & Final Checklist</h4>
              <p>${ICSE.esc(rev.summary || '')}</p>
              <div class="p-3 rounded bg-light small">
                <strong>Final Chapter Mastery Checklist:</strong>
                <ul class="mt-2 mb-0">${(rev.finalChecklist || []).map(c => `<li>${ICSE.esc(c)}</li>`).join('')}</ul>
              </div>
            </section>
          </div>
        </div>
      </div>
    `;

    // Wire Zoom buttons
    document.querySelectorAll('.zoom-diagram-btn').forEach(btn => {
      btn.addEventListener('click', () => {
        const v = n.visuals[Number(btn.dataset.idx)];
        ICSE.openDiagramModal(v.title, v.svg, v.explanation);
      });
    });

    // Wire PDF download
    document.getElementById('downloadNotesPdfBtn').addEventListener('click', async () => {
      try {
        await ICSE.downloadPdf(`/api/chapters/${ch.id}/notes.pdf`, `ICSE-BANK-2027-${ch.slug}.pdf`);
        ICSE.toast('Chapter Notes PDF downloaded!');
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });

    // Wire Bookmark
    document.getElementById('bookmarkChapterBtn').addEventListener('click', async () => {
      if (!ICSE.state.token) { ICSE.toast('Sign in to save bookmarks.', 'info'); return; }
      const selected = window.getSelection().toString().trim();
      const title = prompt('Bookmark label for ' + ch.title + ':', selected ? selected.slice(0, 60) : 'Important Concept');
      if (!title) return;
      try {
        await ICSE.api('/api/bookmarks', {
          method: 'POST',
          body: JSON.stringify({ chapterId: ch.id, sectionKey: 'Notes', title, highlightText: selected || ch.title, noteComment: '' })
        });
        ICSE.toast('Saved to your bookmarks!');
      } catch (e) { ICSE.toast(e.message, 'danger'); }
    });

    // Wire Topic completion checkboxes
    document.querySelectorAll('.topic-check').forEach(cb => {
      cb.addEventListener('change', async () => {
        if (!ICSE.state.token) {
          cb.checked = !cb.checked;
          ICSE.toast('Sign in to track topic completion.', 'info');
          return;
        }
        try {
          await ICSE.api('/api/progress/topics', {
            method: 'POST',
            body: JSON.stringify({ topicId: Number(cb.dataset.topicId), completed: cb.checked })
          });
          const total = document.querySelectorAll('.topic-check').length;
          const done = document.querySelectorAll('.topic-check:checked').length;
          const newPct = total ? Math.round((done * 100) / total) : 0;
          document.getElementById('chProgressText').textContent = `${done}/${total}`;
          document.getElementById('chProgressPct').textContent = `${newPct}%`;
          document.getElementById('chProgressBar').style.width = `${newPct}%`;
          ICSE.toast(cb.checked ? 'Topic marked completed!' : 'Topic marked pending.');
        } catch (e) {
          cb.checked = !cb.checked;
          ICSE.toast(e.message, 'danger');
        }
      });
    });

    // Wire In-Notes highlight search
    document.getElementById('inNotesSearchBtn').addEventListener('click', () => {
      const term = document.getElementById('inNotesSearch').value.trim();
      const area = document.getElementById('sec2');
      if (!term || !n) return;
      const safeRegex = new RegExp('(' + term.replace(/[.*+?^${}()|[\]\\]/g, '\\$&') + ')', 'gi');
      area.querySelector('.notes-theory-body').innerHTML = n.theoryHtml.replace(safeRegex, '<mark class="highlight-hit">$1</mark>');
      const firstHit = area.querySelector('mark.highlight-hit');
      if (firstHit) firstHit.scrollIntoView({ behavior: 'smooth', block: 'center' });
      else ICSE.toast('Term not found in Theory section.', 'info');
    });
  },

  async renderPractice(root) {
    const params = new URLSearchParams(window.location.search);
    const initSubject = params.get('subject') || '';
    const initChapterId = params.get('chapterId') || '';
    const [subjects, chapters] = await Promise.all([ICSE.api('/api/subjects'), ICSE.api('/api/chapters')]);

    root.innerHTML = `
      <div class="container py-4">
        <div class="card-academic p-4 mb-4">
          <h1 class="fw-bold text-navy mb-2">Practice Questions Arena</h1>
          <p class="text-muted small mb-3">Filter verified ICSE 2027 questions by subject, chapter, type, and difficulty, with full step-by-step solutions.</p>
          <div class="row g-2">
            <div class="col-md-3">
              <select id="pqSubject" class="form-select form-select-sm">
                <option value="">All Subjects</option>
                ${subjects.map(s => `<option value="${ICSE.esc(s.slug)}" ${initSubject === s.slug ? 'selected' : ''}>${ICSE.esc(s.name)}</option>`).join('')}
              </select>
            </div>
            <div class="col-md-4">
              <select id="pqChapter" class="form-select form-select-sm">
                <option value="">All Chapters</option>
                ${chapters.map(c => `<option value="${c.id}" ${initChapterId == c.id ? 'selected' : ''}>${ICSE.esc(c.subjectCode)} Ch.${c.chapterNumber}: ${ICSE.esc(c.title)}</option>`).join('')}
              </select>
            </div>
            <div class="col-md-3">
              <select id="pqType" class="form-select form-select-sm">
                <option value="">All Types</option>
                <option value="MCQ">MCQ</option>
                <option value="NUMERICAL">Numerical</option>
                <option value="SHORT_ANSWER">Short Answer</option>
                <option value="DIAGRAM_BASED">Diagram Based</option>
              </select>
            </div>
            <div class="col-md-2">
              <button type="button" id="pqFilterBtn" class="btn btn-navy btn-sm w-100">Load Questions</button>
            </div>
          </div>
        </div>
        <div id="pqList"></div>
      </div>
    `;

    const loadQs = async () => {
      const qs = new URLSearchParams();
      const sub = document.getElementById('pqSubject').value;
      const ch = document.getElementById('pqChapter').value;
      const tp = document.getElementById('pqType').value;
      if (sub) qs.set('subject', sub);
      if (ch) qs.set('chapterId', ch);
      if (tp) qs.set('type', tp);
      const list = await ICSE.api('/api/questions?' + qs.toString());
      const box = document.getElementById('pqList');
      if (!list.length) {
        box.innerHTML = '<div class="alert alert-info">No questions matched this filter.</div>';
        return;
      }
      box.innerHTML = list.map((q, i) => `
        <div class="card-academic p-4 mb-3">
          <div class="d-flex justify-content-between align-items-center mb-2">
            <span class="badge bg-navy">${ICSE.esc(q.subjectName)} · ${ICSE.esc(q.chapterTitle)}</span>
            <span class="badge badge-gold">${ICSE.esc(q.questionType)} · ${ICSE.esc(q.difficulty)} · ${q.marks}m</span>
          </div>
          <h6 class="fw-bold text-navy">Q${i + 1}. ${ICSE.esc(q.promptText)}</h6>
          ${q.diagramSvg ? `<div class="diagram-frame my-3">${q.diagramSvg}</div>` : ''}
          ${q.options && q.options.length ? `
            <div class="row g-2 my-2">
              ${q.options.map(opt => `
                <div class="col-md-6">
                  <button type="button" class="btn btn-outline-secondary btn-sm w-100 text-start pq-opt-btn"
                    data-correct="${ICSE.esc(q.correctAnswer)}" data-choice="${ICSE.esc(opt)}">${ICSE.esc(opt)}</button>
                </div>
              `).join('')}
            </div>
          ` : ''}
          <details class="mt-2">
            <summary class="text-emerald fw-semibold small" style="cursor:pointer;">Show Marking Scheme & Step-by-Step Solution</summary>
            <div class="p-3 bg-light rounded mt-2 small">
              <div><strong>Correct Answer:</strong> ${ICSE.esc(q.correctAnswer)} ${q.answerUnit ? '(' + ICSE.esc(q.answerUnit) + ')' : ''}</div>
              ${(q.solutionSteps || []).map(s => `<div class="mt-1">• <strong>${ICSE.esc(s.label)}:</strong> ${ICSE.esc(s.detail)}</div>`).join('')}
            </div>
          </details>
        </div>
      `).join('');

      document.querySelectorAll('.pq-opt-btn').forEach(btn => {
        btn.addEventListener('click', () => {
          const ok = btn.dataset.choice === btn.dataset.correct;
          btn.classList.remove('btn-outline-secondary');
          btn.classList.add(ok ? 'btn-success' : 'btn-danger');
          ICSE.toast(ok ? 'Correct!' : 'Incorrect — check the step-by-step solution below.', ok ? 'success' : 'warning');
        });
      });
    };

    document.getElementById('pqFilterBtn').addEventListener('click', loadQs);
    await loadQs();
  }
};
