/* ==========================================================================
   ALEX MORGAN - MAIN JAVASCRIPT CONTROLLER
   Theme Switcher, Typewriter, Scrollspy, AJAX Contact Form, Toast Feedback
   ========================================================================== */

document.addEventListener('DOMContentLoaded', () => {
    initTheme();
    initNavbar();
    initTypewriter();
    initCounters();
    initContactForm();
    initScrollReveal();
    initClipboard();
});

/* ---------------------------------------------------------
   1. Theme Management (Dark / Light Mode)
--------------------------------------------------------- */
function initTheme() {
    const themeBtn = document.getElementById('themeToggleBtn');
    if (!themeBtn) return;

    const savedTheme = localStorage.getItem('portfolio-theme') || 'dark';
    document.documentElement.setAttribute('data-theme', savedTheme);
    updateThemeIcon(savedTheme);

    themeBtn.addEventListener('click', () => {
        const currentTheme = document.documentElement.getAttribute('data-theme');
        const newTheme = currentTheme === 'dark' ? 'light' : 'dark';
        document.documentElement.setAttribute('data-theme', newTheme);
        localStorage.setItem('portfolio-theme', newTheme);
        updateThemeIcon(newTheme);
    });

    function updateThemeIcon(theme) {
        const icon = themeBtn.querySelector('i');
        if (!icon) return;
        if (theme === 'light') {
            icon.className = 'fa-solid fa-moon';
            themeBtn.setAttribute('title', 'Switch to Dark Mode');
        } else {
            icon.className = 'fa-solid fa-sun';
            themeBtn.setAttribute('title', 'Switch to Light Mode');
        }
    }
}

/* ---------------------------------------------------------
   2. Navbar & Mobile Menu & ScrollSpy
--------------------------------------------------------- */
function initNavbar() {
    const navbar = document.querySelector('.navbar');
    const mobileToggle = document.getElementById('mobileToggle');
    const navMenu = document.querySelector('.nav-menu');
    const navLinks = document.querySelectorAll('.nav-link');
    const sections = document.querySelectorAll('section[id]');

    // Scroll effect
    window.addEventListener('scroll', () => {
        if (window.scrollY > 40) {
            navbar.classList.add('scrolled');
        } else {
            navbar.classList.remove('scrolled');
        }

        // ScrollSpy Active Link
        let currentSection = '';
        sections.forEach(section => {
            const sectionTop = section.offsetTop - 120;
            const sectionHeight = section.offsetHeight;
            if (window.scrollY >= sectionTop && window.scrollY < sectionTop + sectionHeight) {
                currentSection = section.getAttribute('id');
            }
        });

        navLinks.forEach(link => {
            link.classList.remove('active');
            if (link.getAttribute('href') === `#${currentSection}`) {
                link.classList.add('active');
            }
        });
    });

    // Mobile menu toggle
    if (mobileToggle && navMenu) {
        mobileToggle.addEventListener('click', () => {
            navMenu.classList.toggle('active');
            const icon = mobileToggle.querySelector('i');
            if (navMenu.classList.contains('active')) {
                icon.className = 'fa-solid fa-xmark';
            } else {
                icon.className = 'fa-solid fa-bars';
            }
        });

        // Close mobile menu on link click
        navLinks.forEach(link => {
            link.addEventListener('click', () => {
                navMenu.classList.remove('active');
                mobileToggle.querySelector('i').className = 'fa-solid fa-bars';
            });
        });
    }
}

/* ---------------------------------------------------------
   3. Typewriter Animation for Hero Section
--------------------------------------------------------- */
function initTypewriter() {
    const element = document.getElementById('typewriterText');
    if (!element) return;

    const titles = [
        'Java Full-Stack Developer',
        'Software Developer',
        'Spring Boot & REST API Specialist',
        'Computer Science Engineer'
    ];

    let titleIndex = 0;
    let charIndex = 0;
    let isDeleting = false;
    let typingSpeed = 90;

    function type() {
        const currentTitle = titles[titleIndex];

        if (isDeleting) {
            element.textContent = currentTitle.substring(0, charIndex - 1);
            charIndex--;
            typingSpeed = 40;
        } else {
            element.textContent = currentTitle.substring(0, charIndex + 1);
            charIndex++;
            typingSpeed = 80;
        }

        if (!isDeleting && charIndex === currentTitle.length) {
            typingSpeed = 2200; // Pause at end of word
            isDeleting = true;
        } else if (isDeleting && charIndex === 0) {
            isDeleting = false;
            titleIndex = (titleIndex + 1) % titles.length;
            typingSpeed = 400; // Pause before typing next
        }

        setTimeout(type, typingSpeed);
    }

    setTimeout(type, 800);
}

