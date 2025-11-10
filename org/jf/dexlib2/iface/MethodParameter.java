// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodParameter.java

package org.jf.dexlib2.iface;

import java.util.Set;
import org.jf.dexlib2.iface.debug.LocalInfo;
import org.jf.dexlib2.iface.reference.TypeReference;

public interface MethodParameter
    extends TypeReference, LocalInfo
{

    public abstract String getType();

    public abstract Set getAnnotations();

    public abstract String getName();

    public abstract String getSignature();
}
