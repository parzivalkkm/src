// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, RuntimeConstants, ClassEnv

public class LongCP extends CP
    implements RuntimeConstants
{

    public LongCP(long n)
    {
        uniq = (new StringBuilder()).append("Long: @#$").append(n).toString().intern();
        val = n;
    }

    void resolve(ClassEnv classenv)
    {
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException
    {
        out.writeByte(5);
        out.writeLong(val);
    }

    long val;
}
