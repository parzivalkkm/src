// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Literal

public abstract class NumericLiteral extends Literal
{

    public NumericLiteral(Position position, int sym)
    {
        super(position, sym);
    }

    public Number getValue()
    {
        return val;
    }

    public String toString()
    {
        return "numeric literal " + val.toString();
    }

    Number val;
}
