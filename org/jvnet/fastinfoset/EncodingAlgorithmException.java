// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingAlgorithmException.java

package org.jvnet.fastinfoset;


// Referenced classes of package org.jvnet.fastinfoset:
//            FastInfosetException

public class EncodingAlgorithmException extends FastInfosetException
{

    public EncodingAlgorithmException(String message)
    {
        super(message);
    }

    public EncodingAlgorithmException(String message, Exception e)
    {
        super(message, e);
    }

    public EncodingAlgorithmException(Exception e)
    {
        super(e);
    }
}
