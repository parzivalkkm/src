// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.util.*;

// Referenced classes of package org.bouncycastle.cms:
//            SignerInformation, SignerId

public class SignerInformationStore
{

    public SignerInformationStore(Collection collection)
    {
        table = new HashMap();
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            SignerInformation signerinformation = (SignerInformation)iterator.next();
            SignerId signerid = signerinformation.getSID();
            if(table.get(signerid) == null)
            {
                table.put(signerid, signerinformation);
            } else
            {
                Object obj = table.get(signerid);
                if(obj instanceof List)
                {
                    ((List)obj).add(signerinformation);
                } else
                {
                    ArrayList arraylist = new ArrayList();
                    arraylist.add(obj);
                    arraylist.add(signerinformation);
                    table.put(signerid, arraylist);
                }
            }
        }

    }

    public SignerInformation get(SignerId signerid)
    {
        Object obj = table.get(signerid);
        if(obj instanceof List)
            return (SignerInformation)((List)obj).get(0);
        else
            return (SignerInformation)obj;
    }

    public int size()
    {
        Iterator iterator = table.values().iterator();
        int i = 0;
        while(iterator.hasNext()) 
        {
            Object obj = iterator.next();
            if(obj instanceof List)
                i += ((List)obj).size();
            else
                i++;
        }
        return i;
    }

    public Collection getSigners()
    {
        ArrayList arraylist = new ArrayList(table.size());
        for(Iterator iterator = table.values().iterator(); iterator.hasNext();)
        {
            Object obj = iterator.next();
            if(obj instanceof List)
                arraylist.addAll((List)obj);
            else
                arraylist.add(obj);
        }

        return arraylist;
    }

    public Collection getSigners(SignerId signerid)
    {
        Object obj = table.get(signerid);
        if(obj instanceof List)
            return new ArrayList((List)obj);
        if(obj != null)
            return Collections.singletonList(obj);
        else
            return new ArrayList();
    }

    private Map table;
}
