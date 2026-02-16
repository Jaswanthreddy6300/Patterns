package Iterator;


public class NumberCollection implements Aggregate {

    private int[] numbers = {1,2,3,4,5,6,78,9,10};

	@Override
	public iterator createIterator() {
		return new OddIterator(numbers);
	}

   

	
}
