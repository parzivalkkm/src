// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitModelDataForComplexProperty.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.util.PropertySetter;
import ch.qos.logback.core.util.AggregationType;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            ImplicitModelData

public class ImplicitModelDataForComplexProperty extends ImplicitModelData
{

    public ImplicitModelDataForComplexProperty(PropertySetter parentBean, AggregationType aggregationType, String propertyName)
    {
        super(parentBean, aggregationType, propertyName);
    }

    public Object getNestedComplexProperty()
    {
        return nestedComplexProperty;
    }

    public void setNestedComplexProperty(Object nestedComplexProperty)
    {
        this.nestedComplexProperty = nestedComplexProperty;
    }

    private Object nestedComplexProperty;
}
