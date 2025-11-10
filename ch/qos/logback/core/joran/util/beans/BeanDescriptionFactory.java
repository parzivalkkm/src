// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanDescriptionFactory.java

package ch.qos.logback.core.joran.util.beans;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package ch.qos.logback.core.joran.util.beans:
//            BeanUtil, BeanDescription

public class BeanDescriptionFactory extends ContextAwareBase
{

    BeanDescriptionFactory(Context context)
    {
        setContext(context);
    }

    public BeanDescription create(Class clazz)
    {
        Map propertyNameToGetter = new HashMap();
        Map propertyNameToSetter = new HashMap();
        Map propertyNameToAdder = new HashMap();
        Method methods[] = clazz.getMethods();
        Method amethod[] = methods;
        int i = amethod.length;
        for(int j = 0; j < i; j++)
        {
            Method method = amethod[j];
            if(method.isBridge())
                continue;
            String propertyName;
            if(BeanUtil.isGetter(method))
            {
                propertyName = BeanUtil.getPropertyName(method);
                Method oldGetter = (Method)propertyNameToGetter.put(propertyName, method);
                if(oldGetter == null)
                    continue;
                if(oldGetter.getName().startsWith("is"))
                    propertyNameToGetter.put(propertyName, oldGetter);
                String message = String.format("Class '%s' contains multiple getters for the same property '%s'.", new Object[] {
                    clazz.getCanonicalName(), propertyName
                });
                addWarn(message);
                continue;
            }
            if(BeanUtil.isSetter(method))
            {
                propertyName = BeanUtil.getPropertyName(method);
                Method oldSetter = (Method)propertyNameToSetter.put(propertyName, method);
                if(oldSetter != null)
                {
                    String message = String.format("Class '%s' contains multiple setters for the same property '%s'.", new Object[] {
                        clazz.getCanonicalName(), propertyName
                    });
                    addWarn(message);
                }
                continue;
            }
            if(!BeanUtil.isAdder(method))
                continue;
            propertyName = BeanUtil.getPropertyName(method);
            Method oldAdder = (Method)propertyNameToAdder.put(propertyName, method);
            if(oldAdder != null)
            {
                String message = String.format("Class '%s' contains multiple adders for the same property '%s'.", new Object[] {
                    clazz.getCanonicalName(), propertyName
                });
                addWarn(message);
            }
        }

        return new BeanDescription(clazz, propertyNameToGetter, propertyNameToSetter, propertyNameToAdder);
    }
}
