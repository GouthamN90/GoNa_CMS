<%@ page trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
	<head>
	    <meta charset="UTF-8">
	    <title>Backoffice - NavigationNodes Details</title>
	    <link rel="stylesheet" type="text/css" href="<c:url value='/css/main.css'/>"/>
	</head>
	<body>
		<div class="app-wrapper">
			<tag:header/>
			<div class="app-body">
				<div class="app-navbar">
					<tag:nav-sidebar activeTab="navnodes"/>
				</div>
				
				<div class="app-content">
					<tag:cmsnavigationnode-detail/>
					<tag:cmsnavparent-child-assignment/>
				</div>
			</div>
		</div>
		
	</body>
</html>