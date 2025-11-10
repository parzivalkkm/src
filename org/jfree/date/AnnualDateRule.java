// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnualDateRule.java

package org.jfree.date;


// Referenced classes of package org.jfree.date:
//            SerialDate

public abstract class AnnualDateRule
    implements Cloneable
{

    protected AnnualDateRule()
    {
    }

    public abstract SerialDate getDate(int i);

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }
}
