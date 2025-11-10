// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CycleCrossover.java

package org.apache.commons.math3.genetics;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class CycleCrossover
    implements CrossoverPolicy
{

    public CycleCrossover()
    {
        this(false);
    }

    public CycleCrossover(boolean randomStart)
    {
        this.randomStart = randomStart;
    }

    public boolean isRandomStart()
    {
        return randomStart;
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
        List child1Rep = new ArrayList(second.getRepresentation());
        List child2Rep = new ArrayList(first.getRepresentation());
        Set visitedIndices = new HashSet(length);
        List indices = new ArrayList(length);
        int idx = randomStart ? GeneticAlgorithm.getRandomGenerator().nextInt(length) : 0;
        int cycle = 1;
label0:
        for(; visitedIndices.size() < length; indices.clear())
        {
            indices.add(Integer.valueOf(idx));
            Object item = parent2Rep.get(idx);
            for(idx = parent1Rep.indexOf(item); idx != ((Integer)indices.get(0)).intValue(); idx = parent1Rep.indexOf(item))
            {
                indices.add(Integer.valueOf(idx));
                item = parent2Rep.get(idx);
            }

            if(cycle++ % 2 != 0)
            {
                int i;
                Object tmp;
                for(Iterator i$ = indices.iterator(); i$.hasNext(); child2Rep.set(i, tmp))
                {
                    i = ((Integer)i$.next()).intValue();
                    tmp = child1Rep.get(i);
                    child1Rep.set(i, child2Rep.get(i));
                }

            }
            visitedIndices.addAll(indices);
            idx = (((Integer)indices.get(0)).intValue() + 1) % length;
            do
            {
                if(!visitedIndices.contains(Integer.valueOf(idx)) || visitedIndices.size() >= length)
                    continue label0;
                if(++idx >= length)
                    idx = 0;
            } while(true);
        }

        return new ChromosomePair(first.newFixedLengthChromosome(child1Rep), second.newFixedLengthChromosome(child2Rep));
    }

    private final boolean randomStart;
}
