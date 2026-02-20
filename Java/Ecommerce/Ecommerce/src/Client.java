import Controller.InputController;
import Service.Product.ProductServiceInterface;
import Service.Product.ProductService;

import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        InputController inputController = new InputController(ProductService.getInstance());
        Scanner sc=new Scanner(System.in);
        while (true)
        {
            String input =sc.nextLine();
            if(input.equals("exit")) System.exit(0);
            inputController.process(input);
        }
    }
}
