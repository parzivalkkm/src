// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElitisticListPopulation.java

package org.apache.commons.math3.genetics;

import java.util.Collections;
import java.util.List;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.genetics:
//            ListPopulation, Chromosome, Population

public class ElitisticListPopulation extends ListPopulation
{

    public ElitisticListPopulation(List chromosomes, int populationLimit, double elitismRate)
        throws NullArgumentException, NotPositiveException, NumberIsTooLargeException, OutOfRangeException
    {
        super(chromosomes, populationLimit);
        this.elitismRate = 0.90000000000000002D;
        setElitismRate(elitismRate);
    }

    public ElitisticListPopulation(int populationLimit, double elitismRate)
        throws NotPositiveException, OutOfRangeException
    {
        super(populationLimit);
        this.elitismRate = 0.90000000000000002D;
        setElitismRate(elitismRate);
    }

    public Population nextGeneration()
    {
        ElitisticListPopulation nextGeneration = new ElitisticListPopulation(getPopulationLimit(), getElitismRate());
        List oldChromosomes = getChromosomeList();
        Collections.sort(oldChromosomes);
        int boundIndex = (int)FastMath.ceil((1.0D - getElitismRate()) * (double)oldChromosomes.size());
        for(int i = boundIndex; i < oldChromosomes.size(); i++)
            nextGeneration.addChromosome((Chromosome)oldChromosomes.get(i));

        return nextGeneration;
    }

    public void setElitismRate(double elitismRate)
        throws OutOfRangeException
    {
        if(elitismRate < 0.0D || elitismRate > 1.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.ELITISM_RATE, Double.valueOf(elitismRate), Integer.valueOf(0), Integer.valueOf(1));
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
