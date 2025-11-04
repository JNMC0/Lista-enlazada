public class App {
    public static void main(String[] args) throws Exception {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("-----Original------ ");
        list.print();

        Pair result = list.splitEvenOdd();

        System.out.println("-------Pares-----");
        result.evenList.print();

        System.out.println("---------Impares------ ");
        result.oddList.print();
    }
}
