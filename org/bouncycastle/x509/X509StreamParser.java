// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.*;
import java.util.Collection;
import org.bouncycastle.util.StreamParser;
import org.bouncycastle.util.StreamParsingException;

// Referenced classes of package org.bouncycastle.x509:
//            NoSuchParserException, X509StreamParserSpi, X509Util

public class X509StreamParser
    implements StreamParser
{

    public static X509StreamParser getInstance(String s)
        throws NoSuchParserException
    {
        X509Util.Implementation implementation = X509Util.getImplementation("X509StreamParser", s);
        return createParser(implementation);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new NoSuchParserException(nosuchalgorithmexception.getMessage());
    }

    public static X509StreamParser getInstance(String s, String s1)
        throws NoSuchParserException, NoSuchProviderException
    {
        return getInstance(s, X509Util.getProvider(s1));
    }

    public static X509StreamParser getInstance(String s, Provider provider)
        throws NoSuchParserException
    {
        X509Util.Implementation implementation = X509Util.getImplementation("X509StreamParser", s, provider);
        return createParser(implementation);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new NoSuchParserException(nosuchalgorithmexception.getMessage());
    }

    private static X509StreamParser createParser(X509Util.Implementation implementation)
    {
        X509StreamParserSpi x509streamparserspi = (X509StreamParserSpi)implementation.getEngine();
        return new X509StreamParser(implementation.getProvider(), x509streamparserspi);
    }

    private X509StreamParser(Provider provider, X509StreamParserSpi x509streamparserspi)
    {
        _provider = provider;
        _spi = x509streamparserspi;
    }

    public Provider getProvider()
    {
        return _provider;
    }

    public void init(InputStream inputstream)
    {
        _spi.engineInit(inputstream);
    }

    public void init(byte abyte0[])
    {
        _spi.engineInit(new ByteArrayInputStream(abyte0));
    }

    public Object read()
        throws StreamParsingException
    {
        return _spi.engineRead();
    }

    public Collection readAll()
        throws StreamParsingException
    {
        return _spi.engineReadAll();
    }

    private Provider _provider;
    private X509StreamParserSpi _spi;
}
