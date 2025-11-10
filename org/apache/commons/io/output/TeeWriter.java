// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TeeWriter.java

package org.apache.commons.io.output;

import java.io.Writer;
import java.util.Collection;

// Referenced classes of package org.apache.commons.io.output:
//            ProxyCollectionWriter

public class TeeWriter extends ProxyCollectionWriter
{

    public TeeWriter(Collection writers)
    {
        super(writers);
    }

    public transient TeeWriter(Writer writers[])
    {
        super(writers);
    }
}
