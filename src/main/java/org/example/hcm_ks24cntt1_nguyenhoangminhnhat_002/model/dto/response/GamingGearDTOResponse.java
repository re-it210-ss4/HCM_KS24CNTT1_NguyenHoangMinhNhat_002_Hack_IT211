package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.response;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity.GamingGearType;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class GamingGearDTOResponse {
    private Long id;
    private String productName;
    private String serialCode;
    private Double price;
    private GamingGearType type;
    private Boolean isDeleted;
}
