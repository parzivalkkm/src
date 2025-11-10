// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            InnerClassSpecAttr, AsciiCP, jasError, ClassEnv, 
//            CP

public class InnerClassAttr
{

    public InnerClassAttr()
    {
        attr_length = 0;
        num = 0;
        list = new ArrayList();
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((InnerClassSpecAttr)it.next()).resolve(e));
        }
    }

    int size()
    {
        return 8 + 8 * list.size();
    }

    public void addInnerClassSpec(InnerClassSpecAttr attr)
    {
        list.add(attr);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(2 + 8 * list.size());
        out.writeShort(list.size());
        for(Iterator it = list.iterator(); it.hasNext(); ((InnerClassSpecAttr)it.next()).write(e, out));
    }

    static CP attr = new AsciiCP("InnerClasses");
    short attr_length;
    short num;
    ArrayList list;

}
