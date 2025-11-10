// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Literal, Token

public class CharacterLiteral extends Literal
{

    public CharacterLiteral(Position position, char c, int sym)
    {
        super(position, sym);
        val = new Character(c);
    }

    public Character getValue()
    {
        return val;
    }

    public String getEscapedValue()
    {
        return Token.escape(String.valueOf(val));
    }

    public String toString()
    {
        return "char literal '" + getEscapedValue() + "'";
    }

    Character val;
}
