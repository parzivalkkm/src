// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Operator.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Token

public class Operator extends Token
{

    public Operator(Position position, String which, int sym)
    {
        super(position, sym);
        this.which = which;
    }

    public String toString()
    {
        return "operator " + which;
    }

    String which;
}
