// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Identifier.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Token

public class Identifier extends Token
{

    public Identifier(Position position, String identifier, int sym)
    {
        super(position, sym);
        this.identifier = identifier;
    }

    public String getIdentifier()
    {
        return identifier;
    }

    public String toString()
    {
        return "identifier \"" + identifier + "\"";
    }

    String identifier;
}
