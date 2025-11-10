// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;
import scala.Serializable;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

public interface FillableMulticolored
{

    public abstract Color[] fillColors();

    public abstract void fillColors_$eq(Color acolor[]);

    public abstract void configureFillableMultiColoredForGroup(Style style, Camera camera);

    // Unreferenced inner class org/graphstream/ui/j2dviewer/renderer/shape/swing/FillableMulticolored$$anonfun$configureFillableMultiColoredForGroup$1

/* anonymous class */
    public class .anonfun.configureFillableMultiColoredForGroup._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            $outer.fillColors()[i] = style$1.getFillColor(i);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final FillableMulticolored $outer;
        private final Style style$1;

            public 
            {
                if(FillableMulticolored.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FillableMulticolored.this;
                    this.style$1 = style$1;
                    super();
                    return;
                }
            }
    }

}
