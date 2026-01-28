package Question5;

public class SingletonMain {
    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        s1.showMessage();

        Singleton s2 = Singleton.getInstance();
        s2.showMessage();

        System.out.println(s1 == s2);
    }
}
