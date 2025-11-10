// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            BERInputStream, DERConstructedSequence, ASN1EncodableVector, DERConstructedSet, 
//            DERBoolean, DERInteger, DEREnumerated, DERObjectIdentifier, 
//            DERBitString, DERUTF8String, DERPrintableString, DERIA5String, 
//            DERT61String, DERVisibleString, DERUniversalString, DERGeneralString, 
//            DERBMPString, DEROctetString, DERUTCTime, DERGeneralizedTime, 
//            DERTaggedObject, DERNull, DERUnknownTag, DERTags, 
//            DERObject

/**
 * @deprecated Class DERInputStream is deprecated
 */

public class DERInputStream extends FilterInputStream
    implements DERTags
{

    /**
     * @deprecated Method DERInputStream is deprecated
     */

    public DERInputStream(InputStream inputstream)
    {
        super(inputstream);
    }

    protected int readLength()
        throws IOException
    {
        int i = read();
        if(i < 0)
            throw new IOException("EOF found when length expected");
        if(i == 128)
            return -1;
        if(i > 127)
        {
            int j = i & 0x7f;
            if(j > 4)
                throw new IOException("DER length more than 4 bytes");
            i = 0;
            for(int k = 0; k < j; k++)
            {
                int l = read();
                if(l < 0)
                    throw new IOException("EOF found reading length");
                i = (i << 8) + l;
            }

            if(i < 0)
                throw new IOException("corrupted stream - negative length found");
        }
        return i;
    }

    protected void readFully(byte abyte0[])
        throws IOException
    {
        int i = abyte0.length;
        if(i == 0)
            return;
        int j;
        for(; i > 0; i -= j)
        {
            j = read(abyte0, abyte0.length - i, i);
            if(j < 0)
                throw new EOFException("unexpected end of stream");
        }

    }

    protected DERObject buildObject(int i, byte abyte0[])
        throws IOException
    {
        switch(i)
        {
        case 5: // '\005'
            return null;

        case 48: // '0'
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            BERInputStream berinputstream = new BERInputStream(bytearrayinputstream);
            DERConstructedSequence derconstructedsequence = new DERConstructedSequence();
            do
                try
                {
                    DERObject derobject = berinputstream.readObject();
                    derconstructedsequence.addObject(derobject);
                }
                catch(EOFException eofexception)
                {
                    return derconstructedsequence;
                }
            while(true);

        case 49: // '1'
            ByteArrayInputStream bytearrayinputstream1 = new ByteArrayInputStream(abyte0);
            BERInputStream berinputstream1 = new BERInputStream(bytearrayinputstream1);
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            do
                try
                {
                    DERObject derobject1 = berinputstream1.readObject();
                    asn1encodablevector.add(derobject1);
                }
                catch(EOFException eofexception1)
                {
                    return new DERConstructedSet(asn1encodablevector);
                }
            while(true);

        case 1: // '\001'
            return new DERBoolean(abyte0);

        case 2: // '\002'
            return new DERInteger(abyte0);

        case 10: // '\n'
            return new DEREnumerated(abyte0);

        case 6: // '\006'
            return new DERObjectIdentifier(abyte0);

        case 3: // '\003'
            byte byte0 = abyte0[0];
            byte abyte1[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte1, 0, abyte0.length - 1);
            return new DERBitString(abyte1, byte0);

        case 12: // '\f'
            return new DERUTF8String(abyte0);

        case 19: // '\023'
            return new DERPrintableString(abyte0);

        case 22: // '\026'
            return new DERIA5String(abyte0);

        case 20: // '\024'
            return new DERT61String(abyte0);

        case 26: // '\032'
            return new DERVisibleString(abyte0);

        case 28: // '\034'
            return new DERUniversalString(abyte0);

        case 27: // '\033'
            return new DERGeneralString(abyte0);

        case 30: // '\036'
            return new DERBMPString(abyte0);

        case 4: // '\004'
            return new DEROctetString(abyte0);

        case 23: // '\027'
            return new DERUTCTime(abyte0);

        case 24: // '\030'
            return new DERGeneralizedTime(abyte0);
        }
        if((i & 0x80) != 0)
        {
            if((i & 0x1f) == 31)
                throw new IOException("unsupported high tag encountered");
            if(abyte0.length == 0)
                if((i & 0x20) == 0)
                    return new DERTaggedObject(false, i & 0x1f, new DERNull());
                else
                    return new DERTaggedObject(false, i & 0x1f, new DERConstructedSequence());
            if((i & 0x20) == 0)
                return new DERTaggedObject(false, i & 0x1f, new DEROctetString(abyte0));
            ByteArrayInputStream bytearrayinputstream2 = new ByteArrayInputStream(abyte0);
            BERInputStream berinputstream2 = new BERInputStream(bytearrayinputstream2);
            DERObject derobject2 = berinputstream2.readObject();
            if(berinputstream2.available() == 0)
                return new DERTaggedObject(i & 0x1f, derobject2);
            DERConstructedSequence derconstructedsequence1 = new DERConstructedSequence();
            derconstructedsequence1.addObject(derobject2);
            do
                try
                {
                    DERObject derobject3 = berinputstream2.readObject();
                    derconstructedsequence1.addObject(derobject3);
                }
                catch(EOFException eofexception2)
                {
                    return new DERTaggedObject(false, i & 0x1f, derconstructedsequence1);
                }
            while(true);
        } else
        {
            return new DERUnknownTag(i, abyte0);
        }
    }

    public DERObject readObject()
        throws IOException
    {
        int i = read();
        if(i == -1)
        {
            throw new EOFException();
        } else
        {
            int j = readLength();
            byte abyte0[] = new byte[j];
            readFully(abyte0);
            return buildObject(i, abyte0);
        }
    }
}
