package com.gona.app.form;

import com.gona.app.model.ApprovalStatus;

import jakarta.validation.constraints.NotBlank;

public class NavigationNodeForm {
	
	@NotBlank(message = "UID is required")
	private String uid;

	@NotBlank(message = "name is required")
    private String name;
	
	private String link;
	
    private ApprovalStatus approvalStatus;
    
    private String thumbnailImg;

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

	public String getThumbnailImg() {
		return thumbnailImg;
	}

	public void setThumbnailImg(String thumbnailImg) {
		this.thumbnailImg = thumbnailImg;
	}
	
}
