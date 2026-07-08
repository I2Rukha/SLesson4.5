package Package;

public class Order {

	// Создаем переменную для хранения кол-во товаров
	private int count = 0;
	//Создаем переменную общую стоимость товаров
	private int totalCost = 0;
	
	//Создаем метод для добавляющий товары в заказ и общую стоимость
	public void addProducts(int productsCount, int cost) {
		
		count = count + productsCount;
		totalCost = totalCost + cost;
		
	}
	
	// Метод, который будет возвращать количество товаров, добавленных в заказ:
	public int getProductsCount() {
		
		return count;
		
	}
	
	//Метод, который будет возвращать общую стоимость товаров
	public int getTotalCost() {
		
		return totalCost;
		
	}
}