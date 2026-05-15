package com.coffee_shop.domain.model;

import com.coffee_shop.domain.model.vo.EmployeeNameVO;
import com.coffee_shop.domain.model.vo.PurchaseDetailVO;
import com.coffee_shop.domain.model.vo.PurchaseIdVO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Purchase {
    private final PurchaseIdVO purchaseIdVO;
    private final EmployeeNameVO employeeName;
    private final LocalDateTime localDateTime;
    private Set<PurchaseDetailVO> purchaseDetailVOS;

    private Purchase(PurchaseIdVO purchaseIdVO, EmployeeNameVO employeeName, Set<PurchaseDetailVO> purchaseDetailVOS, LocalDateTime localDateTime) {
        this.purchaseIdVO = purchaseIdVO;
        this.employeeName = employeeName;
        this.purchaseDetailVOS = purchaseDetailVOS;
        this.localDateTime = localDateTime;
    }

    public static Purchase create(String employeeName) {
        return new Purchase(new PurchaseIdVO(UUID.randomUUID()),
                new EmployeeNameVO(employeeName),
                new HashSet<>(),
                LocalDateTime.now()
        );
    }
    public static Purchase restore(UUID id, String employeeName, Set<PurchaseDetailVO> purchaseDetailVO, LocalDateTime localDateTime) {
        return new Purchase(new PurchaseIdVO(UUID.randomUUID()),
                new EmployeeNameVO(employeeName),
                new HashSet<>(purchaseDetailVO),
                localDateTime
        );
    }
    public void addProduct(Product product, Integer quantity) {
        if(product.getQuantity() < quantity)
            throw new RuntimeException("The quantity of product must be less than or equal to the current quantity, received: " + quantity);
        purchaseDetailVOS.add(new PurchaseDetailVO(product.getId(), product.getPrice(), quantity));
    }
    public final Double getTotal() {
        return purchaseDetailVOS.stream()
                .map(PurchaseDetailVO::sum)
                .reduce(BigDecimal.ZERO.doubleValue(), Double::sum);
    }
    public Set<PurchaseDetailVO> getPurchaseDetailVOS() {
        return purchaseDetailVOS;
    }

    public UUID getPurchaseIdVO() {
        return purchaseIdVO.getId();
    }

    public String getEmployeeName() {
        return employeeName.getValue();
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
}
