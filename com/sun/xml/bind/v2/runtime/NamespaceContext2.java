// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceContext2.java

package com.sun.xml.bind.v2.runtime;

import javax.xml.namespace.NamespaceContext;

public interface NamespaceContext2
    extends NamespaceContext
{

    public abstract String declareNamespace(String s, String s1, boolean flag);

    public abstract int force(String s, String s1);
}
