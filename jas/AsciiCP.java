// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsciiCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, RuntimeConstants, ClassEnv

public class AsciiCP extends CP
    implements RuntimeConstants
{

    public AsciiCP(String s)
    {
        uniq = s.intern();
    }

    void resolve(ClassEnv classenv)
    {
    }

    public String toString()
    {
        return (new StringBuilder()).append("AsciiCP: ").append(uniq).toString();
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException
    {
        out.writeByte(1);
        out.writeUTF(uniq);
    }
}
