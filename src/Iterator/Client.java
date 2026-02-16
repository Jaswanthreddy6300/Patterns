package Iterator;

public class Client {

    public static void main(String[] args) {
        NumberCollection collection = new NumberCollection();
        iterator it = collection.createIterator();

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
    }
}
