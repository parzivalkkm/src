// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescriptionModel.java

package org.jfree.xml.generator.model;

import java.util.ArrayList;
import java.util.HashMap;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.generator.model:
//            MappingModel, ClassDescription, Comments

public class DescriptionModel
{

    public DescriptionModel()
    {
        classes = new ArrayList();
        classesMap = new HashMap();
        mappingModel = new MappingModel();
        sources = new ArrayList();
        includeComments = new HashMap();
    }

    public void addClassDescription(ClassDescription cd)
    {
        classesMap.put(cd.getObjectClass(), cd);
        if(!classes.contains(cd))
            classes.add(cd);
    }

    public void removeClassDescription(ClassDescription cd)
    {
        classesMap.remove(cd.getObjectClass());
        classes.remove(cd);
    }

    public ClassDescription get(int index)
    {
        return (ClassDescription)classes.get(index);
    }

    public ClassDescription get(Class key)
    {
        return (ClassDescription)classesMap.get(key);
    }

    public int size()
    {
        return classes.size();
    }

    public MappingModel getMappingModel()
    {
        return mappingModel;
    }

    public void addSource(String source)
    {
        sources.add(source);
    }

    public String[] getSources()
    {
        return (String[])(String[])sources.toArray(new String[sources.size()]);
    }

    public void prune()
    {
        ClassDescription cds[] = (ClassDescription[])(ClassDescription[])classes.toArray(new ClassDescription[0]);
        for(int i = 0; i < cds.length; i++)
            if(cds[i].isUndefined())
            {
                removeClassDescription(cds[i]);
                Log.debug("Pruned: " + cds[i].getName());
            }

    }

    public void addIncludeComment(String source, Comments comments)
    {
        includeComments.put(source, comments);
    }

    public Comments getIncludeComment(String source)
    {
        return (Comments)includeComments.get(source);
    }

    public Comments getModelComments()
    {
        return modelComments;
    }

    public void setModelComments(Comments modelComments)
    {
        Log.debug("Model: Comment set: " + modelComments);
        this.modelComments = modelComments;
    }

    private ArrayList sources;
    private ArrayList classes;
    private HashMap classesMap;
    private MappingModel mappingModel;
    private Comments modelComments;
    private HashMap includeComments;
}
