package com.gona.app.data;

import java.util.List;

public class PageableNavbarData {
	
	PageableData pageableData;
	
	List<NavigationBarData> navbarList;
	
	public PageableNavbarData(PageableData pageableData, List<NavigationBarData> navbarList) {
		super();
		this.pageableData = pageableData;
		this.navbarList = navbarList;
	}

	public PageableData getPageableData() {
		return pageableData;
	}

	public void setPageableData(PageableData pageableData) {
		this.pageableData = pageableData;
	}

	public List<NavigationBarData> getNavbarList() {
		return navbarList;
	}

	public void setNavbarList(List<NavigationBarData> navbarList) {
		this.navbarList = navbarList;
	}
}
