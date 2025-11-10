// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            DERInputStream, BERConstructedOctetString, BERConstructedSequence, ASN1EncodableVector, 
//            BERSet, BERTaggedObject, DEROctetString, DERTaggedObject, 
//            DERObject, DEROutputStream

/**
 * @deprecated Class BERInputStream is deprecated
 */

public class BERInputStream extends DERInputStream
{

    public BERInputStream(InputStream inputstream)
    {
        super(inputstream);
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

    private BERConstructedOctetString buildConstructedOctetString()
        throws IOException
    {
        Vector vector = new Vector();
        do
        {
            DERObject derobject = readObject();
            if(derobject != END_OF_STREAM)
                vector.addElement(derobject);
            else
                return new BERConstructedOctetString(vector);
        } while(true);
    }

    public DERObject readObject()
        throws IOException
    {
        int i = read();
        if(i == -1)
            throw new EOFException();
        int j = readLength();
        if(j < 0)
        {
            switch(i)
            {
            case 5: // '\005'
                return null;

            case 48: // '0'
                BERConstructedSequence berconstructedsequence = new BERConstructedSequence();
                do
                {
                    DERObject derobject = readObject();
                    if(derobject != END_OF_STREAM)
                        berconstructedsequence.addObject(derobject);
                    else
                        return berconstructedsequence;
                } while(true);

            case 36: // '$'
                return buildConstructedOctetString();

            case 49: // '1'
                ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                do
                {
                    DERObject derobject1 = readObject();
                    if(derobject1 != END_OF_STREAM)
                        asn1encodablevector.add(derobject1);
                    else
                        return new BERSet(asn1encodablevector);
                } while(true);
            }
            if((i & 0x80) != 0)
            {
                if((i & 0x1f) == 31)
                    throw new IOException("unsupported high tag encountered");
                if((i & 0x20) == 0)
                {
                    byte abyte1[] = readIndefiniteLengthFully();
                    return new BERTaggedObject(false, i & 0x1f, new DEROctetString(abyte1));
                }
                DERObject derobject2 = readObject();
                if(derobject2 == END_OF_STREAM)
                    return new DERTaggedObject(i & 0x1f);
                DERObject derobject3 = readObject();
                if(derobject3 == END_OF_STREAM)
                    return new BERTaggedObject(i & 0x1f, derobject2);
                BERConstructedSequence berconstructedsequence1 = new BERConstructedSequence();
                berconstructedsequence1.addObject(derobject2);
                do
                {
                    berconstructedsequence1.addObject(derobject3);
                    derobject3 = readObject();
                } while(derobject3 != END_OF_STREAM);
                return new BERTaggedObject(false, i & 0x1f, berconstructedsequence1);
            } else
            {
                throw new IOException("unknown BER object encountered");
            }
        }
        if(i == 0 && j == 0)
        {
            return END_OF_STREAM;
        } else
        {
            byte abyte0[] = new byte[j];
            readFully(abyte0);
            return buildObject(i, abyte0);
        }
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

}
