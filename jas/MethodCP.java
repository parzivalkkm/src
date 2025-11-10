// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, ClassCP, NameTypeCP, RuntimeConstants, 
//            jasError, ClassEnv

public class MethodCP extends CP
    implements RuntimeConstants
{

    public MethodCP(String cname, String varname, String sig)
    {
        uniq = (new StringBuilder()).append(cname).append("&%$91&").append(varname).append("*(012$").append(sig).toString();
        clazz = new ClassCP(cname);
        nt = new NameTypeCP(varname, sig);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(clazz);
        e.addCPItem(nt);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(10);
        out.writeShort(e.getCPIndex(clazz));
        out.writeShort(e.getCPIndex(nt));
    }

    ClassCP clazz;
    NameTypeCP nt;
}
