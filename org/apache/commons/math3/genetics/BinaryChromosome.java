// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryChromosome.java

package org.apache.commons.math3.genetics;

import java.util.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, InvalidRepresentationException, GeneticAlgorithm, Chromosome

public abstract class BinaryChromosome extends AbstractListChromosome
{

    public BinaryChromosome(List representation)
        throws InvalidRepresentationException
    {
        super(representation);
    }

    public BinaryChromosome(Integer representation[])
        throws InvalidRepresentationException
    {
        super(representation);
    }

    protected void checkValidity(List chromosomeRepresentation)
        throws InvalidRepresentationException
    {
        for(Iterator i$ = chromosomeRepresentation.iterator(); i$.hasNext();)
        {
            int i = ((Integer)i$.next()).intValue();
            if(i < 0 || i > 1)
                throw new InvalidRepresentationException(LocalizedFormats.INVALID_BINARY_DIGIT, new Object[] {
                    Integer.valueOf(i)
                });
        }

    }

    public static List randomBinaryRepresentation(int length)
    {
        List rList = new ArrayList(length);
        for(int j = 0; j < length; j++)
            rList.add(Integer.valueOf(GeneticAlgorithm.getRandomGenerator().nextInt(2)));

        return rList;
    }

    protected boolean isSame(Chromosome another)
    {
        if(!(another instanceof BinaryChromosome))
            return false;
        BinaryChromosome anotherBc = (BinaryChromosome)another;
        if(getLength() != anotherBc.getLength())
            return false;
        for(int i = 0; i < getRepresentation().size(); i++)
            if(!((Integer)getRepresentation().get(i)).equals(anotherBc.getRepresentation().get(i)))
                return false;

        return true;
    }
}
