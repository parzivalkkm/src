// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterEscapeHandler.java

package com.sun.xml.bind.marshaller;

import java.io.IOException;
import java.io.Writer;

public interface CharacterEscapeHandler
{

    public abstract void escape(char ac[], int i, int j, boolean flag, Writer writer)
        throws IOException;
}
