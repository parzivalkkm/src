// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RefineryUtilities.java

package org.jfree.ui;

import java.awt.*;
import java.lang.reflect.Method;
import javax.swing.*;
import javax.swing.table.*;

// Referenced classes of package org.jfree.ui:
//            NumberCellRenderer

public class RefineryUtilities
{

    private RefineryUtilities()
    {
    }

    /**
     * @deprecated Method getCenterPoint is deprecated
     */

    public static Point getCenterPoint()
    {
        GraphicsEnvironment localGraphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Method method = (java.awt.GraphicsEnvironment.class).getMethod("getCenterPoint", (Class[])null);
        return (Point)method.invoke(localGraphicsEnvironment, (Object[])null);
        Exception e;
        e;
        Dimension s = Toolkit.getDefaultToolkit().getScreenSize();
        return new Point(s.width / 2, s.height / 2);
    }

    /**
     * @deprecated Method getMaximumWindowBounds is deprecated
     */

    public static Rectangle getMaximumWindowBounds()
    {
        GraphicsEnvironment localGraphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Method method = (java.awt.GraphicsEnvironment.class).getMethod("getMaximumWindowBounds", (Class[])null);
        return (Rectangle)method.invoke(localGraphicsEnvironment, (Object[])null);
        Exception e;
        e;
        Dimension s = Toolkit.getDefaultToolkit().getScreenSize();
        return new Rectangle(0, 0, s.width, s.height);
    }

    public static void centerFrameOnScreen(Window frame)
    {
        positionFrameOnScreen(frame, 0.5D, 0.5D);
    }

    public static void positionFrameOnScreen(Window frame, double horizontalPercent, double verticalPercent)
    {
        Rectangle s = frame.getGraphicsConfiguration().getBounds();
        Dimension f = frame.getSize();
        int w = Math.max(s.width - f.width, 0);
        int h = Math.max(s.height - f.height, 0);
        int x = (int)(horizontalPercent * (double)w) + s.x;
        int y = (int)(verticalPercent * (double)h) + s.y;
        frame.setBounds(x, y, f.width, f.height);
    }

    public static void positionFrameRandomly(Window frame)
    {
        positionFrameOnScreen(frame, Math.random(), Math.random());
    }

    public static void centerDialogInParent(Dialog dialog)
    {
        positionDialogRelativeToParent(dialog, 0.5D, 0.5D);
    }

    public static void positionDialogRelativeToParent(Dialog dialog, double horizontalPercent, double verticalPercent)
    {
        Container parent = dialog.getParent();
        if(parent == null)
        {
            centerFrameOnScreen(dialog);
            return;
        } else
        {
            Dimension d = dialog.getSize();
            Dimension p = parent.getSize();
            int baseX = parent.getX();
            int baseY = parent.getY();
            int x = baseX + (int)(horizontalPercent * (double)p.width);
            int y = baseY + (int)(verticalPercent * (double)p.height);
            Rectangle s = parent.getGraphicsConfiguration().getBounds();
            Rectangle r = new Rectangle(x, y, d.width, d.height);
            dialog.setBounds(r.intersection(s));
            return;
        }
    }

    public static JPanel createTablePanel(TableModel model)
    {
        JPanel panel = new JPanel(new BorderLayout());
        JTable table = new JTable(model);
        for(int columnIndex = 0; columnIndex < model.getColumnCount(); columnIndex++)
        {
            TableColumn column = table.getColumnModel().getColumn(columnIndex);
            Class c = model.getColumnClass(columnIndex);
            if(c.equals(java.lang.Number.class))
                column.setCellRenderer(new NumberCellRenderer());
        }

        panel.add(new JScrollPane(table));
        return panel;
    }

    public static JLabel createJLabel(String text, Font font)
    {
        JLabel result = new JLabel(text);
        result.setFont(font);
        return result;
    }

    public static JLabel createJLabel(String text, Font font, Color color)
    {
        JLabel result = new JLabel(text);
        result.setFont(font);
        result.setForeground(color);
        return result;
    }

    public static JButton createJButton(String label, Font font)
    {
        JButton result = new JButton(label);
        result.setFont(font);
        return result;
    }
}
