// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractListChromosome.java

package org.apache.commons.math.genetics;

import java.util.*;

// Referenced classes of package org.apache.commons.math.genetics:
//            Chromosome, InvalidRepresentationException

public abstract class AbstractListChromosome extends Chromosome
{

    public AbstractListChromosome(List representation)
    {
        try
        {
            checkValidity(representation);
        }
        catch(InvalidRepresentationException e)
        {
            throw new IllegalArgumentException(String.format("Invalid representation for %s", new Object[] {
                getClass().getSimpleName()
            }), e);
        }
        this.representation = Collections.unmodifiableList(new ArrayList(representation));
    }

    public AbstractListChromosome(Object representation[])
    {
        this(Arrays.asList(representation));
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
