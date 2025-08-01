package in.ac.kce.icecreamorder.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IceCream {
    String name;
    Integer quantity;
    Integer price;

}
