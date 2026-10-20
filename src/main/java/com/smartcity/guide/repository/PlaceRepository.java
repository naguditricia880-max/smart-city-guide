package com.smartcity.guide.repository;

import com.smartcity.guide.model.Place;
import com.smartcity.guide.model.PlaceCategory;
import java.util.List;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PlaceRepository extends JpaRepository<Place, Long> {
    boolean existsByCityIgnoreCase(@NonNull String city);

    @Query("""
            SELECT p FROM Place p
            WHERE (:category IS NULL OR p.category = :category)
              AND (:location IS NULL OR :location = ''
                   OR LOWER(p.city) LIKE LOWER(CONCAT('%', :location, '%'))
                   OR LOWER(p.address) LIKE LOWER(CONCAT('%', :location, '%')))
            ORDER BY p.name
            """)
    List<Place> search(
            @Nullable @Param("category") PlaceCategory category,
            @NonNull @Param("location") String location);
}
