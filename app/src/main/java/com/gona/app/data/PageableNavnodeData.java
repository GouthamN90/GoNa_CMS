package com.gona.app.data;

import java.util.List;

public class PageableNavnodeData {
	
	PageableData pageableData;
	
	List<NavigationNodesData> navnodesList;

	public PageableNavnodeData(PageableData pageableData, List<NavigationNodesData> navnodesList) {
		super();
		this.pageableData = pageableData;
		this.navnodesList = navnodesList;
	}

	public PageableData getPageableData() {
		return pageableData;
	}

	public void setPageableData(PageableData pageableData) {
		this.pageableData = pageableData;
	}

	public List<NavigationNodesData> getNavnodesList() {
		return navnodesList;
	}

	public void setNavnodesList(List<NavigationNodesData> navnodesList) {
		this.navnodesList = navnodesList;
	}
}
