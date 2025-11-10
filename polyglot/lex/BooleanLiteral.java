// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Literal

public class BooleanLiteral extends Literal
{

    public BooleanLiteral(Position position, boolean b, int sym)
    {
        super(position, sym);
        val = Boolean.valueOf(b);
    }

    public Boolean getValue()
    {
        return val;
    }

    public String toString()
    {
        return "boolean literal " + val.toString();
    }

    Boolean val;
}
