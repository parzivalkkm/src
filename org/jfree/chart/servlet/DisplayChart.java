// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DisplayChart.java

package org.jfree.chart.servlet;

import java.io.File;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

// Referenced classes of package org.jfree.chart.servlet:
//            ChartDeleter, ServletUtilities

public class DisplayChart extends HttpServlet
{

    public DisplayChart()
    {
    }

    public void init()
        throws ServletException
    {
    }

    public void service(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        HttpSession session = request.getSession();
        String filename = request.getParameter("filename");
        if(filename == null)
            throw new ServletException("Parameter 'filename' must be supplied");
        filename = ServletUtilities.searchReplace(filename, "..", "");
        File file = new File(System.getProperty("java.io.tmpdir"), filename);
        if(!file.exists())
            throw new ServletException("File '" + file.getAbsolutePath() + "' does not exist");
        boolean isChartInUserList = false;
        ChartDeleter chartDeleter = (ChartDeleter)session.getAttribute("JFreeChart_Deleter");
        if(chartDeleter != null)
            isChartInUserList = chartDeleter.isChartAvailable(filename);
        boolean isChartPublic = false;
        if(filename.length() >= 6 && filename.substring(0, 6).equals("public"))
            isChartPublic = true;
        boolean isOneTimeChart = false;
        if(filename.startsWith(ServletUtilities.getTempOneTimeFilePrefix()))
            isOneTimeChart = true;
        if(isChartInUserList || isChartPublic || isOneTimeChart)
        {
            ServletUtilities.sendTempFile(file, response);
            if(isOneTimeChart)
                file.delete();
        } else
        {
            throw new ServletException("Chart image not found");
        }
    }
}
