// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EOF.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Token

public class EOF extends Token
{

    public EOF(Position position, int sym)
    {
        super(position, sym);
    }

    public String toString()
    {
        return "end of file";
    }
}
