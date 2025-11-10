// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;
import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, OIDTokenizer, 
//            DEROutputStream, DERObject

public class DERObjectIdentifier extends ASN1Object
{

    public static DERObjectIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERObjectIdentifier))
            return (DERObjectIdentifier)obj;
        if(obj instanceof ASN1OctetString)
            return new DERObjectIdentifier(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERObjectIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    DERObjectIdentifier(byte abyte0[])
    {
        StringBuffer stringbuffer = new StringBuffer();
        long l = 0L;
        BigInteger biginteger = null;
        boolean flag = true;
        for(int i = 0; i != abyte0.length; i++)
        {
            int j = abyte0[i] & 0xff;
            if(l < 0x80000000000000L)
            {
                l = l * 128L + (long)(j & 0x7f);
                if((j & 0x80) != 0)
                    continue;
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
                continue;
            }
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

        identifier = stringbuffer.toString();
    }

    public DERObjectIdentifier(String s)
    {
        if(!isValidIdentifier(s))
        {
            throw new IllegalArgumentException("string " + s + " not an OID");
        } else
        {
            identifier = s;
            return;
        }
    }

    public String getId()
    {
        return identifier;
    }

    private void writeField(OutputStream outputstream, long l)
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

    private void writeField(OutputStream outputstream, BigInteger biginteger)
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

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        OIDTokenizer oidtokenizer = new OIDTokenizer(identifier);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream1 = new DEROutputStream(bytearrayoutputstream);
        writeField(bytearrayoutputstream, Integer.parseInt(oidtokenizer.nextToken()) * 40 + Integer.parseInt(oidtokenizer.nextToken()));
        while(oidtokenizer.hasMoreTokens()) 
        {
            String s = oidtokenizer.nextToken();
            if(s.length() < 18)
                writeField(bytearrayoutputstream, Long.parseLong(s));
            else
                writeField(bytearrayoutputstream, new BigInteger(s));
        }
        deroutputstream1.close();
        byte abyte0[] = bytearrayoutputstream.toByteArray();
        deroutputstream.writeEncoded(6, abyte0);
    }

    public int hashCode()
    {
        return identifier.hashCode();
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERObjectIdentifier))
            return false;
        else
            return identifier.equals(((DERObjectIdentifier)derobject).identifier);
    }

    public String toString()
    {
        return getId();
    }

    private static boolean isValidIdentifier(String s)
    {
        if(s.length() < 3 || s.charAt(1) != '.')
            return false;
        char c = s.charAt(0);
        if(c < '0' || c > '2')
            return false;
        boolean flag = false;
        for(int i = s.length() - 1; i >= 2; i--)
        {
            char c1 = s.charAt(i);
            if('0' <= c1 && c1 <= '9')
            {
                flag = true;
                continue;
            }
            if(c1 == '.')
            {
                if(!flag)
                    return false;
                flag = false;
            } else
            {
                return false;
            }
        }

        return flag;
    }

    String identifier;
}
