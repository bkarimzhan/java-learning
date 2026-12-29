package kz.learning.hello;

public class Vars {
    public static void main(String[] args) {
        String name = "Alex";
        int age = 18;
        double height = 1.78;
        boolean isSenior = true;
        int yearsInit = 18;
        int x = (int) 1.5;
        System.out.println(name + ", " + age + " years, height " + height);
        System.out.println("Senior: " + isSenior);

        System.out.println(7 / 2);
        System.out.println(7 % 2);
        System.out.println(1.0 * 7 / 2);
        System.out.println(0.1 + 0.2);
        System.out.println("a" == new String("a"));
        System.out.println("a".equals(new String("a")));
    }
}
