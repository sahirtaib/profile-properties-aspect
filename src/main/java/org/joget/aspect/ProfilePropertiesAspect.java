package org.joget.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

import java.util.Map;
import java.util.HashMap;
import java.util.Properties;

import org.joget.commons.util.DynamicDataSourceManager;
import org.joget.commons.util.LogUtil;

@Aspect
public class ProfilePropertiesAspect {

    private static final Map<String, Properties> propertiesCache = new HashMap<>();

    @Pointcut("execution(public static java.util.Properties org.joget.commons.util.DynamicDataSourceManager.getProfileProperties())")
    public void getProfilePropertiesMethod() {
    }

    @Around("getProfilePropertiesMethod()")
    public Object getProfilePropertiesMethodAround(ProceedingJoinPoint pjp) throws Throwable {
        String cacheKey = DynamicDataSourceManager.getCacheKey(DynamicDataSourceManager.DATASOURCE_FILE);
        Properties properties = null;

        synchronized (propertiesCache) {
            if (propertiesCache.containsKey(cacheKey)) {
                // LogUtil.info(getClass().getName(), "Fetching properties from static cache for key: " + cacheKey);
                properties = propertiesCache.get(cacheKey);
            } else {
                // LogUtil.info(getClass().getName(), "Cache miss, proceeding to load properties from file for key: " + cacheKey);
                properties = DynamicDataSourceManager.loadProfileProperties();

                if (properties != null) {
                    propertiesCache.put(cacheKey, properties);
                    // LogUtil.info(getClass().getName(), "Stored properties in static cache for key: " + cacheKey);
                }
            }
        }

        return properties;
    }
}
