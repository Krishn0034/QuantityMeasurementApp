@Test
public void testVolumeEquality_LitreToMillilitre() {
    Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
    Quantity<VolumeUnit> ml = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
    assertEquals(litre, ml); // 1 L == 1000 mL
}

@Test
public void testVolumeEquality_LitreToGallon() {
    Quantity<VolumeUnit> litre = new Quantity<>(3.78541, VolumeUnit.LITRE);
    Quantity<VolumeUnit> gallon = new Quantity<>(1.0, VolumeUnit.GALLON);
    assertEquals(litre, gallon); // 3.78541 L == 1 Gallon
}

@Test
public void testVolumeAddition_LitreAndMillilitre() {
    Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
    Quantity<VolumeUnit> ml = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
    // Result should be 2.0 Litres
    Quantity<VolumeUnit> result = litre.add(ml, VolumeUnit.LITRE);
    assertEquals(new Quantity<>(2.0, VolumeUnit.LITRE), result);
}

@Test
public void testIncompatibility_VolumeVsLength() {
    Quantity<VolumeUnit> volume = new Quantity<>(1.0, VolumeUnit.LITRE);
    Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
    // Comparison should return false due to category mismatch
    assertNotEquals(volume, length);
}