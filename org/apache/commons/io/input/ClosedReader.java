// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClosedReader.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import org.apache.commons.io.IOUtils;

public class ClosedReader extends Reader
{

    public ClosedReader()
    {
    }

    public int read(char cbuf[], int off, int len)
    {
        return -1;
    }

    public void close()
        throws IOException
    {
    }

    public static final ClosedReader CLOSED_READER = new ClosedReader();

}
