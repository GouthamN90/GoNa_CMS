package com.gona.app.services;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gona.app.model.ApprovalStatus;
import com.gona.app.model.cms.CMSNavigationBar;
import com.gona.app.model.cms.CMSNavigationNode;
import com.gona.app.repository.CMSNavigationBarRepository;
import com.gona.app.repository.CMSNavigationNodeRepository;


@Service
public class CMSNavigationMenuService {
	
	@Autowired
	private CMSNavigationBarRepository cmsnavigationBarRepository;
	
	@Autowired
	private CMSNavigationNodeRepository cmsnavigationNodeRepository;

	public Page<CMSNavigationBar> getNavigationBars(Pageable pageable, String searchQuery) {
		return cmsnavigationBarRepository.findNavBars(pageable, searchQuery);
	}

	public Page<CMSNavigationNode> getNavigationNodes(Pageable pageable, String searchQuery, String status) {
		return cmsnavigationNodeRepository.findNavNodes(pageable, searchQuery, StringUtils.isNotBlank(status) ? Enum.valueOf(ApprovalStatus.class, status) : null);
	}

	public Page<CMSNavigationBar> getNavigationBars(Pageable pageable) {
		return cmsnavigationBarRepository.findAll(pageable);
	}

	public Page<CMSNavigationNode> getNavigationNodes(Pageable pageable) {
		return cmsnavigationNodeRepository.findAll(pageable);
	}

	public CMSNavigationBar getNavigationBarForUid(String uid) {
		return cmsnavigationBarRepository.findByUid(uid);
	}

	public void saveNavigationBar(final CMSNavigationBar navigationBar) {
		cmsnavigationBarRepository.save(navigationBar);
	}
	
	public CMSNavigationNode getNavigationNodeForUid(String uid) {
		return cmsnavigationNodeRepository.findByUid(uid);
	}
	
	public void saveNavigationNode(final CMSNavigationNode navigationNode) {
		cmsnavigationNodeRepository.save(navigationNode);
	}

	public void deleteNavigationBar(final String uid) {
		cmsnavigationBarRepository.deleteById(uid);
	}

	public void deleteNavigationNode(final String uid) {
		cmsnavigationNodeRepository.deleteById(uid);
	}

	public List<CMSNavigationNode> getNavigationNodesByUids(List<String> childNodeUids) {
		return cmsnavigationNodeRepository.findParentlessNodes(childNodeUids);
	}
	
	public List<CMSNavigationNode> getParentlessNavNodesBySearchQuery(String searchQuery) {
		return cmsnavigationNodeRepository.findParentlessNodes(searchQuery);
	}

}
