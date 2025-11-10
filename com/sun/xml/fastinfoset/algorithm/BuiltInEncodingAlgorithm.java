// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuiltInEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;

import java.nio.CharBuffer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jvnet.fastinfoset.EncodingAlgorithm;
import org.jvnet.fastinfoset.EncodingAlgorithmException;

public abstract class BuiltInEncodingAlgorithm
    implements EncodingAlgorithm
{
    public static interface WordListener
    {

        public abstract void word(int i, int j);
    }


    public BuiltInEncodingAlgorithm()
    {
    }

    public abstract int getPrimtiveLengthFromOctetLength(int i)
        throws EncodingAlgorithmException;

    public abstract int getOctetLengthFromPrimitiveLength(int i);

    public abstract void encodeToBytes(Object obj, int i, int j, byte abyte0[], int k);

    public void matchWhiteSpaceDelimnatedWords(CharBuffer cb, WordListener wl)
    {
        Matcher m = SPACE_PATTERN.matcher(cb);
        int i = 0;
        int s = 0;
        while(m.find()) 
        {
            s = m.start();
            if(s != i)
                wl.word(i, s);
            i = m.end();
        }
        if(i != cb.length())
            wl.word(i, cb.length());
    }

    public StringBuilder removeWhitespace(char ch[], int start, int length)
    {
        StringBuilder buf = new StringBuilder();
        int firstNonWS = 0;
        int idx;
        for(idx = 0; idx < length; idx++)
        {
            if(!Character.isWhitespace(ch[idx + start]))
                continue;
            if(firstNonWS < idx)
                buf.append(ch, firstNonWS + start, idx - firstNonWS);
            firstNonWS = idx + 1;
        }

        if(firstNonWS < idx)
            buf.append(ch, firstNonWS + start, idx - firstNonWS);
        return buf;
    }

    protected static final Pattern SPACE_PATTERN = Pattern.compile("\\s");

}
