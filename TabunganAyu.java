public class TabunganAyu {
    public static void main(String[] args) {
        int total = 0;
        int tabunganHarian;

        for (int i = 1; i <= 30; i++) {
        tabunganHarian = i * 1000; // Setiap hari menabung Rp. 1000 dikali hari ke-i
        System.out.println("Hari ke-" + i + ": Rp. " + tabunganHarian);
        total += tabunganHarian; // Tambahkan ke total
        }

        System.out.println("Total tabungan selama 30 hari: Rp. " + total);
    }

}