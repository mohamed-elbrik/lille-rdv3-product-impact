package com.zenika;

import java.math.BigDecimal;

public record ProductImpact(
    BigDecimal co2KgEquivalent,
    BigDecimal waterUseLiter,
    BigDecimal fossilResourcesUseMJ
) {}
