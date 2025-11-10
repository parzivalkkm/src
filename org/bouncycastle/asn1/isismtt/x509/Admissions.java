// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;

// Referenced classes of package org.bouncycastle.asn1.isismtt.x509:
//            ProfessionInfo, NamingAuthority

public class Admissions extends ASN1Encodable
{

    public static Admissions getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Admissions))
            return (Admissions)obj;
        if(obj instanceof ASN1Sequence)
            return new Admissions((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private Admissions(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() > 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        Enumeration enumeration = asn1sequence.getObjects();
        DEREncodable derencodable = (DEREncodable)enumeration.nextElement();
        if(derencodable instanceof ASN1TaggedObject)
        {
            switch(((ASN1TaggedObject)derencodable).getTagNo())
            {
            case 0: // '\0'
                admissionAuthority = GeneralName.getInstance((ASN1TaggedObject)derencodable, true);
                break;

            case 1: // '\001'
                namingAuthority = NamingAuthority.getInstance((ASN1TaggedObject)derencodable, true);
                break;

            default:
                throw new IllegalArgumentException("Bad tag number: " + ((ASN1TaggedObject)derencodable).getTagNo());
            }
            derencodable = (DEREncodable)enumeration.nextElement();
        }
        if(derencodable instanceof ASN1TaggedObject)
        {
            switch(((ASN1TaggedObject)derencodable).getTagNo())
            {
            case 1: // '\001'
                namingAuthority = NamingAuthority.getInstance((ASN1TaggedObject)derencodable, true);
                break;

            default:
                throw new IllegalArgumentException("Bad tag number: " + ((ASN1TaggedObject)derencodable).getTagNo());
            }
            derencodable = (DEREncodable)enumeration.nextElement();
        }
        professionInfos = ASN1Sequence.getInstance(derencodable);
        if(enumeration.hasMoreElements())
            throw new IllegalArgumentException("Bad object encountered: " + enumeration.nextElement().getClass());
        else
            return;
    }

    public Admissions(GeneralName generalname, NamingAuthority namingauthority, ProfessionInfo aprofessioninfo[])
    {
        admissionAuthority = generalname;
        namingAuthority = namingauthority;
        professionInfos = new DERSequence(aprofessioninfo);
    }

    public GeneralName getAdmissionAuthority()
    {
        return admissionAuthority;
    }

    public NamingAuthority getNamingAuthority()
    {
        return namingAuthority;
    }

    public ProfessionInfo[] getProfessionInfos()
    {
        ProfessionInfo aprofessioninfo[] = new ProfessionInfo[professionInfos.size()];
        int i = 0;
        for(Enumeration enumeration = professionInfos.getObjects(); enumeration.hasMoreElements();)
            aprofessioninfo[i++] = ProfessionInfo.getInstance(enumeration.nextElement());

        return aprofessioninfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(admissionAuthority != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, admissionAuthority));
        if(namingAuthority != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, namingAuthority));
        asn1encodablevector.add(professionInfos);
        return new DERSequence(asn1encodablevector);
    }

    private GeneralName admissionAuthority;
    private NamingAuthority namingAuthority;
    private ASN1Sequence professionInfos;
}
