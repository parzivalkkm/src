// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassAttribute.java

package soot.tagkit;

import java.util.*;

// Referenced classes of package soot.tagkit:
//            InnerClassTag, Tag, AttributeValueException

public class InnerClassAttribute
    implements Tag
{

    public InnerClassAttribute()
    {
        list = null;
    }

    public InnerClassAttribute(ArrayList list)
    {
        this.list = list;
    }

    public String getClassSpecs()
    {
        if(list == null)
            return "";
        StringBuilder sb = new StringBuilder();
        for(Iterator iterator = list.iterator(); iterator.hasNext(); sb.append(".end .inner_class_spec_attr "))
        {
            InnerClassTag ict = (InnerClassTag)iterator.next();
            sb.append(".inner_class_spec_attr ");
            sb.append(ict.getInnerClass());
            sb.append(' ');
            sb.append(ict.getOuterClass());
            sb.append(' ');
            sb.append(ict.getShortName());
            sb.append(' ');
            sb.append(ict.getAccessFlags());
            sb.append(' ');
        }

        return sb.toString();
    }

    public String getName()
    {
        return "InnerClassAttribute";
    }

    public byte[] getValue()
        throws AttributeValueException
    {
        return new byte[1];
    }

    public List getSpecs()
    {
        return ((List) (list != null ? list : Collections.emptyList()));
    }

    public void add(InnerClassTag newt)
    {
        ArrayList this_list;
label0:
        {
            this_list = list;
            if(this_list == null)
            {
                list = this_list = new ArrayList();
                break label0;
            }
            String newt_inner = newt.getInnerClass();
            int newt_accessFlags = newt.getAccessFlags();
            Iterator iterator = this_list.iterator();
            InnerClassTag ict;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                ict = (InnerClassTag)iterator.next();
            } while(!newt_inner.equals(ict.getInnerClass()));
            int ict_accessFlags = ict.getAccessFlags();
            if(ict_accessFlags != 0 && newt_accessFlags > 0 && ict_accessFlags != newt_accessFlags)
                throw new RuntimeException((new StringBuilder()).append("Error: trying to add an InnerClassTag twice with different access flags! (").append(ict_accessFlags).append(" and ").append(newt_accessFlags).append(")").toString());
            if(ict_accessFlags == 0 && newt_accessFlags != 0)
            {
                this_list.remove(ict);
                this_list.add(newt);
            }
            return;
        }
        this_list.add(newt);
    }

    public static final String NAME = "InnerClassAttribute";
    private ArrayList list;
}
