// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   J2DGraphRenderer.scala

package org.graphstream.ui.j2dviewer;

import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import org.graphstream.graph.Element;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.j2dviewer.renderer.GraphBackgroundRenderer;
import org.graphstream.ui.j2dviewer.renderer.JComponentRenderer;
import org.graphstream.ui.j2dviewer.renderer.SelectionRenderer;
import org.graphstream.ui.j2dviewer.renderer.StyleRenderer;
import org.graphstream.ui.j2dviewer.renderer.StyleRenderer$;
import org.graphstream.ui.swingViewer.GraphRenderer;
import org.graphstream.ui.swingViewer.LayerRenderer;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.swingViewer.util.Graphics2DOutput;
import org.graphstream.ui.util.FPSLogger;
import org.graphstream.ui.util.Selection;
import org.graphstream.ui.view.Camera;
import scala.*;
import scala.collection.*;
import scala.collection.convert.WrapAsScala;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.Set;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer:
//            J2DGraphRenderer$, BackendJ2D, Camera, Backend

public class J2DGraphRenderer
    implements GraphRenderer, StyleGroupListener
{

    public static String DEFAULT_RENDERER()
    {
        return J2DGraphRenderer$.MODULE$.DEFAULT_RENDERER();
    }

    public org.graphstream.ui.j2dviewer.Camera camera()
    {
        return camera;
    }

    public void camera_$eq(org.graphstream.ui.j2dviewer.Camera x$1)
    {
        camera = x$1;
    }

    public GraphicGraph graph()
    {
        return graph;
    }

    public void graph_$eq(GraphicGraph x$1)
    {
        graph = x$1;
    }

    public Selection selection()
    {
        return selection;
    }

    public LayerRenderer backRenderer()
    {
        return backRenderer;
    }

    public void backRenderer_$eq(LayerRenderer x$1)
    {
        backRenderer = x$1;
    }

    public LayerRenderer foreRenderer()
    {
        return foreRenderer;
    }

    public void foreRenderer_$eq(LayerRenderer x$1)
    {
        foreRenderer = x$1;
    }

    public Backend backend()
    {
        return backend;
    }

    public void backend_$eq(Backend x$1)
    {
        backend = x$1;
    }

    public FPSLogger fpsLogger()
    {
        return fpsLogger;
    }

    public void fpsLogger_$eq(FPSLogger x$1)
    {
        fpsLogger = x$1;
    }

    public void open(GraphicGraph graph, Container drawingSurface)
    {
        if(graph() == null)
        {
            graph_$eq(graph);
            backend_$eq(new BackendJ2D());
            camera_$eq(new org.graphstream.ui.j2dviewer.Camera(graph));
            graph.getStyleGroups().addListener(this);
            backend().open(drawingSurface);
            return;
        } else
        {
            throw new RuntimeException("renderer already open, use close() first");
        }
    }

    public void close()
    {
        if(graph() != null)
        {
            if(fpsLogger() != null)
            {
                fpsLogger().close();
                Object _tmp = null;
                fpsLogger_$eq(null);
            }
            removeRenderers();
            backend().close();
            graph().getStyleGroups().removeListener(this);
            Object _tmp1 = null;
            graph_$eq(null);
            Object _tmp2 = null;
            backend_$eq(null);
            Object _tmp3 = null;
            camera_$eq(null);
        }
    }

    public Camera getCamera()
    {
        return camera();
    }

    public GraphicElement findNodeOrSpriteAt(double x, double y)
    {
        return camera().findNodeOrSpriteAt(graph(), x, y);
    }

    public ArrayList allNodesOrSpritesIn(double x1, double y1, double x2, double y2)
    {
        return camera().allNodesOrSpritesIn(graph(), x1, y1, x2, y2);
    }

    public Container renderingSurface()
    {
        return backend().drawingSurface();
    }

    public GraphBackgroundRenderer getStyleRenderer(GraphicGraph graph)
    {
        if(graph.getStyle().getRenderer("dr") == null)
            graph.getStyle().addRenderer("dr", new GraphBackgroundRenderer(graph, graph.getStyle()));
        return (GraphBackgroundRenderer)graph.getStyle().getRenderer("dr");
    }

    public StyleRenderer getStyleRenderer(StyleGroup style)
    {
        if(style.getRenderer("dr") == null)
            style.addRenderer("dr", StyleRenderer$.MODULE$.apply(style, this));
        return (StyleRenderer)style.getRenderer("dr");
    }

    public StyleRenderer getStyleRenderer(GraphicElement element)
    {
        return getStyleRenderer(element.getStyle());
    }

    public void removeRenderers()
    {
        graph().getStyle().removeRenderer("dr");
        JavaConversions$.MODULE$.asScalaIterator(graph().getNodeIterator()).foreach(new Serializable() {

            public final org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer apply(GraphicNode node)
            {
                return node.getStyle().removeRenderer("dr");
            }

            public final volatile Object apply(Object v1)
            {
                return apply((GraphicNode)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
        JavaConversions$.MODULE$.asScalaIterator(graph().getEdgeIterator()).foreach(new Serializable() {

            public final org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer apply(GraphicEdge edge)
            {
                return edge.getStyle().removeRenderer("dr");
            }

            public final volatile Object apply(Object v1)
            {
                return apply((GraphicEdge)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
        JavaConversions$.MODULE$.asScalaIterator(graph().getSpriteIterator()).foreach(new Serializable() {

            public final org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer apply(GraphicSprite sprite)
            {
                return sprite.getStyle().removeRenderer("dr");
            }

            public final volatile Object apply(Object v1)
            {
                return apply((GraphicSprite)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void beginSelectionAt(double x, double y)
    {
        selection().active_$eq(true);
        selection().begins(x, y);
        Logger.getLogger(getClass().getSimpleName()).fine((new StringOps(Predef$.MODULE$.augmentString("Selection begins at %f %f."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToDouble(x), BoxesRunTime.boxToDouble(y)
        })))));
    }

    public void selectionGrowsAt(double x, double y)
    {
        selection().grows(x, y);
    }

    public void endSelectionAt(double x, double y)
    {
        selection().grows(x, y);
        selection().active_$eq(false);
    }

    public void moveElementAtPx(GraphicElement element, double x, double y)
    {
        Point3 p = camera().transformPxToGu(x, y);
        element.move(p.x, p.y, element.getZ());
    }

    public void render(Graphics2D g, int x, int y, int width, int height)
    {
        if(graph() != null)
        {
            startFrame();
            if(backend() == null)
                backend_$eq(new BackendJ2D());
            backend().prepareNewFrame(g);
            camera().setBackend(backend());
            StyleGroupSet sgs = graph().getStyleGroups();
            setupGraphics();
            graph().computeBounds();
            camera().setBounds(graph());
            camera().setViewport(x, y, width, height);
            getStyleRenderer(graph()).render(backend(), camera(), width, height);
            renderBackLayer();
            camera().pushView(graph());
            JavaConversions$.MODULE$.iterableAsScalaIterable(sgs.shadows()).foreach(new Serializable() {

                public final void apply(StyleGroup x$1)
                {
                    $outer.getStyleRenderer(x$1).renderShadow($outer.backend(), $outer.camera());
                }

                public final volatile Object apply(Object v1)
                {
                    apply((StyleGroup)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final J2DGraphRenderer $outer;

            public 
            {
                if(J2DGraphRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = J2DGraphRenderer.this;
                    super();
                    return;
                }
            }
            }
);
            JavaConversions$.MODULE$.iterableAsScalaIterable(sgs.zIndex()).foreach(new Serializable() {

                public final void apply(HashSet groups)
                {
                    JavaConversions$.MODULE$.asScalaSet(groups).foreach(new Serializable() {

                        public final void apply(StyleGroup group)
                        {
                            org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type;
                            org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type1 = group.getType();
                            type1;
                            type1;
                            type = org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH;
                            JVM INSTR ifnonnull 20;
                               goto _L1 _L2
_L1:
                            break MISSING_BLOCK_LABEL_12;
_L2:
                            break MISSING_BLOCK_LABEL_20;
                            JVM INSTR pop ;
                            if(type == null)
                                break MISSING_BLOCK_LABEL_61;
                            break MISSING_BLOCK_LABEL_27;
                            type;
                            equals();
                            JVM INSTR ifne 61;
                               goto _L3 _L4
_L3:
                            break MISSING_BLOCK_LABEL_27;
_L4:
                            break MISSING_BLOCK_LABEL_61;
                            $outer.outer().getStyleRenderer(group).render($outer.outer().backend(), $outer.outer().camera());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply((StyleGroup)v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun.render._cls2 $outer;

                    public 
                    {
                        if(.anonfun.render._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.render._cls2.this;
                            super();
                            return;
                        }
                    }
                    }
);
                }

                public J2DGraphRenderer org$graphstream$ui$j2dviewer$J2DGraphRenderer$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    apply((HashSet)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final J2DGraphRenderer $outer;

            public 
            {
                if(J2DGraphRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = J2DGraphRenderer.this;
                    super();
                    return;
                }
            }
            }
);
            camera().popView();
            renderForeLayer();
            if(selection().renderer() == null)
                selection().renderer_$eq(new SelectionRenderer(selection(), graph()));
            selection().renderer().render(backend(), camera(), width, height);
            endFrame();
        }
    }

    public void startFrame()
    {
        if(fpsLogger() == null && graph().hasLabel("ui.log"))
            fpsLogger_$eq(new FPSLogger(graph().getLabel("ui.log")));
        if(fpsLogger() != null)
            fpsLogger().beginFrame();
    }

    public void endFrame()
    {
        if(fpsLogger() != null)
            fpsLogger().endFrame();
    }

    public void renderBackLayer()
    {
        if(backRenderer() != null)
            renderLayer(backRenderer());
    }

    public void renderForeLayer()
    {
        if(foreRenderer() != null)
            renderLayer(foreRenderer());
    }

    public void renderLayer(LayerRenderer renderer)
    {
        GraphMetrics metrics = camera().metrics();
        renderer.render(backend().graphics2D(), graph(), metrics.ratioPx2Gu, (int)metrics.viewport[2], (int)metrics.viewport[3], metrics.loVisible.x, metrics.loVisible.y, metrics.hiVisible.x, metrics.hiVisible.y);
    }

    public void setupGraphics()
    {
        backend().setAntialias(graph().hasAttribute("ui.antialias"));
        backend().setQuality(graph().hasAttribute("ui.quality"));
    }

    public void screenshot(String filename, int width, int height)
    {
        if(filename.toLowerCase().endsWith("png"))
        {
            BufferedImage img = new BufferedImage(width, height, 2);
            render(img.createGraphics(), 0, 0, width, height);
            File file = new File(filename);
            ImageIO.write(img, "png", file);
        } else
        if(filename.toLowerCase().endsWith("bmp"))
        {
            BufferedImage img = new BufferedImage(width, height, 1);
            render(img.createGraphics(), 0, 0, width, height);
            File file = new File(filename);
            ImageIO.write(img, "bmp", file);
        } else
        if(filename.toLowerCase().endsWith("jpg") || filename.toLowerCase().endsWith("jpeg"))
        {
            BufferedImage img = new BufferedImage(width, height, 1);
            render(img.createGraphics(), 0, 0, width, height);
            File file = new File(filename);
            ImageIO.write(img, "jpg", file);
        } else
        if(filename.toLowerCase().endsWith("svg"))
        {
            try
            {
                String plugin = "org.graphstream.ui.batik.BatikGraphics2D";
                Class c = Class.forName(plugin);
                Object o = c.newInstance();
                if(o instanceof Graphics2DOutput)
                {
                    Graphics2DOutput out = (Graphics2DOutput)o;
                    Graphics2D g2 = out.getGraphics();
                    render(g2, 0, 0, width, height);
                    out.outputTo(filename);
                } else
                {
                    Logger.getLogger(getClass().getSimpleName()).warning((new StringOps(Predef$.MODULE$.augmentString("Plugin %s is not an instance of Graphics2DOutput (%s)."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        plugin, o.getClass().getName()
                    })))));
                }
            }
            catch(Exception exception)
            {
                exception.printStackTrace();
            }
        } else
        {
            Logger.getLogger(getClass().getSimpleName()).warning((new StringOps(Predef$.MODULE$.augmentString("Unknown screenshot filename extension %s, saving to jpeg."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                filename
            })))));
            BufferedImage img = new BufferedImage(width, height, 1);
            render(img.createGraphics(), 0, 0, width, height);
            File file = new File((new StringBuilder()).append(filename).append(".jpg").toString());
            ImageIO.write(img, "jpg", file);
        }
    }

    public void setBackLayerRenderer(LayerRenderer renderer)
    {
        backRenderer_$eq(renderer);
    }

    public void setForeLayoutRenderer(LayerRenderer renderer)
    {
        foreRenderer_$eq(renderer);
    }

    public void elementStyleChanged(Element element, StyleGroup oldStyle, StyleGroup style)
    {
        if(oldStyle == null && oldStyle != null)
        {
            org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer renderer = oldStyle.getRenderer(J2DGraphRenderer$.MODULE$.DEFAULT_RENDERER());
            if(renderer != null && (renderer instanceof JComponentRenderer))
                ((JComponentRenderer)renderer).unequipElement((GraphicElement)element);
        }
    }

    public volatile Collection allNodesOrSpritesIn(double x$1, double x$2, double x$3, double x$4)
    {
        return allNodesOrSpritesIn(x$1, x$2, x$3, x$4);
    }

    public J2DGraphRenderer()
    {
        Object _tmp = null;
        camera = null;
        Object _tmp1 = null;
        graph = null;
        Object _tmp2 = null;
        backRenderer = null;
        Object _tmp3 = null;
        foreRenderer = null;
        Object _tmp4 = null;
        backend = null;
        Object _tmp5 = null;
        fpsLogger = null;
    }

    private org.graphstream.ui.j2dviewer.Camera camera;
    private GraphicGraph graph;
    private final Selection selection = new Selection();
    private LayerRenderer backRenderer;
    private LayerRenderer foreRenderer;
    private Backend backend;
    private FPSLogger fpsLogger;
}
