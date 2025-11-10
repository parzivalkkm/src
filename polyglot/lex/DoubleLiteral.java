// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            NumericLiteral

public class DoubleLiteral extends NumericLiteral
{

    public DoubleLiteral(Position position, double d, int sym)
    {
        super(position, sym);
        val = new Double(d);
    }
}
