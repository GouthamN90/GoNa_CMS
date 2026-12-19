package com.gona.app.facade;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.gona.app.data.NavigationBarData;
import com.gona.app.data.NavigationNodesData;
import com.gona.app.data.PageableData;
import com.gona.app.data.PageableNavbarData;
import com.gona.app.data.PageableNavnodeData;
import com.gona.app.data.SortBy;
import com.gona.app.data.SortOrder;
import com.gona.app.form.ChildNodeAssignmentForm;
import com.gona.app.form.NavigationBarForm;
import com.gona.app.form.NavigationNodeForm;
import com.gona.app.model.cms.CMSNavigationBar;
import com.gona.app.model.cms.CMSNavigationNode;
import com.gona.app.populator.NaviagtionMenuPopulator;
import com.gona.app.services.CMSNavigationMenuService;

import tools.jackson.databind.ObjectMapper;

@Component
public class CMSNavigationMenuFacade {
	
	@Autowired
	private CMSNavigationMenuService cmsNavigationMenuService;
	
	@Autowired
	private NaviagtionMenuPopulator naviagtionMenuPopulator;
	
	@Autowired
	private ObjectMapper objectMapper;

	public PageableNavbarData getNavbarListingData(int pageNum, int pageSize, String sortBy, String sortDir,
			String searchQuery) {
		Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) 
                ? Sort.by(sortBy).ascending() 
                : Sort.by(sortBy).descending();
    
