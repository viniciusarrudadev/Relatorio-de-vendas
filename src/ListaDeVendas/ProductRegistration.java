package ListaDeVendas;
import java.util.Scanner;
import java.util.List;

public class ProductRegistration{

    public static void registerProduct(List<Products>list,Scanner sc) {

        System.out.println("Qual a quantidade de vendas que irá ser cadastrada? ");
        int quantity = sc.nextInt();
        sc.nextLine();
        quantity = ValidateData.NullValidator(sc, quantity);
        registerSales(list,sc,quantity);

    }

    public static void registerSales(List<Products> list, Scanner sc, int quantity) {

        for(int i=0;i<quantity;i++){
            System.out.println("Cadastro da "+(i+1)+"ª venda: ");
            System.out.println("#NOME DO PRODUTO: ");
            String productName = sc.nextLine();
            System.out.println("#QUANTIDADE VENDIDA: ");
            Integer quantitySold = sc.nextInt();
            sc.nextLine();
            System.out.println("#PREÇO DO PRODUTO: ");
            Double productPrice = sc.nextDouble();
            sc.nextLine();
            Products product = new Products(productName,quantitySold,productPrice);
            list.add(product);
        }
    }
}
