// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filter.java

package org.graphstream.util;

import org.graphstream.graph.Element;

public interface Filter
{

    public abstract boolean isAvailable(Element element);
}
