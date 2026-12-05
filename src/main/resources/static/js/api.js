// ICSE BANK 2027 — API Client, Auth Session & SPA Router

window.ICSE = {
  state: {
    token: localStorage.getItem('icsebank_token') || null,
    user: JSON.parse(localStorage.getItem('icsebank_user') || 'null'),
    subjects: [],
    chapters: []
  },

  setAuth(token, user) {
    this.state.token = token;
    this.state.user = user;
    if (token) localStorage.setItem('icsebank_token', token);
    else localStorage.removeItem('icsebank_token');
    if (user) localStorage.setItem('icsebank_user', JSON.stringify(user));
    else localStorage.removeItem('icsebank_user');
    window.renderShell && window.renderShell();
  },

  logout() {
    this.setAuth(null, null);
    this.toast('Signed out safely.', 'info');
    this.navigate('/');
  },

  async api(path, options = {}) {
    const headers = { ...(options.headers || {}) };
    if (this.state.token) {
      headers['Authorization'] = 'Bearer ' + this.state.token;
    }
    if (options.body && !(options.body instanceof FormData) && !headers['Content-Type']) {
      headers['Content-Type'] = 'application/json';
    }
    const res = await fetch(path, { ...options, headers });
    if (res.status === 204) return null;
    const isJson = (res.headers.get('content-type') || '').includes('application/json');
    const data = isJson ? await res.json() : await res.text();
    if (!res.ok) {
      if (res.status === 401 && this.state.token && !path.includes('/api/auth/login')) {
        this.setAuth(null, null);
      }
      const msg = (data && data.message) ? data.message : ('Request failed (' + res.status + ')');
      const err = new Error(msg);
      err.fieldErrors = data && data.fieldErrors ? data.fieldErrors : null;
      err.status = res.status;
      throw err;
    }
    return data;
  },

  async downloadPdf(path, filename) {
    const headers = {};
    if (this.state.token) headers['Authorization'] = 'Bearer ' + this.state.token;
    const res = await fetch(path, { headers });
    if (!res.ok) throw new Error('Unable to download PDF (' + res.status + ')');
    const blob = await res.blob();
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = filename;
    document.body.appendChild(a);
    a.click();
    a.remove();
    setTimeout(() => URL.revokeObjectURL(url), 2000);
  },

  navigate(path) {
    if (window.location.pathname + window.location.search === path) {
      window.routeApp();
      return;
    }
    window.history.pushState({}, '', path);
    window.scrollTo({ top: 0, behavior: 'instant' });
    window.routeApp();
  },

  esc(str) {
    if (str === null || str === undefined) return '';
    return String(str)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#39;');
  },

  toast(message, variant = 'success') {
    const container = document.getElementById('toastContainer');
    if (!container) return;
    const bg = variant === 'danger' ? 'bg-danger text-white'
             : variant === 'warning' ? 'bg-warning text-dark'
             : variant === 'info' ? 'bg-navy text-white'
             : 'bg-emerald text-white';
    const el = document.createElement('div');
    el.className = `toast align-items-center ${bg} border-0 shadow`;
    el.innerHTML = `<div class="d-flex"><div class="toast-body fw-semibold">${this.esc(message)}</div>
      <button type="button" class="btn-close ${variant === 'warning' ? '' : 'btn-close-white'} me-2 m-auto" data-bs-dismiss="toast"></button></div>`;
    container.appendChild(el);
    const toast = new bootstrap.Toast(el, { delay: 3600 });
    toast.show();
    el.addEventListener('hidden.bs.toast', () => el.remove());
  },

  openDiagramModal(title, svgHtml, caption) {
    document.getElementById('diagramZoomTitle').textContent = title || 'Diagram View';
    document.getElementById('diagramZoomBody').innerHTML = svgHtml || '';
    document.getElementById('diagramZoomCaption').textContent = caption || '';
    new bootstrap.Modal(document.getElementById('diagramZoomModal')).show();
  }
};
