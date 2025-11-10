// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrokeFactory.java

package org.graphstream.ui.swingViewer.util;

import java.awt.BasicStroke;
import java.awt.Stroke;
import org.graphstream.ui.graphicGraph.stylesheet.*;

// Referenced classes of package org.graphstream.ui.swingViewer.util:
//            GraphMetrics

public class StrokeFactory
{

    public StrokeFactory()
    {
    }

    public static Stroke generateStroke(Style style, GraphMetrics metrics)
    {
        if(style.getStrokeWidth().value == 0.0D)
            return null;
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode[style.getStrokeMode().ordinal()])
        {
        case 1: // '\001'
            return generatePlainStroke(style, metrics);

        case 2: // '\002'
            return generateDotsStroke(style, metrics);

        case 3: // '\003'
            return generateDashesStroke(style, metrics);

        case 4: // '\004'
        default:
            return null;
        }
    }

    protected static Stroke generatePlainStroke(Style style, GraphMetrics metrics)
    {
        float width = (float)metrics.lengthToGu(style.getStrokeWidth());
        return new BasicStroke(width);
    }

    protected static Stroke generateDotsStroke(Style style, GraphMetrics metrics)
    {
        float width = (float)metrics.lengthToGu(style.getStrokeWidth());
        dots[0] = (float)metrics.lengthToGu(1.0D, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
        dots[1] = dots[0];
        return new BasicStroke(width, 0, 0, 1.0F, dots, 0.0F);
    }

    protected static Stroke generateDashesStroke(Style style, GraphMetrics metrics)
    {
        float width = (float)metrics.lengthToGu(style.getStrokeWidth());
        dashes[0] = (float)metrics.lengthToGu(3D, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
        dashes[1] = dashes[0];
        return new BasicStroke(width, 0, 0, 1.0F, dashes, 0.0F);
    }

    protected static float dots[] = {
        1.0F, 1.0F
    };
    protected static float dashes[] = {
        3F, 3F
    };

}
