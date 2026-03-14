
package latihan.pert.pkg6;

public class Segitiga {
    double alas;
    double tinggi;
    double sisi;
    
    //Constructor default
    public Segitiga() {
        alas = 1;
        tinggi = 1;
        sisi = 1;
    }
    
    //Constructor dengan parameter
    public Segitiga(double alasBaru, double tinggiBaru, double sisiBaru) {
        alas = alasBaru;
        tinggi = tinggiBaru;
        sisi = sisiBaru;
    }
    
    //method menghitung luas
    public double getLuas() {
        return 0.5 * alas * tinggi;
    }
    
    //method menghitung keliling
    public double getKeliling() {
        return sisi + sisi + sisi;
    }
    
    //Setter alas
    public void setAlas(double alasBaru) {
        alas = alasBaru;
    }
    
    // Setter tinggi
    public void setTinggi(double tinggiBaru) {
        tinggi = tinggiBaru;
    }
    
    // Setter sisi
    public void setSisi(double sisiBaru) {
        sisi = sisiBaru;
    }
    
}
    

        
    

    
