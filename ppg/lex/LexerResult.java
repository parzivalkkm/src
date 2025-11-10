// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LexerResult.java

package ppg.lex;

import java.io.IOException;
import java.io.OutputStream;

interface LexerResult
{

    public abstract void unparse(OutputStream outputstream)
        throws IOException;

    public abstract int lineNumber();
}
