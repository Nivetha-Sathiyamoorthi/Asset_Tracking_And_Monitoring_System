package com.wipro.asset.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.asset.bean.AssetBean;
import com.wipro.asset.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private Administrator admin;

    @Override
    public void init() throws ServletException {
        admin = new Administrator();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation == null) {
            response.sendRedirect("error.html");
            return;
        }

        try {

            if ("newRecord".equals(operation)) {

                String assetName = request.getParameter("assetName");
                String assetCode = request.getParameter("assetCode");
                String condition = request.getParameter("condition");
                String department = request.getParameter("department");
                String remarks = request.getParameter("remarks");
                String dateStr = request.getParameter("purchaseDate");

                if (assetName == null || assetName.trim().length() < 3 ||
                        !assetName.matches("[a-zA-Z ]+")) {
                    response.sendRedirect("error.html");
                    return;
                }

                if (assetCode == null || assetCode.trim().length() < 3 ||
                        !assetCode.matches("[A-Za-z]{2}[0-9]+")) {
                    response.sendRedirect("error.html");
                    return;
                }

                if (dateStr == null || dateStr.trim().isEmpty()) {
                    response.sendRedirect("error.html");
                    return;
                }

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(dateStr);

                AssetBean bean = new AssetBean();
                bean.setAssetName(assetName);
                bean.setAssetCode(assetCode);
                bean.setCondition(condition);
                bean.setDepartment(department);
                bean.setRemarks(remarks);
                bean.setPurchaseDate(date);

                String result = admin.addRecord(bean);

                if ("FAIL".equals(result) ||
                        "INVALID INPUT".equals(result) ||
                        "ALREADY EXISTS".equals(result)) {

                    response.sendRedirect("error.html");
                } else {
                    response.sendRedirect("success.html");
                }
            }

            else if ("viewRecord".equals(operation)) {

                String code = request.getParameter("assetCode");
                String dateStr = request.getParameter("purchaseDate");

                if (code == null || dateStr == null ||
                        code.trim().isEmpty() || dateStr.trim().isEmpty()) {
                    response.sendRedirect("error.html");
                    return;
                }

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(dateStr);

                AssetBean bean = admin.viewRecord(code, date);

                if (bean == null) {
                    response.sendRedirect("error.html");
                    return;
                }

                request.setAttribute("bean", bean);
                RequestDispatcher rd =
                        request.getRequestDispatcher("displayAsset.jsp");
                rd.forward(request, response);
            }

            else if ("viewAllRecords".equals(operation)) {

                List<AssetBean> list = admin.viewAllRecords();

                request.setAttribute("list", list);
                RequestDispatcher rd =
                        request.getRequestDispatcher("displayAllAssets.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.html");
        }
    }
}
