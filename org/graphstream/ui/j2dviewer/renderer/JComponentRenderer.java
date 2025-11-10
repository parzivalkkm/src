// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JComponentRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.text.JTextComponent;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.j2dviewer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.AreaShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.RectangularAreaShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.SquareShape;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.swing.FontCache$;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.Option;
import scala.collection.mutable.HashMap;
import scala.runtime.BoxedUnit;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            StyleRenderer

public class JComponentRenderer extends StyleRenderer
{
    public abstract class ComponentElement extends JPanel
    {

        public GraphicElement element()
        {
            return element;
        }

        public boolean init()
        {
            return init;
        }

        public void init_$eq(boolean x$1)
        {
            init = x$1;
        }

        public abstract JComponent jComponent();

        public void setFill()
        {
        }

        public abstract void setTextAlignment();

        public abstract void setTextFont();

        public abstract void updateLabel();

        public void setBounds(int x, int y, int width, int height, Camera camera)
        {
            int borderWidth;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
            setBounds(x, y, width, height);
            borderWidth = 0;
            strokemode1 = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeMode();
            strokemode1;
            strokemode1;
            strokemode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
            JVM INSTR ifnonnull 40;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_31;
_L2:
            break MISSING_BLOCK_LABEL_40;
            JVM INSTR pop ;
            if(strokemode == null)
                break MISSING_BLOCK_LABEL_88;
            break MISSING_BLOCK_LABEL_48;
            strokemode;
            equals();
            JVM INSTR ifne 88;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_48;
_L4:
            break MISSING_BLOCK_LABEL_88;
            if(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeWidth().value > (double)0)
                borderWidth = (int)camera.metrics().lengthToPx(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeWidth());
            jComponent().setBounds(borderWidth, borderWidth, width - borderWidth * 2, height - borderWidth * 2);
            return;
        }

        public void detach()
        {
            org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().mainRenderer().renderingSurface().remove(this);
        }

        public void updatePosition(Camera camera)
        {
label0:
            {
                GraphicElement graphicelement = element();
                if(graphicelement instanceof GraphicNode)
                {
                    positionNodeComponent((GraphicNode)element(), camera);
                    BoxedUnit boxedunit = BoxedUnit.UNIT;
                } else
                {
                    if(!(graphicelement instanceof GraphicSprite))
                        break label0;
                    positionSpriteComponent((GraphicSprite)element(), camera);
                    BoxedUnit boxedunit1 = BoxedUnit.UNIT;
                }
                return;
            }
            throw new RuntimeException("WTF ?");
        }

        public void paint(Graphics g)
        {
            paintComponent(g);
            paintBorder(g);
            paintChildren(g);
        }

        public void positionNodeComponent(GraphicNode node, Camera camera)
        {
            Point3 pos = camera.transformGuToPx(node.getX(), node.getY(), 0.0D);
            setBounds((int)(pos.x - (double)(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().width() / 2)), (int)(pos.y - (double)(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().height() / 2)), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().width(), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().height(), camera);
        }

