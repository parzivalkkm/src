// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;

public class JDKDSAPublicKey
    implements DSAPublicKey
{

    JDKDSAPublicKey(DSAPublicKeySpec dsapublickeyspec)
    {
        y = dsapublickeyspec.getY();
        dsaSpec = new DSAParameterSpec(dsapublickeyspec.getP(), dsapublickeyspec.getQ(), dsapublickeyspec.getG());
    }

    JDKDSAPublicKey(DSAPublicKey dsapublickey)
    {
        y = dsapublickey.getY();
        dsaSpec = dsapublickey.getParams();
    }

    JDKDSAPublicKey(DSAPublicKeyParameters dsapublickeyparameters)
    {
        y = dsapublickeyparameters.getY();
        dsaSpec = new DSAParameterSpec(dsapublickeyparameters.getParameters().getP(), dsapublickeyparameters.getParameters().getQ(), dsapublickeyparameters.getParameters().getG());
    }

    JDKDSAPublicKey(BigInteger biginteger, DSAParameterSpec dsaparameterspec)
    {
        y = biginteger;
        dsaSpec = dsaparameterspec;
    }

    JDKDSAPublicKey(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        DERInteger derinteger;
        try
        {
            derinteger = (DERInteger)subjectpublickeyinfo.getPublicKey();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
        y = derinteger.getValue();
        if(isNotNull(subjectpublickeyinfo.getAlgorithmId().getParameters()))
        {
            DSAParameter dsaparameter = new DSAParameter((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
            dsaSpec = new DSAParameterSpec(dsaparameter.getP(), dsaparameter.getQ(), dsaparameter.getG());
        }
    }

    private boolean isNotNull(DEREncodable derencodable)
    {
        return derencodable != null && !DERNull.INSTANCE.equals(derencodable);
    }

    public String getAlgorithm()
    {
        return "DSA";
    }

    public String getFormat()
    {
        return "X.509";
    }

    public byte[] getEncoded()
    {
        if(dsaSpec == null)
            return (new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_dsa), new DERInteger(y))).getDEREncoded();
        else
            return (new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_dsa, (new DSAParameter(dsaSpec.getP(), dsaSpec.getQ(), dsaSpec.getG())).getDERObject()), new DERInteger(y))).getDEREncoded();
    }

    public DSAParams getParams()
    {
        return dsaSpec;
    }

    public BigInteger getY()
    {
        return y;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("DSA Public Key").append(s);
        stringbuffer.append("            y: ").append(getY().toString(16)).append(s);
        return stringbuffer.toString();
    }

    public int hashCode()
    {
        return getY().hashCode() ^ getParams().getG().hashCode() ^ getParams().getP().hashCode() ^ getParams().getQ().hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DSAPublicKey))
        {
            return false;
        } else
        {
            DSAPublicKey dsapublickey = (DSAPublicKey)obj;
            return getY().equals(dsapublickey.getY()) && getParams().getG().equals(dsapublickey.getParams().getG()) && getParams().getP().equals(dsapublickey.getParams().getP()) && getParams().getQ().equals(dsapublickey.getParams().getQ());
        }
    }

    private void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        y = (BigInteger)objectinputstream.readObject();
        dsaSpec = new DSAParameterSpec((BigInteger)objectinputstream.readObject(), (BigInteger)objectinputstream.readObject(), (BigInteger)objectinputstream.readObject());
    }

    private void writeObject(ObjectOutputStream objectoutputstream)
        throws IOException
    {
        objectoutputstream.writeObject(y);
        objectoutputstream.writeObject(dsaSpec.getP());
        objectoutputstream.writeObject(dsaSpec.getQ());
        objectoutputstream.writeObject(dsaSpec.getG());
    }

    private static final long serialVersionUID = 0x1851f637e242c807L;
    private BigInteger y;
    private DSAParams dsaSpec;
}
