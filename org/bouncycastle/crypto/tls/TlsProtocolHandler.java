// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.*;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.prng.ThreadedSeedGenerator;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            ByteQueue, RecordStream, CombinedHash, TlsInputStream, 
//            TlsOuputStream, TlsUtils, Certificate, CertificateVerifyer, 
//            TlsCipherSuiteManager, TlsCipherSuite

public class TlsProtocolHandler
{

    public TlsProtocolHandler(InputStream inputstream, OutputStream outputstream)
    {
        applicationDataQueue = new ByteQueue();
        changeCipherSpecQueue = new ByteQueue();
        alertQueue = new ByteQueue();
        handshakeQueue = new ByteQueue();
        serverRsaKey = null;
        tlsInputStream = null;
        tlsOutputStream = null;
        closed = false;
        failedWithError = false;
        appDataReady = false;
        choosenCipherSuite = null;
        verifyer = null;
        ThreadedSeedGenerator threadedseedgenerator = new ThreadedSeedGenerator();
        random = new SecureRandom();
        random.setSeed(threadedseedgenerator.generateSeed(20, true));
        rs = new RecordStream(this, inputstream, outputstream);
    }

    public TlsProtocolHandler(InputStream inputstream, OutputStream outputstream, SecureRandom securerandom)
    {
        applicationDataQueue = new ByteQueue();
        changeCipherSpecQueue = new ByteQueue();
        alertQueue = new ByteQueue();
        handshakeQueue = new ByteQueue();
        serverRsaKey = null;
        tlsInputStream = null;
        tlsOutputStream = null;
        closed = false;
        failedWithError = false;
        appDataReady = false;
        choosenCipherSuite = null;
        verifyer = null;
        random = securerandom;
        rs = new RecordStream(this, inputstream, outputstream);
    }

    protected void processData(short word0, byte abyte0[], int i, int j)
        throws IOException
    {
        switch(word0)
        {
        default:
            break;

        case 20: // '\024'
            changeCipherSpecQueue.addData(abyte0, i, j);
            processChangeCipherSpec();
            break;

        case 21: // '\025'
            alertQueue.addData(abyte0, i, j);
            processAlert();
            break;

        case 22: // '\026'
            handshakeQueue.addData(abyte0, i, j);
            processHandshake();
            break;

        case 23: // '\027'
            if(!appDataReady)
                failWithError((short)2, (short)10);
            applicationDataQueue.addData(abyte0, i, j);
            processApplicationData();
            break;
        }
    }

