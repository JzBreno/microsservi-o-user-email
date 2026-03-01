CREATE TABLE tb_email (
                          email_id VARCHAR(36) PRIMARY KEY,
                          user_id VARCHAR(36),
                          email_from VARCHAR(255),
                          email_to VARCHAR(255),
                          email_subject VARCHAR(255),
                          text TEXT,
                          send_date_email DATETIME,
                          status_email VARCHAR(20)
);