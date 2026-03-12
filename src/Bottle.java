public class Bottle {
    int capacity;
    int waterVolume;

    public Bottle(int capacity,int waterVolume){
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }

    public void filled(){
        waterVolume = capacity;
    }

    public void pourAll(Bottle b){
        b.waterVolume += waterVolume;
        waterVolume = 0;
    }

    public void pourAll(){
        waterVolume = 0;
    }

    public void pourUntilFull(Bottle b){
        waterVolume -= (b.capacity - b.waterVolume);
        b.waterVolume = b.capacity;
    }

    public void showInfo() {
        System.out.println("Bottle: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
    }

    }
class Water{
    public static void main(String[] args) {

        Bottle b7 = new Bottle(7,0);
        Bottle b10 = new Bottle(10,0);

        System.out.println("Start");
        b7.showInfo();
        b10.showInfo();

        // Step 1
        System.out.println("\nStep 1: Fill 10-litre bottle");
        b10.filled();
        b7.showInfo();
        b10.showInfo();

        // Step 2
        System.out.println("\nStep 2: Pour from 10L to 7L until full");
        b10.pourUntilFull(b7);
        b7.showInfo();
        b10.showInfo();

        // Step 3
        System.out.println("\nStep 3: Empty 7-litre bottle");
        b7.pourAll();
        b7.showInfo();
        b10.showInfo();

        // Step 4
        System.out.println("\nStep 4: Pour remaining water from 10L to 7L");
        b10.pourAll(b7);
        b7.showInfo();
        b10.showInfo();

        // Step 5
        System.out.println("\nStep 5: Fill 10-litre bottle again");
        b10.filled();
        b7.showInfo();
        b10.showInfo();

        // Step 6
        System.out.println("\nStep 6: Pour from 10L to 7L until full");
        b10.pourUntilFull(b7);
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nResult: 6 litres remain in the 10-litre bottle.");
    }
}