    private void processHandshake()
        throws IOException
    {
        boolean flag;
        do
        {
            flag = false;
            if(handshakeQueue.size() >= 4)
            {
                byte abyte0[] = new byte[4];
                handshakeQueue.read(abyte0, 0, 4, 0);
                ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
                short word0 = TlsUtils.readUint8(bytearrayinputstream);
                int i = TlsUtils.readUint24(bytearrayinputstream);
                if(handshakeQueue.size() >= i + 4)
                {
                    byte abyte1[] = new byte[i];
                    handshakeQueue.read(abyte1, 0, i, 4);
                    handshakeQueue.removeData(i + 4);
                    if(word0 != 20)
                    {
                        rs.hash1.update(abyte0, 0, 4);
                        rs.hash2.update(abyte0, 0, 4);
                        rs.hash1.update(abyte1, 0, i);
                        rs.hash2.update(abyte1, 0, i);
                    }
                    ByteArrayInputStream bytearrayinputstream1 = new ByteArrayInputStream(abyte1);
                    switch(word0)
                    {
                    case 11: // '\013'
                        switch(connection_state)
                        {
                        case 2: // '\002'
                            Certificate certificate = Certificate.parse(bytearrayinputstream1);
                            assertEmpty(bytearrayinputstream1);
                            if(!verifyer.isValid(certificate.getCerts()))
                                failWithError((short)2, (short)90);
                            RSAPublicKeyStructure rsapublickeystructure = null;
                            try
                            {
                                rsapublickeystructure = RSAPublicKeyStructure.getInstance(certificate.certs[0].getTBSCertificate().getSubjectPublicKeyInfo().getPublicKey());
                            }
                            catch(Exception exception)
                            {
                                failWithError((short)2, (short)43);
                            }
                            serverRsaKey = new RSAKeyParameters(false, rsapublickeystructure.getModulus(), rsapublickeystructure.getPublicExponent());
                            connection_state = 3;
                            flag = true;
                            break;

                        default:
                            failWithError((short)2, (short)10);
                            break;
                        }
                        break;

                    case 20: // '\024'
                        switch(connection_state)
                        {
                        case 9: // '\t'
                            byte abyte2[] = new byte[12];
                            TlsUtils.readFully(abyte2, bytearrayinputstream1);
                            assertEmpty(bytearrayinputstream1);
                            byte abyte3[] = new byte[12];
                            byte abyte7[] = new byte[36];
                            rs.hash2.doFinal(abyte7, 0);
                            TlsUtils.PRF(ms, TlsUtils.toByteArray("server finished"), abyte7, abyte3);
                            for(int i1 = 0; i1 < abyte2.length; i1++)
                                if(abyte2[i1] != abyte3[i1])
                                    failWithError((short)2, (short)40);

                            connection_state = 10;
                            appDataReady = true;
                            flag = true;
                            break;

                        default:
                            failWithError((short)2, (short)10);
                            break;
                        }
                        break;

                    case 2: // '\002'
                        switch(connection_state)
                        {
                        case 1: // '\001'
                            TlsUtils.checkVersion(bytearrayinputstream1, this);
                            serverRandom = new byte[32];
                            TlsUtils.readFully(serverRandom, bytearrayinputstream1);
                            short word1 = TlsUtils.readUint8(bytearrayinputstream1);
                            byte abyte4[] = new byte[word1];
                            TlsUtils.readFully(abyte4, bytearrayinputstream1);
                            choosenCipherSuite = TlsCipherSuiteManager.getCipherSuite(TlsUtils.readUint16(bytearrayinputstream1), this);
                            short word3 = TlsUtils.readUint8(bytearrayinputstream1);
                            if(word3 != 0)
                                failWithError((short)2, (short)47);
                            assertEmpty(bytearrayinputstream1);
                            connection_state = 2;
                            flag = true;
                            break;

                        default:
                            failWithError((short)2, (short)10);
                            break;
                        }
                        break;

                    case 14: // '\016'
                        switch(connection_state)
                        {
                        case 3: // '\003'
                            if(choosenCipherSuite.getKeyExchangeAlgorithm() != 1)
                                failWithError((short)2, (short)10);
                            // fall through

                        case 4: // '\004'
                            assertEmpty(bytearrayinputstream1);
                            connection_state = 5;
                            short word2 = choosenCipherSuite.getKeyExchangeAlgorithm();
                            switch(word2)
                            {
                            case 1: // '\001'
                                pms = new byte[48];
                                pms[0] = 3;
                                pms[1] = 1;
                                for(int k = 2; k < 48; k++)
                                    pms[k] = (byte)random.nextInt();

                                RSABlindedEngine rsablindedengine = new RSABlindedEngine();
                                PKCS1Encoding pkcs1encoding = new PKCS1Encoding(rsablindedengine);
                                pkcs1encoding.init(true, new ParametersWithRandom(serverRsaKey, random));
                                byte abyte9[] = null;
                                try
                                {
                                    abyte9 = pkcs1encoding.processBlock(pms, 0, pms.length);
                                }
                                catch(InvalidCipherTextException invalidciphertextexception)
                                {
                                    failWithError((short)2, (short)80);
                                }
                                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                                TlsUtils.writeUint8((short)16, bytearrayoutputstream);
                                TlsUtils.writeUint24(abyte9.length + 2, bytearrayoutputstream);
                                TlsUtils.writeUint16(abyte9.length, bytearrayoutputstream);
                                bytearrayoutputstream.write(abyte9);
                                byte abyte13[] = bytearrayoutputstream.toByteArray();
                                rs.writeMessage((short)22, abyte13, 0, abyte13.length);
                                break;

                            case 5: // '\005'
                                byte abyte15[] = Yc.toByteArray();
                                ByteArrayOutputStream bytearrayoutputstream2 = new ByteArrayOutputStream();
                                TlsUtils.writeUint8((short)16, bytearrayoutputstream2);
                                TlsUtils.writeUint24(abyte15.length + 2, bytearrayoutputstream2);
                                TlsUtils.writeUint16(abyte15.length, bytearrayoutputstream2);
                                bytearrayoutputstream2.write(abyte15);
                                byte abyte18[] = bytearrayoutputstream2.toByteArray();
                                rs.writeMessage((short)22, abyte18, 0, abyte18.length);
                                break;

                            default:
                                failWithError((short)2, (short)10);
                                break;
                            }
                            connection_state = 6;
                            byte abyte5[] = new byte[1];
                            abyte5[0] = 1;
                            rs.writeMessage((short)20, abyte5, 0, abyte5.length);
                            connection_state = 7;
                            ms = new byte[48];
                            byte abyte8[] = new byte[clientRandom.length + serverRandom.length];
                            System.arraycopy(clientRandom, 0, abyte8, 0, clientRandom.length);
                            System.arraycopy(serverRandom, 0, abyte8, clientRandom.length, serverRandom.length);
                            TlsUtils.PRF(pms, TlsUtils.toByteArray("master secret"), abyte8, ms);
                            rs.writeSuite = choosenCipherSuite;
                            rs.writeSuite.init(ms, clientRandom, serverRandom);
                            byte abyte10[] = new byte[12];
                            byte abyte12[] = new byte[36];
                            rs.hash1.doFinal(abyte12, 0);
                            TlsUtils.PRF(ms, TlsUtils.toByteArray("client finished"), abyte12, abyte10);
                            ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
                            TlsUtils.writeUint8((short)20, bytearrayoutputstream1);
                            TlsUtils.writeUint24(12, bytearrayoutputstream1);
                            bytearrayoutputstream1.write(abyte10);
                            byte abyte16[] = bytearrayoutputstream1.toByteArray();
                            rs.writeMessage((short)22, abyte16, 0, abyte16.length);
                            connection_state = 8;
                            flag = true;
                            break;

                        default:
                            failWithError((short)2, (short)40);
                            break;
                        }
                        break;

                    case 12: // '\f'
                        switch(connection_state)
                        {
                        case 3: // '\003'
                            if(choosenCipherSuite.getKeyExchangeAlgorithm() != 5)
                                failWithError((short)2, (short)10);
                            int j = TlsUtils.readUint16(bytearrayinputstream1);
                            byte abyte6[] = new byte[j];
                            TlsUtils.readFully(abyte6, bytearrayinputstream1);
                            int l = TlsUtils.readUint16(bytearrayinputstream1);
                            byte abyte11[] = new byte[l];
                            TlsUtils.readFully(abyte11, bytearrayinputstream1);
                            int j1 = TlsUtils.readUint16(bytearrayinputstream1);
                            byte abyte14[] = new byte[j1];
                            TlsUtils.readFully(abyte14, bytearrayinputstream1);
                            int k1 = TlsUtils.readUint16(bytearrayinputstream1);
                            byte abyte17[] = new byte[k1];
                            TlsUtils.readFully(abyte17, bytearrayinputstream1);
                            assertEmpty(bytearrayinputstream1);
                            CombinedHash combinedhash = new CombinedHash();
                            ByteArrayOutputStream bytearrayoutputstream3 = new ByteArrayOutputStream();
                            TlsUtils.writeUint16(j, bytearrayoutputstream3);
                            bytearrayoutputstream3.write(abyte6);
                            TlsUtils.writeUint16(l, bytearrayoutputstream3);
                            bytearrayoutputstream3.write(abyte11);
                            TlsUtils.writeUint16(j1, bytearrayoutputstream3);
                            bytearrayoutputstream3.write(abyte14);
                            byte abyte19[] = bytearrayoutputstream3.toByteArray();
                            combinedhash.update(clientRandom, 0, clientRandom.length);
                            combinedhash.update(serverRandom, 0, serverRandom.length);
                            combinedhash.update(abyte19, 0, abyte19.length);
                            byte abyte20[] = new byte[combinedhash.getDigestSize()];
                            combinedhash.doFinal(abyte20, 0);
                            RSABlindedEngine rsablindedengine1 = new RSABlindedEngine();
                            PKCS1Encoding pkcs1encoding1 = new PKCS1Encoding(rsablindedengine1);
                            pkcs1encoding1.init(false, serverRsaKey);
                            byte abyte21[] = null;
                            try
                            {
                                abyte21 = pkcs1encoding1.processBlock(abyte17, 0, abyte17.length);
                            }
                            catch(InvalidCipherTextException invalidciphertextexception1)
                            {
                                failWithError((short)2, (short)42);
                            }
                            if(abyte21.length != abyte20.length)
                                failWithError((short)2, (short)42);
                            for(int l1 = 0; l1 < abyte21.length; l1++)
                                if(abyte21[l1] != abyte20[l1])
                                    failWithError((short)2, (short)42);

                            BigInteger biginteger = new BigInteger(1, abyte6);
                            BigInteger biginteger1 = new BigInteger(1, abyte11);
                            BigInteger biginteger2 = new BigInteger(1, abyte14);
                            BigInteger biginteger3 = new BigInteger(biginteger.bitLength() - 1, random);
                            Yc = biginteger1.modPow(biginteger3, biginteger);
                            pms = biginteger2.modPow(biginteger3, biginteger).toByteArray();
                            if(pms[0] == 0)
                            {
                                byte abyte22[] = new byte[pms.length - 1];
                                System.arraycopy(pms, 1, abyte22, 0, abyte22.length);
                                pms = abyte22;
                            }
                            connection_state = 4;
                            flag = true;
                            break;

                        default:
                            failWithError((short)2, (short)10);
                            break;
                        }
                        break;

                    case 0: // '\0'
                    case 1: // '\001'
                    case 3: // '\003'
                    case 4: // '\004'
                    case 5: // '\005'
                    case 6: // '\006'
                    case 7: // '\007'
                    case 8: // '\b'
                    case 9: // '\t'
                    case 10: // '\n'
                    case 13: // '\r'
                    case 15: // '\017'
                    case 16: // '\020'
                    case 17: // '\021'
                    case 18: // '\022'
                    case 19: // '\023'
                    default:
                        failWithError((short)2, (short)10);
                        break;
                    }
                }
            }
        } while(flag);
    }

