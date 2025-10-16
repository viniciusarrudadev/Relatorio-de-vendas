package ListaDeVendas;

public class Products {
    private String productName;
    private Integer quantitySold;
    private Double productPrice;

    public Products(String productName, Integer quantitySold, Double productPrice){
        this.productName=productName;
        this.quantitySold=quantitySold;
        this.productPrice=productPrice;

    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(Integer quantitySold) {
        this.quantitySold = quantitySold;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }


}
