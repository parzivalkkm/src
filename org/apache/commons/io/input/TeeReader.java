// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TeeReader.java

package org.apache.commons.io.input;

import java.io.*;
import java.nio.Buffer;
import java.nio.CharBuffer;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.input:
//            ProxyReader

public class TeeReader extends ProxyReader
{

    public TeeReader(Reader input, Writer branch)
    {
        this(input, branch, false);
    }

    public TeeReader(Reader input, Writer branch, boolean closeBranch)
    {
        super(input);
        this.branch = branch;
        this.closeBranch = closeBranch;
    }

    public void close()
        throws IOException
    {
        super.close();
        if(closeBranch)
            branch.close();
        break MISSING_BLOCK_LABEL_38;
        Exception exception;
        exception;
        if(closeBranch)
            branch.close();
        throw exception;
    }

    public int read()
        throws IOException
    {
        int ch = super.read();
        if(ch != -1)
            branch.write(ch);
        return ch;
    }

    public int read(char chr[])
        throws IOException
    {
        int n = super.read(chr);
        if(n != -1)
            branch.write(chr, 0, n);
        return n;
    }

    public int read(char chr[], int st, int end)
        throws IOException
    {
        int n = super.read(chr, st, end);
        if(n != -1)
            branch.write(chr, st, n);
        return n;
    }

    public int read(CharBuffer target)
        throws IOException
    {
        int originalPosition;
        int n;
        int newPosition;
        int newLimit;
        originalPosition = target.position();
        n = super.read(target);
        if(n == -1)
            break MISSING_BLOCK_LABEL_80;
        newPosition = target.position();
        newLimit = target.limit();
        target.position(originalPosition).limit(newPosition);
        branch.append(target);
        target.position(newPosition).limit(newLimit);
        break MISSING_BLOCK_LABEL_80;
        Exception exception;
        exception;
        target.position(newPosition).limit(newLimit);
        throw exception;
        return n;
    }

    private final Writer branch;
    private final boolean closeBranch;
}
