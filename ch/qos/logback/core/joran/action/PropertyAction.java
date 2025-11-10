// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.PropertyModel;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, Action

public class PropertyAction extends BaseModelAction
{

    public PropertyAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpretationContext, String localName, Attributes attributes)
    {
        if("substitutionProperty".equals(localName))
            addWarn("[substitutionProperty] element has been deprecated. Please use the [variable] element instead.");
        return true;
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        PropertyModel propertyModel = new PropertyModel();
        propertyModel.setName(attributes.getValue("name"));
        propertyModel.setValue(attributes.getValue("value"));
        propertyModel.setScopeStr(attributes.getValue("scope"));
        propertyModel.setFile(attributes.getValue("file"));
        propertyModel.setResource(attributes.getValue("resource"));
        return propertyModel;
    }

    static final String RESOURCE_ATTRIBUTE = "resource";
}
