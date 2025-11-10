// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TournamentSelection.java

package org.apache.commons.math3.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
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
        throws MathIllegalArgumentException
    {
        return new ChromosomePair(tournament((ListPopulation)population), tournament((ListPopulation)population));
    }

    private Chromosome tournament(ListPopulation population)
        throws MathIllegalArgumentException
    {
        if(population.getPopulationSize() < arity)
            throw new MathIllegalArgumentException(LocalizedFormats.TOO_LARGE_TOURNAMENT_ARITY, new Object[] {
                Integer.valueOf(arity), Integer.valueOf(population.getPopulationSize())
            });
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
