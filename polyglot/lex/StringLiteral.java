// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Literal, Token

public class StringLiteral extends Literal
{

    public StringLiteral(Position position, String s, int sym)
    {
        super(position, sym);
        val = s;
    }

    public String getValue()
    {
        return val;
    }

    public String toString()
    {
        return "string literal \"" + Token.escape(val) + "\"";
    }

    String val;
}
