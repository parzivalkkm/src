// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanDescriptionCache.java

package ch.qos.logback.core.joran.util.beans;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package ch.qos.logback.core.joran.util.beans:
//            BeanDescriptionFactory, BeanDescription

public class BeanDescriptionCache extends ContextAwareBase
{

    public BeanDescriptionCache(Context context)
    {
        classToBeanDescription = new HashMap();
        setContext(context);
    }

    private BeanDescriptionFactory getBeanDescriptionFactory()
    {
        if(beanDescriptionFactory == null)
            beanDescriptionFactory = new BeanDescriptionFactory(getContext());
        return beanDescriptionFactory;
    }

    public BeanDescription getBeanDescription(Class clazz)
    {
        if(!classToBeanDescription.containsKey(clazz))
        {
            BeanDescription beanDescription = getBeanDescriptionFactory().create(clazz);
            classToBeanDescription.put(clazz, beanDescription);
        }
        return (BeanDescription)classToBeanDescription.get(clazz);
    }

    private Map classToBeanDescription;
    private BeanDescriptionFactory beanDescriptionFactory;
}
