package com.codivora.education.eventsourcingsnapshots.repository;

import com.codivora.education.eventsourcingsnapshots.entity.AccountEvent;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountEventRepository extends JpaRepository<AccountEvent, Long> {

  List<AccountEvent> findByAccountIdOrderBySequenceNumberAsc(String accountId);

  List<AccountEvent> findByAccountIdAndSequenceNumberGreaterThanOrderBySequenceNumberAsc(
      String accountId, long sequenceNumber);

  long countByAccountId(String accountId);

  @Query("select max(e.sequenceNumber) from AccountEvent e where e.accountId = :accountId")
  Optional<Long> findMaxSequenceNumber(@Param("accountId") String accountId);
}
