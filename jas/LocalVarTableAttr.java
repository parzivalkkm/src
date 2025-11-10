// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVarTableAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package jas:
//            LocalVarEntry, AsciiCP, jasError, ClassEnv, 
//            CP, CodeAttr

public class LocalVarTableAttr
{

    public LocalVarTableAttr()
    {
        vars = new Vector();
    }

    public void addEntry(LocalVarEntry e)
    {
        vars.addElement(e);
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        LocalVarEntry lv;
        for(Enumeration en = vars.elements(); en.hasMoreElements(); lv.resolve(e))
            lv = (LocalVarEntry)(LocalVarEntry)en.nextElement();

    }

    int size()
    {
        return 8 + 10 * vars.size();
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2 + 10 * vars.size());
        out.writeShort(vars.size());
        LocalVarEntry lv;
        for(Enumeration en = vars.elements(); en.hasMoreElements(); lv.write(e, ce, out))
            lv = (LocalVarEntry)(LocalVarEntry)en.nextElement();

    }

    static CP attr = new AsciiCP("LocalVariableTable");
    Vector vars;

}
