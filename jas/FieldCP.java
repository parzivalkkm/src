// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, ClassCP, NameTypeCP, RuntimeConstants, 
//            jasError, ClassEnv

public class FieldCP extends CP
    implements RuntimeConstants
{

    public FieldCP(String clazz, String name, String sig)
    {
        uniq = (new StringBuilder()).append(clazz).append("&%$#&").append(name).append("*()#$").append(sig).toString().intern();
        this.clazz = new ClassCP(clazz);
        nt = new NameTypeCP(name, sig);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(clazz);
        e.addCPItem(nt);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(9);
        out.writeShort(e.getCPIndex(clazz));
        out.writeShort(e.getCPIndex(nt));
    }

    ClassCP clazz;
    NameTypeCP nt;
}
