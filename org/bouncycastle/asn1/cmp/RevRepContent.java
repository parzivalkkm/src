// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.CertId;
import org.bouncycastle.asn1.x509.CertificateList;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIStatusInfo

public class RevRepContent extends ASN1Encodable
{

    private RevRepContent(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        status = ASN1Sequence.getInstance(enumeration.nextElement());
        while(enumeration.hasMoreElements()) 
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            if(asn1taggedobject.getTagNo() == 0)
                revCerts = ASN1Sequence.getInstance(asn1taggedobject, true);
            else
                crls = ASN1Sequence.getInstance(asn1taggedobject, true);
        }
    }

    public static RevRepContent getInstance(Object obj)
    {
        if(obj instanceof RevRepContent)
            return (RevRepContent)obj;
        if(obj instanceof ASN1Sequence)
            return new RevRepContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public PKIStatusInfo[] getStatus()
    {
        PKIStatusInfo apkistatusinfo[] = new PKIStatusInfo[status.size()];
        for(int i = 0; i != apkistatusinfo.length; i++)
            apkistatusinfo[i] = PKIStatusInfo.getInstance(status.getObjectAt(i));

        return apkistatusinfo;
    }

    public CertId[] getRevCerts()
    {
        if(revCerts == null)
            return null;
        CertId acertid[] = new CertId[revCerts.size()];
        for(int i = 0; i != acertid.length; i++)
            acertid[i] = CertId.getInstance(revCerts.getObjectAt(i));

        return acertid;
    }

    public CertificateList[] getCrls()
    {
        if(crls == null)
            return null;
        CertificateList acertificatelist[] = new CertificateList[crls.size()];
        for(int i = 0; i != acertificatelist.length; i++)
            acertificatelist[i] = CertificateList.getInstance(crls.getObjectAt(i));

        return acertificatelist;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(status);
        addOptional(asn1encodablevector, 0, revCerts);
        addOptional(asn1encodablevector, 1, crls);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(true, i, asn1encodable));
    }

    private ASN1Sequence status;
    private ASN1Sequence revCerts;
    private ASN1Sequence crls;
}
