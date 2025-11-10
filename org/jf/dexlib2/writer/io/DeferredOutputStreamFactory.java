// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeferredOutputStreamFactory.java

package org.jf.dexlib2.writer.io;

import java.io.IOException;

// Referenced classes of package org.jf.dexlib2.writer.io:
//            DeferredOutputStream

public interface DeferredOutputStreamFactory
{

    public abstract DeferredOutputStream makeDeferredOutputStream()
        throws IOException;
}
