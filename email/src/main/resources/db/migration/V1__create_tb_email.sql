CREATE TABLE tb_email (
                          email_id VARCHAR(36) PRIMARY KEY, -- Mantendo VARCHAR para aceitar seu UUID
                          user_id VARCHAR(36),
                          email_from VARCHAR(255),
                          email_to VARCHAR(255),
                          email_subject VARCHAR(255),
                          body TEXT, -- Mudamos de 'text' para 'body'
                          send_date_email DATETIME,
                          status_email VARCHAR(20)
);