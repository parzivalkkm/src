// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   J2DGraphRenderer.scala

package org.graphstream.ui.j2dviewer;

import java.util.HashSet;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.j2dviewer.renderer.StyleRenderer;
import scala.Serializable;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.collection.mutable.Set;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package org.graphstream.ui.j2dviewer:
//            J2DGraphRenderer

public final class J2DGraphRenderer$
{

    public String DEFAULT_RENDERER()
    {
        return DEFAULT_RENDERER;
    }

    private J2DGraphRenderer$()
    {
    }

    public static final J2DGraphRenderer$ MODULE$ = this;
    private final String DEFAULT_RENDERER = "j2d_def_rndr";

    static 
    {
        new J2DGraphRenderer$();
    }

    // Unreferenced inner class org/graphstream/ui/j2dviewer/J2DGraphRenderer$$anonfun$render$1

/* anonymous class */
    public class anonfun.render._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class org/graphstream/ui/j2dviewer/J2DGraphRenderer$$anonfun$render$2

/* anonymous class */
    public class anonfun.render._cls2 extends AbstractFunction1
        implements Serializable
    {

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
    public class anonfun.render._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(HashSet groups)
        {
            JavaConversions$.MODULE$.asScalaSet(groups).foreach(new Serializable()                     $outer.outer().getStyleRenderer(group).render($outer.outer().backend(), $outer.outer().camera());
                }

                public final volatile Object apply(Object v1)
                {
                    apply((StyleGroup)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final anonfun.render._cls2 $outer;

                    public 
                    {
                        if(anonfun.render._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.render._cls2.this;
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


    // Unreferenced inner class org/graphstream/ui/j2dviewer/J2DGraphRenderer$$anonfun$removeRenderers$1

/* anonymous class */
    public class anonfun.removeRenderers._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class org/graphstream/ui/j2dviewer/J2DGraphRenderer$$anonfun$removeRenderers$2

/* anonymous class */
    public class anonfun.removeRenderers._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class org/graphstream/ui/j2dviewer/J2DGraphRenderer$$anonfun$removeRenderers$3

/* anonymous class */
    public class anonfun.removeRenderers._cls3 extends AbstractFunction1
        implements Serializable
    {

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

}
