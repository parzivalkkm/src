// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageDigestCalculatingInputStream.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Referenced classes of package org.apache.commons.io.input:
//            ObservableInputStream

public class MessageDigestCalculatingInputStream extends ObservableInputStream
{
    public static class MessageDigestMaintainingObserver extends ObservableInputStream.Observer
    {

        public void data(int input)
            throws IOException
        {
            messageDigest.update((byte)input);
        }

        public void data(byte input[], int offset, int length)
            throws IOException
        {
            messageDigest.update(input, offset, length);
        }

        private final MessageDigest messageDigest;

        public MessageDigestMaintainingObserver(MessageDigest messageDigest)
        {
            this.messageDigest = messageDigest;
        }
    }


    public MessageDigestCalculatingInputStream(InputStream inputStream, MessageDigest MessageDigest)
    {
        super(inputStream);
        messageDigest = MessageDigest;
        add(new MessageDigestMaintainingObserver(MessageDigest));
    }

    public MessageDigestCalculatingInputStream(InputStream inputStream, String algorithm)
        throws NoSuchAlgorithmException
    {
        this(inputStream, MessageDigest.getInstance(algorithm));
    }

    public MessageDigestCalculatingInputStream(InputStream inputStream)
        throws NoSuchAlgorithmException
    {
        this(inputStream, MessageDigest.getInstance("MD5"));
    }

    public MessageDigest getMessageDigest()
    {
        return messageDigest;
    }

    private final MessageDigest messageDigest;
}
