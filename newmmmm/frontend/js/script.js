// Mobile menu functionality
document.addEventListener('DOMContentLoaded', function() {
    const mobileMenuToggle = document.getElementById('mobileMenuToggle');
    const mobileMenu = document.getElementById('mobileMenu');
    const closeMenu = document.getElementById('closeMenu');
    
    if (mobileMenuToggle && mobileMenu) {
        mobileMenuToggle.addEventListener('click', function() {
            mobileMenu.classList.add('active');
        });
        
        closeMenu.addEventListener('click', function() {
            mobileMenu.classList.remove('active');
        });
        
        // Close menu when clicking outside
        document.addEventListener('click', function(event) {
            if (!mobileMenu.contains(event.target) && !mobileMenuToggle.contains(event.target)) {
                mobileMenu.classList.remove('active');
            }
        });
    }
    
    // Sidebar functionality
    const sidebar = document.getElementById('sidebar');
    const sidebarToggle = document.getElementById('sidebarToggle');
    const closeSidebarBtn = document.getElementById('closeSidebarBtn');
    
    if (sidebar && sidebarToggle) {
        sidebarToggle.addEventListener('click', function() {
            sidebar.classList.add('expanded');
        });
    }
    
    if (sidebar && closeSidebarBtn) {
        closeSidebarBtn.addEventListener('click', function() {
            sidebar.classList.remove('expanded');
        });
    }
    
    // Smooth scrolling for anchor links
    const menuLinks = document.querySelectorAll('.menu-link[href^="#"]');
    menuLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            const targetId = this.getAttribute('href');
            const targetElement = document.querySelector(targetId);
            if (targetElement) {
                targetElement.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });
    
    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    const tooltipList = tooltipTriggerList.map(function(tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // Auth utils
    const auth = {
        isRegistered: function() {
            return localStorage.getItem('registered') === 'true';
        },
        isLoggedIn: function() {
            return localStorage.getItem('loggedIn') === 'true';
        },
        requireAuthFor: function(targetUrl) {
            const redirect = encodeURIComponent(targetUrl);
            // If user is not logged in, always send to login first. The login page offers a link to signup if needed.
            if (!this.isLoggedIn()) {
                window.location.href = `pages/login.html?redirect=${redirect}`;
                return false;
            }
            // If logged in but not registered flag for some reason, allow access (or you could force signup flow)
            return true;
        }
    };

    // Intercept Book Slot links on home to enforce auth
    const bookSlotLinks = [
        document.getElementById('bookSlotMobileLink'),
        document.getElementById('bookSlotSidebarLink')
    ].filter(Boolean);

    bookSlotLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            const targetUrl = this.getAttribute('href');
            const allowed = auth.requireAuthFor(targetUrl);
            if (!allowed) {
                e.preventDefault();
            }
        });
    });

