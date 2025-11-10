// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NPointCrossover.java

package org.apache.commons.math3.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class NPointCrossover
    implements CrossoverPolicy
{

    public NPointCrossover(int crossoverPoints)
        throws NotStrictlyPositiveException
    {
        if(crossoverPoints <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(crossoverPoints));
        } else
        {
            this.crossoverPoints = crossoverPoints;
            return;
        }
    }

    public int getCrossoverPoints()
    {
        return crossoverPoints;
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
        throws DimensionMismatchException, NumberIsTooLargeException
    {
        int length = first.getLength();
        if(length != second.getLength())
            throw new DimensionMismatchException(second.getLength(), length);
        if(crossoverPoints >= length)
            throw new NumberIsTooLargeException(Integer.valueOf(crossoverPoints), Integer.valueOf(length), false);
        List parent1Rep = first.getRepresentation();
        List parent2Rep = second.getRepresentation();
        List child1Rep = new ArrayList(length);
        List child2Rep = new ArrayList(length);
        RandomGenerator random = GeneticAlgorithm.getRandomGenerator();
        List c1 = child1Rep;
        List c2 = child2Rep;
        int remainingPoints = crossoverPoints;
        int lastIndex = 0;
        for(int i = 0; i < crossoverPoints;)
        {
            int crossoverIndex = 1 + lastIndex + random.nextInt(length - lastIndex - remainingPoints);
            for(int j = lastIndex; j < crossoverIndex; j++)
            {
                c1.add(parent1Rep.get(j));
                c2.add(parent2Rep.get(j));
            }

            List tmp = c1;
            c1 = c2;
            c2 = tmp;
            lastIndex = crossoverIndex;
            i++;
            remainingPoints--;
        }

        for(int j = lastIndex; j < length; j++)
        {
            c1.add(parent1Rep.get(j));
            c2.add(parent2Rep.get(j));
        }

        return new ChromosomePair(first.newFixedLengthChromosome(child1Rep), second.newFixedLengthChromosome(child2Rep));
    }

    private final int crossoverPoints;
}
