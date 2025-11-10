// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractListChromosome.java

package org.apache.commons.math3.genetics;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.genetics:
//            Chromosome, InvalidRepresentationException

public abstract class AbstractListChromosome extends Chromosome
{

    public AbstractListChromosome(List representation)
        throws InvalidRepresentationException
    {
        this(representation, true);
    }

    public AbstractListChromosome(Object representation[])
        throws InvalidRepresentationException
    {
        this(Arrays.asList(representation));
    }

    public AbstractListChromosome(List representation, boolean copyList)
    {
        checkValidity(representation);
        this.representation = Collections.unmodifiableList(((List) (copyList ? ((List) (new ArrayList(representation))) : representation)));
    }

    protected abstract void checkValidity(List list)
        throws InvalidRepresentationException;

    protected List getRepresentation()
    {
        return representation;
    }

    public int getLength()
    {
        return getRepresentation().size();
    }

    public abstract AbstractListChromosome newFixedLengthChromosome(List list);

    public String toString()
    {
        return String.format("(f=%s %s)", new Object[] {
            Double.valueOf(getFitness()), getRepresentation()
        });
    }

    private final List representation;
}
