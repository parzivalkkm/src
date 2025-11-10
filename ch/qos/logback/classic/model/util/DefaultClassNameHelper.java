// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultClassNameHelper.java

package ch.qos.logback.classic.model.util;

import ch.qos.logback.classic.model.processor.LogbackClassicDefaultNestedComponentRules;
import ch.qos.logback.core.joran.util.ParentTag_Tag_Class_Tuple;
import ch.qos.logback.core.model.ImplicitModel;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.util.TagUtil;
import java.util.Iterator;
import java.util.List;

public class DefaultClassNameHelper
{

    public DefaultClassNameHelper()
    {
        tupleList = LogbackClassicDefaultNestedComponentRules.TUPLES_LIST;
    }

    public void injectDefaultComponentClasses(Model aModel, Model parent)
    {
        applyInjectionRules(aModel, parent);
        Model sub;
        for(Iterator iterator = aModel.getSubModels().iterator(); iterator.hasNext(); injectDefaultComponentClasses(sub, aModel))
            sub = (Model)iterator.next();

    }

    private void applyInjectionRules(Model aModel, Model parent)
    {
label0:
        {
            if(parent == null)
                return;
            String parentTag = TagUtil.unifiedTag(parent);
            String modelTag = TagUtil.unifiedTag(aModel);
            if(!(aModel instanceof ImplicitModel))
                break label0;
            ImplicitModel implicitModel = (ImplicitModel)aModel;
            String className = implicitModel.getClassName();
            if(className != null && !className.isEmpty())
                break label0;
            Iterator iterator = tupleList.iterator();
            ParentTag_Tag_Class_Tuple ruleTuple;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                ruleTuple = (ParentTag_Tag_Class_Tuple)iterator.next();
            } while(!ruleTuple.parentTag.equals(parentTag) || !ruleTuple.tag.equals(modelTag));
            implicitModel.setClassName(ruleTuple.className);
        }
    }

    List tupleList;
}
