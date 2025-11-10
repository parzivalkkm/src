// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;

public class CMSCompressedDataStreamGenerator
{
    private class CmsCompressedOutputStream extends OutputStream
    {

        public void write(int i)
            throws IOException
        {
            _out.write(i);
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            _out.write(abyte0, i, j);
        }

        public void write(byte abyte0[])
            throws IOException
        {
            _out.write(abyte0);
        }

        public void close()
            throws IOException
        {
            _out.close();
            _eiGen.close();
            _cGen.close();
            _sGen.close();
        }

        private DeflaterOutputStream _out;
        private BERSequenceGenerator _sGen;
        private BERSequenceGenerator _cGen;
        private BERSequenceGenerator _eiGen;

        CmsCompressedOutputStream(DeflaterOutputStream deflateroutputstream, BERSequenceGenerator bersequencegenerator, BERSequenceGenerator bersequencegenerator1, BERSequenceGenerator bersequencegenerator2)
        {
            _out = deflateroutputstream;
            _sGen = bersequencegenerator;
            _cGen = bersequencegenerator1;
            _eiGen = bersequencegenerator2;
        }
    }


    public CMSCompressedDataStreamGenerator()
    {
    }

    public OutputStream open(OutputStream outputstream, String s)
        throws IOException
    {
        return open(outputstream, CMSObjectIdentifiers.data.getId(), s);
    }

    public OutputStream open(OutputStream outputstream, String s, String s1)
        throws IOException
    {
        BERSequenceGenerator bersequencegenerator = new BERSequenceGenerator(outputstream);
        bersequencegenerator.addObject(CMSObjectIdentifiers.compressedData);
        BERSequenceGenerator bersequencegenerator1 = new BERSequenceGenerator(bersequencegenerator.getRawOutputStream(), 0, true);
        bersequencegenerator1.addObject(new DERInteger(0));
        DERSequenceGenerator dersequencegenerator = new DERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        dersequencegenerator.addObject(new DERObjectIdentifier("1.2.840.113549.1.9.16.3.8"));
        dersequencegenerator.close();
        BERSequenceGenerator bersequencegenerator2 = new BERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        bersequencegenerator2.addObject(new DERObjectIdentifier(s));
        BEROctetStringGenerator beroctetstringgenerator = new BEROctetStringGenerator(bersequencegenerator2.getRawOutputStream(), 0, true);
        return new CmsCompressedOutputStream(new DeflaterOutputStream(beroctetstringgenerator.getOctetOutputStream()), bersequencegenerator, bersequencegenerator1, bersequencegenerator2);
    }

    public static final String ZLIB = "1.2.840.113549.1.9.16.3.8";
}
