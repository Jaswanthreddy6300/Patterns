package Iterator;

public class OddIterator implements iterator {

    private int[] numbers;
    private int index = 0;

    public OddIterator(int[] numbers) {
        this.numbers = numbers;
    }

    @Override
    public boolean hasNext() {
        while (index < numbers.length) {
            if (numbers[index] % 2 == 1)
                return true;
            index++;
        }
        return false;
    }

    @Override
    public int next() {
        return numbers[index++];
    }
}
