// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatLiteral.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            NumericLiteral

public class FloatLiteral extends NumericLiteral
{

    public FloatLiteral(Position position, float f, int sym)
    {
        super(position, sym);
        val = new Float(f);
    }
}
