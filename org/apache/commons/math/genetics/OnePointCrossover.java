// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnePointCrossover.java

package org.apache.commons.math.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.genetics:
//            AbstractListChromosome, ChromosomePair, CrossoverPolicy, GeneticAlgorithm, 
//            Chromosome

public class OnePointCrossover
    implements CrossoverPolicy
{

    public OnePointCrossover()
    {
    }

    public ChromosomePair crossover(Chromosome first, Chromosome second)
    {
        if(!(first instanceof AbstractListChromosome) || !(second instanceof AbstractListChromosome))
            throw new IllegalArgumentException("One point crossover works on FixedLengthChromosomes only.");
        else
            return crossover((AbstractListChromosome)first, (AbstractListChromosome)second);
    }

    private ChromosomePair crossover(AbstractListChromosome first, AbstractListChromosome second)
    {
        int length = first.getLength();
        if(length != second.getLength())
            throw new IllegalArgumentException("Both chromosomes must have same lengths.");
        List parent1Rep = first.getRepresentation();
        List parent2Rep = second.getRepresentation();
        ArrayList child1Rep = new ArrayList(first.getLength());
        ArrayList child2Rep = new ArrayList(second.getLength());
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
