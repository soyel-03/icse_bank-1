// ICSE BANK 2027 — Main SPA Router, Navigation Shell & Footer

window.renderShell = function () {
  const user = ICSE.state.user;
  const path = window.location.pathname;
  const nav = document.getElementById('app-navbar');
  nav.innerHTML = `
    <nav class="navbar navbar-expand-lg navbar-dark icse-navbar sticky-top">
      <div class="container">
        <a class="brand-mark" href="/" data-nav="/">
          <span class="brand-shield">IB</span>
          <div>
            <div class="fw-bold lh-1">ICSE BANK <span class="text-gold">2027</span></div>
            <div class="small opacity-75" style="font-size:0.72rem;">Learn Smart. Practise Hard. Achieve More.</div>
          </div>
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNavCollapse">
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="mainNavCollapse">
          <ul class="navbar-nav ms-auto align-items-lg-center gap-lg-1 small fw-semibold">
            <li class="nav-item dropdown">
              <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">Subjects</a>
              <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="/subjects/physics" data-nav="/subjects/physics">Physics (Selina)</a></li>
                <li><a class="dropdown-item" href="/subjects/chemistry" data-nav="/subjects/chemistry">Chemistry (Selina)</a></li>
                <li><a class="dropdown-item" href="/subjects/mathematics" data-nav="/subjects/mathematics">Mathematics (M.L. Aggarwal)</a></li>
                <li><hr class="dropdown-divider"/></li>
                <li><a class="dropdown-item" href="/chapters" data-nav="/chapters">All 36 Chapters</a></li>
              </ul>
            </li>
            <li class="nav-item"><a class="nav-link ${path.startsWith('/practice') ? 'active text-gold' : ''}" href="/practice" data-nav="/practice">Practice</a></li>
            <li class="nav-item"><a class="nav-link ${path.startsWith('/exam') ? 'active text-gold' : ''}" href="/exam" data-nav="/exam">Online Exam</a></li>
            <li class="nav-item"><a class="nav-link ${path.startsWith('/planner') ? 'active text-gold' : ''}" href="/planner" data-nav="/planner">Planner</a></li>
            <li class="nav-item"><a class="nav-link ${path.startsWith('/leaderboard') ? 'active text-gold' : ''}" href="/leaderboard" data-nav="/leaderboard">Leaderboard</a></li>
            ${user ? `
              <li class="nav-item"><a class="nav-link ${path === '/dashboard' ? 'active text-gold' : ''}" href="/dashboard" data-nav="/dashboard">Dashboard</a></li>
              <li class="nav-item"><a class="nav-link ${path === '/analytics' ? 'active text-gold' : ''}" href="/analytics" data-nav="/analytics">Analytics</a></li>
              ${user.role === 'ADMIN' ? `<li class="nav-item"><a class="nav-link text-warning" href="/admin" data-nav="/admin">Admin</a></li>` : ''}
              <li class="nav-item dropdown ms-lg-2">
                <a class="btn btn-outline-light btn-sm dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                  <i class="bi bi-person-circle me-1"></i>${ICSE.esc(user.displayName)}
                </a>
                <ul class="dropdown-menu dropdown-menu-end">
                  <li><a class="dropdown-item" href="/profile" data-nav="/profile">Profile & Settings</a></li>
                  <li><a class="dropdown-item" href="/timetable" data-nav="/timetable">Weekly Timetable</a></li>
                  <li><a class="dropdown-item" href="/results" data-nav="/results">Exam Results</a></li>
                  <li><hr class="dropdown-divider"/></li>
                  <li><button class="dropdown-item text-danger" id="navLogoutBtn">Sign Out</button></li>
                </ul>
              </li>
            ` : `
              <li class="nav-item ms-lg-2"><a class="btn btn-outline-light btn-sm" href="/login" data-nav="/login">Sign In</a></li>
              <li class="nav-item"><a class="btn btn-emerald btn-sm" href="/register" data-nav="/register">Register</a></li>
            `}
          </ul>
        </div>
      </div>
    </nav>
  `;

  const logoutBtn = document.getElementById('navLogoutBtn');
  if (logoutBtn) logoutBtn.onclick = () => ICSE.logout();

  document.getElementById('app-footer').innerHTML = `
    <div class="container py-5 small">
      <div class="row g-4">
        <div class="col-md-4">
          <h5 class="fw-bold text-white">ICSE BANK 2027</h5>
          <p class="opacity-75">Learn Smart. Practise Hard. Achieve More. Complete CISCE Class 10 board preparation platform for Physics, Chemistry, and Mathematics.</p>
        </div>
        <div class="col-md-4">
          <h6 class="fw-bold text-gold">Academic Modules</h6>
          <div class="d-grid gap-1">
            <a href="/subjects/physics" data-nav="/subjects/physics">Physics (Selina Concise)</a>
            <a href="/subjects/chemistry" data-nav="/subjects/chemistry">Chemistry (Selina Concise)</a>
            <a href="/subjects/mathematics" data-nav="/subjects/mathematics">Mathematics (M.L. Aggarwal)</a>
            <a href="/chapters" data-nav="/chapters">All 36 Chapters & Notes</a>
            <a href="/exam" data-nav="/exam">Online Examinations & Marksheets</a>
          </div>
        </div>
        <div class="col-md-4">
          <h6 class="fw-bold text-gold">Platform & Governance</h6>
          <div class="d-grid gap-1">
            <a href="/about" data-nav="/about">About ICSE BANK</a>
            <a href="/contact" data-nav="/contact">Contact & Support</a>
            <a href="/privacy" data-nav="/privacy">Privacy Policy</a>
            <a href="/terms" data-nav="/terms">Terms & Conditions</a>
            <a href="/admin" data-nav="/admin">Administrator Syllabus Console</a>
          </div>
        </div>
      </div>
      <hr class="border-secondary my-4"/>
      <div class="text-center opacity-75">© 2027 ICSE BANK Educational Platform · Original Content Aligned with CISCE Class 10 (2027) Syllabus</div>
    </div>
  `;
};