    private void processApplicationData()
    {
    }

    private void processAlert()
        throws IOException
    {
        do
        {
            if(alertQueue.size() < 2)
                break;
            byte abyte0[] = new byte[2];
            alertQueue.read(abyte0, 0, 2, 0);
            alertQueue.removeData(2);
            short word0 = abyte0[0];
            short word1 = abyte0[1];
            if(word0 == 2)
            {
                failedWithError = true;
                closed = true;
                try
                {
                    rs.close();
                }
                catch(Exception exception) { }
                throw new IOException("Internal TLS error, this could be an attack");
            }
            if(word1 == 0)
                failWithError((short)1, (short)0);
        } while(true);
    }

    private void processChangeCipherSpec()
        throws IOException
    {
        while(changeCipherSpecQueue.size() > 0) 
        {
            byte abyte0[] = new byte[1];
            changeCipherSpecQueue.read(abyte0, 0, 1, 0);
            changeCipherSpecQueue.removeData(1);
            if(abyte0[0] != 1)
                failWithError((short)2, (short)10);
            else
            if(connection_state == 8)
            {
                rs.readSuite = rs.writeSuite;
                connection_state = 9;
            } else
            {
                failWithError((short)2, (short)40);
            }
        }
    }

    public void connect(CertificateVerifyer certificateverifyer)
        throws IOException
    {
        verifyer = certificateverifyer;
        clientRandom = new byte[32];
        int i = (int)(System.currentTimeMillis() / 1000L);
        clientRandom[0] = (byte)(i >> 24);
        clientRandom[1] = (byte)(i >> 16);
        clientRandom[2] = (byte)(i >> 8);
        clientRandom[3] = (byte)i;
        for(int j = 4; j < clientRandom.length; j++)
            clientRandom[j] = (byte)random.nextInt();

        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        TlsUtils.writeVersion(bytearrayoutputstream);
        bytearrayoutputstream.write(clientRandom);
        TlsUtils.writeUint8((short)0, bytearrayoutputstream);
        TlsCipherSuiteManager.writeCipherSuites(bytearrayoutputstream);
        byte abyte0[] = {
            0
        };
        TlsUtils.writeUint8((short)abyte0.length, bytearrayoutputstream);
        bytearrayoutputstream.write(abyte0);
        ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
        TlsUtils.writeUint8((short)1, bytearrayoutputstream1);
        TlsUtils.writeUint24(bytearrayoutputstream.size(), bytearrayoutputstream1);
        bytearrayoutputstream1.write(bytearrayoutputstream.toByteArray());
        byte abyte1[] = bytearrayoutputstream1.toByteArray();
        rs.writeMessage((short)22, abyte1, 0, abyte1.length);
        for(connection_state = 1; connection_state != 10;)
            rs.readData();

        tlsInputStream = new TlsInputStream(this);
        tlsOutputStream = new TlsOuputStream(this);
    }

