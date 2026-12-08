INSERT INTO rooms (name, capacity)
VALUES ('Library Study Room A', 4),
       ('Engineering Lab B', 12)
ON CONFLICT (name) DO NOTHING;