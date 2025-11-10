// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Chromosome.java

package org.apache.commons.math3.genetics;

import java.util.Iterator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            Fitness, Population

public abstract class Chromosome
    implements Comparable, Fitness
{

    public Chromosome()
    {
        fitness = (-1.0D / 0.0D);
    }

    public double getFitness()
    {
        if(fitness == (-1.0D / 0.0D))
            fitness = fitness();
        return fitness;
    }

    public int compareTo(Chromosome another)
    {
        return Double.compare(getFitness(), another.getFitness());
    }

    protected boolean isSame(Chromosome another)
    {
        return false;
    }

    protected Chromosome findSameChromosome(Population population)
    {
        for(Iterator i$ = population.iterator(); i$.hasNext();)
        {
            Chromosome anotherChr = (Chromosome)i$.next();
            if(isSame(anotherChr))
                return anotherChr;
        }

        return null;
    }

    public void searchForFitnessUpdate(Population population)
    {
        Chromosome sameChromosome = findSameChromosome(population);
        if(sameChromosome != null)
            fitness = sameChromosome.getFitness();
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((Chromosome)x0);
    }

    private static final double NO_FITNESS = (-1.0D / 0.0D);
    private double fitness;
}