        public void positionSpriteComponent(GraphicSprite sprite, Camera camera)
        {
            Point3 pos = camera.getSpritePosition(sprite, new Point3(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
            setBounds((int)(pos.x - (double)(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().width() / 2)), (int)(pos.y - (double)(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().height() / 2)), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().width(), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().height(), camera);
        }

        public void checkBorder(Camera camera, boolean force)
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
            if(!force)
                break MISSING_BLOCK_LABEL_78;
            strokemode1 = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeMode();
            strokemode1;
            strokemode1;
            strokemode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
            JVM INSTR ifnonnull 30;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_22;
_L2:
            break MISSING_BLOCK_LABEL_30;
            JVM INSTR pop ;
            if(strokemode == null)
                break MISSING_BLOCK_LABEL_68;
            break MISSING_BLOCK_LABEL_37;
            strokemode;
            equals();
            JVM INSTR ifne 68;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_37;
_L4:
            break MISSING_BLOCK_LABEL_68;
            if(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeWidth().value > (double)0)
            {
                setBorder(createBorder(camera));
                break MISSING_BLOCK_LABEL_83;
            }
            null;
            setBorder(null);
            break MISSING_BLOCK_LABEL_83;
            updateBorder(camera);
        }

        public Border createBorder(Camera camera)
        {
            int width;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
            width = (int)camera.metrics().lengthToPx(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeWidth());
            strokemode = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeMode();
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
            strokemode1 = strokemode;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN != null)
                break MISSING_BLOCK_LABEL_49;
            JVM INSTR pop ;
            if(strokemode1 != null)
                break MISSING_BLOCK_LABEL_77;
            break MISSING_BLOCK_LABEL_57;
            strokemode1;
            equals();
            JVM INSTR ifeq 77;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_57;
_L2:
            break MISSING_BLOCK_LABEL_77;
            Border border;
            border = BorderFactory.createLineBorder(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer().group().getStrokeColor(0), width);
            break MISSING_BLOCK_LABEL_156;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode2;
            strokemode2 = strokemode;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS != null)
                break MISSING_BLOCK_LABEL_96;
            JVM INSTR pop ;
            if(strokemode2 != null)
                break MISSING_BLOCK_LABEL_114;
            break MISSING_BLOCK_LABEL_104;
            strokemode2;
            equals();
            JVM INSTR ifeq 114;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_104;
_L4:
            break MISSING_BLOCK_LABEL_114;
            throw new RuntimeException("TODO create dots and dashes borders for component to respect stroke-mode.");
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode3;
            strokemode3 = strokemode;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES != null)
                break MISSING_BLOCK_LABEL_133;
            JVM INSTR pop ;
            if(strokemode3 != null)
                break MISSING_BLOCK_LABEL_151;
            break MISSING_BLOCK_LABEL_141;
            strokemode3;
            equals();
            JVM INSTR ifeq 151;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_141;
_L6:
            break MISSING_BLOCK_LABEL_151;
            throw new RuntimeException("TODO create dots and dashes borders for component to respect stroke-mode.");
            null;
            border = null;
            return border;
        }

        public void updateBorder(Camera camera1)
        {
        }

        public abstract void checkIcon(Camera camera);

        public JComponentRenderer org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ComponentElement$$$outer()
        {
            return $outer;
        }

        private final GraphicElement element;
        private boolean init;
        public final JComponentRenderer $outer;

        public ComponentElement(GraphicElement element)
        {
            this.element = element;
            if(JComponentRenderer.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = JComponentRenderer.this;
                super();
                init = false;
                Object _tmp = null;
                setLayout(null);
                mainRenderer().renderingSurface().add(this);
                return;
            }
        }
    }

    public class ButtonComponentElement extends ComponentElement
        implements ActionListener
    {

        public JButton comp()
        {
            return comp;
        }

        public void detach()
        {
            super.detach();
            comp().removeActionListener(this);
            remove(comp());
            Object _tmp = null;
            super.element().setComponent(null);
        }

        public void actionPerformed(ActionEvent e)
        {
            super.element().label = comp().getText();
            super.element().setAttribute("ui.label", new Object[] {
                super.element().label
            });
            super.element().setAttribute("ui.clicked", new Object[0]);
            super.element().myGraph().setAttribute("ui.clicked", new Object[] {
                super.element().getId()
            });
        }

        public JComponent jComponent()
        {
            return comp();
        }

        public void setTextAlignment()
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextAlignment();
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment1;
            textalignment1 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG != null)
                break MISSING_BLOCK_LABEL_28;
            JVM INSTR pop ;
            if(textalignment1 != null)
                break MISSING_BLOCK_LABEL_50;
            break MISSING_BLOCK_LABEL_35;
            textalignment1;
            equals();
            JVM INSTR ifeq 50;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_35;
_L2:
            break MISSING_BLOCK_LABEL_50;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment2;
            textalignment2 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY != null)
                break MISSING_BLOCK_LABEL_69;
            JVM INSTR pop ;
            if(textalignment2 != null)
                break MISSING_BLOCK_LABEL_92;
            break MISSING_BLOCK_LABEL_77;
            textalignment2;
            equals();
            JVM INSTR ifeq 92;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_77;
_L4:
            break MISSING_BLOCK_LABEL_92;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit1 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment3;
            textalignment3 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER != null)
                break MISSING_BLOCK_LABEL_111;
            JVM INSTR pop ;
            if(textalignment3 != null)
                break MISSING_BLOCK_LABEL_134;
            break MISSING_BLOCK_LABEL_119;
            textalignment3;
            equals();
            JVM INSTR ifeq 134;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_119;
