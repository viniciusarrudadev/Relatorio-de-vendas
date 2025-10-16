package ListaDeVendas;

import java.util.Scanner;

public class ValidateData {
    public static Integer NullValidator(Scanner sc, int quantity) {
        while (quantity <= 0) {
            System.out.println("Quantidade inválida, digite novamente! ");
            quantity = sc.nextInt();
            sc.nextLine();
        }
        return quantity;
    }
}
