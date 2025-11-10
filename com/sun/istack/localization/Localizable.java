// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Localizable.java

package com.sun.istack.localization;

import java.util.Locale;
import java.util.ResourceBundle;

public interface Localizable
{

    public abstract String getKey();

    public abstract Object[] getArguments();

    public abstract String getResourceBundleName();

    public abstract ResourceBundle getResourceBundle(Locale locale);

    public static final String NOT_LOCALIZABLE = "\0";
}
