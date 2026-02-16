package Observer;

interface publishers {
	void notifyUsers(int temperature);
	void addObserver(Observer o);
	void removeObserver(Observer o);
}
