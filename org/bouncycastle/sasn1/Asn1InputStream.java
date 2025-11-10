// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            IndefiniteLengthInputStream, Asn1Null, BerOctetString, BerSequence, 
//            BerSet, Asn1TaggedObject, DefiniteLengthInputStream, Asn1Integer, 
//            Asn1ObjectIdentifier, DerOctetString, DerSequence, DerSet, 
//            Asn1Object

/**
 * @deprecated Class Asn1InputStream is deprecated
 */

public class Asn1InputStream
{

    public Asn1InputStream(InputStream inputstream)
    {
        _in = inputstream;
        _limit = 0x7fffffff;
    }

    public Asn1InputStream(InputStream inputstream, int i)
    {
        _in = inputstream;
        _limit = i;
    }

    public Asn1InputStream(byte abyte0[])
    {
        _in = new ByteArrayInputStream(abyte0);
        _limit = abyte0.length;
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
                int l = _in.read();
                if(l < 0)
                    throw new IOException("EOF found reading length");
                i = (i << 8) + l;
            }

            if(i < 0)
                throw new IOException("corrupted stream - negative length found");
            if(i >= _limit)
                throw new IOException("corrupted stream - out of bounds length found");
        }
        return i;
    }

    public Asn1Object readObject()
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
        if(_in instanceof IndefiniteLengthInputStream)
            ((IndefiniteLengthInputStream)_in).setEofOn00(false);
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
                return new Asn1Null(i);

            case 4: // '\004'
                return new BerOctetString(i, indefinitelengthinputstream);

            case 16: // '\020'
                return new BerSequence(i, indefinitelengthinputstream);

            case 17: // '\021'
                return new BerSet(i, indefinitelengthinputstream);
            }
            return new Asn1TaggedObject(i, k, indefinitelengthinputstream);
        }
        DefiniteLengthInputStream definitelengthinputstream = new DefiniteLengthInputStream(_in, i1);
        switch(j)
        {
        case 2: // '\002'
            return new Asn1Integer(i, definitelengthinputstream.toByteArray());

        case 5: // '\005'
            return new Asn1Null(i);

        case 6: // '\006'
            return new Asn1ObjectIdentifier(i, definitelengthinputstream.toByteArray());

        case 4: // '\004'
            return new DerOctetString(i, definitelengthinputstream.toByteArray());

        case 16: // '\020'
            return new DerSequence(i, definitelengthinputstream.toByteArray());

        case 17: // '\021'
            return new DerSet(i, definitelengthinputstream.toByteArray());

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
            return new Asn1TaggedObject(i, k, definitelengthinputstream);
        }
    }

    InputStream _in;
    private int _limit;
    private boolean _eofFound;
}