_L6:
            break MISSING_BLOCK_LABEL_134;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit2 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment4;
            textalignment4 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT != null)
                break MISSING_BLOCK_LABEL_153;
            JVM INSTR pop ;
            if(textalignment4 != null)
                break MISSING_BLOCK_LABEL_176;
            break MISSING_BLOCK_LABEL_161;
            textalignment4;
            equals();
            JVM INSTR ifeq 176;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_161;
_L8:
            break MISSING_BLOCK_LABEL_176;
            comp().setHorizontalAlignment(4);
            BoxedUnit boxedunit3 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment5;
            textalignment5 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT != null)
                break MISSING_BLOCK_LABEL_195;
            JVM INSTR pop ;
            if(textalignment5 != null)
                break MISSING_BLOCK_LABEL_218;
            break MISSING_BLOCK_LABEL_203;
            textalignment5;
            equals();
            JVM INSTR ifeq 218;
               goto _L9 _L10
_L9:
            break MISSING_BLOCK_LABEL_203;
_L10:
            break MISSING_BLOCK_LABEL_218;
            comp().setHorizontalAlignment(4);
            BoxedUnit boxedunit4 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment6;
            textalignment6 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT != null)
                break MISSING_BLOCK_LABEL_237;
            JVM INSTR pop ;
            if(textalignment6 != null)
                break MISSING_BLOCK_LABEL_260;
            break MISSING_BLOCK_LABEL_245;
            textalignment6;
            equals();
            JVM INSTR ifeq 260;
               goto _L11 _L12
_L11:
            break MISSING_BLOCK_LABEL_245;
_L12:
            break MISSING_BLOCK_LABEL_260;
            comp().setHorizontalAlignment(2);
            BoxedUnit boxedunit5 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment7;
            textalignment7 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT != null)
                break MISSING_BLOCK_LABEL_279;
            JVM INSTR pop ;
            if(textalignment7 != null)
                break MISSING_BLOCK_LABEL_302;
            break MISSING_BLOCK_LABEL_287;
            textalignment7;
            equals();
            JVM INSTR ifeq 302;
               goto _L13 _L14
_L13:
            break MISSING_BLOCK_LABEL_287;
_L14:
            break MISSING_BLOCK_LABEL_302;
            comp().setHorizontalAlignment(2);
            BoxedUnit boxedunit6 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment8;
            textalignment8 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE != null)
                break MISSING_BLOCK_LABEL_321;
            JVM INSTR pop ;
            if(textalignment8 != null)
                break MISSING_BLOCK_LABEL_344;
            break MISSING_BLOCK_LABEL_329;
            textalignment8;
            equals();
            JVM INSTR ifeq 344;
               goto _L15 _L16
_L15:
            break MISSING_BLOCK_LABEL_329;
_L16:
            break MISSING_BLOCK_LABEL_344;
            comp().setVerticalAlignment(1);
            BoxedUnit boxedunit7 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment9;
            textalignment9 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER != null)
                break MISSING_BLOCK_LABEL_363;
            JVM INSTR pop ;
            if(textalignment9 != null)
                break MISSING_BLOCK_LABEL_386;
            break MISSING_BLOCK_LABEL_371;
            textalignment9;
            equals();
            JVM INSTR ifeq 386;
               goto _L17 _L18
_L17:
            break MISSING_BLOCK_LABEL_371;
_L18:
            break MISSING_BLOCK_LABEL_386;
            comp().setVerticalAlignment(3);
            BoxedUnit boxedunit8 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            BoxedUnit boxedunit9 = BoxedUnit.UNIT;
        }

        public void setTextFont()
        {
            Font font = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextFont().equals("default") ? FontCache$.MODULE$.getDefaultFont(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextStyle(), (int)org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextSize().value) : FontCache$.MODULE$.getFont(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextFont(), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextStyle(), (int)org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextSize().value);
            comp().setFont(font);
            comp().setForeground(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getTextColor(0));
        }

        public void updateLabel()
        {
            String label = super.element().getLabel();
            if(label != null)
                comp().setText(label);
        }

        public void checkIcon(Camera camera)
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode6 = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getIconMode();
            iconmode6;
            iconmode6;
            iconmode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.NONE;
            JVM INSTR ifnonnull 26;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_18;
