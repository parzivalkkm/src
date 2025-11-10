// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryAndroidApplication.java

package soot.jimple.infoflow.android.manifest.binary;

import soot.jimple.infoflow.android.axml.AXmlAttribute;
import soot.jimple.infoflow.android.axml.AXmlNode;
import soot.jimple.infoflow.android.manifest.BaseProcessManifest;
import soot.jimple.infoflow.android.manifest.IAndroidApplication;
import soot.jimple.infoflow.android.resources.ARSCFileParser;

public class BinaryAndroidApplication
    implements IAndroidApplication
{

    public BinaryAndroidApplication(AXmlNode node, BaseProcessManifest manifest)
    {
        this.node = node;
        this.manifest = manifest;
        AXmlAttribute attrEnabled = node.getAttribute("enabled");
        enabled = attrEnabled == null || !attrEnabled.getValue().equals(Boolean.FALSE);
        AXmlAttribute attrDebuggable = node.getAttribute("debuggable");
        debuggable = attrDebuggable != null && attrDebuggable.getValue().equals(Boolean.TRUE);
        AXmlAttribute attrAllowBackup = node.getAttribute("allowBackup");
        allowBackup = attrAllowBackup != null && attrAllowBackup.getValue().equals(Boolean.TRUE);
        AXmlAttribute attrCleartextTraffic = node.getAttribute("usesCleartextTraffic");
        if(attrCleartextTraffic != null)
            usesCleartextTraffic = Boolean.valueOf(attrCleartextTraffic.getValue().equals(Boolean.TRUE));
        name = loadApplicationName();
    }

    public boolean isEnabled()
    {
        return enabled;
    }

    private String loadApplicationName()
    {
        AXmlAttribute attr = node.getAttribute("name");
        if(attr != null)
        {
            Object value = attr.getValue();
            if(value != null)
            {
                if(value instanceof String)
                    return manifest.expandClassName((String)attr.getValue());
                if(value instanceof Integer)
                {
                    soot.jimple.infoflow.android.resources.ARSCFileParser.AbstractResource res = manifest.getArscParser().findResource(((Integer)attr.getValue()).intValue());
                    if(res instanceof soot.jimple.infoflow.android.resources.ARSCFileParser.StringResource)
                    {
                        soot.jimple.infoflow.android.resources.ARSCFileParser.StringResource strRes = (soot.jimple.infoflow.android.resources.ARSCFileParser.StringResource)res;
                        return strRes.getValue();
                    }
                }
            }
        }
        return null;
    }

    public String getName()
    {
        return name;
    }

    public AXmlNode getAXmlNode()
    {
        return node;
    }

    public boolean isDebuggable()
    {
        return debuggable;
    }

    public boolean isAllowBackup()
    {
        return allowBackup;
    }

    public Boolean isUsesCleartextTraffic()
    {
        return usesCleartextTraffic;
    }

    protected final AXmlNode node;
    protected final BaseProcessManifest manifest;
    protected boolean enabled;
    protected boolean debuggable;
    protected boolean allowBackup;
    protected String name;
    protected Boolean usesCleartextTraffic;
}
