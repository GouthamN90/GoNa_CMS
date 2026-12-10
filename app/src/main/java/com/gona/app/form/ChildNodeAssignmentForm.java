package com.gona.app.form;

import java.util.List;

public class ChildNodeAssignmentForm {
	
	private String parentNavBarUid;
	private String parentNodeUid;
	private List<String> childNodeUids;
	
	public String getParentNavBarUid() {
		return parentNavBarUid;
	}
	
	public void setParentNavBarUid(String parentNavBarUid) {
		this.parentNavBarUid = parentNavBarUid;
	}
	
	public String getParentNodeUid() {
		return parentNodeUid;
	}
	
	public void setParentNodeUid(String parentNodeUid) {
		this.parentNodeUid = parentNodeUid;
	}
	
	public List<String> getChildNodeUids() {
		return childNodeUids;
	}
	
	public void setChildNodeUids(List<String> childNodeUids) {
		this.childNodeUids = childNodeUids;
	}
}