_L2:
            break MISSING_BLOCK_LABEL_26;
            JVM INSTR pop ;
            if(iconmode == null)
                break MISSING_BLOCK_LABEL_297;
            break MISSING_BLOCK_LABEL_33;
            iconmode;
            equals();
            JVM INSTR ifne 297;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_33;
_L4:
            break MISSING_BLOCK_LABEL_297;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode1;
            String url = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getIcon();
            BufferedImage image = (BufferedImage)ImageCache$.MODULE$.loadImage(url).get();
            if(image == null)
                break MISSING_BLOCK_LABEL_297;
            comp().setIcon(new ImageIcon(image));
            iconmode1 = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer().group().getIconMode();
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_LEFT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode2;
            iconmode2 = iconmode1;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_LEFT != null)
                break MISSING_BLOCK_LABEL_112;
            JVM INSTR pop ;
            if(iconmode2 != null)
                break MISSING_BLOCK_LABEL_144;
            break MISSING_BLOCK_LABEL_120;
            iconmode2;
            equals();
            JVM INSTR ifeq 144;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_120;
_L6:
            break MISSING_BLOCK_LABEL_144;
            comp().setHorizontalTextPosition(4);
            comp().setVerticalTextPosition(0);
            BoxedUnit boxedunit = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_297;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_RIGHT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode3;
            iconmode3 = iconmode1;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_RIGHT != null)
                break MISSING_BLOCK_LABEL_164;
            JVM INSTR pop ;
            if(iconmode3 != null)
                break MISSING_BLOCK_LABEL_196;
            break MISSING_BLOCK_LABEL_172;
            iconmode3;
            equals();
            JVM INSTR ifeq 196;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_172;
_L8:
            break MISSING_BLOCK_LABEL_196;
            comp().setHorizontalTextPosition(2);
            comp().setVerticalTextPosition(0);
            BoxedUnit boxedunit1 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_297;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.ABOVE;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode4;
            iconmode4 = iconmode1;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.ABOVE != null)
                break MISSING_BLOCK_LABEL_216;
            JVM INSTR pop ;
            if(iconmode4 != null)
                break MISSING_BLOCK_LABEL_248;
            break MISSING_BLOCK_LABEL_224;
            iconmode4;
            equals();
            JVM INSTR ifeq 248;
               goto _L9 _L10
_L9:
            break MISSING_BLOCK_LABEL_224;
_L10:
            break MISSING_BLOCK_LABEL_248;
            comp().setHorizontalTextPosition(0);
            comp().setVerticalTextPosition(3);
            BoxedUnit boxedunit2 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_297;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.UNDER;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode5;
            iconmode5 = iconmode1;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.UNDER != null)
                break MISSING_BLOCK_LABEL_268;
            JVM INSTR pop ;
            if(iconmode5 != null)
                break MISSING_BLOCK_LABEL_298;
            break MISSING_BLOCK_LABEL_276;
            iconmode5;
            equals();
            JVM INSTR ifeq 298;
               goto _L11 _L12
_L11:
            break MISSING_BLOCK_LABEL_276;
_L12:
            break MISSING_BLOCK_LABEL_298;
            comp().setHorizontalTextPosition(0);
            comp().setVerticalTextPosition(1);
            BoxedUnit boxedunit3 = BoxedUnit.UNIT;
            return;
            throw new RuntimeException("unknown image mode");
        }

        public JComponentRenderer org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$ButtonComponentElement$$$outer()
        {
            return $outer;
        }

        private final JButton comp;

        public ButtonComponentElement(GraphicElement element, JButton comp)
        {
            this.comp = comp;
            super(element);
            super.element().setComponent(comp);
            comp.addActionListener(this);
            add(comp);
        }
    }

    public class TextFieldComponentElement extends ComponentElement
        implements ActionListener
    {

        public JTextField comp()
        {
            return comp;
        }

        public void detach()
        {
            super.detach();
            comp().removeActionListener(this);
            remove(comp());
            Object _tmp = null;
            super.element().setComponent(null);
        }

        public void actionPerformed(ActionEvent e)
        {
            super.element().label = comp().getText();
            super.element().setAttribute("ui.label", new Object[] {
                super.element().label
            });
            super.element().setAttribute("ui.clicked", new Object[0]);
        }

        public JComponent jComponent()
        {
            return comp();
        }

        public void setTextAlignment()
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextAlignment();
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment1;
            textalignment1 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE != null)
                break MISSING_BLOCK_LABEL_28;
            JVM INSTR pop ;
            if(textalignment1 != null)
                break MISSING_BLOCK_LABEL_50;
            break MISSING_BLOCK_LABEL_35;
            textalignment1;
            equals();
            JVM INSTR ifeq 50;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_35;
