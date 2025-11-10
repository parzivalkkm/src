// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Time, CRLReason, X509Extension, X509Extensions, 
//            TBSCertList, AlgorithmIdentifier, X509Name

public class V2TBSCertListGenerator
{

    public V2TBSCertListGenerator()
    {
        version = new DERInteger(1);
        nextUpdate = null;
        extensions = null;
        crlentries = null;
    }

    public void setSignature(AlgorithmIdentifier algorithmidentifier)
    {
        signature = algorithmidentifier;
    }

    public void setIssuer(X509Name x509name)
    {
        issuer = x509name;
    }

    public void setThisUpdate(DERUTCTime derutctime)
    {
        thisUpdate = new Time(derutctime);
    }

    public void setNextUpdate(DERUTCTime derutctime)
    {
        nextUpdate = new Time(derutctime);
    }

    public void setThisUpdate(Time time)
    {
        thisUpdate = time;
    }

    public void setNextUpdate(Time time)
    {
        nextUpdate = time;
    }

    public void addCRLEntry(ASN1Sequence asn1sequence)
    {
        if(crlentries == null)
            crlentries = new Vector();
        crlentries.addElement(asn1sequence);
    }

    public void addCRLEntry(DERInteger derinteger, DERUTCTime derutctime, int i)
    {
        addCRLEntry(derinteger, new Time(derutctime), i);
    }

    public void addCRLEntry(DERInteger derinteger, Time time, int i)
    {
        addCRLEntry(derinteger, time, i, null);
    }

    public void addCRLEntry(DERInteger derinteger, Time time, int i, DERGeneralizedTime dergeneralizedtime)
    {
        Vector vector = new Vector();
        Vector vector1 = new Vector();
        if(i != 0)
        {
            CRLReason crlreason = new CRLReason(i);
            try
            {
                vector.addElement(X509Extensions.ReasonCode);
                vector1.addElement(new X509Extension(false, new DEROctetString(crlreason.getEncoded())));
            }
            catch(IOException ioexception1)
            {
                throw new IllegalArgumentException("error encoding reason: " + ioexception1);
            }
        }
        if(dergeneralizedtime != null)
            try
            {
                vector.addElement(X509Extensions.InvalidityDate);
                vector1.addElement(new X509Extension(false, new DEROctetString(dergeneralizedtime.getEncoded())));
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("error encoding invalidityDate: " + ioexception);
            }
        if(vector.size() != 0)
            addCRLEntry(derinteger, time, new X509Extensions(vector, vector1));
        else
            addCRLEntry(derinteger, time, ((X509Extensions) (null)));
    }

    public void addCRLEntry(DERInteger derinteger, Time time, X509Extensions x509extensions)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(derinteger);
        asn1encodablevector.add(time);
        if(x509extensions != null)
            asn1encodablevector.add(x509extensions);
        addCRLEntry(((ASN1Sequence) (new DERSequence(asn1encodablevector))));
    }

    public void setExtensions(X509Extensions x509extensions)
    {
        extensions = x509extensions;
    }

    public TBSCertList generateTBSCertList()
    {
        if(signature == null || issuer == null || thisUpdate == null)
            throw new IllegalStateException("Not all mandatory fields set in V2 TBSCertList generator.");
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(signature);
        asn1encodablevector.add(issuer);
        asn1encodablevector.add(thisUpdate);
        if(nextUpdate != null)
            asn1encodablevector.add(nextUpdate);
        if(crlentries != null)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            for(Enumeration enumeration = crlentries.elements(); enumeration.hasMoreElements(); asn1encodablevector1.add((ASN1Sequence)enumeration.nextElement()));
            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        }
        if(extensions != null)
            asn1encodablevector.add(new DERTaggedObject(0, extensions));
        return new TBSCertList(new DERSequence(asn1encodablevector));
    }

    DERInteger version;
    AlgorithmIdentifier signature;
    X509Name issuer;
    Time thisUpdate;
    Time nextUpdate;
    X509Extensions extensions;
    private Vector crlentries;
}
