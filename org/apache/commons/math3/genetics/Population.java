// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Population.java

package org.apache.commons.math3.genetics;

import org.apache.commons.math3.exception.NumberIsTooLargeException;

// Referenced classes of package org.apache.commons.math3.genetics:
//            Chromosome

public interface Population
    extends Iterable
{

    public abstract int getPopulationSize();

    public abstract int getPopulationLimit();

    public abstract Population nextGeneration();

    public abstract void addChromosome(Chromosome chromosome)
        throws NumberIsTooLargeException;

    public abstract Chromosome getFittestChromosome();
}
