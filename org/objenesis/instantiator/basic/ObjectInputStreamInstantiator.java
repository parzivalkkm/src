// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectInputStreamInstantiator.java

package org.objenesis.instantiator.basic;

import java.io.*;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class ObjectInputStreamInstantiator
    implements ObjectInstantiator
{
    private static class MockStream extends InputStream
    {

        private static void initialize()
        {
            try
            {
                ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
                DataOutputStream dout = new DataOutputStream(byteOut);
                dout.writeShort(-21267);
                dout.writeShort(5);
                HEADER = byteOut.toByteArray();
                byteOut = new ByteArrayOutputStream();
                dout = new DataOutputStream(byteOut);
                dout.writeByte(115);
                dout.writeByte(113);
                dout.writeInt(0x7e0000);
                REPEATING_DATA = byteOut.toByteArray();
            }
            catch(IOException e)
            {
                throw new Error((new StringBuilder()).append("IOException: ").append(e.getMessage()).toString());
            }
        }

        private void advanceBuffer()
        {
            pointer = 0;
            sequence = NEXT[sequence];
            data = buffers[sequence];
        }

        public int read()
        {
            int result = data[pointer++];
            if(pointer >= data.length)
                advanceBuffer();
            return result;
        }

        public int available()
        {
            return 0x7fffffff;
        }

        public int read(byte b[], int off, int len)
        {
            int left = len;
            for(int remaining = data.length - pointer; remaining <= left; remaining = data.length - pointer)
            {
                System.arraycopy(data, pointer, b, off, remaining);
                off += remaining;
                left -= remaining;
                advanceBuffer();
            }

            if(left > 0)
            {
                System.arraycopy(data, pointer, b, off, left);
                pointer += left;
            }
            return len;
        }

        private int pointer;
        private byte data[];
        private int sequence;
        private static final int NEXT[] = {
            1, 2, 2
        };
        private final byte buffers[][];
        private static byte HEADER[];
        private static byte REPEATING_DATA[];

        static 
        {
            initialize();
        }

        public MockStream(Class clazz)
        {
            pointer = 0;
            sequence = 0;
            data = HEADER;
            ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
            DataOutputStream dout = new DataOutputStream(byteOut);
            try
            {
                dout.writeByte(115);
                dout.writeByte(114);
                dout.writeUTF(clazz.getName());
                dout.writeLong(ObjectStreamClass.lookup(clazz).getSerialVersionUID());
                dout.writeByte(2);
                dout.writeShort(0);
                dout.writeByte(120);
                dout.writeByte(112);
            }
            catch(IOException e)
            {
                throw new Error((new StringBuilder()).append("IOException: ").append(e.getMessage()).toString());
            }
            byte firstData[] = byteOut.toByteArray();
            buffers = (new byte[][] {
                HEADER, firstData, REPEATING_DATA
            });
        }
    }


    public ObjectInputStreamInstantiator(Class clazz)
    {
        if(java/io/Serializable.isAssignableFrom(clazz))
            try
            {
                inputStream = new ObjectInputStream(new MockStream(clazz));
            }
            catch(IOException e)
            {
                throw new Error((new StringBuilder()).append("IOException: ").append(e.getMessage()).toString());
            }
        else
            throw new ObjenesisException(new NotSerializableException((new StringBuilder()).append(clazz).append(" not serializable").toString()));
    }

    public Object newInstance()
    {
        try
        {
            return inputStream.readObject();
        }
        catch(ClassNotFoundException e)
        {
            throw new Error((new StringBuilder()).append("ClassNotFoundException: ").append(e.getMessage()).toString());
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final ObjectInputStream inputStream;
}
