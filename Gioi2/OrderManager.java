package Ss13Rikke.Gioi2;

import java.util.ArrayList;

public class OrderManager implements Manage<Order> {
    private ArrayList<Order> productList;

    public OrderManager(ArrayList<Order> productList) {
        this.productList = productList;
    }

    public ArrayList<Order> getProductList() {
        return productList;
    }

    public void setProductList(ArrayList<Order> productList) {
        this.productList = productList;
    }

    @Override
    public void add(Order item) {
        productList.add(new Order(item.getMaDH(),item.getNameKH()));
        System.out.println("Thêm đơn hàng thành công");
    }

    @Override
    public void update(int index, Order item) {
        if(index >= 0 && index < productList.size()) {
            productList.set(index,item);
            System.out.println("Cập nhật đơn hàng thành công");
        } else {
            System.out.println("Vị trí index không đúng");
        }
    }

    @Override
    public void delete(int index) {
        if(index >= 0 && index < productList.size()) {
            Order removed = productList.remove(index);
            System.out.println("Xóa đơn hàng:"+removed.getMaDH());
        } else {
            System.out.println("Vị trí index không đúng");
        }
    }

    @Override
    public void display() {
        if(productList.isEmpty()) {
            System.out.println("Danh sách trống");
        }
        int i = 0;
        for(Order o : productList) {
        System.out.println("Số Index: "+ i +"| Mã đơn hàng: "+ o.getMaDH()+"| Tên khách hàng: "+o.getNameKH());
        i++;
        }
    }

}
