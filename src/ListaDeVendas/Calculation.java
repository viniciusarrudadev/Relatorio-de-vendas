package ListaDeVendas;

import java.util.List;

public class Calculation {
    public static double TotalValue(List<Products> list) {
        double totalValue = 0.0;
       for(int i=0;i<list.size();i++){
           double totalIndividual = list.get(i).getProductPrice()*list.get(i).getQuantitySold();
           totalValue+=totalIndividual;
       }
        return totalValue;
    }

    public static Double TotalMedia(List<Products> list) {
        double totalMedia = 0.0;
        for (int i = 0; i < list.size(); i++) {
            totalMedia = TotalValue(list)/ list.size();
        }
        return totalMedia;
    }

    public static String MoreExpensive(List<Products> list) {
        int moreExpensive = 0;
        String productMoreExpensive = null;
        for (int i = 0; i < list.size(); i++) {
            double productPrice = list.get(i).getProductPrice();
            if (productPrice > moreExpensive) {
                productMoreExpensive = list.get(i).getProductName() + "(R$"
                        + String.format("%.2f", productPrice) + ")";
            }
        }
        return productMoreExpensive;
    }

    public static String Cheaper(List<Products> list) {
        double moreCheap =Double.MAX_VALUE;
        String productMoreCheap = null;
        for (int i = 0; i < list.size(); i++) {
            double productPrice = list.get(i).getProductPrice();
            if(productPrice<moreCheap){
                moreCheap=productPrice;
                productMoreCheap = list.get(i).getProductName() + "(R$"
                        + String.format("%.2f", productPrice) + ")";
            }
        }
        return productMoreCheap;
    }
}
