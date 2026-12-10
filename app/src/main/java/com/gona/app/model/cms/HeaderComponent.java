package com.gona.app.model.cms;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "header_components")
@DiscriminatorValue("HEADER")
public class HeaderComponent extends CMSComponent {

	private String imageUrl;
    private String tagLine;
    private String navbarUid;
    private String navbarColor;
    private String font;
    private String fontSize;
    private String fontColor;
    
	public HeaderComponent() {
		super();
	}
	
	public String getImageUrl() {
		return imageUrl;
	}


	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}


	public String getTagLine() {
		return tagLine;
	}


	public void setTagLine(String tagLine) {
		this.tagLine = tagLine;
	}

	public String getNavbarUid() {
		return navbarUid;
	}

	public void setNavbarUid(String navbarUid) {
		this.navbarUid = navbarUid;
	}

	public String getNavbarColor() {
		return navbarColor;
	}

	public void setNavbarColor(String navbarColor) {
		this.navbarColor = navbarColor;
	}

	public String getFont() {
		return font;
	}

	public void setFont(String font) {
		this.font = font;
	}

	public String getFontSize() {
		return fontSize;
	}

	public void setFontSize(String fontSize) {
		this.fontSize = fontSize;
	}

	public String getFontColor() {
		return fontColor;
	}

	public void setFontColor(String fontColor) {
		this.fontColor = fontColor;
	}
	
}
