package com.apps.quantitymeasurement;

import java.util.Objects;

public class QuantityWeight {
    private final double value;
    private final WeightUnit unit;

    public QuantityWeight(double value, WeightUnit unit) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");
        if (unit == null) throw new IllegalArgumentException("Unit cannot be null");
        this.value = value;
        this.unit = unit;
    }

    public QuantityWeight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) throw new IllegalArgumentException("Target unit cannot be null");
        double baseValue = this.unit.convertToBaseUnit(this.value);
        return new QuantityWeight(targetUnit.convertFromBaseUnit(baseValue), targetUnit);
    }

    public QuantityWeight add(QuantityWeight that, WeightUnit targetUnit) {
        if (that == null || targetUnit == null) throw new IllegalArgumentException("Null input");
        double sumInBase = this.unit.convertToBaseUnit(this.value) + that.unit.convertToBaseUnit(that.value);
        return new QuantityWeight(targetUnit.convertFromBaseUnit(sumInBase), targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        QuantityWeight that = (QuantityWeight) obj;
        return Math.abs(this.unit.convertToBaseUnit(this.value) - that.unit.convertToBaseUnit(that.value)) < 1e-3;
    }

    @Override
    public int hashCode() {
        return Objects.hash(unit.convertToBaseUnit(value));
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit);
    }
}
public Quantity<U> subtract(Quantity<U> other) {
    return subtract(other, this.unit);
}

public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
    validateSameCategory(other);
    double diffInBase = this.unit.convertToBaseUnit(this.value) -
            other.unit.convertToBaseUnit(other.value);
    return new Quantity<>(targetUnit.convertFromBaseUnit(diffInBase), targetUnit);
}
public double divide(Quantity<U> other) {
    validateSameCategory(other);
    if (other.value == 0) throw new ArithmeticException("Division by zero");
    return this.unit.convertToBaseUnit(this.value) /
            other.unit.convertToBaseUnit(other.value);
}