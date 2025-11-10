// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldPropertySeed.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;
import java.lang.annotation.Annotation;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            PropertySeed, ClassInfoImpl

class FieldPropertySeed
    implements PropertySeed
{

    FieldPropertySeed(ClassInfoImpl classInfo, Object field)
    {
        parent = classInfo;
        this.field = field;
    }

    public Annotation readAnnotation(Class a)
    {
        return parent.reader().getFieldAnnotation(a, field, this);
    }

    public boolean hasAnnotation(Class annotationType)
    {
        return parent.reader().hasFieldAnnotation(annotationType, field);
    }

    public String getName()
    {
        return parent.nav().getFieldName(field);
    }

    public Object getRawType()
    {
        return parent.nav().getFieldType(field);
    }

    public Locatable getUpstream()
    {
        return parent;
    }

    public Location getLocation()
    {
        return parent.nav().getFieldLocation(field);
    }

    protected final Object field;
    private ClassInfoImpl parent;
}
