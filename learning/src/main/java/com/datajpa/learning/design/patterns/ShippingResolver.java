package com.datajpa.learning.design.patterns;

import com.datajpa.learning.design.solid.ShippingPolicy;
import java.util.Map;
import java.util.Objects;

// Factory-like selection of existing strategies, not creation on every call.
public final class ShippingResolver {
    public enum Type { STANDARD, EXPRESS }
    private final Map<Type, ShippingPolicy> policies;

    public ShippingResolver(Map<Type, ShippingPolicy> policies) {
        this.policies = Map.copyOf(policies);
    }

    public ShippingPolicy resolve(Type type) {
        ShippingPolicy policy = policies.get(Objects.requireNonNull(type));
        if (policy == null) throw new IllegalArgumentException("Unsupported shipping type: " + type);
        return policy;
    }
}
