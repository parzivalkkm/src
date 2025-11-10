// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CrossoverPolicy.java

package org.apache.commons.math3.genetics;

import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.genetics:
//            Chromosome, ChromosomePair

public interface CrossoverPolicy
{

    public abstract ChromosomePair crossover(Chromosome chromosome, Chromosome chromosome1)
        throws MathIllegalArgumentException;
}
