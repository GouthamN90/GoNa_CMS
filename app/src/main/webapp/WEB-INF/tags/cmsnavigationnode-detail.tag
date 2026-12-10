<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Navnode Detail View" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<!-- Externalized CSS Stylesheet -->
<link rel="stylesheet" type="text/css" href="<c:url value='/css/cmspage-detail.css' />" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/common-modal.css' />" />
<script defer src="<c:url value='/js/cmsnavnode_detail.js' />"></script>

<c:set var="deleteUrl" value="${pageContext.request.contextPath}/delete_navnode/${navnodeData.uid}" />

<tag:alertmessage-container successMessage="${successMessage}" errorMessage="${errorMessage}" />

<div class="bopage-card">
    <!-- Header: Title and Action Buttons -->
    <div class="bopage-card-header">
        <h1 class="bopage-title"><c:out value="${navnodeData.name}" /></h1>
        <div class="bopage-actions">
        	<c:if test="${not empty navnodeData.parentNavbar}">
        		<a href="<c:url value='/navbar_detail/${navnodeData.parentNavbar.uid}' />" class="btn">View Parent</a>
        	</c:if>
        	<c:if test="${not empty navnodeData.parentNode}">
        		<a href="<c:url value='/navnode_detail/${navnodeData.parentNode.uid}' />" class="btn">View Parent</a>
        	</c:if>
	        <button class="btn" onclick="editNavnodeModal()">Edit Info</button>
            <button class="btn-delete" onclick="deleteNavnodeModal()">Delete</button>
        </div>
    </div>

    <!-- Page Details List -->
    <div class="bopage-details">
        <div class="bopage-detail-row">
            <span class="bopage-detail-label">UID:</span>
            <span class="bopage-detail-value"><c:out value="${navnodeData.uid}" /></span>
        </div>
        

        <div class="bopage-detail-row">
            <span class="bopage-detail-label">Status:</span>
            <c:choose>
                <c:when test="${navnodeData.approvalStatus == 'Show'}">
                    <span class="status-badge status-badge-green"><c:out value="${navnodeData.approvalStatus}" /></span>
                </c:when>
                <c:when test="${navnodeData.approvalStatus == 'PendingApproval'}">
                    <span class="status-badge status-badge-yellow"><c:out value="${navnodeData.approvalStatus}" /></span>
                </c:when>
                <c:otherwise>
                    <span class="status-badge status-badge-red"><c:out value="${navnodeData.approvalStatus}" /></span>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="bopage-detail-row">
            <span class="bopage-detail-label">CTA link:</span>
            <span class="bopage-detail-value"><c:out value="${navnodeData.link}" /></span>
        </div>

        <div class="bopage-detail-row">
            <span class="bopage-detail-label">Thumbnail image:</span>
            <c:choose>
            	<c:when test="${empty navnodeData.thumbnailImg}">
					<span class="bopage-detail-value">No thumbnail image available</span>
				</c:when>
				<c:otherwise>
					<span class="bopage-detail-value"><img src="${navnodeData.thumbnailImg}" alt="${navnodeData.name}"/></span>
				</c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

<div id="removeNavnodeModal" class="modal-overlay">
	<div class="modal-container">
		<div class="modal-header">
			<h3 class="modal-title">Confirm Deletion</h3>
			<button type="button" class="modal-close-btn" onclick="closeDeleteNavnodeModal()" aria-label="Close modal">&times;</button>
		</div>
		<div class="modal-body">
			<div class="modal-body">
				<p>Deleting ${navnodeData.name} will also delete all child navigation nodes linked to ${navnodeData.name}.</p>
			</div>
		</div>
		<div class="modal-footer">
			<button type="button" class="btn-modal-reset" onclick="closeDeleteNavnodeModal()">Cancel</button>
			<a href="${deleteUrl}" class="btn-delete">Delete</a>
		</div>
	</div>
</div>

<div id="editNavnodeModal" class="modal-overlay">
	<div class="modal-container">
        
        <!-- Modal Header -->
        <div class="modal-header">
            <h2 class="modal-title">Edit Navigation Node</h2>
            <button type="button" class="modal-close-btn" onclick="closeNavnodeModal()" aria-label="Close modal">&times;</button>
        </div>

        <form id="navigationNodeForm" action="<c:url value='/navnode/save' />" method="post" class="cmsnavmenu-form">
            <!-- Modal Body -->
            <div class="modal-body">
            	<div class="modal-form-grid">
                     <input type="hidden" name="uid" value="${navnodeData.uid}" />
			
                     <div class="modal-form-group">
                         <label for="modalNewNavName">Name</label>
                         <input type="text" id="modalNewNavName" value="${navnodeData.name}" name="name" placeholder="Provide new name" required />
                     </div>
                     
                     <div class="modal-form-group">
                         <label for="modalCtaLink">CTA link</label>
                         <input type="text" id="modalCtaLink" value="${navnodeData.link}" name="link" placeholder="Provide image url" />
                     </div>
                     
                     <div class="modal-form-group">
                         <label for="modalThumbImg">Thumbnail Image Url</label>
                         <input type="text" id="modalThumbImg" value="${navnodeData.thumbnailImg}" name="thumbnailImg" placeholder="Provide image url" />
                     </div>
                     
                     <div class="modal-form-group">
	                    <label for="approvalStatus">Approval Status</label>
	                    <select id="approvalStatus" name="approvalStatus">
	                        <option value="" label="-- Select Status --" />
	                        <c:forEach var="stat" items="${approvalStatus}">
	                            <option value="${stat}" label="${stat}" <c:if test="${stat == navnodeData.approvalStatus}">selected</c:if> />
	                        </c:forEach>
	                    </select>
	                </div>

                 </div>
             </div>

            <!-- Modal Footer -->
            <div class="modal-footer">
                <button type="submit" class="btn-modal-save">Save</button>
            </div>
        </form>

    </div>
</div>