-- Sync PostgreSQL serial sequences after explicit ID inserts in V2
SELECT setval(pg_get_serial_sequence('subjects', 'id'), COALESCE((SELECT MAX(id) FROM subjects), 1));
SELECT setval(pg_get_serial_sequence('chapters', 'id'), COALESCE((SELECT MAX(id) FROM chapters), 1));
SELECT setval(pg_get_serial_sequence('syllabus_units_topics', 'id'), COALESCE((SELECT MAX(id) FROM syllabus_units_topics), 1));