    protected int readApplicationData(byte abyte0[], int i, int j)
        throws IOException
    {
        do
        {
            if(applicationDataQueue.size() != 0)
                break;
            if(failedWithError)
                throw new IOException("Internal TLS error, this could be an attack");
            if(closed)
                return -1;
            try
            {
                rs.readData();
            }
            catch(IOException ioexception)
            {
                if(!closed)
                    failWithError((short)2, (short)80);
                throw ioexception;
            }
            catch(RuntimeException runtimeexception)
            {
                if(!closed)
                    failWithError((short)2, (short)80);
                throw runtimeexception;
            }
        } while(true);
        j = Math.min(j, applicationDataQueue.size());
        applicationDataQueue.read(abyte0, i, j, 0);
        applicationDataQueue.removeData(j);
        return j;
    }

    protected void writeData(byte abyte0[], int i, int j)
        throws IOException
    {
        if(failedWithError)
            throw new IOException("Internal TLS error, this could be an attack");
        if(closed)
            throw new IOException("Sorry, connection has been closed, you cannot write more data");
        rs.writeMessage((short)23, emptybuf, 0, 0);
        do
        {
            int k = Math.min(j, 16384);
            try
            {
                rs.writeMessage((short)23, abyte0, i, k);
            }
            catch(IOException ioexception)
            {
                if(!closed)
                    failWithError((short)2, (short)80);
                throw ioexception;
            }
            catch(RuntimeException runtimeexception)
            {
                if(!closed)
                    failWithError((short)2, (short)80);
                throw runtimeexception;
            }
            i += k;
            j -= k;
        } while(j > 0);
    }

