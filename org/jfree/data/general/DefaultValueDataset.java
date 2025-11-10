// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultValueDataset.java

package org.jfree.data.general;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data.general:
//            AbstractDataset, DatasetChangeEvent, ValueDataset

public class DefaultValueDataset extends AbstractDataset
    implements ValueDataset, Cloneable, PublicCloneable, Serializable
{

    public DefaultValueDataset()
    {
        this(((Number) (null)));
    }

    public DefaultValueDataset(double value)
    {
        this(((Number) (new Double(value))));
    }

    public DefaultValueDataset(Number value)
    {
        this.value = value;
    }

    public Number getValue()
    {
        return value;
    }

    public void setValue(Number value)
    {
        this.value = value;
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof ValueDataset)
        {
            ValueDataset vd = (ValueDataset)obj;
            return ObjectUtilities.equal(value, vd.getValue());
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return value == null ? 0 : value.hashCode();
    }

    private static final long serialVersionUID = 0x70ee486ec2593a2bL;
    private Number value;
}
