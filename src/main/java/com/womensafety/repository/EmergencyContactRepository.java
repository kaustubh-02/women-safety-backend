package com.womensafety.repository;

import com.womensafety.entity.EmergencyContact;
import com.womensafety.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmergencyContactRepository extends JpaRepository<EmergencyContact, Long> {
    List<EmergencyContact> findByUser(User user);
}