    /**
     * @deprecated Method getTlsOuputStream is deprecated
     */

    public TlsOuputStream getTlsOuputStream()
    {
        return tlsOutputStream;
    }

    public OutputStream getOutputStream()
    {
        return tlsOutputStream;
    }

    /**
     * @deprecated Method getTlsInputStream is deprecated
     */

    public TlsInputStream getTlsInputStream()
    {
        return tlsInputStream;
    }

    public InputStream getInputStream()
    {
        return tlsInputStream;
    }

    protected void failWithError(short word0, short word1)
        throws IOException
    {
        if(!closed)
        {
            byte abyte0[] = new byte[2];
            abyte0[0] = (byte)word0;
            abyte0[1] = (byte)word1;
            closed = true;
            if(word0 == 2)
                failedWithError = true;
            rs.writeMessage((short)21, abyte0, 0, 2);
            rs.close();
            if(word0 == 2)
                throw new IOException("Internal TLS error, this could be an attack");
            else
                return;
        } else
        {
            throw new IOException("Internal TLS error, this could be an attack");
        }
    }

    public void close()
        throws IOException
    {
        if(!closed)
            failWithError((short)1, (short)0);
    }

    protected void assertEmpty(ByteArrayInputStream bytearrayinputstream)
        throws IOException
    {
        if(bytearrayinputstream.available() > 0)
            failWithError((short)2, (short)50);
    }

