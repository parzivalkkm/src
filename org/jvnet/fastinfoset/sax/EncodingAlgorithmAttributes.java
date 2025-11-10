// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingAlgorithmAttributes.java

package org.jvnet.fastinfoset.sax;

import org.xml.sax.Attributes;

public interface EncodingAlgorithmAttributes
    extends Attributes
{

    public abstract String getAlgorithmURI(int i);

    public abstract int getAlgorithmIndex(int i);

    public abstract Object getAlgorithmData(int i);

    public abstract String getAlpababet(int i);

    public abstract boolean getToIndex(int i);
}
