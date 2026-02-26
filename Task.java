class Product {
    private String name;
    private String date;
    private String manufacturer;
    private String country;
    private float price;
    private boolean status;

     public Product () {
        this.name = "";
        this.date = "";
        this.manufacturer = "";
        this.country = "";
        this.price = 0;
        this.status = false;
    }

    public Product (String name, String date, String manufacturer, String country, float price, boolean status) {
        this.name = name;
        this.date = date;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.status = status;
    }

    public void info () {
        System.out.println ("name:" + name+"; date: " + date+"; manufacturer:" + manufacturer+"; country:" + country+"; price:" +price+"status:" + status);
    } 
}


public class Task {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Samsa", "10.12.2005", "Samsa Org.", "Korea", 5572399, true);
        productsArray[2] = new Product("Msun", "08.09.2020", "Runb.", "Russia", 55779, false);
        productsArray[3] = new Product("Saun", "01.02.2025", "Samsung Corp.", "Korea", 55, true);
        productsArray[4] = new Product("Amg", "11.05.2015", "Sun.", "Korea", 55399, true);


        productsArray[3].info();

        Park park1 = new Park("Sokolnikov", 3);
        park1.addAttraction("pig", "09:00-18:00", 300);
        park1.addAttraction("dog", "11:00-18:00", 1300);

        park1.info();

}
}

class Park {

    private String parkName;
    private Attraction[] attractions;
    private int count = 0;

    public Park(String parkName, int maxAttractions) {
        this.parkName = parkName;
        this.attractions = new Attraction[maxAttractions];
    }

   
    public void addAttraction(String name, String workingHours, double price) {
        if (count < attractions.length) {
            attractions[count] = new Attraction(name, workingHours, price);
            count++;
        } else {
            System.out.println("Превышено максимальное число аттракционов.");
        }
    }


    public void info() {
        System.out.println("Парк: " + parkName);
        for (int i = 0; i < count; i++) {
            attractions[i].info();
        }
    }

 
    public class Attraction {
        private String name;
        private String workingHours;
        private double price;

        public Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void info() {
            System.out.println("Аттракцион: " + name);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Стоимость: " + price + " руб.");
            System.out.println("-----------------------");
        }
    }
}