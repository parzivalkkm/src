// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryTick.java

package org.jfree.chart.axis;

import org.jfree.text.TextBlock;
import org.jfree.text.TextBlockAnchor;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            Tick

public class CategoryTick extends Tick
{

    public CategoryTick(Comparable category, TextBlock label, TextBlockAnchor labelAnchor, TextAnchor rotationAnchor, double angle)
    {
        super("", TextAnchor.CENTER, rotationAnchor, angle);
        this.category = category;
        this.label = label;
        this.labelAnchor = labelAnchor;
    }

    public Comparable getCategory()
    {
        return category;
    }

    public TextBlock getLabel()
    {
        return label;
    }

    public TextBlockAnchor getLabelAnchor()
    {
        return labelAnchor;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if((obj instanceof CategoryTick) && super.equals(obj))
        {
            CategoryTick that = (CategoryTick)obj;
            if(!ObjectUtilities.equal(category, that.category))
                return false;
            if(!ObjectUtilities.equal(label, that.label))
                return false;
            return ObjectUtilities.equal(labelAnchor, that.labelAnchor);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        int result = 41;
        result = 37 * result + category.hashCode();
        result = 37 * result + label.hashCode();
        result = 37 * result + labelAnchor.hashCode();
        return result;
    }

    private Comparable category;
    private TextBlock label;
    private TextBlockAnchor labelAnchor;
}
