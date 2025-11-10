// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyContainer.java

package ch.qos.logback.core.spi;

import java.util.Map;

public interface PropertyContainer
{

    public abstract String getProperty(String s);

    public abstract Map getCopyOfPropertyMap();
}
