// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, CP

public class SignatureAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        e.addCPItem(sig);
    }

    public SignatureAttr(String s)
    {
        sig = new AsciiCP(s);
    }

    int size()
    {
        return 2;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2);
        out.writeShort(e.getCPIndex(sig));
    }

    static CP attr = new AsciiCP("Signature");
    AsciiCP sig;

}
