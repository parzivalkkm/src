// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternalCompilerError.java

package polyglot.util;


// Referenced classes of package polyglot.util:
//            Position

public class InternalCompilerError extends RuntimeException
{

    public InternalCompilerError(String msg)
    {
        this(msg, (Position)null);
    }

    public InternalCompilerError(Throwable cause)
    {
        this(cause.getMessage(), cause);
    }

    public InternalCompilerError(String msg, Throwable cause)
    {
        this(msg, null, cause);
    }

    public InternalCompilerError(Position position, String msg)
    {
        this(msg, position);
    }

    public InternalCompilerError(String msg, Position position)
    {
        super(msg);
        pos = position;
    }

    public InternalCompilerError(String msg, Position position, Throwable cause)
    {
        super(msg, cause);
        pos = position;
    }

    public Position position()
    {
        return pos;
    }

    public String message()
    {
        return super.getMessage();
    }

    public String getMessage()
    {
        return pos != null ? pos + ": " + message() : message();
    }

    Position pos;
}
