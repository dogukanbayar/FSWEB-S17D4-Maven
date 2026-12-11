package com.workintech.sqldmljoins.repository;

import com.workintech.sqldmljoins.entity.Ogrenci;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OgrenciRepository extends JpaRepository<Ogrenci, Long> {

    // 1. Öğrenci tablosundaki tüm kayıtları listeleyin.
    String QUESTION_1 = "SELECT * FROM ogrenci";

    // 2. Öğrenci tablosundaki kız öğrencileri listeleyin.
    String QUESTION_2 = "SELECT * FROM ogrenci WHERE cinsiyet = 'K'";

    // 3. Öğrenci tablosunda kaydı bulunan sınıfların adını her sınıf bir kez görüntülenecek şekilde listeleyiniz.
    String QUESTION_3 = "SELECT DISTINCT sinif FROM ogrenci";

    // 4. Öğrenci tablosunda, 10A sınıfında olan kız öğrencileri listeleyiniz.
    String QUESTION_4 = "SELECT * FROM ogrenci WHERE sinif = '10A' AND cinsiyet = 'K'";

    // 5. Öğrenci numarası 5 ile 10 arasında olan Kız öğrencileri listeleyiniz.
    String QUESTION_5 = "SELECT * FROM ogrenci WHERE ogrno BETWEEN 5 AND 10 AND cinsiyet = 'K'";

    // 6. Öğrencileri adına göre sıralayınız (alfabetik)
    String QUESTION_6 = "";

    // 7. 10A sınıfındaki öğrencileri okul numarasına göre azalan olarak sıralayınız.
    String QUESTION_7 = "";

    // 8. Öğrenciler tablosundaki en genç öğrenciyi listeleyiniz.
    String QUESTION_8 = "";

    // 9. Öğrenciler tablosundaki en yaşlı öğrenciyi listeleyiniz.
    String QUESTION_9 = "";

    // 10. İkinci harfi E olan ogrencileri listeleyiniz.
    String QUESTION_10 = "";

    @Query(value = QUESTION_1, nativeQuery = true)
    List<Ogrenci> findAllStudents();

    @Query(value = QUESTION_2, nativeQuery = true)
    List<Ogrenci> findAllGirls();

    @Query(value = QUESTION_3, nativeQuery = true)
    List<String> findAllClasses();

    @Query(value = QUESTION_4, nativeQuery = true)
    List<Ogrenci> findGirlsIn10A();

    @Query(value = QUESTION_5, nativeQuery = true)
    List<Ogrenci> findGirlsBetween5And10();

    @Query(value = QUESTION_6, nativeQuery = true)
    List<Ogrenci> findStudentsOrderByName();

    @Query(value = QUESTION_7, nativeQuery = true)
    List<Ogrenci> find10AStudentsOrderByOgrNoDesc();

    @Query(value = QUESTION_8, nativeQuery = true)
    Ogrenci findYoungestStudent();

    @Query(value = QUESTION_9, nativeQuery = true)
    Ogrenci findOldestStudent();

    @Query(value = QUESTION_10, nativeQuery = true)
    List<Ogrenci> findStudentsSecondLetterE();
}
