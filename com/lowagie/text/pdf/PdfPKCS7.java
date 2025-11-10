// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.jce.provider.X509CRLParser;
import org.bouncycastle.jce.provider.X509CertParser;

public class PdfPKCS7
{
    public static class X509NameTokenizer
    {

        public boolean hasMoreTokens()
        {
            return index != oid.length();
        }

        public String nextToken()
        {
            if(index == oid.length())
                return null;
            int i = index + 1;
            boolean flag = false;
            boolean flag1 = false;
            buf.setLength(0);
            for(; i != oid.length(); i++)
            {
                char c = oid.charAt(i);
                if(c == '"')
                {
                    if(!flag1)
                        flag = !flag;
                    else
                        buf.append(c);
                    flag1 = false;
                    continue;
                }
                if(flag1 || flag)
                {
                    buf.append(c);
                    flag1 = false;
                    continue;
                }
                if(c == '\\')
                {
                    flag1 = true;
                    continue;
                }
                if(c == ',')
                    break;
                buf.append(c);
            }

            index = i;
            return buf.toString().trim();
        }

        private String oid;
        private int index;
        private StringBuffer buf;

        public X509NameTokenizer(String s)
        {
            buf = new StringBuffer();
            oid = s;
            index = -1;
        }
    }

    public static class X509Name
    {

        public String getField(String s)
        {
            ArrayList arraylist = (ArrayList)values.get(s);
            return arraylist != null ? (String)arraylist.get(0) : null;
        }

        public ArrayList getFieldArray(String s)
        {
            ArrayList arraylist = (ArrayList)values.get(s);
            return arraylist != null ? arraylist : null;
        }

        public HashMap getFields()
        {
            return values;
        }

        public String toString()
        {
            return values.toString();
        }

        public static final DERObjectIdentifier C;
        public static final DERObjectIdentifier O;
        public static final DERObjectIdentifier OU;
        public static final DERObjectIdentifier T;
        public static final DERObjectIdentifier CN;
        public static final DERObjectIdentifier SN;
        public static final DERObjectIdentifier L;
        public static final DERObjectIdentifier ST;
        public static final DERObjectIdentifier SURNAME;
        public static final DERObjectIdentifier GIVENNAME;
        public static final DERObjectIdentifier INITIALS;
        public static final DERObjectIdentifier GENERATION;
        public static final DERObjectIdentifier UNIQUE_IDENTIFIER = new DERObjectIdentifier("2.5.4.45");
        public static final DERObjectIdentifier EmailAddress;
        public static final DERObjectIdentifier E;
        public static final DERObjectIdentifier DC;
        public static final DERObjectIdentifier UID;
        public static HashMap DefaultSymbols;
        public HashMap values;

        static 
        {
            C = new DERObjectIdentifier("2.5.4.6");
            O = new DERObjectIdentifier("2.5.4.10");
            OU = new DERObjectIdentifier("2.5.4.11");
            T = new DERObjectIdentifier("2.5.4.12");
            CN = new DERObjectIdentifier("2.5.4.3");
            SN = new DERObjectIdentifier("2.5.4.5");
            L = new DERObjectIdentifier("2.5.4.7");
            ST = new DERObjectIdentifier("2.5.4.8");
            SURNAME = new DERObjectIdentifier("2.5.4.4");
            GIVENNAME = new DERObjectIdentifier("2.5.4.42");
            INITIALS = new DERObjectIdentifier("2.5.4.43");
            GENERATION = new DERObjectIdentifier("2.5.4.44");
            EmailAddress = new DERObjectIdentifier("1.2.840.113549.1.9.1");
            E = EmailAddress;
            DC = new DERObjectIdentifier("0.9.2342.19200300.100.1.25");
            UID = new DERObjectIdentifier("0.9.2342.19200300.100.1.1");
            DefaultSymbols = new HashMap();
            DefaultSymbols.put(C, "C");
            DefaultSymbols.put(O, "O");
            DefaultSymbols.put(T, "T");
            DefaultSymbols.put(OU, "OU");
            DefaultSymbols.put(CN, "CN");
            DefaultSymbols.put(L, "L");
            DefaultSymbols.put(ST, "ST");
            DefaultSymbols.put(SN, "SN");
            DefaultSymbols.put(EmailAddress, "E");
            DefaultSymbols.put(DC, "DC");
            DefaultSymbols.put(UID, "UID");
            DefaultSymbols.put(SURNAME, "SURNAME");
            DefaultSymbols.put(GIVENNAME, "GIVENNAME");
            DefaultSymbols.put(INITIALS, "INITIALS");
            DefaultSymbols.put(GENERATION, "GENERATION");
        }

