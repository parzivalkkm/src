// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorInfo.java

package polyglot.util;


// Referenced classes of package polyglot.util:
//            Position

public class ErrorInfo
{

    public ErrorInfo(int kind, String message, Position position)
    {
        this.kind = kind;
        this.message = message;
        this.position = position;
    }

    public int getErrorKind()
    {
        return kind;
    }

    public String getMessage()
    {
        return message;
    }

    public Position getPosition()
    {
        return position;
    }

    public String getErrorString()
    {
        return getErrorString(kind);
    }

    public static String getErrorString(int kind)
    {
        switch(kind)
        {
        case 0: // '\0'
            return "Warning";

        case 1: // '\001'
            return "Internal Error";

        case 2: // '\002'
            return "I/O Error";

        case 3: // '\003'
            return "Lexical Error";

        case 4: // '\004'
            return "Syntax Error";

        case 5: // '\005'
            return "Semantic Error";

        case 6: // '\006'
            return "Post-compiler Error";
        }
        return "(Unknown)";
    }

    public static final int WARNING = 0;
    public static final int INTERNAL_ERROR = 1;
    public static final int IO_ERROR = 2;
    public static final int LEXICAL_ERROR = 3;
    public static final int SYNTAX_ERROR = 4;
    public static final int SEMANTIC_ERROR = 5;
    public static final int POST_COMPILER_ERROR = 6;
    protected int kind;
    protected String message;
    protected Position position;
}
