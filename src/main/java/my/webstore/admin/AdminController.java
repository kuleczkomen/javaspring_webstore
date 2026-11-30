package my.webstore.admin;

import lombok.AllArgsConstructor;
import my.webstore.order.Order;
import my.webstore.product.Product;
import my.webstore.http.request.admin.AdminLoginRequest;
import my.webstore.http.request.admin.AdminRegisterRequest;
import my.webstore.http.response.UserResponseForAdmin;
import my.webstore.order.OrderService;
import my.webstore.product.ProductService;
import my.webstore.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class AdminController {

    private final AdminService service;
    private final UserService userService;
    private final OrderService ordersService;
    private final ProductService productService;


    /* login and register */
    @PostMapping("/login")
    public ResponseEntity<?> loginAdmin(@RequestBody AdminLoginRequest request) {
        return service.loginAdmin(request);
    }

    @PostMapping("/register")
    public void registerAdmin(@RequestBody AdminRegisterRequest request) {
        service.registerAdmin(request);
    }

    /* users */
    @GetMapping("/users")
    public List<UserResponseForAdmin> getUsers() {
        return service.getUsers();
    }

    /* orders */
    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getOrders() {
        return new ResponseEntity<>(ordersService.getOrders(), HttpStatus.OK);
    }

    /* products - all non-GET methods */

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product) {
        productService.addProduct(product);
    }

    @DeleteMapping("/products/{prodId}")
    public void deleteProduct(@PathVariable int prodId) {
        productService.deleteProduct(prodId);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product) {
        productService.updateProduct(product);
    }


}
