// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;
import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.sasn1:
//            DerObject

/**
 * @deprecated Class Asn1ObjectIdentifier is deprecated
 */

public class Asn1ObjectIdentifier extends DerObject
{
    private static class OIDTokenizer
    {

        public boolean hasMoreTokens()
        {
            return index != -1;
        }

        public String nextToken()
        {
            if(index == -1)
                return null;
            int i = oid.indexOf('.', index);
            if(i == -1)
            {
                String s = oid.substring(index);
                index = -1;
                return s;
            } else
            {
                String s1 = oid.substring(index, i);
                index = i + 1;
                return s1;
            }
        }

        private String oid;
        private int index;

        public OIDTokenizer(String s)
        {
            oid = s;
            index = 0;
        }
    }


    Asn1ObjectIdentifier(int i, byte abyte0[])
        throws IOException
    {
        super(i, 6, abyte0);
        StringBuffer stringbuffer = new StringBuffer();
        long l = 0L;
        boolean flag = true;
        boolean flag1 = false;
        BigInteger biginteger = null;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        do
        {
            int j;
            if((j = bytearrayinputstream.read()) < 0)
                break;
            if(l < 0x80000000000000L)
            {
                l = l * 128L + (long)(j & 0x7f);
                if((j & 0x80) == 0)
                {
                    if(flag)
                    {
                        switch((int)l / 40)
                        {
                        case 0: // '\0'
                            stringbuffer.append('0');
                            break;

                        case 1: // '\001'
                            stringbuffer.append('1');
                            l -= 40L;
                            break;

                        default:
                            stringbuffer.append('2');
                            l -= 80L;
                            break;
                        }
                        flag = false;
                    }
                    stringbuffer.append('.');
                    stringbuffer.append(l);
                    l = 0L;
                }
            } else
            {
                if(biginteger == null)
                    biginteger = BigInteger.valueOf(l);
                biginteger = biginteger.shiftLeft(7);
                biginteger = biginteger.or(BigInteger.valueOf(j & 0x7f));
                if((j & 0x80) == 0)
                {
                    stringbuffer.append('.');
                    stringbuffer.append(biginteger);
                    biginteger = null;
                    l = 0L;
                }
            }
        } while(true);
        _oid = stringbuffer.toString();
    }

    public Asn1ObjectIdentifier(String s)
        throws IllegalArgumentException
    {
        super(0, 6, toByteArray(s));
        _oid = s;
    }

    public String toString()
    {
        return _oid;
    }

    public int hashCode()
    {
        return _oid.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof Asn1ObjectIdentifier))
            return false;
        else
            return _oid.equals(((Asn1ObjectIdentifier)obj)._oid);
    }

    private static void writeField(OutputStream outputstream, long l)
        throws IOException
    {
        if(l >= 128L)
        {
            if(l >= 16384L)
            {
                if(l >= 0x200000L)
                {
                    if(l >= 0x10000000L)
                    {
                        if(l >= 0x800000000L)
                        {
                            if(l >= 0x40000000000L)
                            {
                                if(l >= 0x2000000000000L)
                                {
                                    if(l >= 0x100000000000000L)
                                        outputstream.write((int)(l >> 56) | 0x80);
                                    outputstream.write((int)(l >> 49) | 0x80);
                                }
                                outputstream.write((int)(l >> 42) | 0x80);
                            }
                            outputstream.write((int)(l >> 35) | 0x80);
                        }
                        outputstream.write((int)(l >> 28) | 0x80);
                    }
                    outputstream.write((int)(l >> 21) | 0x80);
                }
                outputstream.write((int)(l >> 14) | 0x80);
            }
            outputstream.write((int)(l >> 7) | 0x80);
        }
        outputstream.write((int)l & 0x7f);
    }

    private static void writeField(OutputStream outputstream, BigInteger biginteger)
        throws IOException
    {
        int i = (biginteger.bitLength() + 6) / 7;
        if(i == 0)
        {
            outputstream.write(0);
        } else
        {
            BigInteger biginteger1 = biginteger;
            byte abyte0[] = new byte[i];
            for(int j = i - 1; j >= 0; j--)
            {
                abyte0[j] = (byte)(biginteger1.intValue() & 0x7f | 0x80);
                biginteger1 = biginteger1.shiftRight(7);
            }

            abyte0[i - 1] &= 0x7f;
            outputstream.write(abyte0);
        }
    }

    private static byte[] toByteArray(String s)
        throws IllegalArgumentException
    {
        OIDTokenizer oidtokenizer = new OIDTokenizer(s);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            writeField(bytearrayoutputstream, Integer.parseInt(oidtokenizer.nextToken()) * 40 + Integer.parseInt(oidtokenizer.nextToken()));
            while(oidtokenizer.hasMoreTokens()) 
            {
                String s1 = oidtokenizer.nextToken();
                if(s1.length() < 18)
                    writeField(bytearrayoutputstream, Long.parseLong(s1));
                else
                    writeField(bytearrayoutputstream, new BigInteger(s1));
            }
        }
        catch(NumberFormatException numberformatexception)
        {
            throw new IllegalArgumentException("exception parsing field value: " + numberformatexception.getMessage());
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("exception converting to bytes: " + ioexception.getMessage());
        }
        return bytearrayoutputstream.toByteArray();
    }

    private String _oid;
}
