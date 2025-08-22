public class Main {
    public static void main(String[] args) {
        MyArray<String> lista = new MyArray<>();
        lista.add("Ângelo");
        lista.add("Jafte");
        lista.add("Spencer");

        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));

        lista.set(1, "Fernando");
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));

        lista.remove(1);
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));



    }
}