// Header auth area: show profile icon and name when logged in
document.addEventListener('DOMContentLoaded', function() {
    try {
        const loginBtn = document.getElementById('loginBtn');
        const signupBtn = document.getElementById('signupBtn');
        const headerProfileWrap = document.getElementById('headerProfileWrap');
        const headerProfile = document.getElementById('headerProfile');
        const headerProfileName = document.getElementById('headerProfileName');
        const headerProfileImg = document.getElementById('headerProfileImg');

        function refreshHeaderAuth() {
            const isLoggedIn = localStorage.getItem('loggedIn') === 'true';
            if (isLoggedIn) {
                // hide login/signup
                if (loginBtn) loginBtn.style.display = 'none';
                if (signupBtn) signupBtn.style.display = 'none';

                // show profile wrapper and populate values
                const stored = JSON.parse(localStorage.getItem('user') || '{}');
                const name = stored.fullName || stored.name || stored.username || stored.email || 'User';
                const img = stored.profileImage || 'images/logo.jpeg';
                if (headerProfileName) headerProfileName.textContent = name;
                if (headerProfileImg) headerProfileImg.src = img;
                if (headerProfileWrap) headerProfileWrap.style.display = 'inline-block';

                // Also update fallback top-right profile if present
                const fb = document.getElementById('headerProfileFallback');
                const fbImg = document.getElementById('headerProfileFallbackImg');
                const fbName = document.getElementById('headerProfileFallbackName');
                if (fb) fb.style.display = 'block';
                if (fbImg) fbImg.src = img;
                if (fbName) { fbName.textContent = name; fbName.style.display = 'inline-block'; }

            } else {
                // show login/signup
                if (loginBtn) loginBtn.style.display = '';
                if (signupBtn) signupBtn.style.display = '';
                if (headerProfileWrap) headerProfileWrap.style.display = 'none';
            }
        }

        // Run once at load
        refreshHeaderAuth();

        // Also listen for storage changes (other tabs) and a custom event
        window.addEventListener('storage', function() { refreshHeaderAuth(); });
        window.addEventListener('authChanged', function() { refreshHeaderAuth(); });
    } catch (e) {
        console.warn('Header auth wiring failed', e);
    }
});

        // Wire header dropdown buttons (View/Edit/Logout)
        document.addEventListener('DOMContentLoaded', function() {
            try {
                const headerView = document.getElementById('headerView');
                const headerEdit = document.getElementById('headerEdit');
                const headerLogout = document.getElementById('headerLogout');
                const headerProfileWrap = document.getElementById('headerProfileWrap');

                if (headerView) headerView.addEventListener('click', function(e) {
                    e.preventDefault();
                    window.location.href = 'pages/profile.html';
                });

                if (headerEdit) headerEdit.addEventListener('click', function(e) {
                    e.preventDefault();
                    window.location.href = 'pages/edit-profile.html';
                });

                if (headerLogout) headerLogout.addEventListener('click', function(e) {
                    e.preventDefault();
                    // Clear auth and notify
                    localStorage.removeItem('token');
                    localStorage.setItem('loggedIn','false');
                    // Dispatch event to update header
                    window.dispatchEvent(new Event('authChanged'));
                    // Redirect to login
                    window.location.href = 'pages/login.html';
                });

                // If profile wrapper is present, show it only when logged in
                        const headerProfileWrapEl = document.getElementById('headerProfileWrap');
                        if (headerProfileWrapEl) {
                            const isLoggedIn = localStorage.getItem('loggedIn') === 'true';
                            headerProfileWrapEl.style.display = isLoggedIn ? 'inline-block' : 'none';
                            // toggle on click for small devices
                            const headerProfileEl = document.getElementById('headerProfile');
                            headerProfileEl && headerProfileEl.addEventListener('click', function(e) {
                                e.stopPropagation();
                                headerProfileWrapEl.classList.toggle('open');
                            });
                            // close when clicking outside
                            document.addEventListener('click', function(ev) {
                                if (!headerProfileWrapEl.contains(ev.target)) {
                                    headerProfileWrapEl.classList.remove('open');
                                }
                            });
                        }
            } catch (e) {
                // ignore
            }
        });

        // Booking notification helper: opens mail client prefilled, and optionally shows a simulated SMS toast
        function notifyBooking(booking) {
            // booking: { id, service, date, time, centre, userEmail, userPhone }
            try {
                const subject = encodeURIComponent(`Booking Confirmation - ${booking.service} (${booking.id})`);
                const body = encodeURIComponent(`Dear user,\n\nYour booking is confirmed.\n\nDetails:\nBooking ID: ${booking.id}\nService: ${booking.service}\nCentre: ${booking.centre}\nDate: ${booking.date}\nTime: ${booking.time}\n\nPlease carry the required documents.\n\nRegards,\nAkshaya`);
                if (booking.userEmail) {
                    // open mail client
                    window.location.href = `mailto:${booking.userEmail}?subject=${subject}&body=${body}`;
                }
                // For SMS we cannot send directly; we can open sms: link on supported devices
                if (booking.userPhone) {
                    // open sms client (mobile devices)
                    const smsBody = encodeURIComponent(`Booking ${booking.id} confirmed: ${booking.service} on ${booking.date} at ${booking.time} (${booking.centre})`);
                    // This will only work on devices that handle sms: links
                    const smsLink = `sms:${booking.userPhone}?body=${smsBody}`;
                    // open in a new small window to not disrupt
                    const win = window.open(smsLink, '_blank');
                    if (win) setTimeout(() => win.close(), 1500);
                }
            } catch (e) {
                console.warn('notifyBooking failed', e);
            }
        }
});

// API Configuration
// FIX APPLIED HERE: Changed 'http://localhost:8080/api' to 'http://localhost:8080'
const API_BASE_URL = 'http://localhost:8080';

