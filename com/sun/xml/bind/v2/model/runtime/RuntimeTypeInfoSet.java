// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeTypeInfoSet.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.TypeInfoSet;
import java.lang.reflect.Type;
import java.util.Map;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElement, RuntimeElementInfo

public interface RuntimeTypeInfoSet
    extends TypeInfoSet
{

    public abstract Map arrays();

    public abstract Map beans();

    public abstract Map builtins();

    public abstract Map enums();

    public abstract RuntimeNonElement getTypeInfo(Type type);

    public abstract RuntimeNonElement getAnyTypeInfo();

    public abstract RuntimeNonElement getClassInfo(Class class1);

    public abstract RuntimeElementInfo getElementInfo(Class class1, QName qname);

    public abstract Map getElementMappings(Class class1);

    public abstract Iterable getAllElements();
}
