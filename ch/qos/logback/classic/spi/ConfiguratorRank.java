// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfiguratorRank.java

package ch.qos.logback.classic.spi;

import java.lang.annotation.Annotation;

public interface ConfiguratorRank
    extends Annotation
{

    public abstract int value();

    public static final int FALLBACK = -10;
    public static final int NOMINAL = 0;
    public static final int SERIALIZED_MODEL = 10;
    public static final int DEFAULT = 20;
    public static final int CUSTOM_LOW_PRIORITY = 20;
    public static final int CUSTOM_NORMAL_PRIORITY = 30;
    public static final int CUSTOM_HIGH_PRIORITY = 40;
    public static final int CUSTOM_TOP_PRIORITY = 50;
}
