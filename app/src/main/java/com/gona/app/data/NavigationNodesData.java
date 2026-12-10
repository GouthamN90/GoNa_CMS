package com.gona.app.data;

import java.util.List;

import com.gona.app.model.ApprovalStatus;

public class NavigationNodesData {
	
	private String uid;
	private String name;
	private String link;
    private ApprovalStatus approvalStatus;
    private List<NavigationNodesData> childNodes;
    private String thumbnailImg;
    private NavigationNodesData parentNode;
    private NavigationBarData parentNavbar;
    
	public String getUid() {
		return uid;
	}
	
	public void setUid(String uid) {
		this.uid = uid;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getLink() {
		return link;
	}
	
	public void setLink(String link) {
		this.link = link;
	}
	
	public ApprovalStatus getApprovalStatus() {
		return approvalStatus;
	}
	
	public void setApprovalStatus(ApprovalStatus approvalStatus) {
		this.approvalStatus = approvalStatus;
	}
	
	public List<NavigationNodesData> getChildNodes() {
		return childNodes;
	}
	
	public void setChildNodes(List<NavigationNodesData> childNodes) {
		this.childNodes = childNodes;
	}

	public String getThumbnailImg() {
		return thumbnailImg;
	}

	public void setThumbnailImg(String thumbnailImg) {
		this.thumbnailImg = thumbnailImg;
	}

	public NavigationNodesData getParentNode() {
		return parentNode;
	}

	public void setParentNode(NavigationNodesData parentNode) {
		this.parentNode = parentNode;
	}

	public NavigationBarData getParentNavbar() {
		return parentNavbar;
	}

	public void setParentNavbar(NavigationBarData parentNavbar) {
		this.parentNavbar = parentNavbar;
	}
	
}
