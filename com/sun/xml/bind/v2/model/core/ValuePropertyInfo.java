// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValuePropertyInfo.java

package com.sun.xml.bind.v2.model.core;


// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            PropertyInfo, NonElementRef, Adapter

public interface ValuePropertyInfo
    extends PropertyInfo, NonElementRef
{

    public abstract Adapter getAdapter();
}
