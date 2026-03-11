public class Mobil {
  boolean mesin;
  int kecepatan;

  public Mobil() {
    this.mesin = false;
    this.kecepatan = 0;
  }

  void nyalakan() {
    this.mesin = true;
    this.kecepatan = 0;
    System.out.println("Mesin menyala, kecepatan: " + this.kecepatan);
  }

  void matikan() {
    this.mesin = false;
    this.kecepatan = 0;
    System.out.println("Mesin mati, kecepatan: " + this.kecepatan);
  }

  void gas() {
    if(this.mesin) {
      kecepatan += 5;
      System.out.println("Gas, kecepatan bertambah: " + this.kecepatan);
    } else {
      System.out.println("Mesin mati, tidak bisa gas");
    }
  }

  void rem() {
    if(this.mesin) {
      kecepatan -= 5;
      System.out.println("Rem, kecepatan berkurang: " + kecepatan);
    } else {
      System.out.println("Mesin mati, tidak bisa rem");
    }
  }
}