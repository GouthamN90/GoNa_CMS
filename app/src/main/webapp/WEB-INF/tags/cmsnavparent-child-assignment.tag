<%@ tag language="java" pageEncoding="UTF-8" description="GoNa Backoffice Page Component assignment" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>

<link rel="stylesheet" type="text/css" href="<c:url value='/css/cmspage-component-assignment.css' />" />
<link rel="stylesheet" type="text/css" href="<c:url value='/css/dual-pane.css' />" />
<%-- <script defer src="<c:url value='/js/cmspage-component-assignment.js' />"></script> --%>
<script defer src="<c:url value='/js/cmsnavparent_child_assignment.js' />"></script>

<c:if test="${not empty navbarData}">
	<c:set var="unassignUrl" value="/unassign_childnode?parentNavBarUid=${navbarData.uid}" />
	<c:set var="childNodes" value="${navbarData.nodes}" />
</c:if>

<c:if test="${not empty navnodeData}">
	<c:set var="unassignUrl" value="/unassign_childnode?parentNodeUid=${navnodeData.uid}" />
	<c:set var="childNodes" value="${navnodeData.childNodes}" />
</c:if>
<input type="hidden" id="contextPath" value="${pageContext.request.contextPath}" />

<div class="pg-comp-assign-warapper">		
	<div class="detail-group">
	    <div class="header-action-row">
	    	<div class="childnode-header-info">
	        	<h2>Child Nodes</h2>
	        </div>
	        <div class="childnode-header-action">
	        	<button class="btn" onclick="openAssignChildNodeModal()">Add Child Node</button>
	        </div>
	    </div>
	
	    <!-- Empty state -->
	    <c:if test="${empty childNodes}">
	        <p class="empty-components-msg">No child nodes attached.</p>
	    </c:if>
	
	    <!-- Draggable component cards -->
	    <c:if test="${not empty childNodes}">
	        <c:set var="resolvedReorderUrl" value="" />
	        <c:if test="${not empty reorderUrl}">
	            <c:url var="resolvedReorderUrl" value="${reorderUrl}" />
	        </c:if>
	
	        <div id="parent-childnode-container" 
	             data-navbarid="${navbarData.uid}" data-navnodeid="${navnodeData.uid}">
	            <c:forEach var="node" items="${childNodes}" varStatus="iterStat">
	                <div class="page-component-card" draggable="true" data-index="${iterStat.count}" 
	                     data-compid="${node.uid}">
	                    
	                    <div class="header-action-row">
	                    	<div class="card-top-info">
	                        <h4 class="component-name"><c:out value="${node.name}" /></h4>
	                        
	                        <c:choose>
				                <c:when test="${node.approvalStatus == 'Show'}">
				                    <span class="status-badge status-badge-green"><c:out value="${node.approvalStatus}" /></span>
				                </c:when>
				                <c:when test="${node.approvalStatus == 'PendingApproval'}">
				                    <span class="status-badge status-badge-yellow"><c:out value="${node.approvalStatus}" /></span>
				                </c:when>
				                <c:otherwise>
				                    <span class="status-badge status-badge-red"><c:out value="${node.approvalStatus}" /></span>
				                </c:otherwise>
				            </c:choose>
				            </div>
				            <div class="component-card-actions">
	                            <a href="<c:url value='${unassignUrl}&childUid=${node.uid}' />" class="a-btn-delete">Remove</a>
	                            <a href="<c:url value='/navnode_detail/${node.uid}' />" class="btn">View</a>
	                        </div>
	                    </div>
	
                        <div class="component-template-text">
                            <div><span class="bopage-detail-label">UID:</span>${node.uid}</div>
                            <div><span class="bopage-detail-label">CTA Link:</span>${node.link}</div>
                        </div>
	
	                </div>
	            </c:forEach>
	        </div>
	    </c:if>
	</div>
   
</div>

<div id="assignChildNodeModal" class="modal-overlay">
	<div class="modal-container">
        
        <!-- Modal Header -->
        <div class="modal-header">
            <h2 class="modal-title">Assign Navigation Node</h2>
            <button type="button" class="modal-close-btn" onclick="closeAssignNodeModal()" aria-label="Close modal">&times;</button>
        </div>
        
        <!-- Modal Body -->
        <form id="cmsNodeForm" action="${pageContext.request.contextPath}/assign_childnodes" method="POST">
    		<div class="modal-body">
		    <div class="dual-pane-container">
		    	<c:choose>
		    		<c:when test="${not empty navbarData}">
		    			<input type="hidden" name="parentNavBarUid" value="${navbarData.uid}" />
		    		</c:when>
		    		<c:otherwise>
		    			<input type="hidden" name="parentNodeUid" value="${navnodeData.uid}" />
		    		</c:otherwise>
		    	</c:choose>
		        <!-- LEFT PANE: Available Nodes -->
		        <div class="pane">
		            <label for="availableNodes">Available CMS Nodes</label>
		            <span id="searchStatus" class="status-msg"></span>
		            <input type="text" id="leftFilter" placeholder="Filter available..." onkeydown="handleLeftSearch(event)">
		            <select id="availableNodes" multiple="multiple">
		                <!-- Populated from Model attribute 'availableCmsNodes' -->
		                <c:forEach var="node" items="${availableCmsNodes}">
		                    <option value="${node.id}">${node.name}</option>
		                </c:forEach>
		            </select>
		        </div>
		
		        <!-- CENTER CONTROLS -->
		        <div class="controls">
		            <button type="button" title="Move Selected Right" onclick="moveSelected('availableNodes', 'selectedNodes')">&gt;</button>
		            <button type="button" title="Move All Right" onclick="moveAll('availableNodes', 'selectedNodes')">&gt;&gt;</button>
		            <button type="button" title="Move Selected Left" onclick="moveSelected('selectedNodes', 'availableNodes')">&lt;</button>
		            <button type="button" title="Move All Left" onclick="moveAll('selectedNodes', 'availableNodes')">&lt;&lt;</button>
		        </div>
		
		        <!-- RIGHT PANE: Selected Nodes -->
		        <div class="pane">
		            <label for="selectedNodes">Selected CMS Nodes</label>
		            <!-- The 'name' attribute here is what gets posted to your controller -->
		            <select id="selectedNodes" name="childNodeUids" multiple="multiple">
		                <!-- Optional: Pre-populated if editing an existing selection -->
		                <c:forEach var="node" items="${preselectedCmsNodes}">
		                    <option value="${node.id}">${node.name}</option>
		                </c:forEach>
		            </select>
		        </div>
		    </div>
			</div>
		    <div class="modal-footer">
		        <button type="submit" class="btn-blue" onclick="selectAllRightPane()">Assign Nodes</button>
		    </div>
		</form>
        
    </div>
</div>