package com.gona.app.facade;

import java.util.Map;

import com.gona.app.form.BannerComponentForm;
import com.gona.app.form.ComponentForm;
import com.gona.app.form.HeaderComponentForm;
import com.gona.app.model.cms.BannerComponent;
import com.gona.app.model.cms.HeaderComponent;

public class ComponentEntityTypeMapper {
	
	public static final Map<String, String> ENTITY_JSPFORM_MAP = Map.of(
	        BannerComponent.class.getSimpleName(), "banner-component-form",
	        HeaderComponent.class.getSimpleName(), "header-component-form"
	);
	
	public static final Map<String, ComponentForm> ENTITY_FORMOBJECT_MAP = Map.of(
	        BannerComponent.class.getSimpleName(), new BannerComponentForm(),
	        HeaderComponent.class.getSimpleName(), new HeaderComponentForm()
	);
	
	public static final Map<String, String> ENTITY_POPULATOR_MAP = Map.of(
			BannerComponent.class.getSimpleName(), "bannerComponentFormPopulator",
			HeaderComponent.class.getSimpleName(), "headerComponentFormPopulator"
	);

}
