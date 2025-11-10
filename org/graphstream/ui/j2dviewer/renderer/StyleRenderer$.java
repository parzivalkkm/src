// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.graph.Element;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.j2dviewer.*;
import scala.*;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            NodeRenderer$, EdgeRenderer$, SpriteRenderer$, StyleRenderer

public final class StyleRenderer$
{

    public StyleRenderer apply(StyleGroup style, J2DGraphRenderer mainRenderer)
    {
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type = style.getType();
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type1;
        type1 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE != null)
            break MISSING_BLOCK_LABEL_24;
        JVM INSTR pop ;
        if(type1 != null)
            break MISSING_BLOCK_LABEL_45;
        break MISSING_BLOCK_LABEL_32;
        type1;
        equals();
        JVM INSTR ifeq 45;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_45;
        StyleRenderer stylerenderer;
        stylerenderer = NodeRenderer$.MODULE$.apply(style, mainRenderer);
        break MISSING_BLOCK_LABEL_175;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type2;
        type2 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE != null)
            break MISSING_BLOCK_LABEL_64;
        JVM INSTR pop ;
        if(type2 != null)
            break MISSING_BLOCK_LABEL_85;
        break MISSING_BLOCK_LABEL_72;
        type2;
        equals();
        JVM INSTR ifeq 85;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_72;
_L4:
        break MISSING_BLOCK_LABEL_85;
        stylerenderer = EdgeRenderer$.MODULE$.apply(style, mainRenderer);
        break MISSING_BLOCK_LABEL_175;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type3;
        type3 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE != null)
            break MISSING_BLOCK_LABEL_104;
        JVM INSTR pop ;
        if(type3 != null)
            break MISSING_BLOCK_LABEL_125;
        break MISSING_BLOCK_LABEL_112;
        type3;
        equals();
        JVM INSTR ifeq 125;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_112;
_L6:
        break MISSING_BLOCK_LABEL_125;
        stylerenderer = SpriteRenderer$.MODULE$.apply(style, mainRenderer);
        break MISSING_BLOCK_LABEL_175;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type4;
        type4 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH != null)
            break MISSING_BLOCK_LABEL_144;
        JVM INSTR pop ;
        if(type4 != null)
            break MISSING_BLOCK_LABEL_178;
        break MISSING_BLOCK_LABEL_152;
        type4;
        equals();
        JVM INSTR ifeq 178;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_152;
_L8:
        break MISSING_BLOCK_LABEL_178;
        Predef$.MODULE$.printf("we got a graph%n", Predef$.MODULE$.genericWrapArray(((Object) (new Object[0]))));
        null;
        stylerenderer = null;
        return stylerenderer;
        throw new RuntimeException("WTF?");
    }

    private StyleRenderer$()
    {
    }

    public static final StyleRenderer$ MODULE$ = this;

    static 
    {
        new StyleRenderer$();
    }

    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/StyleRenderer$$anonfun$render$1

/* anonymous class */
    public class anonfun.render._cls1 extends AbstractFunction3
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/StyleRenderer$$anonfun$render$2

/* anonymous class */
    public class anonfun.render._cls2 extends AbstractFunction1
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/StyleRenderer$$anonfun$render$3

/* anonymous class */
    public class anonfun.render._cls3 extends AbstractFunction1
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/StyleRenderer$$anonfun$render$4

/* anonymous class */
    public class anonfun.render._cls4 extends AbstractFunction1
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.bck$1 = bck$1;
                    this.camera$1 = camera$1;
                    this.shadow$1 = shadow$1;
                    this.render$1 = render$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/StyleRenderer$$anonfun$renderShadow$1

/* anonymous class */
    public class anonfun.renderShadow._cls1 extends AbstractFunction3
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
