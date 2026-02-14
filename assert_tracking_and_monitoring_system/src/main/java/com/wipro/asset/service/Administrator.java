package com.wipro.asset.service;

import java.util.Date;
import java.util.List;

import com.wipro.asset.bean.AssetBean;
import com.wipro.asset.dao.AssetDAO;
import com.wipro.asset.util.InvalidInputException;

public class Administrator {

    private AssetDAO dao;

    public Administrator() {
        dao = new AssetDAO();
    }

    public String addRecord(AssetBean bean) {

        try {

            if (bean == null) {
                throw new InvalidInputException();
            }

            if (bean.getAssetName() == null || 
                bean.getAssetCode() == null ||
                bean.getCondition() == null ||
                bean.getDepartment() == null ||
                bean.getPurchaseDate() == null) {

                throw new InvalidInputException();
            }

            if (bean.getAssetName().trim().length() < 2) {
                return "INVALID ASSET NAME";
            }

            if (bean.getAssetCode().trim().length() < 2) {
                return "INVALID ASSET CODE";
            }

            if (bean.getDepartment().trim().length() < 2) {
                return "INVALID DEPARTMENT";
            }

            if (bean.getCondition().trim().length() < 2) {
                return "INVALID CONDITION";
            }

            if (dao.recordExists(bean.getAssetCode(), 
                                 new java.sql.Date(bean.getPurchaseDate().getTime()))) {
                return "ALREADY EXISTS";
            }

            String id = dao.generateAssetID(
                    bean.getAssetCode(),
                    new java.sql.Date(bean.getPurchaseDate().getTime()));

            bean.setAssetId(id);

            return dao.createRecord(bean);

        } catch (InvalidInputException e) {
            return "INVALID INPUT";
        }
    }

    public AssetBean viewRecord(String code, Date date) {

        if (code == null || date == null) {
            return null;
        }

        return dao.fetchRecord(code, 
                new java.sql.Date(date.getTime()));
    }

    public List<AssetBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}
