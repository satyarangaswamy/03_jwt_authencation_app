INSERT IGNORE INTO roles(role_name)
VALUES
('ROLE_ADMIN'),
('ROLE_USER');

INSERT IGNORE INTO users(username,password,enabled)
VALUES
('admin','$2a$12$0.wf5AaucYIQGQKlrQJ3WOtEtFF4AO4eRautXXFHtbtPbj6Z2PuLG',true),
('user','$2a$12$0.wf5AaucYIQGQKlrQJ3WOtEtFF4AO4eRautXXFHtbtPbj6Z2PuLG',true);

INSERT IGNORE INTO user_roles VALUES (1,1);
INSERT IGNORE INTO user_roles VALUES (2,2);

-- password123