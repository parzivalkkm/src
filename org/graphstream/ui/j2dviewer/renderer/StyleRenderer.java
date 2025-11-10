// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.graph.Element;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.j2dviewer.*;
import scala.Function3;
import scala.Serializable;
import scala.collection.Iterable;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            StyleRenderer$

public abstract class StyleRenderer
    implements org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer
{

    public static StyleRenderer apply(StyleGroup stylegroup, J2DGraphRenderer j2dgraphrenderer)
    {
        return StyleRenderer$.MODULE$.apply(stylegroup, j2dgraphrenderer);
    }

    public StyleGroup group()
    {
        return group;
    }

    public boolean hadEvents()
    {
        return hadEvents;
    }

    public void hadEvents_$eq(boolean x$1)
    {
        hadEvents = x$1;
    }

    public void renderShadow(Backend bck, Camera camera)
    {
        render(bck, camera, true, new Serializable() {

            public final void apply(Backend bck, Camera camera, GraphicElement element)
            {
                $outer.renderShadow(bck, camera, element);
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                apply((Backend)v1, (Camera)v2, (GraphicElement)v3);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final StyleRenderer $outer;

            public 
            {
                if(StyleRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StyleRenderer.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public void render(Backend bck, Camera camera)
    {
        render(bck, camera, false, ((Function3) (new Serializable() {

            public final void apply(Backend bck, Camera camera, GraphicElement element)
            {
                $outer.renderElement(bck, camera, element);
            }

            public final volatile Object apply(Object v1, Object v2, Object v3)
            {
                apply((Backend)v1, (Camera)v2, (GraphicElement)v3);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final StyleRenderer $outer;

            public 
            {
                if(StyleRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StyleRenderer.this;
                    super();
                    return;
                }
            }
        }
)));
    }

    public void render(Backend bck, Camera camera, boolean shadow, Function3 render)
    {
        setupRenderingPass(bck, camera, shadow);
        pushStyle(bck, camera, shadow);
        JavaConversions$.MODULE$.iterableAsScalaIterable(group().bulkElements()).foreach(new Serializable(bck, camera, render) {

            public final void apply(Element e)
            {
                GraphicElement ge = (GraphicElement)e;
                if(camera$1.isVisible(ge))
                    render$1.apply(bck$1, camera$1, ge);
                else
                    $outer.elementInvisible(bck$1, camera$1, ge);
            }

            public final volatile Object apply(Object v1)
            {
                apply((Element)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final StyleRenderer $outer;
            private final Backend bck$1;
            private final Camera camera$1;
            private final Function3 render$1;

            public 
            {
                if(StyleRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StyleRenderer.this;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
        }
);
        if(group().hasDynamicElements())
            JavaConversions$.MODULE$.iterableAsScalaIterable(group().dynamicElements()).foreach(new Serializable(bck, camera, render) {

                public final void apply(Element e)
                {
                    GraphicElement ge = (GraphicElement)e;
                    if(camera$1.isVisible(ge))
                    {
                        if(!$outer.group().elementHasEvents(ge))
                        {
                            $outer.pushDynStyle(bck$1, camera$1, ge);
                            render$1.apply(bck$1, camera$1, ge);
                        }
                    } else
                    {
                        $outer.elementInvisible(bck$1, camera$1, ge);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Element)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final StyleRenderer $outer;
                private final Backend bck$1;
                private final Camera camera$1;
                private final Function3 render$1;

            public 
            {
                if(StyleRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StyleRenderer.this;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
            }
);
        if(group().hasEventElements())
        {
            JavaConversions$.MODULE$.iterableAsScalaIterable(group().elementsEvents()).foreach(new Serializable(bck, camera, shadow, render) {

                public final void apply(org.graphstream.ui.graphicGraph.StyleGroup.ElementEvents event)
                {
                    GraphicElement ge = (GraphicElement)event.getElement();
                    if(camera$1.isVisible(ge))
                    {
                        event.activate();
                        $outer.pushStyle(bck$1, camera$1, shadow$1);
                        render$1.apply(bck$1, camera$1, ge);
                        event.deactivate();
                    } else
                    {
                        $outer.elementInvisible(bck$1, camera$1, ge);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    apply((org.graphstream.ui.graphicGraph.StyleGroup.ElementEvents)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final StyleRenderer $outer;
                private final Backend bck$1;
                private final Camera camera$1;
                private final boolean shadow$1;
                private final Function3 render$1;

            public 
            {
                if(StyleRenderer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StyleRenderer.this;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.shadow$1 = shadow$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
            }
);
            hadEvents_$eq(true);
        } else
        {
            hadEvents_$eq(false);
        }
        endRenderingPass(bck, camera, shadow);
    }

    public abstract void setupRenderingPass(Backend backend, Camera camera, boolean flag);

    public abstract void pushStyle(Backend backend, Camera camera, boolean flag);

    public abstract void pushDynStyle(Backend backend, Camera camera, GraphicElement graphicelement);

    public abstract void renderElement(Backend backend, Camera camera, GraphicElement graphicelement);

    public abstract void renderShadow(Backend backend, Camera camera, GraphicElement graphicelement);

    public abstract void elementInvisible(Backend backend, Camera camera, GraphicElement graphicelement);

    public void endRenderingPass(Backend backend, Camera camera1, boolean flag)
    {
    }

    public StyleRenderer(StyleGroup group)
    {
        this.group = group;
        super();
        hadEvents = false;
    }

    private final StyleGroup group;
    private boolean hadEvents;
}
