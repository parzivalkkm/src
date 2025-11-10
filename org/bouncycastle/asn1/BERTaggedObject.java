// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

// Referenced classes of package org.bouncycastle.asn1:
//            DERTaggedObject, BERSequence, ASN1OutputStream, BEROutputStream, 
//            ASN1OctetString, BERConstructedOctetString, ASN1Sequence, ASN1Set, 
//            DEROutputStream, DEREncodable

public class BERTaggedObject extends DERTaggedObject
{

    public BERTaggedObject(int i, DEREncodable derencodable)
    {
        super(i, derencodable);
    }

    public BERTaggedObject(boolean flag, int i, DEREncodable derencodable)
    {
        super(flag, i, derencodable);
    }

    public BERTaggedObject(int i)
    {
        super(false, i, new BERSequence());
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if((deroutputstream instanceof ASN1OutputStream) || (deroutputstream instanceof BEROutputStream))
        {
            deroutputstream.write(0xa0 | tagNo);
            deroutputstream.write(128);
            if(!empty)
                if(!explicit)
                {
                    if(obj instanceof ASN1OctetString)
                    {
                        Enumeration enumeration;
                        if(obj instanceof BERConstructedOctetString)
                        {
                            enumeration = ((BERConstructedOctetString)obj).getObjects();
                        } else
                        {
                            ASN1OctetString asn1octetstring = (ASN1OctetString)obj;
                            BERConstructedOctetString berconstructedoctetstring = new BERConstructedOctetString(asn1octetstring.getOctets());
                            enumeration = berconstructedoctetstring.getObjects();
                        }
                        for(; enumeration.hasMoreElements(); deroutputstream.writeObject(enumeration.nextElement()));
                    } else
                    if(obj instanceof ASN1Sequence)
                    {
                        for(Enumeration enumeration1 = ((ASN1Sequence)obj).getObjects(); enumeration1.hasMoreElements(); deroutputstream.writeObject(enumeration1.nextElement()));
                    } else
                    if(obj instanceof ASN1Set)
                    {
                        for(Enumeration enumeration2 = ((ASN1Set)obj).getObjects(); enumeration2.hasMoreElements(); deroutputstream.writeObject(enumeration2.nextElement()));
                    } else
                    {
                        throw new RuntimeException("not implemented: " + obj.getClass().getName());
                    }
                } else
                {
                    deroutputstream.writeObject(obj);
                }
            deroutputstream.write(0);
            deroutputstream.write(0);
        } else
        {
            super.encode(deroutputstream);
        }
    }
}
