// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneticAlgorithm.java

package org.apache.commons.math3.genetics;

import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.JDKRandomGenerator;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            ChromosomePair, StoppingCondition, Population, SelectionPolicy, 
//            CrossoverPolicy, MutationPolicy

public class GeneticAlgorithm
{

    public GeneticAlgorithm(CrossoverPolicy crossoverPolicy, double crossoverRate, MutationPolicy mutationPolicy, double mutationRate, SelectionPolicy selectionPolicy)
        throws OutOfRangeException
    {
        generationsEvolved = 0;
        if(crossoverRate < 0.0D || crossoverRate > 1.0D)
            throw new OutOfRangeException(LocalizedFormats.CROSSOVER_RATE, Double.valueOf(crossoverRate), Integer.valueOf(0), Integer.valueOf(1));
        if(mutationRate < 0.0D || mutationRate > 1.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.MUTATION_RATE, Double.valueOf(mutationRate), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            this.crossoverPolicy = crossoverPolicy;
            this.crossoverRate = crossoverRate;
            this.mutationPolicy = mutationPolicy;
            this.mutationRate = mutationRate;
            this.selectionPolicy = selectionPolicy;
            return;
        }
    }

    public static synchronized void setRandomGenerator(RandomGenerator random)
    {
        randomGenerator = random;
    }

    public static synchronized RandomGenerator getRandomGenerator()
    {
        return randomGenerator;
    }

    public Population evolve(Population initial, StoppingCondition condition)
    {
        Population current = initial;
        for(generationsEvolved = 0; !condition.isSatisfied(current); generationsEvolved++)
            current = nextGeneration(current);

        return current;
    }

    public Population nextGeneration(Population current)
    {
        Population nextGeneration = current.nextGeneration();
        RandomGenerator randGen = getRandomGenerator();
        do
        {
            if(nextGeneration.getPopulationSize() >= nextGeneration.getPopulationLimit())
                break;
            ChromosomePair pair = getSelectionPolicy().select(current);
            if(randGen.nextDouble() < getCrossoverRate())
                pair = getCrossoverPolicy().crossover(pair.getFirst(), pair.getSecond());
            if(randGen.nextDouble() < getMutationRate())
                pair = new ChromosomePair(getMutationPolicy().mutate(pair.getFirst()), getMutationPolicy().mutate(pair.getSecond()));
            nextGeneration.addChromosome(pair.getFirst());
            if(nextGeneration.getPopulationSize() < nextGeneration.getPopulationLimit())
                nextGeneration.addChromosome(pair.getSecond());
        } while(true);
        return nextGeneration;
    }

    public CrossoverPolicy getCrossoverPolicy()
    {
        return crossoverPolicy;
    }

    public double getCrossoverRate()
    {
        return crossoverRate;
    }

    public MutationPolicy getMutationPolicy()
    {
        return mutationPolicy;
    }

    public double getMutationRate()
    {
        return mutationRate;
    }

    public SelectionPolicy getSelectionPolicy()
    {
        return selectionPolicy;
    }

    public int getGenerationsEvolved()
    {
        return generationsEvolved;
    }

    private static RandomGenerator randomGenerator = new JDKRandomGenerator();
    private final CrossoverPolicy crossoverPolicy;
    private final double crossoverRate;
    private final MutationPolicy mutationPolicy;
    private final double mutationRate;
    private final SelectionPolicy selectionPolicy;
    private int generationsEvolved;

}
