// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UniformCrossover.java

package org.apache.commons.math3.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class UniformCrossover
    implements CrossoverPolicy
{

    public UniformCrossover(double ratio)
        throws OutOfRangeException
    {
        if(ratio < 0.0D || ratio > 1.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.CROSSOVER_RATE, Double.valueOf(ratio), Double.valueOf(0.0D), Double.valueOf(1.0D));
        } else
        {
            this.ratio = ratio;
            return;
        }
    }

    public double getRatio()
    {
        return ratio;
    }

    public ChromosomePair crossover(Chromosome first, Chromosome second)
        throws DimensionMismatchException, MathIllegalArgumentException
    {
        if(!(first instanceof AbstractListChromosome) || !(second instanceof AbstractListChromosome))
            throw new MathIllegalArgumentException(LocalizedFormats.INVALID_FIXED_LENGTH_CHROMOSOME, new Object[0]);
        else
            return mate((AbstractListChromosome)first, (AbstractListChromosome)second);
    }

    private ChromosomePair mate(AbstractListChromosome first, AbstractListChromosome second)
        throws DimensionMismatchException
    {
        int length = first.getLength();
        if(length != second.getLength())
            throw new DimensionMismatchException(second.getLength(), length);
        List parent1Rep = first.getRepresentation();
        List parent2Rep = second.getRepresentation();
        List child1Rep = new ArrayList(length);
        List child2Rep = new ArrayList(length);
        RandomGenerator random = GeneticAlgorithm.getRandomGenerator();
        for(int index = 0; index < length; index++)
            if(random.nextDouble() < ratio)
            {
                child1Rep.add(parent2Rep.get(index));
                child2Rep.add(parent1Rep.get(index));
            } else
            {
                child1Rep.add(parent1Rep.get(index));
                child2Rep.add(parent2Rep.get(index));
            }

        return new ChromosomePair(first.newFixedLengthChromosome(child1Rep), second.newFixedLengthChromosome(child2Rep));
    }

    private final double ratio;
}
