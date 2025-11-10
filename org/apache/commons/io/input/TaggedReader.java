// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaggedReader.java

package org.apache.commons.io.input;

import java.io.*;
import java.util.UUID;
import org.apache.commons.io.TaggedIOException;

// Referenced classes of package org.apache.commons.io.input:
//            ProxyReader

public class TaggedReader extends ProxyReader
{

    public TaggedReader(Reader proxy)
    {
        super(proxy);
    }

    public boolean isCauseOf(Throwable exception)
    {
        return TaggedIOException.isTaggedWith(exception, tag);
    }

    public void throwIfCauseOf(Throwable throwable)
        throws IOException
    {
        TaggedIOException.throwCauseIfTaggedWith(throwable, tag);
    }

    protected void handleIOException(IOException e)
        throws IOException
    {
        throw new TaggedIOException(e, tag);
    }

    private final Serializable tag = UUID.randomUUID();
}