		final Pageable pageable = PageRequest.of(pageNum, pageSize, sort);
		Page<CMSNavigationBar> pageableNavbar = null;
		if (StringUtils.isNotBlank(searchQuery)) {
			pageableNavbar = cmsNavigationMenuService.getNavigationBars(pageable, searchQuery);
		} else {
			pageableNavbar = cmsNavigationMenuService.getNavigationBars(pageable);
		}
		final List<NavigationBarData> navbarList = naviagtionMenuPopulator.populateNavbarListingPageData(pageableNavbar.getContent());
		final PageableData pageableData = new PageableData(pageNum, pageableNavbar.getTotalPages(), pageableNavbar.getTotalElements(), pageSize, SortBy.valueOf(sortBy), SortOrder.valueOf(sortDir));
		return new PageableNavbarData(pageableData, navbarList);
	}

	public PageableNavnodeData getNavnodeListingData(int pageNum, int pageSize, String sortBy, String sortDir,
			String searchQuery, String status) {
		Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) 
                ? Sort.by(sortBy).ascending() 
                : Sort.by(sortBy).descending();
    
		final Pageable pageable = PageRequest.of(pageNum, pageSize, sort);
		Page<CMSNavigationNode> pageableNavnodes = null;
		if (StringUtils.isNotBlank(searchQuery) || StringUtils.isNotBlank(status)) {
			pageableNavnodes = cmsNavigationMenuService.getNavigationNodes(pageable, searchQuery, status);
		} else {
			pageableNavnodes = cmsNavigationMenuService.getNavigationNodes(pageable);
		}
		final List<NavigationNodesData> navNodes = naviagtionMenuPopulator.populateNavnodesListingPageData(pageableNavnodes.getContent());
		final PageableData pageableData = new PageableData(pageNum, pageableNavnodes.getTotalPages(), pageableNavnodes.getTotalElements(), pageSize, SortBy.valueOf(sortBy), SortOrder.valueOf(sortDir));
		return new PageableNavnodeData(pageableData, navNodes);
	}

	public String saveNavbar(final NavigationBarForm navigationBarForm) {
		final CMSNavigationBar cmsNavigationBar = cmsNavigationMenuService.getNavigationBarForUid(navigationBarForm.getUid());
		if (cmsNavigationBar != null) {
			cmsNavigationBar.setName(navigationBarForm.getName());
			cmsNavigationMenuService.saveNavigationBar(cmsNavigationBar);
			return cmsNavigationBar.getUid();
		} else {
			final CMSNavigationBar newNavigationBar = new CMSNavigationBar();
			newNavigationBar.setName(navigationBarForm.getName());
			newNavigationBar.setUid(navigationBarForm.getUid());
			cmsNavigationMenuService.saveNavigationBar(newNavigationBar);
			return newNavigationBar.getUid();
		}
	}

	public String saveNavNode(final NavigationNodeForm navigationNodeForm) {
		final CMSNavigationNode cmsNavigationNode = cmsNavigationMenuService.getNavigationNodeForUid(navigationNodeForm.getUid());
		if (cmsNavigationNode != null) {
			populateNavnode(navigationNodeForm, cmsNavigationNode);
			cmsNavigationMenuService.saveNavigationNode(cmsNavigationNode);
			return cmsNavigationNode.getUid();
		} else {
			final CMSNavigationNode newNavigationNode = new CMSNavigationNode();
			newNavigationNode.setUid(navigationNodeForm.getUid());
			populateNavnode(navigationNodeForm, newNavigationNode);
			cmsNavigationMenuService.saveNavigationNode(newNavigationNode);
			return newNavigationNode.getUid();
		}
	}
	
	private void populateNavnode(final NavigationNodeForm navigationNodeForm, final CMSNavigationNode cmsNavigationNode) {
		cmsNavigationNode.setName(navigationNodeForm.getName());
		cmsNavigationNode.setApprovalStatus(navigationNodeForm.getApprovalStatus());
		cmsNavigationNode.setLink(navigationNodeForm.getLink());
		cmsNavigationNode.setThumbnailImg(navigationNodeForm.getThumbnailImg());
	}
	
	public String getNavMenu(final String uid, final String mode) {
		final CMSNavigationBar navBar = getNavigationBarForUid(uid);
		final NavigationBarData navbarData = new NavigationBarData();
		naviagtionMenuPopulator.populate(navBar, navbarData, mode);
		return convertObjectToJsonData(navbarData);
	}
	
	private CMSNavigationBar getNavigationBarForUid(final String uid) {
		final CMSNavigationBar navBar = cmsNavigationMenuService.getNavigationBarForUid(uid);
		if (navBar == null) {
			throw new IllegalArgumentException("Navigation Bar not found for uid: " + uid);
		}
		return navBar;
	}
	
	private CMSNavigationNode getNavigationNodeForUid(final String uid) {
		final CMSNavigationNode navNode = cmsNavigationMenuService.getNavigationNodeForUid(uid);
		if (navNode == null) {
			throw new IllegalArgumentException("Navigation Node not found for uid: " + uid);
		}
		return navNode;
	}
	
	private String convertObjectToJsonData(final NavigationBarData navBarData) {
		if (navBarData != null) {
			try {
				return objectMapper.writeValueAsString(navBarData);
			} catch (Exception e) {
				//TODO add proper logging
				e.printStackTrace();
			}
		}
		return StringUtils.EMPTY;
	}
	
	public NavigationBarData getNavBar(final String uid) {
		final CMSNavigationBar navBar = getNavigationBarForUid(uid);
		final NavigationBarData navbarData = new NavigationBarData();
		naviagtionMenuPopulator.populateNavBarDetails(navBar, navbarData);
		return navbarData;
	}
	
	public NavigationNodesData getNavnode(final String uid) {
		final CMSNavigationNode navNode = getNavigationNodeForUid(uid);
		final NavigationNodesData navnodeData = new NavigationNodesData();
		naviagtionMenuPopulator.populateNavnodeDetails(navNode, navnodeData);
		return navnodeData;
	}

	public void deleteNavbar(final String uid) {
		cmsNavigationMenuService.deleteNavigationBar(uid);
		
	}

	public void deleteNavnode(final String uid) {
		cmsNavigationMenuService.deleteNavigationNode(uid);
		
	}

	public void assignChildNodes(final ChildNodeAssignmentForm childNodeAssignmentForm) {
		if (StringUtils.isNotBlank(childNodeAssignmentForm.getParentNodeUid())) {
			final CMSNavigationNode parentNode = getNavigationNodeForUid(childNodeAssignmentForm.getParentNodeUid());
			final List<CMSNavigationNode> childNodes = getChiledNodesByUids(childNodeAssignmentForm.getChildNodeUids());
			assignChildNodesToParent(parentNode, childNodes);
		} else if (StringUtils.isNotBlank(childNodeAssignmentForm.getParentNavBarUid())) {
			final CMSNavigationBar parentNavBar = getNavigationBarForUid(childNodeAssignmentForm.getParentNavBarUid());
			final List<CMSNavigationNode> childNodes = getChiledNodesByUids(childNodeAssignmentForm.getChildNodeUids());
			assignChildNodesToNavbar(parentNavBar, childNodes);
		}
		
	}
	
	private void assignChildNodesToNavbar(final CMSNavigationBar parentNavBar, final List<CMSNavigationNode> childNodes) {
		List<CMSNavigationNode> nodesToAssign = new ArrayList<>();
		List<CMSNavigationNode> existingChildNodes = parentNavBar.getNavnodes();
		nodesToAssign.addAll(existingChildNodes);
		nodesToAssign.addAll(childNodes);
		parentNavBar.setNavnodes(nodesToAssign);
		cmsNavigationMenuService.saveNavigationBar(parentNavBar);
	}

	private void assignChildNodesToParent(final CMSNavigationNode parentNode, final List<CMSNavigationNode> childNodes) {
		List<CMSNavigationNode> nodesToAssign = new ArrayList<>();
		List<CMSNavigationNode> existingChildNodes = parentNode.getChildNavNodes();
		nodesToAssign.addAll(existingChildNodes);
		nodesToAssign.addAll(childNodes);
		parentNode.setChildNavNodes(nodesToAssign);
		cmsNavigationMenuService.saveNavigationNode(parentNode);
	}

	private List<CMSNavigationNode> getChiledNodesByUids(final List<String> childNodeUids) {
		final List<CMSNavigationNode> childNodes = cmsNavigationMenuService.getNavigationNodesByUids(childNodeUids);
		if (CollectionUtils.isEmpty(childNodes)) {
			throw new IllegalArgumentException("No valid child nodes found for the provided UIDs.");
		}
		return childNodes;
	}

	public void unassignChildNode(final String parentNavBarUid, final String parentNodeUid, final String childUid) {
		
		final CMSNavigationNode childNodeToRemove = cmsNavigationMenuService.getNavigationNodeForUid(childUid);
		if (childNodeToRemove == null) {
			throw new IllegalArgumentException("Child Navigation Node not found for uid: " + childUid);
		}
		
		if (StringUtils.isNotBlank(parentNodeUid)) {
			final CMSNavigationNode parentNode = getNavigationNodeForUid(parentNodeUid);
			if (parentNode.getChildNavNodes().contains(childNodeToRemove)) {
				parentNode.removeChildNavNode(childNodeToRemove);
				cmsNavigationMenuService.saveNavigationNode(parentNode);
				cmsNavigationMenuService.saveNavigationNode(childNodeToRemove);
			} else {
				throw new IllegalArgumentException("The specified child node is not assigned to the given parent node.");
			}
			
		} else if (StringUtils.isNotBlank(parentNavBarUid)) {
			final CMSNavigationBar parentNavBar = getNavigationBarForUid(parentNavBarUid);
			if (parentNavBar.getNavnodes().contains(childNodeToRemove)) {
				parentNavBar.removeNavnode(childNodeToRemove);
				cmsNavigationMenuService.saveNavigationBar(parentNavBar);
				cmsNavigationMenuService.saveNavigationNode(childNodeToRemove);
			} else {
				throw new IllegalArgumentException("The specified child node is not assigned to the given parent navigation bar.");
			}
		} else {
			throw new IllegalArgumentException("Either parentNodeUid or parentNavBarUid must be provided.");
		}
		
	}
	
	public List<NavigationNodesData> getParentlessNavnodes(String searchQuery) {
		List<CMSNavigationNode> parentlessNodes = cmsNavigationMenuService.getParentlessNavNodesBySearchQuery(searchQuery);
		if (CollectionUtils.isEmpty(parentlessNodes)) {
			return Collections.emptyList();
		}
		List<NavigationNodesData> parentlessNodeDataList = new ArrayList<>();
		parentlessNodes.forEach(node -> {
			final NavigationNodesData target = new NavigationNodesData();
			target.setUid(node.getUid());
			target.setName(node.getName());
			parentlessNodeDataList.add(target);
		});
		return parentlessNodeDataList;
	}

	@Transactional
	public void reorderChildNodes(String parentNavBarUid, String parentNodeUid, int fromIndex, int toIndex) {
		List<CMSNavigationNode> navnodes = null;
		if (StringUtils.isNotBlank(parentNodeUid)) {
			final CMSNavigationNode parentNode = getNavigationNodeForUid(parentNodeUid);
			navnodes = parentNode.getChildNavNodes();
			
		} else if (StringUtils.isNotBlank(parentNavBarUid)) {
			final CMSNavigationBar parentNavBar = getNavigationBarForUid(parentNavBarUid);
			navnodes = parentNavBar.getNavnodes();
		}
		
		if (navnodes == null) {
			throw new IllegalArgumentException("No child nodes found.");
		}
		
		if (fromIndex < 0 || fromIndex >= navnodes.size() || 
	            toIndex < 0 || toIndex >= navnodes.size()) {
            throw new IllegalArgumentException("Index out of bounds");
        }
		
		CMSNavigationNode movedNode = navnodes.remove(fromIndex);
		navnodes.add(toIndex, movedNode);
	}

}
