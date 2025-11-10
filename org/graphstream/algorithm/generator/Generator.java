// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Generator.java

package org.graphstream.algorithm.generator;

import org.graphstream.stream.Source;

public interface Generator
    extends Source
{

    public abstract void begin();

    public abstract boolean nextEvents();

    public abstract void end();
}
