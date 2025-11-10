// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EscapedReader.java

package soot.util;

import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EscapedReader extends FilterReader
{

    public EscapedReader(Reader fos)
    {
        super(fos);
        mini = new StringBuffer();
        nextch = 0;
    }

    public int read()
        throws IOException
    {
        if(nextF)
        {
            nextF = false;
            return nextch;
        }
        int ch = super.read();
        if(ch != 92)
            return ch;
        mini = new StringBuffer();
        ch = super.read();
        if(ch != 117)
        {
            nextF = true;
            nextch = ch;
            return 92;
        }
        mini.append("\\u");
        for(; mini.length() < 6; mini.append((char)ch))
            ch = super.read();

        ch = Integer.parseInt(mini.substring(2).toString(), 16);
        return ch;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/EscapedReader);
    private StringBuffer mini;
    boolean nextF;
    int nextch;

}
