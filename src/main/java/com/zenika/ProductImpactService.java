package com.zenika;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;

@Named
@ApplicationScoped
public class ProductImpactService {

    @Inject
    @RestClient
    ProductCompositionService productCompositionService;

    @Inject
    EntityManager em;

    private static final BigDecimal oneThousand = new BigDecimal("1000");

    public ProductImpact evaluate(String productId) {
        ProductComposition productComposition = productCompositionService.getProductComposition(productId);
        List<MaterialImpactEntity> materialImpactsPerKg = em.createQuery("from MaterialImpactEntity", MaterialImpactEntity.class).getResultList();

        return evaluate(productComposition, materialImpactsPerKg);
    }

    private ProductImpact evaluate(ProductComposition productComposition, List<MaterialImpactEntity> materialImpactsPerKg) {
        BigDecimal co2KgEquivalent = BigDecimal.ZERO;
        BigDecimal waterUseLiter = BigDecimal.ZERO;
        BigDecimal fossilResourcesUseMJ = BigDecimal.ZERO;

        for (Material material : productComposition.materials()) {
            MaterialImpactEntity materialImpactPerKg = materialImpactsPerKg.stream()
                .filter(m -> Objects.equals(material.id(), m.materialId))
                .findAny()
                .orElseThrow(() -> new RuntimeException("no material impact found for material [" + material + "]"));

            co2KgEquivalent = co2KgEquivalent.add(materialImpactPerKg.co2KgEquivalent.multiply(material.weightInGram()).divide(oneThousand));
            waterUseLiter = waterUseLiter.add(materialImpactPerKg.waterUseLiter.multiply(material.weightInGram()).divide(oneThousand));
            fossilResourcesUseMJ = fossilResourcesUseMJ.add(materialImpactPerKg.fossilResourcesUseMJ.multiply(material.weightInGram()).divide(oneThousand));

            if ("STEEL".equals(material.id())) {
                fossilResourcesUseMJ = fossilResourcesUseMJ.add(new BigDecimal(50));
            }
        }

        return new ProductImpact(co2KgEquivalent, waterUseLiter, fossilResourcesUseMJ);
    }
}
