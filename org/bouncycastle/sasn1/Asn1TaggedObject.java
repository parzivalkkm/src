// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object, Asn1InputStream, IndefiniteLengthInputStream, BerSet, 
//            DerSet, DefiniteLengthInputStream, BerSequence, DerSequence, 
//            BerOctetString, DerOctetString

/**
 * @deprecated Class Asn1TaggedObject is deprecated
 */

public class Asn1TaggedObject extends Asn1Object
{

    protected Asn1TaggedObject(int i, int j, InputStream inputstream)
    {
        super(i, j, inputstream);
    }

    public Asn1Object getObject(int i, boolean flag)
        throws IOException
    {
        if(flag)
            return (new Asn1InputStream(getRawContentStream())).readObject();
        switch(i)
        {
        case 17: // '\021'
            if(getRawContentStream() instanceof IndefiniteLengthInputStream)
                return new BerSet(32, getRawContentStream());
            else
                return new DerSet(32, ((DefiniteLengthInputStream)getRawContentStream()).toByteArray());

        case 16: // '\020'
            if(getRawContentStream() instanceof IndefiniteLengthInputStream)
                return new BerSequence(32, getRawContentStream());
            else
                return new DerSequence(32, ((DefiniteLengthInputStream)getRawContentStream()).toByteArray());

        case 4: // '\004'
            if(getRawContentStream() instanceof IndefiniteLengthInputStream)
                return new BerOctetString(32, getRawContentStream());
            if(isConstructed())
                return new DerOctetString(32, ((DefiniteLengthInputStream)getRawContentStream()).toByteArray());
            else
                return new DerOctetString(0, ((DefiniteLengthInputStream)getRawContentStream()).toByteArray());
        }
        throw new RuntimeException("implicit tagging not implemented");
    }
}
