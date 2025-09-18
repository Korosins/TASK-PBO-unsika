public class matematikai {
    public static void main(String[] args) {
        // Buat objek dari kelas anak
        matematika2 matematika2 = new matematika2();
        
        // Memanggil method dari kelas induk (Matematika)
        System.out.println("Hasil penambahan: " + matematika2.tambah(10, 5));
        
        // Memanggil method dari kelas anak itu sendiri (Matematika2)
        System.out.println("Hasil modulus: " + matematika2.modulus(10, 3));
    }
}