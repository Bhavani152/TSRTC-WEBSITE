package com.tsrtc.servlet;

import com.tsrtc.dao.BusDAO;
import com.tsrtc.model.Bus;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/searchBus")
public class SearchBusServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BusDAO busDAO = new BusDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String source = req.getParameter("source");
        String destination = req.getParameter("destination");

        List<Bus> buses = busDAO.searchBuses(source, destination);
        req.setAttribute("buses", buses);
        req.getRequestDispatcher("availableBuses.jsp").forward(req, resp);
    }
}
