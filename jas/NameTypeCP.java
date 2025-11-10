// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameTypeCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, AsciiCP, RuntimeConstants, jasError, 
//            ClassEnv

public class NameTypeCP extends CP
    implements RuntimeConstants
{

    public NameTypeCP(String name, String sig)
    {
        uniq = (new StringBuilder()).append("NT : @#$%").append(name).append("SD#$").append(sig).toString().intern();
        this.name = new AsciiCP(name);
        this.sig = new AsciiCP(sig);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
        e.addCPItem(sig);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(12);
        out.writeShort(e.getCPIndex(name));
        out.writeShort(e.getCPIndex(sig));
    }

    AsciiCP name;
    AsciiCP sig;
}
