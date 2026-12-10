<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Page Catalog Listing Component" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<link rel="stylesheet" type="text/css" href="<c:url value='/css/cms-listing.css' />" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/common-modal.css' />" />
<script defer src="<c:url value='/js/cmsnavnode-listing.js' />"></script>

<tag:alertmessage-container successMessage="${successMessage}" errorMessage="${errorMessage}" />
<div class="gona-bopageList max-w-7xl mx-auto space-y-6">
    <!-- Header Actions Row -->
    <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4 ">
        <div class="listing-title-header">
            <h1 class="text-2xl font-bold text-gray-900 tracking-tight">Navigation Nodes</h1>
            <a href="javascript:void(0)" onclick="openNavnodeModal()" class="btn-blue">
	            <span>Create Navigation Nodes</span>
	        </a>
        </div>
        <span class="text-sm text-gray-500 mt-1">Search and manage your storefront navigation nodes.</span>
    </div>

    <!-- Search & Filter Card -->
    <c:set var="searchActionUrl" value="navnode_list" />
    <tag:searchbar actionUrl="${searchActionUrl}" searchPlaceholder="Search navigation nodes..." />
    

    <!-- Catalog List Table Card -->
    <div class="listview-wrapper">
    	<div class="table-card">
		    <!-- 1. Table Header -->
		    <div class="table-header">
		        <div class="col-uid">UID</div>
		        <div class="col-name">Name</div>
		        <div class="col-status">Status</div>
		    </div>
		
		    <!-- 2. Table Body Content Area -->
		    <div class="table-body">
		        <c:choose>
		            <c:when test="${not empty listNavnodes}">
		                <%-- If data exists, loop over items --%>
		                
		                <c:forEach var="item" items="${listNavnodes}">
		                    <div class="table-row">
		                        <div class="col-uid">
		                        	<a href="<c:url value='/navnode_detail/${item.uid}' />">
		                        		<span class="span-col-name">${item.uid}</span>
		                        	</a>
		                        </div>
		                        <div class="col-name">${item.name}</div>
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
<div id="createNavNodeModal" class="modal-overlay">
	<div class="modal-container">
        
        <!-- Modal Header -->
        <div class="modal-header">
            <h2 class="modal-title">Create Navigation Node</h2>
            <button type="button" class="modal-close-btn" onclick="closeNavnodeModal()" aria-label="Close modal">&times;</button>
        </div>

        <form id="navigationNodeForm" action="<c:url value='/navnode/save' />" method="post">
            <!-- Modal Body -->
            <div class="modal-body">
            	<div class="modal-form-grid">
			<!-- TODO check if component uid already exisits -->
                     <div class="modal-form-group">
                         <label for="modalNewNavUid">UID</label>
                         <input type="text" id="modalNewNavUid" name="uid" placeholder="Provide unique uid" required />
                     </div>
			
                     <div class="modal-form-group">
                         <label for="modalNewNavName">Name</label>
                         <input type="text" id="modalNewNavName" name="name" placeholder="Provide new name" required />
                     </div>
                     
                     <div class="modal-form-group">
                         <label for="modalCtaLink">CTA link</label>
                         <input type="text" id="modalCtaLink" name="link" placeholder="Provide image url" />
                     </div>
                     
                     <div class="modal-form-group">
                         <label for="modalThumbImg">Thumbnail Image Url</label>
                         <input type="text" id="modalThumbImg" name="thumbnailImg" placeholder="Provide image url" />
                     </div>
                     
                     <div class="modal-form-group">
	                    <label for="approvalStatus">Approval Status</label>
	                    <select id="approvalStatus" name="approvalStatus">
	                        <option value="" label="-- Select Status --" />
	                        <c:forEach var="stat" items="${approvalStatus}">
	                            <option value="${stat}" label="${stat}" />
	                        </c:forEach>
	                    </select>
	                </div>

                 </div>
             </div>

            <!-- Modal Footer -->
            <div class="modal-footer">
                <button type="submit" class="btn-blue">Save</button>
            </div>
        </form>

    </div>
</div>