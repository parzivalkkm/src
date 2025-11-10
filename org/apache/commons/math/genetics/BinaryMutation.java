// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryMutation.java

package org.apache.commons.math.genetics;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.genetics:
//            BinaryChromosome, MutationPolicy, GeneticAlgorithm, Chromosome

public class BinaryMutation
    implements MutationPolicy
{

    public BinaryMutation()
    {
    }

    public Chromosome mutate(Chromosome original)
    {
        if(!(original instanceof BinaryChromosome))
        {
            throw new IllegalArgumentException("Binary mutation works on BinaryChromosome only.");
        } else
        {
            BinaryChromosome origChrom = (BinaryChromosome)original;
            List newRepr = new ArrayList(origChrom.getRepresentation());
            int geneIndex = GeneticAlgorithm.getRandomGenerator().nextInt(origChrom.getLength());
            newRepr.set(geneIndex, Integer.valueOf(((Integer)origChrom.getRepresentation().get(geneIndex)).intValue() != 0 ? 0 : 1));
            Chromosome newChrom = origChrom.newFixedLengthChromosome(newRepr);
            return newChrom;
        }
    }
}
