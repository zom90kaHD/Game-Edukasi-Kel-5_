# 🏛️ RANCAK - Game Edukasi Budaya Minangkabau

**RANCAK** adalah aplikasi game edukasi berbasis Android interaktif yang dirancang untuk memperkenalkan dan melestarikan kekayaan budaya Minangkabau, mulai dari cerita rakyat, ilmu pengetahuan budaya, musik tradisional, hingga kuis interaktif dengan sistem peringkat real-time.

---

## 📸 Fitur Utama Aplikasi

### 📖 1. Modul Ilmu Pengetahuan & Cerita Rakyat
* **Ensiklopedia Budaya & Cerita Rakyat**: Menyajikan kisah-kisah legendaris (Malin Kundang, Siti Nurbaya, Bundo Kanduang, Rumah Gadang, dll.).
* **Bahan Bacaan Interaktif**: Dilengkapi dengan visual menarik dan animasi navigasi bacaan yang nyaman.

### 🎮 2. Kuis Budaya Interaktif
* **3 Kategori Soal**:
  - 🖼️ **Soal Gambar**: Menguji pengetahuan visual objek & simbol budaya.
  - 🎵 **Soal Audio/Musik**: Menguji keahlian mengenali lagu daerah & instrumen tradisional.
  - 📝 **Soal Biasa**: Pertanyaan pilihan ganda seputar kebudayaan.
* **3 Tingkat Kesulitan**: Level *Mudah*, *Sedang*, dan *Sulit*.
* **Timer & Efek Suara (SFX)**: Batas waktu menjawab interaktif serta efek suara jawaban benar/salah.
* **Pembahasan Soal**: Penjelasan rinci jawaban setelah sesi kuis selesai.
* **Proteksi Akses Kuis**: Pengguna wajib mendaftar/login akun terlebih dahulu untuk mengerjakan kuis dan mencatat skor.

### 👤 3. Profil Pemain & Koleksi Avatar
* **10 Pilihan Avatar Gaming**: Koleksi ikon avatar keren (Mobil Balap, Creeper, Enderman, Diamond Sword, Gamepad Crown, Gaming Headset, Tengkorak, Among Us, Bintang Primogem, dll.).
* **Edit Username Tag (`@nama`)**: Kustomisasi identitas unik pengguna dengan Bottom Sheet Dialog yang elegan.
* **Konsistensi Visual**: Avatar yang dipilih akan langsung tampil secara seragam di halaman Profil, Beranda, dan Leaderboard.

### 🏆 4. Leaderboard Real-Time & Sistem Badge
* **Live Leaderboard**: Papan peringkat pemain teratas yang disinkronkan secara real-time.
* **Sistem Lencana / Badge**:
  - 🏅 **Penjelajah**: Pembuka jalan bagi pemain pemula.
  - 🥈 **Ahli**: Pencapaian bagi pemain berpengalaman.
  - 👑 **Master**: Gelar tertinggi bagi penguasa skor budaya.

### 🔑 5. Manajemen Akun & Keamanan
* **Registrasi & Login Akun**: Pendaftaran pengguna baru dan autentikasi login aman menggunakan SQLite.
* **Fitur Lupa Password / Reset Password**: Fasilitas pemulihan kata sandi langsung dari halaman login menggunakan Bottom Sheet Dialog.

### 🎵 6. Audio & Pemutar Musik Latar (BGM)
* **Playlist Lagu Daerah Minangkabau**: Pemutar musik internal yang memutar lagu-lagu tradisional khas Minang (Anak Daro, Malam Bainai, Ayam Den Lapeh, dll.).
* **Kontrol Musik**: Fitur Pengaturan Volume, Mode Mute, dan Mode Acak (*Shuffle*).

---

## 🎨 Desain & Tema Visual

Aplikasi mengusung skema warna khas kebudayaan Minangkabau:
* 🟥 **Maroon Red** (`#8B0000` & `#4A0E17`): Mewakili keberanian dan keagungan tradisi.
* 🟨 **Gold Accent** (`#FFD700`): Mewakili kejayaan dan kemewahan ukiran Minang.
* 🍦 **Warm Cream** (`#FFF8EE`): Memberikan kenyamanan latar belakang membaca.
* 🖋️ **Tipografi**: Menggunakan font *Poppins* untuk kenyamanan membaca.

---

## 🛠️ Teknologi & Arsitektur Kode

* **Bahasa Pemrograman**: Java (JDK 17)
* **Platform**: Android SDK (Minimum SDK: 24 / Android 7.0 Nougat)
* **UI Toolkit**: Material Design 3 (XML Layouts, ViewBinding, BottomSheetDialog, MaterialCardView)
* **Database Lokal**: SQLite (`SQLiteOpenHelper`) dengan manajemen migrasi aman & penanganan kueri transaksional.
* **Penyimpanan Sesi**: `SharedPreferences` untuk pengingat login aktif dan cache avatar/skor.
* **Media & Audio**: `MediaPlayer` API & Custom `MusicManager` Singleton.

---

## 📁 Struktur Direktori Utama Proyek



---

## 👥 Pengembang (Kelompok 6)

Proyek ini dikembangkan oleh **Kelompok 6 PSI1 2024 Institu Teknologi Mitra Gama** sebagai bentuk edukasi interaktif budaya Minangkabau melalui aplikasi bergerak (Mobile Application).

---
