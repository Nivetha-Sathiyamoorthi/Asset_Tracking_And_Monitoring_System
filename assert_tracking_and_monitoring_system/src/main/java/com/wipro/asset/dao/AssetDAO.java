package com.wipro.asset.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.List;

import com.wipro.asset.bean.AssetBean;
import com.wipro.asset.util.DBUtil;

public class AssetDAO {

    public String createRecord(AssetBean bean) {

        String sql = "INSERT INTO ASSET_TB "
                + "(ASSETID, ASSETNAME, ASSETCODE, PURCHASEDATE, CONDITION, DEPARTMENT, REMARKS) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bean.getAssetId());
            ps.setString(2, bean.getAssetName());
            ps.setString(3, bean.getAssetCode());
            ps.setDate(4, new Date(bean.getPurchaseDate().getTime()));
            ps.setString(5, bean.getCondition());
            ps.setString(6, bean.getDepartment());
            ps.setString(7, bean.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return bean.getAssetId();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    public AssetBean fetchRecord(String code, Date date) {

        String sql = "SELECT * FROM ASSET_TB "
                + "WHERE ASSETCODE = ? AND PURCHASEDATE = ?";

        AssetBean bean = null;

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, code);
            ps.setDate(2, new Date(date.getTime()));

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    bean = new AssetBean();
                    bean.setAssetId(rs.getString("ASSETID"));
                    bean.setAssetName(rs.getString("ASSETNAME"));
                    bean.setAssetCode(rs.getString("ASSETCODE"));
                    bean.setPurchaseDate(rs.getDate("PURCHASEDATE"));
                    bean.setCondition(rs.getString("CONDITION"));
                    bean.setDepartment(rs.getString("DEPARTMENT"));
                    bean.setRemarks(rs.getString("REMARKS"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bean;
    }

    public boolean recordExists(String code, Date date) {
        return fetchRecord(code, date) != null;
    }

    public String generateAssetID(String code, Date date) {

        String id = "";
        String sequenceQuery = "SELECT ASSET_SEQ.NEXTVAL FROM DUAL";

        try (Connection con = DBUtil.getDBConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sequenceQuery)) {

            if (rs.next()) {

                int seq = rs.getInt(1);

                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                String formattedDate = sdf.format(date);

                String prefix;
                if (code != null && code.length() >= 2) {
                    prefix = code.substring(0, 2).toUpperCase();
                } else if (code != null) {
                    prefix = code.toUpperCase();
                } else {
                    prefix = "NA";
                }

                id = formattedDate + prefix + seq;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return id;
    }

    public List<AssetBean> fetchAllRecords() {

        String sql = "SELECT * FROM ASSET_TB";
        List<AssetBean> list = new ArrayList<>();

        try (Connection con = DBUtil.getDBConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                AssetBean bean = new AssetBean();

                bean.setAssetId(rs.getString("ASSETID"));
                bean.setAssetName(rs.getString("ASSETNAME"));
                bean.setAssetCode(rs.getString("ASSETCODE"));
                bean.setPurchaseDate(rs.getDate("PURCHASEDATE"));
                bean.setCondition(rs.getString("CONDITION"));
                bean.setDepartment(rs.getString("DEPARTMENT"));
                bean.setRemarks(rs.getString("REMARKS"));

                list.add(bean);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
