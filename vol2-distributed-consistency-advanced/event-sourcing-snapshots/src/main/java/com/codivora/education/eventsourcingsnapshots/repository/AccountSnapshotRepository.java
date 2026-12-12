package com.codivora.education.eventsourcingsnapshots.repository;

import com.codivora.education.eventsourcingsnapshots.entity.AccountSnapshot;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountSnapshotRepository extends JpaRepository<AccountSnapshot, Long> {

  Optional<AccountSnapshot> findTopByAccountIdOrderBySequenceNumberAtSnapshotDesc(String accountId);

  List<AccountSnapshot> findByAccountIdOrderBySequenceNumberAtSnapshotAsc(String accountId);
}
