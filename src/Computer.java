public class Computer {
    private String brand;
    private String model;
    private long SN;
    private double price;

    private static int numOfComp = 0;

    public Computer(){
        this.brand = "Dell";
        this.model = "Latitude 5400";
        this.SN = 323;
        this.price = 250.00;
    }
    public Computer(String b, String m, long sn, double p){
        this.brand = b;
        this.model = m;
        this.SN = sn;
        this.price = p;
        numOfComp++;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String b){
        this.brand = b;

    }

    public String getModel(){
        return model;
    }

    public void setModel(String m){
        this.model = m;
    }

    public long getSN(){
        return this.SN;
    }

    public void setSN(long sn){
        this.SN = sn;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double p) {
        this.price = p;
    }

    public String toString(){
        return "Brand: " + this.brand + "\n" +
                "Model: " + this.model + "\n" +
                "SN: " + this.SN + "\n" +
                "Price: " + this.price;
    }


    public static int findNumberOfCreatedComputers(){
        return numOfComp;
    }


}
