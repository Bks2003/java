package Service.Product;
import Model.Product;

import java.util.HashMap;
import java.util.Map;
public class ProductService implements ProductServiceInterface {
    private final Map<Integer,Product> productMap=new HashMap<>();
    private static ProductService productinstance;

    public ProductService() {

    }

    public static ProductServiceInterface getInstance() {
        if(productinstance==null)
        {
            productinstance=new ProductService();
        }
        return productinstance;
    }

    @Override
    public void addProduct(Product p) {
        if(!productMap.containsKey(p.getId()))
        {
            productMap.put(p.getId(),p);

        }
        else{
            Product temp=productMap.get(p.getId());
            temp.setStock(temp.getStock()+p.getStock());
        }
        System.out.println("Product["+p.getId()+"] "+p.getProductName()+" addded");
    }
    public Product getProduct(int id){
        return productMap.get(id);
    }

    @Override
    public boolean reduceQuantity(int id, int quantity) {
        Product product=productMap.get(id);
        if(product.getStock()-quantity<0)
        {
            System.out.println(product.getStock()+" stock available");
            return false;
        }
        product.setStock(product.getStock()-quantity);
        return true;
    }
}
