public class Reservation {
    int id;
    String name;
    String date;
    String time;
    int adults;
    int children;
    double subtotal;

    public Reservation(int id, String name, String date, String time, int adults, int children){
        this.id = id;
        this.name = name;
        this.date = date;
        this.time = time;
        this.adults = adults;
        this.children = children;
        this.subtotal = (adults * 500) + (children * 300); 
    }
}
