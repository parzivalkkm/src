// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomKey.java

package org.apache.commons.math3.genetics;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.genetics:
//            AbstractListChromosome, InvalidRepresentationException, PermutationChromosome, GeneticAlgorithm, 
//            Chromosome

public abstract class RandomKey extends AbstractListChromosome
    implements PermutationChromosome
{

    public RandomKey(List representation)
        throws InvalidRepresentationException
    {
        super(representation);
        List sortedRepr = new ArrayList(getRepresentation());
        Collections.sort(sortedRepr);
        sortedRepresentation = Collections.unmodifiableList(sortedRepr);
        baseSeqPermutation = Collections.unmodifiableList(decodeGeneric(baseSequence(getLength()), getRepresentation(), sortedRepresentation));
    }

    public RandomKey(Double representation[])
        throws InvalidRepresentationException
    {
        this(Arrays.asList(representation));
    }

    public List decode(List sequence)
    {
        return decodeGeneric(sequence, getRepresentation(), sortedRepresentation);
    }

    private static List decodeGeneric(List sequence, List representation, List sortedRepr)
        throws DimensionMismatchException
    {
        int l = sequence.size();
        if(representation.size() != l)
            throw new DimensionMismatchException(representation.size(), l);
        if(sortedRepr.size() != l)
            throw new DimensionMismatchException(sortedRepr.size(), l);
        List reprCopy = new ArrayList(representation);
        List res = new ArrayList(l);
        for(int i = 0; i < l; i++)
        {
            int index = reprCopy.indexOf(sortedRepr.get(i));
            res.add(sequence.get(index));
            reprCopy.set(index, null);
        }

        return res;
    }

    protected boolean isSame(Chromosome another)
    {
        if(!(another instanceof RandomKey))
            return false;
        RandomKey anotherRk = (RandomKey)another;
        if(getLength() != anotherRk.getLength())
            return false;
        List thisPerm = baseSeqPermutation;
        List anotherPerm = anotherRk.baseSeqPermutation;
        for(int i = 0; i < getLength(); i++)
            if(thisPerm.get(i) != anotherPerm.get(i))
                return false;

        return true;
    }

    protected void checkValidity(List chromosomeRepresentation)
        throws InvalidRepresentationException
    {
        for(Iterator i$ = chromosomeRepresentation.iterator(); i$.hasNext();)
        {
            double val = ((Double)i$.next()).doubleValue();
            if(val < 0.0D || val > 1.0D)
                throw new InvalidRepresentationException(LocalizedFormats.OUT_OF_RANGE_SIMPLE, new Object[] {
                    Double.valueOf(val), Integer.valueOf(0), Integer.valueOf(1)
                });
        }

    }

    public static final List randomPermutation(int l)
    {
        List repr = new ArrayList(l);
        for(int i = 0; i < l; i++)
            repr.add(Double.valueOf(GeneticAlgorithm.getRandomGenerator().nextDouble()));

        return repr;
    }

    public static final List identityPermutation(int l)
    {
        List repr = new ArrayList(l);
        for(int i = 0; i < l; i++)
            repr.add(Double.valueOf((double)i / (double)l));

        return repr;
    }

    public static List comparatorPermutation(List data, Comparator comparator)
    {
        List sortedData = new ArrayList(data);
        Collections.sort(sortedData, comparator);
        return inducedPermutation(data, sortedData);
    }

    public static List inducedPermutation(List originalData, List permutedData)
        throws DimensionMismatchException, MathIllegalArgumentException
    {
        if(originalData.size() != permutedData.size())
            throw new DimensionMismatchException(permutedData.size(), originalData.size());
        int l = originalData.size();
        List origDataCopy = new ArrayList(originalData);
        Double res[] = new Double[l];
        for(int i = 0; i < l; i++)
        {
            int index = origDataCopy.indexOf(permutedData.get(i));
            if(index == -1)
                throw new MathIllegalArgumentException(LocalizedFormats.DIFFERENT_ORIG_AND_PERMUTED_DATA, new Object[0]);
            res[index] = Double.valueOf((double)i / (double)l);
            origDataCopy.set(index, null);
        }

        return Arrays.asList(res);
    }

    public String toString()
    {
        return String.format("(f=%s pi=(%s))", new Object[] {
            Double.valueOf(getFitness()), baseSeqPermutation
        });
    }

    private static List baseSequence(int l)
    {
        List baseSequence = new ArrayList(l);
        for(int i = 0; i < l; i++)
            baseSequence.add(Integer.valueOf(i));

        return baseSequence;
    }

    private final List sortedRepresentation;
    private final List baseSeqPermutation;
}
