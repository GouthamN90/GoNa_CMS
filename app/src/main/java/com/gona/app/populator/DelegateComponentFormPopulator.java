package com.gona.app.populator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.gona.app.facade.ComponentEntityTypeMapper;


@Component
public class DelegateComponentFormPopulator {
	
	@Autowired
    private ApplicationContext context;
	
	public ComponentFormPopulator<?, ?> getPopulator(String componentType) {
		String populatorBeanName = ComponentEntityTypeMapper.ENTITY_POPULATOR_MAP.get(componentType);
		if (populatorBeanName == null) {
			throw new IllegalArgumentException("No populator found for component type: " + componentType);
		}
		return context.getBean(populatorBeanName, ComponentFormPopulator.class);
	}

}
