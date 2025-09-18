public class suhu3 {
    public static void main(String[] args) {
        // Membuat objek dari kelas anak (KonversiSuhu2)
        suhu2 konversi = new suhu2();
        
        // Nilai contoh
        double suhuCelsius = 20.0;
        double suhuFahrenheit = 68.0;

        // Memanggil method dari kelas induk (KonversiSuhu)
        double fahrenheitResult = konversi.celciusToFahrenheit(suhuCelsius);
        System.out.println(suhuCelsius + " C = " + fahrenheitResult + " F");

        double reamurResult = konversi.celciusToReamur(suhuCelsius);
        System.out.println(suhuCelsius + " C = " + reamurResult + " Reamur");

        // Memanggil method dari kelas anak (KonversiSuhu2)
        double reamurFromFahrenheit = konversi.fahrenheitToReamur(suhuFahrenheit);
        System.out.println(suhuFahrenheit + " F = " + reamurFromFahrenheit + " Reamur");
    }
}