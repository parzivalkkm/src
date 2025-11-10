// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrderedCrossover.java

package org.apache.commons.math3.genetics;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class OrderedCrossover
    implements CrossoverPolicy
{

    public OrderedCrossover()
    {
    }

    public ChromosomePair crossover(Chromosome first, Chromosome second)
        throws DimensionMismatchException, MathIllegalArgumentException
    {
        if(!(first instanceof AbstractListChromosome) || !(second instanceof AbstractListChromosome))
            throw new MathIllegalArgumentException(LocalizedFormats.INVALID_FIXED_LENGTH_CHROMOSOME, new Object[0]);
        else
            return mate((AbstractListChromosome)first, (AbstractListChromosome)second);
    }

    protected ChromosomePair mate(AbstractListChromosome first, AbstractListChromosome second)
        throws DimensionMismatchException
    {
        int length = first.getLength();
        if(length != second.getLength())
            throw new DimensionMismatchException(second.getLength(), length);
        List parent1Rep = first.getRepresentation();
        List parent2Rep = second.getRepresentation();
        List child1 = new ArrayList(length);
        List child2 = new ArrayList(length);
        Set child1Set = new HashSet(length);
        Set child2Set = new HashSet(length);
        RandomGenerator random = GeneticAlgorithm.getRandomGenerator();
        int a = random.nextInt(length);
        int b;
        do
            b = random.nextInt(length);
        while(a == b);
        int lb = FastMath.min(a, b);
        int ub = FastMath.max(a, b);
        child1.addAll(parent1Rep.subList(lb, ub + 1));
        child1Set.addAll(child1);
        child2.addAll(parent2Rep.subList(lb, ub + 1));
        child2Set.addAll(child2);
        for(int i = 1; i <= length; i++)
        {
            int idx = (ub + i) % length;
            Object item1 = parent1Rep.get(idx);
            Object item2 = parent2Rep.get(idx);
            if(!child1Set.contains(item2))
            {
                child1.add(item2);
                child1Set.add(item2);
            }
            if(!child2Set.contains(item1))
            {
                child2.add(item1);
                child2Set.add(item1);
            }
        }

        Collections.rotate(child1, lb);
        Collections.rotate(child2, lb);
        return new ChromosomePair(first.newFixedLengthChromosome(child1), second.newFixedLengthChromosome(child2));
    }
}
