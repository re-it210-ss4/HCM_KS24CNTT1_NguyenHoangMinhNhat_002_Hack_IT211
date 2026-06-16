package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.repository;

import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity.GamingGear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GamingGearRepository extends JpaRepository<GamingGear, Long> {
}
