// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.*;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extension

public class X509Extensions extends ASN1Encodable
{

    public static X509Extensions getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static X509Extensions getInstance(Object obj)
    {
        if(obj == null || (obj instanceof X509Extensions))
            return (X509Extensions)obj;
        if(obj instanceof ASN1Sequence)
            return new X509Extensions((ASN1Sequence)obj);
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public X509Extensions(ASN1Sequence asn1sequence)
    {
        extensions = new Hashtable();
        ordering = new Vector();
        ASN1Sequence asn1sequence1;
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); ordering.addElement(asn1sequence1.getObjectAt(0)))
        {
            asn1sequence1 = ASN1Sequence.getInstance(enumeration.nextElement());
            if(asn1sequence1.size() == 3)
            {
                extensions.put(asn1sequence1.getObjectAt(0), new X509Extension(DERBoolean.getInstance(asn1sequence1.getObjectAt(1)), ASN1OctetString.getInstance(asn1sequence1.getObjectAt(2))));
                continue;
            }
            if(asn1sequence1.size() == 2)
                extensions.put(asn1sequence1.getObjectAt(0), new X509Extension(false, ASN1OctetString.getInstance(asn1sequence1.getObjectAt(1))));
            else
                throw new IllegalArgumentException("Bad sequence size: " + asn1sequence1.size());
        }

    }

    public X509Extensions(Hashtable hashtable)
    {
        this(null, hashtable);
    }

    public X509Extensions(Vector vector, Hashtable hashtable)
    {
        extensions = new Hashtable();
        ordering = new Vector();
        Enumeration enumeration;
        if(vector == null)
            enumeration = hashtable.keys();
        else
            enumeration = vector.elements();
        for(; enumeration.hasMoreElements(); ordering.addElement(enumeration.nextElement()));
        DERObjectIdentifier derobjectidentifier;
        X509Extension x509extension;
        for(Enumeration enumeration1 = ordering.elements(); enumeration1.hasMoreElements(); extensions.put(derobjectidentifier, x509extension))
        {
            derobjectidentifier = (DERObjectIdentifier)enumeration1.nextElement();
            x509extension = (X509Extension)hashtable.get(derobjectidentifier);
        }

    }

    public X509Extensions(Vector vector, Vector vector1)
    {
        extensions = new Hashtable();
        ordering = new Vector();
        for(Enumeration enumeration = vector.elements(); enumeration.hasMoreElements(); ordering.addElement(enumeration.nextElement()));
        int i = 0;
        for(Enumeration enumeration1 = ordering.elements(); enumeration1.hasMoreElements();)
        {
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration1.nextElement();
            X509Extension x509extension = (X509Extension)vector1.elementAt(i);
            extensions.put(derobjectidentifier, x509extension);
            i++;
        }

    }

    public Enumeration oids()
    {
        return ordering.elements();
    }

    public X509Extension getExtension(DERObjectIdentifier derobjectidentifier)
    {
        return (X509Extension)extensions.get(derobjectidentifier);
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        ASN1EncodableVector asn1encodablevector1;
        for(Enumeration enumeration = ordering.elements(); enumeration.hasMoreElements(); asn1encodablevector.add(new DERSequence(asn1encodablevector1)))
        {
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
            X509Extension x509extension = (X509Extension)extensions.get(derobjectidentifier);
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(derobjectidentifier);
            if(x509extension.isCritical())
                asn1encodablevector1.add(new DERBoolean(true));
            asn1encodablevector1.add(x509extension.getValue());
        }

        return new DERSequence(asn1encodablevector);
    }

    public boolean equivalent(X509Extensions x509extensions)
    {
        if(extensions.size() != x509extensions.extensions.size())
            return false;
        for(Enumeration enumeration = extensions.keys(); enumeration.hasMoreElements();)
        {
            Object obj = enumeration.nextElement();
            if(!extensions.get(obj).equals(x509extensions.extensions.get(obj)))
                return false;
        }

        return true;
    }

    public static final DERObjectIdentifier SubjectDirectoryAttributes = new DERObjectIdentifier("2.5.29.9");
    public static final DERObjectIdentifier SubjectKeyIdentifier = new DERObjectIdentifier("2.5.29.14");
    public static final DERObjectIdentifier KeyUsage = new DERObjectIdentifier("2.5.29.15");
    public static final DERObjectIdentifier PrivateKeyUsagePeriod = new DERObjectIdentifier("2.5.29.16");
    public static final DERObjectIdentifier SubjectAlternativeName = new DERObjectIdentifier("2.5.29.17");
    public static final DERObjectIdentifier IssuerAlternativeName = new DERObjectIdentifier("2.5.29.18");
    public static final DERObjectIdentifier BasicConstraints = new DERObjectIdentifier("2.5.29.19");
    public static final DERObjectIdentifier CRLNumber = new DERObjectIdentifier("2.5.29.20");
    public static final DERObjectIdentifier ReasonCode = new DERObjectIdentifier("2.5.29.21");
    public static final DERObjectIdentifier InstructionCode = new DERObjectIdentifier("2.5.29.23");
    public static final DERObjectIdentifier InvalidityDate = new DERObjectIdentifier("2.5.29.24");
    public static final DERObjectIdentifier DeltaCRLIndicator = new DERObjectIdentifier("2.5.29.27");
    public static final DERObjectIdentifier IssuingDistributionPoint = new DERObjectIdentifier("2.5.29.28");
    public static final DERObjectIdentifier CertificateIssuer = new DERObjectIdentifier("2.5.29.29");
    public static final DERObjectIdentifier NameConstraints = new DERObjectIdentifier("2.5.29.30");
    public static final DERObjectIdentifier CRLDistributionPoints = new DERObjectIdentifier("2.5.29.31");
    public static final DERObjectIdentifier CertificatePolicies = new DERObjectIdentifier("2.5.29.32");
    public static final DERObjectIdentifier PolicyMappings = new DERObjectIdentifier("2.5.29.33");
    public static final DERObjectIdentifier AuthorityKeyIdentifier = new DERObjectIdentifier("2.5.29.35");
    public static final DERObjectIdentifier PolicyConstraints = new DERObjectIdentifier("2.5.29.36");
    public static final DERObjectIdentifier ExtendedKeyUsage = new DERObjectIdentifier("2.5.29.37");
    public static final DERObjectIdentifier FreshestCRL = new DERObjectIdentifier("2.5.29.46");
    public static final DERObjectIdentifier InhibitAnyPolicy = new DERObjectIdentifier("2.5.29.54");
    public static final DERObjectIdentifier AuthorityInfoAccess = new DERObjectIdentifier("1.3.6.1.5.5.7.1.1");
    public static final DERObjectIdentifier SubjectInfoAccess = new DERObjectIdentifier("1.3.6.1.5.5.7.1.11");
    public static final DERObjectIdentifier LogoType = new DERObjectIdentifier("1.3.6.1.5.5.7.1.12");
    public static final DERObjectIdentifier BiometricInfo = new DERObjectIdentifier("1.3.6.1.5.5.7.1.2");
    public static final DERObjectIdentifier QCStatements = new DERObjectIdentifier("1.3.6.1.5.5.7.1.3");
    public static final DERObjectIdentifier AuditIdentity = new DERObjectIdentifier("1.3.6.1.5.5.7.1.4");
    public static final DERObjectIdentifier NoRevAvail = new DERObjectIdentifier("2.5.29.56");
    public static final DERObjectIdentifier TargetInformation = new DERObjectIdentifier("2.5.29.55");
    private Hashtable extensions;
    private Vector ordering;

}
