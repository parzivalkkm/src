// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeprecatedAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, CP

public class DeprecatedAttr
{

    public DeprecatedAttr()
    {
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(0);
    }

    static CP attr = new AsciiCP("Deprecated");

}
