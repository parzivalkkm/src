// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListPopulation.java

package org.apache.commons.math3.genetics;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.genetics:
//            Chromosome, Population

public abstract class ListPopulation
    implements Population
{

    public ListPopulation(int populationLimit)
        throws NotPositiveException
    {
        this(Collections.emptyList(), populationLimit);
    }

    public ListPopulation(List chromosomes, int populationLimit)
        throws NullArgumentException, NotPositiveException, NumberIsTooLargeException
    {
        if(chromosomes == null)
            throw new NullArgumentException();
        if(populationLimit <= 0)
            throw new NotPositiveException(LocalizedFormats.POPULATION_LIMIT_NOT_POSITIVE, Integer.valueOf(populationLimit));
        if(chromosomes.size() > populationLimit)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE, Integer.valueOf(chromosomes.size()), Integer.valueOf(populationLimit), false);
        } else
        {
            this.populationLimit = populationLimit;
            this.chromosomes = new ArrayList(populationLimit);
            this.chromosomes.addAll(chromosomes);
            return;
        }
    }

    /**
     * @deprecated Method setChromosomes is deprecated
     */

    public void setChromosomes(List chromosomes)
        throws NullArgumentException, NumberIsTooLargeException
    {
        if(chromosomes == null)
            throw new NullArgumentException();
        if(chromosomes.size() > populationLimit)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE, Integer.valueOf(chromosomes.size()), Integer.valueOf(populationLimit), false);
        } else
        {
            this.chromosomes.clear();
            this.chromosomes.addAll(chromosomes);
            return;
        }
    }

    public void addChromosomes(Collection chromosomeColl)
        throws NumberIsTooLargeException
    {
        if(chromosomes.size() + chromosomeColl.size() > populationLimit)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE, Integer.valueOf(chromosomes.size()), Integer.valueOf(populationLimit), false);
        } else
        {
            chromosomes.addAll(chromosomeColl);
            return;
        }
    }

    public List getChromosomes()
    {
        return Collections.unmodifiableList(chromosomes);
    }

    protected List getChromosomeList()
    {
        return chromosomes;
    }

    public void addChromosome(Chromosome chromosome)
        throws NumberIsTooLargeException
    {
        if(chromosomes.size() >= populationLimit)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LIST_OF_CHROMOSOMES_BIGGER_THAN_POPULATION_SIZE, Integer.valueOf(chromosomes.size()), Integer.valueOf(populationLimit), false);
        } else
        {
            chromosomes.add(chromosome);
            return;
        }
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
        throws NotPositiveException, NumberIsTooSmallException
    {
        if(populationLimit <= 0)
            throw new NotPositiveException(LocalizedFormats.POPULATION_LIMIT_NOT_POSITIVE, Integer.valueOf(populationLimit));
        if(populationLimit < chromosomes.size())
        {
            throw new NumberIsTooSmallException(Integer.valueOf(populationLimit), Integer.valueOf(chromosomes.size()), true);
        } else
        {
            this.populationLimit = populationLimit;
            return;
        }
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
        return getChromosomes().iterator();
    }

    private List chromosomes;
    private int populationLimit;
}
