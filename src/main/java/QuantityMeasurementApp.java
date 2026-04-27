import java.util.Objects;

public class QuantityMeasurementApp {

    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");
            if (unit == null) throw new IllegalArgumentException("Unit cannot be null");
            this.value = value;
            this.unit = unit;
        }

        public Length add(Length that) {
            return add(that, this.unit);
        }

        public Length add(Length that, LengthUnit targetUnit) {
            if (that == null || targetUnit == null) throw new IllegalArgumentException("Null input");
            double sumInBase = this.unit.convertToBaseUnit(this.value) + that.unit.convertToBaseUnit(that.value);
            double finalValue = targetUnit.convertFromBaseUnit(sumInBase);
            return new Length(finalValue, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Length that = (Length) obj;
            return Math.abs(this.unit.convertToBaseUnit(this.value) - that.unit.convertToBaseUnit(that.value)) < 1e-3;
        }

        @Override public int hashCode() { return Objects.hash(unit.convertToBaseUnit(value)); }
        @Override public String toString() { return String.format("%.2f %s", value, unit); }
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null || !Double.isFinite(value)) throw new IllegalArgumentException("Invalid args");
        return target.convertFromBaseUnit(source.convertToBaseUnit(value));
    }
}