// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEPBEKey, JDKKeyFactory

public class JDKPKCS12KeyStore extends KeyStoreSpi
    implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore
{
    private static class IgnoresCaseHashtable
    {

        public void put(String s, Object obj)
        {
            String s1 = Strings.toLowerCase(s);
            String s2 = (String)keys.get(s1);
            if(s2 != null)
                orig.remove(s2);
            keys.put(s1, s);
            orig.put(s, obj);
        }

        public Enumeration keys()
        {
            return orig.keys();
        }

        public Object remove(String s)
        {
            String s1 = (String)keys.remove(Strings.toLowerCase(s));
            if(s1 == null)
                return null;
            else
                return orig.remove(s1);
        }

        public Object get(String s)
        {
            String s1 = (String)keys.get(Strings.toLowerCase(s));
            if(s1 == null)
                return null;
            else
                return orig.get(s1);
        }

        public Enumeration elements()
        {
            return orig.elements();
        }

        private Hashtable orig;
        private Hashtable keys;

        private IgnoresCaseHashtable()
        {
            orig = new Hashtable();
            keys = new Hashtable();
        }

    }

    public static class DefPKCS12KeyStore extends JDKPKCS12KeyStore
    {

        public DefPKCS12KeyStore()
        {
            super(null);
        }
    }

    public static class BCPKCS12KeyStore extends JDKPKCS12KeyStore
    {

        public BCPKCS12KeyStore()
        {
            super("BC");
        }
    }

    private class CertId
    {

        public int hashCode()
        {
            int i = id[0] & 0xff;
            for(int j = 1; j != id.length - 4; j++)
                i ^= (id[j] & 0xff) << 24 | (id[j + 1] & 0xff) << 16 | (id[j + 2] & 0xff) << 8 | id[j + 3] & 0xff;

            return i;
        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof CertId))
                return false;
            CertId certid = (CertId)obj;
            if(certid.id.length != id.length)
                return false;
            for(int i = 0; i != id.length; i++)
                if(certid.id[i] != id[i])
                    return false;

