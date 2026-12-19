// SPDX-License-Identifier: Apache-2.0
package verification;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.HibernateValidator;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

public class Validation {
    public record Item(@NotBlank String code) {}

    public static void main(String[] args) {
        try (var factory = jakarta.validation.Validation.byProvider(HibernateValidator.class).configure()
                .accessorFactory(org.hibernate.accessor.AccessorFactory.reflection())
                .messageInterpolator(new ParameterMessageInterpolator()).buildValidatorFactory()) {
            var validator = factory.getValidator();
            var violations = validator.validate(new Item(" "));
            if (violations.size() != 1 || !violations.iterator().next().getPropertyPath().toString().equals("code")) {
                throw new AssertionError("Expected one code violation: " + violations);
            }
            if (!validator.validate(new Item("A42")).isEmpty()) throw new AssertionError("Valid item rejected");
        }
        System.out.println("validation OK");
    }
}
