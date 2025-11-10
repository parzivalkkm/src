// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkBaseFiltered.java

package org.graphstream.stream.file;

import java.util.ArrayList;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public abstract class FileSinkBaseFiltered extends FileSinkBase
{

    public FileSinkBaseFiltered()
    {
        noFilterGraphAttributeAdded = true;
        noFilterGraphAttributeChanged = true;
        noFilterGraphAttributeRemoved = true;
        noFilterNodeAttributeAdded = true;
        noFilterNodeAttributeChanged = true;
        noFilterNodeAttributeRemoved = true;
        noFilterNodeAdded = true;
        noFilterNodeRemoved = true;
        noFilterEdgeAttributeAdded = true;
        noFilterEdgeAttributeChanged = true;
        noFilterEdgeAttributeRemoved = true;
        noFilterEdgeAdded = true;
        noFilterEdgeRemoved = true;
        noFilterGraphCleared = true;
        noFilterStepBegins = true;
        graphAttributesFiltered = new ArrayList();
        nodeAttributesFiltered = new ArrayList();
        edgeAttributesFiltered = new ArrayList();
    }

    public ArrayList getGraphAttributesFiltered()
    {
        return graphAttributesFiltered;
    }

    public void setGraphAttributesFiltered(ArrayList graphAttributesFiltered)
    {
        this.graphAttributesFiltered = graphAttributesFiltered;
    }

    public boolean addGraphAttributeFiltered(String attr)
    {
        return graphAttributesFiltered.add(attr);
    }

    public boolean removeGraphAttributeFilter(String attr)
    {
        return graphAttributesFiltered.remove(attr);
    }

    public ArrayList getNodeAttributesFiltered()
    {
        return graphAttributesFiltered;
    }

    public void setNodeAttributesFiltered(ArrayList nodeAttributesFiltered)
    {
        this.nodeAttributesFiltered = nodeAttributesFiltered;
    }

    public boolean addNodeAttributeFiltered(String attr)
    {
        return nodeAttributesFiltered.add(attr);
    }

    public boolean removeNodeAttributeFilter(String attr)
    {
        return nodeAttributesFiltered.remove(attr);
    }

    public ArrayList getEdgeAttributesFiltered()
    {
        return edgeAttributesFiltered;
    }

    public void setEdgeAttributesFiltered(ArrayList edgeAttributesFiltered)
    {
        this.edgeAttributesFiltered = edgeAttributesFiltered;
    }

    public boolean addEdgeAttributeFiltered(String attr)
    {
        return edgeAttributesFiltered.add(attr);
    }

    public boolean removeEdgeAttributeFilter(String attr)
    {
        return edgeAttributesFiltered.remove(attr);
    }

    public boolean isNoFilterGraphAttributeAdded()
    {
        return noFilterGraphAttributeAdded;
    }

    public void setNoFilterGraphAttributeAdded(boolean noFilterGraphAttributeAdded)
    {
        this.noFilterGraphAttributeAdded = noFilterGraphAttributeAdded;
    }

    public boolean isNoFilterGraphAttributeChanged()
    {
        return noFilterGraphAttributeChanged;
    }

    public void setNoFilterGraphAttributeChanged(boolean noFilterGraphAttributeChanged)
    {
        this.noFilterGraphAttributeChanged = noFilterGraphAttributeChanged;
    }

    public boolean isNoFilterGraphAttributeRemoved()
    {
        return noFilterGraphAttributeRemoved;
    }

    public void setNoFilterGraphAttributeRemoved(boolean noFilterGraphAttributeRemoved)
    {
        this.noFilterGraphAttributeRemoved = noFilterGraphAttributeRemoved;
    }

    public boolean isNoFilterNodeAttributeAdded()
    {
        return noFilterNodeAttributeAdded;
    }

    public void setNoFilterNodeAttributeAdded(boolean noFilterNodeAttributeAdded)
    {
        this.noFilterNodeAttributeAdded = noFilterNodeAttributeAdded;
    }

    public boolean isNoFilterNodeAttributeChanged()
    {
        return noFilterNodeAttributeChanged;
    }

    public void setNoFilterNodeAttributeChanged(boolean noFilterNodeAttributeChanged)
    {
        this.noFilterNodeAttributeChanged = noFilterNodeAttributeChanged;
    }

    public boolean isNoFilterNodeAttributeRemoved()
    {
        return noFilterNodeAttributeRemoved;
    }

    public void setNoFilterNodeAttributeRemoved(boolean noFilterNodeAttributeRemoved)
    {
        this.noFilterNodeAttributeRemoved = noFilterNodeAttributeRemoved;
    }

    public boolean isNoFilterNodeAdded()
    {
        return noFilterNodeAdded;
    }

    public void setNoFilterNodeAdded(boolean noFilterNodeAdded)
    {
        this.noFilterNodeAdded = noFilterNodeAdded;
    }

    public boolean isNoFilterNodeRemoved()
    {
        return noFilterNodeRemoved;
    }

    public void setNoFilterNodeRemoved(boolean noFilterNodeRemoved)
    {
        this.noFilterNodeRemoved = noFilterNodeRemoved;
    }

    public boolean isNoFilterEdgeAttributeAdded()
    {
        return noFilterEdgeAttributeAdded;
    }

    public void setNoFilterEdgeAttributeAdded(boolean noFilterEdgeAttributeAdded)
    {
        this.noFilterEdgeAttributeAdded = noFilterEdgeAttributeAdded;
    }

    public boolean isNoFilterEdgeAttributeChanged()
    {
        return noFilterEdgeAttributeChanged;
    }

    public void setNoFilterEdgeAttributeChanged(boolean noFilterEdgeAttributeChanged)
    {
        this.noFilterEdgeAttributeChanged = noFilterEdgeAttributeChanged;
    }

    public boolean isNoFilterEdgeAttributeRemoved()
    {
        return noFilterEdgeAttributeRemoved;
    }

    public void setNoFilterEdgeAttributeRemoved(boolean noFilterEdgeAttributeRemoved)
    {
        this.noFilterEdgeAttributeRemoved = noFilterEdgeAttributeRemoved;
    }

    public boolean isNoFilterEdgeAdded()
    {
        return noFilterEdgeAdded;
    }

    public void setNoFilterEdgeAdded(boolean noFilterEdgeAdded)
    {
        this.noFilterEdgeAdded = noFilterEdgeAdded;
    }

    public boolean isNoFilterEdgeRemoved()
    {
        return noFilterEdgeRemoved;
    }

    public void setNoFilterEdgeRemoved(boolean noFilterEdgeRemoved)
    {
        this.noFilterEdgeRemoved = noFilterEdgeRemoved;
    }

    public boolean isNoFilterGraphCleared()
    {
        return noFilterGraphCleared;
    }

    public void setNoFilterGraphCleared(boolean noFilterGraphCleared)
    {
        this.noFilterGraphCleared = noFilterGraphCleared;
    }

    public boolean isNoFilterStepBegins()
    {
        return noFilterStepBegins;
    }

    public void setNoFilterStepBegins(boolean noFilterStepBegins)
    {
        this.noFilterStepBegins = noFilterStepBegins;
    }

    protected boolean noFilterGraphAttributeAdded;
    protected boolean noFilterGraphAttributeChanged;
    protected boolean noFilterGraphAttributeRemoved;
    protected boolean noFilterNodeAttributeAdded;
    protected boolean noFilterNodeAttributeChanged;
    protected boolean noFilterNodeAttributeRemoved;
    protected boolean noFilterNodeAdded;
    protected boolean noFilterNodeRemoved;
    protected boolean noFilterEdgeAttributeAdded;
    protected boolean noFilterEdgeAttributeChanged;
    protected boolean noFilterEdgeAttributeRemoved;
    protected boolean noFilterEdgeAdded;
    protected boolean noFilterEdgeRemoved;
    protected boolean noFilterGraphCleared;
    protected boolean noFilterStepBegins;
    protected ArrayList graphAttributesFiltered;
    protected ArrayList nodeAttributesFiltered;
    protected ArrayList edgeAttributesFiltered;
}
