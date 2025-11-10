// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineTableAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            Label, AsciiCP, jasError, ClassEnv, 
//            CP, CodeAttr

public class LineTableAttr
{

    public LineTableAttr()
    {
        line = new Vector();
        pc = new Vector();
    }

    public void addEntry(Label l, int line)
    {
        pc.addElement(l);
        this.line.addElement(new Integer(line));
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
    }

    int size()
    {
        return 8 + 4 * pc.size();
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2 + 4 * pc.size());
        out.writeShort(pc.size());
        Enumeration en = pc.elements();
        Enumeration ien = line.elements();
        Integer i;
        for(; en.hasMoreElements(); out.writeShort(i.intValue()))
        {
            Label l = (Label)(Label)en.nextElement();
            i = (Integer)(Integer)ien.nextElement();
            l.writeOffset(ce, null, out);
        }

    }

    static CP attr = new AsciiCP("LineNumberTable");
    Vector line;
    Vector pc;

}
