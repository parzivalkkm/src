// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompoundAttribute.java

package org.graphstream.graph;

import java.util.HashMap;

public interface CompoundAttribute
{

    public abstract HashMap toHashMap();

    public abstract String getKey();
}
