// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LexicalError.java

package ppg.lex;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package ppg.lex:
//            LexerResult

public class LexicalError extends Exception
    implements LexerResult
{

    public LexicalError(String filename, int lineNumber, String message)
    {
        this.message = message;
        this.filename = filename;
        this.lineNumber = lineNumber;
    }

    public void unparse(OutputStream o)
        throws IOException
    {
        o.write(toString().getBytes());
    }

    public String toString()
    {
        return filename + "(" + lineNumber + ") : Lexical error : " + message;
    }

    public String filename()
    {
        return filename;
    }

    public String getMessage()
    {
        return toString();
    }

    public int lineNumber()
    {
        return lineNumber;
    }

    private String filename;
    private int lineNumber;
    private String message;
}