    protected void flush()
        throws IOException
    {
        rs.flush();
    }

    private static final short RL_CHANGE_CIPHER_SPEC = 20;
    private static final short RL_ALERT = 21;
    private static final short RL_HANDSHAKE = 22;
    private static final short RL_APPLICATION_DATA = 23;
    private static final short HP_HELLO_REQUEST = 0;
    private static final short HP_CLIENT_HELLO = 1;
    private static final short HP_SERVER_HELLO = 2;
    private static final short HP_CERTIFICATE = 11;
    private static final short HP_SERVER_KEY_EXCHANGE = 12;
    private static final short HP_CERTIFICATE_REQUEST = 13;
    private static final short HP_SERVER_HELLO_DONE = 14;
    private static final short HP_CERTIFICATE_VERIFY = 15;
    private static final short HP_CLIENT_KEY_EXCHANGE = 16;
    private static final short HP_FINISHED = 20;
    private static final short CS_CLIENT_HELLO_SEND = 1;
    private static final short CS_SERVER_HELLO_RECEIVED = 2;
    private static final short CS_SERVER_CERTIFICATE_RECEIVED = 3;
    private static final short CS_SERVER_KEY_EXCHANGE_RECEIVED = 4;
    private static final short CS_SERVER_HELLO_DONE_RECEIVED = 5;
    private static final short CS_CLIENT_KEY_EXCHANGE_SEND = 6;
    private static final short CS_CLIENT_CHANGE_CIPHER_SPEC_SEND = 7;
    private static final short CS_CLIENT_FINISHED_SEND = 8;
    private static final short CS_SERVER_CHANGE_CIPHER_SPEC_RECEIVED = 9;
    private static final short CS_DONE = 10;
    protected static final short AP_close_notify = 0;
    protected static final short AP_unexpected_message = 10;
    protected static final short AP_bad_record_mac = 20;
    protected static final short AP_decryption_failed = 21;
    protected static final short AP_record_overflow = 22;
    protected static final short AP_decompression_failure = 30;
    protected static final short AP_handshake_failure = 40;
    protected static final short AP_bad_certificate = 42;
    protected static final short AP_unsupported_certificate = 43;
    protected static final short AP_certificate_revoked = 44;
    protected static final short AP_certificate_expired = 45;
    protected static final short AP_certificate_unknown = 46;
    protected static final short AP_illegal_parameter = 47;
    protected static final short AP_unknown_ca = 48;
    protected static final short AP_access_denied = 49;
    protected static final short AP_decode_error = 50;
    protected static final short AP_decrypt_error = 51;
    protected static final short AP_export_restriction = 60;
    protected static final short AP_protocol_version = 70;
    protected static final short AP_insufficient_security = 71;
    protected static final short AP_internal_error = 80;
    protected static final short AP_user_canceled = 90;
    protected static final short AP_no_renegotiation = 100;
    protected static final short AL_warning = 1;
    protected static final short AL_fatal = 2;
    private static final byte emptybuf[] = new byte[0];
    private static final String TLS_ERROR_MESSAGE = "Internal TLS error, this could be an attack";
    private ByteQueue applicationDataQueue;
    private ByteQueue changeCipherSpecQueue;
    private ByteQueue alertQueue;
    private ByteQueue handshakeQueue;
    private RecordStream rs;
    private SecureRandom random;
    private RSAKeyParameters serverRsaKey;
    private TlsInputStream tlsInputStream;
    private TlsOuputStream tlsOutputStream;
    private boolean closed;
    private boolean failedWithError;
    private boolean appDataReady;
    private byte clientRandom[];
    private byte serverRandom[];
    private byte ms[];
    private TlsCipherSuite choosenCipherSuite;
    private BigInteger Yc;
    private byte pms[];
    private CertificateVerifyer verifyer;
    private short connection_state;

}
