// ICSE BANK 2027 — Public, Authentication & Legal Pages (Pages 1-5, 22-24)

window.PublicPages = {
  async renderHome(root) {
    const subjects = await ICSE.api('/api/subjects');
    ICSE.state.subjects = subjects;
    const leaders = await ICSE.api('/api/leaderboard');
    const top3 = leaders.slice(0, 3);

    root.innerHTML = `
      <section class="hero-academic py-5">
        <div class="container py-3">
          <div class="row align-items-center g-4">
            <div class="col-lg-7">
              <span class="badge rounded-pill text-bg-warning text-dark px-3 py-2 mb-3 fw-bold">
                <i class="bi bi-patch-check-fill me-1"></i> CISCE Class 10 · 2027 Board Syllabus Verified
              </span>
              <h1 class="display-5 fw-bold mb-3">ICSE BANK 2027<br/><span class="text-gold">Learn Smart. Practise Hard. Achieve More.</span></h1>
              <p class="lead text-light opacity-90 mb-4">
                A complete full-stack board preparation platform for ICSE Class 10 Physics, Chemistry, and Mathematics — featuring 9-section chapter notes, labelled scientific diagrams, personalised study timetables, timed automated exams, official PDF marksheets, and weakness analytics.
              </p>
              <div class="d-flex flex-wrap gap-2">
                <a href="/chapters" data-nav="/chapters" class="btn btn-emerald btn-lg px-4"><i class="bi bi-book-half me-2"></i>Explore 36 Chapters</a>
                <a href="/exam" data-nav="/exam" class="btn btn-gold btn-lg px-4"><i class="bi bi-stopwatch me-2"></i>Take Online Exam</a>
                ${ICSE.state.user
                  ? `<a href="/dashboard" data-nav="/dashboard" class="btn btn-outline-light btn-lg px-4">Open My Dashboard</a>`
                  : `<a href="/register" data-nav="/register" class="btn btn-outline-light btn-lg px-4">Create Student Account</a>`}
              </div>
            </div>
            <div class="col-lg-5">
              <div class="bg-white text-dark rounded-4 p-4 shadow-lg border-top border-4 border-warning">
                <div class="d-flex justify-content-between align-items-center mb-3">
                  <h5 class="fw-bold text-navy mb-0"><i class="bi bi-search me-2 text-emerald"></i>Search ICSE 2027 Notes</h5>
                  <span class="badge badge-verified">36 Chapters</span>
                </div>
                <form id="homeNotesSearchForm" class="input-group mb-3">
                  <input type="text" class="form-control" id="homeSearchInput" placeholder="e.g. Critical angle, Cryolite, Ogive..." required />
                  <button class="btn btn-navy" type="submit">Search</button>
                </form>
                <div id="homeSearchResults" class="small"></div>
                <hr/>
                <div class="row text-center g-2">
                  <div class="col-4"><div class="p-2 rounded bg-light"><div class="fw-bold text-navy fs-5">36</div><div class="small text-muted">Chapters</div></div></div>
                  <div class="col-4"><div class="p-2 rounded bg-light"><div class="fw-bold text-emerald fs-5">9-Part</div><div class="small text-muted">Note Depth</div></div></div>
                  <div class="col-4"><div class="p-2 rounded bg-light"><div class="fw-bold text-gold fs-5">PDF</div><div class="small text-muted">Marksheets</div></div></div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      <section class="container my-5">
        <div class="d-flex justify-content-between align-items-end mb-4">
          <div>
            <h2 class="fw-bold text-navy mb-1">Prescribed Class 10 Subjects (2027)</h2>
            <p class="text-muted mb-0">Aligned with CISCE regulations and Selina / M.L. Aggarwal methods.</p>
          </div>
          <a href="/about" data-nav="/about" class="btn btn-outline-secondary btn-sm">Syllabus Integrity Charter →</a>
        </div>
        <div class="row g-4">
          ${subjects.map(s => `
            <div class="col-md-4">
              <div class="card-academic p-4 h-100 subject-accent-${ICSE.esc(s.code)}">
                <div class="d-flex justify-content-between align-items-center mb-2">
                  <span class="badge badge-verified">${ICSE.esc(s.paperCode)}</span>
                  <span class="small fw-bold text-muted">${s.chapterCount} Chapters</span>
                </div>
                <h4 class="fw-bold text-navy">${ICSE.esc(s.name)}</h4>
                <p class="small text-muted mb-2"><i class="bi bi-journal-bookmark me-1"></i>${ICSE.esc(s.textbookReference)}</p>
                <p class="small mb-3">${ICSE.esc(s.description)}</p>
                <div class="small text-muted mb-3">Board Paper: <strong>${s.externalMarks}m</strong> (${s.examDurationMinutes} min) + Internal: <strong>${s.internalMarks}m</strong></div>
                <div class="d-flex gap-2 mt-auto">
                  <a href="/subjects/${ICSE.esc(s.slug)}" data-nav="/subjects/${ICSE.esc(s.slug)}" class="btn btn-navy btn-sm flex-grow-1">Open ${ICSE.esc(s.name)}</a>
                  <a href="/practice?subject=${ICSE.esc(s.slug)}" data-nav="/practice?subject=${ICSE.esc(s.slug)}" class="btn btn-outline-success btn-sm">Practice</a>
                </div>
              </div>
            </div>
          `).join('')}
        </div>
      </section>

      <section class="container my-5">
        <div class="row g-4">
          <div class="col-lg-8">
            <div class="card-academic p-4 h-100">
              <h3 class="fw-bold text-navy mb-3">Every Chapter Built on Our 9-Section Mastery Architecture</h3>
              <div class="row g-3 small">
                ${[
                  ['1. Overview', 'Learning objectives, prerequisites & time budgets'],
                  ['2. Complete Theory', 'Textbook-depth explanations, laws & applications'],
                  ['3. Visual Learning', 'Zoomable scientific SVG diagrams & flowcharts'],
                  ['4. Formulae & Facts', 'Symbols, SI units, sign conventions & derivations'],
                  ['5. Solved Examples', 'Given → Required → Formula → Substitution → Unit'],
                  ['6. Exam Preparation', 'Common mistakes, marking expectations & tips'],
                  ['7. Practice Questions', 'MCQs, Numericals, Diagram & HOTS sets'],
                  ['8. Answer Key', 'Step-by-step solutions & marking points'],
                  ['9. Quick Revision', 'Formula sheet, mind map & final checklist']
                ].map(([t, d]) => `
                  <div class="col-md-4"><div class="p-3 rounded-3 bg-light h-100 border">
                    <div class="fw-bold text-navy">${t}</div>
                    <div class="text-muted mt-1">${d}</div>
                  </div></div>
                `).join('')}
              </div>
            </div>
          </div>
          <div class="col-lg-4">
            <div class="card-academic p-4 h-100">
              <div class="d-flex justify-content-between align-items-center mb-3">
                <h5 class="fw-bold text-navy mb-0"><i class="bi bi-trophy-fill text-gold me-2"></i>Top Scholars</h5>
                <a href="/leaderboard" data-nav="/leaderboard" class="small fw-semibold">Full Board →</a>
              </div>
              <div class="list-group list-group-flush">
                ${top3.map(e => `
                  <div class="list-group-item px-0 d-flex justify-content-between align-items-center">
                    <div>
                      <span class="badge bg-navy me-2">#${e.rank}</span>
                      <strong>${ICSE.esc(e.displayName)}</strong>
                      <div class="small text-muted">${ICSE.esc(e.schoolName)}</div>
                    </div>
                    <span class="badge badge-verified">${e.averageScorePercent}% Avg</span>
                  </div>
                `).join('')}
              </div>
              <div class="mt-3 pt-2 border-top d-grid gap-2">
                <a href="/planner" data-nav="/planner" class="btn btn-outline-primary btn-sm">Build Personal Study Timetable</a>
                <a href="/login" data-nav="/login" class="btn btn-emerald btn-sm">Sign In (Demo Accounts Available)</a>
              </div>
            </div>
          </div>
        </div>
      </section>
    `;

    document.getElementById('homeNotesSearchForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const q = document.getElementById('homeSearchInput').value.trim();
      if (q.length < 2) return;
      const hits = await ICSE.api('/api/chapters/search?q=' + encodeURIComponent(q));
      const box = document.getElementById('homeSearchResults');
      if (!hits.length) {
        box.innerHTML = '<div class="text-muted">No matching topics found. Try "lens", "electrolysis", or "ogive".</div>';
        return;
      }
      box.innerHTML = hits.slice(0, 4).map(h => `
        <div class="p-2 border rounded mb-2 bg-light">
          <a href="/notes/${ICSE.esc(h.chapterSlug)}" data-nav="/notes/${ICSE.esc(h.chapterSlug)}" class="fw-bold text-navy text-decoration-none">
            ${ICSE.esc(h.subjectName)} · ${ICSE.esc(h.chapterTitle)}
          </a>
          <div class="text-muted">${ICSE.esc(h.sectionName)}: ${ICSE.esc(h.snippet)}</div>
        </div>
      `).join('');
    });
  },

  renderAbout(root) {
    root.innerHTML = `
      <div class="container py-5">
        <div class="card-academic p-4 p-md-5">
          <span class="badge badge-gold mb-2">Academic Governance & Architecture</span>
          <h1 class="fw-bold text-navy mb-3">About ICSE BANK 2027</h1>
          <p class="lead text-muted">ICSE BANK (<em>Learn Smart. Practise Hard. Achieve More.</em>) is a structured digital learning, assessment, and performance analytics platform engineered specifically for Class 10 students appearing in the <strong>CISCE 2027 Board Examinations</strong>.</p>
          <hr class="my-4"/>
          <div class="row g-4">
            <div class="col-md-6">
              <h4 class="fw-bold text-navy">1. Official Syllabus Authority</h4>
              <p>Every chapter, topic, subtopic, and excluded-topic advisory in our database is mapped against the official CISCE Class 10 (Year 2027) syllabus regulations for Physics (Paper 1), Chemistry (Paper 2), and Mathematics (Code 51).</p>
              <h4 class="fw-bold text-navy mt-4">2. Textbook Alignment & Originality</h4>
              <p>Notes and worked solutions follow the pedagogical sequence and conventions of <strong>Selina Concise Physics</strong>, <strong>Selina Concise Chemistry</strong>, and <strong>M.L. Aggarwal Mathematics</strong> while presenting 100% original explanations, diagrams, solved numericals, and practice banks.</p>
            </div>
            <div class="col-md-6">
              <h4 class="fw-bold text-navy">3. Closed-Loop Assessment Engine</h4>
              <p>Students study 9-section notes, mark topics complete, practise filtered board-style questions, take timed chapter or subject examinations with automatic answer evaluation, download official OpenPDF marksheets, receive Gmail score reports, and close weak topics via analytics.</p>
              <h4 class="fw-bold text-navy mt-4">4. Safety & Minor-Friendly Design</h4>
              <p>Leaderboard participation is opt-in and supports pseudonymous display names. Passwords are BCrypt-hashed, APIs use stateless JWT authentication, and administrator workflows verify syllabus completeness before marking any chapter complete.</p>
            </div>
          </div>
        </div>
      </div>
    `;
  },

  renderRegister(root) {
    root.innerHTML = `
      <div class="container py-5">
        <div class="row justify-content-center">
          <div class="col-lg-6">
            <div class="card-academic p-4 p-md-5">
              <h2 class="fw-bold text-navy mb-1">Student Registration</h2>
              <p class="text-muted small mb-4">Join ICSE BANK 2027 to track chapter mastery, take timed exams, and generate your board study plan.</p>
              <form id="registerForm">
                <div class="mb-3">
                  <label class="form-label fw-semibold">Full Name</label>
                  <input type="text" name="fullName" class="form-control" required minlength="2" placeholder="e.g. Aarav Chatterjee" />
                </div>
                <div class="row g-3 mb-3">
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Display Name (Leaderboard)</label>
                    <input type="text" name="displayName" class="form-control" placeholder="e.g. Aarav C." />
                  </div>
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Target Board %</label>
                    <input type="number" name="targetBoardPercentage" class="form-control" value="95" min="50" max="100" required />
                  </div>
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Email / Gmail Address</label>
                  <input type="email" name="email" class="form-control" required placeholder="student@gmail.com" />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">School Name</label>
                  <input type="text" name="schoolName" class="form-control" placeholder="e.g. Don Bosco School" />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Password (min 8 chars)</label>
                  <input type="password" name="password" class="form-control" required minlength="8" />
                </div>
                <div id="registerError" class="alert alert-danger d-none small"></div>
                <button type="submit" class="btn btn-emerald w-100 py-2">Register & Send Verification Code</button>
              </form>
              <div class="text-center mt-3 small">Already registered? <a href="/login" data-nav="/login">Sign in here</a></div>
            </div>
          </div>
        </div>
      </div>
    `;

    document.getElementById('registerForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      const errBox = document.getElementById('registerError');
      errBox.classList.add('d-none');
      try {
        const res = await ICSE.api('/api/auth/register', {
          method: 'POST',
          body: JSON.stringify({
            fullName: fd.get('fullName'),
            displayName: fd.get('displayName'),
            email: fd.get('email'),
            password: fd.get('password'),
            schoolName: fd.get('schoolName'),
            targetBoardPercentage: Number(fd.get('targetBoardPercentage'))
          })
        });
        ICSE.setAuth(res.token, res.user);
        sessionStorage.setItem('icse_pending_verify_email', res.user.email);
        if (res.devVerificationOtpPreview) {
          sessionStorage.setItem('icse_dev_otp', res.devVerificationOtpPreview);
        }
        ICSE.toast('Account created! Verify your email with the 6-digit OTP.');
        ICSE.navigate('/verify-email');
      } catch (e) {
        errBox.textContent = e.message;
        errBox.classList.remove('d-none');
      }
    });
  },

  renderLogin(root) {
    root.innerHTML = `
      <div class="container py-5">
        <div class="row justify-content-center">
          <div class="col-lg-5">
            <div class="card-academic p-4 p-md-5">
              <h2 class="fw-bold text-navy mb-1">Student & Admin Sign In</h2>
              <p class="text-muted small mb-4">Access your personalised dashboard, chapter progress, and marksheets.</p>
              <form id="loginForm">
                <div class="mb-3">
                  <label class="form-label fw-semibold">Email Address</label>
                  <input type="email" name="email" id="loginEmail" class="form-control" required />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Password</label>
                  <input type="password" name="password" id="loginPassword" class="form-control" required />
                </div>
                <div id="loginError" class="alert alert-danger d-none small"></div>
                <button type="submit" class="btn btn-navy w-100 py-2">Sign In</button>
              </form>

              <div class="mt-4 p-3 rounded-3 bg-light border small">
                <div class="fw-bold text-navy mb-2">Quick Demo Access (Pre-Seeded Verified Accounts):</div>
                <div class="d-flex gap-2 flex-wrap">
                  <button type="button" class="btn btn-outline-success btn-sm" id="fillDemoStudent">
                    <i class="bi bi-person-check me-1"></i>Demo Student
                  </button>
                  <button type="button" class="btn btn-outline-dark btn-sm" id="fillDemoAdmin">
                    <i class="bi bi-shield-lock me-1"></i>Demo Admin
                  </button>
                </div>
                <div class="text-muted mt-2">Student: <code>arjun.mehta@icsebank.edu</code> / <code>Student@2027</code><br/>Admin: <code>admin@icsebank.edu</code> / <code>Admin@2027</code></div>
              </div>
              <div class="text-center mt-3 small">New student? <a href="/register" data-nav="/register">Create account</a> · <a href="/verify-email" data-nav="/verify-email">Verify Email</a></div>
            </div>
          </div>
        </div>
      </div>
    `;

    document.getElementById('fillDemoStudent').onclick = () => {
      document.getElementById('loginEmail').value = 'arjun.mehta@icsebank.edu';
      document.getElementById('loginPassword').value = 'Student@2027';
    };
    document.getElementById('fillDemoAdmin').onclick = () => {
      document.getElementById('loginEmail').value = 'admin@icsebank.edu';
      document.getElementById('loginPassword').value = 'Admin@2027';
    };

    document.getElementById('loginForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      const errBox = document.getElementById('loginError');
      errBox.classList.add('d-none');
      try {
        const res = await ICSE.api('/api/auth/login', {
          method: 'POST',
          body: JSON.stringify({ email: fd.get('email'), password: fd.get('password') })
        });
        ICSE.setAuth(res.token, res.user);
        ICSE.toast('Welcome back, ' + res.user.fullName + '!');
        ICSE.navigate(res.user.role === 'ADMIN' ? '/admin' : '/dashboard');
      } catch (e) {
        errBox.textContent = e.message;
        errBox.classList.remove('d-none');
      }
    });
  },

  renderVerifyEmail(root) {
    const emailPrefill = sessionStorage.getItem('icse_pending_verify_email') || (ICSE.state.user ? ICSE.state.user.email : '');
    const otpPreview = sessionStorage.getItem('icse_dev_otp');

    root.innerHTML = `
      <div class="container py-5">
        <div class="row justify-content-center">
          <div class="col-lg-5">
            <div class="card-academic p-4 p-md-5">
              <h2 class="fw-bold text-navy mb-2">Email Verification</h2>
              <p class="text-muted small">Enter the 6-digit verification code sent to your email address.</p>
              ${otpPreview ? `<div class="alert alert-info small"><strong>Local Dev OTP Preview:</strong> <code>${ICSE.esc(otpPreview)}</code> (SMTP is in local simulation mode)</div>` : ''}
              <form id="verifyEmailForm">
                <div class="mb-3">
                  <label class="form-label fw-semibold">Email Address</label>
                  <input type="email" name="email" id="verifyEmailInput" class="form-control" value="${ICSE.esc(emailPrefill)}" required />
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">6-Digit OTP Code</label>
                  <input type="text" name="otp" class="form-control" maxlength="6" placeholder="123456" required />
                </div>
                <div id="verifyMsg" class="alert d-none small"></div>
                <button type="submit" class="btn btn-emerald w-100 mb-2">Verify Email</button>
                <button type="button" id="resendOtpBtn" class="btn btn-outline-secondary w-100 btn-sm">Resend Verification Code</button>
              </form>
            </div>
          </div>
        </div>
      </div>
    `;

    document.getElementById('verifyEmailForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      const box = document.getElementById('verifyMsg');
      try {
        const user = await ICSE.api('/api/auth/verify-email', {
          method: 'POST',
          body: JSON.stringify({ email: fd.get('email'), otp: fd.get('otp') })
        });
        if (ICSE.state.token) ICSE.setAuth(ICSE.state.token, user);
        sessionStorage.removeItem('icse_dev_otp');
        ICSE.toast('Email verified successfully!');
        ICSE.navigate(ICSE.state.token ? '/dashboard' : '/login');
      } catch (e) {
        box.className = 'alert alert-danger small';
        box.textContent = e.message;
      }
    });

    document.getElementById('resendOtpBtn').addEventListener('click', async () => {
      const email = document.getElementById('verifyEmailInput').value.trim();
      if (!email) return;
      try {
        const res = await ICSE.api('/api/auth/resend-verification', {
          method: 'POST',
          body: JSON.stringify({ email })
        });
        if (res.devVerificationOtpPreview) {
          sessionStorage.setItem('icse_dev_otp', res.devVerificationOtpPreview);
        }
        ICSE.toast('New verification code issued!');
        PublicPages.renderVerifyEmail(root);
      } catch (e) {
        ICSE.toast(e.message, 'danger');
      }
    });
  },

  renderContact(root) {
    const user = ICSE.state.user;
    root.innerHTML = `
      <div class="container py-5">
        <div class="row g-4">
          <div class="col-lg-5">
            <div class="card-academic p-4 h-100 bg-navy text-white">
              <h2 class="fw-bold mb-3">Contact & Academic Support</h2>
              <p class="opacity-75">Need clarification on an ICSE 2027 syllabus topic, numerical step, or technical issue? Submit a ticket directly to our academic review team.</p>
              <ul class="list-unstyled small mt-4">
                <li class="mb-2"><i class="bi bi-envelope-fill text-gold me-2"></i>support@icsebank.edu</li>
                <li class="mb-2"><i class="bi bi-clock-fill text-gold me-2"></i>Mon–Sat · 9:00 AM – 7:00 PM IST</li>
                <li><i class="bi bi-shield-check text-gold me-2"></i>CISCE 2027 Syllabus Verification Desk</li>
              </ul>
            </div>
          </div>
          <div class="col-lg-7">
            <div class="card-academic p-4">
              <h4 class="fw-bold text-navy mb-3">Submit a Support Ticket</h4>
              <form id="supportForm">
                <div class="row g-3 mb-3">
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Your Name</label>
                    <input type="text" name="name" class="form-control" value="${ICSE.esc(user ? user.fullName : '')}" required />
                  </div>
                  <div class="col-md-6">
                    <label class="form-label fw-semibold">Email</label>
                    <input type="email" name="email" class="form-control" value="${ICSE.esc(user ? user.email : '')}" required />
                  </div>
                </div>
                <div class="row g-3 mb-3">
                  <div class="col-md-5">
                    <label class="form-label fw-semibold">Category</label>
                    <select name="category" class="form-select">
                      <option value="ACADEMIC_DOUBT">Academic / Syllabus Doubt</option>
                      <option value="MARKSHEET_EMAIL">Marksheet & Email Delivery</option>
                      <option value="TECHNICAL">Technical Issue</option>
                      <option value="TEXTBOOK_QUERY">Textbook Solution Request</option>
                    </select>
                  </div>
                  <div class="col-md-7">
                    <label class="form-label fw-semibold">Subject</label>
                    <input type="text" name="subject" class="form-control" required placeholder="Brief summary" />
                  </div>
                </div>
                <div class="mb-3">
                  <label class="form-label fw-semibold">Message</label>
                  <textarea name="message" rows="4" class="form-control" required minlength="10" placeholder="Describe your question or issue..."></textarea>
                </div>
                <button type="submit" class="btn btn-emerald px-4">Submit Ticket</button>
              </form>
              <div id="supportAck" class="alert alert-success mt-3 d-none"></div>
            </div>
          </div>
        </div>
      </div>
    `;
    document.getElementById('supportForm').addEventListener('submit', async (ev) => {
      ev.preventDefault();
      const fd = new FormData(ev.target);
      try {
        const res = await ICSE.api('/api/support/tickets', {
          method: 'POST',
          body: JSON.stringify(Object.fromEntries(fd.entries()))
        });
        const ack = document.getElementById('supportAck');
        ack.classList.remove('d-none');
        ack.textContent = `Ticket #${res.id} submitted (${res.status}). Our academic team will reply to ${res.email}.`;
        ev.target.reset();
      } catch (e) {
        ICSE.toast(e.message, 'danger');
      }
    });
  },

  renderPrivacy(root) {
    root.innerHTML = `
      <div class="container py-5"><div class="card-academic p-4 p-md-5">
        <h1 class="fw-bold text-navy mb-3">Privacy Policy</h1>
        <p class="text-muted">Effective for ICSE BANK 2027 Academic Cycle</p>
        <h5>1. Data Minimisation & Student Safety</h5>
        <p>We collect only essential academic profile fields (name, email, optional school name, study preferences, and assessment records). Passwords are hashed using BCrypt and never stored in plaintext.</p>
        <h5>2. Pseudonymous Global Leaderboard</h5>
        <p>Students may opt out of the Global Leaderboard entirely or enable <strong>Pseudonymous Mode</strong> from Profile Settings so only an anonymised Scholar ID appears publicly.</p>
        <h5>3. Email & Marksheet Delivery</h5>
        <p>Gmail notifications and PDF marksheets are dispatched only when enabled by the student in Settings or explicitly requested after an assessment.</p>
      </div></div>
    `;
  },

  renderTerms(root) {
    root.innerHTML = `
      <div class="container py-5"><div class="card-academic p-4 p-md-5">
        <h1 class="fw-bold text-navy mb-3">Terms and Conditions</h1>
        <h5>1. Original Educational Content</h5>
        <p>All notes, diagrams, solved examples, and assessment items on ICSE BANK 2027 are original educational resources aligned with the CISCE 2027 Class 10 syllabus and prescribed textbook frameworks.</p>
        <h5>2. Examination Disclaimer</h5>
        <p>Practice sets and mock examinations are designed for preparation and diagnostic feedback. ICSE BANK does not claim that any specific question is guaranteed to appear in the CISCE board examination.</p>
        <h5>3. Acceptable Use</h5>
        <p>Student accounts are for personal study only. Automated scraping or sharing of admin credentials is prohibited.</p>
      </div></div>
    `;
  }
};
