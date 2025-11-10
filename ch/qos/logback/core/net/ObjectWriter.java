// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectWriter.java

package ch.qos.logback.core.net;

import java.io.IOException;

public interface ObjectWriter
{

    public abstract void write(Object obj)
        throws IOException;
}
