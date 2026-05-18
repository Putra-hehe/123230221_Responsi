RecruitApp - NetBeans Project

Ini versi yang sudah bisa dibuka langsung dari NetBeans karena sudah ada folder nbproject dan build.xml.

Cara membuka:
1. Extract ZIP ini.
2. Buka NetBeans.
3. Pilih File > Open Project.
4. Pilih folder RecruitApp_NetBeans, bukan folder src.
5. Klik Open Project.

Database:
1. Buka XAMPP.
2. Jalankan Apache dan MySQL.
3. Buka phpMyAdmin.
4. Buat database bernama recruit_db.
5. Import file recruit_db.sql yang ada di folder project ini.

JDBC Driver:
Kalau muncul error No suitable driver atau ClassNotFound, tambahkan MySQL Connector/J:
1. Klik kanan project RecruitApp > Properties.
2. Libraries > Add JAR/Folder.
3. Pilih mysql-connector-j-x.x.x.jar.
4. Apply > OK.

Catatan:
- Source code ada di folder src.
- Main class: Main.java.
- Tabel database: recruit.
- Kolom database: id, nama, path, writing, coding, interview, score, status.
