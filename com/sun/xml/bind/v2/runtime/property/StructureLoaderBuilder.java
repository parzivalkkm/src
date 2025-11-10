// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StructureLoaderBuilder.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.v2.util.QNameMap;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            UnmarshallerChain

public interface StructureLoaderBuilder
{

    public abstract void buildChildElementUnmarshallers(UnmarshallerChain unmarshallerchain, QNameMap qnamemap);

    public static final QName TEXT_HANDLER = new QName("\0", "text");
    public static final QName CATCH_ALL = new QName("\0", "catchAll");

}
