package com.womensafety.repository;

import com.womensafety.entity.SOSAlert;
import com.womensafety.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// FIX: Sirf createdAt wale methods rakhe - timestamp wale hata diye
public interface SOSAlertRepository extends JpaRepository<SOSAlert, Long> {
    List<SOSAlert> findByUserOrderByCreatedAtDesc(User user);
    List<SOSAlert> findAllByOrderByCreatedAtDesc();
}
