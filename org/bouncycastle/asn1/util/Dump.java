// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.util;

import java.io.FileInputStream;
import java.io.PrintStream;
import org.bouncycastle.asn1.ASN1InputStream;

// Referenced classes of package org.bouncycastle.asn1.util:
//            ASN1Dump

public class Dump
{

    public Dump()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        FileInputStream fileinputstream = new FileInputStream(args[0]);
        ASN1InputStream asn1inputstream = new ASN1InputStream(fileinputstream);
        for(org.bouncycastle.asn1.DERObject derobject = null; (derobject = asn1inputstream.readObject()) != null;)
            System.out.println(ASN1Dump.dumpAsString(derobject));

    }
}
