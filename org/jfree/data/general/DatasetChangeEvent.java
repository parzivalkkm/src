// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatasetChangeEvent.java

package org.jfree.data.general;

import java.util.EventObject;

// Referenced classes of package org.jfree.data.general:
//            Dataset

public class DatasetChangeEvent extends EventObject
{

    public DatasetChangeEvent(Object source, Dataset dataset)
    {
        super(source);
        this.dataset = dataset;
    }

    public Dataset getDataset()
    {
        return dataset;
    }

    private Dataset dataset;
}
