// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;

public class SemanticsInformation extends ASN1Encodable
{

    public static SemanticsInformation getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SemanticsInformation))
            return (SemanticsInformation)obj;
        if(obj instanceof ASN1Sequence)
            return new SemanticsInformation(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public SemanticsInformation(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        if(asn1sequence.size() < 1)
            throw new IllegalArgumentException("no objects in SemanticsInformation");
        Object obj = enumeration.nextElement();
        if(obj instanceof DERObjectIdentifier)
        {
            semanticsIdentifier = DERObjectIdentifier.getInstance(obj);
            if(enumeration.hasMoreElements())
                obj = enumeration.nextElement();
            else
                obj = null;
        }
        if(obj != null)
        {
            ASN1Sequence asn1sequence1 = ASN1Sequence.getInstance(obj);
            nameRegistrationAuthorities = new GeneralName[asn1sequence1.size()];
            for(int i = 0; i < asn1sequence1.size(); i++)
                nameRegistrationAuthorities[i] = GeneralName.getInstance(asn1sequence1.getObjectAt(i));

        }
    }

    public SemanticsInformation(DERObjectIdentifier derobjectidentifier, GeneralName ageneralname[])
    {
        semanticsIdentifier = derobjectidentifier;
        nameRegistrationAuthorities = ageneralname;
    }

    public SemanticsInformation(DERObjectIdentifier derobjectidentifier)
    {
        semanticsIdentifier = derobjectidentifier;
        nameRegistrationAuthorities = null;
    }

    public SemanticsInformation(GeneralName ageneralname[])
    {
        semanticsIdentifier = null;
        nameRegistrationAuthorities = ageneralname;
    }

    public DERObjectIdentifier getSemanticsIdentifier()
    {
        return semanticsIdentifier;
    }

    public GeneralName[] getNameRegistrationAuthorities()
    {
        return nameRegistrationAuthorities;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(semanticsIdentifier != null)
            asn1encodablevector.add(semanticsIdentifier);
        if(nameRegistrationAuthorities != null)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            for(int i = 0; i < nameRegistrationAuthorities.length; i++)
                asn1encodablevector1.add(nameRegistrationAuthorities[i]);

            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        }
        return new DERSequence(asn1encodablevector);
    }

    DERObjectIdentifier semanticsIdentifier;
    GeneralName nameRegistrationAuthorities[];
}
