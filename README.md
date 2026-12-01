# Perkuliahan PGSD · Semester Ganjil 2026/2027

LMS aktif: https://lms-empat-mata-kuliah-sd.sandrasewi260392.chatgpt.site/

Berkas di repositori ini adalah pintu masuk ke LMS yang sama. Data, login, modul, tugas, dan nilai tetap disimpan oleh situs LMS; berkas HTML atau aplikasi peluncur tidak menyalinnya dan memerlukan internet.

## Blogger

Salin isi [blogger-lms-pgsd.html](blogger-lms-pgsd.html) ke **Halaman → Tampilan HTML** di Blogger (atau gadget HTML/JavaScript). Halaman membuka situs LMS dalam tab baru agar login dan sesi mengikuti situs aslinya.

## Windows

Kode ada di `windows/`. Buka tab **Actions → Build Windows PGSD launcher → Run workflow**. Setelah proses berhasil, unduh artifact `Perkuliahan-PGSD-Windows`, ekstrak ZIP, lalu jalankan `PerkuliahanPGSD.exe` di Windows 64-bit. Program ini membuka LMS dengan browser bawaan komputer sehingga login dapat digunakan seperti biasa. EXE bukan format aplikasi Android/Google Play.

## Android

Kode ada di `android/`. Buka tab **Actions → Build Android PGSD test APK → Run workflow**. Setelah proses berhasil, unduh artifact `Perkuliahan-PGSD-Android-APK-Uji`, ekstrak ZIP, lalu uji APK pada HP/tablet Android. APK debug untuk uji internal, belum merupakan paket rilis Google Play.

Google Play menggunakan **AAB rilis yang ditandatangani**, bukan EXE. Untuk rilis diperlukan akses Play Console, identitas paket final, kunci unggah yang disimpan aman, aset dan kebijakan privasi, pengujian perangkat, serta proses review Google. Jangan unggah APK debug sebagai rilis.

Cara lebih cepat pada Android maupun laptop: buka alamat LMS langsung di Chrome, lalu pilih **Instal aplikasi** atau **Buat pintasan** bila opsi tersedia.
