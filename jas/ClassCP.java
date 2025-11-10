// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, AsciiCP, RuntimeConstants, jasError, 
//            ClassEnv

public class ClassCP extends CP
    implements RuntimeConstants
{

    public ClassCP(String name)
    {
        uniq = (new StringBuilder()).append("CLASS: #$%^#$").append(name).toString().intern();
        this.name = new AsciiCP(name);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(7);
        out.writeShort(e.getCPIndex(name));
    }

    AsciiCP name;
}
