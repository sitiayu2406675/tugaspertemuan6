
package latihan.pert.pkg6;

public class LatihanPert6 {

    public static void main(String[] args) {
        // Cara memanggil kelas dan menginisialisasikan objek 1 
        Segitiga objectSegitiga1 = new Segitiga();
        
        // Mencetak alas, tinggi, luas dan keliling segitiga
        System.out.println("Luas segitiga dengan alas = " + objectSegitiga1.alas + " dan tinggi = " + objectSegitiga1.tinggi + " adalah " + objectSegitiga1.getLuas() + ", sedangkan kelilingnya adalah " + objectSegitiga1.getKeliling());
        
        // Cara memanggil kelas dan menginisialisasikan objek 2
        Segitiga objectSegitiga2 = new Segitiga();
        
        // Mengganti nilai alas, tinggi dan sisi 
        objectSegitiga2.setAlas(30); 
        objectSegitiga2.setTinggi(10); 
        objectSegitiga2.setSisi(90);
        
        // Mencetak alas, tinggi, luas dan keliling segitiga
        System.out.println("Luas segitiga dengan alas = " + objectSegitiga2.alas + " dan tinggi = " + objectSegitiga2.tinggi + " adalah " + objectSegitiga2.getLuas() + ", sedangkan kelilingnya adalah " + objectSegitiga2.getKeliling());
        
        // Cara memanggil kelas dan menginisialisasikan objek 3 dengan constructor 
        Segitiga objectSegitiga3 = new Segitiga(20, 30, 60);
        
        // Mencetak alas, tinggi, luas dan keliling segitiga
        System.out.println("Luas segitiga dengan alas = " + objectSegitiga3.alas + " dan tinggi = " + objectSegitiga3.tinggi + " adalah " + objectSegitiga3.getLuas() + ", sedangkan kelilingnya adalah " + objectSegitiga3.getKeliling());
        
        
    }
    
}
