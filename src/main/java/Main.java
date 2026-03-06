public class Main {
    public static void main(String[] args) {
        SenaInventory sena = new SenaInventory();

        sena.addProduct(new Product("SENA001", "PC All-in-One", 15, 3500000));
        sena.addProduct(new Product("SENA002", "Silla Conferencia", 100, 120000));
        sena.addProduct(new Product("SENA003", "Video Beam Epson", 5, 2800000));

        System.out.println("========== INVENTARIO INICIAL SENA ==========");
        for (Product p : sena.getProducts()) {
            System.out.println(p);
        }


        String idABuscar = "SENA001";
        Product p = sena.findProduct(idABuscar);

        if (p != null) {
            System.out.println("\n[SISTEMA] Se retiran 2 unidades de: " + p.getName());
            p.setQuantity(p.getQuantity() - 2);
        }

        System.out.println("\n========== INVENTARIO ACTUALIZADO ==========");
        for (Product item : sena.getProducts()) {
            System.out.println(item);
        }

        System.out.println("\nVALOR TOTAL ACTIVOS: $" + sena.calculateTotalInventoryValue());
    }
}