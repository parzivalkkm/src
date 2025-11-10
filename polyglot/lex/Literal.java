// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Literal.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Token

public abstract class Literal extends Token
{

    public Literal(Position position, int sym)
    {
        super(position, sym);
    }
}
