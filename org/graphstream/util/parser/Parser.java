// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package org.graphstream.util.parser;

import java.io.IOException;

// Referenced classes of package org.graphstream.util.parser:
//            ParseException

public interface Parser
{

    public abstract void all()
        throws IOException, ParseException;

    public abstract void open()
        throws IOException, ParseException;

    public abstract boolean next()
        throws IOException, ParseException;

    public abstract void close()
        throws IOException;
}
