package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "gears")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GamingGear {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "serial_code")
    private String serialCode;

    @Column(name = "price")
    private Double price;
    private GamingGearType type;
    private Boolean isDeleted;
}
