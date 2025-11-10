// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Graph.java

package org.graphstream.graph;

import java.io.IOException;
import org.graphstream.stream.GraphParseException;
import org.graphstream.stream.Pipe;
import org.graphstream.stream.file.FileSink;
import org.graphstream.stream.file.FileSource;
import org.graphstream.ui.view.Viewer;

// Referenced classes of package org.graphstream.graph:
//            Element, Structure, IdAlreadyInUseException, ElementNotFoundException, 
//            EdgeRejectedException, Node, Edge, NodeFactory, 
//            EdgeFactory

public interface Graph
    extends Element, Pipe, Iterable, Structure
{

    public abstract Node getNode(String s);

    public abstract Edge getEdge(String s);

    public abstract NodeFactory nodeFactory();

    public abstract EdgeFactory edgeFactory();

    public abstract boolean isStrict();

    public abstract boolean isAutoCreationEnabled();

    public abstract boolean nullAttributesAreErrors();

    public abstract double getStep();

    public abstract void setNullAttributesAreErrors(boolean flag);

    public abstract void setNodeFactory(NodeFactory nodefactory);

    public abstract void setEdgeFactory(EdgeFactory edgefactory);

    public abstract void setStrict(boolean flag);

    public abstract void setAutoCreate(boolean flag);

    public abstract void clear();

    public abstract Node addNode(String s)
        throws IdAlreadyInUseException;

    public abstract Node removeNode(String s)
        throws ElementNotFoundException;

    public abstract Edge addEdge(String s, String s1, String s2)
        throws IdAlreadyInUseException, ElementNotFoundException, EdgeRejectedException;

    public abstract Edge addEdge(String s, String s1, String s2, boolean flag)
        throws IdAlreadyInUseException, ElementNotFoundException;

    public abstract Edge removeEdge(String s, String s1)
        throws ElementNotFoundException;

    public abstract Edge removeEdge(String s)
        throws ElementNotFoundException;

    public abstract void stepBegins(double d);

    public abstract Iterable attributeSinks();

    public abstract Iterable elementSinks();

    public abstract void read(String s)
        throws IOException, GraphParseException, ElementNotFoundException;

    public abstract void read(FileSource filesource, String s)
        throws IOException, GraphParseException;

    public abstract void write(String s)
        throws IOException;

    public abstract void write(FileSink filesink, String s)
        throws IOException;

    public abstract Viewer display();

    public abstract Viewer display(boolean flag);

    public abstract Node getNode(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge getEdge(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge addEdge(String s, int i, int j)
        throws IndexOutOfBoundsException, IdAlreadyInUseException, EdgeRejectedException;

    public abstract Edge addEdge(String s, int i, int j, boolean flag)
        throws IndexOutOfBoundsException, IdAlreadyInUseException, EdgeRejectedException;

    public abstract Edge addEdge(String s, Node node, Node node1)
        throws IdAlreadyInUseException, EdgeRejectedException;

    public abstract Edge addEdge(String s, Node node, Node node1, boolean flag)
        throws IdAlreadyInUseException, EdgeRejectedException;

    public abstract Edge removeEdge(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge removeEdge(int i, int j)
        throws IndexOutOfBoundsException, ElementNotFoundException;

    public abstract Edge removeEdge(Node node, Node node1)
        throws ElementNotFoundException;

    public abstract Edge removeEdge(Edge edge);

    public abstract Node removeNode(int i)
        throws IndexOutOfBoundsException;

    public abstract Node removeNode(Node node);
}
