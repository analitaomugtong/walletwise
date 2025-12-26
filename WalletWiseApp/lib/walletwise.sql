-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 26, 2025 at 05:03 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `walletwise`
--

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `type` varchar(50) DEFAULT NULL,
  `amount` double DEFAULT NULL,
  `date` timestamp NOT NULL DEFAULT current_timestamp(),
  `reference_no` varchar(20) DEFAULT NULL,
  `recipient` varchar(50) DEFAULT NULL,
  `channel` varchar(10) DEFAULT NULL,
  `bill_type` varchar(50) DEFAULT NULL,
  `bill_account` varchar(50) DEFAULT NULL,
  `bill_name` varchar(100) DEFAULT NULL,
  `receipt_email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`id`, `user_id`, `type`, `amount`, `date`, `reference_no`, `recipient`, `channel`, `bill_type`, `bill_account`, `bill_name`, `receipt_email`) VALUES
(1, 2, 'Deposit', 5000, '2025-12-24 06:38:43', 'WW-1766558323318', NULL, NULL, NULL, NULL, NULL, NULL),
(2, 2, 'Send', 1500, '2025-12-24 07:20:53', 'WW-1766560853495', '09603504383', 'E-WALLET', NULL, NULL, NULL, NULL),
(3, 2, 'Sent to 09603504383', -100, '2025-12-24 07:41:15', 'WW-1766562075660', '09603504383', 'E-WALLET', NULL, NULL, NULL, NULL),
(4, 3, 'Received from 2', 100, '2025-12-24 07:41:15', 'WW-1766562075660', '2', 'E-WALLET', NULL, NULL, NULL, NULL),
(5, 2, 'Sent to 09603504383', -100, '2025-12-24 07:45:34', 'WW-1766562334789', '09603504383', 'E-WALLET', NULL, NULL, NULL, NULL),
(6, 2, 'Sent to 09603504383', -200, '2025-12-24 07:51:38', 'WW-1766562698269', '09603504383', 'E-WALLET', NULL, NULL, NULL, NULL),
(7, 3, 'Received from 09289140727', 200, '2025-12-24 07:51:38', 'WW-1766562698269', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(8, 2, 'Pay Bill - Water Utilities', 139, '2025-12-24 11:18:32', 'WW-1766575112856', NULL, NULL, 'Water Utilities', 'M003032600', 'Karen Leshly L. Roslinda', 'jieamm2687@gmail.com'),
(9, 1, 'Sent to 09289140727', -50, '2025-12-24 14:17:36', 'WW-1766585856514', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(10, 2, 'Received from 09123456789', 50, '2025-12-24 14:17:36', 'WW-1766585856514', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(11, 1, 'Sent to 09289140727', -50, '2025-12-24 14:47:06', 'WW-1766587626343', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(12, 2, 'Received from 09123456789', 50, '2025-12-24 14:47:06', 'WW-1766587626343', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(13, 1, 'Sent to 09289140727', -50, '2025-12-24 14:57:10', 'WW-1766588230036', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(14, 2, 'Received from 09123456789', 50, '2025-12-24 14:57:10', 'WW-1766588230036', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(15, 1, 'Sent to 09289140727', -50, '2025-12-24 15:06:30', 'WW-1766588790261', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(16, 2, 'Received from 09123456789', 50, '2025-12-24 15:06:30', 'WW-1766588790261', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(17, 1, 'Sent to 09289140727', -50, '2025-12-24 15:14:36', 'WW-1766589276574', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(18, 2, 'Received from 09123456789', 50, '2025-12-24 15:14:36', 'WW-1766589276574', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(19, 1, 'Sent to 09289140727', -200, '2025-12-24 15:24:02', 'WW-1766589842318', '09289140727', 'E-WALLET', NULL, NULL, NULL, NULL),
(20, 2, 'Received from 09123456789', 200, '2025-12-24 15:24:02', 'WW-1766589842318', '09123456789', 'E-WALLET', NULL, NULL, NULL, NULL),
(21, 4, 'Deposit', 4300, '2025-12-26 03:00:12', 'WW-1766718012625', NULL, NULL, NULL, NULL, NULL, NULL),
(22, 4, 'Deposit', 200, '2025-12-26 03:08:21', 'WW-1766718501204', NULL, NULL, NULL, NULL, NULL, NULL),
(23, 4, 'Deposit', 100, '2025-12-26 03:24:27', 'WW-1766719467016', NULL, NULL, NULL, NULL, NULL, NULL),
(24, 4, 'Deposit', 100, '2025-12-26 03:27:37', 'WW-1766719657588', NULL, NULL, NULL, NULL, NULL, NULL),
(25, 4, 'Deposit', 100, '2025-12-26 03:43:13', 'WW-1766720593025', NULL, NULL, NULL, NULL, NULL, NULL),
(26, 2, 'Deposit', 100, '2025-12-26 03:44:54', 'WW-1766720694115', NULL, NULL, NULL, NULL, NULL, NULL),
(27, 5, 'Deposit', 500, '2025-12-26 03:47:40', 'WW-1766720860027', NULL, NULL, NULL, NULL, NULL, NULL),
(28, 5, 'Deposit', 100, '2025-12-26 03:54:39', 'WW-1766721279047', NULL, NULL, NULL, NULL, NULL, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `fullname` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `password` varchar(100) DEFAULT NULL,
  `role` enum('USER','ADMIN') DEFAULT 'USER',
  `balance` double DEFAULT 0,
  `pin` varchar(10) DEFAULT NULL,
  `status` enum('PENDING','APPROVED','FROZEN','CLOSED') NOT NULL DEFAULT 'PENDING',
  `account_number` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `fullname`, `email`, `phone`, `password`, `role`, `balance`, `pin`, `status`, `account_number`) VALUES
(1, 'Admin WalletWise', 'admin@walletwise.com', '09123456789', 'admin123', 'ADMIN', 800, NULL, 'APPROVED', '09123456789'),
(2, 'Analita Omugtong', 'jieamm2687@gmail.com', '09289140727', '062687', 'USER', 900, '062687', 'APPROVED', '09289140727'),
(3, 'Sheryl Pajalla', 'sherylbolopajalla@gmail.com', '09603504383', '053195', 'USER', 400, '053195', 'APPROVED', NULL),
(4, 'Jessy Avellana', 'jessyavellana@gmail.com', '09536753140', '062583', 'USER', 9600, NULL, 'APPROVED', NULL),
(5, 'Juvy Hamor', 'juvyomugtonghamor@gmail.com', '090995784269', '100280', 'USER', 1100, NULL, 'APPROVED', NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `transactions`
--
ALTER TABLE `transactions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `transactions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
