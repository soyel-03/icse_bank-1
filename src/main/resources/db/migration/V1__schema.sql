-- ============================================================
-- ICSE BANK 2027 - V1 Relational Schema (MySQL 8 & H2 MySQL-mode compatible)
-- ============================================================

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    display_name VARCHAR(80) NOT NULL,
    email VARCHAR(160) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'STUDENT',
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,
    verification_token VARCHAR(120),
    verification_otp VARCHAR(12),
    verification_expires_at TIMESTAMP NULL,
    school_name VARCHAR(160),
    target_board_percentage INT NOT NULL DEFAULT 95,
    gmail_notifications_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    leaderboard_opt_in BOOLEAN NOT NULL DEFAULT TRUE,
    pseudonymous_leaderboard BOOLEAN NOT NULL DEFAULT FALSE,
    streak_days INT NOT NULL DEFAULT 1,
    last_active_date DATE NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_users_email UNIQUE (email)
);

CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_users_verification_token ON users(verification_token);

CREATE TABLE subjects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL,
    name VARCHAR(80) NOT NULL,
    slug VARCHAR(60) NOT NULL,
    paper_code VARCHAR(40) NOT NULL,
    textbook_reference VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    external_marks INT NOT NULL DEFAULT 80,
    internal_marks INT NOT NULL DEFAULT 20,
    exam_duration_minutes INT NOT NULL DEFAULT 120,
    display_order INT NOT NULL DEFAULT 1,
    CONSTRAINT uk_subjects_code UNIQUE (code),
    CONSTRAINT uk_subjects_slug UNIQUE (slug)
);

CREATE TABLE chapters (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    subject_id BIGINT NOT NULL,
    chapter_number INT NOT NULL,
    title VARCHAR(180) NOT NULL,
    slug VARCHAR(120) NOT NULL,
    unit_name VARCHAR(140) NOT NULL,
    textbook_chapter_ref VARCHAR(160) NOT NULL,
    syllabus_status VARCHAR(40) NOT NULL DEFAULT 'VERIFIED_2027',
    completeness_status VARCHAR(40) NOT NULL DEFAULT 'COMPLETE',
    excluded_topics_note TEXT,
    estimated_reading_minutes INT NOT NULL DEFAULT 45,
    estimated_practice_minutes INT NOT NULL DEFAULT 60,
    weightage_marks INT NOT NULL DEFAULT 10,
    has_theory BOOLEAN NOT NULL DEFAULT TRUE,
    has_diagrams BOOLEAN NOT NULL DEFAULT TRUE,
    has_formulae BOOLEAN NOT NULL DEFAULT TRUE,
    has_solved_examples BOOLEAN NOT NULL DEFAULT TRUE,
    has_practice_questions BOOLEAN NOT NULL DEFAULT TRUE,
    has_exam_questions BOOLEAN NOT NULL DEFAULT TRUE,
    has_revision BOOLEAN NOT NULL DEFAULT TRUE,
    academic_reviewed BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_chapters_subject FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE,
    CONSTRAINT uk_chapters_slug UNIQUE (slug)
);

CREATE INDEX idx_chapters_subject ON chapters(subject_id);
CREATE INDEX idx_chapters_status ON chapters(syllabus_status, completeness_status);

CREATE TABLE syllabus_units_topics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chapter_id BIGINT NOT NULL,
    unit_title VARCHAR(160) NOT NULL,
    topic_title VARCHAR(200) NOT NULL,
    subtopic_title VARCHAR(250) NOT NULL,
    learning_objective TEXT NOT NULL,
    resource_mapped BOOLEAN NOT NULL DEFAULT TRUE,
    has_diagram BOOLEAN NOT NULL DEFAULT TRUE,
    has_example BOOLEAN NOT NULL DEFAULT TRUE,
    has_question BOOLEAN NOT NULL DEFAULT TRUE,
    verification_status VARCHAR(40) NOT NULL DEFAULT 'VERIFIED_2027',
    display_order INT NOT NULL DEFAULT 1,
    CONSTRAINT fk_topics_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE
);

CREATE INDEX idx_topics_chapter ON syllabus_units_topics(chapter_id);
CREATE INDEX idx_topics_verification ON syllabus_units_topics(verification_status);

CREATE TABLE chapter_notes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chapter_id BIGINT NOT NULL,
    sec1_overview_json LONGTEXT NOT NULL,
    sec2_theory_html LONGTEXT NOT NULL,
    sec3_visuals_json LONGTEXT NOT NULL,
    sec4_formulae_json LONGTEXT NOT NULL,
    sec5_solved_examples_json LONGTEXT NOT NULL,
    sec6_exam_prep_json LONGTEXT NOT NULL,
    sec7_practice_summary TEXT NOT NULL,
    sec8_answer_key_notes TEXT NOT NULL,
    sec9_revision_json LONGTEXT NOT NULL,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_notes_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE,
    CONSTRAINT uk_notes_chapter UNIQUE (chapter_id)
);

CREATE TABLE questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chapter_id BIGINT NOT NULL,
    topic_id BIGINT NULL,
    question_type VARCHAR(30) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    usage_mode VARCHAR(20) NOT NULL DEFAULT 'BOTH',
    prompt_text TEXT NOT NULL,
    diagram_svg LONGTEXT,
    options_json TEXT,
    correct_answer VARCHAR(500) NOT NULL,
    acceptable_keywords_json TEXT,
    numeric_answer DOUBLE NULL,
    numeric_tolerance DOUBLE NULL,
    answer_unit VARCHAR(40),
    solution_steps_json LONGTEXT NOT NULL,
    marking_points_json TEXT,
    marks INT NOT NULL DEFAULT 1,
    verified_2027 BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_questions_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE,
    CONSTRAINT fk_questions_topic FOREIGN KEY (topic_id) REFERENCES syllabus_units_topics(id) ON DELETE SET NULL
);

