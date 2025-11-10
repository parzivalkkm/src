// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeDynamicCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, MethodHandleCP, NameTypeCP, RuntimeConstants, 
//            jasError, ClassEnv

public class InvokeDynamicCP extends CP
    implements RuntimeConstants
{

    public InvokeDynamicCP(String bsmClassName, String bsmName, String bsmSig, String methodName, String methodSig, int bsmTableIndex)
    {
        this.bsmTableIndex = bsmTableIndex;
        uniq = (new StringBuilder()).append(bsmClassName).append("fv0\244").append(bsmName).append("&%$91&").append(bsmSig).append("*(012$").append(methodName).append("dfg8932").append(methodSig).toString().intern();
        bsm = new MethodHandleCP(6, bsmClassName, bsmName, bsmSig);
        method = new NameTypeCP(methodName, methodSig);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(bsm);
        e.addCPItem(method);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(18);
        out.writeShort(bsmTableIndex);
        out.writeShort(e.getCPIndex(method));
    }

    MethodHandleCP bsm;
    NameTypeCP method;
    int bsmTableIndex;
}
