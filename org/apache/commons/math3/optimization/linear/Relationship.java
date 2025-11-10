// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Relationship.java

package org.apache.commons.math3.optimization.linear;


/**
 * @deprecated Class Relationship is deprecated
 */

public final class Relationship extends Enum
{

    public static Relationship[] values()
    {
        return (Relationship[])$VALUES.clone();
    }

    public static Relationship valueOf(String name)
    {
        return (Relationship)Enum.valueOf(org/apache/commons/math3/optimization/linear/Relationship, name);
    }

    private Relationship(String s, int i, String stringValue)
    {
        super(s, i);
        this.stringValue = stringValue;
    }

    public String toString()
    {
        return stringValue;
    }

    public Relationship oppositeRelationship()
    {
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$optimization$linear$Relationship[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$optimization$linear$Relationship = new int[Relationship.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$optimization$linear$Relationship[Relationship.LEQ.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$optimization$linear$Relationship[Relationship.GEQ.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.optimization.linear.Relationship[ordinal()])
        {
        case 1: // '\001'
            return GEQ;

        case 2: // '\002'
            return LEQ;
        }
        return EQ;
    }

    public static final Relationship EQ;
    public static final Relationship LEQ;
    public static final Relationship GEQ;
    private final String stringValue;
    private static final Relationship $VALUES[];

    static 
    {
        EQ = new Relationship("EQ", 0, "=");
        LEQ = new Relationship("LEQ", 1, "<=");
        GEQ = new Relationship("GEQ", 2, ">=");
        $VALUES = (new Relationship[] {
            EQ, LEQ, GEQ
        });
    }
}
