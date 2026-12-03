
CREATE TABLE users (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

                       first_name VARCHAR(100) NOT NULL,
                       last_name VARCHAR(100) NOT NULL,

                       email VARCHAR(150) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,

                       phone_number VARCHAR(20),

                       role VARCHAR(20) NOT NULL DEFAULT 'CUSTOMER',

                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                       CONSTRAINT chk_user_role
                           CHECK (role IN ('CUSTOMER', 'ADMIN'))
);
