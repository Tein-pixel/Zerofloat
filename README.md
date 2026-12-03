# ZeroFloat

Aplikasi Android native berbasis Kotlin untuk membuat panel catatan mengambang yang selalu terlihat di atas aplikasi lain.

## Fitur saat ini
- Floating bubble yang terlihat jelas dan dapat dipindahkan.
- Panel catatan sederhana dari bubble.
- Catatan disimpan secara lokal.
- Kontrol mulai dan hentikan layanan dari aplikasi utama.
- Notifikasi foreground selama bubble aktif.
- Target kompatibilitas Android 8.0 (API 26) ke atas.

## Batasan privasi dan penggunaan
ZeroFloat tidak menyembunyikan overlay dari screenshot atau aplikasi lain, tidak membaca isi aplikasi lain, tidak menggunakan Accessibility Service untuk menekan tombol atau mengisi formulir, dan tidak mengotomatisasi pengerjaan ujian.

## Struktur
```
.
├── .github/workflows/build.yml
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/tein/zerofloat/
│       │   ├── MainActivity.kt
│       │   └── FloatingService.kt
│       └── res/values/
│           ├── strings.xml
│           └── styles.xml
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Build
Workflow GitHub Actions tersedia melalui tab **Actions** dan hanya memiliki trigger manual (`workflow_dispatch`). Push commit tidak menjalankan workflow secara otomatis.

## Package
`com.tein.zerofloat`

## Catatan
Repository ini menggunakan konfigurasi signing debug bawaan untuk build awal. Jangan memasukkan keystore atau password signing pribadi ke repository publik.
