// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeMapPropertyInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.MapPropertyInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimePropertyInfo, RuntimeNonElement

public interface RuntimeMapPropertyInfo
    extends RuntimePropertyInfo, MapPropertyInfo
{

    public abstract RuntimeNonElement getKeyType();

    public abstract RuntimeNonElement getValueType();
}
