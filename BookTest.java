public class BookTest {
    public static void main(String[] args) {
        //membuat object dari class book
        book buku1 = new book("pemrograman java",2025,50000);
        buku1.print();

        book buku2 = new book("pemrograman python",2021,60000);
        buku2.print();

        //menggunakan setter untuk mengubah atribut
        buku2.setPrice(55000);
        System.out.println("harga baru : "+buku2.getPrice());
    }
    //memanggil method print untuk menampilkan atribut
   
    }

