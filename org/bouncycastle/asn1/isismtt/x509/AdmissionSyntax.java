// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;

// Referenced classes of package org.bouncycastle.asn1.isismtt.x509:
//            Admissions

public class AdmissionSyntax extends ASN1Encodable
{

    public static AdmissionSyntax getInstance(Object obj)
    {
        if(obj == null || (obj instanceof AdmissionSyntax))
            return (AdmissionSyntax)obj;
        if(obj instanceof ASN1Sequence)
            return new AdmissionSyntax((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private AdmissionSyntax(ASN1Sequence asn1sequence)
    {
        switch(asn1sequence.size())
        {
        case 1: // '\001'
            contentsOfAdmissions = DERSequence.getInstance(asn1sequence.getObjectAt(0));
            break;

        case 2: // '\002'
            admissionAuthority = GeneralName.getInstance(asn1sequence.getObjectAt(0));
            contentsOfAdmissions = DERSequence.getInstance(asn1sequence.getObjectAt(1));
            break;

        default:
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        }
    }

    public AdmissionSyntax(GeneralName generalname, ASN1Sequence asn1sequence)
    {
        admissionAuthority = generalname;
        contentsOfAdmissions = asn1sequence;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(admissionAuthority != null)
            asn1encodablevector.add(admissionAuthority);
        asn1encodablevector.add(contentsOfAdmissions);
        return new DERSequence(asn1encodablevector);
    }

    public GeneralName getAdmissionAuthority()
    {
        return admissionAuthority;
    }

    public Admissions[] getContentsOfAdmissions()
    {
        Admissions aadmissions[] = new Admissions[contentsOfAdmissions.size()];
        int i = 0;
        for(Enumeration enumeration = contentsOfAdmissions.getObjects(); enumeration.hasMoreElements();)
            aadmissions[i++] = Admissions.getInstance(enumeration.nextElement());

        return aadmissions;
    }

    private GeneralName admissionAuthority;
    private ASN1Sequence contentsOfAdmissions;
}
