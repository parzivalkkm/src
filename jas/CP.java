// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CP.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            jasError, ClassEnv

public abstract class CP
{

    public CP()
    {
    }

    String getUniq()
    {
        return uniq;
    }

    abstract void resolve(ClassEnv classenv);

    abstract void write(ClassEnv classenv, DataOutputStream dataoutputstream)
        throws IOException, jasError;

    String uniq;
}
