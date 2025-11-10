// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            IndefiniteLengthInputStream, BEROctetStringParser, ASN1ObjectParser, BERSequenceParser, 
//            BERSetParser, BERTaggedObjectParser, DefiniteLengthInputStream, DERInteger, 
//            DERObjectIdentifier, DEROctetString, DERSequence, DERSet, 
//            ASN1InputStream, ASN1EncodableVector, BERNull, DERNull, 
//            DEREncodable

public class ASN1StreamParser
{

    public ASN1StreamParser(InputStream inputstream)
    {
        this(inputstream, 0x7fffffff);
    }

    public ASN1StreamParser(InputStream inputstream, int i)
    {
        _in = inputstream;
        _limit = i;
    }

    public ASN1StreamParser(byte abyte0[])
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))), abyte0.length);
    }

    InputStream getParentStream()
    {
        return _in;
    }

    private int readLength()
        throws IOException
    {
        int i = _in.read();
        if(i < 0)
            throw new EOFException("EOF found when length expected");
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
                int l = _in.read();
                if(l < 0)
                    throw new EOFException("EOF found reading length");
                i = (i << 8) + l;
            }

            if(i < 0)
                throw new IOException("corrupted stream - negative length found");
            if(i >= _limit)
                throw new IOException("corrupted stream - out of bounds length found");
        }
        return i;
    }

    public DEREncodable readObject()
        throws IOException
    {
        int i = _in.read();
        if(i == -1)
            if(_eofFound)
            {
                throw new EOFException("attempt to read past end of file.");
            } else
            {
                _eofFound = true;
                return null;
            }
        set00Check(false);
        int j = i & 0xffffffdf;
        int k = j;
        if((i & 0x80) != 0)
        {
            k = i & 0x1f;
            if(k == 31)
            {
                k = 0;
                int l;
                for(l = _in.read(); l >= 0 && (l & 0x80) != 0; l = _in.read())
                {
                    k |= l & 0x7f;
                    k <<= 7;
                }

                if(l < 0)
                {
                    _eofFound = true;
                    throw new EOFException("EOF encountered inside tag value.");
                }
                k |= l & 0x7f;
            }
        }
        int i1 = readLength();
        if(i1 < 0)
        {
            IndefiniteLengthInputStream indefinitelengthinputstream = new IndefiniteLengthInputStream(_in);
            switch(j)
            {
            case 5: // '\005'
                while(indefinitelengthinputstream.read() >= 0) ;
                return BERNull.INSTANCE;

            case 4: // '\004'
                return new BEROctetStringParser(new ASN1ObjectParser(i, k, indefinitelengthinputstream));

            case 16: // '\020'
                return new BERSequenceParser(new ASN1ObjectParser(i, k, indefinitelengthinputstream));

            case 17: // '\021'
                return new BERSetParser(new ASN1ObjectParser(i, k, indefinitelengthinputstream));
            }
            return new BERTaggedObjectParser(i, k, indefinitelengthinputstream);
        }
        DefiniteLengthInputStream definitelengthinputstream = new DefiniteLengthInputStream(_in, i1);
        switch(j)
        {
        case 2: // '\002'
            return new DERInteger(definitelengthinputstream.toByteArray());

        case 5: // '\005'
            definitelengthinputstream.toByteArray();
            return DERNull.INSTANCE;

        case 6: // '\006'
            return new DERObjectIdentifier(definitelengthinputstream.toByteArray());

        case 4: // '\004'
            return new DEROctetString(definitelengthinputstream.toByteArray());

        case 16: // '\020'
            return (new DERSequence(loadVector(definitelengthinputstream, i1))).parser();

        case 17: // '\021'
            return (new DERSet(loadVector(definitelengthinputstream, i1))).parser();

        case 3: // '\003'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        default:
            return new BERTaggedObjectParser(i, k, definitelengthinputstream);
        }
    }

    private void set00Check(boolean flag)
    {
        if(_in instanceof IndefiniteLengthInputStream)
            ((IndefiniteLengthInputStream)_in).setEofOn00(flag);
    }

    private ASN1EncodableVector loadVector(InputStream inputstream, int i)
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(inputstream, i);
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        DERObject derobject;
        while((derobject = asn1inputstream.readObject()) != null) 
            asn1encodablevector.add(derobject);
        return asn1encodablevector;
    }

    InputStream _in;
    private int _limit;
    private boolean _eofFound;
}
