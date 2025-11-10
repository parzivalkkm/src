// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            DERApplicationSpecific, DERSequence, DERSet, DERTaggedObject, 
//            DERUnknownTag, DERBoolean, DERInteger, DEREnumerated, 
//            DERObjectIdentifier, DERBitString, DERNumericString, DERUTF8String, 
//            DERPrintableString, DERIA5String, DERT61String, DERVisibleString, 
//            DERGeneralString, DERUniversalString, DERBMPString, DEROctetString, 
//            DERUTCTime, DERGeneralizedTime, BERConstructedOctetString, DefiniteLengthInputStream, 
//            ASN1EncodableVector, BERSequence, BERSet, BERTaggedObject, 
//            DERTags, DERNull, BERNull, DERObject, 
//            DEROutputStream

public class ASN1InputStream extends FilterInputStream
    implements DERTags
{

    public ASN1InputStream(InputStream inputstream)
    {
        super(inputstream);
        eofFound = false;
        limit = 0x7fffffff;
    }

    public ASN1InputStream(byte abyte0[])
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))), abyte0.length);
    }

    public ASN1InputStream(InputStream inputstream, int i)
    {
        super(inputstream);
        eofFound = false;
        limit = 0x7fffffff;
        limit = i;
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
            if(i >= limit)
                throw new IOException("corrupted stream - out of bounds length found");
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
        while((j = read(abyte0, abyte0.length - i, i)) > 0) 
            if((i -= j) == 0)
                return;
        if(i != 0)
            throw new EOFException("EOF encountered in middle of object");
        else
            return;
    }

    protected DERObject buildObject(int i, int j, int k)
        throws IOException
    {
        if((i & 0x40) != 0)
            return new DERApplicationSpecific(j, readDefiniteLengthFully(k));
        boolean flag = (i & 0x20) != 0;
        if(flag)
        {
            switch(i)
            {
            case 48: // '0'
                return new DERSequence(buildDerEncodableVector(k));

            case 49: // '1'
                return new DERSet(buildDerEncodableVector(k), false);

            case 36: // '$'
                return buildDerConstructedOctetString(k);
            }
            if((i & 0x80) != 0)
            {
                if(k == 0)
                    return new DERTaggedObject(false, j, new DERSequence());
                ASN1EncodableVector asn1encodablevector = buildDerEncodableVector(k);
                if(asn1encodablevector.size() == 1)
                    return new DERTaggedObject(j, asn1encodablevector.get(0));
                else
                    return new DERTaggedObject(false, j, new DERSequence(asn1encodablevector));
            } else
            {
                return new DERUnknownTag(i, readDefiniteLengthFully(k));
            }
        }
        byte abyte0[] = readDefiniteLengthFully(k);
        switch(i)
        {
        case 5: // '\005'
            return DERNull.INSTANCE;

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

        case 18: // '\022'
            return new DERNumericString(abyte0);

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

        case 27: // '\033'
            return new DERGeneralString(abyte0);

        case 28: // '\034'
            return new DERUniversalString(abyte0);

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
            if(abyte0.length == 0)
                return new DERTaggedObject(false, j, DERNull.INSTANCE);
            else
                return new DERTaggedObject(false, j, new DEROctetString(abyte0));
        } else
        {
            return new DERUnknownTag(i, abyte0);
        }
    }

    private byte[] readDefiniteLengthFully(int i)
        throws IOException
    {
        byte abyte0[] = new byte[i];
        readFully(abyte0);
        return abyte0;
    }

    private byte[] readIndefiniteLengthFully()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        int i;
        for(int j = read(); (i = read()) >= 0 && (j != 0 || i != 0); j = i)
            bytearrayoutputstream.write(j);

        return bytearrayoutputstream.toByteArray();
    }

    private BERConstructedOctetString buildConstructedOctetString(DERObject derobject)
        throws IOException
    {
        Vector vector = new Vector();
        DERObject derobject1;
        while((derobject1 = readObject()) != derobject) 
            vector.addElement(derobject1);
        return new BERConstructedOctetString(vector);
    }

    private BERConstructedOctetString buildDerConstructedOctetString(int i)
        throws IOException
    {
        DefiniteLengthInputStream definitelengthinputstream = new DefiniteLengthInputStream(this, i);
        ASN1InputStream asn1inputstream = new ASN1InputStream(definitelengthinputstream, i);
        return asn1inputstream.buildConstructedOctetString(null);
    }

    private ASN1EncodableVector buildEncodableVector(DERObject derobject)
        throws IOException
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        DERObject derobject1;
        while((derobject1 = readObject()) != derobject) 
            asn1encodablevector.add(derobject1);
        return asn1encodablevector;
    }

    private ASN1EncodableVector buildDerEncodableVector(int i)
        throws IOException
    {
        DefiniteLengthInputStream definitelengthinputstream = new DefiniteLengthInputStream(this, i);
        ASN1InputStream asn1inputstream = new ASN1InputStream(definitelengthinputstream, i);
        return asn1inputstream.buildEncodableVector(null);
    }

    public DERObject readObject()
        throws IOException
    {
        int i = read();
        if(i == -1)
            if(eofFound)
            {
                throw new EOFException("attempt to read past end of file.");
            } else
            {
                eofFound = true;
                return null;
            }
        int j = 0;
        if((i & 0x80) != 0 || (i & 0x40) != 0)
            j = readTagNumber(i);
        int k = readLength();
        if(k < 0)
        {
            switch(i)
            {
            case 5: // '\005'
                return BERNull.INSTANCE;

            case 48: // '0'
                return new BERSequence(buildEncodableVector(END_OF_STREAM));

            case 49: // '1'
                return new BERSet(buildEncodableVector(END_OF_STREAM), false);

            case 36: // '$'
                return buildConstructedOctetString(END_OF_STREAM);
            }
            if((i & 0x80) != 0)
            {
                if((i & 0x20) == 0)
                {
                    byte abyte0[] = readIndefiniteLengthFully();
                    return new BERTaggedObject(false, j, new DEROctetString(abyte0));
                }
                ASN1EncodableVector asn1encodablevector = buildEncodableVector(END_OF_STREAM);
                if(asn1encodablevector.size() == 0)
                    return new DERTaggedObject(j);
                if(asn1encodablevector.size() == 1)
                    return new BERTaggedObject(j, asn1encodablevector.get(0));
                else
                    return new BERTaggedObject(false, j, new BERSequence(asn1encodablevector));
            } else
            {
                throw new IOException("unknown BER object encountered");
            }
        }
        if(i == 0 && k == 0)
            return END_OF_STREAM;
        else
            return buildObject(i, j, k);
    }

    private int readTagNumber(int i)
        throws IOException
    {
        int j = i & 0x1f;
        if(j == 31)
        {
            int k = read();
            j = 0;
            for(; k >= 0 && (k & 0x80) != 0; k = read())
            {
                j |= k & 0x7f;
                j <<= 7;
            }

            if(k < 0)
            {
                eofFound = true;
                throw new EOFException("EOF found inside tag value.");
            }
            j |= k & 0x7f;
        }
        return j;
    }

    private static final DERObject END_OF_STREAM = new DERObject() {

        void encode(DEROutputStream deroutputstream)
            throws IOException
        {
            throw new IOException("Eeek!");
        }

        public int hashCode()
        {
            return 0;
        }

        public boolean equals(Object obj)
        {
            return obj == this;
        }

    }
;
    boolean eofFound;
    int limit;

}
