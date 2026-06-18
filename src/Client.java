public class Client {
    public static void main(String[] args) {
        // 1. Création de la commande [cite: 19]
        Order myOrder = new Order(101);

        // 2. Création et attachement des observateurs [cite: 20]
        OrderObserver priceMonitor = new PriceObserver();
        OrderObserver quantityMonitor = new QuantityObserver();
        myOrder.attach(priceMonitor);
        myOrder.attach(quantityMonitor);

        System.out.println("=== Simulation E-Commerce ===");
        System.out.println("Etat initial : " + myOrder);

        // 3. Simulation d'ajouts d'articles
        double[] itemsToBuy = {50.0, 70.0, 90.0, 10.0, 15.0, 5.0};

        for (int i = 0; i < itemsToBuy.length; i++) {
            System.out.println("\n-> Ajout de l'article " + (i + 1) + " (" + itemsToBuy[i] + "$)");
            myOrder.addItem(itemsToBuy[i]);
            System.out.println(myOrder);
        }
    }
}