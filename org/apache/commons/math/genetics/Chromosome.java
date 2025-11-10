// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Chromosome.java

package org.apache.commons.math.genetics;

import java.util.Iterator;

// Referenced classes of package org.apache.commons.math.genetics:
//            Fitness, Population

public abstract class Chromosome
    implements Comparable, Fitness
{

    public Chromosome()
    {
        fitness = 4.9406564584124654E-324D;
    }

    public double getFitness()
    {
        if(fitness == 4.9406564584124654E-324D)
            fitness = fitness();
        return fitness;
    }

    public int compareTo(Chromosome another)
    {
        return Double.valueOf(getFitness()).compareTo(Double.valueOf(another.getFitness()));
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

    private double fitness;
}
