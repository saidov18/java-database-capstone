# Smart Clinic Management System — MySQL Schema Design

## Tables

### 1. `admin`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `username` VARCHAR(100) NOT NULL UNIQUE
- `password` VARCHAR(255) NOT NULL
- `email` VARCHAR(150) NOT NULL UNIQUE

### 2. `doctor`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `name` VARCHAR(120) NOT NULL
- `specialty` VARCHAR(100) NOT NULL
- `email` VARCHAR(150) NOT NULL UNIQUE
- `phone` VARCHAR(30)
- `password` VARCHAR(255) NOT NULL

### 3. `doctor_available_times`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `doctor_id` BIGINT NOT NULL
- `available_time` VARCHAR(50) NOT NULL
- FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`) ON DELETE CASCADE

### 4. `patient`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `name` VARCHAR(120) NOT NULL
- `email` VARCHAR(150) NOT NULL UNIQUE
- `phone` VARCHAR(30) NOT NULL UNIQUE
- `password` VARCHAR(255) NOT NULL
- `address` VARCHAR(255)

### 5. `appointment`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `doctor_id` BIGINT NOT NULL
- `patient_id` BIGINT NOT NULL
- `appointment_time` DATETIME NOT NULL
- `status` VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED'
- FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`)
- FOREIGN KEY (`patient_id`) REFERENCES `patient`(`id`)

### 6. `prescription`
- `id` BIGINT PRIMARY KEY AUTO_INCREMENT
- `appointment_id` BIGINT NOT NULL UNIQUE
- `medication` TEXT NOT NULL
- `dosage` VARCHAR(150) NOT NULL
- `notes` TEXT
- `created_at` DATETIME NOT NULL
- FOREIGN KEY (`appointment_id`) REFERENCES `appointment`(`id`)