CREATE INDEX idx_questions_chapter ON questions(chapter_id);
CREATE INDEX idx_questions_type_mode ON questions(question_type, usage_mode);

CREATE TABLE student_topic_progress (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    topic_id BIGINT NOT NULL,
    chapter_id BIGINT NOT NULL,
    completed BOOLEAN NOT NULL DEFAULT FALSE,
    completed_at TIMESTAMP NULL,
    CONSTRAINT fk_progress_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_progress_topic FOREIGN KEY (topic_id) REFERENCES syllabus_units_topics(id) ON DELETE CASCADE,
    CONSTRAINT fk_progress_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE,
    CONSTRAINT uk_user_topic UNIQUE (user_id, topic_id)
);

CREATE INDEX idx_progress_user_chapter ON student_topic_progress(user_id, chapter_id);

CREATE TABLE student_bookmarks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    chapter_id BIGINT NOT NULL,
    section_key VARCHAR(40) NOT NULL,
    title VARCHAR(180) NOT NULL,
    highlight_text TEXT,
    note_comment TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_bookmarks_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_bookmarks_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE
);

CREATE INDEX idx_bookmarks_user ON student_bookmarks(user_id);

CREATE TABLE exam_attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    subject_id BIGINT NULL,
    chapter_id BIGINT NULL,
    exam_title VARCHAR(180) NOT NULL,
    exam_mode VARCHAR(30) NOT NULL DEFAULT 'CHAPTER_TEST',
    total_marks DOUBLE NOT NULL,
    obtained_marks DOUBLE NOT NULL DEFAULT 0,
    percentage DOUBLE NOT NULL DEFAULT 0,
    grade VARCHAR(10),
    duration_seconds_taken INT NOT NULL DEFAULT 0,
    time_limit_seconds INT NOT NULL DEFAULT 1800,
    status VARCHAR(25) NOT NULL DEFAULT 'IN_PROGRESS',
    weak_topics_json TEXT,
    recommendations_json TEXT,
    marksheet_number VARCHAR(60) NOT NULL,
    emailed_to_student BOOLEAN NOT NULL DEFAULT FALSE,
    emailed_at TIMESTAMP NULL,
    started_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    submitted_at TIMESTAMP NULL,
    CONSTRAINT fk_attempts_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_attempts_subject FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE SET NULL,
    CONSTRAINT fk_attempts_chapter FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE SET NULL,
    CONSTRAINT uk_attempts_marksheet UNIQUE (marksheet_number)
);

CREATE INDEX idx_attempts_user_status ON exam_attempts(user_id, status);
CREATE INDEX idx_attempts_percentage ON exam_attempts(percentage);

CREATE TABLE exam_answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    attempt_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    student_answer TEXT,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    marks_awarded DOUBLE NOT NULL DEFAULT 0,
    max_marks DOUBLE NOT NULL DEFAULT 1,
    evaluation_feedback TEXT,
    CONSTRAINT fk_answers_attempt FOREIGN KEY (attempt_id) REFERENCES exam_attempts(id) ON DELETE CASCADE,
    CONSTRAINT fk_answers_question FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

CREATE INDEX idx_answers_attempt ON exam_answers(attempt_id);

CREATE TABLE study_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    target_exam_date DATE NOT NULL,
    daily_lecture_hours DOUBLE NOT NULL DEFAULT 3.0,
    study_days_per_week INT NOT NULL DEFAULT 6,
    physics_remaining_pct INT NOT NULL DEFAULT 70,
    chemistry_remaining_pct INT NOT NULL DEFAULT 70,
    mathematics_remaining_pct INT NOT NULL DEFAULT 75,
    weekly_hours_total DOUBLE NOT NULL DEFAULT 18.0,
    subject_allocations_json TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_plans_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_plans_user ON study_plans(user_id);

CREATE TABLE timetable_slots (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    study_plan_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    day_of_week VARCHAR(15) NOT NULL,
    slot_order INT NOT NULL DEFAULT 1,
    start_time VARCHAR(12) NOT NULL,
    end_time VARCHAR(12) NOT NULL,
    subject_code VARCHAR(20) NOT NULL,
    activity_type VARCHAR(30) NOT NULL,
    title VARCHAR(180) NOT NULL,
    chapter_focus VARCHAR(180),
    completed_this_week BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_slots_plan FOREIGN KEY (study_plan_id) REFERENCES study_plans(id) ON DELETE CASCADE,
    CONSTRAINT fk_slots_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_slots_user_day ON timetable_slots(user_id, day_of_week);

CREATE TABLE email_delivery_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NULL,
    recipient_email VARCHAR(160) NOT NULL,
    email_type VARCHAR(40) NOT NULL,
    subject VARCHAR(220) NOT NULL,
    body_preview TEXT NOT NULL,
    has_pdf_attachment BOOLEAN NOT NULL DEFAULT FALSE,
    delivery_status VARCHAR(30) NOT NULL,
    error_message TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_email_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_email_user_type ON email_delivery_logs(user_id, email_type);

CREATE TABLE support_tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NULL,
    name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL,
    category VARCHAR(60) NOT NULL,
    subject VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'OPEN',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tickets_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
