-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 11, 2026 at 01:11 PM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.3.37

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `athar_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `destinations`
--

CREATE TABLE `destinations` (
  `destination_id` bigint(20) NOT NULL,
  `name` varchar(150) NOT NULL,
  `category` varchar(50) NOT NULL,
  `location` varchar(150) NOT NULL,
  `estimated_duration` int(11) NOT NULL,
  `description` text NOT NULL,
  `cultural_story` text NOT NULL,
  `image_url` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `destinations`
--

INSERT INTO `destinations` (`destination_id`, `name`, `category`, `location`, `estimated_duration`, `description`, `cultural_story`, `image_url`) VALUES
(1, 'Beit Nassif Museum (Nassif House)', 'ARCHITECTURE', 'Al-Balad, Historic Jeddah', 60, 'Historic Hijazi merchant house famous for its traditional Rawashin wooden balconies and coral-stone structure.', 'Built in the late 19th century by Omar Nassif Efendi, Beit Nassif hosted King Abdulaziz Al Saud in 1925 and stands as an architectural icon of Old Jeddah.', '/images/nassif-house.jpg'),
(2, 'Al-Shafei Mosque', 'HISTORY', 'Al-Mazloum Quarter, Al-Balad', 45, 'The oldest surviving mosque in Historic Jeddah, featuring a 13th-century Ayyubid minaret and shaded courtyard.', 'For centuries, Al-Shafei Mosque served as a spiritual landmark and center of learning for scholars and pilgrims arriving through the Red Sea port of Jeddah.', '/images/alshafei-mosque.jpg'),
(3, 'Matbouli House Museum', 'ARCHITECTURE', 'Al-Balad, Historic Jeddah', 45, 'A restored 400-year-old Hijazi home displaying traditional wooden lattice windows and antique household items.', 'Preserved by the Matbouli family, the museum offers visitors an authentic glimpse into daily merchant family life in Historic Jeddah.', '/images/matbouli-house.jpg'),
(4, 'Bab Jadid (New Gate)', 'HISTORY', 'Northern Wall of Al-Balad', 30, 'Reconstructed historic northern gateway that once formed part of Jeddah protective city wall.', 'Built in the early 20th century, Bab Jadid welcomed travelers and caravans from Makkah Road into the historic walled quarters of Jeddah.', '/images/bab-jadid.jpg'),
(5, 'Souq Al-Alawi Traditional Stalls', 'LOCAL_FOOD', 'Al-Alawi Street, Al-Balad', 45, 'Bustling heritage market street offering traditional Hijazi snacks, spices, and refreshing local drinks.', 'As the oldest market artery in Jeddah, Souq Al-Alawi has been famous for generations for local flavors like Sobia, Mutabbaq, and roasted chickpeas.', '/images/souq-alawi.jpg'),
(6, 'Harat Al-Sham Bakery & Tea House', 'LOCAL_FOOD', 'Harat Al-Sham, Al-Balad', 40, 'Traditional local spot serving freshly baked Hijazi bread and mint tea in a heritage alley setting.', 'Neighborhood bakeries and tea houses in Harat Al-Sham reflect Old Jeddah hospitality, where locals and travelers gathered to share stories.', '/images/hijazi-tea.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `journeys`
--

CREATE TABLE `journeys` (
  `journey_id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL,
  `title` varchar(150) NOT NULL,
  `selected_interests` varchar(255) NOT NULL,
  `available_time` int(11) NOT NULL,
  `journey_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `journeys`
--

INSERT INTO `journeys` (`journey_id`, `user_id`, `title`, `selected_interests`, `available_time`, `journey_date`) VALUES
(1, 3, 'Al-Balad Cultural Journey (180 mins)', 'HISTORY,ARCHITECTURE', 180, '2026-12-10');

-- --------------------------------------------------------

--
-- Table structure for table `journey_destinations`
--

CREATE TABLE `journey_destinations` (
  `id` bigint(20) NOT NULL,
  `journey_id` bigint(20) NOT NULL,
  `destination_id` bigint(20) NOT NULL,
  `visit_order` int(11) NOT NULL,
  `is_visited` tinyint(1) NOT NULL DEFAULT 0,
  `visited_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `journey_destinations`
--

INSERT INTO `journey_destinations` (`id`, `journey_id`, `destination_id`, `visit_order`, `is_visited`, `visited_at`) VALUES
(1, 1, 4, 1, 1, '2026-12-10 17:56:15'),
(2, 1, 2, 2, 1, '2026-12-10 17:56:22'),
(3, 1, 3, 3, 1, '2026-12-10 17:56:24'),
(4, 1, 1, 4, 1, '2026-12-10 17:56:26');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` bigint(20) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(20) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `email`, `password`, `role`, `created_at`) VALUES
(1, 'Sara Ali', 'sara@athar.sa', '$2a$10$JVsH5esyM9gGXqGQu84d1.0v9Nxz22hI6B/bf7Szct8R9GT7j2NH6', 'USER', '2026-12-10 17:39:07'),
(2, 'ATHAR Admin', 'admin@athar.sa', '$2a$10$.KFrqJ0.yyvWNJQfvNj/DO7.7k4ygniwFsr./AdGfpV2l5B2Irhl.', 'ADMIN', '2026-12-10 17:39:08'),
(3, 'Danah', 's446001242@uqu.edu.sa', '$2a$10$5EE66.U1pv2IZqYYp7pdjujaqNRKgLpBRMde6LAJv5un0hlKu2sPm', 'USER', '2026-12-10 17:42:22');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `destinations`
--
ALTER TABLE `destinations`
  ADD PRIMARY KEY (`destination_id`);

--
-- Indexes for table `journeys`
--
ALTER TABLE `journeys`
  ADD PRIMARY KEY (`journey_id`),
  ADD KEY `fk_journeys_user` (`user_id`);

--
-- Indexes for table `journey_destinations`
--
ALTER TABLE `journey_destinations`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_journey_destination` (`journey_id`,`destination_id`),
  ADD KEY `fk_jd_destination` (`destination_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `destinations`
--
ALTER TABLE `destinations`
  MODIFY `destination_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `journeys`
--
ALTER TABLE `journeys`
  MODIFY `journey_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `journey_destinations`
--
ALTER TABLE `journey_destinations`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `journeys`
--
ALTER TABLE `journeys`
  ADD CONSTRAINT `fk_journeys_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE;

--
-- Constraints for table `journey_destinations`
--
ALTER TABLE `journey_destinations`
  ADD CONSTRAINT `fk_jd_destination` FOREIGN KEY (`destination_id`) REFERENCES `destinations` (`destination_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_jd_journey` FOREIGN KEY (`journey_id`) REFERENCES `journeys` (`journey_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
