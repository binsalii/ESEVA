-- Akshaya Portal Database Setup Script
-- Run this script in your MySQL Workbench to create the required tables

USE akshaya_portal;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    aadhaar VARCHAR(12),
    password_hash VARCHAR(255) NOT NULL,
    address TEXT,
    district VARCHAR(50),
    pincode VARCHAR(10),
    profile_picture VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create services table
CREATE TABLE IF NOT EXISTS services (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    documents_required JSON,
    duration_minutes INT DEFAULT 30,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create centres table
CREATE TABLE IF NOT EXISTS centres (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    district VARCHAR(50) NOT NULL,
    pincode VARCHAR(10),
    phone VARCHAR(15),
    email VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    booking_id VARCHAR(50) UNIQUE NOT NULL,
    user_id INT NOT NULL,
    service_id INT NOT NULL,
    centre_id INT NOT NULL,
    booking_date DATE NOT NULL,
    time_slot VARCHAR(20) NOT NULL,
    status ENUM('pending', 'confirmed', 'completed', 'cancelled') DEFAULT 'pending',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (service_id) REFERENCES services(id) ON DELETE CASCADE,
    FOREIGN KEY (centre_id) REFERENCES centres(id) ON DELETE CASCADE
);

-- Create applications table
CREATE TABLE IF NOT EXISTS applications (
    id INT PRIMARY KEY AUTO_INCREMENT,
    application_id VARCHAR(50) UNIQUE NOT NULL,
    user_id INT NOT NULL,
    service_id INT NOT NULL,
    booking_id INT,
    status ENUM('submitted', 'under_review', 'approved', 'rejected', 'completed') DEFAULT 'submitted',
    submitted_documents JSON,
    review_notes TEXT,
    approved_by INT,
    approved_at TIMESTAMP NULL,
    completed_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (service_id) REFERENCES services(id) ON DELETE CASCADE,
    FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE SET NULL
);

-- Create application_status_logs table
CREATE TABLE IF NOT EXISTS application_status_logs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (application_id) REFERENCES applications(id) ON DELETE CASCADE
);

-- Insert default services
INSERT IGNORE INTO services (name, description, documents_required, duration_minutes, is_active) VALUES

('Nativity Certificate', 'Apply for a certificate proving place of birth/residence in Kerala', '["Aadhaar Card", "Ration Card", "Birth Certificate or School Certificate (Parent\'s if minor)"]', 30, true),
('Location Certificate', 'Apply for certificate showing the location/boundaries of land', '["Aadhaar Card", "Land Tax Receipt", "Possession Certificate", "Title Deed/Pattayam"]', 40, true),
('Possession Certificate', 'Apply for certificate proving legal possession of land', '["Aadhaar Card", "Land Tax Receipt (Latest)", "Title Deed/Pattayam", "Encumbrance Certificate"]', 45, true),
('Non-Creamy Layer Certificate', 'Apply for certificate for OBC candidates for reservation purposes', '["Aadhaar Card", "Income Certificate (Parents)", "Caste Certificate", "Parent\'s Service Certificate"]', 60, true),
('Family Membership Certificate', 'Apply for certificate listing all members of a family', '["Aadhaar Card (of all members)", "Ration Card", "Death Certificate (if for legal use)", "Affidavit"]', 50, true),
('Legal Heir Certificate', 'Apply for certificate identifying the legal heirs of a deceased person', '["Aadhaar Card (Applicant)", "Death Certificate (Deceased)", "Affidavit of all legal heirs", "Ration Card"]', 75, true),
('Valuation Certificate', 'Apply for certificate stating the value of land and buildings', '["Aadhaar Card", "Land Tax Receipt", "Building Tax Receipt", "Sale Deed", "Encumbrance Certificate"]', 55, true),
('Non-Remarriage Certificate', 'Apply for a certificate stating a widow/widower has not remarried', '["Aadhaar Card", "Death Certificate (Spouse)", "Ration Card", "Affidavit"]', 30, true),

