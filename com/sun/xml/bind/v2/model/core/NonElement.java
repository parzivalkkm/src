// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonElement.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.WellKnownNamespace;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            TypeInfo

public interface NonElement
    extends TypeInfo
{

    public abstract QName getTypeName();

    public abstract boolean isSimpleType();

    public static final QName ANYTYPE_NAME = new QName("http://www.w3.org/2001/XMLSchema", "anyType");

}
