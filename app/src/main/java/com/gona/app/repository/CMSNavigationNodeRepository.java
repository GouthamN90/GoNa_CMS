package com.gona.app.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gona.app.model.ApprovalStatus;
import com.gona.app.model.cms.CMSNavigationNode;

@Repository
public interface CMSNavigationNodeRepository extends JpaRepository<CMSNavigationNode,  String> {
	
	CMSNavigationNode findByUid(String uid);

	@Query("SELECT n FROM CMSNavigationNode n WHERE " +
	           "(:search IS NULL OR :search = '' OR " +
	           " LOWER(n.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
	           " LOWER(n.uid) LIKE LOWER(CONCAT('%', :search, '%')) " +
	           "AND (:status IS NULL OR n.approvalStatus = :status)) ")
	Page<CMSNavigationNode> findNavNodes(Pageable pageable, 
			@Param("search") final String search,
            @Param("status") final ApprovalStatus status);
	
	@Query("SELECT n FROM CMSNavigationNode n WHERE n.uid IN :uids AND n.parentNavNode IS NULL AND n.navbar IS NULL")
	List<CMSNavigationNode> findParentlessNodes(List<String> uids);
	
	@Query("SELECT n FROM CMSNavigationNode n WHERE " +
	           "(:search IS NULL OR :search = '' OR " +
	           " LOWER(n.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
	           " LOWER(n.uid) LIKE LOWER(CONCAT('%', :search, '%'))) "
	           + "AND n.parentNavNode IS NULL AND n.navbar IS NULL")
	List<CMSNavigationNode> findParentlessNodes(@Param("search") final String search);

}