            return true;
        }

        byte id[];

        CertId(PublicKey publickey)
        {
            id = createSubjectKeyId(publickey).getKeyIdentifier();
        }

        CertId(byte abyte0[])
        {
            id = abyte0;
        }
    }


    public JDKPKCS12KeyStore(String s)
    {
        keys = new IgnoresCaseHashtable();
        localIds = new Hashtable();
        certs = new IgnoresCaseHashtable();
        chainCerts = new Hashtable();
        keyCerts = new Hashtable();
        random = new SecureRandom();
        certFact = null;
        try
        {
            if(s != null)
                certFact = CertificateFactory.getInstance("X.509", s);
            else
                certFact = CertificateFactory.getInstance("X.509");
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("can't create cert factory - " + exception.toString());
        }
    }

    private SubjectKeyIdentifier createSubjectKeyId(PublicKey publickey)
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(publickey.getEncoded())).readObject());
        return new SubjectKeyIdentifier(subjectpublickeyinfo);
        Exception exception;
        exception;
        throw new RuntimeException("error creating key");
    }

    public void setRandom(SecureRandom securerandom)
    {
        random = securerandom;
    }

    public Enumeration engineAliases()
    {
        Hashtable hashtable = new Hashtable();
        for(Enumeration enumeration = certs.keys(); enumeration.hasMoreElements(); hashtable.put(enumeration.nextElement(), "cert"));
        Enumeration enumeration1 = keys.keys();
        do
        {
            if(!enumeration1.hasMoreElements())
                break;
            String s = (String)enumeration1.nextElement();
            if(hashtable.get(s) == null)
                hashtable.put(s, "key");
        } while(true);
        return hashtable.keys();
    }

    public boolean engineContainsAlias(String s)
    {
        return certs.get(s) != null || keys.get(s) != null;
    }

    public void engineDeleteEntry(String s)
        throws KeyStoreException
    {
        Key key = (Key)keys.remove(s);
        Certificate certificate = (Certificate)certs.remove(s);
        if(certificate != null)
            chainCerts.remove(new CertId(certificate.getPublicKey()));
        if(key != null)
        {
            String s1 = (String)localIds.remove(s);
            if(s1 != null)
                certificate = (Certificate)keyCerts.remove(s1);
            if(certificate != null)
                chainCerts.remove(new CertId(certificate.getPublicKey()));
        }
        if(certificate == null && key == null)
            throw new KeyStoreException("no such entry as " + s);
        else
            return;
    }

    public Certificate engineGetCertificate(String s)
    {
        if(s == null)
            throw new IllegalArgumentException("null alias passed to getCertificate.");
        Certificate certificate = (Certificate)certs.get(s);
        if(certificate == null)
        {
            String s1 = (String)localIds.get(s);
            if(s1 != null)
                certificate = (Certificate)keyCerts.get(s1);
            else
                certificate = (Certificate)keyCerts.get(s);
        }
        return certificate;
    }

    public String engineGetCertificateAlias(Certificate certificate)
    {
        Enumeration enumeration = certs.elements();
        Enumeration enumeration1 = certs.keys();
        while(enumeration.hasMoreElements()) 
        {
            Certificate certificate1 = (Certificate)enumeration.nextElement();
            String s = (String)enumeration1.nextElement();
            if(certificate1.equals(certificate))
                return s;
        }
        enumeration = keyCerts.elements();
        enumeration1 = keyCerts.keys();
        while(enumeration.hasMoreElements()) 
        {
            Certificate certificate2 = (Certificate)enumeration.nextElement();
            String s1 = (String)enumeration1.nextElement();
            if(certificate2.equals(certificate))
                return s1;
        }
        return null;
    }

    public Certificate[] engineGetCertificateChain(String s)
    {
        if(s == null)
            throw new IllegalArgumentException("null alias passed to getCertificateChain.");
        if(!engineIsKeyEntry(s))
            return null;
        Object obj = engineGetCertificate(s);
        if(obj != null)
        {
            Vector vector = new Vector();
            while(obj != null) 
            {
                X509Certificate x509certificate = (X509Certificate)obj;
                Object obj1 = null;
                byte abyte0[] = x509certificate.getExtensionValue(X509Extensions.AuthorityKeyIdentifier.getId());
                if(abyte0 != null)
                    try
                    {
                        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                        byte abyte1[] = ((ASN1OctetString)asn1inputstream.readObject()).getOctets();
                        asn1inputstream = new ASN1InputStream(abyte1);
                        AuthorityKeyIdentifier authoritykeyidentifier = new AuthorityKeyIdentifier((ASN1Sequence)asn1inputstream.readObject());
                        if(authoritykeyidentifier.getKeyIdentifier() != null)
                            obj1 = (Certificate)chainCerts.get(new CertId(authoritykeyidentifier.getKeyIdentifier()));
                    }
                    catch(IOException ioexception)
                    {
                        throw new RuntimeException(ioexception.toString());
                    }
                if(obj1 == null)
                {
                    java.security.Principal principal = x509certificate.getIssuerDN();
                    java.security.Principal principal1 = x509certificate.getSubjectDN();
                    if(!principal.equals(principal1))
                    {
                        Enumeration enumeration = chainCerts.keys();
                        do
                        {
                            if(!enumeration.hasMoreElements())
                                break;
                            X509Certificate x509certificate1 = (X509Certificate)chainCerts.get(enumeration.nextElement());
                            java.security.Principal principal2 = x509certificate1.getSubjectDN();
                            if(!principal2.equals(principal))
                                continue;
                            try
                            {
                                x509certificate.verify(x509certificate1.getPublicKey());
                                obj1 = x509certificate1;
                                break;
                            }
                            catch(Exception exception) { }
                        } while(true);
                    }
                }
                vector.addElement(obj);
                if(obj1 != obj)
                    obj = obj1;
                else
                    obj = null;
            }
            Certificate acertificate[] = new Certificate[vector.size()];
            for(int i = 0; i != acertificate.length; i++)
                acertificate[i] = (Certificate)vector.elementAt(i);

            return acertificate;
        } else
        {
            return null;
        }
    }

    public Date engineGetCreationDate(String s)
    {
        return new Date();
    }

    public Key engineGetKey(String s, char ac[])
        throws NoSuchAlgorithmException, UnrecoverableKeyException
    {
        if(s == null)
            throw new IllegalArgumentException("null alias passed to getKey.");
        else
            return (Key)keys.get(s);
    }

    public boolean engineIsCertificateEntry(String s)
    {
        return certs.get(s) != null && keys.get(s) == null;
    }

    public boolean engineIsKeyEntry(String s)
    {
        return keys.get(s) != null;
    }

    public void engineSetCertificateEntry(String s, Certificate certificate)
        throws KeyStoreException
    {
        if(keys.get(s) != null)
        {
            throw new KeyStoreException("There is a key entry with the name " + s + ".");
        } else
        {
            certs.put(s, certificate);
            chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
            return;
        }
    }

    public void engineSetKeyEntry(String s, byte abyte0[], Certificate acertificate[])
        throws KeyStoreException
    {
        throw new RuntimeException("operation not supported");
    }

    public void engineSetKeyEntry(String s, Key key, char ac[], Certificate acertificate[])
        throws KeyStoreException
    {
        if((key instanceof PrivateKey) && acertificate == null)
            throw new KeyStoreException("no certificate chain for private key");
        if(keys.get(s) != null)
            engineDeleteEntry(s);
        keys.put(s, key);
        certs.put(s, acertificate[0]);
        for(int i = 0; i != acertificate.length; i++)
            chainCerts.put(new CertId(acertificate[i].getPublicKey()), acertificate[i]);

    }

    public int engineSize()
    {
        Hashtable hashtable = new Hashtable();
        for(Enumeration enumeration = certs.keys(); enumeration.hasMoreElements(); hashtable.put(enumeration.nextElement(), "cert"));
        Enumeration enumeration1 = keys.keys();
        do
        {
            if(!enumeration1.hasMoreElements())
                break;
            String s = (String)enumeration1.nextElement();
            if(hashtable.get(s) == null)
                hashtable.put(s, "key");
        } while(true);
        return hashtable.size();
    }

    protected PrivateKey unwrapKey(AlgorithmIdentifier algorithmidentifier, byte abyte0[], char ac[], boolean flag)
        throws IOException
    {
        String s = algorithmidentifier.getObjectId().getId();
        PKCS12PBEParams pkcs12pbeparams = new PKCS12PBEParams((ASN1Sequence)algorithmidentifier.getParameters());
        PBEKeySpec pbekeyspec = new PBEKeySpec(ac);
        PrivateKey privatekey;
        try
        {
            SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(s, "BC");
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(pkcs12pbeparams.getIV(), pkcs12pbeparams.getIterations().intValue());
            javax.crypto.SecretKey secretkey = secretkeyfactory.generateSecret(pbekeyspec);
            ((JCEPBEKey)secretkey).setTryWrongPKCS12Zero(flag);
            Cipher cipher = Cipher.getInstance(s, "BC");
            cipher.init(4, secretkey, pbeparameterspec);
            privatekey = (PrivateKey)cipher.unwrap(abyte0, "", 2);
        }
        catch(Exception exception)
        {
            throw new IOException("exception unwrapping private key - " + exception.toString());
        }
        return privatekey;
    }

    protected byte[] wrapKey(String s, Key key, PKCS12PBEParams pkcs12pbeparams, char ac[])
        throws IOException
    {
        PBEKeySpec pbekeyspec = new PBEKeySpec(ac);
        byte abyte0[];
        try
        {
            SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(s, "BC");
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(pkcs12pbeparams.getIV(), pkcs12pbeparams.getIterations().intValue());
            Cipher cipher = Cipher.getInstance(s, "BC");
            cipher.init(3, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
            abyte0 = cipher.wrap(key);
        }
        catch(Exception exception)
        {
            throw new IOException("exception encrypting data - " + exception.toString());
        }
        return abyte0;
    }

    protected byte[] cryptData(boolean flag, AlgorithmIdentifier algorithmidentifier, char ac[], boolean flag1, byte abyte0[])
        throws IOException
    {
        String s;
        PKCS12PBEParams pkcs12pbeparams;
        PBEKeySpec pbekeyspec;
        s = algorithmidentifier.getObjectId().getId();
        pkcs12pbeparams = new PKCS12PBEParams((ASN1Sequence)algorithmidentifier.getParameters());
        pbekeyspec = new PBEKeySpec(ac);
        Cipher cipher;
        SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(s, "BC");
        PBEParameterSpec pbeparameterspec = new PBEParameterSpec(pkcs12pbeparams.getIV(), pkcs12pbeparams.getIterations().intValue());
        JCEPBEKey jcepbekey = (JCEPBEKey)secretkeyfactory.generateSecret(pbekeyspec);
        jcepbekey.setTryWrongPKCS12Zero(flag1);
        cipher = Cipher.getInstance(s, "BC");
        byte byte0 = ((byte)(flag ? 1 : 2));
        cipher.init(byte0, jcepbekey, pbeparameterspec);
        return cipher.doFinal(abyte0);
        Exception exception;
        exception;
        throw new IOException("exception decrypting data - " + exception.toString());
    }

    public void engineLoad(InputStream inputstream, char ac[])
        throws IOException
    {
        if(inputstream == null)
            return;
        if(ac == null)
            throw new NullPointerException("No password supplied for PKCS#12 KeyStore.");
        BufferedInputStream bufferedinputstream = new BufferedInputStream(inputstream);
        bufferedinputstream.mark(10);
        int i = bufferedinputstream.read();
        if(i != 48)
            throw new IOException("stream does not represent a PKCS12 key store");
        bufferedinputstream.reset();
        ASN1InputStream asn1inputstream = new ASN1InputStream(bufferedinputstream);
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        Pfx pfx = new Pfx(asn1sequence);
        ContentInfo contentinfo = pfx.getAuthSafe();
        Vector vector = new Vector();
        boolean flag = false;
        boolean flag1 = false;
        if(pfx.getMacData() != null)
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            BEROutputStream beroutputstream = new BEROutputStream(bytearrayoutputstream);
            MacData macdata = pfx.getMacData();
            DigestInfo digestinfo = macdata.getMac();
            AlgorithmIdentifier algorithmidentifier = digestinfo.getAlgorithmId();
            byte abyte1[] = macdata.getSalt();
            int i1 = macdata.getIterationCount().intValue();
            beroutputstream.writeObject(contentinfo);
            byte abyte2[] = ((ASN1OctetString)contentinfo.getContent()).getOctets();
            try
            {
                byte abyte3[] = calculatePbeMac(algorithmidentifier.getObjectId(), abyte1, i1, ac, false, abyte2);
                byte abyte5[] = digestinfo.getDigest();
                if(!Arrays.areEqual(abyte3, abyte5))
                {
                    if(ac.length > 0)
                        throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                    byte abyte4[] = calculatePbeMac(algorithmidentifier.getObjectId(), abyte1, i1, ac, true, abyte2);
                    if(!Arrays.areEqual(abyte4, abyte5))
                        throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                    flag1 = true;
                }
            }
            catch(IOException ioexception)
            {
                throw ioexception;
            }
            catch(Exception exception1)
            {
                throw new IOException("error constructing MAC: " + exception1.toString());
            }
        }
        keys = new IgnoresCaseHashtable();
        localIds = new Hashtable();
        if(contentinfo.getContentType().equals(PKCSObjectIdentifiers.data))
        {
            ASN1InputStream asn1inputstream1 = new ASN1InputStream(((ASN1OctetString)contentinfo.getContent()).getOctets());
            AuthenticatedSafe authenticatedsafe = new AuthenticatedSafe((ASN1Sequence)asn1inputstream1.readObject());
            ContentInfo acontentinfo[] = authenticatedsafe.getContentInfo();
label0:
            for(int k = 0; k != acontentinfo.length; k++)
            {
                if(acontentinfo[k].getContentType().equals(PKCSObjectIdentifiers.data))
                {
                    ASN1InputStream asn1inputstream2 = new ASN1InputStream(((ASN1OctetString)acontentinfo[k].getContent()).getOctets());
                    ASN1Sequence asn1sequence1 = (ASN1Sequence)asn1inputstream2.readObject();
                    int l = 0;
                    do
                    {
                        if(l == asn1sequence1.size())
                            continue label0;
                        SafeBag safebag1 = new SafeBag((ASN1Sequence)asn1sequence1.getObjectAt(l));
                        if(safebag1.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag))
                        {
                            EncryptedPrivateKeyInfo encryptedprivatekeyinfo = new EncryptedPrivateKeyInfo((ASN1Sequence)safebag1.getBagValue());
                            PrivateKey privatekey = unwrapKey(encryptedprivatekeyinfo.getEncryptionAlgorithm(), encryptedprivatekeyinfo.getEncryptedData(), ac, flag1);
                            PKCS12BagAttributeCarrier pkcs12bagattributecarrier = (PKCS12BagAttributeCarrier)privatekey;
                            String s3 = null;
                            ASN1OctetString asn1octetstring1 = null;
                            if(safebag1.getBagAttributes() != null)
                            {
                                Enumeration enumeration1 = safebag1.getBagAttributes().getObjects();
                                do
                                {
                                    if(!enumeration1.hasMoreElements())
                                        break;
                                    ASN1Sequence asn1sequence4 = (ASN1Sequence)enumeration1.nextElement();
                                    DERObjectIdentifier derobjectidentifier1 = (DERObjectIdentifier)asn1sequence4.getObjectAt(0);
                                    ASN1Set asn1set = (ASN1Set)asn1sequence4.getObjectAt(1);
                                    DERObject derobject1 = null;
                                    if(asn1set.size() > 0)
                                    {
                                        derobject1 = (DERObject)asn1set.getObjectAt(0);
                                        pkcs12bagattributecarrier.setBagAttribute(derobjectidentifier1, derobject1);
                                    }
                                    if(derobjectidentifier1.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName))
                                    {
                                        s3 = ((DERBMPString)derobject1).getString();
                                        keys.put(s3, privatekey);
                                    } else
                                    if(derobjectidentifier1.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId))
                                        asn1octetstring1 = (ASN1OctetString)derobject1;
                                } while(true);
                            }
                            if(asn1octetstring1 != null)
                            {
                                String s6 = new String(Hex.encode(asn1octetstring1.getOctets()));
                                if(s3 == null)
                                    keys.put(s6, privatekey);
                                else
                                    localIds.put(s3, s6);
                            } else
                            {
                                flag = true;
                                keys.put("unmarked", privatekey);
                            }
                        } else
                        if(safebag1.getBagId().equals(PKCSObjectIdentifiers.certBag))
                        {
                            vector.addElement(safebag1);
                        } else
                        {
                            System.out.println("extra in data " + safebag1.getBagId());
                            System.out.println(ASN1Dump.dumpAsString(safebag1));
                        }
                        l++;
                    } while(true);
                }
                if(acontentinfo[k].getContentType().equals(PKCSObjectIdentifiers.encryptedData))
                {
                    EncryptedData encrypteddata = new EncryptedData((ASN1Sequence)acontentinfo[k].getContent());
                    byte abyte0[] = cryptData(false, encrypteddata.getEncryptionAlgorithm(), ac, flag1, encrypteddata.getContent().getOctets());
                    ASN1Sequence asn1sequence2 = (ASN1Sequence)ASN1Object.fromByteArray(abyte0);
                    int j1 = 0;
                    do
                    {
                        if(j1 == asn1sequence2.size())
                            continue label0;
                        SafeBag safebag2 = new SafeBag((ASN1Sequence)asn1sequence2.getObjectAt(j1));
                        if(safebag2.getBagId().equals(PKCSObjectIdentifiers.certBag))
                            vector.addElement(safebag2);
                        else
                        if(safebag2.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag))
                        {
                            EncryptedPrivateKeyInfo encryptedprivatekeyinfo1 = new EncryptedPrivateKeyInfo((ASN1Sequence)safebag2.getBagValue());
                            PrivateKey privatekey1 = unwrapKey(encryptedprivatekeyinfo1.getEncryptionAlgorithm(), encryptedprivatekeyinfo1.getEncryptedData(), ac, flag1);
                            PKCS12BagAttributeCarrier pkcs12bagattributecarrier1 = (PKCS12BagAttributeCarrier)privatekey1;
                            String s4 = null;
                            ASN1OctetString asn1octetstring2 = null;
                            Enumeration enumeration2 = safebag2.getBagAttributes().getObjects();
                            do
                            {
                                if(!enumeration2.hasMoreElements())
                                    break;
                                ASN1Sequence asn1sequence5 = (ASN1Sequence)enumeration2.nextElement();
                                DERObjectIdentifier derobjectidentifier2 = (DERObjectIdentifier)asn1sequence5.getObjectAt(0);
                                ASN1Set asn1set1 = (ASN1Set)asn1sequence5.getObjectAt(1);
                                DERObject derobject2 = null;
                                if(asn1set1.size() > 0)
                                {
                                    derobject2 = (DERObject)asn1set1.getObjectAt(0);
                                    pkcs12bagattributecarrier1.setBagAttribute(derobjectidentifier2, derobject2);
                                }
                                if(derobjectidentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName))
                                {
                                    s4 = ((DERBMPString)derobject2).getString();
                                    keys.put(s4, privatekey1);
                                } else
                                if(derobjectidentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId))
                                    asn1octetstring2 = (ASN1OctetString)derobject2;
                            } while(true);
                            String s7 = new String(Hex.encode(asn1octetstring2.getOctets()));
                            if(s4 == null)
                                keys.put(s7, privatekey1);
                            else
                                localIds.put(s4, s7);
                        } else
                        if(safebag2.getBagId().equals(PKCSObjectIdentifiers.keyBag))
                        {
                            PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo((ASN1Sequence)safebag2.getBagValue());
                            PrivateKey privatekey2 = JDKKeyFactory.createPrivateKeyFromPrivateKeyInfo(privatekeyinfo);
                            PKCS12BagAttributeCarrier pkcs12bagattributecarrier2 = (PKCS12BagAttributeCarrier)privatekey2;
                            String s5 = null;
                            ASN1OctetString asn1octetstring3 = null;
                            Enumeration enumeration3 = safebag2.getBagAttributes().getObjects();
                            do
                            {
                                if(!enumeration3.hasMoreElements())
                                    break;
                                ASN1Sequence asn1sequence6 = (ASN1Sequence)enumeration3.nextElement();
                                DERObjectIdentifier derobjectidentifier3 = (DERObjectIdentifier)asn1sequence6.getObjectAt(0);
                                ASN1Set asn1set2 = (ASN1Set)asn1sequence6.getObjectAt(1);
                                DERObject derobject3 = null;
                                if(asn1set2.size() > 0)
                                {
                                    derobject3 = (DERObject)asn1set2.getObjectAt(0);
                                    pkcs12bagattributecarrier2.setBagAttribute(derobjectidentifier3, derobject3);
                                }
                                if(derobjectidentifier3.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName))
                                {
                                    s5 = ((DERBMPString)derobject3).getString();
                                    keys.put(s5, privatekey2);
                                } else
                                if(derobjectidentifier3.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId))
                                    asn1octetstring3 = (ASN1OctetString)derobject3;
                            } while(true);
                            String s8 = new String(Hex.encode(asn1octetstring3.getOctets()));
                            if(s5 == null)
                                keys.put(s8, privatekey2);
                            else
                                localIds.put(s5, s8);
                        } else
                        {
                            System.out.println("extra in encryptedData " + safebag2.getBagId());
                            System.out.println(ASN1Dump.dumpAsString(safebag2));
                        }
                        j1++;
                    } while(true);
                }
                System.out.println("extra " + acontentinfo[k].getContentType().getId());
                System.out.println("extra " + ASN1Dump.dumpAsString(acontentinfo[k].getContent()));
            }

        }
        certs = new IgnoresCaseHashtable();
        chainCerts = new Hashtable();
        keyCerts = new Hashtable();
        for(int j = 0; j != vector.size(); j++)
        {
            SafeBag safebag = (SafeBag)vector.elementAt(j);
            CertBag certbag = new CertBag((ASN1Sequence)safebag.getBagValue());
            if(!certbag.getCertId().equals(PKCSObjectIdentifiers.x509Certificate))
                throw new RuntimeException("Unsupported certificate type: " + certbag.getCertId());
            Certificate certificate;
            try
            {
                ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(((ASN1OctetString)certbag.getCertValue()).getOctets());
                certificate = certFact.generateCertificate(bytearrayinputstream);
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.toString());
            }
            ASN1OctetString asn1octetstring = null;
            String s = null;
            if(safebag.getBagAttributes() != null)
            {
                Enumeration enumeration = safebag.getBagAttributes().getObjects();
                do
                {
                    if(!enumeration.hasMoreElements())
                        break;
                    ASN1Sequence asn1sequence3 = (ASN1Sequence)enumeration.nextElement();
                    DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)asn1sequence3.getObjectAt(0);
                    DERObject derobject = (DERObject)((ASN1Set)asn1sequence3.getObjectAt(1)).getObjectAt(0);
                    if(certificate instanceof PKCS12BagAttributeCarrier)
                    {
                        PKCS12BagAttributeCarrier pkcs12bagattributecarrier3 = (PKCS12BagAttributeCarrier)certificate;
                        pkcs12bagattributecarrier3.setBagAttribute(derobjectidentifier, derobject);
                    }
                    if(derobjectidentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName))
                        s = ((DERBMPString)derobject).getString();
                    else
                    if(derobjectidentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId))
                        asn1octetstring = (ASN1OctetString)derobject;
                } while(true);
            }
            chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
            if(flag)
            {
                if(keyCerts.isEmpty())
                {
                    String s1 = new String(Hex.encode(createSubjectKeyId(certificate.getPublicKey()).getKeyIdentifier()));
                    keyCerts.put(s1, certificate);
                    keys.put(s1, keys.remove("unmarked"));
                }
                continue;
            }
            if(asn1octetstring != null)
            {
                String s2 = new String(Hex.encode(asn1octetstring.getOctets()));
                keyCerts.put(s2, certificate);
            }
            if(s != null)
                certs.put(s, certificate);
        }

    }

    public void engineStore(OutputStream outputstream, char ac[])
        throws IOException
    {
        BERConstructedOctetString berconstructedoctetstring;
        ASN1EncodableVector asn1encodablevector1;
        AlgorithmIdentifier algorithmidentifier1;
        Hashtable hashtable;
        Enumeration enumeration2;
        if(ac == null)
            throw new NullPointerException("No password supplied for PKCS#12 KeyStore.");
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        SafeBag safebag;
        for(Enumeration enumeration = keys.keys(); enumeration.hasMoreElements(); asn1encodablevector.add(safebag))
        {
            byte abyte0[] = new byte[20];
            random.nextBytes(abyte0);
            String s = (String)enumeration.nextElement();
            PrivateKey privatekey = (PrivateKey)keys.get(s);
            PKCS12PBEParams pkcs12pbeparams = new PKCS12PBEParams(abyte0, 1024);
            byte abyte3[] = wrapKey(KEY_ALGORITHM.getId(), privatekey, pkcs12pbeparams, ac);
            AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(KEY_ALGORITHM, pkcs12pbeparams.getDERObject());
            EncryptedPrivateKeyInfo encryptedprivatekeyinfo = new EncryptedPrivateKeyInfo(algorithmidentifier, abyte3);
            boolean flag = false;
            ASN1EncodableVector asn1encodablevector2 = new ASN1EncodableVector();
            if(privatekey instanceof PKCS12BagAttributeCarrier)
            {
                PKCS12BagAttributeCarrier pkcs12bagattributecarrier = (PKCS12BagAttributeCarrier)privatekey;
                DERBMPString derbmpstring = (DERBMPString)pkcs12bagattributecarrier.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                if(derbmpstring == null || !derbmpstring.getString().equals(s))
                    pkcs12bagattributecarrier.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(s));
                if(pkcs12bagattributecarrier.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId) == null)
                {
                    Certificate certificate3 = engineGetCertificate(s);
                    pkcs12bagattributecarrier.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId, createSubjectKeyId(certificate3.getPublicKey()));
                }
                ASN1EncodableVector asn1encodablevector7;
                for(Enumeration enumeration3 = pkcs12bagattributecarrier.getBagAttributeKeys(); enumeration3.hasMoreElements(); asn1encodablevector2.add(new DERSequence(asn1encodablevector7)))
                {
                    DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration3.nextElement();
                    asn1encodablevector7 = new ASN1EncodableVector();
                    asn1encodablevector7.add(derobjectidentifier);
                    asn1encodablevector7.add(new DERSet(pkcs12bagattributecarrier.getBagAttribute(derobjectidentifier)));
                    flag = true;
                }

            }
            if(!flag)
            {
                ASN1EncodableVector asn1encodablevector3 = new ASN1EncodableVector();
                Certificate certificate2 = engineGetCertificate(s);
                asn1encodablevector3.add(PKCSObjectIdentifiers.pkcs_9_at_localKeyId);
                asn1encodablevector3.add(new DERSet(createSubjectKeyId(certificate2.getPublicKey())));
                asn1encodablevector2.add(new DERSequence(asn1encodablevector3));
                asn1encodablevector3 = new ASN1EncodableVector();
                asn1encodablevector3.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                asn1encodablevector3.add(new DERSet(new DERBMPString(s)));
                asn1encodablevector2.add(new DERSequence(asn1encodablevector3));
            }
            safebag = new SafeBag(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag, encryptedprivatekeyinfo.getDERObject(), new DERSet(asn1encodablevector2));
        }

        byte abyte1[] = (new DERSequence(asn1encodablevector)).getDEREncoded();
        berconstructedoctetstring = new BERConstructedOctetString(abyte1);
        byte abyte2[] = new byte[20];
        random.nextBytes(abyte2);
        asn1encodablevector1 = new ASN1EncodableVector();
        PKCS12PBEParams pkcs12pbeparams1 = new PKCS12PBEParams(abyte2, 1024);
        algorithmidentifier1 = new AlgorithmIdentifier(CERT_ALGORITHM, pkcs12pbeparams1.getDERObject());
        hashtable = new Hashtable();
        for(Enumeration enumeration1 = keys.keys(); enumeration1.hasMoreElements();)
            try
            {
                String s1 = (String)enumeration1.nextElement();
                Certificate certificate = engineGetCertificate(s1);
                boolean flag1 = false;
                CertBag certbag1 = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(certificate.getEncoded()));
                ASN1EncodableVector asn1encodablevector5 = new ASN1EncodableVector();
                if(certificate instanceof PKCS12BagAttributeCarrier)
                {
                    PKCS12BagAttributeCarrier pkcs12bagattributecarrier2 = (PKCS12BagAttributeCarrier)certificate;
                    DERBMPString derbmpstring1 = (DERBMPString)pkcs12bagattributecarrier2.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    if(derbmpstring1 == null || !derbmpstring1.getString().equals(s1))
                        pkcs12bagattributecarrier2.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(s1));
                    if(pkcs12bagattributecarrier2.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId) == null)
                        pkcs12bagattributecarrier2.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId, createSubjectKeyId(certificate.getPublicKey()));
                    for(Enumeration enumeration5 = pkcs12bagattributecarrier2.getBagAttributeKeys(); enumeration5.hasMoreElements();)
                    {
                        DERObjectIdentifier derobjectidentifier2 = (DERObjectIdentifier)enumeration5.nextElement();
                        ASN1EncodableVector asn1encodablevector11 = new ASN1EncodableVector();
                        asn1encodablevector11.add(derobjectidentifier2);
                        asn1encodablevector11.add(new DERSet(pkcs12bagattributecarrier2.getBagAttribute(derobjectidentifier2)));
                        asn1encodablevector5.add(new DERSequence(asn1encodablevector11));
                        flag1 = true;
                    }

                }
                if(!flag1)
                {
                    ASN1EncodableVector asn1encodablevector8 = new ASN1EncodableVector();
                    asn1encodablevector8.add(PKCSObjectIdentifiers.pkcs_9_at_localKeyId);
                    asn1encodablevector8.add(new DERSet(createSubjectKeyId(certificate.getPublicKey())));
                    asn1encodablevector5.add(new DERSequence(asn1encodablevector8));
                    asn1encodablevector8 = new ASN1EncodableVector();
                    asn1encodablevector8.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    asn1encodablevector8.add(new DERSet(new DERBMPString(s1)));
                    asn1encodablevector5.add(new DERSequence(asn1encodablevector8));
                }
                SafeBag safebag2 = new SafeBag(PKCSObjectIdentifiers.certBag, certbag1.getDERObject(), new DERSet(asn1encodablevector5));
                asn1encodablevector1.add(safebag2);
                hashtable.put(certificate, certificate);
            }
            catch(CertificateEncodingException certificateencodingexception)
            {
                throw new IOException("Error encoding certificate: " + certificateencodingexception.toString());
            }

        enumeration2 = certs.keys();
