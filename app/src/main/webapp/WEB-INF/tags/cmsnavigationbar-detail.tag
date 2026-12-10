<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Navbar Detail View" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<!-- Externalized CSS Stylesheet -->
<link rel="stylesheet" type="text/css" href="<c:url value='/css/cmspage-detail.css' />" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/common-modal.css' />" />
<script defer src="<c:url value='/js/cmsnavbar_detail.js' />"></script>

<c:set var="deleteUrl" value="${pageContext.request.contextPath}/delete_navbar/${navbarData.uid}" />
<tag:alertmessage-container successMessage="${successMessage}" errorMessage="${errorMessage}" />

<div class="bopage-card">
    <!-- Header: Title and Action Buttons -->
    <div class="bopage-card-header">
        <h1 class="bopage-title"><c:out value="${navbarData.name}" /></h1>
        <div class="bopage-actions">
	        <button class="btn" onclick="editNavBarModal()">Edit Info</button>
            <button class="btn-delete" onclick="deleteNavBarModal()">Delete</button>
        </div>
    </div>

    <!-- Page Details List -->
    <div class="bopage-details">
        <div class="bopage-detail-row">
            <span class="bopage-detail-label">UID:</span>
            <span class="bopage-detail-value"><c:out value="${navbarData.uid}" /></span>
        </div>
    </div>
</div>

<div id="removeNavBarModal" class="modal-overlay">
	<div class="modal-container">
		<div class="modal-header">
			<h3 class="modal-title">Confirm Deletion</h3>
			<button type="button" class="modal-close-btn" onclick="closeDeleteNavBarModal()" aria-label="Close modal">&times;</button>
		</div>
		<div class="modal-body">
			<p>Deleting ${navbarData.name} will also delete all child navigation nodes linked to ${navbarData.name}.</p>
		</div>
		<div class="modal-footer">
			<button type="button" class="btn-modal-reset" onclick="closeDeleteNavBarModal()">Cancel</button>
			<a href="${deleteUrl}" class="btn-delete">Delete</a>
		</div>
	</div>
</div>

<div id="editNavBarModal" class="modal-overlay">
	<div class="modal-container">
        
        <!-- Modal Header -->
        <div class="modal-header">
            <h2 class="modal-title">Edit Navigation Bar</h2>
            <button type="button" class="modal-close-btn" onclick="closeNavbarModal()" aria-label="Close modal">&times;</button>
        </div>

        <form id="navigationBarForm" action="<c:url value='/navbar/save' />" method="post" class="cmsnavmenu-form">
            <!-- Modal Body -->
            <div class="modal-body">
            	<div class="modal-form-grid">
                     <input type="hidden" name="uid" value="${navbarData.uid}" />
			
                     <div class="modal-form-group">
                         <label for="modalNewNavName">Name</label>
                         <input type="text" id="modalNewNavName" value="${navbarData.name}" name="name" placeholder="Provide new name" required />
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