window.routeApp = async function () {
  const path = window.location.pathname;
  const root = document.getElementById('app');
  ExamAnalyticsPages.clearExamTimer();
  root.innerHTML = `<div class="container py-5 text-center text-muted"><div class="spinner-border text-success mb-2"></div><div>Loading ICSE BANK 2027...</div></div>`;

  try {
    if (path === '/' || path === '/index.html') return await PublicPages.renderHome(root);
    if (path === '/about') return PublicPages.renderAbout(root);
    if (path === '/register') return PublicPages.renderRegister(root);
    if (path === '/login') return PublicPages.renderLogin(root);
    if (path === '/verify-email') return PublicPages.renderVerifyEmail(root);
    if (path === '/contact') return PublicPages.renderContact(root);
    if (path === '/privacy') return PublicPages.renderPrivacy(root);
    if (path === '/terms') return PublicPages.renderTerms(root);

    if (path === '/dashboard') return await LearningPages.renderDashboard(root);
    if (path.startsWith('/subjects/')) return await LearningPages.renderSubjectPage(root, path.replace('/subjects/', ''));
    if (path === '/chapters') return await LearningPages.renderChaptersDirectory(root);
    if (path === '/notes') return await LearningPages.renderNotesReader(root, new URLSearchParams(window.location.search).get('chapter') || 'phy-force-work-energy');
    if (path.startsWith('/notes/')) return await LearningPages.renderNotesReader(root, path.replace('/notes/', ''));
    if (path === '/practice') return await LearningPages.renderPractice(root);

    if (path === '/exam') return await ExamAnalyticsPages.renderExamPage(root);
    if (path === '/results') return await ExamAnalyticsPages.renderExamResult(root, null);
    if (path.startsWith('/results/')) return await ExamAnalyticsPages.renderExamResult(root, path.replace('/results/', ''));
    if (path === '/marksheet') return await ExamAnalyticsPages.renderMarksheet(root, null);
    if (path.startsWith('/marksheet/')) return await ExamAnalyticsPages.renderMarksheet(root, path.replace('/marksheet/', ''));
    if (path === '/planner') return await ExamAnalyticsPages.renderStudyPlanner(root);
    if (path === '/timetable') return await ExamAnalyticsPages.renderTimetable(root);
    if (path === '/analytics') return await ExamAnalyticsPages.renderAnalytics(root);
    if (path === '/leaderboard') return await ExamAnalyticsPages.renderLeaderboard(root);
    if (path === '/profile') return await ExamAnalyticsPages.renderProfile(root);
    if (path === '/admin') return await ExamAnalyticsPages.renderAdmin(root);

    root.innerHTML = `<div class="container py-5"><div class="card-academic p-5 text-center"><h2>Page Not Found</h2><a href="/" data-nav="/" class="btn btn-navy mt-3">Return Home</a></div></div>`;
  } catch (err) {
    root.innerHTML = `<div class="container py-5"><div class="alert alert-danger"><strong>Unable to load view:</strong> ${ICSE.esc(err.message)}</div></div>`;
  }
};

document.addEventListener('click', (ev) => {
  const link = ev.target.closest('[data-nav]');
  if (!link) return;
  if (ev.metaKey || ev.ctrlKey || ev.shiftKey) return;
  ev.preventDefault();
  ICSE.navigate(link.getAttribute('data-nav'));
});

window.addEventListener('popstate', () => window.routeApp());

window.addEventListener('DOMContentLoaded', () => {
  window.renderShell();
  window.routeApp();
});
