// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CatchEntry.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            jasError, ClassEnv, Label, CP, 
//            CodeAttr

public class CatchEntry
{

    public CatchEntry(Label start, Label end, Label handler, CP cat)
    {
        start_pc = start;
        end_pc = end;
        handler_pc = handler;
        catch_cpe = cat;
    }

    void resolve(ClassEnv e)
    {
        if(catch_cpe != null)
            e.addCPItem(catch_cpe);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        start_pc.writeOffset(ce, null, out);
        end_pc.writeOffset(ce, null, out);
        handler_pc.writeOffset(ce, null, out);
        if(catch_cpe != null)
            out.writeShort(e.getCPIndex(catch_cpe));
        else
            out.writeShort(0);
    }

    Label start_pc;
    Label end_pc;
    Label handler_pc;
    CP catch_cpe;
}
