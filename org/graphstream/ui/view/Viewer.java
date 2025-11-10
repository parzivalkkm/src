// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Viewer.java

package org.graphstream.ui.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.AccessControlException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Timer;
import org.graphstream.graph.*;
import org.graphstream.stream.ProxyPipe;
import org.graphstream.stream.Source;
import org.graphstream.stream.thread.ThreadProxyPipe;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.layout.*;
import org.graphstream.ui.swingViewer.*;
import org.graphstream.ui.swingViewer.basicRenderer.SwingBasicGraphRenderer;

// Referenced classes of package org.graphstream.ui.view:
//            View, ViewerPipe, Camera

public class Viewer
    implements ActionListener
{
    public static final class ThreadingModel extends Enum
    {

        public static ThreadingModel[] values()
        {
            return (ThreadingModel[])$VALUES.clone();
        }

        public static ThreadingModel valueOf(String name)
        {
            return (ThreadingModel)Enum.valueOf(org/graphstream/ui/view/Viewer$ThreadingModel, name);
        }

        public static final ThreadingModel GRAPH_IN_GUI_THREAD;
        public static final ThreadingModel GRAPH_IN_ANOTHER_THREAD;
        public static final ThreadingModel GRAPH_ON_NETWORK;
        private static final ThreadingModel $VALUES[];

        static 
        {
            GRAPH_IN_GUI_THREAD = new ThreadingModel("GRAPH_IN_GUI_THREAD", 0);
            GRAPH_IN_ANOTHER_THREAD = new ThreadingModel("GRAPH_IN_ANOTHER_THREAD", 1);
            GRAPH_ON_NETWORK = new ThreadingModel("GRAPH_ON_NETWORK", 2);
            $VALUES = (new ThreadingModel[] {
                GRAPH_IN_GUI_THREAD, GRAPH_IN_ANOTHER_THREAD, GRAPH_ON_NETWORK
            });
        }

        private ThreadingModel(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class CloseFramePolicy extends Enum
    {

        public static CloseFramePolicy[] values()
        {
            return (CloseFramePolicy[])$VALUES.clone();
        }

        public static CloseFramePolicy valueOf(String name)
        {
            return (CloseFramePolicy)Enum.valueOf(org/graphstream/ui/view/Viewer$CloseFramePolicy, name);
        }

        public static final CloseFramePolicy CLOSE_VIEWER;
        public static final CloseFramePolicy HIDE_ONLY;
        public static final CloseFramePolicy EXIT;
        private static final CloseFramePolicy $VALUES[];

        static 
        {
            CLOSE_VIEWER = new CloseFramePolicy("CLOSE_VIEWER", 0);
            HIDE_ONLY = new CloseFramePolicy("HIDE_ONLY", 1);
            EXIT = new CloseFramePolicy("EXIT", 2);
            $VALUES = (new CloseFramePolicy[] {
                CLOSE_VIEWER, HIDE_ONLY, EXIT
            });
        }

        private CloseFramePolicy(String s, int i)
        {
            super(s, i);
        }
    }


    public Viewer(ProxyPipe source)
    {
        graphInAnotherThread = true;
        delay = 40;
        views = new TreeMap();
        closeFramePolicy = CloseFramePolicy.EXIT;
        optLayout = null;
        layoutPipeIn = null;
        graphInAnotherThread = true;
        init(new GraphicGraph(newGGId()), source, (Source)null);
    }

    public Viewer(GraphicGraph graph)
    {
        graphInAnotherThread = true;
        delay = 40;
        views = new TreeMap();
        closeFramePolicy = CloseFramePolicy.EXIT;
        optLayout = null;
        layoutPipeIn = null;
        graphInAnotherThread = false;
        init(graph, (ProxyPipe)null, (Source)null);
    }

    public Viewer(Graph graph, ThreadingModel threadingModel)
    {
        graphInAnotherThread = true;
        delay = 40;
        views = new TreeMap();
        closeFramePolicy = CloseFramePolicy.EXIT;
        optLayout = null;
        layoutPipeIn = null;
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$view$Viewer$ThreadingModel[];

            static 
            {
                $SwitchMap$org$graphstream$ui$view$Viewer$ThreadingModel = new int[ThreadingModel.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$ThreadingModel[ThreadingModel.GRAPH_IN_GUI_THREAD.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$ThreadingModel[ThreadingModel.GRAPH_IN_ANOTHER_THREAD.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$ThreadingModel[ThreadingModel.GRAPH_ON_NETWORK.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.view.Viewer.ThreadingModel[threadingModel.ordinal()])
        {
        case 1: // '\001'
            graphInAnotherThread = false;
            init(new GraphicGraph(newGGId()), (ProxyPipe)null, graph);
            enableXYZfeedback(true);
            break;

        case 2: // '\002'
            graphInAnotherThread = true;
            ThreadProxyPipe tpp = new ThreadProxyPipe();
            tpp.init(graph, true);
            init(new GraphicGraph(newGGId()), tpp, (Source)null);
            enableXYZfeedback(false);
            break;

        case 3: // '\003'
            throw new RuntimeException("TO DO, sorry !:-)");
        }
    }

    protected String newGGId()
    {
        return String.format("GraphicGraph_%d", new Object[] {
            Integer.valueOf((int)(Math.random() * 10000D))
        });
    }

    protected void init(GraphicGraph graph, ProxyPipe ppipe, Source source)
    {
        this.graph = graph;
        pumpPipe = ppipe;
        sourceInSameThread = source;
        timer = new Timer(delay, this);
        if(!$assertionsDisabled && (ppipe == null || source != null) && (ppipe != null || source == null))
            throw new AssertionError();
        if(pumpPipe != null)
            pumpPipe.addSink(graph);
        if(sourceInSameThread != null)
        {
            if(source instanceof Graph)
                replayGraph((Graph)source);
            sourceInSameThread.addSink(graph);
        }
        timer.setCoalesce(true);
        timer.setRepeats(true);
        timer.start();
    }

    public void close()
    {
        synchronized(views)
        {
            disableAutoLayout();
            View view;
            for(Iterator i$ = views.values().iterator(); i$.hasNext(); view.close(graph))
                view = (View)i$.next();

            timer.stop();
            timer.removeActionListener(this);
            if(pumpPipe != null)
                pumpPipe.removeSink(graph);
            if(sourceInSameThread != null)
                sourceInSameThread.removeSink(graph);
            graph = null;
            pumpPipe = null;
            sourceInSameThread = null;
            timer = null;
        }
    }

    public static GraphRenderer newGraphRenderer()
    {
        String rendererClassName;
        try
        {
            rendererClassName = System.getProperty("gs.ui.renderer");
            if(rendererClassName != null)
                logger.warning("\"gs.ui.renderer\" is deprecated, use \"org.graphstream.ui.renderer\" instead.");
            else
                rendererClassName = System.getProperty("org.graphstream.ui.renderer");
        }
        catch(AccessControlException e)
        {
            rendererClassName = null;
        }
        if(rendererClassName == null)
            return new SwingBasicGraphRenderer();
        Object object;
        Class c = Class.forName(rendererClassName);
        object = c.newInstance();
        if(object instanceof GraphRenderer)
            return (GraphRenderer)object;
        try
        {
            logger.warning(String.format("Class '%s' is not a 'GraphRenderer'.", new Object[] {
                object
            }));
        }
        catch(Exception e)
        {
            logger.log(Level.WARNING, "Cannot create graph renderer.", e);
        }
        return new SwingBasicGraphRenderer();
    }

    public CloseFramePolicy getCloseFramePolicy()
    {
        return closeFramePolicy;
    }

    public ProxyPipe newThreadProxyOnGraphicGraph()
    {
        ThreadProxyPipe tpp = new ThreadProxyPipe();
        tpp.init(graph);
        return tpp;
    }

    public ViewerPipe newViewerPipe()
    {
        ThreadProxyPipe tpp = new ThreadProxyPipe();
        tpp.init(graph, false);
        enableXYZfeedback(true);
        return new ViewerPipe(String.format("viewer_%d", new Object[] {
            Integer.valueOf((int)(Math.random() * 10000D))
        }), tpp);
    }

    public GraphicGraph getGraphicGraph()
    {
        return graph;
    }

    public View getView(String id)
    {
        Map map = views;
        JVM INSTR monitorenter ;
        return (View)views.get(id);
        Exception exception;
        exception;
        throw exception;
    }

    public ViewPanel getDefaultView()
    {
        return (DefaultView)getView(DEFAULT_VIEW_ID);
    }

    public ViewPanel addDefaultView(boolean openInAFrame)
    {
        Map map = views;
        JVM INSTR monitorenter ;
        DefaultView view = new DefaultView(this, DEFAULT_VIEW_ID, newGraphRenderer());
        addView(view);
        if(openInAFrame)
            view.openInAFrame(true);
        return view;
        Exception exception;
        exception;
        throw exception;
    }

    public View addView(View view)
    {
        Map map = views;
        JVM INSTR monitorenter ;
        View old = (View)views.put(view.getId(), view);
        if(old != null && old != view)
            old.close(graph);
        return old;
        Exception exception;
        exception;
        throw exception;
    }

    public ViewPanel addView(String id, GraphRenderer renderer)
    {
        return addView(id, renderer, true);
    }

    public ViewPanel addView(String id, GraphRenderer renderer, boolean openInAFrame)
    {
        Map map = views;
        JVM INSTR monitorenter ;
        DefaultView view = new DefaultView(this, id, renderer);
        addView(((View) (view)));
        if(openInAFrame)
            view.openInAFrame(true);
        return view;
        Exception exception;
        exception;
        throw exception;
    }

    public void removeView(String id)
    {
        synchronized(views)
        {
            views.remove(id);
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        synchronized(views)
        {
            if(pumpPipe != null)
                pumpPipe.pump();
            if(layoutPipeIn != null)
                layoutPipeIn.pump();
            boolean changed = graph.graphChangedFlag();
            if(changed)
            {
                computeGraphMetrics();
                View view;
                for(Iterator i$ = views.values().iterator(); i$.hasNext(); view.display(graph, changed))
                    view = (View)i$.next();

            }
            graph.resetGraphChangedFlag();
        }
    }

    protected void computeGraphMetrics()
    {
        graph.computeBounds();
        synchronized(views)
        {
            Point3 lo = graph.getMinPos();
            Point3 hi = graph.getMaxPos();
            Iterator i$ = views.values().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                View view = (View)i$.next();
                Camera camera = view.getCamera();
                if(camera != null)
                    camera.setBounds(lo.x, lo.y, lo.z, hi.x, hi.y, hi.z);
            } while(true);
        }
    }

    public void setCloseFramePolicy(CloseFramePolicy policy)
    {
        synchronized(views)
        {
            closeFramePolicy = policy;
        }
    }

    public void enableXYZfeedback(boolean on)
    {
        synchronized(views)
        {
            graph.feedbackXYZ(on);
        }
    }

    public void enableAutoLayout()
    {
        enableAutoLayout(Layouts.newLayoutAlgorithm());
    }

    public void enableAutoLayout(Layout layoutAlgorithm)
    {
        synchronized(views)
        {
            if(optLayout == null)
            {
                optLayout = new LayoutRunner(graph, layoutAlgorithm, true, false);
                graph.replay();
                layoutPipeIn = optLayout.newLayoutPipe();
                layoutPipeIn.addAttributeSink(graph);
            }
        }
    }

    public void disableAutoLayout()
    {
        synchronized(views)
        {
            if(optLayout != null)
            {
                ((ThreadProxyPipe)layoutPipeIn).unregisterFromSource();
                layoutPipeIn.removeSink(graph);
                layoutPipeIn = null;
                optLayout.release();
                optLayout = null;
            }
        }
    }

    protected void replayGraph(Graph graph)
    {
        Iterator i$;
        if(graph.getAttributeKeySet() != null)
        {
            String key;
            for(i$ = graph.getAttributeKeySet().iterator(); i$.hasNext(); this.graph.addAttribute(key, new Object[] {
    graph.getAttribute(key)
}))
                key = (String)i$.next();

        }
        i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            Node n = this.graph.addNode(node.getId());
            if(node.getAttributeKeySet() != null)
            {
                Iterator i$ = node.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    n.addAttribute(key, new Object[] {
                        node.getAttribute(key)
                    });
                }
            }
        } while(true);
        i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            Edge e = this.graph.addEdge(edge.getId(), edge.getSourceNode().getId(), edge.getTargetNode().getId(), edge.isDirected());
            if(edge.getAttributeKeySet() != null)
            {
                Iterator i$ = edge.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    e.addAttribute(key, new Object[] {
                        edge.getAttribute(key)
                    });
                }
            }
        } while(true);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/view/Viewer.getName());
    public static String DEFAULT_VIEW_ID = "defaultView";
    protected boolean graphInAnotherThread;
    protected GraphicGraph graph;
    protected ProxyPipe pumpPipe;
    protected Source sourceInSameThread;
    protected Timer timer;
    protected int delay;
    protected final Map views;
    protected CloseFramePolicy closeFramePolicy;
    protected LayoutRunner optLayout;
    protected ProxyPipe layoutPipeIn;
    static final boolean $assertionsDisabled = !org/graphstream/ui/view/Viewer.desiredAssertionStatus();

}
