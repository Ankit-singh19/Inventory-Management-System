package inventory;
import java.util.Scanner;

public class InventorySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n=== Inventory Management Menu ===");
            System.out.println("1. Add Perishable Item");
            System.out.println("2. Add Non-Perishable Item");
            System.out.println("3. Add Stock");
            System.out.println("4. Remove Stock");
            System.out.println("5. Show Details");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String pName = sc.nextLine();

                    System.out.print("Enter ID: ");
                    int pId = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int pQty = sc.nextInt();

                    PerishableItem p = new PerishableItem(pName, pId, pQty);
                    DBHelper.insertItem(p, "Perishable");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String npName = sc.nextLine();

                    System.out.print("Enter ID: ");
                    int npId = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int npQty = sc.nextInt();

                    NonPerishableItem np = new NonPerishableItem(npName, npId, npQty);
                    DBHelper.insertItem(np, "NonPerishable");
                    break;

                case 3:
                    System.out.print("Enter Item ID: ");
                    int aId = sc.nextInt();
                    Item addItem = DBHelper.getItem(aId);

                    if (addItem != null) {
                        System.out.print("Enter quantity to add: ");
                        addItem.addStock(sc.nextInt());
                    } else {
                        System.out.println("Item Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Item ID: ");
                    int rId = sc.nextInt();
                    Item remItem = DBHelper.getItem(rId);

                    if (remItem != null) {
                        System.out.print("Enter qty to remove: ");
                        remItem.removeStock(sc.nextInt());
                    } else {
                        System.out.println("Item Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Item ID: ");
                    int dId = sc.nextInt();
                    Item det = DBHelper.getItem(dId);

                    if (det != null)
                        det.showDetails();
                    else
                        System.out.println("Item Not Found!");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
