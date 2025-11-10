// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constant.java

package polyglot.types.reflect;


public class Constant
{

    Constant(int tag, Object value)
    {
        this.tag = tag;
        this.value = value;
    }

    final int tag()
    {
        return tag;
    }

    public final Object value()
    {
        return value;
    }

    public int hashCode()
    {
        switch(tag)
        {
        case 1: // '\001'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return tag ^ value.hashCode();

        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
            return tag ^ ((int[])value)[0] ^ ((int[])value)[1];

        case 2: // '\002'
        default:
            return tag;
        }
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Constant))
            return false;
        Constant c = (Constant)other;
        if(tag != c.tag)
            return false;
        switch(tag)
        {
        case 1: // '\001'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return value.equals(c.value);

        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
            return ((int[])value)[0] == ((int[])c.value)[0] && ((int[])value)[1] == ((int[])c.value)[1];

        case 2: // '\002'
        default:
            return false;
        }
    }

    int tag;
    Object value;
    static final byte CLASS = 7;
    static final byte FIELD_REF = 9;
    static final byte METHOD_REF = 10;
    static final byte STRING = 8;
    static final byte INTEGER = 3;
    static final byte FLOAT = 4;
    static final byte LONG = 5;
    static final byte DOUBLE = 6;
    static final byte INTERFACE_METHOD_REF = 11;
    static final byte NAME_AND_TYPE = 12;
    static final byte UTF8 = 1;
}
