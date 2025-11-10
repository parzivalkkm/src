// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandleCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, FieldCP, MethodCP, RuntimeConstants, 
//            jasError, ClassEnv

public class MethodHandleCP extends CP
    implements RuntimeConstants
{

    public MethodHandleCP(int kind, String ownerName, String fieldOrMethodName, String sig)
    {
        uniq = (new StringBuilder()).append(kind).append("$gfd\244").append(ownerName).append("&%$91&").append(fieldOrMethodName).append("*(012$").append(sig).toString();
        if(kind < 5)
            fieldOrMethod = new FieldCP(ownerName, fieldOrMethodName, sig);
        else
            fieldOrMethod = new MethodCP(ownerName, fieldOrMethodName, sig);
        this.kind = kind;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(fieldOrMethod);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(15);
        out.writeByte(kind);
        out.writeShort(e.getCPIndex(fieldOrMethod));
    }

    public static final int STATIC_METHOD_KIND = 6;
    int kind;
    CP fieldOrMethod;
}
