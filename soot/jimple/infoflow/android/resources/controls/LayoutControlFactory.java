// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayoutControlFactory.java

package soot.jimple.infoflow.android.resources.controls;

import java.util.*;
import soot.*;
import soot.jimple.infoflow.android.axml.AXmlAttribute;
import soot.jimple.infoflow.android.axml.AXmlNode;

// Referenced classes of package soot.jimple.infoflow.android.resources.controls:
//            EditTextControl, GenericLayoutControl, AndroidLayoutControl

public class LayoutControlFactory
{

    public LayoutControlFactory()
    {
        loadAdditionalAttributes = false;
        scEditText = null;
    }

    public AndroidLayoutControl createLayoutControl(String layoutFile, SootClass layoutClass, AXmlNode node)
    {
        if(scEditText == null)
            scEditText = Scene.v().getSootClassUnsafe("android.widget.EditText");
        AndroidLayoutControl lc = createLayoutControl(layoutClass);
        applyAttributes(node, lc);
        return lc;
    }

    protected void applyAttributes(AXmlNode node, AndroidLayoutControl lc)
    {
        Map attributes = node.getAttributes();
        Iterator iterator = attributes.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            if(entry.getKey() != null)
            {
                String attrName = ((String)entry.getKey()).trim();
                AXmlAttribute attr = (AXmlAttribute)entry.getValue();
                if(!attrName.isEmpty() && isAndroidNamespace(attr.getNamespace()))
                    lc.handleAttribute(attr, loadAdditionalAttributes);
            }
        } while(true);
    }

    protected AndroidLayoutControl createLayoutControl(SootClass layoutClass)
    {
        if(scEditText != null && Scene.v().getFastHierarchy().canStoreType(layoutClass.getType(), scEditText.getType()))
            return new EditTextControl(layoutClass);
        else
            return new GenericLayoutControl(layoutClass);
    }

    public void setLoadAdditionalAttributes(boolean loadAdditionalAttributes)
    {
        this.loadAdditionalAttributes = loadAdditionalAttributes;
    }

    protected boolean isAndroidNamespace(String ns)
    {
        if(ns == null)
            return false;
        ns = ns.trim();
        if(ns.startsWith("*"))
            ns = ns.substring(1);
        return ns.equals("http://schemas.android.com/apk/res/android");
    }

    private boolean loadAdditionalAttributes;
    private SootClass scEditText;
}
