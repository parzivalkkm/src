// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanner.java

package beaver;

import java.io.IOException;

// Referenced classes of package beaver:
//            Symbol

public abstract class Scanner
{
    public static class Exception extends java.lang.Exception
    {

        public final int line;
        public final int column;

        public Exception(String msg)
        {
            this(0, 0, msg);
        }

        public Exception(int line, int column, String msg)
        {
            super(msg);
            this.line = line;
            this.column = column;
        }
    }


    public Scanner()
    {
    }

    public abstract Symbol nextToken()
        throws IOException, Exception;
}
