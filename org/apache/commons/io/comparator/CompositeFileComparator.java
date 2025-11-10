// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompositeFileComparator.java

package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package org.apache.commons.io.comparator:
//            AbstractFileComparator

public class CompositeFileComparator extends AbstractFileComparator
    implements Serializable
{

    public transient CompositeFileComparator(Comparator delegates[])
    {
        if(delegates == null)
        {
            this.delegates = (Comparator[])NO_COMPARATORS;
        } else
        {
            this.delegates = (Comparator[])new Comparator[delegates.length];
            System.arraycopy(delegates, 0, this.delegates, 0, delegates.length);
        }
    }

    public CompositeFileComparator(Iterable delegates)
    {
        if(delegates == null)
        {
            this.delegates = (Comparator[])NO_COMPARATORS;
        } else
        {
            List list = new ArrayList();
            Comparator comparator;
            for(Iterator iterator = delegates.iterator(); iterator.hasNext(); list.add(comparator))
                comparator = (Comparator)iterator.next();

            this.delegates = (Comparator[])(Comparator[])list.toArray(EMPTY_COMPARATOR_ARRAY);
        }
    }

    public int compare(File file1, File file2)
    {
        int result = 0;
        Comparator acomparator[] = delegates;
        int i = acomparator.length;
        int j = 0;
        do
        {
            if(j >= i)
                break;
            Comparator delegate = acomparator[j];
            result = delegate.compare(file1, file2);
            if(result != 0)
                break;
            j++;
        } while(true);
        return result;
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append(super.toString());
        builder.append('{');
        for(int i = 0; i < delegates.length; i++)
        {
            if(i > 0)
                builder.append(',');
            builder.append(delegates[i]);
        }

        builder.append('}');
        return builder.toString();
    }

    public volatile List sort(List list)
    {
        return super.sort(list);
    }

    public volatile File[] sort(File afile[])
    {
        return super.sort(afile);
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((File)obj, (File)obj1);
    }

    private static final Comparator EMPTY_COMPARATOR_ARRAY[] = new Comparator[0];
    private static final long serialVersionUID = 0xe12228e3c22c255cL;
    private static final Comparator NO_COMPARATORS[] = new Comparator[0];
    private final Comparator delegates[];

}
