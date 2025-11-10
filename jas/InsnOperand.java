// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            jasError, ClassEnv, CodeAttr

abstract class InsnOperand
{

    InsnOperand()
    {
    }

    abstract void write(ClassEnv classenv, CodeAttr codeattr, DataOutputStream dataoutputstream)
        throws IOException, jasError;

    abstract int size(ClassEnv classenv, CodeAttr codeattr)
        throws jasError;

    abstract void resolve(ClassEnv classenv);

    void writePrefix(ClassEnv classenv, CodeAttr codeattr, DataOutputStream dataoutputstream)
        throws IOException, jasError
    {
    }
}
