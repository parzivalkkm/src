// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dataset.java

package org.jfree.data.general;


// Referenced classes of package org.jfree.data.general:
//            DatasetChangeListener, DatasetGroup

public interface Dataset
{

    public abstract void addChangeListener(DatasetChangeListener datasetchangelistener);

    public abstract void removeChangeListener(DatasetChangeListener datasetchangelistener);

    public abstract DatasetGroup getGroup();

    public abstract void setGroup(DatasetGroup datasetgroup);
}
