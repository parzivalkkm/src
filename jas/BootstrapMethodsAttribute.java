// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BootstrapMethodsAttribute.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package jas:
//            Pair, MethodHandleCP, CP, AsciiCP, 
//            ClassEnv, jasError

public class BootstrapMethodsAttribute
{

    public BootstrapMethodsAttribute()
    {
        attr_length = 0;
        num = 0;
        list = new ArrayList();
    }

    int addEntry(MethodHandleCP bsm, CP argCPs[])
    {
        int i = 0;
        for(Iterator iterator = list.iterator(); iterator.hasNext(); i++)
        {
            Pair pair = (Pair)iterator.next();
            MethodHandleCP mh = (MethodHandleCP)pair.getO1();
            CP args[] = (CP[])pair.getO2();
            if(!mh.uniq.equals(bsm.uniq))
                continue;
            boolean equal = true;
            int j = 0;
            do
            {
                if(j >= args.length)
                    break;
                CP arg = args[j];
                CP otherArg = argCPs[j];
                if(!arg.uniq.equals(otherArg.uniq))
                {
                    equal = false;
                    break;
                }
                j++;
            } while(true);
            if(equal)
                return i;
        }

        list.add(new Pair(bsm, argCPs));
        return list.size() - 1;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(size());
        out.writeShort(list.size());
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Pair pair = (Pair)iterator.next();
            out.writeShort(e.getCPIndex((CP)pair.getO1()));
            CP cps[] = (CP[])pair.getO2();
            out.writeShort(cps.length);
            CP acp[] = cps;
            int i = acp.length;
            int j = 0;
            while(j < i) 
            {
                CP cp = acp[j];
                out.writeShort(e.getCPIndex(cp));
                j++;
            }
        }

    }

    int size()
    {
        int size = 2;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Pair pair = (Pair)iterator.next();
            size = (size += 4) + ((CP[])pair.getO2()).length * 2;
        }

        return size;
    }

    static CP attr = new AsciiCP("BootstrapMethods");
    short attr_length;
    short num;
    ArrayList list;

}
