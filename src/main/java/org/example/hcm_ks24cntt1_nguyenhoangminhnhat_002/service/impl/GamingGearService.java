package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.service.impl;

import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.request.GamingGearDTORequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface GamingGearService {
    List<GamingGearDTORequest> getGears ();
    Page<GamingGearDTORequest> getGearsPages(Integer page, Integer pageSize);
    GamingGearDTORequest insertGear(GamingGearDTORequest gamingGearDTORequest);
    GamingGearDTORequest updateGear(Long id, GamingGearDTORequest gamingGearDTORequest);
    GamingGearDTORequest updatePartialGear(Long id, GamingGearDTORequest gamingGearDTORequest);
    GamingGearDTORequest deleteGear(Long id);

}
