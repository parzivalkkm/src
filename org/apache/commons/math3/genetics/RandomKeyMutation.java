// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomKeyMutation.java

package org.apache.commons.math3.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            RandomKey, MutationPolicy, GeneticAlgorithm, Chromosome

public class RandomKeyMutation
    implements MutationPolicy
{

    public RandomKeyMutation()
    {
    }

    public Chromosome mutate(Chromosome original)
        throws MathIllegalArgumentException
    {
        if(!(original instanceof RandomKey))
        {
            throw new MathIllegalArgumentException(LocalizedFormats.RANDOMKEY_MUTATION_WRONG_CLASS, new Object[] {
                original.getClass().getSimpleName()
            });
        } else
        {
            RandomKey originalRk = (RandomKey)original;
            List repr = originalRk.getRepresentation();
            int rInd = GeneticAlgorithm.getRandomGenerator().nextInt(repr.size());
            List newRepr = new ArrayList(repr);
            newRepr.set(rInd, Double.valueOf(GeneticAlgorithm.getRandomGenerator().nextDouble()));
            return originalRk.newFixedLengthChromosome(newRepr);
        }
    }
}
