package ListaDeVendas;
import java.util.List;
public class ProductReport {
    public static void productReport(List<Products>list){
        System.out.println("=======================");
        System.out.println("RELATÓRIO DE VENDAS: ");
        System.out.println("\n=======================");

        System.out.println("🛒 TOTAL DE VENDAS: "+ Calculation.TotalValue(list));
        System.out.println("💰 PRODUTO MAIS CARO: "+Calculation.MoreExpensive(list));
        System.out.println("💰 PRODUTO MAIS BARATO: "+Calculation.Cheaper(list));
        System.out.printf("🧠 MÉDIA DE VALOR POR VENDA: %.2f",Calculation.TotalMedia(list));
    }
}
