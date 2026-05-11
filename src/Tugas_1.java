import java.util.LinkedList;

//Buatlah sebuah deklarasi variabel dengan tipe data float yang bernama ‘StrukturBaris’? (10 Poin)
//Buatlah sebuah deklarasi variabel dengan tipe data string yang bernama ‘SusunanKataBaru’ yang berisi kata ‘Pemrograman Struktur Data Java’? (10 Poin)
//Buatlah pendeklarasian array satu dimensi dengan nama ‘DelapanAngka, tipe data integer, yang berisi angka (10, 12, 18, 23, 33, 58, 67, 82)? Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java. (10 Poin)
//Buatlah pendeklarasian array dua dimensi dengan nama ‘DuaAngka’, tipe data String, yang terdiri dari tiga baris dan tiga kolom, isi baris dan kolom berisi angka berikut (2, 4, 6, 8, 10, 12, 14, 16, 18) Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java. (15 Poin)
//Buatlah deklarasi linked list dengan nama 'UrutanListAngka' yang memiliki list (15, 28, 33, 47, 59),  Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java. (20 Poin)
//
//
public class Tugas_1 {
    public static void main(String[] args) {

        //Variabel dengan tipe data float yang bernama struktur data
        float StrukturBaris;
        StrukturBaris = 9.5f;
        System.out.println(StrukturBaris);

        //Variabel dengan tipe data string yang bernama SusunanKataBaru
        String SusunanKataBaru = "Pemrograman Struktur Data Java";
        System.out.println(SusunanKataBaru);


        //Deklarasi Array satu dimensi
        int [] DelapanAngka = {10,12,18,23,33,58,67,82};
        for (int i = 0; i < DelapanAngka.length; i++) {
            System.out.println(DelapanAngka[i]);
        }

        //Deklarasi  Array dua dimensi

        String [][] DuaAngka = {
                {"2","4","6"},
                {"8","10","12"},
                {"14","16","18"}
        };

        for (int i = 0; i < DuaAngka.length; i++) {
            for (int j = 0; j < DuaAngka[i].length; j++) {
                System.out.print(DuaAngka[i][j] + " ");
            }
            System.out.println();
        }

        //linked list dengan nama 'UrutanListAngka'
        LinkedList <Integer> UrutanListAngka = new LinkedList<>();
        UrutanListAngka.add(15);
        UrutanListAngka.add(28);
        UrutanListAngka.add(33);
        UrutanListAngka.add(47);
        UrutanListAngka.add(59);

        System.out.println(UrutanListAngka);
    }
}
