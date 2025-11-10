// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutationPolicy.java

package org.apache.commons.math.genetics;


// Referenced classes of package org.apache.commons.math.genetics:
//            Chromosome

public interface MutationPolicy
{

    public abstract Chromosome mutate(Chromosome chromosome);
}
