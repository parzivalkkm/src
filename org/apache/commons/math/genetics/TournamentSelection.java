// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TournamentSelection.java

package org.apache.commons.math.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.genetics:
//            ChromosomePair, ListPopulation, Chromosome, SelectionPolicy, 
//            GeneticAlgorithm, Population

public class TournamentSelection
    implements SelectionPolicy
{

    public TournamentSelection(int arity)
    {
        this.arity = arity;
    }

    public ChromosomePair select(Population population)
    {
        return new ChromosomePair(tournament((ListPopulation)population), tournament((ListPopulation)population));
    }

    private Chromosome tournament(ListPopulation population)
    {
        if(population.getPopulationSize() < arity)
            throw new IllegalArgumentException("Tournament arity cannot be bigger than population size.");
        ListPopulation tournamentPopulation = new ListPopulation(arity) {

            public Population nextGeneration()
            {
                return null;
            }

            final TournamentSelection this$0;

            
            {
                this$0 = TournamentSelection.this;
                super(x0);
            }
        }
;
        List chromosomes = new ArrayList(population.getChromosomes());
        for(int i = 0; i < arity; i++)
        {
            int rind = GeneticAlgorithm.getRandomGenerator().nextInt(chromosomes.size());
            tournamentPopulation.addChromosome((Chromosome)chromosomes.get(rind));
            chromosomes.remove(rind);
        }

        return tournamentPopulation.getFittestChromosome();
    }

    public int getArity()
    {
        return arity;
    }

    public void setArity(int arity)
    {
        this.arity = arity;
    }

    private int arity;
}
