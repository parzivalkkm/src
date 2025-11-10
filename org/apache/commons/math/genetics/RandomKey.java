// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomKey.java

package org.apache.commons.math.genetics;

import java.util.*;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.genetics:
//            AbstractListChromosome, InvalidRepresentationException, PermutationChromosome, GeneticAlgorithm, 
//            Chromosome

public abstract class RandomKey extends AbstractListChromosome
    implements PermutationChromosome
{

    public RandomKey(List representation)
    {
        super(representation);
        List sortedRepr = new ArrayList(getRepresentation());
        Collections.sort(sortedRepr);
        sortedRepresentation = Collections.unmodifiableList(sortedRepr);
        baseSeqPermutation = Collections.unmodifiableList(decodeGeneric(baseSequence(getLength()), getRepresentation(), sortedRepresentation));
    }

    public RandomKey(Double representation[])
    {
        this(Arrays.asList(representation));
    }

    public List decode(List sequence)
    {
        return decodeGeneric(sequence, getRepresentation(), sortedRepresentation);
    }

    private static List decodeGeneric(List sequence, List representation, List sortedRepr)
    {
        int l = sequence.size();
        if(representation.size() != l)
            throw new IllegalArgumentException(String.format("Length of sequence for decoding (%s) has to be equal to the length of the RandomKey (%s)", new Object[] {
                Integer.valueOf(l), Integer.valueOf(representation.size())
            }));
        if(representation.size() != sortedRepr.size())
            throw new IllegalArgumentException(String.format("Representation and sortedRepr must have same sizes, %d != %d", new Object[] {
                Integer.valueOf(representation.size()), Integer.valueOf(sortedRepr.size())
            }));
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
                throw new InvalidRepresentationException("Values of representation must be in [0,1] interval");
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
        throws IllegalArgumentException
    {
        if(originalData.size() != permutedData.size())
            throw new IllegalArgumentException("originalData and permutedData must have same length");
        int l = originalData.size();
        List origDataCopy = new ArrayList(originalData);
        Double res[] = new Double[l];
        for(int i = 0; i < l; i++)
        {
            int index = origDataCopy.indexOf(permutedData.get(i));
            if(index == -1)
                throw new IllegalArgumentException("originalData and permutedData must contain the same objects.");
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
