package com.REY.King_cliff.Repository;

import com.REY.King_cliff.Entity.ChangePassword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChangePasswordRepo extends JpaRepository<ChangePassword, Long> {
}
