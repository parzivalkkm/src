// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Escaper.java

package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;


public interface Escaper
{

    public abstract String escape(String s);

    public abstract Appendable escape(Appendable appendable);
}
