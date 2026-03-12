import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Somchai");
        names.add("Suda");
        names.add("Anan");

        System.out.println("รายชื่อทั้งหมด:");
        for (String name : names) {
            System.out.println(name);
        }

        names.set(1, "Malee");
        names.remove(0);

        System.out.println("\nหลังจากแก้ไขข้อมูล:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        System.out.println("\nจำนวนสมาชิกทั้งหมด: " + names.size());
    }
}
