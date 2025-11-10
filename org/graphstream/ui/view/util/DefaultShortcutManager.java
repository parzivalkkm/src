// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultShortcutManager.java

package org.graphstream.ui.view.util;

import java.awt.event.KeyEvent;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.view.Camera;
import org.graphstream.ui.view.View;

// Referenced classes of package org.graphstream.ui.view.util:
//            ShortcutManager

public class DefaultShortcutManager
    implements ShortcutManager
{

    public DefaultShortcutManager()
    {
        viewPercent = 1.0D;
        viewPos = new Point3();
        rotation = 0.0D;
    }

    public void init(GraphicGraph graph, View view)
    {
        this.view = view;
        view.addKeyListener(this);
    }

    public void release()
    {
        view.removeKeyListener(this);
    }

    public void keyPressed(KeyEvent event)
    {
        Camera camera = view.getCamera();
        if(event.getKeyCode() == 33)
            camera.setViewPercent(Math.max(9.9999997473787516E-005D, camera.getViewPercent() * 0.89999997615814209D));
        else
        if(event.getKeyCode() == 34)
            camera.setViewPercent(camera.getViewPercent() * 1.1000000238418579D);
        else
        if(event.getKeyCode() == 37)
        {
            if((event.getModifiers() & 8) != 0)
            {
                double r = camera.getViewRotation();
                camera.setViewRotation(r - 5D);
            } else
            {
                double delta = 0.0D;
                if((event.getModifiers() & 1) != 0)
                    delta = camera.getGraphDimension() * 0.10000000149011612D;
                else
                    delta = camera.getGraphDimension() * 0.0099999997764825821D;
                delta *= camera.getViewPercent();
                Point3 p = camera.getViewCenter();
                camera.setViewCenter(p.x - delta, p.y, 0.0D);
            }
        } else
        if(event.getKeyCode() == 39)
        {
            if((event.getModifiers() & 8) != 0)
            {
                double r = camera.getViewRotation();
                camera.setViewRotation(r + 5D);
            } else
            {
                double delta = 0.0D;
                if((event.getModifiers() & 1) != 0)
                    delta = camera.getGraphDimension() * 0.10000000149011612D;
                else
                    delta = camera.getGraphDimension() * 0.0099999997764825821D;
                delta *= camera.getViewPercent();
                Point3 p = camera.getViewCenter();
                camera.setViewCenter(p.x + delta, p.y, 0.0D);
            }
        } else
        if(event.getKeyCode() == 38)
        {
            double delta = 0.0D;
            if((event.getModifiers() & 1) != 0)
                delta = camera.getGraphDimension() * 0.10000000149011612D;
            else
                delta = camera.getGraphDimension() * 0.0099999997764825821D;
            delta *= camera.getViewPercent();
            Point3 p = camera.getViewCenter();
            camera.setViewCenter(p.x, p.y + delta, 0.0D);
        } else
        if(event.getKeyCode() == 40)
        {
            double delta = 0.0D;
            if((event.getModifiers() & 1) != 0)
                delta = camera.getGraphDimension() * 0.10000000149011612D;
            else
                delta = camera.getGraphDimension() * 0.0099999997764825821D;
            delta *= camera.getViewPercent();
            Point3 p = camera.getViewCenter();
            camera.setViewCenter(p.x, p.y - delta, 0.0D);
        }
    }

    public void keyReleased(KeyEvent keyevent)
    {
    }

    public void keyTyped(KeyEvent event)
    {
        if(event.getKeyChar() == 'R')
            view.getCamera().resetView();
    }

    protected View view;
    protected double viewPercent;
    protected Point3 viewPos;
    protected double rotation;
}
