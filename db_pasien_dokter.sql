-- Tambahan tabel untuk CRUD Pasien dan Dokter
-- Jalankan file ini pada database db_booking_rs yang sudah ada
-- (tabel `booking` yang lama tidak diubah sama sekali)

USE `db_booking_rs`;

-- --------------------------------------------------------

--
-- Table structure for table `pasien`
--

CREATE TABLE `pasien` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nama_pasien` varchar(100) DEFAULT NULL,
  `nim_pasien` varchar(20) DEFAULT NULL,
  `jenis_layanan` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `dokter`
--

CREATE TABLE `dokter` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `spesialis` varchar(50) DEFAULT NULL,
  `jam_praktek` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Contoh data (opsional, boleh dihapus)
--

INSERT INTO `pasien` (`nama_pasien`, `nim_pasien`, `jenis_layanan`) VALUES
('Sonic Pratama', '707012500031', 'Poli Gigi');

INSERT INTO `dokter` (`nama_dokter`, `spesialis`, `jam_praktek`) VALUES
('dr. Andi', 'Poli Umum', '08:00 - 14:00 WIB'),
('dr. Rata', 'Poli Gigi', '09:00 - 15:00 WIB'),
('dr. Sari', 'Poli Mata', '10:00 - 16:00 WIB');
