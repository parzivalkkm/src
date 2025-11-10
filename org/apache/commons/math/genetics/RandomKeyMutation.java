// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomKeyMutation.java

package org.apache.commons.math.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.genetics:
//            RandomKey, MutationPolicy, GeneticAlgorithm, Chromosome

public class RandomKeyMutation
    implements MutationPolicy
{

    public RandomKeyMutation()
    {
    }

    public Chromosome mutate(Chromosome original)
    {
        if(!(original instanceof RandomKey))
        {
            throw MathRuntimeException.createIllegalArgumentException((new StringBuilder()).append("RandomKeyMutation works only with RandomKeys, got ").append(original.getClass().getSimpleName()).toString(), new Object[0]);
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
