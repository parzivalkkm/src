// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filterable.java

package org.junit.runner.manipulation;


// Referenced classes of package org.junit.runner.manipulation:
//            NoTestsRemainException, Filter

public interface Filterable
{

    public abstract void filter(Filter filter1)
        throws NoTestsRemainException;
}
