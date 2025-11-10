// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicAnnotation.java

package org.jf.dexlib2.iface;

import java.util.Set;

public interface BasicAnnotation
{

    public abstract String getType();

    public abstract Set getElements();
}
