// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.util.*;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientInformation, RecipientId

public class RecipientInformationStore
{

    public RecipientInformationStore(Collection collection)
    {
        table = new HashMap();
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            RecipientInformation recipientinformation = (RecipientInformation)iterator.next();
            RecipientId recipientid = recipientinformation.getRID();
            if(table.get(recipientid) == null)
            {
                table.put(recipientid, recipientinformation);
            } else
            {
                Object obj = table.get(recipientid);
                if(obj instanceof List)
                {
                    ((List)obj).add(recipientinformation);
                } else
                {
                    ArrayList arraylist = new ArrayList();
                    arraylist.add(obj);
                    arraylist.add(recipientinformation);
                    table.put(recipientid, arraylist);
                }
            }
        }

    }

    public RecipientInformation get(RecipientId recipientid)
    {
        Object obj = table.get(recipientid);
        if(obj instanceof List)
            return (RecipientInformation)((List)obj).get(0);
        else
            return (RecipientInformation)obj;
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

    public Collection getRecipients()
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

    public Collection getRecipients(RecipientId recipientid)
    {
        Object obj = table.get(recipientid);
        if(obj instanceof List)
            return new ArrayList((List)obj);
        if(obj != null)
            return Collections.singletonList(obj);
        else
            return new ArrayList();
    }

    private Map table;
}
