// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnicodeReader.java

package org.yaml.snakeyaml.reader;

import java.io.*;
import java.nio.charset.*;

public class UnicodeReader extends Reader
{

    public UnicodeReader(InputStream in)
    {
        internalIn2 = null;
        internalIn = new PushbackInputStream(in, 3);
    }

    public String getEncoding()
    {
        return internalIn2.getEncoding();
    }

    protected void init()
        throws IOException
    {
        if(internalIn2 != null)
            return;
        byte bom[] = new byte[3];
        int n = internalIn.read(bom, 0, bom.length);
        Charset encoding;
        int unread;
        if(bom[0] == -17 && bom[1] == -69 && bom[2] == -65)
        {
            encoding = UTF8;
            unread = n - 3;
        } else
        if(bom[0] == -2 && bom[1] == -1)
        {
            encoding = UTF16BE;
            unread = n - 2;
        } else
        if(bom[0] == -1 && bom[1] == -2)
        {
            encoding = UTF16LE;
            unread = n - 2;
        } else
        {
            encoding = UTF8;
            unread = n;
        }
        if(unread > 0)
            internalIn.unread(bom, n - unread, unread);
        CharsetDecoder decoder = encoding.newDecoder().onUnmappableCharacter(CodingErrorAction.REPORT);
        internalIn2 = new InputStreamReader(internalIn, decoder);
    }

    public void close()
        throws IOException
    {
        init();
        internalIn2.close();
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        init();
        return internalIn2.read(cbuf, off, len);
    }

    private static final Charset UTF8;
    private static final Charset UTF16BE;
    private static final Charset UTF16LE;
    PushbackInputStream internalIn;
    InputStreamReader internalIn2;
    private static final int BOM_SIZE = 3;

    static 
    {
        UTF8 = StandardCharsets.UTF_8;
        UTF16BE = StandardCharsets.UTF_16BE;
        UTF16LE = StandardCharsets.UTF_16LE;
    }
}
