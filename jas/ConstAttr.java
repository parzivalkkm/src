// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, CP

public class ConstAttr
{

    public ConstAttr(CP val)
    {
        this.val = val;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(val);
        e.addCPItem(attr);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2);
        out.writeShort(e.getCPIndex(val));
    }

    static CP attr = new AsciiCP("ConstantValue");
    CP val;

}