        public X509Name(ASN1Sequence asn1sequence)
        {
            values = new HashMap();
            for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
            {
                ASN1Set asn1set = (ASN1Set)enumeration.nextElement();
                int i = 0;
                while(i < asn1set.size()) 
                {
                    ASN1Sequence asn1sequence1 = (ASN1Sequence)asn1set.getObjectAt(i);
                    String s = (String)DefaultSymbols.get(asn1sequence1.getObjectAt(0));
                    if(s != null)
                    {
                        ArrayList arraylist = (ArrayList)values.get(s);
                        if(arraylist == null)
                        {
                            arraylist = new ArrayList();
                            values.put(s, arraylist);
                        }
                        arraylist.add(((DERString)asn1sequence1.getObjectAt(1)).getString());
                    }
                    i++;
                }
            }

        }

        public X509Name(String s)
        {
            values = new HashMap();
            String s3;
            ArrayList arraylist;
            for(X509NameTokenizer x509nametokenizer = new X509NameTokenizer(s); x509nametokenizer.hasMoreTokens(); arraylist.add(s3))
            {
                String s1 = x509nametokenizer.nextToken();
                int i = s1.indexOf('=');
                if(i == -1)
                    throw new IllegalArgumentException("badly formated directory string");
                String s2 = s1.substring(0, i).toUpperCase();
                s3 = s1.substring(i + 1);
                arraylist = (ArrayList)values.get(s2);
                if(arraylist == null)
                {
                    arraylist = new ArrayList();
                    values.put(s2, arraylist);
                }
            }

        }
    }


