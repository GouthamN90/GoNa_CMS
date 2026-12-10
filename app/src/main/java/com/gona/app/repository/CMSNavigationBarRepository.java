package com.gona.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gona.app.model.cms.CMSNavigationBar;

@Repository
public interface CMSNavigationBarRepository extends JpaRepository<CMSNavigationBar, String> {

	CMSNavigationBar findByUid(String uid);

	@Query("SELECT n FROM CMSNavigationBar n WHERE " +
	           "(:search IS NULL OR :search = '' OR " +
	           " LOWER(n.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
	           " LOWER(n.uid) LIKE LOWER(CONCAT('%', :search, '%'))) ")
	Page<CMSNavigationBar> findNavBars(Pageable pageable, @Param("search") final String search);

}
