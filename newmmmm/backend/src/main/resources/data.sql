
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



