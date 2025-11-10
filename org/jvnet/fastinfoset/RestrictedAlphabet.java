// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RestrictedAlphabet.java

package org.jvnet.fastinfoset;


public final class RestrictedAlphabet
{

    public RestrictedAlphabet()
    {
    }

    public static final String NUMERIC_CHARACTERS = "0123456789-+.E ";
    public static final int NUMERIC_CHARACTERS_INDEX = 0;
    public static final String DATE_TIME_CHARACTERS = "0123456789-:TZ ";
    public static final int DATE_TIME_CHARACTERS_INDEX = 1;
}
