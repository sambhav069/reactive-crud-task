-- Insert sample users
INSERT INTO users (username, email, password) VALUES
                                                  ('sambhav', 'sambhav@example.com', 'pass123'),
                                                  ('alice', 'alice@example.com', 'alicepass'),
                                                  ('bob', 'bob@example.com', 'bobpass');

-- Insert sample tasks (linked to users by user_id)
INSERT INTO tasks (title, description, status, user_id) VALUES
                                                            ('Buy groceries', 'Purchase milk, bread, and eggs', 'PENDING', 1),
                                                            ('Finish project report', 'Complete the final draft of the project report', 'IN_PROGRESS', 2),
                                                            ('Workout', 'Go to the gym for strength training', 'DONE', 1),
                                                            ('Book tickets', 'Reserve train tickets for next week', 'PENDING', 3),
                                                            ('Call client', 'Discuss requirements and next steps', 'IN_PROGRESS', 2);