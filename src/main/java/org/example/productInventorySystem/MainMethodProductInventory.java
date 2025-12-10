package org.example.productInventorySystem;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;


import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class MainMethodProductInventory {
public static void main(String[] args) {



    StandardServiceRegistry registry= new StandardServiceRegistryBuilder()
            .configure("hibernate.cfg.xml")
            .build();

    SessionFactory sessionFactory= new MetadataSources(registry)
            .buildMetadata()
            .buildSessionFactory();
    ProductEntity productEntity= new ProductEntity();

    Session session= sessionFactory.openSession();
    Scanner productScanner= new Scanner(System.in);
    while (true) {
        System.out.println("****************************Starting Application*********************");
        System.out.println("Hey what you want to do :");
        System.out.println("1.Inset new product");
        System.out.println("2.Fetch product by product Id");
        System.out.println("3.Update product Quantity");
        System.out.println("4.Delete product by product id");
        System.out.println("5.HQl");
        System.out.println("6.Exit");

        System.out.println("Please type your response on  below line");
        int choise = productScanner.nextInt();
        System.out.println("You chose option : " + choise);

        {
            switch (choise) {
                case 1:// 1. insert product
                    try {

                        System.out.println("Enter product Id: ");
                        productEntity.setProductId(productScanner.nextInt());
                        productScanner.nextLine(); // consume leftover newline

                        System.out.println("Enter product name: ");
                        productEntity.setProductName(productScanner.nextLine());

                        System.out.println("Enter product category: ");
                        productEntity.setProductCategory(productScanner.nextLine());

                        System.out.println("Enter product price: ");
                        productEntity.setProductPrice(productScanner.nextDouble());

                        System.out.println("Enter product quantity: ");
                        productEntity.setProductQuantity(productScanner.nextInt());

                        Transaction tx = session.beginTransaction();
                        session.persist(productEntity);
                        tx.commit();

                        System.out.println("Product added successful");
                        break;
                    } catch (Exception exception) {

                        System.out.println("Error: Something wrong...Product nod added");
                        System.out.println(exception);
                        break;
                    }


                case 2: // 2 Fetch product by id
                    System.out.println("Enter product id  which product you want to see :");
                    int productId = productScanner.nextInt();
                    productEntity = session.get(ProductEntity.class, productId);
                    if (Objects.nonNull(productEntity)) {
                        System.out.println("product Id: " + productEntity.getProductId());
                        System.out.println(" product name: " + productEntity.getProductName());
                        System.out.println(" product category: " + productEntity.getProductCategory());
                        System.out.println(" product price: " + productEntity.getProductPrice());
                        System.out.println(" product quantity: " + productEntity.getProductQuantity());
                    } else {
                        System.out.println("Sorry...Product not found");
                    }
                    break;

                case 3://3. Update product quantity
                    try {

                        System.out.println("Enter product Id which quantity to be updated: ");
                        int productUpdatedId = productScanner.nextInt();
                        productEntity = session.get(ProductEntity.class, productUpdatedId);
                        productScanner.nextLine();

                        System.out.println("Enter Updated product quantity number: ");
                        productEntity.setProductQuantity(productScanner.nextInt());

                        Transaction tx = session.beginTransaction();
                        session.merge(productEntity);
                        tx.commit();

                        System.out.println("Product Updated successful");
                        break;
                    } catch (Exception exception) {

                        System.out.println("Error: Something wrong...Product not updated");
                        System.out.println(exception);
                        break;
                    }


                case 4://4.Delete product by id
                    try {

                        System.out.println("Enter product Id which quantity to be deleted: ");
                        int productUpdatedId = productScanner.nextInt();
                        productEntity = session.get(ProductEntity.class, productUpdatedId);

                        Transaction tx = session.beginTransaction();
                        session.delete(productEntity);
                        tx.commit();

                        System.out.println("Product deleted successfully");
                        break;
                    } catch (Exception exception) {

                        System.out.println("Error: Something wrong...Product not deleted");
                        System.out.println(exception);
                        break;
                    }


                case 5:// HQl
                    System.out.println("*********Entering in HQl...********");
            //        String string="from ProductEntity pe where pe.productName = 'iphone'"; // hardcoded value
                    String pN = "iphone";
                    String hql="from ProductEntity pe where pe.productName = :pName";
                    Query<ProductEntity> query=session.createQuery(hql,ProductEntity.class);
                    query.setParameter("pName", pN);// dynamic value
                    List<ProductEntity>pe=query.getResultList();
                    for (ProductEntity p:pe){
                        System.out.println("ProductName :"+p.getProductName()+" Productprice:"+p.getProductPrice());
                    }

                    break;
                case 6:// Exit
                    System.out.println("Exiting Product Inventory System...");

                    if (session.isOpen()) session.close();
                    if (!sessionFactory.isClosed()) sessionFactory.close();
                    productScanner.close();

                    System.out.println("✅ All resources closed. Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice, please try again!");
            }
        }
    }

}
}
