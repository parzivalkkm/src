// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.security.NoSuchProviderException;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.openssl.PEMWriter;

public class PKIXCertPath extends CertPath
{

    private List sortCerts(List list)
    {
        if(list.size() < 2)
            return list;
        X500Principal x500principal = ((X509Certificate)list.get(0)).getIssuerX500Principal();
        boolean flag = true;
        int i = 1;
        do
        {
            if(i == list.size())
                break;
            X509Certificate x509certificate = (X509Certificate)list.get(i);
            if(x500principal.equals(x509certificate.getSubjectX500Principal()))
            {
                x500principal = ((X509Certificate)list.get(i)).getIssuerX500Principal();
            } else
            {
                flag = false;
                break;
            }
            i++;
        } while(true);
        if(flag)
            return list;
        ArrayList arraylist = new ArrayList(list.size());
        for(int j = 0; j < list.size(); j++)
        {
            X509Certificate x509certificate1 = (X509Certificate)list.get(j);
            boolean flag1 = false;
            X500Principal x500principal2 = x509certificate1.getSubjectX500Principal();
            int k1 = 0;
            do
            {
                if(k1 == list.size())
                    break;
                X509Certificate x509certificate3 = (X509Certificate)list.get(k1);
                if(x509certificate3.getIssuerX500Principal().equals(x500principal2))
                {
                    flag1 = true;
                    break;
                }
                k1++;
            } while(true);
            if(!flag1)
            {
                arraylist.add(x509certificate1);
                list.remove(j);
            }
        }

        if(arraylist.size() > 1)
        {
            for(int k = 0; k != list.size(); k++)
                arraylist.add(list.get(k));

            return arraylist;
        }
label0:
        for(int l = 0; l != arraylist.size(); l++)
        {
            X500Principal x500principal1 = ((X509Certificate)arraylist.get(l)).getIssuerX500Principal();
            int j1 = 0;
            do
            {
                if(j1 >= list.size())
                    continue label0;
                X509Certificate x509certificate2 = (X509Certificate)list.get(j1);
                if(x500principal1.equals(x509certificate2.getSubjectX500Principal()))
                {
                    arraylist.add(x509certificate2);
                    list.remove(j1);
                    continue label0;
                }
                j1++;
            } while(true);
        }

        for(int i1 = 0; i1 != list.size(); i1++)
            arraylist.add(list.get(i1));

        return arraylist;
    }

    PKIXCertPath(List list)
    {
        super("X.509");
        certificates = sortCerts(new ArrayList(list));
    }

    PKIXCertPath(InputStream inputstream, String s)
        throws CertificateException
    {
        super("X.509");
        try
        {
            if(s.equalsIgnoreCase("PkiPath"))
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(inputstream);
                DERObject derobject = asn1inputstream.readObject();
                if(!(derobject instanceof ASN1Sequence))
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                Enumeration enumeration = ((ASN1Sequence)derobject).getObjects();
                certificates = new ArrayList();
                CertificateFactory certificatefactory1 = CertificateFactory.getInstance("X.509", "BC");
                ByteArrayInputStream bytearrayinputstream;
                for(; enumeration.hasMoreElements(); certificates.add(0, certificatefactory1.generateCertificate(bytearrayinputstream)))
                {
                    ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                    DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
                    deroutputstream.writeObject(enumeration.nextElement());
                    deroutputstream.close();
                    bytearrayinputstream = new ByteArrayInputStream(bytearrayoutputstream.toByteArray());
                }

            } else
            if(s.equalsIgnoreCase("PKCS7") || s.equalsIgnoreCase("PEM"))
            {
                inputstream = new BufferedInputStream(inputstream);
                certificates = new ArrayList();
                CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509", "BC");
                java.security.cert.Certificate certificate;
                while((certificate = certificatefactory.generateCertificate(inputstream)) != null) 
                    certificates.add(certificate);
            } else
            {
                throw new CertificateException("unsupported encoding: " + s);
            }
        }
        catch(IOException ioexception)
        {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + ioexception.toString());
        }
        catch(NoSuchProviderException nosuchproviderexception)
        {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + nosuchproviderexception.toString());
        }
        certificates = sortCerts(certificates);
    }

    public Iterator getEncodings()
    {
        return certPathEncodings.iterator();
    }

    public byte[] getEncoded()
        throws CertificateEncodingException
    {
        Iterator iterator = getEncodings();
        if(iterator.hasNext())
        {
            Object obj = iterator.next();
            if(obj instanceof String)
                return getEncoded((String)obj);
        }
        return null;
    }

    public byte[] getEncoded(String s)
        throws CertificateEncodingException
    {
        if(s.equalsIgnoreCase("PkiPath"))
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            for(ListIterator listiterator = certificates.listIterator(certificates.size()); listiterator.hasPrevious(); asn1encodablevector.add(toASN1Object((X509Certificate)listiterator.previous())));
            return toDEREncoded(new DERSequence(asn1encodablevector));
        }
        if(s.equalsIgnoreCase("PKCS7"))
        {
            ContentInfo contentinfo = new ContentInfo(PKCSObjectIdentifiers.data, null);
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            for(int i = 0; i != certificates.size(); i++)
                asn1encodablevector1.add(toASN1Object((X509Certificate)certificates.get(i)));

            SignedData signeddata = new SignedData(new DERInteger(1), new DERSet(), contentinfo, new DERSet(asn1encodablevector1), null, new DERSet());
            return toDEREncoded(new ContentInfo(PKCSObjectIdentifiers.signedData, signeddata));
        }
        if(s.equalsIgnoreCase("PEM"))
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            PEMWriter pemwriter = new PEMWriter(new OutputStreamWriter(bytearrayoutputstream));
            try
            {
                for(int j = 0; j != certificates.size(); j++)
                    pemwriter.writeObject(certificates.get(j));

                pemwriter.close();
            }
            catch(Exception exception)
            {
                throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
            }
            return bytearrayoutputstream.toByteArray();
        } else
        {
            throw new CertificateEncodingException("unsupported encoding: " + s);
        }
    }

    public List getCertificates()
    {
        return Collections.unmodifiableList(new ArrayList(certificates));
    }

    private DERObject toASN1Object(X509Certificate x509certificate)
        throws CertificateEncodingException
    {
        return (new ASN1InputStream(x509certificate.getEncoded())).readObject();
        Exception exception;
        exception;
        throw new CertificateEncodingException("Exception while encoding certificate: " + exception.toString());
    }

    private byte[] toDEREncoded(ASN1Encodable asn1encodable)
        throws CertificateEncodingException
    {
        ByteArrayOutputStream bytearrayoutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(asn1encodable);
        deroutputstream.close();
        return bytearrayoutputstream.toByteArray();
        IOException ioexception;
        ioexception;
        throw new CertificateEncodingException("Exeption thrown: " + ioexception);
    }

    static final List certPathEncodings;
    private List certificates;

    static 
    {
        ArrayList arraylist = new ArrayList();
        arraylist.add("PkiPath");
        arraylist.add("PEM");
        arraylist.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arraylist);
    }
}
