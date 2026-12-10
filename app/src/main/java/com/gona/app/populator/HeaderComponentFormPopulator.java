package com.gona.app.populator;

import org.springframework.stereotype.Component;

import com.gona.app.form.ComponentForm;
import com.gona.app.form.HeaderComponentForm;
import com.gona.app.model.cms.CMSComponent;
import com.gona.app.model.cms.HeaderComponent;

@Component
public class HeaderComponentFormPopulator implements ComponentFormPopulator<HeaderComponent, HeaderComponentForm>{

	@Override
	public HeaderComponentForm populate(CMSComponent component) {
		final HeaderComponentForm target = new HeaderComponentForm();
		final HeaderComponent source = (HeaderComponent) component;
		populate(component, target);
		target.setImageUrl(source.getImageUrl());
        target.setTagLine(source.getTagLine());
        target.setNavbarUid(source.getNavbarUid());
        target.setNavbarColor(source.getNavbarColor());
        target.setFont(source.getFont());
        target.setFontSize(source.getFontSize());
        target.setFontColor(source.getFontColor());
        return target;
	}

	@Override
	public void populate(ComponentForm componentForm, CMSComponent component) {
		final HeaderComponentForm target = (HeaderComponentForm) componentForm;
		final HeaderComponent source = (HeaderComponent) component;
		target.setImageUrl(source.getImageUrl());
        target.setTagLine(source.getTagLine());
        target.setNavbarUid(source.getNavbarUid());
        target.setNavbarColor(source.getNavbarColor());
        target.setFont(source.getFont());
        target.setFontSize(source.getFontSize());
        target.setFontColor(source.getFontColor());
	}

}
