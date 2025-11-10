// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TwoColumnOutput.java

package org.jf.util;

import java.io.*;

// Referenced classes of package org.jf.util:
//            StringWrapper

public final class TwoColumnOutput
{

    public TwoColumnOutput(Writer out, int leftWidth, int rightWidth, String spacer)
    {
        leftLines = null;
        rightLines = null;
        if(leftWidth < 1)
            throw new IllegalArgumentException("leftWidth < 1");
        if(rightWidth < 1)
        {
            throw new IllegalArgumentException("rightWidth < 1");
        } else
        {
            this.out = out;
            this.leftWidth = leftWidth;
            this.rightWidth = rightWidth;
            this.spacer = spacer;
            return;
        }
    }

    public TwoColumnOutput(OutputStream out, int leftWidth, int rightWidth, String spacer)
    {
        this(((Writer) (new OutputStreamWriter(out))), leftWidth, rightWidth, spacer);
    }

    public void write(String left, String right)
        throws IOException
    {
        leftLines = StringWrapper.wrapString(left, leftWidth, leftLines);
        rightLines = StringWrapper.wrapString(right, rightWidth, rightLines);
        int leftCount = leftLines.length;
        int rightCount = rightLines.length;
        for(int i = 0; i < leftCount || i < rightCount; i++)
        {
            String leftLine = null;
            String rightLine = null;
            if(i < leftCount)
            {
                leftLine = leftLines[i];
                if(leftLine == null)
                    leftCount = i;
            }
            if(i < rightCount)
            {
                rightLine = rightLines[i];
                if(rightLine == null)
                    rightCount = i;
            }
            if(leftLine == null && rightLine == null)
                continue;
            int written = 0;
            if(leftLine != null)
            {
                out.write(leftLine);
                written = leftLine.length();
            }
            int remaining = leftWidth - written;
            if(remaining > 0)
                writeSpaces(out, remaining);
            out.write(spacer);
            if(rightLine != null)
                out.write(rightLine);
            out.write(10);
        }

    }

    private static void writeSpaces(Writer out, int amt)
        throws IOException
    {
        for(; amt > 0; amt--)
            out.write(32);

    }

    private final Writer out;
    private final int leftWidth;
    private final int rightWidth;
    private final String spacer;
    private String leftLines[];
    private String rightLines[];
}
