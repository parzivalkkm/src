// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeReferencePropertyInfo.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.ReferencePropertyInfo;
import java.util.Set;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimePropertyInfo

public interface RuntimeReferencePropertyInfo
    extends ReferencePropertyInfo, RuntimePropertyInfo
{

    public abstract Set getElements();
}
