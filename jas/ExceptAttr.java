// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            CP, AsciiCP, jasError, ClassEnv

public class ExceptAttr
{

    public ExceptAttr()
    {
        cps = new Vector();
    }

    public void addException(CP cp)
    {
        cps.addElement(cp);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        for(Enumeration en = cps.elements(); en.hasMoreElements(); e.addCPItem((CP)(CP)en.nextElement()));
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(cps.size() * 2 + 2);
        out.writeShort(cps.size());
        for(Enumeration en = cps.elements(); en.hasMoreElements(); out.writeShort(e.getCPIndex((CP)(CP)en.nextElement())));
    }

    static CP attr = new AsciiCP("Exceptions");
    Vector cps;

}
