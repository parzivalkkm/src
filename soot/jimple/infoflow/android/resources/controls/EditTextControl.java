// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EditTextControl.java

package soot.jimple.infoflow.android.resources.controls;

import java.util.*;
import pxb.android.axml.AxmlVisitor;
import soot.SootClass;
import soot.jimple.infoflow.android.axml.AXmlAttribute;
import soot.jimple.infoflow.android.axml.flags.InputType;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

// Referenced classes of package soot.jimple.infoflow.android.resources.controls:
//            AndroidLayoutControl

public class EditTextControl extends AndroidLayoutControl
{

    EditTextControl(SootClass viewClass)
    {
        super(viewClass);
    }

    public EditTextControl(int id, SootClass viewClass)
    {
        super(id, viewClass);
    }

    public EditTextControl(int id, SootClass viewClass, Map additionalAttributes)
    {
        super(id, viewClass, additionalAttributes);
    }

    void setInputType(int inputType)
    {
        this.inputType = inputType;
        inputTypeFlags = InputType.getFlags(inputType);
    }

    public int getInputType()
    {
        return inputType;
    }

    public transient boolean satisfiesInputType(int type[])
    {
        if(inputTypeFlags == null)
            return false;
        int ai[] = type;
        int j = ai.length;
        for(int k = 0; k < j; k++)
        {
            int i = ai[k];
            if(!inputTypeFlags.contains(Integer.valueOf(i)))
                return false;
        }

        return true;
    }

    public String getText()
    {
        return text;
    }

    protected void handleAttribute(AXmlAttribute attribute, boolean loadOptionalData)
    {
        String attrName = attribute.getName().trim();
        int type = attribute.getType();
        if(attrName.equals("inputType") && type == 17)
            setInputType(((Integer)attribute.getValue()).intValue());
        else
        if(attrName.equals("password"))
        {
            if(type == 17)
                isPassword = ((Integer)attribute.getValue()).intValue() != 0;
            else
            if(type == 18)
                isPassword = ((Boolean)attribute.getValue()).booleanValue();
            else
                throw new RuntimeException("Unknown representation of boolean data type");
        } else
        if(loadOptionalData && type == 3 && attrName.equals("text"))
            text = (String)attribute.getValue();
        else
            super.handleAttribute(attribute, loadOptionalData);
    }

    public boolean isSensitive()
    {
        if(isPassword)
            return true;
        if(satisfiesInputType(new int[] {
    InputType.numberPassword
}))
            return true;
        if(satisfiesInputType(new int[] {
    InputType.textVisiblePassword
}))
            return true;
        if(satisfiesInputType(new int[] {
    InputType.textWebPassword
}))
            return true;
        return satisfiesInputType(new int[] {
            InputType.textPassword
        });
    }

    public ISourceSinkDefinition getSourceDefinition()
    {
        return isSensitive() ? UI_PASSWORD_SOURCE_DEF : UI_ELEMENT_SOURCE_DEF;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + inputType;
        result = 31 * result + (isPassword ? 1231 : '\u04D5');
        result = 31 * result + (text != null ? text.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        EditTextControl other = (EditTextControl)obj;
        if(inputType != other.inputType)
            return false;
        if(isPassword != other.isPassword)
            return false;
        if(text == null)
        {
            if(other.text != null)
                return false;
        } else
        if(!text.equals(other.text))
            return false;
        return true;
    }

    protected static final ISourceSinkDefinition UI_PASSWORD_SOURCE_DEF;
    protected static final ISourceSinkDefinition UI_ELEMENT_SOURCE_DEF;
    private int inputType;
    private boolean isPassword;
    private String text;
    private Collection inputTypeFlags;

    static 
    {
        UI_PASSWORD_SOURCE_DEF = new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.fromPathElements("android.widget.TextView", Collections.singletonList("content"), Collections.singletonList("android.text.Editable"), SourceSinkType.Source)), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
        UI_ELEMENT_SOURCE_DEF = new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.fromPathElements("android.widget.TextView", Collections.singletonList("content"), Collections.singletonList("android.text.Editable"), SourceSinkType.Source)), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
        UI_PASSWORD_SOURCE_DEF.setCategory(new ISourceSinkCategory() {

            public String getHumanReadableDescription()
            {
                return "Password Input";
            }

            public String toString()
            {
                return "Password Input";
            }

            public String getID()
            {
                return "PASSWORD";
            }

        }
);
        UI_ELEMENT_SOURCE_DEF.setCategory(new ISourceSinkCategory() {

            public String getHumanReadableDescription()
            {
                return "UI Element";
            }

            public String toString()
            {
                return "UI Element";
            }

            public String getID()
            {
                return "UIELEMENT";
            }

        }
);
    }
}
