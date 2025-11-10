// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeTypeRef.java

package com.sun.xml.bind.v2.model.runtime;

import com.sun.xml.bind.v2.model.core.TypeRef;

// Referenced classes of package com.sun.xml.bind.v2.model.runtime:
//            RuntimeNonElementRef, RuntimeNonElement, RuntimePropertyInfo

public interface RuntimeTypeRef
    extends TypeRef, RuntimeNonElementRef
{

    public abstract RuntimeNonElement getTarget();

    public abstract RuntimePropertyInfo getSource();
}
