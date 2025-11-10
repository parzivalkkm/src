// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomainInfo.java

package org.jfree.data;


// Referenced classes of package org.jfree.data:
//            Range

public interface DomainInfo
{

    public abstract double getDomainLowerBound(boolean flag);

    public abstract double getDomainUpperBound(boolean flag);

    public abstract Range getDomainBounds(boolean flag);
}
