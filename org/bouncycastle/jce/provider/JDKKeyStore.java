// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.security.*;
import java.security.cert.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.generators.PKCS12ParametersGenerator;
import org.bouncycastle.crypto.io.*;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jce.interfaces.BCKeyStore;

public class JDKKeyStore extends KeyStoreSpi
    implements BCKeyStore
{
    public static class BouncyCastleStore extends JDKKeyStore
    {

        public void engineLoad(InputStream inputstream, char ac[])
            throws IOException
        {
            table.clear();
            if(inputstream == null)
                return;
            DataInputStream datainputstream = new DataInputStream(inputstream);
            int i = datainputstream.readInt();
            if(i != 1 && i != 0)
                throw new IOException("Wrong version of key store.");
            byte abyte0[] = new byte[datainputstream.readInt()];
            if(abyte0.length != 20)
                throw new IOException("Key store corrupted.");
            datainputstream.readFully(abyte0);
            int j = datainputstream.readInt();
            if(j < 0 || j > 4096)
                throw new IOException("Key store corrupted.");
            Cipher cipher;
            if(i == 0)
                cipher = makePBECipher("OldPBEWithSHAAndTwofish-CBC", 2, ac, abyte0, j);
            else
                cipher = makePBECipher("PBEWithSHAAndTwofish-CBC", 2, ac, abyte0, j);
            CipherInputStream cipherinputstream = new CipherInputStream(datainputstream, cipher);
            DigestInputStream digestinputstream = new DigestInputStream(cipherinputstream, new SHA1Digest());
            loadStore(digestinputstream);
            Digest digest = digestinputstream.getDigest();
            int k = digest.getDigestSize();
            byte abyte1[] = new byte[k];
            byte abyte2[] = new byte[k];
            digest.doFinal(abyte1, 0);
            for(int l = 0; l != k; l++)
                abyte2[l] = (byte)cipherinputstream.read();

            if(!isSameAs(abyte1, abyte2))
            {
                table.clear();
                throw new IOException("KeyStore integrity check failed.");
            } else
            {
                return;
            }
        }

        public void engineStore(OutputStream outputstream, char ac[])
            throws IOException
        {
            DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
            byte abyte0[] = new byte[20];
            int i = 1024 + (random.nextInt() & 0x3ff);
            random.nextBytes(abyte0);
            dataoutputstream.writeInt(1);
            dataoutputstream.writeInt(abyte0.length);
            dataoutputstream.write(abyte0);
            dataoutputstream.writeInt(i);
            Cipher cipher = makePBECipher("PBEWithSHAAndTwofish-CBC", 1, ac, abyte0, i);
            CipherOutputStream cipheroutputstream = new CipherOutputStream(dataoutputstream, cipher);
            DigestOutputStream digestoutputstream = new DigestOutputStream(cipheroutputstream, new SHA1Digest());
            saveStore(digestoutputstream);
            Digest digest = digestoutputstream.getDigest();
            byte abyte1[] = new byte[digest.getDigestSize()];
            digest.doFinal(abyte1, 0);
            cipheroutputstream.write(abyte1);
            cipheroutputstream.close();
        }

        public BouncyCastleStore()
        {
        }
    }

    private class StoreEntry
    {

        int getType()
        {
            return type;
        }

        String getAlias()
        {
            return alias;
        }

        Object getObject()
        {
            return obj;
        }

        Object getObject(char ac[])
            throws NoSuchAlgorithmException, UnrecoverableKeyException
        {
            DataInputStream datainputstream;
            if((ac == null || ac.length == 0) && (obj instanceof Key))
                return obj;
            if(type != 4)
                break MISSING_BLOCK_LABEL_452;
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream((byte[])obj);
            datainputstream = new DataInputStream(bytearrayinputstream);
            CipherInputStream cipherinputstream;
            byte abyte0[] = new byte[datainputstream.readInt()];
            datainputstream.readFully(abyte0);
            int i = datainputstream.readInt();
            Cipher cipher = makePBECipher("PBEWithSHAAnd3-KeyTripleDES-CBC", 2, ac, abyte0, i);
            cipherinputstream = new CipherInputStream(datainputstream, cipher);
            return decodeKey(new DataInputStream(cipherinputstream));
            Exception exception1;
            exception1;
            Key key;
            ByteArrayInputStream bytearrayinputstream1 = new ByteArrayInputStream((byte[])obj);
            DataInputStream datainputstream1 = new DataInputStream(bytearrayinputstream1);
            byte abyte1[] = new byte[datainputstream1.readInt()];
            datainputstream1.readFully(abyte1);
            int j = datainputstream1.readInt();
            Cipher cipher1 = makePBECipher("BrokenPBEWithSHAAnd3-KeyTripleDES-CBC", 2, ac, abyte1, j);
            CipherInputStream cipherinputstream1 = new CipherInputStream(datainputstream1, cipher1);
            key = null;
            try
            {
                key = decodeKey(new DataInputStream(cipherinputstream1));
            }
            catch(Exception exception2)
            {
                ByteArrayInputStream bytearrayinputstream2 = new ByteArrayInputStream((byte[])obj);
                DataInputStream datainputstream2 = new DataInputStream(bytearrayinputstream2);
                abyte1 = new byte[datainputstream2.readInt()];
                datainputstream2.readFully(abyte1);
                j = datainputstream2.readInt();
                Cipher cipher2 = makePBECipher("OldPBEWithSHAAnd3-KeyTripleDES-CBC", 2, ac, abyte1, j);
                CipherInputStream cipherinputstream2 = new CipherInputStream(datainputstream2, cipher2);
                key = decodeKey(new DataInputStream(cipherinputstream2));
            }
            if(key == null)
                break MISSING_BLOCK_LABEL_430;
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);
            dataoutputstream.writeInt(abyte1.length);
            dataoutputstream.write(abyte1);
            dataoutputstream.writeInt(j);
            Cipher cipher3 = makePBECipher("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, ac, abyte1, j);
            CipherOutputStream cipheroutputstream = new CipherOutputStream(dataoutputstream, cipher3);
            dataoutputstream = new DataOutputStream(cipheroutputstream);
            encodeKey(key, dataoutputstream);
            dataoutputstream.close();
            obj = bytearrayoutputstream.toByteArray();
            return key;
            try
            {
                throw new UnrecoverableKeyException("no match");
            }
            catch(Exception exception)
            {
                throw new UnrecoverableKeyException("no match");
            }
            throw new RuntimeException("forget something!");
        }

        Certificate[] getCertificateChain()
        {
            return certChain;
        }

        Date getDate()
        {
            return date;
        }

        int type;
        String alias;
        Object obj;
        Certificate certChain[];
        Date date;

        StoreEntry(String s, Certificate certificate)
        {
            date = new Date();
            type = 1;
            alias = s;
            obj = certificate;
            certChain = null;
        }

        StoreEntry(String s, Key key, Certificate acertificate[])
        {
            date = new Date();
            type = 2;
            alias = s;
            obj = key;
            certChain = acertificate;
        }

        StoreEntry(String s, byte abyte0[], Certificate acertificate[])
        {
            date = new Date();
            type = 3;
            alias = s;
            obj = abyte0;
            certChain = acertificate;
        }

        StoreEntry(String s, Key key, char ac[], Certificate acertificate[])
            throws Exception
        {
            date = new Date();
            type = 4;
            alias = s;
            certChain = acertificate;
            byte abyte0[] = new byte[20];
            random.setSeed(System.currentTimeMillis());
            random.nextBytes(abyte0);
            int i = 1024 + (random.nextInt() & 0x3ff);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);
            dataoutputstream.writeInt(abyte0.length);
            dataoutputstream.write(abyte0);
            dataoutputstream.writeInt(i);
            Cipher cipher = makePBECipher("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, ac, abyte0, i);
            CipherOutputStream cipheroutputstream = new CipherOutputStream(dataoutputstream, cipher);
            dataoutputstream = new DataOutputStream(cipheroutputstream);
            encodeKey(key, dataoutputstream);
            dataoutputstream.close();
            obj = bytearrayoutputstream.toByteArray();
        }

        StoreEntry(String s, Date date1, int i, Object obj1)
        {
            date = new Date();
            alias = s;
            date = date1;
            type = i;
            obj = obj1;
        }

        StoreEntry(String s, Date date1, int i, Object obj1, Certificate acertificate[])
        {
            date = new Date();
            alias = s;
            date = date1;
            type = i;
            obj = obj1;
            certChain = acertificate;
        }
    }


    public JDKKeyStore()
    {
        table = new Hashtable();
        random = new SecureRandom();
    }

    private void encodeCertificate(Certificate certificate, DataOutputStream dataoutputstream)
        throws IOException
    {
        try
        {
            byte abyte0[] = certificate.getEncoded();
            dataoutputstream.writeUTF(certificate.getType());
            dataoutputstream.writeInt(abyte0.length);
            dataoutputstream.write(abyte0);
        }
        catch(CertificateEncodingException certificateencodingexception)
        {
            throw new IOException(certificateencodingexception.toString());
        }
    }

    private Certificate decodeCertificate(DataInputStream datainputstream)
        throws IOException
    {
        String s;
        byte abyte0[];
        s = datainputstream.readUTF();
        abyte0 = new byte[datainputstream.readInt()];
        datainputstream.readFully(abyte0);
        CertificateFactory certificatefactory;
        ByteArrayInputStream bytearrayinputstream;
        certificatefactory = CertificateFactory.getInstance(s, "BC");
        bytearrayinputstream = new ByteArrayInputStream(abyte0);
        return certificatefactory.generateCertificate(bytearrayinputstream);
        Object obj;
        obj;
        throw new IOException(((NoSuchProviderException) (obj)).toString());
        obj;
        throw new IOException(((CertificateException) (obj)).toString());
    }

    private void encodeKey(Key key, DataOutputStream dataoutputstream)
        throws IOException
    {
        byte abyte0[] = key.getEncoded();
        if(key instanceof PrivateKey)
            dataoutputstream.write(0);
        else
        if(key instanceof PublicKey)
            dataoutputstream.write(1);
        else
            dataoutputstream.write(2);
        dataoutputstream.writeUTF(key.getFormat());
        dataoutputstream.writeUTF(key.getAlgorithm());
        dataoutputstream.writeInt(abyte0.length);
        dataoutputstream.write(abyte0);
    }

    private Key decodeKey(DataInputStream datainputstream)
        throws IOException
    {
        int i;
        String s1;
        Object obj;
        i = datainputstream.read();
        String s = datainputstream.readUTF();
        s1 = datainputstream.readUTF();
        byte abyte0[] = new byte[datainputstream.readInt()];
        datainputstream.readFully(abyte0);
        if(s.equals("PKCS#8") || s.equals("PKCS8"))
            obj = new PKCS8EncodedKeySpec(abyte0);
        else
        if(s.equals("X.509") || s.equals("X509"))
            obj = new X509EncodedKeySpec(abyte0);
        else
        if(s.equals("RAW"))
            return new SecretKeySpec(abyte0, s1);
        else
            throw new IOException("Key format " + s + " not recognised!");
        i;
        JVM INSTR tableswitch 0 2: default 215
    //                   0 176
    //                   1 189
    //                   2 202;
           goto _L1 _L2 _L3 _L4
_L2:
        return KeyFactory.getInstance(s1, "BC").generatePrivate(((java.security.spec.KeySpec) (obj)));
_L3:
        return KeyFactory.getInstance(s1, "BC").generatePublic(((java.security.spec.KeySpec) (obj)));
_L4:
        return SecretKeyFactory.getInstance(s1, "BC").generateSecret(((java.security.spec.KeySpec) (obj)));
_L1:
        try
        {
            throw new IOException("Key type " + i + " not recognised!");
        }
        catch(Exception exception)
        {
            throw new IOException("Exception creating key: " + exception.toString());
        }
    }

    protected Cipher makePBECipher(String s, int i, char ac[], byte abyte0[], int j)
        throws IOException
    {
        Cipher cipher;
        PBEKeySpec pbekeyspec = new PBEKeySpec(ac);
        SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(s, "BC");
        PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte0, j);
        cipher = Cipher.getInstance(s, "BC");
        cipher.init(i, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
        return cipher;
        Exception exception;
        exception;
        throw new IOException("Error initialising store of key store: " + exception);
    }

    public void setRandom(SecureRandom securerandom)
    {
        random = securerandom;
    }

    public Enumeration engineAliases()
    {
        return table.keys();
    }

    public boolean engineContainsAlias(String s)
    {
        return table.get(s) != null;
    }

    public void engineDeleteEntry(String s)
        throws KeyStoreException
    {
        Object obj = table.get(s);
        if(obj == null)
        {
            throw new KeyStoreException("no such entry as " + s);
        } else
        {
            table.remove(s);
            return;
        }
    }

    public Certificate engineGetCertificate(String s)
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        if(storeentry != null)
        {
            if(storeentry.getType() == 1)
                return (Certificate)storeentry.getObject();
            Certificate acertificate[] = storeentry.getCertificateChain();
            if(acertificate != null)
                return acertificate[0];
        }
        return null;
    }

    public String engineGetCertificateAlias(Certificate certificate)
    {
        for(Enumeration enumeration = table.elements(); enumeration.hasMoreElements();)
        {
            StoreEntry storeentry = (StoreEntry)enumeration.nextElement();
            if(storeentry.getObject() instanceof Certificate)
            {
                Certificate certificate1 = (Certificate)storeentry.getObject();
                if(certificate1.equals(certificate))
                    return storeentry.getAlias();
            } else
            {
                Certificate acertificate[] = storeentry.getCertificateChain();
                if(acertificate != null && acertificate[0].equals(certificate))
                    return storeentry.getAlias();
            }
        }

        return null;
    }

    public Certificate[] engineGetCertificateChain(String s)
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        if(storeentry != null)
            return storeentry.getCertificateChain();
        else
            return null;
    }

    public Date engineGetCreationDate(String s)
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        if(storeentry != null)
            return storeentry.getDate();
        else
            return null;
    }

    public Key engineGetKey(String s, char ac[])
        throws NoSuchAlgorithmException, UnrecoverableKeyException
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        if(storeentry == null || storeentry.getType() == 1)
            return null;
        else
            return (Key)storeentry.getObject(ac);
    }

    public boolean engineIsCertificateEntry(String s)
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        return storeentry != null && storeentry.getType() == 1;
    }

    public boolean engineIsKeyEntry(String s)
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        return storeentry != null && storeentry.getType() != 1;
    }

    public void engineSetCertificateEntry(String s, Certificate certificate)
        throws KeyStoreException
    {
        StoreEntry storeentry = (StoreEntry)table.get(s);
        if(storeentry != null && storeentry.getType() != 1)
        {
            throw new KeyStoreException("key store already has a key entry with alias " + s);
        } else
        {
            table.put(s, new StoreEntry(s, certificate));
            return;
        }
    }

    public void engineSetKeyEntry(String s, byte abyte0[], Certificate acertificate[])
        throws KeyStoreException
    {
        table.put(s, new StoreEntry(s, abyte0, acertificate));
    }

    public void engineSetKeyEntry(String s, Key key, char ac[], Certificate acertificate[])
        throws KeyStoreException
    {
        if((key instanceof PrivateKey) && acertificate == null)
            throw new KeyStoreException("no certificate chain for private key");
        try
        {
            table.put(s, new StoreEntry(s, key, ac, acertificate));
        }
        catch(Exception exception)
        {
            throw new KeyStoreException(exception.toString());
        }
    }

    public int engineSize()
    {
        return table.size();
    }

    protected boolean isSameAs(byte abyte0[], byte abyte1[])
    {
        if(abyte0.length != abyte1.length)
            return false;
        for(int i = 0; i != abyte0.length; i++)
            if(abyte0[i] != abyte1[i])
                return false;

        return true;
    }

    protected void loadStore(InputStream inputstream)
        throws IOException
    {
        DataInputStream datainputstream = new DataInputStream(inputstream);
        for(int i = datainputstream.read(); i > 0; i = datainputstream.read())
        {
            String s = datainputstream.readUTF();
            Date date = new Date(datainputstream.readLong());
            int j = datainputstream.readInt();
            Certificate acertificate[] = null;
            if(j != 0)
            {
                acertificate = new Certificate[j];
                for(int k = 0; k != j; k++)
                    acertificate[k] = decodeCertificate(datainputstream);

            }
            switch(i)
            {
            case 1: // '\001'
                Certificate certificate = decodeCertificate(datainputstream);
                table.put(s, new StoreEntry(s, date, 1, certificate));
                break;

            case 2: // '\002'
                Key key = decodeKey(datainputstream);
                table.put(s, new StoreEntry(s, date, 2, key, acertificate));
                break;

            case 3: // '\003'
            case 4: // '\004'
                byte abyte0[] = new byte[datainputstream.readInt()];
                datainputstream.readFully(abyte0);
                table.put(s, new StoreEntry(s, date, i, abyte0, acertificate));
                break;

            default:
                throw new RuntimeException("Unknown object type in store.");
            }
        }

    }

    protected void saveStore(OutputStream outputstream)
        throws IOException
    {
        Enumeration enumeration = table.elements();
        DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            StoreEntry storeentry = (StoreEntry)enumeration.nextElement();
            dataoutputstream.write(storeentry.getType());
            dataoutputstream.writeUTF(storeentry.getAlias());
            dataoutputstream.writeLong(storeentry.getDate().getTime());
            Certificate acertificate[] = storeentry.getCertificateChain();
            if(acertificate == null)
            {
                dataoutputstream.writeInt(0);
            } else
            {
                dataoutputstream.writeInt(acertificate.length);
                for(int i = 0; i != acertificate.length; i++)
                    encodeCertificate(acertificate[i], dataoutputstream);

            }
            switch(storeentry.getType())
            {
            case 1: // '\001'
                encodeCertificate((Certificate)storeentry.getObject(), dataoutputstream);
                break;

            case 2: // '\002'
                encodeKey((Key)storeentry.getObject(), dataoutputstream);
                break;

            case 3: // '\003'
            case 4: // '\004'
                byte abyte0[] = (byte[])storeentry.getObject();
                dataoutputstream.writeInt(abyte0.length);
                dataoutputstream.write(abyte0);
                break;

            default:
                throw new RuntimeException("Unknown object type in store.");
            }
        } while(true);
        dataoutputstream.write(0);
    }

    public void engineLoad(InputStream inputstream, char ac[])
        throws IOException
    {
        table.clear();
        if(inputstream == null)
            return;
        DataInputStream datainputstream = new DataInputStream(inputstream);
        int i = datainputstream.readInt();
        if(i != 1 && i != 0)
            throw new IOException("Wrong version of key store.");
        byte abyte0[] = new byte[datainputstream.readInt()];
        datainputstream.readFully(abyte0);
        int j = datainputstream.readInt();
        HMac hmac = new HMac(new SHA1Digest());
        MacInputStream macinputstream = new MacInputStream(datainputstream, hmac);
        PKCS12ParametersGenerator pkcs12parametersgenerator = new PKCS12ParametersGenerator(new SHA1Digest());
        byte abyte1[] = PBEParametersGenerator.PKCS12PasswordToBytes(ac);
        pkcs12parametersgenerator.init(abyte1, abyte0, j);
        hmac.init(pkcs12parametersgenerator.generateDerivedMacParameters(hmac.getMacSize()));
        for(int k = 0; k != abyte1.length; k++)
            abyte1[k] = 0;

        loadStore(macinputstream);
        byte abyte2[] = new byte[hmac.getMacSize()];
        byte abyte3[] = new byte[hmac.getMacSize()];
        hmac.doFinal(abyte2, 0);
        for(int l = 0; l != abyte3.length; l++)
            abyte3[l] = (byte)datainputstream.read();

        if(ac != null && ac.length != 0 && !isSameAs(abyte2, abyte3))
        {
            table.clear();
            throw new IOException("KeyStore integrity check failed.");
        } else
        {
            return;
        }
    }

    public void engineStore(OutputStream outputstream, char ac[])
        throws IOException
    {
        DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
        byte abyte0[] = new byte[20];
        int i = 1024 + (random.nextInt() & 0x3ff);
        random.nextBytes(abyte0);
        dataoutputstream.writeInt(1);
        dataoutputstream.writeInt(abyte0.length);
        dataoutputstream.write(abyte0);
        dataoutputstream.writeInt(i);
        HMac hmac = new HMac(new SHA1Digest());
        MacOutputStream macoutputstream = new MacOutputStream(dataoutputstream, hmac);
        PKCS12ParametersGenerator pkcs12parametersgenerator = new PKCS12ParametersGenerator(new SHA1Digest());
        byte abyte1[] = PBEParametersGenerator.PKCS12PasswordToBytes(ac);
        pkcs12parametersgenerator.init(abyte1, abyte0, i);
        hmac.init(pkcs12parametersgenerator.generateDerivedMacParameters(hmac.getMacSize()));
        for(int j = 0; j != abyte1.length; j++)
            abyte1[j] = 0;

        saveStore(macoutputstream);
        byte abyte2[] = new byte[hmac.getMacSize()];
        hmac.doFinal(abyte2, 0);
        dataoutputstream.write(abyte2);
        dataoutputstream.close();
    }

    private static final int STORE_VERSION = 1;
    private static final int STORE_SALT_SIZE = 20;
    private static final String STORE_CIPHER = "PBEWithSHAAndTwofish-CBC";
    private static final int KEY_SALT_SIZE = 20;
    private static final int MIN_ITERATIONS = 1024;
    private static final String KEY_CIPHER = "PBEWithSHAAnd3-KeyTripleDES-CBC";
    static final int NULL = 0;
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int SECRET = 3;
    static final int SEALED = 4;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    protected Hashtable table;
    protected SecureRandom random;


}