// API Helper Functions
const api = {
    async request(url, options = {}) {
        const token = localStorage.getItem('token');
        const defaultHeaders = {
            'Content-Type': 'application/json',
        };
        
        if (token) {
            defaultHeaders['Authorization'] = `Bearer ${token}`;
        }
        
        const config = {
            ...options,
            headers: {
                ...defaultHeaders,
                ...options.headers
            }
        };
        
        try {
            // This fetch call now targets http://localhost:8080 + /services 
            // resulting in: http://localhost:8080/services
            const response = await fetch(`${API_BASE_URL}${url}`, config);
            
            if (!response.ok) {
                const errorData = await response.json().catch(() => ({ message: 'Request failed' }));
                throw new Error(errorData.message || `HTTP ${response.status}`);
            }
            
            return await response.json();
        } catch (error) {
            console.error('API request failed:', error);
            throw error;
        }
    },
    
    async get(url) {
        return this.request(url, { method: 'GET' });
    },
    
    async post(url, data) {
        return this.request(url, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    },
    
    async put(url, data) {
        return this.request(url, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    },
    
    async delete(url) {
        return this.request(url, { method: 'DELETE' });
    }
};

// Services data - will be loaded from API
let servicesData = [];

// Function to load services from API
async function loadServices() {
    const servicesContainer = document.getElementById('servicesContainer');
    if (servicesContainer) {
        try {
            servicesData = await api.get('/services');
            servicesContainer.innerHTML = '';
            
            servicesData.forEach(service => {
                const documents = JSON.parse(service.documentsRequired || '[]');
                const serviceCard = `
                    <div class="col-md-6 col-lg-4 mb-4">
                        <div class="card service-card h-100" onclick="selectService(${service.id})">
                            <div class="card-body">
                                <h5 class="card-title">${service.name}</h5>
                                <p class="card-text">${service.description}</p>
                                <small class="text-muted">Duration: ${service.durationMinutes} minutes</small>
                                <div class="mt-2">
                                    <strong>Required Documents:</strong>
                                    <ul class="small">
                                        ${documents.map(doc => `<li>${doc}</li>`).join('')}
                                    </ul>
                                </div>
                            </div>
                        </div>
                    </div>
                `;
                servicesContainer.innerHTML += serviceCard;
            });
        } catch (error) {
            console.error('Failed to load services:', error);
            servicesContainer.innerHTML = '<div class="col-12"><div class="alert alert-danger">Failed to load services. Please try again later.</div></div>';
        }
    }
}

// Toast helper
(function() {
    // Create container
    document.addEventListener('DOMContentLoaded', function() {
        if (!document.getElementById('toastContainerCustom')) {
            const container = document.createElement('div');
            container.id = 'toastContainerCustom';
            container.className = 'toast-container-custom';
            document.body.appendChild(container);
        }
    });

    window.showToast = function(message, type = 'info', timeout = 4500) {
        try {
            const container = document.getElementById('toastContainerCustom');
            if (!container) return console.warn('Toast container missing');
            const el = document.createElement('div');
            el.className = `toast-custom toast-${type}`;
            el.textContent = message;
            container.appendChild(el);
            setTimeout(() => {
                el.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
                el.style.opacity = '0';
                el.style.transform = 'translateY(10px)';
                setTimeout(() => el.remove(), 450);
            }, timeout);
        } catch (e) {
            console.warn('showToast failed', e);
        }
    };
})();

// Function to select service
function selectService(serviceId) {
    // Store selected service in sessionStorage
    sessionStorage.setItem('selectedService', serviceId);
    // Redirect to slot booking page
    window.location.href = 'slot-booking.html';
}

// Function to generate time slots
function generateTimeSlots() {
    const timeSlots = [];
    for (let hour = 9; hour <= 17; hour++) {
        for (let minute = 0; minute < 60; minute += 30) {
            const timeString = `${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}`;
            timeSlots.push({
                time: timeString,
                available: Math.random() > 0.3 // Mock availability
            });
        }
    }
    return timeSlots;
}

// Initialize pages
document.addEventListener('DOMContentLoaded', function() {
    // Load services on book-slot page
    if (document.getElementById('servicesContainer')) {
        loadServices();
    }
    
    // Generate time slots on slot booking page
    if (document.getElementById('timeSlotsContainer')) {
        const timeSlots = generateTimeSlots();
        const container = document.getElementById('timeSlotsContainer');
        
        timeSlots.forEach(slot => {
            const slotElement = document.createElement('div');
            slotElement.className = `col-3 mb-2 ${slot.available ? 'slot-available' : 'slot-unavailable'}`;
            slotElement.innerHTML = `
                <button class="btn btn-sm w-100 ${slot.available ? 'btn-outline-primary' : 'btn-outline-secondary'}" 
                        ${!slot.available ? 'disabled' : ''}>
                    ${slot.time}
                </button>
            `;
            container.appendChild(slotElement);
        });
    }
});