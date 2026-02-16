package AbstractFactory;

public interface TransactionFacory {
	Payment pay();
	Receipt generate();
}
