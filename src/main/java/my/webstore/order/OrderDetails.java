package my.webstore.order;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor
public class OrderDetails {

    /*
    shouldn't it just be an Order order field?
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer prodId;
    private String title;
    private String description;
    private Integer quantity;
    private BigDecimal price;
    // image
}
