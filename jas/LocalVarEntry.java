// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVarEntry.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv, Label, 
//            CP, CodeAttr

public class LocalVarEntry
{

    public LocalVarEntry(Label startLabel, Label endLabel, String name, String sig, int slot)
    {
        start = startLabel;
        end = endLabel;
        this.name = new AsciiCP(name);
        this.sig = new AsciiCP(sig);
        this.slot = slot;
    }

    public LocalVarEntry(Label startLabel, Label endLabel, CP name, CP sig, int slot)
    {
        start = startLabel;
        end = endLabel;
        this.name = name;
        this.sig = sig;
        this.slot = slot;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
        e.addCPItem(sig);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        start.writeOffset(ce, null, out);
        end.writeOffset(ce, start, out);
        out.writeShort(e.getCPIndex(name));
        out.writeShort(e.getCPIndex(sig));
        out.writeShort((short)slot);
    }

    Label start;
    Label end;
    CP name;
    CP sig;
    int slot;
}
