// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElitisticListPopulation.java

package org.apache.commons.math.genetics;

import java.util.Collections;
import java.util.List;

// Referenced classes of package org.apache.commons.math.genetics:
//            ListPopulation, Chromosome, Population

public class ElitisticListPopulation extends ListPopulation
{

    public ElitisticListPopulation(List chromosomes, int populationLimit, double elitismRate)
    {
        super(chromosomes, populationLimit);
        this.elitismRate = 0.90000000000000002D;
        this.elitismRate = elitismRate;
    }

    public ElitisticListPopulation(int populationLimit, double elitismRate)
    {
        super(populationLimit);
        this.elitismRate = 0.90000000000000002D;
        this.elitismRate = elitismRate;
    }

    public Population nextGeneration()
    {
        ElitisticListPopulation nextGeneration = new ElitisticListPopulation(getPopulationLimit(), getElitismRate());
        List oldChromosomes = getChromosomes();
        Collections.sort(oldChromosomes);
        int boundIndex = (int)Math.ceil((1.0D - getElitismRate()) * (double)oldChromosomes.size());
        for(int i = boundIndex; i < oldChromosomes.size(); i++)
            nextGeneration.addChromosome((Chromosome)oldChromosomes.get(i));

        return nextGeneration;
    }

    public void setElitismRate(double elitismRate)
    {
        if(elitismRate < 0.0D || elitismRate > 1.0D)
        {
            throw new IllegalArgumentException("Elitism rate has to be in [0,1]");
        } else
        {
            this.elitismRate = elitismRate;
            return;
        }
    }

    public double getElitismRate()
    {
        return elitismRate;
    }

    private double elitismRate;
}
