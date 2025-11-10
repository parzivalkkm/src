// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ref.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.impl.ModelBuilderI;
import com.sun.xml.bind.v2.model.nav.Navigator;
import javax.xml.bind.annotation.XmlList;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            Adapter

public final class Ref
{

    public Ref(Object type)
    {
        this(type, null, false);
    }

    public Ref(Object type, Adapter adapter, boolean valueList)
    {
        this.adapter = adapter;
        if(adapter != null)
            type = adapter.defaultType;
        this.type = type;
        this.valueList = valueList;
    }

    public Ref(ModelBuilderI builder, Object type, XmlJavaTypeAdapter xjta, XmlList xl)
    {
        this(builder.getReader(), builder.getNavigator(), type, xjta, xl);
    }

    public Ref(AnnotationReader reader, Navigator nav, Object type, XmlJavaTypeAdapter xjta, XmlList xl)
    {
        Adapter adapter = null;
        if(xjta != null)
        {
            adapter = new Adapter(xjta, reader, nav);
            type = adapter.defaultType;
        }
        this.type = type;
        this.adapter = adapter;
        valueList = xl != null;
    }

    public final Object type;
    public final Adapter adapter;
    public final boolean valueList;
}
