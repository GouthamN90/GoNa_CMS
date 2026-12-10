package com.gona.app.data;

import java.util.List;

public class NavigationBarData {
	
	private String uid;
	private String name;
	private List<NavigationNodesData> nodes;
	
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
	public List<NavigationNodesData> getNodes() {
		return nodes;
	}
	public void setNodes(List<NavigationNodesData> nodes) {
		this.nodes = nodes;
	}
	
}