('Death Certificate', 'Apply for new death certificate', '["Aadhaar Card (Applicant)", "Hospital Death Record", "ID Proof of Applicant"]', 30, true),
('Marriage Certificate (Common)', 'Register and apply for common marriage certificate', '["Aadhaar Card (Bride & Groom)", "Witness IDs", "Marriage Invitation/Proof", "Photos"]', 60, true),

('Widow Pension Application', 'Apply for financial assistance under the Widow Pension Scheme', '["Aadhaar Card", "Ration Card", "Death Certificate (Husband)", "Income Certificate"]', 60, true),
('Old Age Pension Application', 'Apply for financial assistance under the Old Age Pension Scheme', '["Aadhaar Card", "Age Proof (e.g., Birth Cert/SSLC)", "Ration Card", "Income Certificate"]', 60, true),

('Ration Card Correction', 'Apply for changes/corrections in Ration Card details', '["Ration Card (Original)", "Aadhaar Card (All Members)", "Supporting Document for Correction"]', 40, true),
('KSEB Bill Payment', 'Pay Electricity Bill (KSEB)', '["Electricity Bill (Latest Copy)"]', 5, true),
('KWA Bill Payment', 'Pay Water Authority Bill (KWA)', '["Water Bill (Latest Copy)"]', 5, true),
('Passport Application', 'Apply for new Passport or renewal', '["Aadhaar Card", "Birth Certificate", "SSLC Certificate", "Address Proof", "Photos"]', 90, true);
-- Insert default centres
INSERT IGNORE INTO centres (name, address, district, pincode, phone, email, is_active) VALUES
('Akshaya Centre - Kollam', 'Near Chinnakada, Kollam, Kerala', 'Kollam', '691001', '0474-2555555', 'kollam@akshaya.kerala.gov.in', true),
('Akshaya Centre - Pathanamthitta', 'Collectorate Jn, Pathanamthitta, Kerala', 'Pathanamthitta', '689645', '0468-2555555', 'pathanamthitta@akshaya.kerala.gov.in', true),
('Akshaya Centre - Alappuzha', 'Near Boat Jetty, Alappuzha, Kerala', 'Alappuzha', '688001', '0477-2555555', 'alappuzha@akshaya.kerala.gov.in', true),
('Akshaya Centre - Kottayam', 'Good Shed Road, Kottayam, Kerala', 'Kottayam', '686001', '0481-2555555', 'kottayam@akshaya.kerala.gov.in', true),
('Akshaya Centre - Idukki', 'Painavu, Idukki, Kerala', 'Idukki', '685603', '0486-2555555', 'idukki@akshaya.kerala.gov.in', true),
('Akshaya Centre - Thrissur', 'Swaraj Round, Thrissur, Kerala', 'Thrissur', '680001', '0487-2555555', 'thrissur@akshaya.kerala.gov.in', true),
('Akshaya Centre - Palakkad', 'Civil Station, Palakkad, Kerala', 'Palakkad', '678001', '0491-2555555', 'palakkad@akshaya.kerala.gov.in', true),
('Akshaya Centre - Malappuram', 'Kottappadi, Malappuram, Kerala', 'Malappuram', '676505', '0483-2555555', 'malappuram@akshaya.kerala.gov.in', true),
('Akshaya Centre - Wayanad', 'Kalpetta, Wayanad, Kerala', 'Wayanad', '673121', '04936-2555555', 'wayanad@akshaya.kerala.gov.in', true),
('Akshaya Centre - Kannur', 'South Bazaar, Kannur, Kerala', 'Kannur', '670002', '0497-2555555', 'kannur@akshaya.kerala.gov.in', true),
('Akshaya Centre - Kasaragod', 'Vidyanagar, Kasaragod, Kerala', 'Kasaragod', '671123', '04994-2555555', 'kasaragod@akshaya.kerala.gov.in', true);


-- Create indexes for better performance
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_phone ON users(phone);
CREATE INDEX idx_users_user_id ON users(user_id);
CREATE INDEX idx_bookings_date_slot ON bookings(booking_date, time_slot);
CREATE INDEX idx_applications_user_id ON applications(user_id);
CREATE INDEX idx_applications_status ON applications(status);

-- Verify tables were created
SHOW TABLES;