_L2:
        if(!enumeration2.hasMoreElements())
            break; /* Loop/switch isn't completed */
        String s2;
        Certificate certificate1;
        boolean flag2;
        s2 = (String)enumeration2.nextElement();
        certificate1 = (Certificate)certs.get(s2);
        flag2 = false;
        if(keys.get(s2) == null)
            try
            {
                CertBag certbag2 = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(certificate1.getEncoded()));
                ASN1EncodableVector asn1encodablevector6 = new ASN1EncodableVector();
                if(certificate1 instanceof PKCS12BagAttributeCarrier)
                {
                    PKCS12BagAttributeCarrier pkcs12bagattributecarrier3 = (PKCS12BagAttributeCarrier)certificate1;
                    DERBMPString derbmpstring2 = (DERBMPString)pkcs12bagattributecarrier3.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    if(derbmpstring2 == null || !derbmpstring2.getString().equals(s2))
                        pkcs12bagattributecarrier3.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(s2));
                    for(Enumeration enumeration6 = pkcs12bagattributecarrier3.getBagAttributeKeys(); enumeration6.hasMoreElements();)
                    {
                        DERObjectIdentifier derobjectidentifier3 = (DERObjectIdentifier)enumeration6.nextElement();
                        ASN1EncodableVector asn1encodablevector12 = new ASN1EncodableVector();
                        asn1encodablevector12.add(derobjectidentifier3);
                        asn1encodablevector12.add(new DERSet(pkcs12bagattributecarrier3.getBagAttribute(derobjectidentifier3)));
                        asn1encodablevector6.add(new DERSequence(asn1encodablevector12));
                        flag2 = true;
                    }

                }
                if(!flag2)
                {
                    ASN1EncodableVector asn1encodablevector9 = new ASN1EncodableVector();
                    asn1encodablevector9.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    asn1encodablevector9.add(new DERSet(new DERBMPString(s2)));
                    asn1encodablevector6.add(new DERSequence(asn1encodablevector9));
                }
                SafeBag safebag3 = new SafeBag(PKCSObjectIdentifiers.certBag, certbag2.getDERObject(), new DERSet(asn1encodablevector6));
                asn1encodablevector1.add(safebag3);
                hashtable.put(certificate1, certificate1);
            }
            catch(CertificateEncodingException certificateencodingexception1)
            {
                throw new IOException("Error encoding certificate: " + certificateencodingexception1.toString());
            }
        if(true) goto _L2; else goto _L1
