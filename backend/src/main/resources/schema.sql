CREATE TABLE IF NOT EXISTS question (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          subject VARCHAR(50) NOT NULL,
                          question TEXT NOT NULL,
                          my_answer VARCHAR(500),
                          correct_answer VARCHAR(500),
                          knowledge_point VARCHAR(100),
                          mastered BOOLEAN DEFAULT FALSE,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);