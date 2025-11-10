// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERInteger;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;

public class JCEDHPublicKey
    implements DHPublicKey
{

    JCEDHPublicKey(DHPublicKeySpec dhpublickeyspec)
    {
        y = dhpublickeyspec.getY();
        dhSpec = new DHParameterSpec(dhpublickeyspec.getP(), dhpublickeyspec.getG());
    }

    JCEDHPublicKey(DHPublicKey dhpublickey)
    {
        y = dhpublickey.getY();
        dhSpec = dhpublickey.getParams();
    }

    JCEDHPublicKey(DHPublicKeyParameters dhpublickeyparameters)
    {
        y = dhpublickeyparameters.getY();
        dhSpec = new DHParameterSpec(dhpublickeyparameters.getParameters().getP(), dhpublickeyparameters.getParameters().getG(), dhpublickeyparameters.getParameters().getL());
    }

    JCEDHPublicKey(BigInteger biginteger, DHParameterSpec dhparameterspec)
    {
        y = biginteger;
        dhSpec = dhparameterspec;
    }

    JCEDHPublicKey(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        DHParameter dhparameter = new DHParameter((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
        DERInteger derinteger = null;
        try
        {
            derinteger = (DERInteger)subjectpublickeyinfo.getPublicKey();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
        y = derinteger.getValue();
        if(dhparameter.getL() != null)
            dhSpec = new DHParameterSpec(dhparameter.getP(), dhparameter.getG(), dhparameter.getL().intValue());
        else
            dhSpec = new DHParameterSpec(dhparameter.getP(), dhparameter.getG());
    }

    public String getAlgorithm()
    {
        return "DH";
    }

    public String getFormat()
    {
        return "X.509";
    }

    public byte[] getEncoded()
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.dhpublicnumber, (new DHParameter(dhSpec.getP(), dhSpec.getG(), dhSpec.getL())).getDERObject()), new DERInteger(y));
        return subjectpublickeyinfo.getDEREncoded();
    }

    public DHParameterSpec getParams()
    {
        return dhSpec;
    }

    public BigInteger getY()
    {
        return y;
    }

    private void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        y = (BigInteger)objectinputstream.readObject();
        dhSpec = new DHParameterSpec((BigInteger)objectinputstream.readObject(), (BigInteger)objectinputstream.readObject(), objectinputstream.readInt());
    }

    private void writeObject(ObjectOutputStream objectoutputstream)
        throws IOException
    {
        objectoutputstream.writeObject(getY());
        objectoutputstream.writeObject(dhSpec.getP());
        objectoutputstream.writeObject(dhSpec.getG());
        objectoutputstream.writeInt(dhSpec.getL());
    }

    static final long serialVersionUID = 0xfcfe28290f23e4fcL;
    private BigInteger y;
    private DHParameterSpec dhSpec;
}
