// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeElementPropertyInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.ElementPropertyInfo;
import java.util.Collection;
import java.util.List;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimePropertyInfo

public interface RuntimeElementPropertyInfo
    extends ElementPropertyInfo, RuntimePropertyInfo
{

    public abstract Collection ref();

    public abstract List getTypes();
}
