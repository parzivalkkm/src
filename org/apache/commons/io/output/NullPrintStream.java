// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullPrintStream.java

package org.apache.commons.io.output;

import java.io.PrintStream;

// Referenced classes of package org.apache.commons.io.output:
//            NullOutputStream

public class NullPrintStream extends PrintStream
{

    public NullPrintStream()
    {
        super(NullOutputStream.NULL_OUTPUT_STREAM);
    }

    public static final NullPrintStream NULL_PRINT_STREAM = new NullPrintStream();

}
