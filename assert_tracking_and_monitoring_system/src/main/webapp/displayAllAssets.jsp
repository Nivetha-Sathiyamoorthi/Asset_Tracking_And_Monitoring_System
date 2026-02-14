<%@ page import="java.util.*,com.wipro.asset.bean.AssetBean" %>

<html>
<body>

<%
List<AssetBean> list =
    (List<AssetBean>)request.getAttribute("list");

if(list == null || list.size() == 0){
%>

<h3>No records available!</h3>

<%
}else{
for(AssetBean bean : list){
%>

<hr>
Asset ID: <%= bean.getAssetId() %><br>
Asset Name: <%= bean.getAssetName() %><br>
Asset Code: <%= bean.getAssetCode() %><br>
Purchase Date: <%= bean.getPurchaseDate() %><br>
Condition: <%= bean.getCondition() %><br>
Department: <%= bean.getDepartment() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
}
}
%>

<br><a href="menu.html">Go Back</a>

</body>
</html>
