// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, CP

public class SourceAttr
{

    public SourceAttr(String name)
    {
        this.name = new AsciiCP(name);
    }

    public SourceAttr(CP name)
    {
        this.name = name;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        e.addCPItem(name);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2);
        out.writeShort(e.getCPIndex(name));
    }

    static CP attr = new AsciiCP("SourceFile");
    CP name;

}
