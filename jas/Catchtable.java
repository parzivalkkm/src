// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Catchtable.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            CatchEntry, jasError, Label, CP, 
//            ClassEnv, CodeAttr

public class Catchtable
{

    public Catchtable()
    {
        entries = new Vector();
    }

    public void addEntry(CatchEntry entry)
    {
        entries.addElement(entry);
    }

    public void addEntry(Label start, Label end, Label handler, CP cat)
    {
        addEntry(new CatchEntry(start, end, handler, cat));
    }

    void resolve(ClassEnv e)
    {
        CatchEntry ce;
        for(Enumeration en = entries.elements(); en.hasMoreElements(); ce.resolve(e))
            ce = (CatchEntry)(CatchEntry)en.nextElement();

    }

    int size()
    {
        return 8 * entries.size();
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(entries.size());
        CatchEntry entry;
        for(Enumeration en = entries.elements(); en.hasMoreElements(); entry.write(e, ce, out))
            entry = (CatchEntry)(CatchEntry)en.nextElement();

    }

    Vector entries;
}
