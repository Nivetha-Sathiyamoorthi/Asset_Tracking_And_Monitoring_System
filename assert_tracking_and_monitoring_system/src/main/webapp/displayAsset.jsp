<%@ page import="com.wipro.asset.bean.AssetBean" %>

<html>
<body>

<%
AssetBean bean = (AssetBean) request.getAttribute("bean");

if(bean == null){
%>

<h3>No matching records exists! Please try again!</h3>

<%
}else{
%>

<h3>Asset Details</h3>

Asset ID: <%= bean.getAssetId() %><br>
Asset Name: <%= bean.getAssetName() %><br>
Asset Code: <%= bean.getAssetCode() %><br>
Purchase Date: <%= bean.getPurchaseDate() %><br>
Condition: <%= bean.getCondition() %><br>
Department: <%= bean.getDepartment() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
}
%>

<br><a href="menu.html">Go Back</a>

</body>
</html>
