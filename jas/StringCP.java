// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringCP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CP, AsciiCP, RuntimeConstants, jasError, 
//            ClassEnv

public class StringCP extends CP
    implements RuntimeConstants
{

    public StringCP(String s)
    {
        uniq = (new StringBuilder()).append("String: @#$").append(s).toString().intern();
        val = new AsciiCP(s);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(val);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeByte(8);
        out.writeShort(e.getCPIndex(val));
    }

    AsciiCP val;
}
