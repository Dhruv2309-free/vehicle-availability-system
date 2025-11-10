const apiBase = '/api';

async function fetchJSON(url, opts) {
  const res = await fetch(url, opts);
  if (!res.ok) throw new Error('Request failed: ' + res.status);
  return res.json();
}

async function loadVehicles() {
  const tbody = document.querySelector('#vehiclesTable tbody');
  tbody.innerHTML = '<tr><td colspan="7">Loading...</td></tr>';
  try {
    const vehicles = await fetchJSON(`${apiBase}/vehicles`);
    tbody.innerHTML = '';
    for (const v of vehicles) {
      let statusObj = null;
      try { statusObj = await fetchJSON(`${apiBase}/vehicles/${v.id}/status`); } catch(e) { }
      const tr = document.createElement('tr');
      tr.innerHTML = `
        <td>${v.vin}</td>
        <td>${v.make || ''}</td>
        <td>${v.model || ''}</td>
        <td>${v.year || ''}</td>
        <td>${v.price != null ? v.price : ''}</td>
        <td>${statusObj ? `<span class="badge ${statusObj.available ? 'available' : (statusObj.status === 'Maintenance' ? 'maintenance' : 'sold')}">${statusObj.status}</span>` : 'No status'}</td>
        <td>
          <button class="editBtn" data-id="${v.id}">Edit Status</button>
        </td>
      `;
      tbody.appendChild(tr);
    }
  } catch (err) {
    tbody.innerHTML = `<tr><td colspan="7">Error loading vehicles: ${err.message}</td></tr>`;
  }
}

function showStatusEditor(vehicleId, currentStatus) {
  document.getElementById('vehicleId').value = vehicleId;
  document.getElementById('statusInput').value = currentStatus?.status || '';
  document.getElementById('availableInput').value = String(currentStatus?.available ?? true);
  document.getElementById('locationInput').value = currentStatus?.location || '';
  document.getElementById('notesInput').value = currentStatus?.notes || '';
  document.getElementById('statusEditor').classList.remove('hidden');
}

async function openEditorFor(id) {
  let status = null;
  try { status = await fetchJSON(`${apiBase}/vehicles/${id}/status`); } catch(e) { }
  showStatusEditor(id, status);
}

async function saveStatus(event) {
  event.preventDefault();
  const id = document.getElementById('vehicleId').value;
  const body = {
    status: document.getElementById('statusInput').value,
    available: document.getElementById('availableInput').value === 'true',
    location: document.getElementById('locationInput').value,
    notes: document.getElementById('notesInput').value
  };
  try {
    await fetchJSON(`${apiBase}/vehicles/${id}/status`, {
      method: 'POST',
      headers: {'Content-Type':'application/json'},
      body: JSON.stringify(body)
    });
    document.getElementById('statusEditor').classList.add('hidden');
    await loadVehicles();
  } catch (err) {
    alert('Failed to save: ' + err.message);
  }
}

async function showAnalytics(){
  try {
    const data = await fetchJSON(`${apiBase}/analytics/status-count`);
    const ul = document.getElementById('analyticsList');
    ul.innerHTML = '';
    for (const row of data) {
      const li = document.createElement('li');
      li.textContent = `${row.status}: ${row.cnt}`;
      ul.appendChild(li);
    }
    document.getElementById('analytics').classList.remove('hidden');
  } catch (e) { alert('Failed to fetch analytics'); }
}

// Event wiring
document.addEventListener('click', (e) => {
  if (e.target && e.target.id === 'refreshBtn') loadVehicles();
  if (e.target && e.target.id === 'showAnalytics') showAnalytics();
  if (e.target && e.target.classList.contains('editBtn')) openEditorFor(e.target.dataset.id);
  if (e.target && e.target.id === 'cancelEdit') document.getElementById('statusEditor').classList.add('hidden');
  if (e.target && e.target.id === 'closeAnalytics') document.getElementById('analytics').classList.add('hidden');
});

document.getElementById('statusForm').addEventListener('submit', saveStatus);

// initial load
loadVehicles();
