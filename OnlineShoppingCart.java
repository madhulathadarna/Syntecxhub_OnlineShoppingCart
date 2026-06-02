import java.util.*;
class Product 
{

    String productId;
    String productName;
    double price;
    Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
}

public class OnlineShoppingCart 
{
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Product> products = new ArrayList<>();
    static HashMap<String, Integer> cart = new HashMap<>();
    public static void main(String[] args) 
    {
        loadProducts();
        int choice = 0;
        do {
            try {
                System.out.println("\n=================================");
                System.out.println("      ONLINE SHOPPING CART");
                System.out.println("=================================");

                System.out.println("1. View Products");
                System.out.println("2. Add Item To Cart");
                System.out.println("3. View Cart");
                System.out.println("4. Update Quantity");
                System.out.println("5. Remove Item From Cart");
                System.out.println("6. Generate Bill");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        viewProducts();
                        break;

                    case 2:
                        addToCart();
                        break;

                    case 3:
                        viewCart();
                        break;

                    case 4:
                        updateQuantity();
                        break;

                    case 5:
                        removeItem();
                        break;

                    case 6:
                        generateBill();
                        break;

                    case 7:
                        System.out.println("Thank You For Shopping!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } 
            catch (Exception e) 
            {
                System.out.println("Invalid Input!");
                sc.nextLine();
            }
        } while (choice != 7);
    }
    // Load Products
    static void loadProducts() 
    {
        products.add(new Product("P101", "Laptop", 50000));
        products.add(new Product("P102", "Mouse", 500));
        products.add(new Product("P103", "Keyboard", 1200));
        products.add(new Product("P104", "Headphones", 2000));
        products.add(new Product("P105", "Pendrive", 800));
    }
    // View Products
    static void viewProducts() 
    {
        System.out.println("\n========== PRODUCTS ==========");
        for (Product p : products) 
        {
            System.out.println(p.productId + " | " + p.productName + " | Rs." + p.price);
        }
    }
    // Add Item To Cart
    static void addToCart() 
    {
        sc.nextLine();
        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();
        Product product = findProduct(productId);
        if (product == null) 
        {
            System.out.println("Product Not Found!");
            return;
        }
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        if (quantity <= 0) 
        {
            System.out.println("Quantity Must Be Greater Than 0");
            return;
        }
        cart.put(productId,cart.getOrDefault(productId, 0) + quantity);
        System.out.println("Item Added To Cart Successfully!");
    }
    // View Cart
    static void viewCart() 
    {
        if (cart.isEmpty()) 
        {
            System.out.println("Cart Is Empty!");
            return;
        }
        System.out.println("\n========== CART ==========");
        double total = 0;
        for (String productId : cart.keySet()) 
        {
            Product product = findProduct(productId);
            int quantity = cart.get(productId);
            double subtotal = product.price * quantity;
            total += subtotal;
            System.out.println(product.productName
                            + " | Qty: " + quantity
                            + " | Rs." + subtotal);
        }
        System.out.println("---------------------------");
        System.out.println("Current Total: Rs." + total);
    }
    // Update Quantity
    static void updateQuantity() 
    {
        if (cart.isEmpty()) 
        {
            System.out.println("Cart Is Empty!");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();
        if (!cart.containsKey(productId)) 
        {
            System.out.println("Item Not Found In Cart!");
            return;
        }
        System.out.print("Enter New Quantity: ");
        int quantity = sc.nextInt();
        if (quantity <= 0) 
        {
            System.out.println("Quantity Must Be Greater Than 0");
            return;
        }
        cart.put(productId, quantity);
        System.out.println("Quantity Updated Successfully!");
    }
    // Remove Item
    static void removeItem() 
    {
        if (cart.isEmpty()) 
        {
            System.out.println("Cart Is Empty!");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Product ID To Remove: ");
        String productId = sc.nextLine();
        if (cart.containsKey(productId)) 
        {

            cart.remove(productId);
            System.out.println("Item Removed Successfully!");

        } 
        else 
        {
            System.out.println("Item Not Found In Cart!");
        }
    }
    // Generate Bill
    static void generateBill() 
    {
        if (cart.isEmpty()) 
        {
            System.out.println("Cart Is Empty!");
            return;
        }
        System.out.println("\n========== FINAL BILL ==========");
        double grandTotal = 0;
        for (String productId : cart.keySet()) 
        {
            Product product = findProduct(productId);
            int quantity = cart.get(productId);
            double subtotal = product.price * quantity;
            grandTotal += subtotal;
            System.out.println(product.productName
                            + " | Qty: " + quantity
                            + " | Rs." + subtotal);
        }
        System.out.println("--------------------------------");
        System.out.println("Grand Total: Rs." + grandTotal);
        System.out.println("Thank You For Shopping!");
    }
    // Find Product
    static Product findProduct(String productId) 
    {
        for (Product p : products) 
        {
            if (p.productId.equalsIgnoreCase(productId)) 
            {
                return p;
            }
        }
        return null;
    }
}