_L2:
            break MISSING_BLOCK_LABEL_50;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment2;
            textalignment2 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER != null)
                break MISSING_BLOCK_LABEL_69;
            JVM INSTR pop ;
            if(textalignment2 != null)
                break MISSING_BLOCK_LABEL_92;
            break MISSING_BLOCK_LABEL_77;
            textalignment2;
            equals();
            JVM INSTR ifeq 92;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_77;
_L4:
            break MISSING_BLOCK_LABEL_92;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit1 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment3;
            textalignment3 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG != null)
                break MISSING_BLOCK_LABEL_111;
            JVM INSTR pop ;
            if(textalignment3 != null)
                break MISSING_BLOCK_LABEL_134;
            break MISSING_BLOCK_LABEL_119;
            textalignment3;
            equals();
            JVM INSTR ifeq 134;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_119;
_L6:
            break MISSING_BLOCK_LABEL_134;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit2 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment4;
            textalignment4 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY != null)
                break MISSING_BLOCK_LABEL_153;
            JVM INSTR pop ;
            if(textalignment4 != null)
                break MISSING_BLOCK_LABEL_176;
            break MISSING_BLOCK_LABEL_161;
            textalignment4;
            equals();
            JVM INSTR ifeq 176;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_161;
_L8:
            break MISSING_BLOCK_LABEL_176;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit3 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment5;
            textalignment5 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER != null)
                break MISSING_BLOCK_LABEL_195;
            JVM INSTR pop ;
            if(textalignment5 != null)
                break MISSING_BLOCK_LABEL_218;
            break MISSING_BLOCK_LABEL_203;
            textalignment5;
            equals();
            JVM INSTR ifeq 218;
               goto _L9 _L10
_L9:
            break MISSING_BLOCK_LABEL_203;
_L10:
            break MISSING_BLOCK_LABEL_218;
            comp().setHorizontalAlignment(0);
            BoxedUnit boxedunit4 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment6;
            textalignment6 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT != null)
                break MISSING_BLOCK_LABEL_237;
            JVM INSTR pop ;
            if(textalignment6 != null)
                break MISSING_BLOCK_LABEL_260;
            break MISSING_BLOCK_LABEL_245;
            textalignment6;
            equals();
            JVM INSTR ifeq 260;
               goto _L11 _L12
_L11:
            break MISSING_BLOCK_LABEL_245;
_L12:
            break MISSING_BLOCK_LABEL_260;
            comp().setHorizontalAlignment(4);
            BoxedUnit boxedunit5 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment7;
            textalignment7 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT != null)
                break MISSING_BLOCK_LABEL_279;
            JVM INSTR pop ;
            if(textalignment7 != null)
                break MISSING_BLOCK_LABEL_302;
            break MISSING_BLOCK_LABEL_287;
            textalignment7;
            equals();
            JVM INSTR ifeq 302;
               goto _L13 _L14
_L13:
            break MISSING_BLOCK_LABEL_287;
_L14:
            break MISSING_BLOCK_LABEL_302;
            comp().setHorizontalAlignment(4);
            BoxedUnit boxedunit6 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment8;
            textalignment8 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT != null)
                break MISSING_BLOCK_LABEL_321;
            JVM INSTR pop ;
            if(textalignment8 != null)
                break MISSING_BLOCK_LABEL_344;
            break MISSING_BLOCK_LABEL_329;
            textalignment8;
            equals();
            JVM INSTR ifeq 344;
               goto _L15 _L16
_L15:
            break MISSING_BLOCK_LABEL_329;
