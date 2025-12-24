package music.persistence.normal.repository;

import music.domain.ListenRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IListenRecordRepository extends JpaRepository<ListenRecord,String> {
}
