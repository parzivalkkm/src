// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumLeafInfo.java

package com.sun.xml.bind.v2.model.core;


// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            LeafInfo, NonElement

public interface EnumLeafInfo
    extends LeafInfo
{

    public abstract Object getClazz();

    public abstract NonElement getBaseType();

    public abstract Iterable getConstants();
}
