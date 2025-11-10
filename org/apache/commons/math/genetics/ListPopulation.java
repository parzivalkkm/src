// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListPopulation.java

package org.apache.commons.math.genetics;

import java.util.*;

// Referenced classes of package org.apache.commons.math.genetics:
//            Chromosome, Population

public abstract class ListPopulation
    implements Population
{

    public ListPopulation(List chromosomes, int populationLimit)
    {
        if(chromosomes.size() > populationLimit)
            throw new IllegalArgumentException("List of chromosomes bigger than maxPopulationSize.");
        if(populationLimit < 0)
        {
            throw new IllegalArgumentException("Population limit has to be >= 0");
        } else
        {
            this.chromosomes = chromosomes;
            this.populationLimit = populationLimit;
            return;
        }
    }

    public ListPopulation(int populationLimit)
    {
        if(populationLimit < 0)
        {
            throw new IllegalArgumentException("Population limit has to be >= 0");
        } else
        {
            this.populationLimit = populationLimit;
            chromosomes = new ArrayList(populationLimit);
            return;
        }
    }

    public void setChromosomes(List chromosomes)
    {
        this.chromosomes = chromosomes;
    }

    public List getChromosomes()
    {
        return chromosomes;
    }

    public void addChromosome(Chromosome chromosome)
    {
        chromosomes.add(chromosome);
    }

    public Chromosome getFittestChromosome()
    {
        Chromosome bestChromosome = (Chromosome)chromosomes.get(0);
        Iterator i$ = chromosomes.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Chromosome chromosome = (Chromosome)i$.next();
            if(chromosome.compareTo(bestChromosome) > 0)
                bestChromosome = chromosome;
        } while(true);
        return bestChromosome;
    }

    public int getPopulationLimit()
    {
        return populationLimit;
    }

    public void setPopulationLimit(int populationLimit)
    {
        this.populationLimit = populationLimit;
    }

    public int getPopulationSize()
    {
        return chromosomes.size();
    }

    public String toString()
    {
        return chromosomes.toString();
    }

    public Iterator iterator()
    {
        return chromosomes.iterator();
    }

    private List chromosomes;
    private int populationLimit;
}
