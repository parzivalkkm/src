// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidLayoutControl.java

package soot.jimple.infoflow.android.resources.controls;

import java.util.HashMap;
import java.util.Map;
import pxb.android.axml.AxmlVisitor;
import soot.SootClass;
import soot.jimple.infoflow.android.axml.AXmlAttribute;
import soot.jimple.infoflow.resources.controls.LayoutControl;

public abstract class AndroidLayoutControl extends LayoutControl
{

    AndroidLayoutControl(SootClass viewClass)
    {
        this(-1, viewClass);
    }

    public AndroidLayoutControl(int id, SootClass viewClass)
    {
        clickListener = null;
        additionalAttributes = null;
        this.id = id;
        this.viewClass = viewClass;
    }

    public AndroidLayoutControl(int id, SootClass viewClass, Map additionalAttributes)
    {
        this(id, viewClass);
        this.additionalAttributes = additionalAttributes;
    }

    public int getID()
    {
        return id;
    }

    public SootClass getViewClass()
    {
        return viewClass;
    }

    public void addAdditionalAttribute(String key, String value)
    {
        if(additionalAttributes != null)
            additionalAttributes = new HashMap();
        additionalAttributes.put(key, value);
    }

    public String getClickListener()
    {
        return clickListener;
    }

    public Map getAdditionalAttributes()
    {
        return additionalAttributes;
    }

    void setId(int id)
    {
        this.id = id;
    }

    void handleAttribute(AXmlAttribute attribute, boolean loadOptionalData)
    {
        String attrName = attribute.getName().trim();
        int type = attribute.getType();
        if(attrName.equals("id") && (type == 1 || attribute.getType() == 17))
            id = ((Integer)attribute.getValue()).intValue();
        else
        if(isActionListener(attrName) && type == 3 && (attribute.getValue() instanceof String))
            clickListener = ((String)attribute.getValue()).trim();
        else
        if(loadOptionalData)
        {
            if(additionalAttributes == null)
                additionalAttributes = new HashMap();
            additionalAttributes.put(attrName, attribute.getValue());
        }
    }

    protected boolean isActionListener(String name)
    {
        return name.equals("onClick");
    }

    public String toString()
    {
        return (new StringBuilder()).append(id).append(" - ").append(viewClass).toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (additionalAttributes != null ? additionalAttributes.hashCode() : 0);
        result = 31 * result + (clickListener != null ? clickListener.hashCode() : 0);
        result = 31 * result + id;
        result = 31 * result + (viewClass != null ? viewClass.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AndroidLayoutControl other = (AndroidLayoutControl)obj;
        if(additionalAttributes == null)
        {
            if(other.additionalAttributes != null)
                return false;
        } else
        if(!additionalAttributes.equals(other.additionalAttributes))
            return false;
        if(clickListener == null)
        {
            if(other.clickListener != null)
                return false;
        } else
        if(!clickListener.equals(other.clickListener))
            return false;
        if(id != other.id)
            return false;
        if(viewClass == null)
        {
            if(other.viewClass != null)
                return false;
        } else
        if(!viewClass.equals(other.viewClass))
            return false;
        return true;
    }

    protected int id;
    protected SootClass viewClass;
    protected String clickListener;
    private Map additionalAttributes;
}