_L16:
            break MISSING_BLOCK_LABEL_344;
            comp().setHorizontalAlignment(2);
            BoxedUnit boxedunit7 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment9;
            textalignment9 = textalignment;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT != null)
                break MISSING_BLOCK_LABEL_363;
            JVM INSTR pop ;
            if(textalignment9 != null)
                break MISSING_BLOCK_LABEL_386;
            break MISSING_BLOCK_LABEL_371;
            textalignment9;
            equals();
            JVM INSTR ifeq 386;
               goto _L17 _L18
_L17:
            break MISSING_BLOCK_LABEL_371;
_L18:
            break MISSING_BLOCK_LABEL_386;
            comp().setHorizontalAlignment(2);
            BoxedUnit boxedunit8 = BoxedUnit.UNIT;
            break MISSING_BLOCK_LABEL_390;
            BoxedUnit boxedunit9 = BoxedUnit.UNIT;
        }

        public void setTextFont()
        {
            Font font = org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextFont().equals("default") ? FontCache$.MODULE$.getDefaultFont(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextStyle(), (int)org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextSize().value) : FontCache$.MODULE$.getFont(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextFont(), org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextStyle(), (int)org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextSize().value);
            comp().setFont(font);
            comp().setForeground(org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer().group().getTextColor(0));
        }

        public void updateLabel()
        {
            if(!comp().hasFocus())
                comp().setText(super.element().getLabel());
        }

        public void checkIcon(Camera camera1)
        {
        }

        public JComponentRenderer org$graphstream$ui$j2dviewer$renderer$JComponentRenderer$TextFieldComponentElement$$$outer()
        {
            return $outer;
        }

        private final JTextField comp;

        public TextFieldComponentElement(GraphicElement element, JTextField comp)
        {
            this.comp = comp;
            super(element);
            super.element().setComponent(comp);
            comp.addActionListener(this);
            add(comp);
        }
    }


    public J2DGraphRenderer mainRenderer()
    {
        return mainRenderer;
    }

    public Values size()
    {
        return size;
    }

    public void size_$eq(Values x$1)
    {
        size = x$1;
    }

    public int width()
    {
        return width;
    }

    public void width_$eq(int x$1)
    {
        width = x$1;
    }

    public int height()
    {
        return height;
    }

    public void height_$eq(int x$1)
    {
        height = x$1;
    }

    public HashMap compToElement()
    {
        return compToElement;
    }

    public SquareShape shadow()
    {
        return shadow;
    }

    public void shadow_$eq(SquareShape x$1)
    {
        shadow = x$1;
    }

    public Object antialiasSetting()
    {
        return antialiasSetting;
    }

    public void antialiasSetting_$eq(Object x$1)
    {
        antialiasSetting = x$1;
    }

    public void setupRenderingPass(Backend bck, Camera camera, boolean forShadow)
    {
        Graphics2D g;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode1;
        GraphMetrics metrics = camera.metrics();
        g = bck.graphics2D();
        size_$eq(group().getSize());
        width_$eq((int)metrics.lengthToPx(size(), 0));
        height_$eq(size().size() <= 1 ? width() : (int)metrics.lengthToPx(size(), 1));
        shadowmode1 = group().getShadowMode();
        shadowmode1;
        shadowmode1;
        shadowmode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE;
        JVM INSTR ifnonnull 96;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_87;
_L2:
        break MISSING_BLOCK_LABEL_96;
        JVM INSTR pop ;
        if(shadowmode != null)
            break MISSING_BLOCK_LABEL_114;
        break MISSING_BLOCK_LABEL_104;
        shadowmode;
        equals();
        JVM INSTR ifeq 114;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_104;
_L4:
        break MISSING_BLOCK_LABEL_114;
        null;
        shadow_$eq(null);
        break MISSING_BLOCK_LABEL_125;
        shadow_$eq(new SquareShape());
        antialiasSetting_$eq(g.getRenderingHint(RenderingHints.KEY_ANTIALIASING));
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        return;
    }

    public void endRenderingPass(Backend bck, Camera camera, boolean forShadow)
    {
        bck.graphics2D().setRenderingHint(RenderingHints.KEY_ANTIALIASING, antialiasSetting());
    }

    public void pushStyle(Backend bck, Camera camera, boolean forShadow)
    {
        if(shadow() != null)
            shadow().configureForGroup(bck, group(), camera);
    }

    public void pushDynStyle(Backend backend, Camera camera1, GraphicElement graphicelement)
    {
    }

    public void renderElement(Backend bck, Camera camera, GraphicElement element)
    {
        ComponentElement ce = getOrEquipWithJComponent(element);
        ce.setVisible(true);
        ce.updatePosition(camera);
        ce.updateLabel();
        if(!ce.init())
            checkStyle(camera, ce, true);
        else
        if(group().hasEventElements())
            checkStyle(camera, ce, !hadEvents());
        else
            checkStyle(camera, ce, hadEvents());
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element)
    {
        if(shadow() != null)
        {
            Object _tmp = null;
            shadow().configureForElement(bck, element, null, camera);
            Object _tmp1 = null;
            shadow().renderShadow(bck, camera, element, null);
        }
    }

    public void elementInvisible(Backend bck, Camera camera, GraphicElement element)
    {
        getOrEquipWithJComponent(element).setVisible(false);
    }

    public void unequipElement(GraphicElement element)
    {
        Option option = compToElement().get((JComponent)element.getComponent());
        BoxedUnit boxedunit1;
        if(option instanceof ComponentElement)
        {
            Option option1 = option;
            ((ComponentElement)option1).detach();
            BoxedUnit boxedunit = BoxedUnit.UNIT;
        } else
        {
            boxedunit1 = BoxedUnit.UNIT;
        }
    }

    public ComponentElement getOrEquipWithJComponent(GraphicElement element)
    {
        JComponent component;
        ComponentElement ce;
        component = (JComponent)element.getComponent();
        null;
        ce = null;
        if(component != null) goto _L2; else goto _L1
_L1:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents jcomponents = group().getJComponent();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.BUTTON;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents jcomponents1 = jcomponents;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.BUTTON != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if(jcomponents1 == null) goto _L6; else goto _L5
_L4:
        jcomponents1;
        equals();
        JVM INSTR ifeq 81;
           goto _L6 _L5
_L6:
        ce = new ButtonComponentElement(element, new JButton(""));
        BoxedUnit boxedunit = BoxedUnit.UNIT;
          goto _L7
_L5:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.TEXT_FIELD;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents jcomponents2 = jcomponents;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.TEXT_FIELD != null) goto _L9; else goto _L8
_L8:
        JVM INSTR pop ;
        if(jcomponents2 == null) goto _L11; else goto _L10
