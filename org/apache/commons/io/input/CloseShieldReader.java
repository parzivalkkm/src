// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CloseShieldReader.java

package org.apache.commons.io.input;

import java.io.Reader;

// Referenced classes of package org.apache.commons.io.input:
//            ProxyReader, ClosedReader

public class CloseShieldReader extends ProxyReader
{

    public CloseShieldReader(Reader in)
    {
        super(in);
    }

    public void close()
    {
        in = ClosedReader.CLOSED_READER;
    }
}
