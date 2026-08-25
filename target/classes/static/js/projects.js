/* ==========================================================================
   PROJECTS SHOWCASE & DETAIL MODAL CONTROLLER
   ========================================================================== */

document.addEventListener('DOMContentLoaded', () => {
    const filterButtons = document.querySelectorAll('.filter-btn');
    const projectCards = document.querySelectorAll('.project-card');
    const searchInput = document.getElementById('projectSearch');
    const modalBackdrop = document.getElementById('projectModal');
    const modalBody = document.getElementById('modalProjectDetails');
    const modalCloseBtn = document.getElementById('modalCloseBtn');

    let currentCategory = 'All';
    let searchQuery = '';

    // Filter Buttons Click Handler
    filterButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            filterButtons.forEach(b => b.classList.remove('active'));
            btn.classList.add('active');
            currentCategory = btn.getAttribute('data-category');
            filterProjects();
        });
    });

    // Search Input Handler
    if (searchInput) {
        searchInput.addEventListener('input', (e) => {
            searchQuery = e.target.value.toLowerCase().trim();
            filterProjects();
        });
    }

    function filterProjects() {
        projectCards.forEach(card => {
            const cardCategory = card.getAttribute('data-category');
            const cardTitle = card.querySelector('.project-title')?.textContent.toLowerCase() || '';
            const cardDesc = card.querySelector('.project-desc')?.textContent.toLowerCase() || '';
            const cardTags = Array.from(card.querySelectorAll('.tech-tag')).map(t => t.textContent.toLowerCase()).join(' ');

            const matchesCategory = (currentCategory === 'All' || cardCategory === currentCategory);
            const matchesSearch = (!searchQuery || 
                cardTitle.includes(searchQuery) || 
                cardDesc.includes(searchQuery) || 
                cardTags.includes(searchQuery) || 
                cardCategory.toLowerCase().includes(searchQuery)
            );

            if (matchesCategory && matchesSearch) {
                card.style.display = 'flex';
                setTimeout(() => {
                    card.style.opacity = '1';
                    card.style.transform = 'scale(1)';
                }, 50);
            } else {
                card.style.opacity = '0';
                card.style.transform = 'scale(0.95)';
                setTimeout(() => {
                    card.style.display = 'none';
                }, 200);
            }
        });
    }

    // Project Details Modal Handler
    document.querySelectorAll('.project-detail-btn').forEach(btn => {
        btn.addEventListener('click', async (e) => {
            e.preventDefault();
            const projectId = btn.getAttribute('data-id');
            await openProjectModal(projectId);
        });
    });

    async function openProjectModal(projectId) {
        if (!modalBackdrop || !modalBody) return;

        modalBody.innerHTML = `
            <div style="text-align:center; padding: 40px;">
                <span class="spinner"></span>
                <p style="margin-top: 16px; color: var(--text-secondary);">Loading project architectural blueprints...</p>
            </div>
        `;
        modalBackdrop.classList.add('active');
        document.body.style.overflow = 'hidden';

        try {
            const response = await fetch(`/api/projects/${projectId}`);
            if (!response.ok) throw new Error('Project not found');
            const project = await response.json();

            renderModalContent(project);
        } catch (err) {
            modalBody.innerHTML = `
                <div style="text-align:center; padding: 30px;">
                    <i class="fa-solid fa-triangle-exclamation" style="font-size: 2.5rem; color: #ef4444; margin-bottom: 16px;"></i>
                    <h3>Unable to load project details</h3>
                    <p style="color: var(--text-secondary); margin-top: 8px;">Please check connection or try again.</p>
                </div>
            `;
        }
    }

    function renderModalContent(p) {
        const featuresHtml = (p.keyFeatures || []).map(f => `
            <li style="margin-bottom: 8px; color: var(--text-secondary); display: flex; gap: 8px;">
                <i class="fa-solid fa-check" style="color: var(--accent); margin-top: 4px;"></i>
                <span>${f}</span>
            </li>
        `).join('');

        const tagsHtml = (p.techStack || []).map(t => `
            <span class="tech-tag">${t}</span>
        `).join('');

        modalBody.innerHTML = `
            <div style="margin-bottom: 24px;">
                <div style="display: flex; align-items: center; gap: 10px; margin-bottom: 8px;">
                    <span class="section-badge" style="margin-bottom: 0;">${p.category}</span>
                    ${p.featured ? '<span class="project-featured-badge"><i class="fa-solid fa-star"></i> Featured</span>' : ''}
                </div>
                <h2 style="font-size: 2rem; margin-bottom: 6px;">${p.title}</h2>
                <p style="color: var(--secondary); font-weight: 500; font-size: 1.05rem;">${p.subtitle}</p>
            </div>

            <div style="margin-bottom: 24px;">
                <h4 style="font-size: 1.1rem; margin-bottom: 8px; color: var(--text-primary);">Architecture & Overview</h4>
                <p style="color: var(--text-secondary); line-height: 1.7; font-size: 0.95rem;">${p.description}</p>
                <div style="margin-top: 12px; padding: 14px; background: rgba(99, 102, 241, 0.08); border-left: 3px solid var(--primary); border-radius: 4px;">
                    <p style="font-size: 0.9rem; color: var(--text-primary);"><strong style="color: var(--primary);">System Design:</strong> ${p.architectureDetails}</p>
                </div>
            </div>

            <div style="margin-bottom: 24px;">
                <h4 style="font-size: 1.1rem; margin-bottom: 12px; color: var(--text-primary);">Key Architectural Highlights</h4>
                <ul style="list-style: none;">
                    ${featuresHtml}
                </ul>
            </div>

            <div style="margin-bottom: 24px;">
                <h4 style="font-size: 1.1rem; margin-bottom: 10px; color: var(--text-primary);">Performance Benchmarks & Metrics</h4>
                <div class="project-metrics-pill" style="font-size: 0.9rem; padding: 10px 16px;">
                    <i class="fa-solid fa-gauge-high"></i>
                    <span>${p.metrics}</span>
                </div>
            </div>

            <div style="margin-bottom: 30px;">
                <h4 style="font-size: 1.1rem; margin-bottom: 10px; color: var(--text-primary);">Technologies & Frameworks</h4>
                <div class="project-tech-tags">
                    ${tagsHtml}
                </div>
            </div>

            <div style="display: flex; gap: 14px; flex-wrap: wrap;">
                ${p.liveDemoUrl ? `<a href="${p.liveDemoUrl}" target="_blank" class="btn btn-primary"><i class="fa-solid fa-arrow-up-right-from-square"></i> Live Application</a>` : ''}
                ${p.githubUrl ? `<a href="${p.githubUrl}" target="_blank" class="btn btn-outline"><i class="fa-brands fa-github"></i> View GitHub Source</a>` : ''}
            </div>
        `;
    }

    // Modal Close
    if (modalCloseBtn) {
        modalCloseBtn.addEventListener('click', closeModal);
    }

    if (modalBackdrop) {
        modalBackdrop.addEventListener('click', (e) => {
            if (e.target === modalBackdrop) closeModal();
        });
    }

    document.addEventListener('keydown', (e) => {
        if (e.key === 'Escape' && modalBackdrop && modalBackdrop.classList.contains('active')) {
            closeModal();
        }
    });

    function closeModal() {
        if (!modalBackdrop) return;
        modalBackdrop.classList.remove('active');
        document.body.style.overflow = '';
    }
});
