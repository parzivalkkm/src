// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralName

public class GeneralNames extends ASN1Encodable
{

    public static GeneralNames getInstance(Object obj)
    {
        if(obj == null || (obj instanceof GeneralNames))
            return (GeneralNames)obj;
        if(obj instanceof ASN1Sequence)
            return new GeneralNames((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static GeneralNames getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public GeneralNames(GeneralName generalname)
    {
        seq = new DERSequence(generalname);
    }

    public GeneralNames(ASN1Sequence asn1sequence)
    {
        seq = asn1sequence;
    }

    public GeneralName[] getNames()
    {
        GeneralName ageneralname[] = new GeneralName[seq.size()];
        for(int i = 0; i != seq.size(); i++)
            ageneralname[i] = GeneralName.getInstance(seq.getObjectAt(i));

        return ageneralname;
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        GeneralName ageneralname[] = getNames();
        stringbuffer.append("GeneralNames:");
        stringbuffer.append(s);
        for(int i = 0; i != ageneralname.length; i++)
        {
            stringbuffer.append("    ");
            stringbuffer.append(ageneralname[i]);
            stringbuffer.append(s);
        }

        return stringbuffer.toString();
    }

    ASN1Sequence seq;
}
