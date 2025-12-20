package DevHubTools.repository;

import DevHubTools.entity.DevEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DevEventRepository extends JpaRepository<DevEvent, Long> {

    // Existing queries
    @Query("SELECT e.action, COUNT(e) FROM DevEvent e GROUP BY e.action")
    List<Object[]> getActionCounts();

    @Query("SELECT COUNT(e) FROM DevEvent e WHERE e.action = ?1")
    Long countByAction(String action);

    // -------- ADVANCED FILTERING --------

    // Filter by date range
    @Query("SELECT e FROM DevEvent e WHERE e.timestamp BETWEEN :startDate AND :endDate ORDER BY e.timestamp DESC")
    List<DevEvent> findByDateRange(@Param("startDate") LocalDateTime startDate,
                                   @Param("endDate") LocalDateTime endDate);

    // Filter by developer
    List<DevEvent> findByDeveloperOrderByTimestampDesc(String developer);

    // Filter by project
    List<DevEvent> findByProjectNameOrderByTimestampDesc(String projectName);

    // Filter by action
    List<DevEvent> findByActionOrderByTimestampDesc(String action);

    // Events since date (for last N days)
    @Query("SELECT e FROM DevEvent e WHERE e.timestamp >= :since ORDER BY e.timestamp DESC")
    List<DevEvent> findEventsSince(@Param("since") LocalDateTime since);

    // -------- DASHBOARD STATISTICS --------

    // Developer statistics
    @Query("SELECT e.developer, COUNT(e) FROM DevEvent e GROUP BY e.developer ORDER BY COUNT(e) DESC")
    List<Object[]> getDeveloperStats();

    // Project statistics
    @Query("SELECT e.projectName, COUNT(e) FROM DevEvent e GROUP BY e.projectName ORDER BY COUNT(e) DESC")
    List<Object[]> getProjectStats();

    // Build success rate
    @Query("SELECT e.action, COUNT(e) FROM DevEvent e WHERE e.action IN ('BUILD_SUCCESS', 'BUILD_FAILED') GROUP BY e.action")
    List<Object[]> getBuildSuccessRate();
    List<DevEvent> findByDeveloper(String developer);


    // Events by date (for timeline charts) - FIXED FOR H2 DATABASE
    //@Query(value = "SELECT CAST(timestamp AS DATE) as event_date, COUNT(*) FROM dev_events GROUP BY CAST(timestamp AS DATE) ORDER BY event_date", nativeQuery = true)
    //List<Object[]> getEventsByDate();
}
