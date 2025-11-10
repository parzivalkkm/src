// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoMemberException.java

package polyglot.types;

import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            SemanticException

public class NoMemberException extends SemanticException
{

    public NoMemberException(int kind, String s)
    {
        super(s);
        this.kind = kind;
    }

    public NoMemberException(int kind, String s, Position position)
    {
        super(s, position);
        this.kind = kind;
    }

    public int getKind()
    {
        return kind;
    }

    public String getKindStr()
    {
        switch(kind)
        {
        case 1: // '\001'
            return "method";

        case 2: // '\002'
            return "constructor";

        case 3: // '\003'
            return "field";
        }
        return "unknown!!!";
    }

    private int kind;
    public static final int METHOD = 1;
    public static final int CONSTRUCTOR = 2;
    public static final int FIELD = 3;
}
