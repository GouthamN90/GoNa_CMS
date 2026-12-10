package com.gona.app.populator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import com.gona.app.constant.GoNaConstants;
import com.gona.app.data.NavigationBarData;
import com.gona.app.data.NavigationNodesData;
import com.gona.app.model.ApprovalStatus;
import com.gona.app.model.cms.CMSNavigationBar;
import com.gona.app.model.cms.CMSNavigationNode;

@Component
public class NaviagtionMenuPopulator {
	
	public void populate(final CMSNavigationBar source, final NavigationBarData target, final String mode) {
		target.setUid(source.getUid());
		target.setName(source.getName());
		
		List<ApprovalStatus> filterModes = new ArrayList<>();
		if (GoNaConstants.ONLINE_MODE.equals(mode)) {
			filterModes = Arrays.asList(ApprovalStatus.Show);
		} else if (GoNaConstants.DRAFT_MODE.equals(mode)) {
			filterModes = Arrays.asList(ApprovalStatus.Show, ApprovalStatus.PendingApproval);
		} else {
			filterModes = Arrays.asList(ApprovalStatus.Show, ApprovalStatus.PendingApproval, ApprovalStatus.Hide);
		}
		
		final List<CMSNavigationNode> nodes = source.getNavnodes();
		final List<NavigationNodesData> nodeDataList = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(nodes)) {
			populateNavNodes(nodes, nodeDataList, filterModes);
		}
		target.setNodes(nodeDataList);
	}

	private void populateNavNodes(List<CMSNavigationNode> nodes, List<NavigationNodesData> nodeDataList, List<ApprovalStatus> filterModes) {
		for (CMSNavigationNode node : nodes) {
			final NavigationNodesData target = new NavigationNodesData();
			if (filterModes.contains(node.getApprovalStatus())) {
				target.setUid(node.getUid());
				target.setName(node.getName());
				target.setLink(node.getLink());
				target.setApprovalStatus(node.getApprovalStatus());
				target.setThumbnailImg(node.getThumbnailImg());
				final List<NavigationNodesData> childNodeDataList = new ArrayList<>();
				if (CollectionUtils.isNotEmpty(node.getChildNavNodes())) {
					populateNavNodes(node.getChildNavNodes(), childNodeDataList, filterModes);
				}
				target.setChildNodes(childNodeDataList);
				nodeDataList.add(target);
			}
		}
		
	}

	public List<NavigationBarData> populateNavbarListingPageData(final List<CMSNavigationBar> navbars) {
		final List<NavigationBarData> navbarListData = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(navbars)) {
			navbars.forEach(navbar -> {
				final NavigationBarData target = new NavigationBarData();
				target.setUid(navbar.getUid());
				target.setName(navbar.getName());
				navbarListData.add(target);
			});
		}
		return navbarListData;
	}

	public List<NavigationNodesData> populateNavnodesListingPageData(final List<CMSNavigationNode> navnodes) {
		List<NavigationNodesData> navnodeListData = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(navnodes)) {
			navnodes.forEach(node -> {
				final NavigationNodesData target = new NavigationNodesData();
				target.setUid(node.getUid());
				target.setName(node.getName());
				target.setLink(node.getLink());
				target.setApprovalStatus(node.getApprovalStatus());
				target.setThumbnailImg(node.getThumbnailImg());
				navnodeListData.add(target);
			});
		}
		return navnodeListData;
	}

	public void populateNavBarDetails(final CMSNavigationBar source, final NavigationBarData target) {
		target.setUid(source.getUid());
		target.setName(source.getName());
		List<NavigationNodesData> navnodeListData = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(source.getNavnodes())) {
			source.getNavnodes().forEach(sourceNode -> {
				final NavigationNodesData targetNode = new NavigationNodesData();
				targetNode.setUid(sourceNode.getUid());
				targetNode.setName(sourceNode.getName());
				targetNode.setApprovalStatus(sourceNode.getApprovalStatus());
				targetNode.setLink(sourceNode.getLink());
				navnodeListData.add(targetNode);
			});
		}
		target.setNodes(navnodeListData);
	}
	
	public void populateNavnodeDetails(final CMSNavigationNode source, final NavigationNodesData target) {
		target.setUid(source.getUid());
		target.setName(source.getName());
		target.setLink(source.getLink());
		target.setApprovalStatus(source.getApprovalStatus());
		target.setThumbnailImg(source.getThumbnailImg());
		List<NavigationNodesData> childNodeListData = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(source.getChildNavNodes())) {
			source.getChildNavNodes().forEach(sourceNode -> {
				final NavigationNodesData targetNode = new NavigationNodesData();
				targetNode.setUid(sourceNode.getUid());
				targetNode.setName(sourceNode.getName());
				targetNode.setApprovalStatus(sourceNode.getApprovalStatus());
				targetNode.setLink(sourceNode.getLink());
				childNodeListData.add(targetNode);
			});
		}
		target.setChildNodes(childNodeListData);
		if (source.getParentNavNode() != null) {
			final NavigationNodesData parentNode = new NavigationNodesData();
			parentNode.setUid(source.getParentNavNode().getUid());
			parentNode.setName(source.getParentNavNode().getName());
			target.setParentNode(parentNode);
		}
		if (source.getNavbar() != null) {
			final NavigationBarData parentNavbar = new NavigationBarData();
			parentNavbar.setUid(source.getNavbar().getUid());
			parentNavbar.setName(source.getNavbar().getName());
			target.setParentNavbar(parentNavbar);
		}
	}
	
	

}
