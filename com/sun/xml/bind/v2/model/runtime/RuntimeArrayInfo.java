// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeArrayInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.ArrayInfo;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElement

public interface RuntimeArrayInfo
    extends ArrayInfo, RuntimeNonElement
{

    public abstract Class getType();

    public abstract RuntimeNonElement getItemType();
}
