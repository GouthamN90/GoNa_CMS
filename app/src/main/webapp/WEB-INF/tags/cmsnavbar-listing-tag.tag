<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Page Catalog Listing Component" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<link rel="stylesheet" type="text/css" href="<c:url value='/css/cms-listing.css' />" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/common-modal.css' />" />
<script defer src="<c:url value='/js/cmsnavbar-listing.js' />"></script>

<tag:alertmessage-container successMessage="${successMessage}" errorMessage="${errorMessage}" />
<div class="gona-bopageList max-w-7xl mx-auto space-y-6">
    <!-- Header Actions Row -->
    <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4 ">
        <div class="listing-title-header">
            <h1 class="text-2xl font-bold text-gray-900 tracking-tight">Navigation Bars</h1>
            <a href="javascript:void(0)" onclick="openNavbarModal()" class="btn-blue">
	            <span>Create Navigation bar</span>
	        </a>
        </div>
        <span class="text-sm text-gray-500 mt-1">Search and manage your storefront navigation bars.</span>
        
    </div>

    <!-- Search & Filter Card -->
    <c:set var="searchActionUrl" value="navbar_list" />
    <tag:searchbar actionUrl="${searchActionUrl}" searchPlaceholder="Search navigation bars..." />
    

    <!-- Catalog List Table Card -->
    <div class="listview-wrapper">
    	<div class="table-card">
		    <!-- 1. Table Header -->
		    <div class="table-header">
		        <div class="col-uid">UID</div>
		        <div class="col-name">Name</div>
		    </div>
		
		    <!-- 2. Table Body Content Area -->
		    <div class="table-body">
		        <c:choose>
		            <c:when test="${not empty listNavbars}">
		                <%-- If data exists, loop over items --%>
		                
		                <c:forEach var="item" items="${listNavbars}">
		                    <div class="table-row">
		                        <div class="col-uid">
		                        	<a href="<c:url value='/navbar_detail/${item.uid}' />">
		                        		<span class="span-col-name">${item.uid}</span>
		                        	</a>
		                        </div>
		                        <div class="col-name">${item.name}</div>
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

<div id="createNavBarModal" class="modal-overlay">
	<div class="modal-container">
        
        <!-- Modal Header -->
        <div class="modal-header">
            <h2 class="modal-title">Create Navigation Bar</h2>
            <button type="button" class="modal-close-btn" onclick="closeNavbarModal()" aria-label="Close modal">&times;</button>
        </div>

        <form id="navigationBarForm" action="<c:url value='/navbar/save' />" method="post">
            <!-- Modal Body -->
            <div class="modal-body">
            	<div class="modal-form-grid">
                     <!-- Component UID -->
			<!-- TODO check if component uid already exisits -->
                     <div class="modal-form-group">
                         <label for="modalNewNavUid">UID</label>
                         <input type="text" id="modalNewNavUid" name="uid" placeholder="Provide unique uid" required />
                     </div>
			
			<!-- Component Name -->
                     <div class="modal-form-group">
                         <label for="modalNewNavName">Name</label>
                         <input type="text" id="modalNewNavName" name="name" placeholder="Provide new name" required />
                     </div>

                 </div>
             </div>

            <!-- Modal Footer -->
            <div class="modal-footer">
                <button type="submit" class="btn-modal-save">Confirm</button>
            </div>
        </form>

    </div>
</div>