    public PdfPKCS7(byte abyte0[], byte abyte1[], String s)
    {
        try
        {
            X509CertParser x509certparser = new X509CertParser();
            x509certparser.engineInit(new ByteArrayInputStream(abyte1));
            certs = x509certparser.engineReadAll();
            signCert = (X509Certificate)certs.iterator().next();
            crls = new ArrayList();
            ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
            digest = ((DEROctetString)asn1inputstream.readObject()).getOctets();
            if(s == null)
                sig = Signature.getInstance("SHA1withRSA");
            else
                sig = Signature.getInstance("SHA1withRSA", s);
            sig.initVerify(signCert.getPublicKey());
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public PdfPKCS7(byte abyte0[], String s)
    {
        try
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
            DERObject derobject;
            try
            {
                derobject = asn1inputstream.readObject();
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("can't decode PKCS7SignedData object");
            }
            if(!(derobject instanceof ASN1Sequence))
                throw new IllegalArgumentException("Not a valid PKCS#7 object - not a sequence");
            ASN1Sequence asn1sequence = (ASN1Sequence)derobject;
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
            if(!derobjectidentifier.getId().equals("1.2.840.113549.1.7.2"))
                throw new IllegalArgumentException("Not a valid PKCS#7 object - not signed data");
            ASN1Sequence asn1sequence1 = (ASN1Sequence)((DERTaggedObject)asn1sequence.getObjectAt(1)).getObject();
            version = ((DERInteger)asn1sequence1.getObjectAt(0)).getValue().intValue();
            digestalgos = new HashSet();
            DERObjectIdentifier derobjectidentifier1;
            for(Enumeration enumeration = ((ASN1Set)asn1sequence1.getObjectAt(1)).getObjects(); enumeration.hasMoreElements(); digestalgos.add(derobjectidentifier1.getId()))
            {
                ASN1Sequence asn1sequence2 = (ASN1Sequence)enumeration.nextElement();
                derobjectidentifier1 = (DERObjectIdentifier)asn1sequence2.getObjectAt(0);
            }

            X509CertParser x509certparser = new X509CertParser();
            x509certparser.engineInit(new ByteArrayInputStream(abyte0));
            certs = x509certparser.engineReadAll();
            X509CRLParser x509crlparser = new X509CRLParser();
            x509crlparser.engineInit(new ByteArrayInputStream(abyte0));
            crls = x509crlparser.engineReadAll();
            ASN1Sequence asn1sequence3 = (ASN1Sequence)asn1sequence1.getObjectAt(2);
            if(asn1sequence3.size() > 1)
            {
                DEROctetString deroctetstring = (DEROctetString)((DERTaggedObject)asn1sequence3.getObjectAt(1)).getObject();
                RSAdata = deroctetstring.getOctets();
            }
            int i;
            for(i = 3; asn1sequence1.getObjectAt(i) instanceof DERTaggedObject; i++);
            ASN1Set asn1set = (ASN1Set)asn1sequence1.getObjectAt(i);
            if(asn1set.size() != 1)
                throw new IllegalArgumentException("This PKCS#7 object has multiple SignerInfos - only one is supported at this time");
            ASN1Sequence asn1sequence4 = (ASN1Sequence)asn1set.getObjectAt(0);
            signerversion = ((DERInteger)asn1sequence4.getObjectAt(0)).getValue().intValue();
            ASN1Sequence asn1sequence5 = (ASN1Sequence)asn1sequence4.getObjectAt(1);
            BigInteger biginteger = ((DERInteger)asn1sequence5.getObjectAt(1)).getValue();
            Iterator iterator = certs.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                X509Certificate x509certificate = (X509Certificate)iterator.next();
                if(!biginteger.equals(x509certificate.getSerialNumber()))
                    continue;
                signCert = x509certificate;
                break;
            } while(true);
            if(signCert == null)
                throw new IllegalArgumentException("Can't find signing certificate with serial " + biginteger.toString(16));
            digestAlgorithm = ((DERObjectIdentifier)((ASN1Sequence)asn1sequence4.getObjectAt(2)).getObjectAt(0)).getId();
            i = 3;
            if(asn1sequence4.getObjectAt(i) instanceof ASN1TaggedObject)
            {
                ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence4.getObjectAt(i);
                ASN1Sequence asn1sequence6 = (ASN1Sequence)asn1taggedobject.getObject();
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
                try
                {
                    ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                    for(int k = 0; k < asn1sequence6.size(); k++)
                        asn1encodablevector.add(asn1sequence6.getObjectAt(k));

                    asn1outputstream.writeObject(new DERSet(asn1encodablevector));
                    asn1outputstream.close();
                }
                catch(IOException ioexception1) { }
                sigAttr = bytearrayoutputstream.toByteArray();
                int j = 0;
                do
                {
                    if(j >= asn1sequence6.size())
                        break;
                    ASN1Sequence asn1sequence7 = (ASN1Sequence)asn1sequence6.getObjectAt(j);
                    if(((DERObjectIdentifier)asn1sequence7.getObjectAt(0)).getId().equals("1.2.840.113549.1.9.4"))
                    {
                        ASN1Set asn1set1 = (ASN1Set)asn1sequence7.getObjectAt(1);
                        digestAttr = ((DEROctetString)asn1set1.getObjectAt(0)).getOctets();
                        break;
                    }
                    j++;
                } while(true);
                if(digestAttr == null)
                    throw new IllegalArgumentException("Authenticated attribute is missing the digest.");
                i++;
            }
            digestEncryptionAlgorithm = ((DERObjectIdentifier)((ASN1Sequence)asn1sequence4.getObjectAt(i++)).getObjectAt(0)).getId();
            digest = ((DEROctetString)asn1sequence4.getObjectAt(i)).getOctets();
            if(RSAdata != null || digestAttr != null)
                if(s == null || s.startsWith("SunPKCS11"))
                    messageDigest = MessageDigest.getInstance(getHashAlgorithm());
                else
                    messageDigest = MessageDigest.getInstance(getHashAlgorithm(), s);
            if(s == null)
                sig = Signature.getInstance(getDigestAlgorithm());
            else
                sig = Signature.getInstance(getDigestAlgorithm(), s);
            sig.initVerify(signCert.getPublicKey());
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public PdfPKCS7(PrivateKey privatekey, Certificate acertificate[], CRL acrl[], String s, String s1, boolean flag)
        throws InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        privKey = privatekey;
        if(s.equals("MD5"))
            digestAlgorithm = "1.2.840.113549.2.5";
        else
        if(s.equals("MD2"))
            digestAlgorithm = "1.2.840.113549.2.2";
        else
        if(s.equals("SHA"))
            digestAlgorithm = "1.3.14.3.2.26";
        else
        if(s.equals("SHA1"))
            digestAlgorithm = "1.3.14.3.2.26";
        else
            throw new NoSuchAlgorithmException("Unknown Hash Algorithm " + s);
        version = signerversion = 1;
        certs = new ArrayList();
        crls = new ArrayList();
        digestalgos = new HashSet();
        digestalgos.add(digestAlgorithm);
        signCert = (X509Certificate)acertificate[0];
        for(int i = 0; i < acertificate.length; i++)
            certs.add(acertificate[i]);

        if(acrl != null)
        {
            for(int j = 0; j < acrl.length; j++)
                crls.add(acrl[j]);

        }
        if(privatekey != null)
        {
            digestEncryptionAlgorithm = privatekey.getAlgorithm();
            if(digestEncryptionAlgorithm.equals("RSA"))
                digestEncryptionAlgorithm = "1.2.840.113549.1.1.1";
            else
            if(digestEncryptionAlgorithm.equals("DSA"))
                digestEncryptionAlgorithm = "1.2.840.10040.4.1";
            else
                throw new NoSuchAlgorithmException("Unknown Key Algorithm " + digestEncryptionAlgorithm);
        }
        if(flag)
        {
            RSAdata = new byte[0];
            if(s1 == null || s1.startsWith("SunPKCS11"))
                messageDigest = MessageDigest.getInstance(getHashAlgorithm());
            else
                messageDigest = MessageDigest.getInstance(getHashAlgorithm(), s1);
        }
        if(privatekey != null)
        {
            if(s1 == null)
                sig = Signature.getInstance(getDigestAlgorithm());
            else
                sig = Signature.getInstance(getDigestAlgorithm(), s1);
            sig.initSign(privatekey);
        }
    }

    public void update(byte abyte0[], int i, int j)
        throws SignatureException
    {
        if(RSAdata != null || digestAttr != null)
            messageDigest.update(abyte0, i, j);
        else
            sig.update(abyte0, i, j);
    }

    public boolean verify()
        throws SignatureException
    {
        if(verified)
            return verifyResult;
        if(sigAttr != null)
        {
            sig.update(sigAttr);
            if(RSAdata != null)
            {
                byte abyte0[] = messageDigest.digest();
                messageDigest.update(abyte0);
            }
            verifyResult = Arrays.equals(messageDigest.digest(), digestAttr) && sig.verify(digest);
        } else
        {
            if(RSAdata != null)
                sig.update(messageDigest.digest());
            verifyResult = sig.verify(digest);
        }
        verified = true;
        return verifyResult;
    }

    public Certificate[] getCertificates()
    {
        return (X509Certificate[])certs.toArray(new X509Certificate[certs.size()]);
    }

    public Collection getCRLs()
    {
        return crls;
    }

    public X509Certificate getSigningCertificate()
    {
        return signCert;
    }

    public int getVersion()
    {
        return version;
    }

    public int getSigningInfoVersion()
    {
        return signerversion;
    }

    public String getDigestAlgorithm()
    {
        String s = digestEncryptionAlgorithm;
        if(digestEncryptionAlgorithm.equals("1.2.840.113549.1.1.1") || digestEncryptionAlgorithm.equals("1.2.840.113549.1.1.4") || digestEncryptionAlgorithm.equals("1.2.840.113549.1.1.2") || digestEncryptionAlgorithm.equals("1.2.840.113549.1.1.5"))
            s = "RSA";
        else
        if(digestEncryptionAlgorithm.equals("1.2.840.10040.4.1"))
            s = "DSA";
        return getHashAlgorithm() + "with" + s;
    }

    public String getHashAlgorithm()
    {
        String s = digestAlgorithm;
        if(digestAlgorithm.equals("1.2.840.113549.2.5") || digestAlgorithm.equals("1.2.840.113549.1.1.4"))
            s = "MD5";
        else
        if(digestAlgorithm.equals("1.2.840.113549.2.2") || digestAlgorithm.equals("1.2.840.113549.1.1.2"))
            s = "MD2";
        else
        if(digestAlgorithm.equals("1.3.14.3.2.26") || digestAlgorithm.equals("1.2.840.113549.1.1.5"))
            s = "SHA1";
        return s;
    }

    public static KeyStore loadCacertsKeyStore()
    {
        return loadCacertsKeyStore(null);
    }

    public static KeyStore loadCacertsKeyStore(String s)
    {
        File file = new File(System.getProperty("java.home"), "lib");
        file = new File(file, "security");
        file = new File(file, "cacerts");
        FileInputStream fileinputstream = null;
        try
        {
            KeyStore keystore1;
            try
            {
                fileinputstream = new FileInputStream(file);
                KeyStore keystore;
                if(s == null)
                    keystore = KeyStore.getInstance("JKS");
                else
                    keystore = KeyStore.getInstance("JKS", s);
                keystore.load(fileinputstream, null);
                keystore1 = keystore;
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            return keystore1;
        }
        finally
        {
            try
            {
                if(fileinputstream != null)
                    fileinputstream.close();
            }
            catch(Exception exception2) { }
        }
    }

    public static String verifyCertificate(X509Certificate x509certificate, Collection collection, Calendar calendar)
    {
label0:
        {
            if(calendar == null)
                calendar = new GregorianCalendar();
            if(x509certificate.hasUnsupportedCriticalExtension())
                return "Has unsupported critical extension";
            try
            {
                x509certificate.checkValidity(calendar.getTime());
            }
            catch(Exception exception)
            {
                return exception.getMessage();
            }
            if(collection == null)
                break label0;
            Iterator iterator = collection.iterator();
            do
                if(!iterator.hasNext())
                    break label0;
            while(!((CRL)iterator.next()).isRevoked(x509certificate));
            return "Certificate revoked";
        }
        return null;
    }

    public static Object[] verifyCertificates(Certificate acertificate[], KeyStore keystore, Collection collection, Calendar calendar)
    {
        int i;
        if(calendar == null)
            calendar = new GregorianCalendar();
        i = 0;
_L5:
        if(i >= acertificate.length) goto _L2; else goto _L1
_L1:
        X509Certificate x509certificate;
        x509certificate = (X509Certificate)acertificate[i];
        String s = verifyCertificate(x509certificate, collection, calendar);
        if(s != null)
            return (new Object[] {
                x509certificate, s
            });
        Enumeration enumeration = keystore.aliases();
_L3:
        if(!enumeration.hasMoreElements())
            break MISSING_BLOCK_LABEL_151;
        String s1 = (String)enumeration.nextElement();
        if(keystore.isCertificateEntry(s1)) goto _L4; else goto _L3
_L4:
        X509Certificate x509certificate2 = (X509Certificate)keystore.getCertificate(s1);
        if(verifyCertificate(x509certificate2, collection, calendar) == null)
            try
            {
                x509certificate.verify(x509certificate2.getPublicKey());
                return null;
            }
            catch(Exception exception3) { }
            catch(Exception exception1) { }
          goto _L3
        Exception exception;
        exception;
        int j;
        for(j = 0; j < acertificate.length;)
        {
            if(j == i)
                continue;
            X509Certificate x509certificate1 = (X509Certificate)acertificate[j];
            try
            {
                x509certificate.verify(x509certificate1.getPublicKey());
                break;
            }
            catch(Exception exception2)
            {
                j++;
            }
        }

        if(j == acertificate.length)
            return (new Object[] {
                x509certificate, "Cannot be verified against the KeyStore or the certificate chain"
            });
        i++;
          goto _L5
_L2:
        return (new Object[] {
            null, "Invalid state. Possible circular certificate chain"
        });
    }

    private static DERObject getIssuer(byte abyte0[])
    {
        try
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
            ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
            return (DERObject)asn1sequence.getObjectAt((asn1sequence.getObjectAt(0) instanceof DERTaggedObject) ? 3 : 2);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    private static DERObject getSubject(byte abyte0[])
    {
        try
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
            ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
            return (DERObject)asn1sequence.getObjectAt((asn1sequence.getObjectAt(0) instanceof DERTaggedObject) ? 5 : 4);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static X509Name getIssuerFields(X509Certificate x509certificate)
    {
        try
        {
            return new X509Name((ASN1Sequence)getIssuer(x509certificate.getTBSCertificate()));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static X509Name getSubjectFields(X509Certificate x509certificate)
    {
        try
        {
            return new X509Name((ASN1Sequence)getSubject(x509certificate.getTBSCertificate()));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public byte[] getEncodedPKCS1()
    {
        try
        {
            if(externalDigest != null)
                digest = externalDigest;
            else
                digest = sig.sign();
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            asn1outputstream.writeObject(new DEROctetString(digest));
            asn1outputstream.close();
            return bytearrayoutputstream.toByteArray();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public void setExternalDigest(byte abyte0[], byte abyte1[], String s)
    {
        externalDigest = abyte0;
        externalRSAdata = abyte1;
        if(s != null)
            if(s.equals("RSA"))
                digestEncryptionAlgorithm = "1.2.840.113549.1.1.1";
            else
            if(s.equals("DSA"))
                digestEncryptionAlgorithm = "1.2.840.10040.4.1";
            else
                throw new ExceptionConverter(new NoSuchAlgorithmException("Unknown Key Algorithm " + s));
    }

    public byte[] getEncodedPKCS7()
    {
        return getEncodedPKCS7(null, null);
    }

    public byte[] getEncodedPKCS7(byte abyte0[], Calendar calendar)
    {
        try
        {
            if(externalDigest != null)
            {
                digest = externalDigest;
                if(RSAdata != null)
                    RSAdata = externalRSAdata;
            } else
            if(externalRSAdata != null && RSAdata != null)
            {
                RSAdata = externalRSAdata;
                sig.update(RSAdata);
                digest = sig.sign();
            } else
            {
                if(RSAdata != null)
                {
                    RSAdata = messageDigest.digest();
                    sig.update(RSAdata);
                }
                digest = sig.sign();
            }
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            ASN1EncodableVector asn1encodablevector3;
            for(Iterator iterator = digestalgos.iterator(); iterator.hasNext(); asn1encodablevector.add(new DERSequence(asn1encodablevector3)))
            {
                asn1encodablevector3 = new ASN1EncodableVector();
                asn1encodablevector3.add(new DERObjectIdentifier((String)iterator.next()));
                asn1encodablevector3.add(DERNull.INSTANCE);
            }

            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.7.1"));
            if(RSAdata != null)
                asn1encodablevector1.add(new DERTaggedObject(0, new DEROctetString(RSAdata)));
            DERSequence dersequence = new DERSequence(asn1encodablevector1);
            asn1encodablevector1 = new ASN1EncodableVector();
            ASN1InputStream asn1inputstream;
            for(Iterator iterator1 = certs.iterator(); iterator1.hasNext(); asn1encodablevector1.add(asn1inputstream.readObject()))
                asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(((X509Certificate)iterator1.next()).getEncoded()));

            DERSet derset = new DERSet(asn1encodablevector1);
            ASN1EncodableVector asn1encodablevector4 = new ASN1EncodableVector();
            asn1encodablevector4.add(new DERInteger(signerversion));
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(getIssuer(signCert.getTBSCertificate()));
            asn1encodablevector1.add(new DERInteger(signCert.getSerialNumber()));
            asn1encodablevector4.add(new DERSequence(asn1encodablevector1));
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier(digestAlgorithm));
            asn1encodablevector1.add(new DERNull());
            asn1encodablevector4.add(new DERSequence(asn1encodablevector1));
            if(abyte0 != null && calendar != null)
            {
                ASN1EncodableVector asn1encodablevector5 = new ASN1EncodableVector();
                asn1encodablevector1 = new ASN1EncodableVector();
                asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.3"));
                asn1encodablevector1.add(new DERSet(new DERObjectIdentifier("1.2.840.113549.1.7.1")));
                asn1encodablevector5.add(new DERSequence(asn1encodablevector1));
                asn1encodablevector1 = new ASN1EncodableVector();
                asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.5"));
                asn1encodablevector1.add(new DERSet(new DERUTCTime(calendar.getTime())));
                asn1encodablevector5.add(new DERSequence(asn1encodablevector1));
                asn1encodablevector1 = new ASN1EncodableVector();
                asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.4"));
                asn1encodablevector1.add(new DERSet(new DEROctetString(abyte0)));
                asn1encodablevector5.add(new DERSequence(asn1encodablevector1));
                if(!crls.isEmpty())
                {
                    asn1encodablevector1 = new ASN1EncodableVector();
                    asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113583.1.1.8"));
                    ASN1EncodableVector asn1encodablevector7 = new ASN1EncodableVector();
                    ASN1InputStream asn1inputstream2;
                    for(Iterator iterator3 = crls.iterator(); iterator3.hasNext(); asn1encodablevector7.add(asn1inputstream2.readObject()))
                        asn1inputstream2 = new ASN1InputStream(new ByteArrayInputStream(((X509CRL)iterator3.next()).getEncoded()));

                    asn1encodablevector1.add(new DERSet(new DERSequence(new DERTaggedObject(true, 0, new DERSequence(asn1encodablevector7)))));
                    asn1encodablevector5.add(new DERSequence(asn1encodablevector1));
                }
                asn1encodablevector4.add(new DERTaggedObject(false, 0, new DERSet(asn1encodablevector5)));
            }
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier(digestEncryptionAlgorithm));
            asn1encodablevector1.add(new DERNull());
            asn1encodablevector4.add(new DERSequence(asn1encodablevector1));
            asn1encodablevector4.add(new DEROctetString(digest));
            ASN1EncodableVector asn1encodablevector6 = new ASN1EncodableVector();
            asn1encodablevector6.add(new DERInteger(version));
            asn1encodablevector6.add(new DERSet(asn1encodablevector));
            asn1encodablevector6.add(dersequence);
            asn1encodablevector6.add(new DERTaggedObject(false, 0, derset));
            if(!crls.isEmpty())
            {
                ASN1EncodableVector asn1encodablevector2 = new ASN1EncodableVector();
                ASN1InputStream asn1inputstream1;
                for(Iterator iterator2 = crls.iterator(); iterator2.hasNext(); asn1encodablevector2.add(asn1inputstream1.readObject()))
                    asn1inputstream1 = new ASN1InputStream(new ByteArrayInputStream(((X509CRL)iterator2.next()).getEncoded()));

                DERSet derset1 = new DERSet(asn1encodablevector2);
                asn1encodablevector6.add(new DERTaggedObject(false, 1, derset1));
            }
            asn1encodablevector6.add(new DERSet(new DERSequence(asn1encodablevector4)));
            ASN1EncodableVector asn1encodablevector8 = new ASN1EncodableVector();
            asn1encodablevector8.add(new DERObjectIdentifier("1.2.840.113549.1.7.2"));
            asn1encodablevector8.add(new DERTaggedObject(0, new DERSequence(asn1encodablevector6)));
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            asn1outputstream.writeObject(new DERSequence(asn1encodablevector8));
            asn1outputstream.close();
            return bytearrayoutputstream.toByteArray();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public byte[] getAuthenticatedAttributeBytes(byte abyte0[], Calendar calendar)
    {
        try
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.3"));
            asn1encodablevector1.add(new DERSet(new DERObjectIdentifier("1.2.840.113549.1.7.1")));
            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.5"));
            asn1encodablevector1.add(new DERSet(new DERUTCTime(calendar.getTime())));
            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
            asn1encodablevector1 = new ASN1EncodableVector();
            asn1encodablevector1.add(new DERObjectIdentifier("1.2.840.113549.1.9.4"));
            asn1encodablevector1.add(new DERSet(new DEROctetString(abyte0)));
            asn1encodablevector.add(new DERSequence(asn1encodablevector1));
            if(!crls.isEmpty())
            {
                ASN1EncodableVector asn1encodablevector2 = new ASN1EncodableVector();
                asn1encodablevector2.add(new DERObjectIdentifier("1.2.840.113583.1.1.8"));
                ASN1EncodableVector asn1encodablevector3 = new ASN1EncodableVector();
                ASN1InputStream asn1inputstream;
                for(Iterator iterator = crls.iterator(); iterator.hasNext(); asn1encodablevector3.add(asn1inputstream.readObject()))
                    asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(((X509CRL)iterator.next()).getEncoded()));

                asn1encodablevector2.add(new DERSet(new DERSequence(new DERTaggedObject(true, 0, new DERSequence(asn1encodablevector3)))));
                asn1encodablevector.add(new DERSequence(asn1encodablevector2));
            }
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            asn1outputstream.writeObject(new DERSet(asn1encodablevector));
            asn1outputstream.close();
            return bytearrayoutputstream.toByteArray();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public String getReason()
    {
        return reason;
    }

    public void setReason(String s)
    {
        reason = s;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String s)
    {
        location = s;
    }

    public Calendar getSignDate()
    {
        return signDate;
    }

    public void setSignDate(Calendar calendar)
    {
        signDate = calendar;
    }

    public String getSignName()
    {
        return signName;
    }

    public void setSignName(String s)
    {
        signName = s;
    }

    private byte sigAttr[];
    private byte digestAttr[];
    private int version;
    private int signerversion;
    private Set digestalgos;
    private Collection certs;
    private Collection crls;
    private X509Certificate signCert;
    private byte digest[];
    private MessageDigest messageDigest;
    private String digestAlgorithm;
    private String digestEncryptionAlgorithm;
    private Signature sig;
    private transient PrivateKey privKey;
    private byte RSAdata[];
    private boolean verified;
    private boolean verifyResult;
    private byte externalDigest[];
    private byte externalRSAdata[];
    private static final String ID_PKCS7_DATA = "1.2.840.113549.1.7.1";
    private static final String ID_PKCS7_SIGNED_DATA = "1.2.840.113549.1.7.2";
    private static final String ID_MD5 = "1.2.840.113549.2.5";
    private static final String ID_MD2 = "1.2.840.113549.2.2";
    private static final String ID_SHA1 = "1.3.14.3.2.26";
    private static final String ID_RSA = "1.2.840.113549.1.1.1";
    private static final String ID_DSA = "1.2.840.10040.4.1";
    private static final String ID_CONTENT_TYPE = "1.2.840.113549.1.9.3";
    private static final String ID_MESSAGE_DIGEST = "1.2.840.113549.1.9.4";
    private static final String ID_SIGNING_TIME = "1.2.840.113549.1.9.5";
    private static final String ID_MD2RSA = "1.2.840.113549.1.1.2";
    private static final String ID_MD5RSA = "1.2.840.113549.1.1.4";
    private static final String ID_SHA1RSA = "1.2.840.113549.1.1.5";
    private static final String ID_ADBE_REVOCATION = "1.2.840.113583.1.1.8";
    private String reason;
    private String location;
    private Calendar signDate;
    private String signName;
}
