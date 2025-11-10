// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChromosomePair.java

package org.apache.commons.math3.genetics;


// Referenced classes of package org.apache.commons.math3.genetics:
//            Chromosome

public class ChromosomePair
{

    public ChromosomePair(Chromosome c1, Chromosome c2)
    {
        first = c1;
        second = c2;
    }

    public Chromosome getFirst()
    {
        return first;
    }

    public Chromosome getSecond()
    {
        return second;
    }

    public String toString()
    {
        return String.format("(%s,%s)", new Object[] {
            getFirst(), getSecond()
        });
    }

    private final Chromosome first;
    private final Chromosome second;
}
