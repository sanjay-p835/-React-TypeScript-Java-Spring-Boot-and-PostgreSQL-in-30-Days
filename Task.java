import java.util.ArrayList;
import java.util.List;
class Product{
    int id,stock;
    String name;
    double price;
    Product(int id,String name,double price,int stock){
        this.id=id;
        this.name=name;
        this.price=price;
        this.stock=stock;
    }
    @Override 
    public String toString(){
        return "\n{Product id :"+id+"\tProduct name : "+name+"\tPrice : "+price+"\tStock : "+stock+"}";
    }
}
class ProductService{
    List<Product> products=new ArrayList<>();
    public void addProduct(Product prod){
        try{
            products.add(prod);
            System.out.println("Product Added");
        }
        catch(Exception e){
            System.out.println(e.toString());
            System.out.println("InValid details!\nPlease check and add valid inputs...");
        }
    }
    public List<Product> listProducts(){
        return products;
    }
    public Product findById(int id) {
        for(Product prod:products){
            if(prod.id==id){
                return prod;
            }
        }
        System.out.println("There is no such product");
        return null;
    }
}

public class Task{
    public static void main(String[] args) {
        ProductService prod=new ProductService();
        prod.addProduct(new Product(1,"Bread",56.00,4));
        prod.addProduct(new Product(2,"Milk packet",76.00,10));
        prod.addProduct(new Product(3,"Jam",156.00,10));
        System.out.println("Available Products :"+prod.listProducts());
        System.out.println("Finding Product of Id 3: "+prod.findById(3));
    }
}
