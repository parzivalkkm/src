// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnePointCrossover.java

package org.apache.commons.math3.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class OnePointCrossover
    implements CrossoverPolicy
{

    public OnePointCrossover()
    {
    }

    public ChromosomePair crossover(Chromosome first, Chromosome second)
        throws DimensionMismatchException, MathIllegalArgumentException
    {
        if(!(first instanceof AbstractListChromosome) || !(second instanceof AbstractListChromosome))
            throw new MathIllegalArgumentException(LocalizedFormats.INVALID_FIXED_LENGTH_CHROMOSOME, new Object[0]);
        else
            return crossover((AbstractListChromosome)first, (AbstractListChromosome)second);
    }

    private ChromosomePair crossover(AbstractListChromosome first, AbstractListChromosome second)
        throws DimensionMismatchException
    {
        int length = first.getLength();
        if(length != second.getLength())
            throw new DimensionMismatchException(second.getLength(), length);
        List parent1Rep = first.getRepresentation();
        List parent2Rep = second.getRepresentation();
        List child1Rep = new ArrayList(length);
        List child2Rep = new ArrayList(length);
        int crossoverIndex = 1 + GeneticAlgorithm.getRandomGenerator().nextInt(length - 2);
        for(int i = 0; i < crossoverIndex; i++)
        {
            child1Rep.add(parent1Rep.get(i));
            child2Rep.add(parent2Rep.get(i));
        }

        for(int i = crossoverIndex; i < length; i++)
        {
            child1Rep.add(parent2Rep.get(i));
            child2Rep.add(parent1Rep.get(i));
        }

        return new ChromosomePair(first.newFixedLengthChromosome(child1Rep), second.newFixedLengthChromosome(child2Rep));
    }
}
