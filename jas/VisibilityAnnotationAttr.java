// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VisibilityAnnotationAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            AnnotationAttr, AsciiCP, jasError, ClassEnv

public class VisibilityAnnotationAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((AnnotationAttr)it.next()).resolve(e));
        }
    }

    public VisibilityAnnotationAttr(String kind, ArrayList annotations)
    {
        list = new ArrayList();
        attr = new AsciiCP((new StringBuilder()).append(kind).append("Annotations").toString());
        list = annotations;
        this.kind = kind;
    }

    public VisibilityAnnotationAttr()
    {
        list = new ArrayList();
    }

    public void setKind(String k)
    {
        kind = k;
        attr = new AsciiCP((new StringBuilder()).append(k).append("Annotations").toString());
    }

    public void addAnnotation(AnnotationAttr annot)
    {
        list.add(annot);
    }

    public ArrayList getList()
    {
        return list;
    }

    int size()
    {
        int i = 2;
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext();)
                i += ((AnnotationAttr)it.next()).size();

        }
        return i;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(size());
        if(list == null)
            out.writeShort(0);
        else
            out.writeShort(list.size());
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((AnnotationAttr)it.next()).write(e, out));
        }
    }

    public String getKind()
    {
        return kind;
    }

    AsciiCP attr;
    ArrayList list;
    protected String kind;
}
