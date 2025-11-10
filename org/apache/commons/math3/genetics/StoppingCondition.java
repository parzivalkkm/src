// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StoppingCondition.java

package org.apache.commons.math3.genetics;


// Referenced classes of package org.apache.commons.math3.genetics:
//            Population

public interface StoppingCondition
{

    public abstract boolean isSatisfied(Population population);
}
