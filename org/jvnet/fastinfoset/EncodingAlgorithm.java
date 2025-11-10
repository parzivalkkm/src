// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingAlgorithm.java

package org.jvnet.fastinfoset;

import java.io.*;

// Referenced classes of package org.jvnet.fastinfoset:
//            EncodingAlgorithmException

public interface EncodingAlgorithm
{

    public abstract Object decodeFromBytes(byte abyte0[], int i, int j)
        throws EncodingAlgorithmException;

    public abstract Object decodeFromInputStream(InputStream inputstream)
        throws EncodingAlgorithmException, IOException;

    public abstract void encodeToOutputStream(Object obj, OutputStream outputstream)
        throws EncodingAlgorithmException, IOException;

    public abstract Object convertFromCharacters(char ac[], int i, int j)
        throws EncodingAlgorithmException;

    public abstract void convertToCharacters(Object obj, StringBuffer stringbuffer)
        throws EncodingAlgorithmException;
}
