// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterVisibilityAnnotationAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            VisibilityAnnotationAttr, AsciiCP, AnnotationAttr, jasError, 
//            ClassEnv

public class ParameterVisibilityAnnotationAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext(); ((VisibilityAnnotationAttr)it.next()).resolve(e));
        }
    }

    public ParameterVisibilityAnnotationAttr(String kind, ArrayList vis_annotations)
    {
        list = new ArrayList();
        attr = new AsciiCP((new StringBuilder()).append(kind).append("Annotations").toString());
        list = vis_annotations;
    }

    public ParameterVisibilityAnnotationAttr()
    {
        list = new ArrayList();
    }

    public void setKind(String k)
    {
        attr = new AsciiCP((new StringBuilder()).append(k).append("Annotations").toString());
    }

    public void addAnnotation(VisibilityAnnotationAttr annot)
    {
        list.add(annot);
    }

    int size()
    {
        int i = 1;
        if(list != null)
        {
            for(Iterator it = list.iterator(); it.hasNext();)
                i += ((VisibilityAnnotationAttr)it.next()).size();

        }
        return i;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(size());
        if(list == null)
            out.writeByte(0);
        else
            out.writeByte(list.size());
        if(list != null)
        {
            Iterator it = list.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                VisibilityAnnotationAttr vAttr = (VisibilityAnnotationAttr)it.next();
                if(vAttr.getList() == null)
                    out.writeShort(0);
                else
                    out.writeShort(vAttr.getList().size());
                if(vAttr.getList() != null)
                {
                    Iterator ait = vAttr.getList().iterator();
                    while(ait.hasNext()) 
                        ((AnnotationAttr)ait.next()).write(e, out);
                }
            } while(true);
        }
    }

    AsciiCP attr;
    ArrayList list;
}