_L9:
        jcomponents2;
        equals();
        JVM INSTR ifeq 159;
           goto _L11 _L10
_L11:
        ce = new TextFieldComponentElement(element, new JTextField(""));
        BoxedUnit boxedunit1 = BoxedUnit.UNIT;
_L7:
        ce != null ? compToElement().put(ce.jComponent(), ce) : BoxedUnit.UNIT;
          goto _L12
_L10:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.PANEL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents jcomponents3;
        jcomponents3 = jcomponents;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.PANEL != null)
            break MISSING_BLOCK_LABEL_179;
        JVM INSTR pop ;
        if(jcomponents3 != null)
            break MISSING_BLOCK_LABEL_198;
        break MISSING_BLOCK_LABEL_187;
        jcomponents3;
        equals();
        JVM INSTR ifeq 198;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_187;
_L14:
        break MISSING_BLOCK_LABEL_198;
        throw new RuntimeException("panel not yet available");
        throw new RuntimeException("WTF ?!?");
_L2:
        ce = (ComponentElement)compToElement().get(component).get();
        BoxedUnit.UNIT;
_L12:
        JVM INSTR pop ;
        return ce;
    }

    public void checkStyle(Camera camera, ComponentElement ce, boolean force)
    {
        if(force)
        {
            ce.checkIcon(camera);
            ce.checkBorder(camera, force);
            ce.setFill();
            ce.setTextAlignment();
            ce.setTextFont();
        }
    }

    public JComponentRenderer(StyleGroup styleGroup, J2DGraphRenderer mainRenderer)
    {
        this.mainRenderer = mainRenderer;
        super(styleGroup);
        Object _tmp = null;
        size = null;
        width = 0;
        height = 0;
        Object _tmp1 = null;
        shadow = null;
        Object _tmp2 = null;
        antialiasSetting = null;
    }

    private final J2DGraphRenderer mainRenderer;
    private Values size;
    private int width;
    private int height;
    private final HashMap compToElement = new HashMap();
    private SquareShape shadow;
    private Object antialiasSetting;
}
