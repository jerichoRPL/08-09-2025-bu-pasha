public class book {
    // atribut / properties
    private String title;   //judul
    private int year; //tahun terbit
    private double price;//harga

    //constructor untuk mennilai atribut
    public book(String title, int year, double price) {
        this.title = title;
        this.year = year;
        this.price = price;
    }

    //method untuk menampilkan atribut
    public void print() {
        System.out.println("title : " + title);
        System.out.println("year : " + year);
        System.out.println("price : " + price);
    }
    
    //getter dan setter
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }



    
}
