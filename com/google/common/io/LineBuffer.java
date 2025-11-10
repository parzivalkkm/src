// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineBuffer.java

package com.google.common.io;

import java.io.IOException;

abstract class LineBuffer
{

    LineBuffer()
    {
        line = new StringBuilder();
    }

    protected void add(char cbuf[], int off, int len)
        throws IOException
    {
        int pos = off;
        if(sawReturn && len > 0 && finishLine(cbuf[pos] == '\n'))
            pos++;
        int start = pos;
        for(int end = off + len; pos < end; pos++)
            switch(cbuf[pos])
            {
            case 13: // '\r'
                line.append(cbuf, start, pos - start);
                sawReturn = true;
                if(pos + 1 < end && finishLine(cbuf[pos + 1] == '\n'))
                    pos++;
                start = pos + 1;
                break;

            case 10: // '\n'
                line.append(cbuf, start, pos - start);
                finishLine(true);
                start = pos + 1;
                break;
            }

        line.append(cbuf, start, (off + len) - start);
    }

    private boolean finishLine(boolean sawNewline)
        throws IOException
    {
        String separator = sawReturn ? sawNewline ? "\r\n" : "\r" : sawNewline ? "\n" : "";
        handleLine(line.toString(), separator);
        line = new StringBuilder();
        sawReturn = false;
        return sawNewline;
    }

    protected void finish()
        throws IOException
    {
        if(sawReturn || line.length() > 0)
            finishLine(false);
    }

    protected abstract void handleLine(String s, String s1)
        throws IOException;

    private StringBuilder line;
    private boolean sawReturn;
}
