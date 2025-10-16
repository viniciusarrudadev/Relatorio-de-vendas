package ListaDeVendas;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Products> list = new ArrayList<>();
        System.out.println(" ======================= ");
        System.out.print("   RELATORIO DE VENDAS! ");
        System.out.println("\n ======================= ");

        System.out.println();
        ProductRegistration.registerProduct(list,sc);
        ProductReport.productReport(list);
        sc.close();
    }
}