// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.*;

public class CertificatePolicies extends ASN1Encodable
{

    /**
     * @deprecated Method getInstance is deprecated
     */

    public static CertificatePolicies getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    /**
     * @deprecated Method getInstance is deprecated
     */

    public static CertificatePolicies getInstance(Object obj)
    {
        if(obj instanceof CertificatePolicies)
            return (CertificatePolicies)obj;
        if(obj instanceof ASN1Sequence)
            return new CertificatePolicies((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    /**
     * @deprecated Method CertificatePolicies is deprecated
     */

    public CertificatePolicies(ASN1Sequence asn1sequence)
    {
        policies = new Vector();
        ASN1Sequence asn1sequence1;
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); policies.addElement(asn1sequence1.getObjectAt(0)))
            asn1sequence1 = ASN1Sequence.getInstance(enumeration.nextElement());

    }

    /**
     * @deprecated Method CertificatePolicies is deprecated
     */

    public CertificatePolicies(DERObjectIdentifier derobjectidentifier)
    {
        policies = new Vector();
        policies.addElement(derobjectidentifier);
    }

    /**
     * @deprecated Method CertificatePolicies is deprecated
     */

    public CertificatePolicies(String s)
    {
        this(new DERObjectIdentifier(s));
    }

    public void addPolicy(String s)
    {
        policies.addElement(new DERObjectIdentifier(s));
    }

    public String getPolicy(int i)
    {
        if(policies.size() > i)
            return ((DERObjectIdentifier)policies.elementAt(i)).getId();
        else
            return null;
    }

    /**
     * @deprecated Method toASN1Object is deprecated
     */

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i < policies.size(); i++)
            asn1encodablevector.add(new DERSequence((DERObjectIdentifier)policies.elementAt(i)));

        return new DERSequence(asn1encodablevector);
    }

    public String toString()
    {
        String s = null;
        for(int i = 0; i < policies.size(); i++)
        {
            if(s != null)
                s = s + ", ";
            s = s + ((DERObjectIdentifier)policies.elementAt(i)).getId();
        }

        return "CertificatePolicies: " + s;
    }

    static final DERObjectIdentifier anyPolicy = new DERObjectIdentifier("2.5.29.32.0");
    Vector policies;

}
