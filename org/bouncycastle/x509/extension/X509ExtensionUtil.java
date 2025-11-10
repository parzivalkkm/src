// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509.extension;

import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

public class X509ExtensionUtil
{

    public X509ExtensionUtil()
    {
    }

    public static ASN1Encodable fromExtensionValue(byte abyte0[])
        throws IOException
    {
        ASN1OctetString asn1octetstring = (ASN1OctetString)ASN1Object.fromByteArray(abyte0);
        return ASN1Object.fromByteArray(asn1octetstring.getOctets());
    }

    private static Collection getIssuerAlternativeNames(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        byte abyte0[] = x509certificate.getExtensionValue(X509Extensions.IssuerAlternativeName.getId());
        return getAlternativeName(abyte0);
    }

    private static Collection getSubjectAlternativeNames(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        byte abyte0[] = x509certificate.getExtensionValue(X509Extensions.SubjectAlternativeName.getId());
        return getAlternativeName(abyte0);
    }

    private static Collection getAlternativeName(byte abyte0[])
        throws CertificateParsingException
    {
        ArrayList arraylist = new ArrayList();
        if(abyte0 == null)
            return Collections.EMPTY_LIST;
        try
        {
            byte abyte1[] = DEROctetString.getInstance(ASN1Object.fromByteArray(abyte0)).getOctets();
            ArrayList arraylist1;
            for(Enumeration enumeration = DERSequence.getInstance(ASN1Object.fromByteArray(abyte1)).getObjects(); enumeration.hasMoreElements(); arraylist.add(arraylist1))
            {
                GeneralName generalname = GeneralName.getInstance(enumeration.nextElement());
                arraylist1 = new ArrayList();
                arraylist1.add(new Integer(generalname.getTagNo()));
                switch(generalname.getTagNo())
                {
                case 0: // '\0'
                case 3: // '\003'
                case 5: // '\005'
                    arraylist1.add(generalname.getName().getDERObject());
                    break;

                case 4: // '\004'
                    arraylist1.add(X509Name.getInstance(generalname.getName()).toString());
                    break;

                case 1: // '\001'
                case 2: // '\002'
                case 6: // '\006'
                    arraylist1.add(((DERString)generalname.getName()).getString());
                    break;

                case 8: // '\b'
                    arraylist1.add(DERObjectIdentifier.getInstance(generalname.getName()).getId());
                    break;

                case 7: // '\007'
                    arraylist1.add(DEROctetString.getInstance(generalname.getName()).getOctets());
                    break;

                default:
                    throw new IOException("Bad tag number: " + generalname.getTagNo());
                }
            }

        }
        catch(Exception exception)
        {
            throw new CertificateParsingException(exception.getMessage());
        }
        return Collections.unmodifiableCollection(arraylist);
    }
}
