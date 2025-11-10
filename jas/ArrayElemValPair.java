// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            ElemValPair, jasError, AsciiCP, ClassEnv

public class ArrayElemValPair extends ElemValPair
{

    void resolve(ClassEnv e)
    {
        super.resolve(e);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((ElemValPair)it.next()).resolve(e));
        }
    }

    public ArrayElemValPair(String name, char kind, ArrayList list)
    {
        super(name, kind);
        this.list = list;
    }

    public void setNoName()
    {
        if(name.uniq.equals("default"))
            super.setNoName();
        if(list == null)
            return;
        for(Iterator it = list.iterator(); it.hasNext(); ((ElemValPair)it.next()).setNoName());
    }

    public ArrayElemValPair(String name, char kind)
    {
        super(name, kind);
    }

    public void addElemValPair(ElemValPair elem)
    {
        if(list == null)
            list = new ArrayList();
        list.add(elem);
    }

    int size()
    {
        int i = super.size();
        i += 2;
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
        super.write(e, out);
        if(list != null)
            out.writeShort(list.size());
        else
            out.writeShort(0);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((ElemValPair)it.next()).write(e, out));
        }
    }

    ArrayList list;
}
