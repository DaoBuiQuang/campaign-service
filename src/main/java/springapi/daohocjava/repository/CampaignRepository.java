package springapi.daohocjava.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import springapi.daohocjava.model.entity.Campaign;

import java.util.UUID;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, UUID> {
    boolean existsByTitle(String title);

    @Query("""
        select c from Campaign c where (:keyword is null or :keyword = '' or c.title ilike :keyword)
        """)
    Page<Campaign> searchCampaign(@Param("keyword") String keyword, Pageable pageable);

    @Query("""
        SELECT c FROM Campaign c
        JOIN CampaignParticipant cp ON cp.campaignId = c.id
        WHERE cp.userId = :userId
        AND (
            :keyword IS NULL
            OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        """)
    Page<Campaign> getCampaignsForUser(
            @Param("keyword") String keyword,
            @Param("userId") Integer userId,
            Pageable pageable);
}