_L1:
        enumeration2 = chainCerts.keys();
_L4:
        if(!enumeration2.hasMoreElements())
            break; /* Loop/switch isn't completed */
        CertId certid = (CertId)enumeration2.nextElement();
        certificate1 = (Certificate)chainCerts.get(certid);
        if(hashtable.get(certificate1) == null)
            try
            {
                CertBag certbag = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(certificate1.getEncoded()));
                ASN1EncodableVector asn1encodablevector4 = new ASN1EncodableVector();
                if(certificate1 instanceof PKCS12BagAttributeCarrier)
                {
                    PKCS12BagAttributeCarrier pkcs12bagattributecarrier1 = (PKCS12BagAttributeCarrier)certificate1;
                    ASN1EncodableVector asn1encodablevector10;
                    for(Enumeration enumeration4 = pkcs12bagattributecarrier1.getBagAttributeKeys(); enumeration4.hasMoreElements(); asn1encodablevector4.add(new DERSequence(asn1encodablevector10)))
                    {
                        DERObjectIdentifier derobjectidentifier1 = (DERObjectIdentifier)enumeration4.nextElement();
                        asn1encodablevector10 = new ASN1EncodableVector();
                        asn1encodablevector10.add(derobjectidentifier1);
                        asn1encodablevector10.add(new DERSet(pkcs12bagattributecarrier1.getBagAttribute(derobjectidentifier1)));
                    }

                }
                SafeBag safebag1 = new SafeBag(PKCSObjectIdentifiers.certBag, certbag.getDERObject(), new DERSet(asn1encodablevector4));
                asn1encodablevector1.add(safebag1);
            }
            catch(CertificateEncodingException certificateencodingexception2)
            {
                throw new IOException("Error encoding certificate: " + certificateencodingexception2.toString());
            }
        if(true) goto _L4; else goto _L3
