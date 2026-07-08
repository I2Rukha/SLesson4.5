package Package;

public class Main {

	public static void main(String[] args) {
		
		// Создаем объект для заполнения товаров
		Order order1 = new Order();
		// Заполняем объект товарами
		order1.addProducts(201, 40000);
		order1.addProducts(317, 12000);
		// Выводим в консоль кол-во товаров
		System.out.println("Кол-во: " + order1.getProductsCount() + " шт.");
		// Выводим в консоль общую стоимость товаров
		System.out.println("Общая стоимость: " + order1.getTotalCost() + " руб.");
		
		System.out.println();
		
		// Второй объект для заполнения
		Order order2 = new Order();
		order2.addProducts(78, 56000);
		order2.addProducts(21, 25000);
		System.out.println("Кол-во: " + order2.getProductsCount() + " шт.");
		System.out.println("Общая стоимость: " + order2.getTotalCost() + " руб.");

	}
}