/* ---------------------------------------------------------
   4. Stat Counters Smooth Animation
--------------------------------------------------------- */
function initCounters() {
    const counters = document.querySelectorAll('.stat-number');
    let animated = false;

    function runCounters() {
        counters.forEach(counter => {
            const rawTarget = counter.getAttribute('data-target') || counter.innerText;
            const targetNum = parseFloat(rawTarget.replace(/[^0-9.]/g, ''));
            const suffix = rawTarget.replace(/[0-9.]/g, '');
            let count = 0;
            const step = targetNum / 45;

            function updateCount() {
                count += step;
                if (count < targetNum) {
                    counter.innerText = (Number.isInteger(targetNum) ? Math.floor(count) : count.toFixed(1)) + suffix;
                    requestAnimationFrame(updateCount);
                } else {
                    counter.innerText = rawTarget;
                }
            }

            updateCount();
        });
    }

    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting && !animated) {
                animated = true;
                runCounters();
            }
        });
    }, { threshold: 0.3 });

    const statsSection = document.querySelector('.stats-banner-section');
    if (statsSection) observer.observe(statsSection);
}

/* ---------------------------------------------------------
   5. Interactive Contact Form with Spring Boot REST API
--------------------------------------------------------- */
function initContactForm() {
    const form = document.getElementById('portfolioContactForm');
    const submitBtn = document.getElementById('contactSubmitBtn');
    if (!form || !submitBtn) return;

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        // Clear previous error states
        document.querySelectorAll('.form-group').forEach(fg => {
            fg.classList.remove('has-error');
        });

        const name = document.getElementById('contactName').value.trim();
        const email = document.getElementById('contactEmail').value.trim();
        const subject = document.getElementById('contactSubject').value.trim();
        const message = document.getElementById('contactMessage').value.trim();

        // Client-side quick validation
        let hasClientError = false;
        if (!name) { setFieldError('contactName', 'Please enter your name'); hasClientError = true; }
        if (!email || !email.includes('@')) { setFieldError('contactEmail', 'Please enter a valid email'); hasClientError = true; }
        if (!subject) { setFieldError('contactSubject', 'Please enter a subject'); hasClientError = true; }
        if (!message || message.length < 10) { setFieldError('contactMessage', 'Message must be at least 10 characters'); hasClientError = true; }

        if (hasClientError) return;

        // Button loading state
        const originalBtnHtml = submitBtn.innerHTML;
        submitBtn.disabled = true;
        submitBtn.innerHTML = `<span class="spinner"></span> Transmitting...`;

        try {
            const response = await fetch('/api/contact', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ name, email, subject, message })
            });

            const data = await response.json();

            if (response.ok && data.success) {
                showToast('Success!', data.message, 'success');
                form.reset();
            } else if (data.errors) {
                for (const [field, errMsg] of Object.entries(data.errors)) {
                    setFieldError(`contact${field.charAt(0).toUpperCase() + field.slice(1)}`, errMsg);
                }
                showToast('Validation Failed', data.message || 'Please fix the fields above', 'error');
            } else {
                showToast('Notice', data.message || 'Could not send message. Please try again.', 'error');
            }
        } catch (err) {
            showToast('Network Error', 'Could not connect to the server. Please try again.', 'error');
        } finally {
            submitBtn.disabled = false;
            submitBtn.innerHTML = originalBtnHtml;
        }
    });

    function setFieldError(inputId, message) {
        const inputEl = document.getElementById(inputId);
        if (!inputEl) return;
        const formGroup = inputEl.closest('.form-group');
        if (formGroup) {
            formGroup.classList.add('has-error');
            const errorMsgEl = formGroup.querySelector('.form-error-msg');
            if (errorMsgEl) errorMsgEl.textContent = message;
        }
    }
}

/* ---------------------------------------------------------
   6. Toast Notifications
--------------------------------------------------------- */
function showToast(title, message, type = 'success') {
    let container = document.querySelector('.toast-container');
    if (!container) {
        container = document.createElement('div');
        container.className = 'toast-container';
        document.body.appendChild(container);
    }

    const toast = document.createElement('div');
    toast.className = 'toast';

    const iconClass = type === 'success' ? 'fa-solid fa-circle-check' : 'fa-solid fa-triangle-exclamation';
    const iconColor = type === 'success' ? '#10b981' : '#ef4444';

    toast.innerHTML = `
        <i class="${iconClass} toast-icon" style="color: ${iconColor};"></i>
        <div class="toast-body">
            <h4>${title}</h4>
            <p>${message}</p>
        </div>
    `;

    container.appendChild(toast);

    setTimeout(() => {
        toast.classList.add('show');
    }, 100);

    setTimeout(() => {
        toast.classList.remove('show');
        setTimeout(() => toast.remove(), 400);
    }, 4500);
}

/* ---------------------------------------------------------
   7. Reveal on Scroll
--------------------------------------------------------- */
function initScrollReveal() {
    const revealElements = document.querySelectorAll('.reveal-on-scroll');
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('revealed');
            }
        });
    }, { threshold: 0.15 });

    revealElements.forEach(el => observer.observe(el));
}

/* ---------------------------------------------------------
   8. Copy to Clipboard Utility
--------------------------------------------------------- */
function initClipboard() {
    document.querySelectorAll('.copy-trigger').forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            const textToCopy = btn.getAttribute('data-copy');
            if (!textToCopy) return;

            navigator.clipboard.writeText(textToCopy).then(() => {
                showToast('Copied to Clipboard', `"${textToCopy}" copied!`, 'success');
            }).catch(() => {
                showToast('Copy Failed', 'Unable to copy text to clipboard.', 'error');
            });
        });
    });
}
