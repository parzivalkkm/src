// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBinaryAndroidComponent.java

package soot.jimple.infoflow.android.manifest.binary;

import java.util.*;
import pxb.android.axml.AxmlVisitor;
import soot.jimple.infoflow.android.axml.AXmlAttribute;
import soot.jimple.infoflow.android.axml.AXmlNode;
import soot.jimple.infoflow.android.manifest.BaseProcessManifest;
import soot.jimple.infoflow.android.manifest.IAndroidComponent;
import soot.jimple.infoflow.util.SystemClassHandler;

public abstract class AbstractBinaryAndroidComponent
    implements IAndroidComponent
{

    protected AbstractBinaryAndroidComponent(AXmlNode node, BaseProcessManifest manifest)
    {
        this.node = node;
        this.manifest = manifest;
        AXmlAttribute attrEnabled = node.getAttribute("enabled");
        enabled = attrEnabled == null || !attrEnabled.getValue().equals(Boolean.FALSE);
        loadIntentFilters();
        AXmlAttribute attrExported = node.getAttribute("exported");
        if(attrExported == null)
            exported = getExportedDefault();
        else
            exported = !attrExported.getValue().equals(Boolean.FALSE);
    }

    protected void loadIntentFilters()
    {
    }

    protected boolean getExportedDefault()
    {
        return false;
    }

    public AXmlNode getAXmlNode()
    {
        return node;
    }

    public boolean isEnabled()
    {
        return enabled;
    }

    public boolean isExported()
    {
        return exported;
    }

    public String getNameString()
    {
        AXmlAttribute attr = node.getAttribute("name");
        if(attr != null)
            return manifest.expandClassName((String)attr.getValue());
        for(Iterator iterator = node.getAttributes().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry a = (java.util.Map.Entry)iterator.next();
            AXmlAttribute attrValue = (AXmlAttribute)a.getValue();
            if(attrValue != null)
            {
                String attrValueName = attrValue.getName();
                if((attrValueName == null || attrValueName.isEmpty()) && attrValue.getType() == 3)
                {
                    String name = (String)attrValue.getValue();
                    if(isValidComponentName(name))
                    {
                        String expandedName = manifest.expandClassName(name);
                        if(!SystemClassHandler.v().isClassInSystemPackage(expandedName))
                            return expandedName;
                    }
                }
            }
        }

        return null;
    }

    private boolean isValidComponentName(String name)
    {
        if(name == null || name.isEmpty())
            return false;
        if(name.equals("true") || name.equals("false"))
            return false;
        if(Character.isDigit(name.charAt(0)))
            return false;
        return name.startsWith(".");
    }

    protected final AXmlNode node;
    protected final BaseProcessManifest manifest;
    protected boolean enabled;
    protected boolean exported;
}
