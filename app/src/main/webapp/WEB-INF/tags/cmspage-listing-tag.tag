<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Page Catalog Listing Component" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<link rel="stylesheet" type="text/css" href="<c:url value='/css/cms-listing.css' />" />
<tag:alertmessage-container successMessage="${successMessage}" errorMessage="${errorMessage}" />
<div class="gona-bopageList max-w-7xl mx-auto space-y-6">
    <!-- Header Actions Row -->
    <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4 ">
        <div class="listing-title-header">
            <h1 class="text-2xl font-bold text-gray-900 tracking-tight">Page Catalog</h1>
            <a href="<c:url value='/new_page' />" class="btn-blue">
	            <span>Create New Page</span>
	        </a>
        </div>
        <span class="text-sm text-gray-500 mt-1">Search and manage your storefront pages.</span>
        
    </div>

    <!-- Search & Filter Card -->
    <c:set var="searchActionUrl" value="bopage_list" />
    <tag:searchbar actionUrl="${searchActionUrl}" searchPlaceholder="Search pages..." />
    

    <!-- Catalog List Table Card -->
    <div class="listview-wrapper">
    	<div class="table-card">
		    <!-- 1. Table Header -->
		    <div class="table-header">
		        <div class="col-name">Name</div>
		        <div class="col-uid">UID</div>
		        <div class="col-status">Status</div>
		        <div class="col-status">Version</div>
		    </div>
		
		    <!-- 2. Table Body Content Area -->
		    <div class="table-body">
		        <c:choose>
		            <c:when test="${not empty listPages}">
		                <%-- If data exists, loop over items --%>
		                
		                <c:forEach var="item" items="${listPages}">
		                    <div class="table-row">
		                        <div class="col-name">
		                        	<a href="<c:url value='/bopage_detail/${item.id}' />">
		                        		<span class="span-col-name">${item.name}</span>
		                        	</a>
		                        </div>
		                        <div class="col-uid">${item.uid}</div>
		                        <div class="col-status">
		                        	<c:choose>
	                                    <c:when test="${item.approvalStatus == 'Show'}">
	                                        <c:set var="badgeClass" value="status-badge-green" />
	                                    </c:when>
	                                    <c:when test="${item.approvalStatus == 'PendingApproval'}">
	                                        <c:set var="badgeClass" value="status-badge-yellow" />
	                                    </c:when>
	                                    <c:otherwise>
	                                        <c:set var="badgeClass" value="status-badge-red" />
	                                    </c:otherwise>
	                                </c:choose>
		                            <span class="status-badge ${badgeClass}">${item.approvalStatus}</span>
		                        </div>
		                        <div class="col-status">
		                        	<c:choose>
	                                    <c:when test="${item.version == 'Online'}">
	                                        <c:set var="badgeVersionClass" value="status-badge-green" />
	                                    </c:when>
	                                    <c:otherwise>
	                                        <c:set var="badgeVersionClass" value="status-badge-yellow" />
	                                    </c:otherwise>
	                                </c:choose>
		                            <span class="status-badge ${badgeVersionClass}">${item.version}</span>
		                        </div>
		                    </div>
		                </c:forEach>
		            </c:when>
		            
		            <c:otherwise>
		                <tag:empty-list-tag />
		            </c:otherwise>
		        </c:choose>
		    </div>
		</div>
    </div>
    <!-- Pagination Controller Bar -->
    <tag:pagination actionUrl="${searchActionUrl}" pagination="${pagination}" searchQuery="${searchQuery}" statusFilter="${statusFilter}" 
    	sortBy="${pagination.sortBy}" sortDir="${pagination.sortDir}" selectedVersion="${selectedVersion}" />
</div>