_L3:
        byte abyte4[] = (new DERSequence(asn1encodablevector1)).getDEREncoded();
        byte abyte5[] = cryptData(true, algorithmidentifier1, ac, false, abyte4);
        EncryptedData encrypteddata = new EncryptedData(PKCSObjectIdentifiers.data, algorithmidentifier1, new BERConstructedOctetString(abyte5));
        ContentInfo acontentinfo[] = {
            new ContentInfo(PKCSObjectIdentifiers.data, berconstructedoctetstring), new ContentInfo(PKCSObjectIdentifiers.encryptedData, encrypteddata.getDERObject())
        };
        AuthenticatedSafe authenticatedsafe = new AuthenticatedSafe(acontentinfo);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        BEROutputStream beroutputstream = new BEROutputStream(bytearrayoutputstream);
        beroutputstream.writeObject(authenticatedsafe);
        byte abyte6[] = bytearrayoutputstream.toByteArray();
        ContentInfo contentinfo = new ContentInfo(PKCSObjectIdentifiers.data, new BERConstructedOctetString(abyte6));
        byte abyte7[] = new byte[20];
        char c = '\u0400';
        random.nextBytes(abyte7);
        byte abyte8[] = ((ASN1OctetString)contentinfo.getContent()).getOctets();
        MacData macdata;
        try
        {
            byte abyte9[] = calculatePbeMac(X509ObjectIdentifiers.id_SHA1, abyte7, c, ac, false, abyte8);
            AlgorithmIdentifier algorithmidentifier2 = new AlgorithmIdentifier(X509ObjectIdentifiers.id_SHA1, new DERNull());
            DigestInfo digestinfo = new DigestInfo(algorithmidentifier2, abyte9);
            macdata = new MacData(digestinfo, abyte7, c);
        }
        catch(Exception exception)
        {
            throw new IOException("error constructing MAC: " + exception.toString());
        }
        Pfx pfx = new Pfx(contentinfo, macdata);
        beroutputstream = new BEROutputStream(outputstream);
        beroutputstream.writeObject(pfx);
        return;
    }

    private static byte[] calculatePbeMac(DERObjectIdentifier derobjectidentifier, byte abyte0[], int i, char ac[], boolean flag, byte abyte1[])
        throws Exception
    {
        SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(derobjectidentifier.getId(), "BC");
        PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte0, i);
        PBEKeySpec pbekeyspec = new PBEKeySpec(ac);
        JCEPBEKey jcepbekey = (JCEPBEKey)secretkeyfactory.generateSecret(pbekeyspec);
        jcepbekey.setTryWrongPKCS12Zero(flag);
        Mac mac = Mac.getInstance(derobjectidentifier.getId(), "BC");
        mac.init(jcepbekey, pbeparameterspec);
        mac.update(abyte1);
        return mac.doFinal();
    }

    private static final int SALT_SIZE = 20;
    private static final int MIN_ITERATIONS = 1024;
    private static final DERObjectIdentifier KEY_ALGORITHM;
    private static final DERObjectIdentifier CERT_ALGORITHM;
    private IgnoresCaseHashtable keys;
    private Hashtable localIds;
    private IgnoresCaseHashtable certs;
    private Hashtable chainCerts;
    private Hashtable keyCerts;
    static final int NULL = 0;
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int SECRET = 3;
    static final int SEALED = 4;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    protected SecureRandom random;
    private CertificateFactory certFact;

    static 
    {
        KEY_ALGORITHM = PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC;
        CERT_ALGORITHM = PKCSObjectIdentifiers.pbewithSHAAnd40BitRC2_CBC;
    }

}
