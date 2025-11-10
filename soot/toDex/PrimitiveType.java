// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveType.java

package soot.toDex;

import java.util.Locale;

public final class PrimitiveType extends Enum
{

    public static PrimitiveType[] values()
    {
        return (PrimitiveType[])$VALUES.clone();
    }

    public static PrimitiveType valueOf(String name)
    {
        return (PrimitiveType)Enum.valueOf(soot/toDex/PrimitiveType, name);
    }

    private PrimitiveType(String s, int i)
    {
        super(s, i);
    }

    public String getName()
    {
        return name().toLowerCase(Locale.ENGLISH);
    }

    public static PrimitiveType getByName(String name)
    {
        PrimitiveType aprimitivetype[] = values();
        int i = aprimitivetype.length;
        for(int j = 0; j < i; j++)
        {
            PrimitiveType p = aprimitivetype[j];
            if(p.getName().equals(name))
                return p;
        }

        throw new RuntimeException((new StringBuilder()).append("not found: ").append(name).toString());
    }

    public static final PrimitiveType BOOLEAN;
    public static final PrimitiveType BYTE;
    public static final PrimitiveType CHAR;
    public static final PrimitiveType SHORT;
    public static final PrimitiveType INT;
    public static final PrimitiveType LONG;
    public static final PrimitiveType FLOAT;
    public static final PrimitiveType DOUBLE;
    private static final PrimitiveType $VALUES[];

    static 
    {
        BOOLEAN = new PrimitiveType("BOOLEAN", 0);
        BYTE = new PrimitiveType("BYTE", 1);
        CHAR = new PrimitiveType("CHAR", 2);
        SHORT = new PrimitiveType("SHORT", 3);
        INT = new PrimitiveType("INT", 4);
        LONG = new PrimitiveType("LONG", 5);
        FLOAT = new PrimitiveType("FLOAT", 6);
        DOUBLE = new PrimitiveType("DOUBLE", 7);
        $VALUES = (new PrimitiveType[] {
            BOOLEAN, BYTE, CHAR, SHORT, INT, LONG, FLOAT, DOUBLE
        });
    }
}
