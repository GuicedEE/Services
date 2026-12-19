// SPDX-License-Identifier: Apache-2.0
package verification;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

public class Mapping {
    public record Order(String code, int units) {}
    public record Line(String item, int units) {}

    @Mapper
    public interface OrderMapper {
        @org.mapstruct.Mapping(source = "code", target = "item")
        Line line(Order order);
    }

    public static void main(String[] args) {
        OrderMapper mapper = Mappers.getMapper(OrderMapper.class);
        if (!new Line("notebook", 3).equals(mapper.line(new Order("notebook", 3))) || mapper.line(null) != null) {
            throw new AssertionError("Generated order mapping did not preserve the item, quantity or null input");
        }
        System.out.println("mapping OK");
    }
}
