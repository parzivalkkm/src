// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            ElemValPair, AsciiCP, jasError, ClassEnv

public class AnnotationAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(type);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((ElemValPair)it.next()).resolve(e));
        }
    }

    public AnnotationAttr(String type, ArrayList elems)
    {
        list = new ArrayList();
        this.type = new AsciiCP(type);
        list = elems;
    }

    public AnnotationAttr()
    {
        list = new ArrayList();
    }

    public void setType(String type)
    {
        this.type = new AsciiCP(type);
    }

    public void addElemValPair(ElemValPair pair)
    {
        list.add(pair);
    }

    int size()
    {
        int i = 4;
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext();)
                i += ((ElemValPair)it.next()).size();

        }
        return i;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(type));
        if(list == null)
            out.writeShort(0);
        else
            out.writeShort(list.size());
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((ElemValPair)it.next()).write(e, out));
        }
    }

    AsciiCP type;
    ArrayList list;
}
