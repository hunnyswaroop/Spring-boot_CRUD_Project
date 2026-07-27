package io.github.hunnyswaroop.creatorstore.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.aspectj.bridge.IMessage;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    @Id // putting a constraint at the field level id in hibernate to make id as PK in our db
    @GeneratedValue(strategy = GenerationType.IDENTITY) //telling our db to generate a value with maintaining a proper sequence, automatically for the id's which can act as PK for ID
    private Long  id; //unique identifier

    @NotBlank(message = "Please Provide Product Name")
    @Column (nullable = false)
    private String name;

    private String description;

    private String category;

    @NotNull(message = "Stock Quantity is required")
    @Min(value = 0, message = "Stock Cannot be Greater than Zero!")
    @Column (name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0" , inclusive = false, message = "Price must be greater than zero!")
    @Column (nullable = false)
    private BigDecimal price;

    //TODO: Relations

    @JsonIgnore //make sure that whenever we fetch a product we are not getting all the orders associated with it
    @OneToMany(mappedBy = "product")
    private List<OrderItem> orderItems;




}
